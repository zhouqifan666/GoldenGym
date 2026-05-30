package com.goldengym.common;

import lombok.Data;

/**
 * 统一响应体，封装所有接口的返回结果
 * @param <T> 响应数据类型
 */
@Data
public class Result<T> {
    /** 状态码，200表示成功，其他表示失败 */
    private Integer code;
    /** 响应消息 */
    private String message;
    /** 响应数据 */
    private T data;

    /**
     * 返回成功响应，携带数据
     * @param data 响应数据
     * @return 成功的Result对象
     */
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage("success");
        result.setData(data);
        return result;
    }

    /**
     * 返回成功响应，无数据
     * @return 成功的Result对象
     */
    public static <T> Result<T> success() {
        return success(null);
    }

    /**
     * 返回失败响应，默认状态码400
     * @param message 错误消息
     * @return 失败的Result对象
     */
    public static <T> Result<T> fail(String message) {
        Result<T> result = new Result<>();
        result.setCode(400);
        result.setMessage(message);
        return result;
    }

    /**
     * 返回失败响应，自定义状态码
     * @param code 错误状态码
     * @param message 错误消息
     * @return 失败的Result对象
     */
    public static <T> Result<T> fail(Integer code, String message) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMessage(message);
        return result;
    }
}
