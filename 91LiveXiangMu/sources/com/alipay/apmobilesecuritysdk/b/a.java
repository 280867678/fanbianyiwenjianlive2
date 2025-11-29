package com.alipay.apmobilesecuritysdk.b;

import com.alipay.security.mobile.module.http.d;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: b  reason: collision with root package name */
    private static a f301b = new a();

    /* renamed from: a  reason: collision with root package name */
    private int f302a = 0;

    public static a a() {
        return f301b;
    }

    public final void a(int i) {
        this.f302a = i;
    }

    public final int b() {
        return this.f302a;
    }

    public final String c() {
        String a2 = d.a();
        if (com.alipay.security.mobile.module.a.a.b(a2)) {
            return a2;
        }
        int i = this.f302a;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "https://mobilegw.alipay.com/mgw.htm" : "http://mobilegw.aaa.alipay.net/mgw.htm" : "http://mobilegw-1-64.test.alipay.net/mgw.htm" : "https://mobilegw.alipay.com/mgw.htm" : "http://mobilegw.stable.alipay.net/mgw.htm";
    }
}
