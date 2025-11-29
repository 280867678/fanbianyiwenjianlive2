package p063c.p118i.p119a.p120a.p129i2;

import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2035s;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.r */
/* loaded from: classes.dex */
public final class C2034r implements AbstractC2042y {

    /* renamed from: a */
    private final C2035s f8996a;

    /* renamed from: b */
    private final long f8997b;

    public C2034r(C2035s c2035s, long j) {
        this.f8996a = c2035s;
        this.f8997b = j;
    }

    /* renamed from: b */
    private C2045z m9825b(long j, long j2) {
        return new C2045z((j * 1000000) / this.f8996a.f9002e, this.f8997b + j2);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: f */
    public boolean mo7615f() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: h */
    public AbstractC2042y.C2043a mo7616h(long j) {
        C2427f.m11769h(this.f8996a.f9008k);
        C2035s c2035s = this.f8996a;
        C2035s.C2036a c2036a = c2035s.f9008k;
        long[] jArr = c2036a.f9010a;
        long[] jArr2 = c2036a.f9011b;
        int m11960h = C2458p0.m11960h(jArr, c2035s.mo7835j(j), true, false);
        long j2 = 0;
        long j3 = m11960h == -1 ? 0L : jArr[m11960h];
        if (m11960h != -1) {
            j2 = jArr2[m11960h];
        }
        C2045z m9825b = m9825b(j3, j2);
        if (m9825b.f9027b == j || m11960h == jArr.length - 1) {
            return new AbstractC2042y.C2043a(m9825b);
        }
        int i = m11960h + 1;
        return new AbstractC2042y.C2043a(m9825b, m9825b(jArr[i], jArr2[i]));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2042y
    /* renamed from: i */
    public long mo7617i() {
        return this.f8996a.mo7832g();
    }
}
