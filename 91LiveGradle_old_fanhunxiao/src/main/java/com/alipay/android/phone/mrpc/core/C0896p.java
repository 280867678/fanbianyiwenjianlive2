package com.alipay.android.phone.mrpc.core;

/* renamed from: com.alipay.android.phone.mrpc.core.p */
public final class C0896p extends C0901u {

    /* renamed from: c */
    private int f817c;

    /* renamed from: d */
    private String f818d;

    /* renamed from: e */
    private long f819e;

    /* renamed from: f */
    private long f820f;

    /* renamed from: g */
    private String f821g;

    /* renamed from: h */
    private HttpUrlHeader f822h;

    public C0896p(HttpUrlHeader httpUrlHeader, int i, String str, byte[] bArr) {
        this.f822h = httpUrlHeader;
        this.f817c = i;
        this.f818d = str;
        this.f843a = bArr;
    }

    /* renamed from: a */
    public final HttpUrlHeader mo12574a() {
        return this.f822h;
    }

    /* renamed from: a */
    public final void mo12575a(long j) {
        this.f819e = j;
    }

    /* renamed from: a */
    public final void mo12576a(String str) {
        this.f821g = str;
    }

    /* renamed from: b */
    public final void mo12577b(long j) {
        this.f820f = j;
    }
}
