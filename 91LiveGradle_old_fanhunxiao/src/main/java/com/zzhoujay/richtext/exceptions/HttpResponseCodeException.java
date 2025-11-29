package com.zzhoujay.richtext.exceptions;

public class HttpResponseCodeException extends RuntimeException {
    public HttpResponseCodeException(int i) {
        super("Http Response Code is :" + i);
    }
}
