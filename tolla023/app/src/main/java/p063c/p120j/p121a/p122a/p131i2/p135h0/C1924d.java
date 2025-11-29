package p063c.p120j.p121a.p122a.p131i2.p135h0;

import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2087z;

/* renamed from: c.j.a.a.i2.h0.d */
/* loaded from: classes.dex */
public final class C1924d implements AbstractC1986l {

    /* renamed from: a */
    private final long f8178a;

    /* renamed from: b */
    private final AbstractC1986l f8179b;

    /* renamed from: c.j.a.a.i2.h0.d$a */
    /* loaded from: classes.dex */
    class C1925a implements AbstractC2084y {

        /* renamed from: a */
        final /* synthetic */ AbstractC2084y f8180a;

        C1925a(AbstractC2084y abstractC2084y) {
            this.f8180a = abstractC2084y;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
        /* renamed from: f */
        public boolean mo19890f() {
            return this.f8180a.mo19890f();
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
        /* renamed from: h */
        public AbstractC2084y.C2085a mo19889h(long j) {
            AbstractC2084y.C2085a mo19889h = this.f8180a.mo19889h(j);
            C2087z c2087z = mo19889h.f9056a;
            C2087z c2087z2 = new C2087z(c2087z.f9061b, c2087z.f9062c + C1924d.this.f8178a);
            C2087z c2087z3 = mo19889h.f9057b;
            return new AbstractC2084y.C2085a(c2087z2, new C2087z(c2087z3.f9061b, c2087z3.f9062c + C1924d.this.f8178a));
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC2084y
        /* renamed from: i */
        public long mo19888i() {
            return this.f8180a.mo19888i();
        }
    }

    public C1924d(long j, AbstractC1986l abstractC1986l) {
        this.f8178a = j;
        this.f8179b = abstractC1986l;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1986l
    /* renamed from: f */
    public AbstractC1891b0 mo12816f(int i, int i2) {
        return this.f8179b.mo12816f(i, i2);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1986l
    /* renamed from: i */
    public void mo12812i(AbstractC2084y abstractC2084y) {
        this.f8179b.mo12812i(new C1925a(abstractC2084y));
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1986l
    /* renamed from: o */
    public void mo12804o() {
        this.f8179b.mo12804o();
    }
}
