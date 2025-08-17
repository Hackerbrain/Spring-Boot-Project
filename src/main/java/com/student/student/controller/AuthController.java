package com.student.student.controller;

import  com.student.student.model.ApiResponse;
import  com.student.student.model.AuthResponseDto;
import  com.student.student.model.LoginDto;
import  com.student.student.model.RegisterRequest;
import  com.student.student.service.AuthService;
import  com.student.student.utils.ResponseUtils;
import  lombok.AllArgsConstructor;
import  org.springframework.beans.factory.annotation.Autowired;
import  org.springframework.http.ResponseEntity;
import  org.springframework.web.bind.annotation.PostMapping;
import  org.springframework.web.bind.annotation.RequestBody;
import  org.springframework.web.bind.annotation.RequestMapping;
import  org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/api/auth")
public  class  AuthController  {

    @Autowired
   private  AuthService  authService;

   //  Build  Login  REST  API
   @PostMapping("/login")
   public  ResponseEntity<ApiResponse<AuthResponseDto>>  login(@RequestBody  LoginDto  loginDto){

       //01  -  Receive  the  token  from  AuthService
       String  token  =  authService.login(loginDto);

       //02  -  Set  the  token  as  a  response  using  JwtAuthResponse  Dto  class
       AuthResponseDto  authResponseDto  =  new  AuthResponseDto();
       authResponseDto.setAccessToken(token);

       //03  -  Return  the  response  to  the  user
       return  ResponseUtils.success(authResponseDto,  "Login  Successfully");
   }

   @PostMapping("/register")
   public  ResponseEntity<ApiResponse<Boolean>>  register(@RequestBody  RegisterRequest  request)  {
       authService.registerUser(request);
       return  ResponseUtils.success(true, "User  added  successfully");
   }
}
