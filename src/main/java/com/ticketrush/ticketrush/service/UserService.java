package com.ticketrush.ticketrush.service;
import com.ticketrush.ticketrush.repository.UserRepository;
import org.springframework.stereotype.Service;
@Service
public class UserService {

    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
}
