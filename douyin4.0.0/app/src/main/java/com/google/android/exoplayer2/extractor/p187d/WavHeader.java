package com.google.android.exoplayer2.extractor.p187d;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.C2855ab;

/* renamed from: com.google.android.exoplayer2.extractor.d.b */
/* loaded from: classes.dex */
final class WavHeader implements SeekMap {

    /* renamed from: a */
    private final int f16029a;

    /* renamed from: b */
    private final int f16030b;

    /* renamed from: c */
    private final int f16031c;

    /* renamed from: d */
    private final int f16032d;

    /* renamed from: e */
    private final int f16033e;

    /* renamed from: f */
    private final int f16034f;

    /* renamed from: g */
    private long f16035g;

    /* renamed from: h */
    private long f16036h;

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: a */
    public boolean mo25540a() {
        return true;
    }

    public WavHeader(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f16029a = i;
        this.f16030b = i2;
        this.f16031c = i3;
        this.f16032d = i4;
        this.f16033e = i5;
        this.f16034f = i6;
    }

    /* renamed from: a */
    public void m25734a(long j, long j2) {
        this.f16035g = j;
        this.f16036h = j2;
    }

    /* renamed from: c */
    public boolean m25733c() {
        return (this.f16035g == 0 || this.f16036h == 0) ? false : true;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public long mo25531b() {
        return ((this.f16036h / this.f16032d) * 1000000) / this.f16030b;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.C2520a mo25529b(long j) {
        int i = this.f16032d;
        long a = C2855ab.m22971a((((this.f16031c * j) / 1000000) / i) * i, 0L, this.f16036h - i);
        long j2 = this.f16035g + a;
        long a2 = m25735a(j2);
        SeekPoint nVar = new SeekPoint(a2, j2);
        if (a2 < j) {
            long j3 = this.f16036h;
            int i2 = this.f16032d;
            if (a != j3 - i2) {
                long j4 = j2 + i2;
                return new SeekMap.C2520a(nVar, new SeekPoint(m25735a(j4), j4));
            }
        }
        return new SeekMap.C2520a(nVar);
    }

    /* renamed from: a */
    public long m25735a(long j) {
        return (Math.max(0L, j - this.f16035g) * 1000000) / this.f16031c;
    }

    /* renamed from: d */
    public int m25732d() {
        return this.f16032d;
    }

    /* renamed from: e */
    public int m25731e() {
        return this.f16030b * this.f16033e * this.f16029a;
    }

    /* renamed from: f */
    public int m25730f() {
        return this.f16030b;
    }

    /* renamed from: g */
    public int m25729g() {
        return this.f16029a;
    }

    /* renamed from: h */
    public int m25728h() {
        return this.f16034f;
    }
}
