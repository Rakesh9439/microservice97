package com.authservice.controller;


import com.authservice.dto.APIResponse;
import com.authservice.dto.UserDto;
import com.authservice.dto.UserLoginDto;
import com.authservice.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UserAuthController {

    private UserService userService;

    public UserAuthController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/register")
    public ResponseEntity<APIResponse<String>> registerUser(@RequestBody UserDto userDto){
        APIResponse<String> response = userService.registerUser(userDto);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
    }


    @PostMapping("/login")
    public ResponseEntity<APIResponse<String>> loginUser(@RequestBody UserLoginDto userLoginDto) {
       // userService.loginUser(userLoginDto);

        APIResponse<String> response = userService.loginUser(userLoginDto);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));

    }
}
