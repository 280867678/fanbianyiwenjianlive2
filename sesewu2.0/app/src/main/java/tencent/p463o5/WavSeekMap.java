package tencent.p463o5;

import tencent.p120d5.SeekMap;
import tencent.p120d5.SeekPoint;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.o5.e */
/* loaded from: classes.dex */
public final class WavSeekMap implements SeekMap {

    /* renamed from: a */
    public final WavHeader f15497a;

    /* renamed from: b */
    public final int f15498b;

    /* renamed from: c */
    public final long f15499c;

    /* renamed from: d */
    public final long f15500d;

    /* renamed from: e */
    public final long f15501e;

    public WavSeekMap(WavHeader cVar, int i, long j, long j2) {
        this.f15497a = cVar;
        this.f15498b = i;
        this.f15499c = j;
        long j3 = (j2 - j) / cVar.f15492d;
        this.f15500d = j3;
        this.f15501e = m6415a(j3);
    }

    /* renamed from: a */
    public final long m6415a(long j) {
        return C6958m0.m637P(j * this.f15498b, 1000000L, this.f15497a.f15491c);
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: f */
    public boolean mo6414f() {
        return true;
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: g */
    public SeekMap.C1490a mo6413g(long j) {
        long j2 = C6958m0.m619j((this.f15497a.f15491c * j) / (this.f15498b * 1000000), 0L, this.f15500d - 1);
        long j3 = (this.f15497a.f15492d * j2) + this.f15499c;
        long a = m6415a(j2);
        SeekPoint sVar = new SeekPoint(a, j3);
        if (a >= j || j2 == this.f15500d - 1) {
            return new SeekMap.C1490a(sVar);
        }
        long j4 = j2 + 1;
        return new SeekMap.C1490a(sVar, new SeekPoint(m6415a(j4), (this.f15497a.f15492d * j4) + this.f15499c));
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: i */
    public long mo6412i() {
        return this.f15501e;
    }
}
