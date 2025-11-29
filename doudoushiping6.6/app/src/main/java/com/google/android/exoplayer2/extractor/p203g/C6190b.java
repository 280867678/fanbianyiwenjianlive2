package com.google.android.exoplayer2.extractor.p203g;

import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.C6233n;
import com.google.android.exoplayer2.util.C6812ad;

/* renamed from: com.google.android.exoplayer2.extractor.g.b */
/* loaded from: classes4.dex */
final class C6190b implements AbstractC6199m {

    /* renamed from: a */
    private final int f18927a;

    /* renamed from: b */
    private final int f18928b;

    /* renamed from: c */
    private final int f18929c;

    /* renamed from: d */
    private final int f18930d;

    /* renamed from: e */
    private final int f18931e;

    /* renamed from: f */
    private final int f18932f;

    /* renamed from: g */
    private long f18933g;

    /* renamed from: h */
    private long f18934h;

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: a */
    public boolean mo50192a() {
        return true;
    }

    public C6190b(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f18927a = i;
        this.f18928b = i2;
        this.f18929c = i3;
        this.f18930d = i4;
        this.f18931e = i5;
        this.f18932f = i6;
    }

    /* renamed from: a */
    public void m50301a(long j, long j2) {
        this.f18933g = j;
        this.f18934h = j2;
    }

    /* renamed from: c */
    public boolean m50300c() {
        return (this.f18933g == 0 || this.f18934h == 0) ? false : true;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: b */
    public long mo50183b() {
        return ((this.f18934h / this.f18930d) * 1000000) / this.f18928b;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: b */
    public AbstractC6199m.C6200a mo50181b(long j) {
        int i = this.f18930d;
        long a = C6812ad.m47794a((((this.f18929c * j) / 1000000) / i) * i, 0L, this.f18934h - i);
        long j2 = this.f18933g + a;
        long a2 = m50302a(j2);
        C6233n nVar = new C6233n(a2, j2);
        if (a2 < j) {
            long j3 = this.f18934h;
            int i2 = this.f18930d;
            if (a != j3 - i2) {
                long j4 = j2 + i2;
                return new AbstractC6199m.C6200a(nVar, new C6233n(m50302a(j4), j4));
            }
        }
        return new AbstractC6199m.C6200a(nVar);
    }

    /* renamed from: a */
    public long m50302a(long j) {
        return (Math.max(0L, j - this.f18933g) * 1000000) / this.f18929c;
    }

    /* renamed from: d */
    public int m50299d() {
        return this.f18930d;
    }

    /* renamed from: e */
    public int m50298e() {
        return this.f18928b * this.f18931e * this.f18927a;
    }

    /* renamed from: f */
    public int m50297f() {
        return this.f18928b;
    }

    /* renamed from: g */
    public int m50296g() {
        return this.f18927a;
    }

    /* renamed from: h */
    public int m50295h() {
        return this.f18932f;
    }
}
