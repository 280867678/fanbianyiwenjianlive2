package p063c.p118i.p119a.p120a.p129i2.p135j0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2063z;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2486v;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.i2.j0.d */
/* loaded from: classes.dex */
public final class C1921d implements AbstractC1924g {

    /* renamed from: a */
    private final long f8294a;

    /* renamed from: b */
    private final C2486v f8295b;

    /* renamed from: c */
    private final C2486v f8296c;

    /* renamed from: d */
    private long f8297d;

    public C1921d(long j, long j2, long j3) {
        this.f8297d = j;
        this.f8294a = j3;
        C2486v c2486v = new C2486v();
        this.f8295b = c2486v;
        C2486v c2486v2 = new C2486v();
        this.f8296c = c2486v2;
        c2486v.m17294a(0L);
        c2486v2.m17294a(j2);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1924g
    /* renamed from: a */
    public long mo19353a(long j) {
        return this.f8295b.m17293b(C2476p0.m17395e(this.f8296c, j, true, true));
    }

    /* renamed from: b */
    public boolean m19375b(long j) {
        C2486v c2486v = this.f8295b;
        return j - c2486v.m17293b(c2486v.m17292c() - 1) < 100000;
    }

    /* renamed from: c */
    public void m19374c(long j, long j2) {
        if (m19375b(j)) {
            return;
        }
        this.f8295b.m17294a(j);
        this.f8296c.m17294a(j2);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1924g
    /* renamed from: d */
    public long mo19350d() {
        return this.f8294a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m19373e(long j) {
        this.f8297d = j;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: f */
    public boolean mo18883f() {
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: h */
    public AbstractC2060y.C2061a mo18882h(long j) {
        int m17395e = C2476p0.m17395e(this.f8295b, j, true, true);
        C2063z c2063z = new C2063z(this.f8295b.m17293b(m17395e), this.f8296c.m17293b(m17395e));
        if (c2063z.f9033b == j || m17395e == this.f8295b.m17292c() - 1) {
            return new AbstractC2060y.C2061a(c2063z);
        }
        int i = m17395e + 1;
        return new AbstractC2060y.C2061a(c2063z, new C2063z(this.f8295b.m17293b(i), this.f8296c.m17293b(i)));
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC2060y
    /* renamed from: i */
    public long mo18881i() {
        return this.f8297d;
    }
}
