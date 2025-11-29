package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.i */
/* loaded from: classes.dex */
public final class FlacStreamInfo {

    /* renamed from: a */
    public final int f18375a;

    /* renamed from: b */
    public final int f18376b;

    /* renamed from: c */
    public final int f18377c;

    /* renamed from: d */
    public final int f18378d;

    /* renamed from: e */
    public final int f18379e;

    /* renamed from: f */
    public final int f18380f;

    /* renamed from: g */
    public final int f18381g;

    /* renamed from: h */
    public final long f18382h;

    public FlacStreamInfo(byte[] bArr, int i) {
        ParsableBitArray pVar = new ParsableBitArray(bArr);
        pVar.m20222a(i * 8);
        this.f18375a = pVar.m20212c(16);
        this.f18376b = pVar.m20212c(16);
        this.f18377c = pVar.m20212c(24);
        this.f18378d = pVar.m20212c(24);
        this.f18379e = pVar.m20212c(20);
        this.f18380f = pVar.m20212c(3) + 1;
        this.f18381g = pVar.m20212c(5) + 1;
        this.f18382h = ((pVar.m20212c(4) & 15) << 32) | (pVar.m20212c(32) & 4294967295L);
    }

    public FlacStreamInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j) {
        this.f18375a = i;
        this.f18376b = i2;
        this.f18377c = i3;
        this.f18378d = i4;
        this.f18379e = i5;
        this.f18380f = i6;
        this.f18381g = i7;
        this.f18382h = j;
    }

    /* renamed from: a */
    public int m20260a() {
        return this.f18376b * this.f18380f * (this.f18381g / 8);
    }

    /* renamed from: b */
    public int m20258b() {
        return this.f18381g * this.f18379e;
    }

    /* renamed from: c */
    public long m20257c() {
        return (this.f18382h * 1000000) / this.f18379e;
    }

    /* renamed from: a */
    public long m20259a(long j) {
        return C2493ab.m20386a((j * this.f18379e) / 1000000, 0L, this.f18382h - 1);
    }

    /* renamed from: d */
    public long m20256d() {
        int i = this.f18378d;
        if (i > 0) {
            return ((i + this.f18377c) / 2) + 1;
        }
        int i2 = this.f18375a;
        return (((((i2 != this.f18376b || i2 <= 0) ? 4096L : i2) * this.f18380f) * this.f18381g) / 8) + 64;
    }
}
