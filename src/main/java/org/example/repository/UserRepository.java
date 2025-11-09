package org.example.repository;

import org.jdbi.v3.core.Handle;
import org.jdbi.v3.core.mapper.RowMapper;
import org.jdbi.v3.core.statement.StatementContext;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import org.example.repository.entity.User;


public class UserRepository {

    public static User findByUsername(Handle handle, String username) {
        return handle.createQuery("SELECT id, username, password, email, created_at FROM users WHERE username = :username")
                .bind("username", username)
                .mapToBean(User.class)
                .findOne()
                .orElse(null);
    }

    public static User findById(Handle handle, Long id) {
        return handle.createQuery("SELECT id, username, password, email, created_at FROM users WHERE id = :id")
                .bind("id", id)
                .mapToBean(User.class)
                .findOne()
                .orElse(null);
    }

    public static Long createUser(Handle handle, User user) {
        return handle.createUpdate("INSERT INTO users (username, password, email) VALUES (:username, :password, :email)")
                .bind("username", user.getUsername())
                .bind("password", user.getPassword())
                .bind("email", user.getEmail())
                .executeAndReturnGeneratedKeys("id")
                .mapTo(Long.class)
                .one();
    }
}