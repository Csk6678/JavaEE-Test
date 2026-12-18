package com.csk.emp.exception;

import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 全局异常处理：把业务异常统一转换为 JSON 响应
 *
 * @author 陈绍坤
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /** 参数/业务校验异常 -> code 400 */
    @ExceptionHandler(IllegalArgumentException.class)
    public Map<String, Object> handleIllegalArgument(IllegalArgumentException e) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("code", 400);
        result.put("msg", e.getMessage());
        result.put("data", null);
        return result;
    }

    /** 请求体缺失或 JSON 格式错误 -> code 400 */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public Map<String, Object> handleNotReadable(HttpMessageNotReadableException e) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("code", 400);
        result.put("msg", "请求体缺失或 JSON 格式错误");
        result.put("data", null);
        return result;
    }

    /** 其他未知异常 -> code 500 */
    @ExceptionHandler(Exception.class)
    public Map<String, Object> handleException(Exception e) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("code", 500);
        result.put("msg", "服务器内部错误：" + e.getMessage());
        result.put("data", null);
        return result;
    }
}