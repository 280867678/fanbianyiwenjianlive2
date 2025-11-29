package p063c.p118i.p119a.p120a.p129i2;

import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2053s;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.r */
/* loaded from: classes.dex */
public final class C2052r implements AbstractC2060y {

    /* renamed from: a */
    private final C2053s f9002a;

    /* renamed from: b */
    private final long f9003b;

    public C2052r(C2053s c2053s, long j) {
        this.f9002a = c2053s;
        this.f9003b = j;
    }

    /* renamed from: b */
    private C2063z m18911b(long j, long j2) {
        return new C2063z((j * 1000000) / this.f9002a.f9008e, this.f9003b + j2);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: f */
    public boolean mo18883f() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: h */
    public AbstractC2060y.C2061a mo18882h(long j) {
        C2445f.m17557h(this.f9002a.f9014k);
        C2053s c2053s = this.f9002a;
        C2053s.C2054a c2054a = c2053s.f9014k;
        long[] jArr = c2054a.f9016a;
        long[] jArr2 = c2054a.f9017b;
        int m17389h = C2476p0.m17389h(jArr, c2053s.m18901j(j), true, false);
        long j2 = 0;
        long j3 = m17389h == -1 ? 0L : jArr[m17389h];
        if (m17389h != -1) {
            j2 = jArr2[m17389h];
        }
        C2063z m18911b = m18911b(j3, j2);
        if (m18911b.f9033b == j || m17389h == jArr.length - 1) {
            return new AbstractC2060y.C2061a(m18911b);
        }
        int i = m17389h + 1;
        return new AbstractC2060y.C2061a(m18911b, m18911b(jArr[i], jArr2[i]));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: i */
    public long mo18881i() {
        return this.f9002a.m18904g();
    }
}
