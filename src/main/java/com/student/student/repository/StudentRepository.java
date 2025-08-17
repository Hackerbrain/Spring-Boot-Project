package com.student.student.repository;

import com.student.student.entity.StudentEntity;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
    List<StudentEntity> findByFirstNameContainingIgnoreCase(String firstName);
    List<StudentEntity> findByLastNameContainingIgnoreCase(String lastName);
    List<StudentEntity> findByRollNo(Integer rollNo);
    List<StudentEntity> findByEmailContainingIgnoreCase(String email);
    List<StudentEntity> findByFirstNameContainingIgnoreCaseAndLastNameContainingIgnoreCase(String firstName, String lastName, Sort sort);
    List<StudentEntity> findByFirstNameContainingIgnoreCase(String firstName,Sort sort);
    List<StudentEntity> findByLastNameContainingIgnoreCase(String lastName,Sort sort);
}
