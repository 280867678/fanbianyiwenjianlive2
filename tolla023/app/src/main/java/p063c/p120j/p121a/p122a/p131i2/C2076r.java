package p063c.p120j.p121a.p122a.p131i2;

import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2077s;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.r */
/* loaded from: classes.dex */
public final class C2076r implements AbstractC2084y {

    /* renamed from: a */
    private final C2077s f9030a;

    /* renamed from: b */
    private final long f9031b;

    public C2076r(C2077s c2077s, long j) {
        this.f9030a = c2077s;
        this.f9031b = j;
    }

    /* renamed from: b */
    private C2087z m19918b(long j, long j2) {
        return new C2087z((j * 1000000) / this.f9030a.f9036e, this.f9031b + j2);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: f */
    public boolean mo19890f() {
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: h */
    public AbstractC2084y.C2085a mo19889h(long j) {
        C2469f.m18564h(this.f9030a.f9042k);
        C2077s c2077s = this.f9030a;
        C2077s.C2078a c2078a = c2077s.f9042k;
        long[] jArr = c2078a.f9044a;
        long[] jArr2 = c2078a.f9045b;
        int m18396h = C2500p0.m18396h(jArr, c2077s.m19908j(j), true, false);
        long j2 = 0;
        long j3 = m18396h == -1 ? 0L : jArr[m18396h];
        if (m18396h != -1) {
            j2 = jArr2[m18396h];
        }
        C2087z m19918b = m19918b(j3, j2);
        if (m19918b.f9061b == j || m18396h == jArr.length - 1) {
            return new AbstractC2084y.C2085a(m19918b);
        }
        int i = m18396h + 1;
        return new AbstractC2084y.C2085a(m19918b, m19918b(jArr[i], jArr2[i]));
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
    /* renamed from: i */
    public long mo19888i() {
        return this.f9030a.m19911g();
    }
}
