package com.slzhibo.library.model;

public class BaseSocketEntity<T> {
    private T businessData;
    private String messageType;

    /* renamed from: r */
    private String f1873r;

    /* renamed from: s */
    private String f1874s;

    /* renamed from: t */
    private String f1875t;

    public String getMessageType() {
        String str = this.messageType;
        return str == null ? "" : str;
    }

    public void setMessageType(String str) {
        this.messageType = str;
    }

    public T getBusinessData() {
        return this.businessData;
    }

    public void setBusinessData(T t) {
        this.businessData = t;
    }

    public void setRandomStr(String str) {
        this.f1873r = str;
    }

    public String getRandomStr() {
        return this.f1873r;
    }

    public void setTimestampStr(String str) {
        this.f1875t = str;
    }

    public String getTimestampStr() {
        return this.f1875t;
    }

    public void setSign(String str) {
        this.f1874s = str;
    }

    public String getSign() {
        return this.f1874s;
    }
}
