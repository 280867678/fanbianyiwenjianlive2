package com.gen.mh.webapps.listener;

public interface IErrorInfo {
    String getAppId();

    int getCode();

    String getMessage();

    void setAppInfo(String str);

    String toString();
}
