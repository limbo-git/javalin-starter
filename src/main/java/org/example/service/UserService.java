package org.example.service;

import io.javalin.http.Context;
import org.example.dto.UserDto;
import org.example.infra.DatabaseConfig;
import org.example.repository.UserRepository;
import org.example.repository.entity.User;

public class UserService {

    public static void createUser(UserDto userDto) {
        DatabaseConfig.getJdbi().useHandle(handle -> {
            User user = new User();
            user.setUsername(userDto.getUsername());
            user.setPassword(userDto.getPassword());
            user.setEmail("");
            UserRepository.createUser(handle, user);
        });
    }

}
