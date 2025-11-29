package p063c.p120j.p121a.p122a.p131i2.p137j0;

import android.util.Pair;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2087z;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2180k;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.i2.j0.e */
/* loaded from: classes.dex */
public final class C1946e implements AbstractC1948g {

    /* renamed from: a */
    private final long[] f8326a;

    /* renamed from: b */
    private final long[] f8327b;

    /* renamed from: c */
    private final long f8328c;

    private C1946e(long[] jArr, long[] jArr2, long j) {
        this.f8326a = jArr;
        this.f8327b = jArr2;
        this.f8328c = j == -9223372036854775807L ? C1880i0.m20606c(jArr2[jArr2.length - 1]) : j;
    }

    /* renamed from: b */
    public static C1946e m20379b(long j, C2180k c2180k, long j2) {
        int length = c2180k.f9320e.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j3 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += c2180k.f9318c + c2180k.f9320e[i3];
            j3 += c2180k.f9319d + c2180k.f9321f[i3];
            jArr[i2] = j;
            jArr2[i2] = j3;
        }
        return new C1946e(jArr, jArr2, j2);
    }

    /* renamed from: c */
    private static Pair<Long, Long> m20378c(long j, long[] jArr, long[] jArr2) {
        Long valueOf;
        Long valueOf2;
        int m18396h = C2500p0.m18396h(jArr, j, true, true);
        long j2 = jArr[m18396h];
        long j3 = jArr2[m18396h];
        int i = m18396h + 1;
        if (i == jArr.length) {
            valueOf = Long.valueOf(j2);
            valueOf2 = Long.valueOf(j3);
        } else {
            long j4 = jArr[i];
            long j5 = jArr2[i];
            double d = j4 == j2 ? 0.0d : (j - j2) / (j4 - j2);
            valueOf = Long.valueOf(j);
            valueOf2 = Long.valueOf(((long) (d * (j5 - j3))) + j3);
        }
        return Pair.create(valueOf, valueOf2);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p137j0.AbstractC1948g
    /* renamed from: a */
    public long mo20360a(long j) {
        return C1880i0.m20606c(((Long) m20378c(j, this.f8326a, this.f8327b).second).longValue());
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p137j0.AbstractC1948g
    /* renamed from: d */
    public long mo20357d() {
        return -1L;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: f */
    public boolean mo19890f() {
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: h */
    public AbstractC2084y.C2085a mo19889h(long j) {
        Pair<Long, Long> m20378c = m20378c(C1880i0.m20605d(C2500p0.m18376r(j, 0L, this.f8328c)), this.f8327b, this.f8326a);
        return new AbstractC2084y.C2085a(new C2087z(C1880i0.m20606c(((Long) m20378c.first).longValue()), ((Long) m20378c.second).longValue()));
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: i */
    public long mo19888i() {
        return this.f8328c;
    }
}
