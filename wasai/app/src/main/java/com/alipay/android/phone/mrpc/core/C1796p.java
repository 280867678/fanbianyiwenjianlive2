package com.alipay.android.phone.mrpc.core;

/* renamed from: com.alipay.android.phone.mrpc.core.p */
/* loaded from: classes.dex */
public final class C1796p extends C1801u {

    /* renamed from: c */
    private int f8019c;

    /* renamed from: d */
    private String f8020d;

    /* renamed from: e */
    private long f8021e;

    /* renamed from: f */
    private long f8022f;

    /* renamed from: g */
    private String f8023g;

    /* renamed from: h */
    private HttpUrlHeader f8024h;

    public C1796p(HttpUrlHeader httpUrlHeader, int i, String str, byte[] bArr) {
        this.f8024h = httpUrlHeader;
        this.f8019c = i;
        this.f8020d = str;
        this.f8045a = bArr;
    }

    /* renamed from: a */
    public final HttpUrlHeader m16762a() {
        return this.f8024h;
    }

    /* renamed from: a */
    public final void m16761a(long j) {
        this.f8021e = j;
    }

    /* renamed from: a */
    public final void m16760a(String str) {
        this.f8023g = str;
    }

    /* renamed from: b */
    public final void m16759b(long j) {
        this.f8022f = j;
    }
}
