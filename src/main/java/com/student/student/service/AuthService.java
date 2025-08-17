package com.student.student.service;

import com.student.student.configuration.JwtTokenProvider;
import com.student.student.entity.Role;
import com.student.student.entity.User;
import com.student.student.exception.EmailAlreadyExistsException;
import com.student.student.exception.UsernameAlreadyExistsException;
import com.student.student.model.LoginDto;
import com.student.student.model.RegisterRequest;
import com.student.student.repository.RoleRepository;
import com.student.student.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

           @Autowired
   private AuthenticationManager authenticationManager;

   @Autowired
   private JwtTokenProvider jwtTokenProvider;

   @Autowired
   private UserRepository userRepository;

   @Autowired
   private PasswordEncoder passwordEncoder;

   @Autowired
   private RoleRepository roleRepository;

   public String login(LoginDto loginDto) {

               // 01 - AuthenticationManager is used to authenticate the user
               Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                       loginDto.getUsername(),
               loginDto.getPassword()
       ));

               /* 02 - SecurityContextHolder is used to allows the rest of the application to know
       that the user is authenticated and can use user data from Authentication object */
               SecurityContextHolder.getContext().setAuthentication(authentication);

       // 03 - Generate the token based on username and secret key
               String token = jwtTokenProvider.generateToken(authentication);

       // 04 - Return the token to controller
               return token;
   }

           public void registerUser(RegisterRequest request) {
               if(userRepository.existsByUsername(request.getUsername())) {
                   throw new UsernameAlreadyExistsException("Username is already taken");
       }

               if(userRepository.existsByEmail(request.getEmail())) {
                   throw new EmailAlreadyExistsException("Email already registered");
       }

               User user = new User();
       user.setName(request.getName());
               user.setUsername(request.getUsername());
               user.setEmail(request.getEmail());
               user.setPassword(passwordEncoder.encode(request.getPassword()));

               Role role = roleRepository.findByName(request.getRoleName())
                       .orElseThrow(() -> new RuntimeException("Role not found"));

               user.getRoles().add(role);
       userRepository.save(user);
   }
        }
