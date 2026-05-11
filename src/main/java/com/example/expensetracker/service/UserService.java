package com.example.expensetracker.service;

import com.example.expensetracker.dto.RegisterDto;
import com.example.expensetracker.entity.User;
import com.example.expensetracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


public interface UserService {

    void register(User user);

    void register(RegisterDto dto);
}
