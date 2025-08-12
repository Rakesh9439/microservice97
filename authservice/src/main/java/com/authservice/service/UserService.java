package com.authservice.service;

import com.authservice.dto.APIResponse;
import com.authservice.dto.UserDto;
import com.authservice.dto.UserLoginDto;

public interface UserService {

    APIResponse<String> registerUser(UserDto userDto);

    APIResponse<String> loginUser(UserLoginDto userLoginDto);
}
