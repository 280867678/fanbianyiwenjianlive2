package p063c.p118i.p119a.p120a.p129i2.p135j0;

import android.util.Pair;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2063z;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2156k;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.j0.e */
/* loaded from: classes.dex */
public final class C1922e implements AbstractC1924g {

    /* renamed from: a */
    private final long[] f8298a;

    /* renamed from: b */
    private final long[] f8299b;

    /* renamed from: c */
    private final long f8300c;

    private C1922e(long[] jArr, long[] jArr2, long j) {
        this.f8298a = jArr;
        this.f8299b = jArr2;
        this.f8300c = j == -9223372036854775807L ? C1856i0.m19599c(jArr2[jArr2.length - 1]) : j;
    }

    /* renamed from: b */
    public static C1922e m19372b(long j, C2156k c2156k, long j2) {
        int length = c2156k.f9292e.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j3 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += c2156k.f9290c + c2156k.f9292e[i3];
            j3 += c2156k.f9291d + c2156k.f9293f[i3];
            jArr[i2] = j;
            jArr2[i2] = j3;
        }
        return new C1922e(jArr, jArr2, j2);
    }

    /* renamed from: c */
    private static Pair<Long, Long> m19371c(long j, long[] jArr, long[] jArr2) {
        Long valueOf;
        Long valueOf2;
        int m17389h = C2476p0.m17389h(jArr, j, true, true);
        long j2 = jArr[m17389h];
        long j3 = jArr2[m17389h];
        int i = m17389h + 1;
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

    @Override // p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1924g
    /* renamed from: a */
    public long mo19353a(long j) {
        return C1856i0.m19599c(((Long) m19371c(j, this.f8298a, this.f8299b).second).longValue());
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1924g
    /* renamed from: d */
    public long mo19350d() {
        return -1L;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: f */
    public boolean mo18883f() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: h */
    public AbstractC2060y.C2061a mo18882h(long j) {
        Pair<Long, Long> m19371c = m19371c(C1856i0.m19598d(C2476p0.m17369r(j, 0L, this.f8300c)), this.f8299b, this.f8298a);
        return new AbstractC2060y.C2061a(new C2063z(C1856i0.m19599c(((Long) m19371c.first).longValue()), ((Long) m19371c.second).longValue()));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: i */
    public long mo18881i() {
        return this.f8300c;
    }
}
