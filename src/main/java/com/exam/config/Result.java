package com.exam.config;

public class Result<T> {
    private int code;
    private String msg;
    private T data;
    
    // Constructors
    public Result() {
    }
    
    public Result(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }
    
    // Getter methods
    public int getCode() {
        return code;
    }
    
    public String getMsg() {
        return msg;
    }
    
    public T getData() {
        return data;
    }
    
    // Setter methods
    public void setCode(int code) {
        this.code = code;
    }
    
    public void setMsg(String msg) {
        this.msg = msg;
    }
    
    public void setData(T data) {
        this.data = data;
    }
    
    // Static factory methods
    public static <T> Result<T> success(String msg, T data) {
        return new Result<>(200, msg, data);
    }
    
    public static <T> Result<T> success(String msg) {
        return new Result<>(200, msg, null);
    }
    
    public static <T> Result<T> error(int code, String msg) {
        return new Result<>(code, msg, null);
    }
    
    public static <T> Result<T> error(String msg) {
        return new Result<>(400, msg, null);
    }
    
    // toString method
    @Override
    public String toString() {
        return "Result{" +
                "code=" + code +
                ", msg='" + msg + '\'' +
                ", data=" + data +
                '}';
    }
}
