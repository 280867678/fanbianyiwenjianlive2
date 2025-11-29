package com.tomatolive.library.model;

/* loaded from: classes5.dex */
public class BaseSocketEntity<T> {
    private T businessData;
    private String messageType;

    /* renamed from: r */
    private String f48985r;

    /* renamed from: s */
    private String f48986s;

    /* renamed from: t */
    private String f48987t;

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
        this.f48985r = str;
    }

    public String getRandomStr() {
        return this.f48985r;
    }

    public void setTimestampStr(String str) {
        this.f48987t = str;
    }

    public String getTimestampStr() {
        return this.f48987t;
    }

    public void setSign(String str) {
        this.f48986s = str;
    }

    public String getSign() {
        return this.f48986s;
    }
}
