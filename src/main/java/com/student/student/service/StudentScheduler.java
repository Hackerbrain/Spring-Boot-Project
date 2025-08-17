package com.student.student.service;

import com.student.student.entity.StudentEntity;
import com.student.student.mapper.StudentMapper;
import com.student.student.model.StudentDTO;
import com.student.student.repository.StudentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
public class StudentScheduler {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private StudentMapper studentMapper;

    private String toCapitalize(String str){
        return str.substring(0,1).toUpperCase()+str.substring(1).toLowerCase();
    }

    //p@Scheduled(cron="0 */2 * * * *")
    public void dataCleaning(){

        log.info("Scheduler started.................");

        List<StudentEntity> studentEntityList= studentRepository.findAll();

        log.info("All Data fetched.................");

        List<StudentDTO> studentList=studentEntityList.stream()
                .map(studentEntity -> studentMapper.toDto(studentEntity)).toList();

        studentList = studentList.stream().peek(studentDTO-> {
            studentDTO.setFirstName(toCapitalize(studentDTO.getFirstName()));
            studentDTO.setLastName(toCapitalize(studentDTO.getLastName()));
        }).toList();

        log.info("All Data modified.................");

        studentEntityList=studentList.stream()
                .map(studentDTO -> studentMapper.toEntity(studentDTO)).toList();
        studentRepository.saveAll(studentEntityList);

        log.info("Scheduler finished.................");
    }
}
