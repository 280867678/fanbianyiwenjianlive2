package p063c.p120j.p121a.p122a;

import p063c.p120j.p121a.p122a.AbstractC2563y1;

/* renamed from: c.j.a.a.k0 */
/* loaded from: classes.dex */
public class C2132k0 implements AbstractC2089j0 {

    /* renamed from: a */
    private final AbstractC2563y1.C2566c f9233a;

    /* renamed from: b */
    private long f9234b;

    /* renamed from: c */
    private long f9235c;

    public C2132k0() {
        this(15000L, 5000L);
    }

    public C2132k0(long j, long j2) {
        this.f9235c = j;
        this.f9234b = j2;
        this.f9233a = new AbstractC2563y1.C2566c();
    }

    /* renamed from: o */
    private static void m19651o(AbstractC2225m1 abstractC2225m1, long j) {
        long currentPosition = abstractC2225m1.getCurrentPosition() + j;
        long duration = abstractC2225m1.getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        abstractC2225m1.mo17922h(abstractC2225m1.mo17889y(), Math.max(currentPosition, 0L));
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2089j0
    /* renamed from: a */
    public boolean mo19665a(AbstractC2225m1 abstractC2225m1, C2090j1 c2090j1) {
        abstractC2225m1.mo17928d(c2090j1);
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2089j0
    /* renamed from: b */
    public boolean mo19664b(AbstractC2225m1 abstractC2225m1, int i) {
        abstractC2225m1.mo17965K(i);
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2089j0
    /* renamed from: c */
    public boolean mo19663c(AbstractC2225m1 abstractC2225m1) {
        if (!mo19655k() || !abstractC2225m1.mo19486r()) {
            return true;
        }
        m19651o(abstractC2225m1, this.f9235c);
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2089j0
    /* renamed from: d */
    public boolean mo19662d() {
        return this.f9234b > 0;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2089j0
    /* renamed from: e */
    public boolean mo19661e(AbstractC2225m1 abstractC2225m1) {
        if (!mo19662d() || !abstractC2225m1.mo19486r()) {
            return true;
        }
        m19651o(abstractC2225m1, -this.f9234b);
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2089j0
    /* renamed from: f */
    public boolean mo19660f(AbstractC2225m1 abstractC2225m1, int i, long j) {
        abstractC2225m1.mo17922h(i, j);
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2089j0
    /* renamed from: g */
    public boolean mo19659g(AbstractC2225m1 abstractC2225m1, boolean z) {
        abstractC2225m1.mo17914l(z);
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2089j0
    /* renamed from: h */
    public boolean mo19658h(AbstractC2225m1 abstractC2225m1) {
        abstractC2225m1.mo17927e();
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2089j0
    /* renamed from: i */
    public boolean mo19657i(AbstractC2225m1 abstractC2225m1) {
        AbstractC2563y1 mo17952R = abstractC2225m1.mo17952R();
        if (!mo17952R.m17829q() && !abstractC2225m1.mo17926f()) {
            int mo17889y = abstractC2225m1.mo17889y();
            mo17952R.m17830n(mo17889y, this.f9233a);
            int mo19488E = abstractC2225m1.mo19488E();
            boolean z = this.f9233a.m17806f() && !this.f9233a.f10847j;
            if (mo19488E != -1 && (abstractC2225m1.getCurrentPosition() <= 3000 || z)) {
                abstractC2225m1.mo17922h(mo19488E, -9223372036854775807L);
            } else if (!z) {
                abstractC2225m1.mo17922h(mo17889y, 0L);
            }
        }
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2089j0
    /* renamed from: j */
    public boolean mo19656j(AbstractC2225m1 abstractC2225m1) {
        AbstractC2563y1 mo17952R = abstractC2225m1.mo17952R();
        if (!mo17952R.m17829q() && !abstractC2225m1.mo17926f()) {
            int mo17889y = abstractC2225m1.mo17889y();
            mo17952R.m17830n(mo17889y, this.f9233a);
            int mo19487L = abstractC2225m1.mo19487L();
            if (mo19487L != -1) {
                abstractC2225m1.mo17922h(mo19487L, -9223372036854775807L);
            } else if (this.f9233a.m17806f() && this.f9233a.f10848k) {
                abstractC2225m1.mo17922h(mo17889y, -9223372036854775807L);
            }
        }
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2089j0
    /* renamed from: k */
    public boolean mo19655k() {
        return this.f9235c > 0;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2089j0
    /* renamed from: l */
    public boolean mo19654l(AbstractC2225m1 abstractC2225m1, boolean z) {
        abstractC2225m1.mo17982B(z);
        return true;
    }

    /* renamed from: m */
    public long m19653m() {
        return this.f9235c;
    }

    /* renamed from: n */
    public long m19652n() {
        return this.f9234b;
    }

    @Deprecated
    /* renamed from: p */
    public void m19650p(long j) {
        this.f9235c = j;
    }

    @Deprecated
    /* renamed from: q */
    public void m19649q(long j) {
        this.f9234b = j;
    }
}
