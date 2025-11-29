package com.alipay.apmobilesecuritysdk.b;

import com.alipay.security.mobile.module.http.d;

public final class a {
    private static a b = new a();
    private int a = 0;

    public static a a() {
        return b;
    }

    public final void a(int i) {
        this.a = i;
    }

    public final int b() {
        return this.a;
    }

    public final String c() {
        String a = d.a();
        if (com.alipay.security.mobile.module.a.a.b(a)) {
            return a;
        }
        int i = this.a;
        if (i == 1) {
            return "http://mobilegw.stable.alipay.net/mgw.htm";
        }
        String str = "https://mobilegw.alipay.com/mgw.htm";
        return i != 2 ? i != 3 ? i != 4 ? str : "http://mobilegw.aaa.alipay.net/mgw.htm" : "http://mobilegw-1-64.test.alipay.net/mgw.htm" : str;
    }
}
