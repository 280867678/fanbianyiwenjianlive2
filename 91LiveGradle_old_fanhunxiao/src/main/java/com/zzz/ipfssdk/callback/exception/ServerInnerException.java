package com.zzz.ipfssdk.callback.exception;

public class ServerInnerException extends Exception {
    public ServerInnerException() {
        super("服务器内部错误 http response 500");
    }
}
