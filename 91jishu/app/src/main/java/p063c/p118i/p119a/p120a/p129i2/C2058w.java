package p063c.p118i.p119a.p120a.p129i2;

import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.w */
/* loaded from: classes.dex */
public final class C2058w implements AbstractC2060y {

    /* renamed from: a */
    private final long[] f9023a;

    /* renamed from: b */
    private final long[] f9024b;

    /* renamed from: c */
    private final long f9025c;

    /* renamed from: d */
    private final boolean f9026d;

    public C2058w(long[] jArr, long[] jArr2, long j) {
        C2445f.m17564a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.f9026d = z;
        if (!z || jArr2[0] <= 0) {
            this.f9023a = jArr;
            this.f9024b = jArr2;
        } else {
            int i = length + 1;
            long[] jArr3 = new long[i];
            this.f9023a = jArr3;
            long[] jArr4 = new long[i];
            this.f9024b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f9025c = j;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: f */
    public boolean mo18883f() {
        return this.f9026d;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: h */
    public AbstractC2060y.C2061a mo18882h(long j) {
        if (!this.f9026d) {
            return new AbstractC2060y.C2061a(C2063z.f9032a);
        }
        int m17389h = C2476p0.m17389h(this.f9024b, j, true, true);
        C2063z c2063z = new C2063z(this.f9024b[m17389h], this.f9023a[m17389h]);
        if (c2063z.f9033b == j || m17389h == this.f9024b.length - 1) {
            return new AbstractC2060y.C2061a(c2063z);
        }
        int i = m17389h + 1;
        return new AbstractC2060y.C2061a(c2063z, new C2063z(this.f9024b[i], this.f9023a[i]));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: i */
    public long mo18881i() {
        return this.f9025c;
    }
}
