package org.example.contronller;

import com.mysql.cj.util.StringUtils;
import io.javalin.Javalin;
import io.javalin.http.Context;
import io.javalin.openapi.*;
import org.example.dto.AuthResponse;
import org.example.dto.LoginRequest;
import org.example.dto.UserDto;
import org.example.infra.middlewares.LoginedMiddlewares;
import org.example.repository.entity.User;
import org.example.service.AuthService;

import java.util.Arrays;


public class AuthContronller {

    public static final String[] witheList = {
            "/pwd_login",
            "/sso_login",
            "/wechat_login",
            "/loged"
    };

    @OpenApi(
            summary = "login",
            operationId = "login",
            path = "/api/v1/auth/pwd_login",
            methods = HttpMethod.POST,
            tags = {"Auth"},
            requestBody = @OpenApiRequestBody(content = {
                    @OpenApiContent(from = LoginRequest.class)
            }, required = true, description = "helllo"),
            responses = {
                    @OpenApiResponse(status = "200", content = {
                            @OpenApiContent(from = AuthResponse.class)
                    })
            }
    )
    // 密码登陆
    public static void pwdLogin(Context ctx) {
        var params = ctx.bodyAsClass(LoginRequest.class);
        ctx.json(AuthService.login(params.getUsername(), params.getPassword()));
    }

    // sso登陆
    public static void ssoLogin(Context ctx) {

    }

    // 微信登陆
    public static void wechatLogin(Context ctx) {

    }

    public static void logout(Context ctx) {

    }


    @OpenApi(
            summary = "logined",
            operationId = "logined",
            path = "/api/v1/auth/logined",
            methods = HttpMethod.GET,
            tags = {"Auth"},
            security = {@OpenApiSecurity(name="bearerAuth")},
            responses = {
                    @OpenApiResponse(status = "200", content = {
                            @OpenApiContent(from = AuthResponse.class)
                    })
            }
    )
    public static Boolean logined(Context ctx) {

        ctx.json(ctx.attribute("user"));
        return true;
    }

    public static void registeRouter(Javalin app, String prefix) {
        app.post(prefix + "/pwd_login", AuthContronller::pwdLogin);
        app.post(prefix + "/sso_login", AuthContronller::ssoLogin);
        app.post(prefix + "/wechat_login", AuthContronller::wechatLogin);
        app.get(prefix + "/logout", AuthContronller::logout);
        app.get(prefix + "/logined", AuthContronller::logined);
        LoginedMiddlewares.registeUrl(prefix + "/pwd_login");
        LoginedMiddlewares.registeUrl(prefix + "/sso_login");
        LoginedMiddlewares.registeUrl(prefix + "/wechat_login");
    }

}
