package com.pm.liquidlink.model;

/* loaded from: classes3.dex */
public class Error {

    /* renamed from: a  reason: collision with root package name */
    private int f644a;

    /* renamed from: b  reason: collision with root package name */
    private String f645b;

    public Error(int i, String str) {
        this.f644a = i;
        this.f645b = str;
    }

    public String toString() {
        return "Error{errorCode=" + this.f644a + ", errorMsg='" + this.f645b + "'}";
    }
}
