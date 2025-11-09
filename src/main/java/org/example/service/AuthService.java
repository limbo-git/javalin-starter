package org.example.service;

import org.example.dto.AuthResponse;
import org.example.infra.DatabaseConfig;
import org.example.repository.UserRepository;
import org.example.repository.UserTokenRepository;
import org.example.repository.entity.User;
import org.example.repository.entity.UserToken;

import java.sql.Timestamp;
import java.util.UUID;

public class AuthService {

    public static AuthResponse login(String username, String password) {
        return DatabaseConfig.getJdbi().withHandle(handle -> {
            User user = UserRepository.findByUsername(handle, username);

            if (user == null) {
                return new AuthResponse(false, "用户不存在");
            }

            if (!user.getPassword().equals(password)) {
                return new AuthResponse(false, "密码错误");
            }

            // 生成token
            String token = UUID.randomUUID().toString();
            Timestamp expiresAt = new Timestamp(System.currentTimeMillis() + (24 * 60 * 60 * 1000)); // 24小时过期

            UserToken userToken = new UserToken(user.getId(), token, expiresAt);
            UserTokenRepository.saveToken(handle, userToken);

            // 返回用户信息时移除密码
            user.setPassword(null);
            return new AuthResponse(true, "登录成功", token, user);
        });
    }

    public static boolean logout(String token) {
        return DatabaseConfig.getJdbi().withHandle(handle -> {
            UserToken userToken = UserTokenRepository.findValidToken(handle, token);
            if (userToken != null) {
                UserTokenRepository.invalidateToken(handle, token);
                return true;
            }
            return false;
        });

    }

    public static User validateToken(String token) {
        return DatabaseConfig.getJdbi().withHandle(handle -> {
            UserToken userToken = UserTokenRepository.findValidToken(handle, token);
            if (userToken != null) {
                return UserRepository.findById(handle, userToken.getUserId());
            }
            return null;
        });

    }

    public void cleanupTokens() {
        DatabaseConfig.getJdbi().useHandle(handle -> {
            UserTokenRepository.cleanupExpiredTokens(handle);
        });
    }

}
