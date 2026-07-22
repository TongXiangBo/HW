package com.sinosoft.ciri.utils;

//import io.swagger.annotations.ApiModelProperty;
//import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.MDC;

import java.io.Serializable;

public class Result<T> implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     *  value = "响应状态码",
     *  name = "code",
     *  notes = "200:成功，其他:失败
     */
    private Integer code;

    /**
    *  value = "返回对象",
    *  name = "data",
    *    notes = "JSON格式数据"
    */
    
    private T data;
/**
 * value = "错误信息",
 * name = "msg",
 * notes = "code非200时返回错误信息"
 */

    private String msg;

    /**
     * value = "链路ID",
     * name = "traceId",
     *  notes = "请求链路ID"
     */
    private String traceId;
    /**
     *  value = "执行线程ID",
     *  name = "spanId",
     *   notes = "执行线程ID"
     */


    private String spanId;
    /**
     * value = "执行服务地址",
     * name = "host",
     * notes = "执行服务地址"
     */


    private String host;
    /**
     *value = "执行服务名称",
     *name = "serviceName",
     * notes = "执行服务名称"
     */

    private String serviceName;

    public Result() {
        this.code = ResponseCode.SUCCESS.getCode();
        this.msg = "";
        this.traceId = "";
        this.spanId = "";
        this.host = "";
        this.serviceName = "";
        this.traceId = MDC.get("traceId");
        this.spanId = MDC.get("spanId");
        this.host = NetWorkUtil.getLocalIP();
        this.serviceName = NetWorkUtil.getServiceName();
    }

    public Result(T data, Integer code, String msg) {
        this.code = ResponseCode.SUCCESS.getCode();
        this.msg = "";
        this.traceId = "";
        this.spanId = "";
        this.host = "";
        this.serviceName = "";
        this.code = code;
        this.data = data;
        this.msg = msg;
        this.traceId = MDC.get("traceId");
        this.spanId = MDC.get("spanId");
        this.host = NetWorkUtil.getLocalIP();
        this.serviceName = NetWorkUtil.getServiceName();
    }

    public Integer getCode() {
        return this.code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public T getData() {
        return this.data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public void setTraceId(String traceId) {
        this.traceId = traceId;
    }

    public String getSpanId() {
        return this.spanId;
    }

    public void setSpanId(String spanId) {
        this.spanId = spanId;
    }

    public String getHost() {
        return this.host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public static <T> Result<T> success() {
        return new Result(ResponseCode.SUCCESS.getMsg(), ResponseCode.SUCCESS.getCode(), (String)null);
    }

    public static <T> Result<T> success(T data) {
        return new Result(data, ResponseCode.SUCCESS.getCode(), (String)null);
    }

    public static <T> Result<T> success(T data, String msg) {
        return new Result(data, ResponseCode.SUCCESS.getCode(), msg);
    }

    public static <T> Result<T> success(T data, Integer code) {
        return new Result(data, code, (String)null);
    }

    public static <T> Result<T> err(String msg) {
        return new Result((Object)null, ResponseCode.ERROR.getCode(), msg);
    }

    public static <T> Result<T> err(T data, String msg) {
        return new Result((Object)null, ResponseCode.ERROR.getCode(), msg);
    }

    public static <T> Result<T> err(Integer code, String msg) {
        return new Result((Object)null, code, msg);
    }

    public static <T> Result<T> err(T data, Integer code, String msg) {
        return new Result(data, code, msg);
    }

    public static boolean isSuccess(Result result) {
        if (null != result && result.getCode() == ResponseCode.SUCCESS.getCode()) {
            return null != result.getData() || !StringUtils.isNotBlank(result.getMsg());
        } else {
            return false;
        }
    }
}