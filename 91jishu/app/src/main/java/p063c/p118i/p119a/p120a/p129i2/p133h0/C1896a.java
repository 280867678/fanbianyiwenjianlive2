package p063c.p118i.p119a.p120a.p129i2.p133h0;

import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1951k;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p148n.C2167c;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.i2.h0.a */
/* loaded from: classes.dex */
public final class C1896a implements AbstractC1917j {

    /* renamed from: b */
    private AbstractC1962l f8134b;

    /* renamed from: c */
    private int f8135c;

    /* renamed from: d */
    private int f8136d;

    /* renamed from: e */
    private int f8137e;

    /* renamed from: g */
    private C2167c f8139g;

    /* renamed from: h */
    private AbstractC1928k f8140h;

    /* renamed from: i */
    private C1899c f8141i;

    /* renamed from: j */
    private C1951k f8142j;

    /* renamed from: a */
    private final C2437b0 f8133a = new C2437b0(12);

    /* renamed from: f */
    private long f8138f = -1;

    /* renamed from: a */
    private void m19464a() {
        m19462f(new C2110a.AbstractC2112b[0]);
        ((AbstractC1962l) C2445f.m17560e(this.f8134b)).mo11894o();
        this.f8134b.mo11902i(new AbstractC2060y.C2062b(-9223372036854775807L));
        this.f8135c = 6;
    }

    /* renamed from: d */
    private static C2167c m19463d(String str, long j) {
        C1897b m19454a;
        if (j == -1 || (m19454a = C1902e.m19454a(str)) == null) {
            return null;
        }
        return m19454a.m19456a(j);
    }

    /* renamed from: f */
    private void m19462f(C2110a.AbstractC2112b... abstractC2112bArr) {
        ((AbstractC1962l) C2445f.m17560e(this.f8134b)).mo11906f(1024, 4).mo11880e(new C2521v0.C2523b().m17019X(new C2110a(abstractC2112bArr)).m17038E());
    }

    /* renamed from: h */
    private void m19461h(AbstractC1928k abstractC1928k) {
        int i;
        this.f8133a.m17613L(2);
        abstractC1928k.readFully(this.f8133a.m17604d(), 0, 2);
        int m17615J = this.f8133a.m17615J();
        this.f8136d = m17615J;
        if (m17615J == 65498) {
            if (this.f8138f == -1) {
                m19464a();
                return;
            }
            i = 4;
        } else if ((m17615J >= 65488 && m17615J <= 65497) || m17615J == 65281) {
            return;
        } else {
            i = 1;
        }
        this.f8135c = i;
    }

    /* renamed from: i */
    private void m19460i(AbstractC1928k abstractC1928k) {
        String m17584x;
        if (this.f8136d == 65505) {
            C2437b0 c2437b0 = new C2437b0(this.f8137e);
            abstractC1928k.readFully(c2437b0.m17604d(), 0, this.f8137e);
            if (this.f8139g == null && "http://ns.adobe.com/xap/1.0/".equals(c2437b0.m17584x()) && (m17584x = c2437b0.m17584x()) != null) {
                C2167c m19463d = m19463d(m17584x, abstractC1928k.mo18899b());
                this.f8139g = m19463d;
                if (m19463d != null) {
                    this.f8138f = m19463d.f9308d;
                }
            }
        } else {
            abstractC1928k.mo18891l(this.f8137e);
        }
        this.f8135c = 0;
    }

    /* renamed from: j */
    private void m19459j(AbstractC1928k abstractC1928k) {
        this.f8133a.m17613L(2);
        abstractC1928k.readFully(this.f8133a.m17604d(), 0, 2);
        this.f8137e = this.f8133a.m17615J() - 2;
        this.f8135c = 2;
    }

    /* renamed from: k */
    private void m19458k(AbstractC1928k abstractC1928k) {
        if (abstractC1928k.mo18897e(this.f8133a.m17604d(), 0, 1, true)) {
            abstractC1928k.mo18892k();
            if (this.f8142j == null) {
                this.f8142j = new C1951k();
            }
            C1899c c1899c = new C1899c(abstractC1928k, this.f8138f);
            this.f8141i = c1899c;
            if (this.f8142j.mo11858e(c1899c)) {
                this.f8142j.mo11861b(new C1900d(this.f8138f, (AbstractC1962l) C2445f.m17560e(this.f8134b)));
                m19457l();
                return;
            }
        }
        m19464a();
    }

    /* renamed from: l */
    private void m19457l() {
        m19462f((C2110a.AbstractC2112b) C2445f.m17560e(this.f8139g));
        this.f8135c = 5;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: b */
    public void mo11861b(AbstractC1962l abstractC1962l) {
        this.f8134b = abstractC1962l;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: c */
    public void mo11860c(long j, long j2) {
        if (j == 0) {
            this.f8135c = 0;
        } else if (this.f8135c != 5) {
        } else {
            ((C1951k) C2445f.m17560e(this.f8142j)).mo11860c(j, j2);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: e */
    public boolean mo11858e(AbstractC1928k abstractC1928k) {
        abstractC1928k.mo18889o(this.f8133a.m17604d(), 0, 12);
        if (this.f8133a.m17615J() == 65496 && this.f8133a.m17615J() == 65505) {
            this.f8133a.m17608Q(2);
            return this.f8133a.m17619F() == 1165519206 && this.f8133a.m17615J() == 0;
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: g */
    public int mo11857g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        int i = this.f8135c;
        if (i == 0) {
            m19461h(abstractC1928k);
            return 0;
        } else if (i == 1) {
            m19459j(abstractC1928k);
            return 0;
        } else if (i == 2) {
            m19460i(abstractC1928k);
            return 0;
        } else if (i == 4) {
            long position = abstractC1928k.getPosition();
            long j = this.f8138f;
            if (position != j) {
                c2059x.f9027a = j;
                return 1;
            }
            m19458k(abstractC1928k);
            return 0;
        } else if (i != 5) {
            if (i != 6) {
                throw new IllegalStateException();
            }
            return -1;
        } else {
            if (this.f8141i == null || abstractC1928k != this.f8140h) {
                this.f8140h = abstractC1928k;
                this.f8141i = new C1899c(abstractC1928k, this.f8138f);
            }
            int mo11857g = ((C1951k) C2445f.m17560e(this.f8142j)).mo11857g(this.f8141i, c2059x);
            if (mo11857g == 1) {
                c2059x.f9027a += this.f8138f;
            }
            return mo11857g;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    public void release() {
        C1951k c1951k = this.f8142j;
        if (c1951k != null) {
            c1951k.release();
        }
    }
}
