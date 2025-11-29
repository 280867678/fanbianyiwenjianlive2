package com.gen.mh.webapps.modules;

import com.gen.mh.webapps.listener.IErrorInfo;

public class ErrorInfoImpl implements IErrorInfo {
    private String appId;
    private int code;
    private String message;

    private ErrorInfoImpl(int i, String str) {
        this.code = i;
        this.message = str;
    }

    public static ErrorInfoImpl newInstance(int i, String str) {
        return new ErrorInfoImpl(i, str);
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public String getAppId() {
        return this.appId;
    }

    public void setAppInfo(String str) {
        this.appId = str;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.appId);
        String str = " | ";
        stringBuilder.append(str);
        stringBuilder.append(this.code);
        stringBuilder.append(str);
        stringBuilder.append(this.message);
        return stringBuilder.toString();
    }
}
