package com.alipay.apmobilesecuritysdk.p041b;

import com.alipay.security.mobile.module.http.C1049d;
import com.alipay.security.mobile.module.p046a.C1027a;

/* renamed from: com.alipay.apmobilesecuritysdk.b.a */
public final class C0908a {

    /* renamed from: b */
    private static C0908a f858b = new C0908a();

    /* renamed from: a */
    private int f859a = 0;

    /* renamed from: a */
    public static C0908a m947a() {
        return f858b;
    }

    /* renamed from: a */
    public final void mo12590a(int i) {
        this.f859a = i;
    }

    /* renamed from: b */
    public final int mo12591b() {
        return this.f859a;
    }

    /* renamed from: c */
    public final String mo12592c() {
        String a = C1049d.m1574a();
        if (C1027a.m1469b(a)) {
            return a;
        }
        int i = this.f859a;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "https://mobilegw.alipay.com/mgw.htm" : "http://mobilegw.aaa.alipay.net/mgw.htm" : "http://mobilegw-1-64.test.alipay.net/mgw.htm" : "https://mobilegw.alipay.com/mgw.htm" : "http://mobilegw.stable.alipay.net/mgw.htm";
    }
}
