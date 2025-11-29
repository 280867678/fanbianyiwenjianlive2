package com.alipay.sdk.p122h;

import android.text.TextUtils;

/* renamed from: com.alipay.sdk.h.a */
/* loaded from: classes.dex */
public final class C1688a {

    /* renamed from: a */
    private final String f11467a;

    /* renamed from: b */
    private final String f11468b;

    /* renamed from: c */
    private final long f11469c;

    public C1688a(String str, String str2, long j) {
        this.f11467a = str;
        this.f11468b = str2;
        this.f11469c = j;
    }

    /* renamed from: a */
    public String m32606a() {
        return this.f11467a;
    }

    /* renamed from: b */
    public String m32604b() {
        return this.f11468b;
    }

    /* renamed from: c */
    public long m32603c() {
        return this.f11469c;
    }

    /* renamed from: a */
    public static boolean m32605a(C1688a aVar) {
        return aVar == null || TextUtils.isEmpty(aVar.f11467a);
    }
}
