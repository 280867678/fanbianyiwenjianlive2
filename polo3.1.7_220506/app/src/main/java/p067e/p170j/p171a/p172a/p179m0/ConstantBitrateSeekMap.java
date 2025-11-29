package p067e.p170j.p171a.p172a.p179m0;

import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.m0.c */
/* loaded from: classes.dex */
public class ConstantBitrateSeekMap implements SeekMap {

    /* renamed from: a */
    public final long f13832a;

    /* renamed from: b */
    public final long f13833b;

    /* renamed from: c */
    public final int f13834c;

    /* renamed from: d */
    public final long f13835d;

    /* renamed from: e */
    public final int f13836e;

    /* renamed from: f */
    public final long f13837f;

    public ConstantBitrateSeekMap(long j, long j2, int i, int i2) {
        this.f13832a = j;
        this.f13833b = j2;
        this.f13834c = i2 == -1 ? 1 : i2;
        this.f13836e = i;
        if (j == -1) {
            this.f13835d = -1L;
            this.f13837f = -9223372036854775807L;
            return;
        }
        this.f13835d = j - j2;
        this.f13837f = m8308a(j, j2, i);
    }

    /* renamed from: a */
    public static long m8308a(long j, long j2, int i) {
        return ((Math.max(0L, j - j2) * 8) * 1000000) / i;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: b */
    public boolean mo7802b() {
        return this.f13835d != -1;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: c */
    public long mo7800c() {
        return this.f13837f;
    }

    /* renamed from: d */
    public long m8306d(long j) {
        return m8308a(j, this.f13833b, this.f13836e);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
    /* renamed from: b */
    public SeekMap.C4409a mo7801b(long j) {
        if (this.f13835d == -1) {
            return new SeekMap.C4409a(new SeekPoint(0L, this.f13833b));
        }
        long c = m8307c(j);
        long d = m8306d(c);
        SeekPoint pVar = new SeekPoint(d, c);
        if (d < j) {
            int i = this.f13834c;
            if (i + c < this.f13832a) {
                long j2 = c + i;
                return new SeekMap.C4409a(pVar, new SeekPoint(m8306d(j2), j2));
            }
        }
        return new SeekMap.C4409a(pVar);
    }

    /* renamed from: c */
    public final long m8307c(long j) {
        int i = this.f13834c;
        return this.f13833b + C4643i0.m6241b((((j * this.f13836e) / 8000000) / i) * i, 0L, this.f13835d - i);
    }
}
