package com.alipay.android.phone.mrpc.core;

/* renamed from: com.alipay.android.phone.mrpc.core.p */
/* loaded from: classes.dex */
public final class C1356p extends C1361u {

    /* renamed from: c */
    private int f9425c;

    /* renamed from: d */
    private String f9426d;

    /* renamed from: e */
    private long f9427e;

    /* renamed from: f */
    private long f9428f;

    /* renamed from: g */
    private String f9429g;

    /* renamed from: h */
    private HttpUrlHeader f9430h;

    public C1356p(HttpUrlHeader httpUrlHeader, int i, String str, byte[] bArr) {
        this.f9430h = httpUrlHeader;
        this.f9425c = i;
        this.f9426d = str;
        this.f9451a = bArr;
    }

    /* renamed from: a */
    public final HttpUrlHeader m29247a() {
        return this.f9430h;
    }

    /* renamed from: a */
    public final void m29246a(long j) {
        this.f9427e = j;
    }

    /* renamed from: a */
    public final void m29245a(String str) {
        this.f9429g = str;
    }

    /* renamed from: b */
    public final void m29244b(long j) {
        this.f9428f = j;
    }
}
