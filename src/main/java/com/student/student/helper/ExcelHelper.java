package com.student.student.helper;

import com.student.student.entity.StudentEntity;
import com.student.student.model.StudentDTO;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Component
public class ExcelHelper {
    public List<StudentDTO> convertExcelToStudentList(InputStream is){
        List<StudentDTO> studentList = new ArrayList<>();
        try(Workbook wb = new XSSFWorkbook(is)){
            Sheet sheet =wb.getSheetAt(0);
            for(int rowNum =1;rowNum<=sheet.getLastRowNum();rowNum++){
                Row row =sheet.getRow(rowNum);
                if(Objects.nonNull(row)){
                    StudentDTO studentDTO= new StudentDTO();
                    studentDTO.setFirstName(row.getCell(0).getStringCellValue());
                    studentDTO.setLastName(row.getCell(1).getStringCellValue());
                    studentDTO.setRollNo((int)row.getCell(2).getNumericCellValue());
                    studentDTO.setEmail(row.getCell(3).getStringCellValue());
                    studentList.add(studentDTO);
                }
            }
        }catch(IOException ex){
            throw new RuntimeException("Failed to read Excel File "+ex.getMessage());
        }
        return studentList;
    }

    public ByteArrayInputStream exportToExcel(List<StudentEntity> studentList){
        try(Workbook wb = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()){
            CellStyle headerStyle = wb.createCellStyle();
            Font font = wb.createFont();
            font.setBold(true);
            headerStyle.setFont(font);

            Sheet sheet = wb.createSheet("Students");

            Row headerRow = sheet.createRow(0);
            String[] headers ={"First_Name","Last_Name","Roll_No.","Email"};
            for(int i=0;i<headers.length;i++){
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }

            int rowIndex=1;
            for(StudentEntity student : studentList){
                Row row = sheet.createRow(rowIndex++);
                row.createCell(0).setCellValue(student.getFirstName());
                row.createCell(1).setCellValue(student.getLastName());
                row.createCell(2).setCellValue(student.getRollNo());
                row.createCell(3).setCellValue(student.getEmail());
            }

            wb.write(out);
            return new ByteArrayInputStream(out.toByteArray());
        }catch(IOException ex){
            throw new RuntimeException("Failed to generate excel file:"+ex.getMessage());
        }
    }
}
