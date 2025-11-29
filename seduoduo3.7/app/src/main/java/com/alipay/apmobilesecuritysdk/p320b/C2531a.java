package com.alipay.apmobilesecuritysdk.p320b;

import com.alipay.security.mobile.module.http.C2677d;
import com.alipay.security.mobile.module.p325a.C2654a;

/* renamed from: com.alipay.apmobilesecuritysdk.b.a */
/* loaded from: classes.dex */
public final class C2531a {

    /* renamed from: b */
    public static C2531a f8709b = new C2531a();

    /* renamed from: a */
    public int f8710a = 0;

    /* renamed from: a */
    public static C2531a m35816a() {
        return f8709b;
    }

    /* renamed from: a */
    public final void m35815a(int i) {
        this.f8710a = i;
    }

    /* renamed from: b */
    public final int m35814b() {
        return this.f8710a;
    }

    /* renamed from: c */
    public final String m35813c() {
        String a = C2677d.m35214a();
        if (C2654a.m35317b(a)) {
            return a;
        }
        int i = this.f8710a;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "https://mobilegw.alipay.com/mgw.htm" : "http://mobilegw.aaa.alipay.net/mgw.htm" : "http://mobilegw-1-64.test.alipay.net/mgw.htm" : "https://mobilegw.alipay.com/mgw.htm" : "http://mobilegw.stable.alipay.net/mgw.htm";
    }
}
