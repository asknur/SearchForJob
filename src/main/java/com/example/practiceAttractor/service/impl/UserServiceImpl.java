package com.example.practiceAttractor.service.impl;

import com.example.practiceAttractor.dto.UserDto;
import com.example.practiceAttractor.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Override
    public UserDto getSampleUser() {
        UserDto user = new UserDto();
        user.setName("Askar");
        user.setEmail("nur099@gmail.com");
        user.setPassword("12345");
        return user;

    }
}
