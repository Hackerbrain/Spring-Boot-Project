package com.student.student.service;

import com.student.student.entity.StudentEntity;
import com.student.student.exception.StudentNotFoundException;
import com.student.student.mapper.StudentMapper;
import com.student.student.model.StudentDTO;
import com.student.student.repository.StudentRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private StudentMapper studentMapper;

    public StudentDTO create(StudentDTO student) {
        StudentEntity studentEntity = studentRepository.save(studentMapper.toEntity(student));
        return studentMapper.toDto(studentEntity);
    }

    public List<StudentDTO> getStudentData(){
        List<StudentEntity> studentEntityList= studentRepository.findAll();
        return studentEntityList.stream()
                .map(studentEntity -> studentMapper.toDto(studentEntity)).toList();

    }

    public StudentDTO getStudentDataByID(long ID){
        StudentEntity studentEntity=studentRepository.findById(ID)
                .orElseThrow(() -> new StudentNotFoundException("Student not found for this ID"));
        return studentMapper.toDto(studentEntity);
    }

    public StudentDTO updateStudent(long id, StudentDTO student) {
        StudentEntity existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found for this ID"));
        BeanUtils.copyProperties(student, existingStudent);
        StudentEntity studentEntity = studentRepository.save(existingStudent);
        return studentMapper.toDto(studentEntity);
    }

    public void deleteStudent(long id){
        StudentEntity existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found for this ID"));
        studentRepository.delete(existingStudent);
    }

    public List<StudentDTO> findByFirstName(String firstName) {
        List<StudentEntity> studentList = studentRepository.findByFirstNameContainingIgnoreCase(firstName);
        List<StudentDTO> studentDtoList = new ArrayList<>();
        studentList.forEach(student -> studentDtoList.add(studentMapper.toDto(student)));
        return studentDtoList;
    }

    public List<StudentDTO> findByLastName(String lastName) {
        List<StudentEntity> studentList = studentRepository.findByLastNameContainingIgnoreCase(lastName);
        List<StudentDTO> studentDtoList = new ArrayList<>();
        studentList.forEach(student -> studentDtoList.add(studentMapper.toDto(student)));
        return studentDtoList;
    }

    public List<StudentDTO> findByRollNo(Integer rollNo) {
        List<StudentEntity> studentList = studentRepository.findByRollNo(rollNo);
        List<StudentDTO> studentDtoList = new ArrayList<>();
        studentList.forEach(student -> studentDtoList.add(studentMapper.toDto(student)));
        return studentDtoList;
    }

    public List<StudentDTO> findByEmail(String email) {
        List<StudentEntity> studentList = studentRepository.findByEmailContainingIgnoreCase(email);
        List<StudentDTO> studentDtoList = new ArrayList<>();
        studentList.forEach(student -> studentDtoList.add(studentMapper.toDto(student)));
        return studentDtoList;
    }

    public List<StudentDTO> getAllStudentsPaged(int page, int size, String sortBy){
        Pageable pagable = PageRequest.of(page,size, Sort.by(sortBy));
        Page<StudentEntity> studentEntities = studentRepository.findAll(pagable);
        List<StudentDTO> studentDtoList = new ArrayList<>();
        studentEntities.forEach(student -> studentDtoList.add(studentMapper.toDto(student)));
        return studentDtoList;
    }
}
