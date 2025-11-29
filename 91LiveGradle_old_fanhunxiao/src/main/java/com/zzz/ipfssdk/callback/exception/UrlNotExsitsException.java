package com.zzz.ipfssdk.callback.exception;

public class UrlNotExsitsException extends Exception {
    public UrlNotExsitsException() {
        super("页面不存在 http response 404");
    }
}
