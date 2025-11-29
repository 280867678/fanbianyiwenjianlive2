package com.google.android.exoplayer2.extractor.p167d;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.C2493ab;

/* renamed from: com.google.android.exoplayer2.extractor.d.b */
/* loaded from: classes.dex */
final class WavHeader implements SeekMap {

    /* renamed from: a */
    private final int f14003a;

    /* renamed from: b */
    private final int f14004b;

    /* renamed from: c */
    private final int f14005c;

    /* renamed from: d */
    private final int f14006d;

    /* renamed from: e */
    private final int f14007e;

    /* renamed from: f */
    private final int f14008f;

    /* renamed from: g */
    private long f14009g;

    /* renamed from: h */
    private long f14010h;

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: a */
    public boolean mo22955a() {
        return true;
    }

    public WavHeader(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f14003a = i;
        this.f14004b = i2;
        this.f14005c = i3;
        this.f14006d = i4;
        this.f14007e = i5;
        this.f14008f = i6;
    }

    /* renamed from: a */
    public void m23149a(long j, long j2) {
        this.f14009g = j;
        this.f14010h = j2;
    }

    /* renamed from: c */
    public boolean m23148c() {
        return (this.f14009g == 0 || this.f14010h == 0) ? false : true;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public long mo22946b() {
        return ((this.f14010h / this.f14006d) * 1000000) / this.f14004b;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.C2158a mo22944b(long j) {
        int i = this.f14006d;
        long a = C2493ab.m20386a((((this.f14005c * j) / 1000000) / i) * i, 0L, this.f14010h - i);
        long j2 = this.f14009g + a;
        long a2 = m23150a(j2);
        SeekPoint nVar = new SeekPoint(a2, j2);
        if (a2 < j) {
            long j3 = this.f14010h;
            int i2 = this.f14006d;
            if (a != j3 - i2) {
                long j4 = j2 + i2;
                return new SeekMap.C2158a(nVar, new SeekPoint(m23150a(j4), j4));
            }
        }
        return new SeekMap.C2158a(nVar);
    }

    /* renamed from: a */
    public long m23150a(long j) {
        return (Math.max(0L, j - this.f14009g) * 1000000) / this.f14005c;
    }

    /* renamed from: d */
    public int m23147d() {
        return this.f14006d;
    }

    /* renamed from: e */
    public int m23146e() {
        return this.f14004b * this.f14007e * this.f14003a;
    }

    /* renamed from: f */
    public int m23145f() {
        return this.f14004b;
    }

    /* renamed from: g */
    public int m23144g() {
        return this.f14003a;
    }

    /* renamed from: h */
    public int m23143h() {
        return this.f14008f;
    }
}
