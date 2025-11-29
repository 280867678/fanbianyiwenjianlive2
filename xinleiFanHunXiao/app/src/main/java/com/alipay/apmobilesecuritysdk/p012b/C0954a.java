package com.alipay.apmobilesecuritysdk.p012b;

import com.alipay.security.mobile.module.http.C1104d;
import com.alipay.security.mobile.module.p017a.C1081a;

/* renamed from: com.alipay.apmobilesecuritysdk.b.a */
/* loaded from: classes.dex */
public final class C0954a {

    /* renamed from: b */
    private static C0954a f191b = new C0954a();

    /* renamed from: a */
    private int f192a = 0;

    /* renamed from: a */
    public static C0954a m2532a() {
        return f191b;
    }

    /* renamed from: a */
    public final void m2531a(int i) {
        this.f192a = i;
    }

    /* renamed from: b */
    public final int m2530b() {
        return this.f192a;
    }

    /* renamed from: c */
    public final String m2529c() {
        String a = C1104d.m1911a();
        if (C1081a.m2014b(a)) {
            return a;
        }
        int i = this.f192a;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "https://mobilegw.alipay.com/mgw.htm" : "http://mobilegw.aaa.alipay.net/mgw.htm" : "http://mobilegw-1-64.test.alipay.net/mgw.htm" : "https://mobilegw.alipay.com/mgw.htm" : "http://mobilegw.stable.alipay.net/mgw.htm";
    }
}
