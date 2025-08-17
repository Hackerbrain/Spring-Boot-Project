package com.student.student.utils;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Objects;

public class AuthUtils {
    public static String getCurrentUserName(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(Objects.isNull(authentication)|| !authentication.isAuthenticated()){
            return "unknown";
        }
        return authentication.getName();
    }
}
