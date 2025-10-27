package com.example.springboot.common;

import lombok.Data;

// 这个包是为了封装返回前端的所有数据，使得前端只用调用这个接口就能获取所有请求信息

@Data
public class Result {
    private static final String SUCCESS_CODE = "200" ;
    private static final String ERROR_CODE = "-1" ;

    // 返回显示结果
    private String code;
    // 返回给前端的数据
    private Object data;
    // 返回报错信息
    private String msg;

    public static Result success() {
        Result result = new Result();
        result.setCode(SUCCESS_CODE);
        return result;
    }

    public static Result success(Object data) {
        Result result = new Result();
        result.setCode(SUCCESS_CODE);
        result.setData(data);
        return result;
    }

    public static Result error(String msg) {
        Result result = new Result();
        result.setCode(ERROR_CODE);
        result.setMsg(msg);
        return result;
    }
}
