package p063c.p120j.p121a.p122a.p131i2.p141n0;

import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2029i0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;

/* renamed from: c.j.a.a.i2.n0.n */
/* loaded from: classes.dex */
public final class C2040n implements AbstractC2041o {

    /* renamed from: a */
    private final List<AbstractC2029i0.C2030a> f8793a;

    /* renamed from: b */
    private final AbstractC1891b0[] f8794b;

    /* renamed from: c */
    private boolean f8795c;

    /* renamed from: d */
    private int f8796d;

    /* renamed from: e */
    private int f8797e;

    /* renamed from: f */
    private long f8798f;

    public C2040n(List<AbstractC2029i0.C2030a> list) {
        this.f8793a = list;
        this.f8794b = new AbstractC1891b0[list.size()];
    }

    /* renamed from: a */
    private boolean m20038a(C2461b0 c2461b0, int i) {
        if (c2461b0.m18614a() == 0) {
            return false;
        }
        if (c2461b0.m18628D() != i) {
            this.f8795c = false;
        }
        this.f8796d--;
        return this.f8795c;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: b */
    public void mo19984b(C2461b0 c2461b0) {
        AbstractC1891b0[] abstractC1891b0Arr;
        if (this.f8795c) {
            if (this.f8796d == 2 && !m20038a(c2461b0, 32)) {
                return;
            }
            if (this.f8796d == 1 && !m20038a(c2461b0, 0)) {
                return;
            }
            int m18610e = c2461b0.m18610e();
            int m18614a = c2461b0.m18614a();
            for (AbstractC1891b0 abstractC1891b0 : this.f8794b) {
                c2461b0.m18616P(m18610e);
                abstractC1891b0.mo12791c(c2461b0, m18614a);
            }
            this.f8797e += m18614a;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: c */
    public void mo19983c() {
        this.f8795c = false;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: d */
    public void mo19982d() {
        if (this.f8795c) {
            for (AbstractC1891b0 abstractC1891b0 : this.f8794b) {
                abstractC1891b0.mo12785d(this.f8798f, 1, this.f8797e, 0, null);
            }
            this.f8795c = false;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: e */
    public void mo19981e(AbstractC1986l abstractC1986l, AbstractC2029i0.C2033d c2033d) {
        for (int i = 0; i < this.f8794b.length; i++) {
            AbstractC2029i0.C2030a c2030a = this.f8793a.get(i);
            c2033d.m20080a();
            AbstractC1891b0 mo12816f = abstractC1986l.mo12816f(c2033d.m20078c(), 3);
            mo12816f.mo12790e(new C2545v0.C2547b().m18031S(c2033d.m20079b()).m18014e0("application/dvbsubs").m18030T(Collections.singletonList(c2030a.f8733c)).m18028V(c2030a.f8731a).m18045E());
            this.f8794b[i] = mo12816f;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.p141n0.AbstractC2041o
    /* renamed from: f */
    public void mo19980f(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.f8795c = true;
        this.f8798f = j;
        this.f8797e = 0;
        this.f8796d = 2;
    }
}
