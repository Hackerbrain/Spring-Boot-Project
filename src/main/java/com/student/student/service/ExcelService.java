package com.student.student.service;

import com.student.student.entity.StudentEntity;
import com.student.student.exception.InvalidExcelRowException;
import com.student.student.helper.ExcelHelper;
import com.student.student.mapper.StudentMapper;
import com.student.student.model.StudentDTO;
import com.student.student.repository.StudentRepository;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Service
public class ExcelService {

    @Autowired
    private ExcelHelper excelHelper;

    @Autowired
    private Validator validator;

    @Autowired
    private StudentMapper studentMapper;

    @Autowired
    private StudentRepository studentRepository;


    public List<StudentDTO> uploadStudentList(MultipartFile file){
        try{
            List<StudentDTO> studentList =excelHelper.convertExcelToStudentList(file.getInputStream());
            List<StudentDTO> validStudentList = new ArrayList<>();
            for(StudentDTO student : studentList){
                Set<ConstraintViolation<StudentDTO>> violations = validator.validate(student);
                if(violations.isEmpty())
                    validStudentList.add(student);
                else
                    throw new InvalidExcelRowException(violations.stream().map(ConstraintViolation::getMessage).toList());
            }

            List<StudentEntity> studentEntities = new ArrayList<>();
            validStudentList.forEach(validStudentDTO ->  studentEntities
                    .add(studentMapper.toEntity(validStudentDTO)));
            List<StudentEntity> savedStudents = studentRepository.saveAll(studentEntities);
            List<StudentDTO> savedStudentDTO = savedStudents.stream()
                    .map(studentEntity ->  studentMapper.toDto(studentEntity)).toList();
            return savedStudentDTO;
        }catch(IOException ex){
            throw new RuntimeException("Failed to read Excel File "+ex.getMessage());
        }
    }

    public InputStreamResource exportStudentList(String firstName,String lastName,String sortBy,String sortDir){
        Sort sort = Sort.by(sortBy);
        sort =sortDir.equalsIgnoreCase("asc")?sort.ascending():sort.descending();
        List<StudentEntity> studentList;
        if(Objects.nonNull(firstName)&&Objects.nonNull(lastName)){
            studentList = studentRepository
                    .findByFirstNameContainingIgnoreCaseAndLastNameContainingIgnoreCase(firstName,lastName,sort);
        }
        else if(Objects.nonNull(firstName)){
            studentList = studentRepository
                    .findByFirstNameContainingIgnoreCase(firstName,sort);
        }
        else if(Objects.nonNull(lastName)){
            studentList = studentRepository
                    .findByLastNameContainingIgnoreCase(lastName,sort);
        }else{
            studentList = studentRepository.findAll(sort);
        }

        ByteArrayInputStream stream = excelHelper.exportToExcel(studentList);
        InputStreamResource resource= new InputStreamResource(stream);
        return resource;
    }

}
