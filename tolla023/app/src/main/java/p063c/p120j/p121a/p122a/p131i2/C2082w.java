package p063c.p120j.p121a.p122a.p131i2;

import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.w */
/* loaded from: classes.dex */
public final class C2082w implements AbstractC2084y {

    /* renamed from: a */
    private final long[] f9051a;

    /* renamed from: b */
    private final long[] f9052b;

    /* renamed from: c */
    private final long f9053c;

    /* renamed from: d */
    private final boolean f9054d;

    public C2082w(long[] jArr, long[] jArr2, long j) {
        C2469f.m18571a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.f9054d = z;
        if (!z || jArr2[0] <= 0) {
            this.f9051a = jArr;
            this.f9052b = jArr2;
        } else {
            int i = length + 1;
            long[] jArr3 = new long[i];
            this.f9051a = jArr3;
            long[] jArr4 = new long[i];
            this.f9052b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f9053c = j;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: f */
    public boolean mo19890f() {
        return this.f9054d;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: h */
    public AbstractC2084y.C2085a mo19889h(long j) {
        if (!this.f9054d) {
            return new AbstractC2084y.C2085a(C2087z.f9060a);
        }
        int m18396h = C2500p0.m18396h(this.f9052b, j, true, true);
        C2087z c2087z = new C2087z(this.f9052b[m18396h], this.f9051a[m18396h]);
        if (c2087z.f9061b == j || m18396h == this.f9052b.length - 1) {
            return new AbstractC2084y.C2085a(c2087z);
        }
        int i = m18396h + 1;
        return new AbstractC2084y.C2085a(c2087z, new C2087z(this.f9052b[i], this.f9051a[i]));
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: i */
    public long mo19888i() {
        return this.f9053c;
    }
}
