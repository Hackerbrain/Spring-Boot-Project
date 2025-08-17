package com.student.student.exception;

import lombok.Getter;

import java.util.List;

@Getter
public class InvalidExcelRowException extends RuntimeException {
    private final List<String> errors;
    public InvalidExcelRowException(List<String> errors){
        super("Invalid rows Found in Excel");
        this.errors=errors;
    }
}
