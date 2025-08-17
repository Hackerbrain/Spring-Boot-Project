package com.student.student.controller;

import com.student.student.model.ApiResponse;
import com.student.student.model.StudentDTO;
import com.student.student.service.EmailService;
import com.student.student.service.StudentService;
import com.student.student.utils.ResponseUtils;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private EmailService emailService;

    @Value("${spring.mail.principal}")
    private String toEmail;

    @GetMapping()
    public ResponseEntity<ApiResponse<List<StudentDTO>>> getStudentData(){
        List<StudentDTO> studentList = studentService.getStudentData();
        return ResponseUtils.success(studentList, "Student list Fetched Successfully");
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<StudentDTO>> create(@Valid @RequestBody StudentDTO student){
        StudentDTO createdStudent = studentService.create(student);
        emailService.sendMail(toEmail,"New Student Added to The School", List.of(createdStudent));
        return ResponseUtils.success(createdStudent, "student created successfully");
    }
    @PreAuthorize("hasRole('USER','ADMIN')")
    @GetMapping("/id")
    public ResponseEntity<ApiResponse<StudentDTO>> getStudentDataByID(@RequestParam long ID){
        StudentDTO student = studentService.getStudentDataByID(ID);
        return ResponseUtils.success(student, "Student fetched successfully for id: "+ID);
    }
    
    @PutMapping("/update")
    public ResponseEntity<ApiResponse<StudentDTO>> updateStudent(@RequestParam long id, @RequestBody StudentDTO student) {
        StudentDTO updateStudent = studentService.updateStudent(id, student);
        return ResponseUtils.success(updateStudent, "Student updated successfully");
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ApiResponse<Boolean>> deleteStudent(@RequestParam long id){
        studentService.deleteStudent(id);
        return ResponseUtils.success(true, "Student deleted successfully");
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<StudentDTO>>> searchStudent(@RequestParam(required = false) String firstName,
                                                                       @RequestParam(required = false) String lastName,
                                                                       @RequestParam(required = false) Integer rollNo,
                                                                       @RequestParam(required = false) String email) {

        List<StudentDTO> studentList = new ArrayList<>();
        if(Objects.nonNull(firstName)) {
            studentList.addAll(studentService.findByFirstName(firstName));
        }
        if(Objects.nonNull(lastName)) {
            studentList.addAll(studentService.findByLastName(lastName));
        }
        if(Objects.nonNull(rollNo)) {
            studentList.addAll(studentService.findByRollNo(rollNo));
        }
        if(Objects.nonNull(email)) {
            studentList.addAll(studentService.findByEmail(email));
        } else {
            studentList.addAll(studentService.getStudentData());
        }
        return ResponseUtils.success(studentList, "Students fetched successfully");
    }

    @GetMapping("/page")
    public ResponseEntity<ApiResponse<List<StudentDTO>>> getAllStudentsPaged(@RequestParam(defaultValue = "0") int page,
                                                                             @RequestParam(defaultValue = "5") int size,
                                                                             @RequestParam(defaultValue = "id") String sortBy){
        List<StudentDTO> studentList = studentService.getAllStudentsPaged(page,size,sortBy);
        return  ResponseUtils.success(studentList, "Student fetched successfully");
    }
}
