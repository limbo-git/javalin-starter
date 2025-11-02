package org.example.contronller;

import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.openapi.OpenApi;
import org.example.infra.middlewares.LoginedMiddlewares;

public class UserContronller {

    public static void getUser(Context ctx) {

    }

    public static void createUser(Context ctx) {

    }

    public static void updateUser(Context ctx) {

    }

    public static void deleteUser(Context ctx) {}

    public static void listUsers(Context ctx) {}

    public static void registeRouter(Javalin app, String prefix) {
        app.get(prefix + "/{user_id}", UserContronller::listUsers);
        app.post(prefix +"/{user_id}", UserContronller::updateUser);
        app.post(prefix +"/creataion", UserContronller::createUser);
        app.delete(prefix +"/{user_id}", UserContronller::deleteUser);
        app.post(prefix +"/list", UserContronller::listUsers);
    }

}
