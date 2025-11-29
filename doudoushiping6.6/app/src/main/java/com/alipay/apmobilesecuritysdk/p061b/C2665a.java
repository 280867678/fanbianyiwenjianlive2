package com.alipay.apmobilesecuritysdk.p061b;

import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import com.alipay.p066b.p067a.p068a.p074e.C2717d;

/* renamed from: com.alipay.apmobilesecuritysdk.b.a */
/* loaded from: classes2.dex */
public final class C2665a {

    /* renamed from: b */
    private static C2665a f5238b = new C2665a();

    /* renamed from: a */
    private int f5239a = 0;

    /* renamed from: a */
    public static C2665a m67099a() {
        return f5238b;
    }

    /* renamed from: a */
    public final void m67098a(int i) {
        this.f5239a = i;
    }

    /* renamed from: b */
    public final int m67097b() {
        return this.f5239a;
    }

    /* renamed from: c */
    public final String m67096c() {
        String a = C2717d.m66889a();
        if (C2688a.m67000b(a)) {
            return a;
        }
        int i = this.f5239a;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "https://mobilegw.alipay.com/mgw.htm" : "http://mobilegw.aaa.alipay.net/mgw.htm" : "http://mobilegw-1-64.test.alipay.net/mgw.htm" : "https://mobilegw.alipay.com/mgw.htm" : "http://mobilegw.stable.alipay.net/mgw.htm";
    }
}
