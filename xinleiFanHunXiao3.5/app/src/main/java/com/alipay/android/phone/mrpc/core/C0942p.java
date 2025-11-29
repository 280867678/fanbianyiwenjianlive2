package com.alipay.android.phone.mrpc.core;

/* renamed from: com.alipay.android.phone.mrpc.core.p */
/* loaded from: classes.dex */
public final class C0942p extends C0947u {

    /* renamed from: c */
    private int f150c;

    /* renamed from: d */
    private String f151d;

    /* renamed from: e */
    private long f152e;

    /* renamed from: f */
    private long f153f;

    /* renamed from: g */
    private String f154g;

    /* renamed from: h */
    private HttpUrlHeader f155h;

    public C0942p(HttpUrlHeader httpUrlHeader, int i, String str, byte[] bArr) {
        this.f155h = httpUrlHeader;
        this.f150c = i;
        this.f151d = str;
        this.f176a = bArr;
    }

    /* renamed from: a */
    public final HttpUrlHeader m2443a() {
        return this.f155h;
    }

    /* renamed from: a */
    public final void m2442a(long j) {
        this.f152e = j;
    }

    /* renamed from: a */
    public final void m2441a(String str) {
        this.f154g = str;
    }

    /* renamed from: b */
    public final void m2440b(long j) {
        this.f153f = j;
    }
}
