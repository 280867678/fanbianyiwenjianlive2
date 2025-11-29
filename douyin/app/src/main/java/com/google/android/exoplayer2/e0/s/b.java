package com.google.android.exoplayer2.e0.s;

import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.e0.n;
import com.google.android.exoplayer2.util.b0;

/* compiled from: WavHeader.java */
/* loaded from: classes.dex */
final class b implements m {

    /* renamed from: d  reason: collision with root package name */
    private final int f4696d;
    private final int e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;
    private long j;
    private long k;

    public b(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f4696d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = i6;
    }

    public void a(long j, long j2) {
        this.j = j;
        this.k = j2;
    }

    @Override // com.google.android.exoplayer2.e0.m
    public boolean a() {
        return true;
    }

    @Override // com.google.android.exoplayer2.e0.m
    public long b() {
        return ((this.k / this.g) * 1000000) / this.e;
    }

    public int c() {
        return this.e * this.h * this.f4696d;
    }

    public int d() {
        return this.g;
    }

    public int e() {
        return this.i;
    }

    public int f() {
        return this.f4696d;
    }

    public int g() {
        return this.e;
    }

    public boolean h() {
        return (this.j == 0 || this.k == 0) ? false : true;
    }

    public long a(long j) {
        return (Math.max(0L, j - this.j) * 1000000) / this.f;
    }

    @Override // com.google.android.exoplayer2.e0.m
    public m.a b(long j) {
        int i = this.g;
        long b2 = b0.b((((this.f * j) / 1000000) / i) * i, 0L, this.k - i);
        long j2 = this.j + b2;
        long a2 = a(j2);
        n nVar = new n(a2, j2);
        if (a2 < j) {
            long j3 = this.k;
            int i2 = this.g;
            if (b2 != j3 - i2) {
                long j4 = j2 + i2;
                return new m.a(nVar, new n(a(j4), j4));
            }
        }
        return new m.a(nVar);
    }
}
