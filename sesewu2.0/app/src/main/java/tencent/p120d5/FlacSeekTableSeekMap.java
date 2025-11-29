package tencent.p120d5;

import tencent.p120d5.FlacStreamMetadata;
import tencent.p120d5.SeekMap;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.d5.l */
/* loaded from: classes.dex */
public final class FlacSeekTableSeekMap implements SeekMap {

    /* renamed from: a */
    public final FlacStreamMetadata f7265a;

    /* renamed from: b */
    public final long f7266b;

    public FlacSeekTableSeekMap(FlacStreamMetadata mVar, long j) {
        this.f7265a = mVar;
        this.f7266b = j;
    }

    /* renamed from: a */
    public final SeekPoint m9224a(long j, long j2) {
        return new SeekPoint((j * 1000000) / this.f7265a.f7271e, this.f7266b + j2);
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: f */
    public boolean mo6414f() {
        return true;
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: g */
    public SeekMap.C1490a mo6413g(long j) {
        C5817h0.m2418v(this.f7265a.f7277k);
        FlacStreamMetadata mVar = this.f7265a;
        FlacStreamMetadata.C1489a aVar = mVar.f7277k;
        long[] jArr = aVar.f7279a;
        long[] jArr2 = aVar.f7280b;
        int f = C6958m0.m623f(jArr, mVar.m9217g(j), true, false);
        long j2 = 0;
        long j3 = f == -1 ? 0L : jArr[f];
        if (f != -1) {
            j2 = jArr2[f];
        }
        SeekPoint a = m9224a(j3, j2);
        if (a.f7295a == j || f == jArr.length - 1) {
            return new SeekMap.C1490a(a);
        }
        int i = f + 1;
        return new SeekMap.C1490a(a, m9224a(jArr[i], jArr2[i]));
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: i */
    public long mo6412i() {
        return this.f7265a.m9220d();
    }
}
