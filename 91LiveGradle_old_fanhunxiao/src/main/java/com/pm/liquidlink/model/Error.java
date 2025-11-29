package com.pm.liquidlink.model;

/* renamed from: com.pm.liquidlink.model.Error */
public class Error {

    /* renamed from: a */
    private int f1805a;

    /* renamed from: b */
    private String f1806b;

    public Error(int i, String str) {
        this.f1805a = i;
        this.f1806b = str;
    }

    public String toString() {
        return "Error{errorCode=" + this.f1805a + ", errorMsg='" + this.f1806b + '\'' + '}';
    }
}
