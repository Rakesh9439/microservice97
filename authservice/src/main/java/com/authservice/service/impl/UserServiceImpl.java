package com.authservice.service.impl;

import com.authservice.constant.Role;
import com.authservice.dto.APIResponse;
import com.authservice.dto.UserDto;
import com.authservice.dto.UserLoginDto;
import com.authservice.entity.User;
import com.authservice.repository.UserRepository;
import com.authservice.service.JWTService;
import com.authservice.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
public class UserServiceImpl implements UserService {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;
    private JWTService jwtService;

    private AuthenticationManager authenticationManager;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JWTService jwtService, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @Override
    public APIResponse<String> registerUser(UserDto userDto) {


        // Check for existing username
        if (userRepository.existsByUsername(userDto.getUsername())) {
            APIResponse<String> response = new APIResponse<>();
            response.setMessage("Registration failed");
            response.setStatus(500);
            response.setTimestamp(LocalDateTime.now());
            response.setData("User with usename exists");
            return response;
        }


        // Check for existing email
        if (userRepository.existsByEmail(userDto.getEmail())) {
            APIResponse<String> response = new APIResponse<>();
            response.setMessage("Registration failed");
            response.setStatus(500);
            response.setTimestamp(LocalDateTime.now());
            response.setData("User with email id Exists");
            return response;
        }

        //  Register new user

        String encryptedPassword = passwordEncoder.encode(userDto.getPassword());
        User user = new User();
        BeanUtils.copyProperties(userDto, user);
        user.setPassword(encryptedPassword);
        user.setRole(Role.ROLE_USER);
        User savedUser = userRepository.save(user);


        // if (savedUser==null) {
        // custom exception


        // Handle if saving fails
        if (savedUser == null) {
            throw new RuntimeException("User registration failed"); // Or use a custom exception
        }

        // finaliy save the user and return response as APIResponse


        APIResponse<String> response = new APIResponse<>();
        response.setMessage("Registration Done");
        response.setStatus(201);
        response.setTimestamp(LocalDateTime.now());
        response.setData("User is registered");

        return response;


    }

    @Override
    public APIResponse<String> loginUser(UserLoginDto userLoginDto) {

        APIResponse<String> response = new APIResponse<>();
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            userLoginDto.getEmail(),
                            userLoginDto.getPassword()
                    )
            );

            if (authentication.isAuthenticated()) {

               String jwtToken =  jwtService.generateToken(userLoginDto.getEmail(),
                        authentication.getAuthorities().iterator().next().getAuthority());


                response.setMessage("Login successful");
                response.setStatus(200);
                response.setTimestamp(LocalDateTime.now());
                // response.setData("User authenticated successfully");
                response.setData(jwtToken);
                return response;

            }
        }

        catch (ArithmeticException e) {
            e.printStackTrace();
        }

        response.setStatus(401);
        response.setMessage("Failed");
        response.setData("Unauthorized Access");
        return response;

    }
}
