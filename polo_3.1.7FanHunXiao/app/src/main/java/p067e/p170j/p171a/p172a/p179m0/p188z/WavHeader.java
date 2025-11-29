package p067e.p170j.p171a.p172a.p179m0.p188z;

import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.SeekPoint;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.m0.z.c */
/* loaded from: classes.dex */
public final class WavHeader implements SeekMap {

    /* renamed from: a */
    public final int f14796a;

    /* renamed from: b */
    public final int f14797b;

    /* renamed from: c */
    public final int f14798c;

    /* renamed from: d */
    public final int f14799d;

    /* renamed from: e */
    public final int f14800e;

    /* renamed from: f */
    public final int f14801f;

    /* renamed from: g */
    public long f14802g;

    /* renamed from: h */
    public long f14803h;

    public WavHeader(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f14796a = i;
        this.f14797b = i2;
        this.f14798c = i3;
        this.f14799d = i4;
        this.f14800e = i5;
        this.f14801f = i6;
    }

    /* renamed from: a */
    public void m7803a(long j, long j2) {
        this.f14802g = j;
        this.f14803h = j2;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: b */
    public SeekMap.C4409a mo7801b(long j) {
        int i = this.f14799d;
        long b = C4643i0.m6241b((((this.f14798c * j) / 1000000) / i) * i, 0L, this.f14803h - i);
        long j2 = this.f14802g + b;
        long a = m7804a(j2);
        SeekPoint pVar = new SeekPoint(a, j2);
        if (a < j) {
            long j3 = this.f14803h;
            int i2 = this.f14799d;
            if (b != j3 - i2) {
                long j4 = j2 + i2;
                return new SeekMap.C4409a(pVar, new SeekPoint(m7804a(j4), j4));
            }
        }
        return new SeekMap.C4409a(pVar);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: b */
    public boolean mo7802b() {
        return true;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: c */
    public long mo7800c() {
        return ((this.f14803h / this.f14799d) * 1000000) / this.f14797b;
    }

    /* renamed from: d */
    public int m7799d() {
        return this.f14797b * this.f14800e * this.f14796a;
    }

    /* renamed from: e */
    public int m7798e() {
        return this.f14799d;
    }

    /* renamed from: f */
    public long m7797f() {
        if (m7793j()) {
            return this.f14802g + this.f14803h;
        }
        return -1L;
    }

    /* renamed from: g */
    public int m7796g() {
        return this.f14801f;
    }

    /* renamed from: h */
    public int m7795h() {
        return this.f14796a;
    }

    /* renamed from: i */
    public int m7794i() {
        return this.f14797b;
    }

    /* renamed from: j */
    public boolean m7793j() {
        return (this.f14802g == 0 || this.f14803h == 0) ? false : true;
    }

    /* renamed from: a */
    public long m7804a(long j) {
        return (Math.max(0L, j - this.f14802g) * 1000000) / this.f14798c;
    }
}
