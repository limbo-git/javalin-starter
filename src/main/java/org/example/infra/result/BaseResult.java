package org.example.infra.result;

import io.javalin.openapi.*;

@OpenApiByFields(

)
public class BaseResult<T> {

//    public final int SUCC_CODE = 0;
//    public final String SUCC_MSG = "成功";

    private int errCode;
    private String errMsg;
    private T data;

    public BaseResult() {}

    public BaseResult(T data) {
        this.setData(data);
        this.setCode(0);
        this.setMsg("成功");
    }

    public int getCode() {
        return errCode;
    }

    public BaseResult<T> setCode(int errCode) {
        this.errCode = errCode;
        return this;
    }

    public String getMsg() {
        return errMsg;
    }

    public BaseResult<T> setMsg(String errMsg) {
        this.errMsg = errMsg;
        return this;
    }

    public T getData() {
        return data;
    }

    public BaseResult<T> setData(T data) {
        this.data = data;
        return this;
    }
}
