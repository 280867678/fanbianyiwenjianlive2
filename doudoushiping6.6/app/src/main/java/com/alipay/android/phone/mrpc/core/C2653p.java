package com.alipay.android.phone.mrpc.core;

/* renamed from: com.alipay.android.phone.mrpc.core.p */
/* loaded from: classes2.dex */
public final class C2653p extends C2658u {

    /* renamed from: c */
    private int f5197c;

    /* renamed from: d */
    private String f5198d;

    /* renamed from: e */
    private long f5199e;

    /* renamed from: f */
    private long f5200f;

    /* renamed from: g */
    private String f5201g;

    /* renamed from: h */
    private HttpUrlHeader f5202h;

    public C2653p(HttpUrlHeader httpUrlHeader, int i, String str, byte[] bArr) {
        this.f5202h = httpUrlHeader;
        this.f5197c = i;
        this.f5198d = str;
        this.f5223a = bArr;
    }

    /* renamed from: a */
    public final HttpUrlHeader m67137a() {
        return this.f5202h;
    }

    /* renamed from: a */
    public final void m67136a(long j) {
        this.f5199e = j;
    }

    /* renamed from: a */
    public final void m67135a(String str) {
        this.f5201g = str;
    }

    /* renamed from: b */
    public final void m67134b(long j) {
        this.f5200f = j;
    }
}
