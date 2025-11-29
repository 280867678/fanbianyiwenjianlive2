package tencent.p308j5;

import tencent.p120d5.SeekMap;
import tencent.p120d5.SeekPoint;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.j5.i */
/* loaded from: classes.dex */
public final class XingSeeker implements Seeker {

    /* renamed from: a */
    public final long f11531a;

    /* renamed from: b */
    public final int f11532b;

    /* renamed from: c */
    public final long f11533c;

    /* renamed from: d */
    public final long f11534d;

    /* renamed from: e */
    public final long f11535e;

    /* renamed from: f */
    public final long[] f11536f;

    public XingSeeker(long j, int i, long j2, long j3, long[] jArr) {
        this.f11531a = j;
        this.f11532b = i;
        this.f11533c = j2;
        this.f11536f = jArr;
        this.f11534d = j3;
        this.f11535e = j3 != -1 ? j + j3 : -1L;
    }

    @Override // tencent.p308j5.Seeker
    /* renamed from: b */
    public long mo7823b(long j) {
        long j2 = j - this.f11531a;
        if (!mo6414f() || j2 <= this.f11532b) {
            return 0L;
        }
        long[] jArr = this.f11536f;
        C5817h0.m2418v(jArr);
        double d = (j2 * 256.0d) / this.f11534d;
        int f = C6958m0.m623f(jArr, (long) d, true, true);
        long j3 = this.f11533c;
        long j4 = (f * j3) / 100;
        long j5 = jArr[f];
        int i = f + 1;
        long j6 = (j3 * i) / 100;
        long j7 = f == 99 ? 256L : jArr[i];
        return Math.round((j5 == j7 ? 0.0d : (d - j5) / (j7 - j5)) * (j6 - j4)) + j4;
    }

    @Override // tencent.p308j5.Seeker
    /* renamed from: d */
    public long mo7822d() {
        return this.f11535e;
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: f */
    public boolean mo6414f() {
        return this.f11536f != null;
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: g */
    public SeekMap.C1490a mo6413g(long j) {
        long[] jArr;
        if (!mo6414f()) {
            return new SeekMap.C1490a(new SeekPoint(0L, this.f11531a + this.f11532b));
        }
        long j2 = C6958m0.m619j(j, 0L, this.f11533c);
        double d = (j2 * 100.0d) / this.f11533c;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                long[] jArr2 = this.f11536f;
                C5817h0.m2418v(jArr2);
                double d3 = jArr2[i];
                d2 = d3 + (((i == 99 ? 256.0d : jArr[i + 1]) - d3) * (d - i));
            }
        }
        return new SeekMap.C1490a(new SeekPoint(j2, this.f11531a + C6958m0.m619j(Math.round((d2 / 256.0d) * this.f11534d), this.f11532b, this.f11534d - 1)));
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: i */
    public long mo6412i() {
        return this.f11533c;
    }
}
