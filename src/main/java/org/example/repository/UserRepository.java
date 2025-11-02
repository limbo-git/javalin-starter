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

    private static void initializeTables(Handle handle) {
        // 根据数据库类型创建表
        String createTableSql = """
                CREATE TABLE IF NOT EXISTS users (
                    id BIGINT AUTO_INCREMENT PRIMARY KEY,
                    username VARCHAR(100) UNIQUE NOT NULL,
                    password VARCHAR(100) UNIQUE NOT NULL
                )
                """;
            handle.execute(createTableSql);
    }

    // 用户行映射器
    private static class UserMapper implements RowMapper<User> {
        @Override
        public User map(ResultSet rs, StatementContext ctx) throws SQLException {
            User user = new User();
            user.setId(rs.getLong("id"));
            user.setUsername(rs.getString("namename"));
            user.setPassword(rs.getString("password"));
//            user.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
            return user;
        }
    }

    public static List<User> findAll(Handle handle) {
        return handle.createQuery("SELECT * FROM users ORDER BY id")
                .map(new UserMapper())
                .list();
    }

    public static Optional<User> findById(Handle handle, Long id) {
            return handle.createQuery("SELECT * FROM users WHERE id = :id")
                    .bind("id", id)
                    .map(new UserMapper())
                    .findOne();
    }

    public static Long create(Handle handle, User user) {
        return handle.createUpdate("INSERT INTO users (username, password) VALUES (:username, :password)")
                .bind("username", user.getUsername())
                .bind("password", user.getPassword())
                .executeAndReturnGeneratedKeys("id")
                .mapTo(Long.class)
                .one();
    }

    public static int update(Handle handle, User user) {
        return handle.createUpdate("UPDATE users SET name = :username, email = :password WHERE id = :id")
                .bind("id", user.getId())
                .bind("username", user.getUsername())
                .bind("password", user.getPassword())
                .execute();
    }

    public static int delete(Handle handle, Long id) {
        return handle.createUpdate("DELETE FROM users WHERE id = :id")
                .bind("id", id)
                .execute();

    }
}