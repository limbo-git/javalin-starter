package org.example.contronller;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.openapi.*;
import org.example.dto.AuthResponse;
import org.example.dto.LoginRequest;
import org.example.dto.UserDto;
import org.example.infra.middlewares.LoginedMiddlewares;
import org.example.service.UserService;

public class UserContronller {

    public static void getUser(Context ctx) {

    }

    @OpenApi(
        summary = "Create user",
        operationId = "createauser",
        path = "/api/v1/user/creation",
        methods = HttpMethod.POST,
        tags = {"User"},
        requestBody = @OpenApiRequestBody(content = {
                @OpenApiContent(from = UserDto.class)
        }, required = true, description = "helllo"),
        responses = {
                @OpenApiResponse(status = "200")
        }
    )
    public static void createUser(Context ctx) {
        var params = ctx.bodyAsClass(UserDto.class);
        UserService.createUser(params);
        ctx.status(200);
    }

    public static void updateUser(Context ctx) {

    }

    public static void deleteUser(Context ctx) {}

    public static void listUsers(Context ctx) {}

    public static void registeRouter(Javalin app, String prefix) {
//        app.get(prefix + "/{user_id}", UserContronller::listUsers);
//        app.post(prefix +"/{user_id}", UserContronller::updateUser);
        app.post(prefix +"/creation", UserContronller::createUser);
//        app.delete(prefix +"/{user_id}", UserContronller::deleteUser);
        app.post(prefix +"/list", UserContronller::listUsers);
        LoginedMiddlewares.registeUrl(prefix + "/creation");
    }

}
