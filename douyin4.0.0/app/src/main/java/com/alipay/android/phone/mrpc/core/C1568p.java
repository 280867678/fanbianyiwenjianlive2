package com.alipay.android.phone.mrpc.core;

/* renamed from: com.alipay.android.phone.mrpc.core.p */
/* loaded from: classes.dex */
public final class C1568p extends C1573u {

    /* renamed from: c */
    private int f10955c;

    /* renamed from: d */
    private String f10956d;

    /* renamed from: e */
    private long f10957e;

    /* renamed from: f */
    private long f10958f;

    /* renamed from: g */
    private String f10959g;

    /* renamed from: h */
    private HttpUrlHeader f10960h;

    public C1568p(HttpUrlHeader httpUrlHeader, int i, String str, byte[] bArr) {
        this.f10960h = httpUrlHeader;
        this.f10955c = i;
        this.f10956d = str;
        this.f10981a = bArr;
    }

    /* renamed from: a */
    public final HttpUrlHeader m33091a() {
        return this.f10960h;
    }

    /* renamed from: a */
    public final void m33090a(long j) {
        this.f10957e = j;
    }

    /* renamed from: a */
    public final void m33089a(String str) {
        this.f10959g = str;
    }

    /* renamed from: b */
    public final void m33088b(long j) {
        this.f10958f = j;
    }
}
