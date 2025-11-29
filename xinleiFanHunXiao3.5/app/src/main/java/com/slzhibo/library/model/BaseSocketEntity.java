package com.slzhibo.library.model;

/* loaded from: classes6.dex */
public class BaseSocketEntity<T> {
    private T businessData;
    private String messageType;

    /* renamed from: r */
    private String f3085r;

    /* renamed from: s */
    private String f3086s;

    /* renamed from: t */
    private String f3087t;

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
        this.f3085r = str;
    }

    public String getRandomStr() {
        return this.f3085r;
    }

    public void setTimestampStr(String str) {
        this.f3087t = str;
    }

    public String getTimestampStr() {
        return this.f3087t;
    }

    public void setSign(String str) {
        this.f3086s = str;
    }

    public String getSign() {
        return this.f3086s;
    }
}
