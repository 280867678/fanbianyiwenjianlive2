package com.alipay.apmobilesecuritysdk.b;

import c.a.c.a.a.a.b;
import c.a.c.a.a.e.e;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: b  reason: collision with root package name */
    private static a f3091b = new a();

    /* renamed from: a  reason: collision with root package name */
    private int f3092a = 0;

    public static a a() {
        return f3091b;
    }

    public final void a(int i) {
        this.f3092a = i;
    }

    public final int b() {
        return this.f3092a;
    }

    public final String c() {
        String a2 = e.a();
        if (b.b(a2)) {
            return a2;
        }
        int i = this.f3092a;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "https://mobilegw.alipay.com/mgw.htm" : "http://mobilegw.aaa.alipay.net/mgw.htm" : "http://mobilegw-1-64.test.alipay.net/mgw.htm" : "https://mobilegw.alipay.com/mgw.htm" : "http://mobilegw.stable.alipay.net/mgw.htm";
    }
}
