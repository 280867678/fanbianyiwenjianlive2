package com.pm.liquidlink.model;

/* loaded from: classes3.dex */
public class Error {

    /* renamed from: a */
    private int f600a;

    /* renamed from: b */
    private String f601b;

    public Error(int i, String str) {
        this.f600a = i;
        this.f601b = str;
    }

    public String toString() {
        return "Error{errorCode=" + this.f600a + ", errorMsg='" + this.f601b + "'}";
    }
}
