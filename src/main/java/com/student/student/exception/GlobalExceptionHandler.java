package com.student.student.exception;

import com.student.student.model.ApiResponse;
import com.student.student.utils.ResponseUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleStudentNotFoundException(StudentNotFoundException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("Exception Occurred", ex.getMessage());
        return ResponseUtils.error(error, "Exception occurred");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleValidationException(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage()));
        return ResponseUtils.error(errors, "Validation Exception");
    }
}
