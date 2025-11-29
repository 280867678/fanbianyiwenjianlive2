package com.alipay.security.mobile.module.http.model;

import com.alipay.security.mobile.module.p017a.C1081a;

/* renamed from: com.alipay.security.mobile.module.http.model.c */
/* loaded from: classes.dex */
public class C1107c extends C1105a {

    /* renamed from: c */
    public static final int f776c = 1;

    /* renamed from: d */
    public static final int f777d = 2;

    /* renamed from: e */
    public static final int f778e = 3;

    /* renamed from: f */
    public static final String f779f = "APPKEY_ERROR";

    /* renamed from: g */
    public static final String f780g = "SUCCESS";

    /* renamed from: h */
    public String f781h;

    /* renamed from: i */
    public String f782i;

    /* renamed from: j */
    public String f783j;

    /* renamed from: k */
    public String f784k;

    /* renamed from: l */
    public String f785l;

    /* renamed from: m */
    public String f786m;

    /* renamed from: n */
    public String f787n;

    /* renamed from: o */
    public String f788o;

    /* renamed from: p */
    public String f789p = "";

    /* renamed from: a */
    public int m1779a() {
        return this.f774a ? C1081a.m1891a(this.f781h) ? 2 : 1 : f779f.equals(this.f775b) ? 3 : 2;
    }

    /* renamed from: b */
    public boolean m1778b() {
        return "1".equals(this.f783j);
    }

    /* renamed from: c */
    public String m1777c() {
        String str = this.f784k;
        return str == null ? "0" : str;
    }
}
