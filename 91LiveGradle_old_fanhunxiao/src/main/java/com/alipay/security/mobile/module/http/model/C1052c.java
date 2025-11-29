package com.alipay.security.mobile.module.http.model;

import com.alipay.security.mobile.module.p046a.C1027a;

/* renamed from: com.alipay.security.mobile.module.http.model.c */
public class C1052c extends C1050a {

    /* renamed from: h */
    public String f1159h;

    /* renamed from: i */
    public String f1160i;

    /* renamed from: j */
    public String f1161j;

    /* renamed from: k */
    public String f1162k;

    /* renamed from: l */
    public String f1163l;

    /* renamed from: m */
    public String f1164m;

    /* renamed from: n */
    public String f1165n;

    /* renamed from: o */
    public String f1166o;

    /* renamed from: p */
    public String f1167p = "";

    /* renamed from: a */
    public int mo12807a() {
        return this.f1157a ? C1027a.m1466a(this.f1159h) ? 2 : 1 : "APPKEY_ERROR".equals(this.f1158b) ? 3 : 2;
    }

    /* renamed from: b */
    public boolean mo12808b() {
        return "1".equals(this.f1161j);
    }

    /* renamed from: c */
    public String mo12809c() {
        String str = this.f1162k;
        return str == null ? "0" : str;
    }
}
