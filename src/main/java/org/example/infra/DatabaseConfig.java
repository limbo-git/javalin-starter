package org.example.infra;

import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.core.statement.SqlLogger;
import org.jdbi.v3.core.statement.StatementContext;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.time.temporal.ChronoUnit;

public class DatabaseConfig {
    private static Jdbi jdbi;
    private static String dbType;

    private static void initializeDatabase(Jdbi jdbi) {
        jdbi.useHandle(handle -> {
            handle.execute("""
                        CREATE TABLE users (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            username VARCHAR(50) UNIQUE NOT NULL,
                            password VARCHAR(100) NOT NULL,
                            email VARCHAR(100),
                            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                        )
                    """);

            handle.execute("""
                        CREATE TABLE user_tokens (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            user_id BIGINT NOT NULL,
                            token VARCHAR(36) UNIQUE NOT NULL,
                            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                            expires_at TIMESTAMP NOT NULL,
                            is_active BOOLEAN DEFAULT TRUE
                        )
                    """);
        });
    }

    public static void initialize(Properties props) {
//        Properties props = loadProperties();
        dbType = props.getProperty("database.type", "h2");

        String url, username, password;

        if ("mysql".equalsIgnoreCase(dbType)) {
            url = props.getProperty("mysql.url");
            username = props.getProperty("mysql.username");
            password = props.getProperty("mysql.password");
        } else {
            url = props.getProperty("h2.url");
            username = props.getProperty("h2.username");
            password = props.getProperty("h2.password");
        }

        jdbi = Jdbi.create(url, username, password)
                .setSqlLogger(new SqlLogger() {
                    @Override
                    public void logAfterExecution(StatementContext context) {
                        System.out.printf("[SQL] %s [%d ms]%n",
                                context.getRenderedSql(),
                                context.getElapsedTime(ChronoUnit.MILLIS));
                    }
                });
        initializeDatabase(jdbi);

    }

    public static Jdbi getJdbi() {
        if (jdbi == null) {
            throw new IllegalStateException("Jdbi未初始化，请先调用initialize()方法");
        }
        return jdbi;
    }

    public static boolean isUsingMysql() {
        return dbType.equalsIgnoreCase("mysql");
    }

}