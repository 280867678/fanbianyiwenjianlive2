package com.alipay.security.mobile.module.http.model;

import com.alipay.security.mobile.module.p325a.C2654a;

/* renamed from: com.alipay.security.mobile.module.http.model.c */
/* loaded from: classes.dex */
public class C2680c extends C2678a {

    /* renamed from: c */
    public String f9061c;

    /* renamed from: d */
    public String f9062d;

    /* renamed from: e */
    public String f9063e;

    /* renamed from: f */
    public String f9064f;

    /* renamed from: g */
    public String f9065g;

    /* renamed from: h */
    public String f9066h;

    /* renamed from: i */
    public String f9067i;

    /* renamed from: j */
    public String f9068j;

    /* renamed from: k */
    public String f9069k = "";

    /* renamed from: a */
    public int m35209a() {
        return this.f9059a ? C2654a.m35321a(this.f9061c) ? 2 : 1 : "APPKEY_ERROR".equals(this.f9060b) ? 3 : 2;
    }

    /* renamed from: b */
    public boolean m35208b() {
        return "1".equals(this.f9063e);
    }

    /* renamed from: c */
    public String m35207c() {
        String str = this.f9064f;
        return str == null ? "0" : str;
    }
}
