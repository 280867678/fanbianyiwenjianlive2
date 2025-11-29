package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.i */
/* loaded from: classes.dex */
public final class FlacStreamInfo {

    /* renamed from: a */
    public final int f20401a;

    /* renamed from: b */
    public final int f20402b;

    /* renamed from: c */
    public final int f20403c;

    /* renamed from: d */
    public final int f20404d;

    /* renamed from: e */
    public final int f20405e;

    /* renamed from: f */
    public final int f20406f;

    /* renamed from: g */
    public final int f20407g;

    /* renamed from: h */
    public final long f20408h;

    public FlacStreamInfo(byte[] bArr, int i) {
        ParsableBitArray pVar = new ParsableBitArray(bArr);
        pVar.m22807a(i * 8);
        this.f20401a = pVar.m22797c(16);
        this.f20402b = pVar.m22797c(16);
        this.f20403c = pVar.m22797c(24);
        this.f20404d = pVar.m22797c(24);
        this.f20405e = pVar.m22797c(20);
        this.f20406f = pVar.m22797c(3) + 1;
        this.f20407g = pVar.m22797c(5) + 1;
        this.f20408h = ((pVar.m22797c(4) & 15) << 32) | (pVar.m22797c(32) & 4294967295L);
    }

    public FlacStreamInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j) {
        this.f20401a = i;
        this.f20402b = i2;
        this.f20403c = i3;
        this.f20404d = i4;
        this.f20405e = i5;
        this.f20406f = i6;
        this.f20407g = i7;
        this.f20408h = j;
    }

    /* renamed from: a */
    public int m22845a() {
        return this.f20402b * this.f20406f * (this.f20407g / 8);
    }

    /* renamed from: b */
    public int m22843b() {
        return this.f20407g * this.f20405e;
    }

    /* renamed from: c */
    public long m22842c() {
        return (this.f20408h * 1000000) / this.f20405e;
    }

    /* renamed from: a */
    public long m22844a(long j) {
        return C2855ab.m22971a((j * this.f20405e) / 1000000, 0L, this.f20408h - 1);
    }

    /* renamed from: d */
    public long m22841d() {
        int i = this.f20404d;
        if (i > 0) {
            return ((i + this.f20403c) / 2) + 1;
        }
        int i2 = this.f20401a;
        return (((((i2 != this.f20402b || i2 <= 0) ? 4096L : i2) * this.f20406f) * this.f20407g) / 8) + 64;
    }
}
