package com.qq.e.comm.util;

/* loaded from: classes6.dex */
public class AdError {

    /* renamed from: a  reason: collision with root package name */
    private int f4109a;

    /* renamed from: b  reason: collision with root package name */
    private String f4110b;

    public AdError() {
    }

    public AdError(int i, String str) {
        this.f4109a = i;
        this.f4110b = str;
    }

    public int getErrorCode() {
        return this.f4109a;
    }

    public String getErrorMsg() {
        return this.f4110b;
    }
}
