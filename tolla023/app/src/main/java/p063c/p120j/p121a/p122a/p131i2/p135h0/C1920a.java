package p063c.p120j.p121a.p122a.p131i2.p135h0;

import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p131i2.p138k0.C1975k;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.p150n.C2191c;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.i2.h0.a */
/* loaded from: classes.dex */
public final class C1920a implements AbstractC1941j {

    /* renamed from: b */
    private AbstractC1986l f8162b;

    /* renamed from: c */
    private int f8163c;

    /* renamed from: d */
    private int f8164d;

    /* renamed from: e */
    private int f8165e;

    /* renamed from: g */
    private C2191c f8167g;

    /* renamed from: h */
    private AbstractC1952k f8168h;

    /* renamed from: i */
    private C1923c f8169i;

    /* renamed from: j */
    private C1975k f8170j;

    /* renamed from: a */
    private final C2461b0 f8161a = new C2461b0(12);

    /* renamed from: f */
    private long f8166f = -1;

    /* renamed from: a */
    private void m20471a() {
        m20469f(new C2134a.AbstractC2136b[0]);
        ((AbstractC1986l) C2469f.m18567e(this.f8162b)).mo12804o();
        this.f8162b.mo12812i(new AbstractC2084y.C2086b(-9223372036854775807L));
        this.f8163c = 6;
    }

    /* renamed from: d */
    private static C2191c m20470d(String str, long j) {
        C1921b m20461a;
        if (j == -1 || (m20461a = C1926e.m20461a(str)) == null) {
            return null;
        }
        return m20461a.m20463a(j);
    }

    /* renamed from: f */
    private void m20469f(C2134a.AbstractC2136b... abstractC2136bArr) {
        ((AbstractC1986l) C2469f.m18567e(this.f8162b)).mo12816f(1024, 4).mo12790e(new C2545v0.C2547b().m18026X(new C2134a(abstractC2136bArr)).m18045E());
    }

    /* renamed from: h */
    private void m20468h(AbstractC1952k abstractC1952k) {
        int i;
        this.f8161a.m18620L(2);
        abstractC1952k.readFully(this.f8161a.m18611d(), 0, 2);
        int m18622J = this.f8161a.m18622J();
        this.f8164d = m18622J;
        if (m18622J == 65498) {
            if (this.f8166f == -1) {
                m20471a();
                return;
            }
            i = 4;
        } else if ((m18622J >= 65488 && m18622J <= 65497) || m18622J == 65281) {
            return;
        } else {
            i = 1;
        }
        this.f8163c = i;
    }

    /* renamed from: i */
    private void m20467i(AbstractC1952k abstractC1952k) {
        String m18591x;
        if (this.f8164d == 65505) {
            C2461b0 c2461b0 = new C2461b0(this.f8165e);
            abstractC1952k.readFully(c2461b0.m18611d(), 0, this.f8165e);
            if (this.f8167g == null && "http://ns.adobe.com/xap/1.0/".equals(c2461b0.m18591x()) && (m18591x = c2461b0.m18591x()) != null) {
                C2191c m20470d = m20470d(m18591x, abstractC1952k.mo19906b());
                this.f8167g = m20470d;
                if (m20470d != null) {
                    this.f8166f = m20470d.f9336d;
                }
            }
        } else {
            abstractC1952k.mo19898l(this.f8165e);
        }
        this.f8163c = 0;
    }

    /* renamed from: j */
    private void m20466j(AbstractC1952k abstractC1952k) {
        this.f8161a.m18620L(2);
        abstractC1952k.readFully(this.f8161a.m18611d(), 0, 2);
        this.f8165e = this.f8161a.m18622J() - 2;
        this.f8163c = 2;
    }

    /* renamed from: k */
    private void m20465k(AbstractC1952k abstractC1952k) {
        if (abstractC1952k.mo19904e(this.f8161a.m18611d(), 0, 1, true)) {
            abstractC1952k.mo19899k();
            if (this.f8170j == null) {
                this.f8170j = new C1975k();
            }
            C1923c c1923c = new C1923c(abstractC1952k, this.f8166f);
            this.f8169i = c1923c;
            if (this.f8170j.mo12768e(c1923c)) {
                this.f8170j.mo12771b(new C1924d(this.f8166f, (AbstractC1986l) C2469f.m18567e(this.f8162b)));
                m20464l();
                return;
            }
        }
        m20471a();
    }

    /* renamed from: l */
    private void m20464l() {
        m20469f((C2134a.AbstractC2136b) C2469f.m18567e(this.f8167g));
        this.f8163c = 5;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: b */
    public void mo12771b(AbstractC1986l abstractC1986l) {
        this.f8162b = abstractC1986l;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: c */
    public void mo12770c(long j, long j2) {
        if (j == 0) {
            this.f8163c = 0;
        } else if (this.f8163c != 5) {
        } else {
            ((C1975k) C2469f.m18567e(this.f8170j)).mo12770c(j, j2);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: e */
    public boolean mo12768e(AbstractC1952k abstractC1952k) {
        abstractC1952k.mo19896o(this.f8161a.m18611d(), 0, 12);
        if (this.f8161a.m18622J() == 65496 && this.f8161a.m18622J() == 65505) {
            this.f8161a.m18615Q(2);
            return this.f8161a.m18626F() == 1165519206 && this.f8161a.m18622J() == 0;
        }
        return false;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: g */
    public int mo12767g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        int i = this.f8163c;
        if (i == 0) {
            m20468h(abstractC1952k);
            return 0;
        } else if (i == 1) {
            m20466j(abstractC1952k);
            return 0;
        } else if (i == 2) {
            m20467i(abstractC1952k);
            return 0;
        } else if (i == 4) {
            long position = abstractC1952k.getPosition();
            long j = this.f8166f;
            if (position != j) {
                c2083x.f9055a = j;
                return 1;
            }
            m20465k(abstractC1952k);
            return 0;
        } else if (i != 5) {
            if (i != 6) {
                throw new IllegalStateException();
            }
            return -1;
        } else {
            if (this.f8169i == null || abstractC1952k != this.f8168h) {
                this.f8168h = abstractC1952k;
                this.f8169i = new C1923c(abstractC1952k, this.f8166f);
            }
            int mo12767g = ((C1975k) C2469f.m18567e(this.f8170j)).mo12767g(this.f8169i, c2083x);
            if (mo12767g == 1) {
                c2083x.f9055a += this.f8166f;
            }
            return mo12767g;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    public void release() {
        C1975k c1975k = this.f8170j;
        if (c1975k != null) {
            c1975k.release();
        }
    }
}
