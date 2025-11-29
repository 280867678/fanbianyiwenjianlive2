package p063c.p118i.p119a.p120a.p129i2.p135j0;

import android.util.Pair;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2045z;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2138k;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.j0.e */
/* loaded from: classes.dex */
public final class C1904e implements AbstractC1906g {

    /* renamed from: a */
    private final long[] f8292a;

    /* renamed from: b */
    private final long[] f8293b;

    /* renamed from: c */
    private final long f8294c;

    private C1904e(long[] jArr, long[] jArr2, long j) {
        this.f8292a = jArr;
        this.f8293b = jArr2;
        this.f8294c = j == -9223372036854775807L ? C1838i0.m8817c(jArr2[jArr2.length - 1]) : j;
    }

    /* renamed from: b */
    public static C1904e m9152b(long j, C2138k c2138k, long j2) {
        int length = c2138k.f9286e.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j3 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += c2138k.f9284c + c2138k.f9286e[i3];
            j3 += c2138k.f9285d + c2138k.f9287f[i3];
            jArr[i2] = j;
            jArr2[i2] = j3;
        }
        return new C1904e(jArr, jArr2, j2);
    }

    /* renamed from: c */
    private static Pair<Long, Long> m9153c(long j, long[] jArr, long[] jArr2) {
        Long valueOf;
        Long valueOf2;
        int m11960h = C2458p0.m11960h(jArr, j, true, true);
        long j2 = jArr[m11960h];
        long j3 = jArr2[m11960h];
        int i = m11960h + 1;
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

    @Override // p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1906g
    /* renamed from: a */
    public long mo7699a(long j) {
        return C1838i0.m8817c(((Long) m9153c(j, this.f8292a, this.f8293b).second).longValue());
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1906g
    /* renamed from: d */
    public long mo7700d() {
        return -1L;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: f */
    public boolean mo7615f() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: h */
    public AbstractC2042y.C2043a mo7616h(long j) {
        Pair<Long, Long> m9153c = m9153c(C1838i0.m8818d(C2458p0.m11980r(j, 0L, this.f8294c)), this.f8293b, this.f8292a);
        return new AbstractC2042y.C2043a(new C2045z(C1838i0.m8817c(((Long) m9153c.first).longValue()), ((Long) m9153c.second).longValue()));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: i */
    public long mo7617i() {
        return this.f8294c;
    }
}
