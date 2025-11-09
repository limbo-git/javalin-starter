package org.example.app;

import io.javalin.Javalin;
import io.javalin.http.NotFoundResponse;
import io.javalin.http.staticfiles.Location;
import io.javalin.openapi.plugin.OpenApiPlugin;
import io.javalin.openapi.plugin.redoc.ReDocPlugin;
import io.javalin.openapi.plugin.swagger.SwaggerPlugin;
import io.javalin.plugin.bundled.DevLoggingPlugin;
import org.example.contronller.AuthContronller;
import org.example.contronller.UserContronller;
import org.example.infra.ConfigLoader;
import org.example.infra.DatabaseConfig;
import org.example.infra.middlewares.LoginedMiddlewares;
import org.example.infra.result.BaseResult;

public class WebServer {

    public static void main(String[] args) {
        var props = ConfigLoader.loadProperties();
        // 初始化数据库
        DatabaseConfig.initialize(props);
        LoginedMiddlewares.initialize();

        // 创建Javalin应用
        Javalin app = Javalin.create(config -> {
//            config.staticFiles.add("/public", Location.CLASSPATH);
            config.registerPlugin(new OpenApiPlugin(openApiPluginConfiguration -> {
                openApiPluginConfiguration.withDefinitionConfiguration((version, definitionConfiguration) -> {
                    definitionConfiguration.withSecurity((securityConfiguration) -> {
                        securityConfiguration.withBearerAuth("bearerAuth");
                    });
                });

            }));
            config.registerPlugin(new SwaggerPlugin());
            config.registerPlugin(new ReDocPlugin());
            config.registerPlugin(new DevLoggingPlugin());
//            config.plugins.enableDevLogging();
        });

        LoginedMiddlewares.mountOn(app);
        AuthContronller.registeRouter(app, "/api/v1/auth");
        UserContronller.registeRouter(app, "/api/v1/user");

        // 异常处理
        app.exception(NotFoundResponse.class, (e, ctx) -> {
            ctx.status(404).json(new BaseResult<Object>().setCode(404).setMsg(e.getMessage()));
        });

        app.exception(Exception.class, (e, ctx) -> {
            e.printStackTrace();
            ctx.status(500).json(new BaseResult<Object>().setCode(500).setMsg("服务器内部错误: " + e.getMessage()));
        });

        // 启动应用
        app.start(8080);
        System.out.println("应用已启动: http://localhost:8080");

    }
}
