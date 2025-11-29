package tencent.p308j5;

import android.util.Pair;
import tencent.p120d5.SeekMap;
import tencent.p120d5.SeekPoint;
import tencent.p679v4.C;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.j5.e */
/* loaded from: classes.dex */
public final class MlltSeeker implements Seeker {

    /* renamed from: a */
    public final long[] f11503a;

    /* renamed from: b */
    public final long[] f11504b;

    /* renamed from: c */
    public final long f11505c;

    public MlltSeeker(long[] jArr, long[] jArr2, long j) {
        this.f11503a = jArr;
        this.f11504b = jArr2;
        this.f11505c = j == -9223372036854775807L ? C.m2788b(jArr2[jArr2.length - 1]) : j;
    }

    /* renamed from: a */
    public static Pair<Long, Long> m7830a(long j, long[] jArr, long[] jArr2) {
        int f = C6958m0.m623f(jArr, j, true, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // tencent.p308j5.Seeker
    /* renamed from: b */
    public long mo7823b(long j) {
        return C.m2788b(((Long) m7830a(j, this.f11503a, this.f11504b).second).longValue());
    }

    @Override // tencent.p308j5.Seeker
    /* renamed from: d */
    public long mo7822d() {
        return -1L;
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: f */
    public boolean mo6414f() {
        return true;
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: g */
    public SeekMap.C1490a mo6413g(long j) {
        Pair<Long, Long> a = m7830a(C.m2787c(C6958m0.m619j(j, 0L, this.f11505c)), this.f11504b, this.f11503a);
        return new SeekMap.C1490a(new SeekPoint(C.m2788b(((Long) a.first).longValue()), ((Long) a.second).longValue()));
    }

    @Override // tencent.p120d5.SeekMap
    /* renamed from: i */
    public long mo6412i() {
        return this.f11505c;
    }
}
