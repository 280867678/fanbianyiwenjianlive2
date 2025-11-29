package com.alipay.apmobilesecuritysdk.p183b;

import com.alipay.p188b.p189a.p190a.p191a.C1831a;

/* renamed from: com.alipay.apmobilesecuritysdk.b.a */
/* loaded from: classes.dex */
public final class C1808a {

    /* renamed from: b */
    private static C1808a f8060b = new C1808a();

    /* renamed from: a */
    private int f8061a = 0;

    /* renamed from: a */
    public static C1808a m16724a() {
        return f8060b;
    }

    /* renamed from: a */
    public final void m16723a(int i) {
        this.f8061a = i;
    }

    /* renamed from: b */
    public final int m16722b() {
        return this.f8061a;
    }

    /* renamed from: c */
    public final String m16721c() {
        if (C1831a.m16617b(null)) {
            return null;
        }
        switch (this.f8061a) {
            case 1:
                return "http://mobilegw.stable.alipay.net/mgw.htm";
            case 2:
                return "https://mobilegw.alipay.com/mgw.htm";
            case 3:
                return "http://mobilegw-1-64.test.alipay.net/mgw.htm";
            case 4:
                return "http://mobilegw.aaa.alipay.net/mgw.htm";
            default:
                return "https://mobilegw.alipay.com/mgw.htm";
        }
    }
}
