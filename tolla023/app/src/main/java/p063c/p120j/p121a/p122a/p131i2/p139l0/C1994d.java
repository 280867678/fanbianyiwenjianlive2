package p063c.p120j.p121a.p122a.p131i2.p139l0;

import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.i2.l0.d */
/* loaded from: classes.dex */
public class C1994d implements AbstractC1941j {

    /* renamed from: a */
    public static final AbstractC2062o f8562a = C1988a.f8542b;

    /* renamed from: b */
    private AbstractC1986l f8563b;

    /* renamed from: c */
    private AbstractC1999i f8564c;

    /* renamed from: d */
    private boolean f8565d;

    /* renamed from: a */
    public static /* synthetic */ AbstractC1941j[] m20184a() {
        return new AbstractC1941j[]{new C1994d()};
    }

    /* renamed from: d */
    private static C2461b0 m20183d(C2461b0 c2461b0) {
        c2461b0.m18616P(0);
        return c2461b0;
    }

    @EnsuresNonNullIf(expression = {"streamReader"}, result = true)
    /* renamed from: f */
    private boolean m20182f(AbstractC1952k abstractC1952k) {
        AbstractC1999i c1998h;
        C1996f c1996f = new C1996f();
        if (c1996f.m20174b(abstractC1952k, true) && (c1996f.f8572b & 2) == 2) {
            int min = Math.min(c1996f.f8579i, 8);
            C2461b0 c2461b0 = new C2461b0(min);
            abstractC1952k.mo19896o(c2461b0.m18611d(), 0, min);
            if (C1992c.m20186p(m20183d(c2461b0))) {
                c1998h = new C1992c();
            } else if (C2003j.m20148r(m20183d(c2461b0))) {
                c1998h = new C2003j();
            } else if (C1998h.m20169o(m20183d(c2461b0))) {
                c1998h = new C1998h();
            }
            this.f8564c = c1998h;
            return true;
        }
        return false;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: b */
    public void mo12771b(AbstractC1986l abstractC1986l) {
        this.f8563b = abstractC1986l;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: c */
    public void mo12770c(long j, long j2) {
        AbstractC1999i abstractC1999i = this.f8564c;
        if (abstractC1999i != null) {
            abstractC1999i.m20160m(j, j2);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: e */
    public boolean mo12768e(AbstractC1952k abstractC1952k) {
        try {
            return m20182f(abstractC1952k);
        } catch (C1876h1 unused) {
            return false;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: g */
    public int mo12767g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        C2469f.m18564h(this.f8563b);
        if (this.f8564c == null) {
            if (!m20182f(abstractC1952k)) {
                throw new C1876h1("Failed to determine bitstream type");
            }
            abstractC1952k.mo19899k();
        }
        if (!this.f8565d) {
            AbstractC1891b0 mo12816f = this.f8563b.mo12816f(0, 1);
            this.f8563b.mo12804o();
            this.f8564c.m20165d(this.f8563b, mo12816f);
            this.f8565d = true;
        }
        return this.f8564c.m20164g(abstractC1952k, c2083x);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    public void release() {
    }
}
