package com.google.android.exoplayer2.util;

/* compiled from: FlacStreamInfo.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final int f5651a;

    /* renamed from: b  reason: collision with root package name */
    public final int f5652b;

    /* renamed from: c  reason: collision with root package name */
    public final int f5653c;

    /* renamed from: d  reason: collision with root package name */
    public final int f5654d;
    public final int e;
    public final int f;
    public final int g;
    public final long h;

    public i(byte[] bArr, int i) {
        p pVar = new p(bArr);
        pVar.b(i * 8);
        this.f5651a = pVar.a(16);
        this.f5652b = pVar.a(16);
        this.f5653c = pVar.a(24);
        this.f5654d = pVar.a(24);
        this.e = pVar.a(20);
        this.f = pVar.a(3) + 1;
        this.g = pVar.a(5) + 1;
        this.h = ((pVar.a(4) & 15) << 32) | (pVar.a(32) & 4294967295L);
    }

    public int a() {
        return this.g * this.e;
    }

    public long b() {
        return (this.h * 1000000) / this.e;
    }

    public long c() {
        long j;
        long j2;
        int i = this.f5654d;
        if (i > 0) {
            j = (i + this.f5653c) / 2;
            j2 = 1;
        } else {
            int i2 = this.f5651a;
            j = ((((i2 != this.f5652b || i2 <= 0) ? 4096L : i2) * this.f) * this.g) / 8;
            j2 = 64;
        }
        return j + j2;
    }

    public int d() {
        return this.f5652b * this.f * (this.g / 8);
    }

    public long a(long j) {
        return b0.b((j * this.e) / 1000000, 0L, this.h - 1);
    }

    public i(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j) {
        this.f5651a = i;
        this.f5652b = i2;
        this.f5653c = i3;
        this.f5654d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = j;
    }
}
