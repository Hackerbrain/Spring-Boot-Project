package com.student.student.utils;

import com.student.student.model.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseUtils {
    private ResponseUtils(){
        throw new IllegalStateException("utility class");
    }

    public static <T> ResponseEntity<ApiResponse<T>> success(T data, String message) {
        ApiResponse<T> apiResponse = new ApiResponse<>(200,message,data);
        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
    }

    public static <T> ResponseEntity<ApiResponse<T>> error(T data, String message) {
        ApiResponse<T> apiResponse = new ApiResponse<>(500,message,data);
        return new ResponseEntity<>(apiResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
