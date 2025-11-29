package com.alipay.apmobilesecuritysdk.p096b;

import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import com.alipay.p101b.p102a.p103a.p109e.C1632d;

/* renamed from: com.alipay.apmobilesecuritysdk.b.a */
/* loaded from: classes.dex */
public final class C1580a {

    /* renamed from: b */
    private static C1580a f10996b = new C1580a();

    /* renamed from: a */
    private int f10997a = 0;

    /* renamed from: a */
    public static C1580a m33053a() {
        return f10996b;
    }

    /* renamed from: a */
    public final void m33052a(int i) {
        this.f10997a = i;
    }

    /* renamed from: b */
    public final int m33051b() {
        return this.f10997a;
    }

    /* renamed from: c */
    public final String m33050c() {
        String a = C1632d.m32843a();
        if (C1603a.m32954b(a)) {
            return a;
        }
        switch (this.f10997a) {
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
