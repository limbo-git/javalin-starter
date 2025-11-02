package org.example.contronller;

import com.mysql.cj.util.StringUtils;
import io.javalin.Javalin;
import io.javalin.http.Context;
import org.example.infra.middlewares.LoginedMiddlewares;

import java.util.Arrays;


public class AuthContronller {

    public static final String[] witheList = {
            "/pwd_login",
            "/sso_login",
            "/wechat_login",
            "/loged"
    };

    // 密码登陆
    public static void pwdLogin(Context ctx) {
    }

    // sso登陆
    public static void ssoLogin(Context ctx) {

    }

    // 微信登陆
    public static void wechatLogin(Context ctx) {

    }

    public static void logout(Context ctx) {

    }

    // 返回是否 已经登陆
    public static Boolean logined(Context ctx) {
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
