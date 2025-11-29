package com.gen.p172mh.webapps.modules;

import com.gen.p172mh.webapps.listener.IErrorInfo;

/* renamed from: com.gen.mh.webapps.modules.a */
/* loaded from: classes4.dex */
public class C5751a implements IErrorInfo {

    /* renamed from: a */
    private int f16765a;

    /* renamed from: b */
    private String f16766b;

    /* renamed from: c */
    private String f16767c;

    private C5751a(int i, String str) {
        this.f16765a = i;
        this.f16766b = str;
    }

    /* renamed from: a */
    public static C5751a m51518a(int i, String str) {
        return new C5751a(i, str);
    }

    @Override // com.gen.p172mh.webapps.listener.IErrorInfo
    public int getCode() {
        return this.f16765a;
    }

    @Override // com.gen.p172mh.webapps.listener.IErrorInfo
    public String getMessage() {
        return this.f16766b;
    }

    @Override // com.gen.p172mh.webapps.listener.IErrorInfo
    public String getAppId() {
        return this.f16767c;
    }

    @Override // com.gen.p172mh.webapps.listener.IErrorInfo
    public void setAppInfo(String str) {
        this.f16767c = str;
    }

    @Override // com.gen.p172mh.webapps.listener.IErrorInfo
    public String toString() {
        return this.f16767c + " | " + this.f16765a + " | " + this.f16766b;
    }
}
