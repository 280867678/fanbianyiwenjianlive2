package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.i */
/* loaded from: classes4.dex */
public final class C6823i {

    /* renamed from: a */
    public final int f22520a;

    /* renamed from: b */
    public final int f22521b;

    /* renamed from: c */
    public final int f22522c;

    /* renamed from: d */
    public final int f22523d;

    /* renamed from: e */
    public final int f22524e;

    /* renamed from: f */
    public final int f22525f;

    /* renamed from: g */
    public final int f22526g;

    /* renamed from: h */
    public final long f22527h;

    public C6823i(byte[] bArr, int i) {
        C6835q qVar = new C6835q(bArr);
        qVar.m47628a(i * 8);
        this.f22520a = qVar.m47618c(16);
        this.f22521b = qVar.m47618c(16);
        this.f22522c = qVar.m47618c(24);
        this.f22523d = qVar.m47618c(24);
        this.f22524e = qVar.m47618c(20);
        this.f22525f = qVar.m47618c(3) + 1;
        this.f22526g = qVar.m47618c(5) + 1;
        this.f22527h = ((qVar.m47618c(4) & 15) << 32) | (qVar.m47618c(32) & 4294967295L);
    }

    public C6823i(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j) {
        this.f22520a = i;
        this.f22521b = i2;
        this.f22522c = i3;
        this.f22523d = i4;
        this.f22524e = i5;
        this.f22525f = i6;
        this.f22526g = i7;
        this.f22527h = j;
    }

    /* renamed from: a */
    public int m47668a() {
        return this.f22521b * this.f22525f * (this.f22526g / 8);
    }

    /* renamed from: b */
    public int m47666b() {
        return this.f22526g * this.f22524e;
    }

    /* renamed from: c */
    public long m47665c() {
        return (this.f22527h * 1000000) / this.f22524e;
    }

    /* renamed from: a */
    public long m47667a(long j) {
        return C6812ad.m47794a((j * this.f22524e) / 1000000, 0L, this.f22527h - 1);
    }

    /* renamed from: d */
    public long m47664d() {
        long j;
        long j2;
        int i = this.f22523d;
        if (i > 0) {
            j = (i + this.f22522c) / 2;
            j2 = 1;
        } else {
            int i2 = this.f22520a;
            j = ((((i2 != this.f22521b || i2 <= 0) ? 4096L : i2) * this.f22525f) * this.f22526g) / 8;
            j2 = 64;
        }
        return j + j2;
    }
}
