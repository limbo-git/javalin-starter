package org.example.repository;

import org.example.repository.entity.UserToken;
import org.jdbi.v3.core.Handle;

public class UserTokenRepository {

    public static void saveToken(Handle handle, UserToken token) {
        handle.createUpdate("INSERT INTO user_tokens (user_id, token, expires_at, is_active) VALUES (:userId, :token, :expiresAt, :isActive)")
                .bind("userId", token.getUserId())
                .bind("token", token.getToken())
                .bind("expiresAt", token.getExpiresAt())
                .bind("isActive", token.getIsActive())
                .execute();
    }

    public static UserToken findValidToken(Handle handle, String token) {
            return handle.createQuery("SELECT id, user_id, token, created_at, expires_at, is_active FROM user_tokens WHERE token = :token AND is_active = TRUE AND expires_at > CURRENT_TIMESTAMP")
                    .bind("token", token)
                    .mapToBean(UserToken.class)
                    .findOne()
                    .orElse(null);
    }

    public static void invalidateToken(Handle handle, String token) {
            handle.createUpdate("UPDATE user_tokens SET is_active = FALSE WHERE token = :token")
                    .bind("token", token)
                    .execute();
    }

    public static void cleanupExpiredTokens(Handle handle) {
        handle.createUpdate("DELETE FROM user_tokens WHERE expires_at <= CURRENT_TIMESTAMP")
                .execute();
    }
}
