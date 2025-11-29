package com.one.cucumber.retrofit;

/* loaded from: classes4.dex */
public class ServerException extends RuntimeException {
    public int code;

    public ServerException(int i, String str) {
        super(str);
        this.code = i;
    }
}
