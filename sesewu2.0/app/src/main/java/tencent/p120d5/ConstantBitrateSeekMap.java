package tencent.p120d5;

import tencent.p120d5.SeekMap;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.d5.c */
/* loaded from: classes.dex */
public class ConstantBitrateSeekMap implements SeekMap {

    /* renamed from: a */
    public final long f7247a;

    /* renamed from: b */
    public final long f7248b;

    /* renamed from: c */
    public final int f7249c;

    /* renamed from: d */
    public final long f7250d;

    /* renamed from: e */
    public final int f7251e;

    /* renamed from: f */
    public final long f7252f;

    public ConstantBitrateSeekMap(long j, long j2, int i, int i2) {
        this.f7247a = j;
        this.f7248b = j2;
        this.f7249c = i2 == -1 ? 1 : i2;
        this.f7251e = i;
        if (j == -1) {
            this.f7250d = -1L;
            this.f7252f = -9223372036854775807L;
            return;
        }
        this.f7250d = j - j2;
        this.f7252f = m9235c(j, j2, i);
    }

    /* renamed from: c */
    public static long m9235c(long j, long j2, int i) {
        return ((Math.max(0L, j - j2) * 8) * 1000000) / i;
    }

    /* renamed from: a */
    public long m9236a(long j) {
        return m9235c(j, this.f7248b, this.f7251e);
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: f */
    public boolean mo6414f() {
        return this.f7250d != -1;
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: g */
    public SeekMap.C1490a mo6413g(long j) {
        long j2 = this.f7250d;
        if (j2 == -1) {
            return new SeekMap.C1490a(new SeekPoint(0L, this.f7248b));
        }
        long j3 = this.f7249c;
        long j4 = this.f7248b + C6958m0.m619j((((this.f7251e * j) / 8000000) / j3) * j3, 0L, j2 - j3);
        long a = m9236a(j4);
        SeekPoint sVar = new SeekPoint(a, j4);
        if (a < j) {
            int i = this.f7249c;
            if (i + j4 < this.f7247a) {
                long j5 = j4 + i;
                return new SeekMap.C1490a(sVar, new SeekPoint(m9236a(j5), j5));
            }
        }
        return new SeekMap.C1490a(sVar);
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: i */
    public long mo6412i() {
        return this.f7252f;
    }
}
