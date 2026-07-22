package com.sinosoft.ciri.utils;


public enum ResponseCode {
    SUCCESS(200, "成功"),
    BAD_REQUEST(400, "错误的请求"),
    UNAUTHORIZED(401, "未经授权"),
    NOT_FOUND(404, "没有找到资源"),
    METHOD_NOT_ALLOWED(405, "不支持当前请求类型"),
    TOO_MANY_REQUESTS(429, "请求超过次数限制"),
    ERROR(500, "内部服务错误"),
    BAD_GATEWAY(502, "网关错误"),
    GATEWAY_TIMEOUT(504, "网关超时"),
    VALIDATIONERROR(505, "数据验证错误"),
    SERVICE_INVOCATION_ERROR(506, "服务调用失败"),
    JWT_BASIC_INVALID(40000, "无效的基本身份验证令牌！"),
    JWT_TOKEN_EXPIRED(40001, "会话超时，请重新登录！"),
    JWT_SIGNATURE(40002, "不合法的token，请认真比对 token的签名"),
    JWT_ILLEGAL_ARGUMENT(40003, "缺少token参数"),
    JWT_GEN_TOKEN_FAIL(40004, "生成token失败"),
    JWT_PARSER_TOKEN_FAIL(40005, "解析用户身份错误，请重新登录！"),
    JWT_USER_INVALID(40006, "用户名或密码错误"),
    JWT_USER_ENABLED(40007, "用户已经被禁用！");

    private int code;
    private String msg;

    private ResponseCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public int getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.msg;
    }

    public ResponseCode build(String msg, Object... param) {
        this.msg = String.format(msg, param);
        return this;
    }

    public ResponseCode param(Object... param) {
        this.msg = String.format(this.msg, param);
        return this;
    }
}