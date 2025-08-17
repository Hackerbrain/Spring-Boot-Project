package com.student.student.controller;

import com.student.student.model.ApiResponse;
import com.student.student.model.StudentDTO;
import com.student.student.service.EmailService;
import com.student.student.service.ExcelService;
import com.student.student.utils.ResponseUtils;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/student/excel")
public class ExcelController {

    @Autowired
    private ExcelService excelService;

    @Autowired
    private EmailService emailService;

    @Value("${spring.mail.principal}")
    private String toEmail;

    @PostMapping("/upload")
    public ResponseEntity<ApiResponse<List<StudentDTO>>> uploadStudentList(@RequestPart(value = "file") @NotNull MultipartFile file){
        if(!file.getOriginalFilename().endsWith(".xlsx")){
            return ResponseUtils.error(new ArrayList<>(),"only excel file is supported");
        }
        List<StudentDTO> studentList= excelService.uploadStudentList(file);
        emailService.sendMail(toEmail,"New Student Added to The School",studentList);
        return ResponseUtils.success(studentList, "student uploaded successfully");
    }

    @GetMapping("/export")
    public ResponseEntity<Resource> exportStudentList(@RequestParam(required = false) String firstName,
                                                      @RequestParam(required = false) String lastName,
                                                      @RequestParam(required = false,defaultValue = "id") String sortBy,
                                                      @RequestParam(required = false,defaultValue = "asc") String sortDir){
        InputStreamResource resouce = excelService.exportStudentList(firstName,lastName,sortBy,sortDir);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename = Student.xlsx")
                .contentType(MediaType.parseMediaType("application/vnd.openxmformats-officedocuments.spreadsheetxml.sheet"))
                .body(resouce);
    }
}
