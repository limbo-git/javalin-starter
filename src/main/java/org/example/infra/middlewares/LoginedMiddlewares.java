package org.example.infra.middlewares;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import io.javalin.Javalin;
import org.example.infra.result.BaseResult;

public class LoginedMiddlewares {

    private static List<String> urlWitheList;

    public static void initialize() {
        urlWitheList = new ArrayList<String>();
    }

    public static void registeUrl(String url) {
        urlWitheList.add(url);
    }

    public static void mountOn(Javalin app) {
        app.before("/api/v1/*", ctx -> {
            var path = ctx.path();

            boolean inWitheList = Arrays.stream(urlWitheList.toArray())
                    .anyMatch(url -> url.equals(path));
            if (!inWitheList) {
                var token = ctx.header("Authorization");
                if ((token == null) || (token.isEmpty())) {
                    ctx.status(403).json(
                            new BaseResult<Object>().setCode(403)
                                    .setMsg("你还没登陆")
                    );
                } else {
//                    加载登陆用户
                }
            }

        });
    }

}
