package com.alipay.apmobilesecuritysdk.p089b;

import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import com.alipay.p094b.p095a.p096a.p102e.C1420d;

/* renamed from: com.alipay.apmobilesecuritysdk.b.a */
/* loaded from: classes.dex */
public final class C1368a {

    /* renamed from: b */
    private static C1368a f9466b = new C1368a();

    /* renamed from: a */
    private int f9467a = 0;

    /* renamed from: a */
    public static C1368a m29209a() {
        return f9466b;
    }

    /* renamed from: a */
    public final void m29208a(int i) {
        this.f9467a = i;
    }

    /* renamed from: b */
    public final int m29207b() {
        return this.f9467a;
    }

    /* renamed from: c */
    public final String m29206c() {
        String a = C1420d.m28999a();
        if (C1391a.m29110b(a)) {
            return a;
        }
        switch (this.f9467a) {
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
