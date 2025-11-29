package p063c.p118i.p119a.p120a.p129i2.p133h0;

import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p129i2.p136k0.C1933k;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.p148n.C2149c;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.i2.h0.a */
/* loaded from: classes.dex */
public final class C1878a implements AbstractC1899j {

    /* renamed from: b */
    private AbstractC1944l f8128b;

    /* renamed from: c */
    private int f8129c;

    /* renamed from: d */
    private int f8130d;

    /* renamed from: e */
    private int f8131e;

    /* renamed from: g */
    private C2149c f8133g;

    /* renamed from: h */
    private AbstractC1910k f8134h;

    /* renamed from: i */
    private C1881c f8135i;

    /* renamed from: j */
    private C1933k f8136j;

    /* renamed from: a */
    private final C2419b0 f8127a = new C2419b0(12);

    /* renamed from: f */
    private long f8132f = -1;

    /* renamed from: a */
    private void m9012a() {
        m9014f(new C2092a.AbstractC2094b[0]);
        ((AbstractC1944l) C2427f.m11766e(this.f8128b)).mo7665o();
        this.f8128b.mo7664i(new AbstractC2042y.C2044b(-9223372036854775807L));
        this.f8129c = 6;
    }

    /* renamed from: d */
    private static C2149c m9013d(String str, long j) {
        C1879b m9034a;
        if (j == -1 || (m9034a = C1884e.m9034a(str)) == null) {
            return null;
        }
        return m9034a.mo7662a(j);
    }

    /* renamed from: f */
    private void m9014f(C2092a.AbstractC2094b... abstractC2094bArr) {
        ((AbstractC1944l) C2427f.m11766e(this.f8128b)).mo7663f(1024, 4).mo7626e(new C2503v0.C2505b().mo9069X(new C2092a(abstractC2094bArr)).mo9050E());
    }

    /* renamed from: h */
    private void m9015h(AbstractC1910k abstractC1910k) {
        int i;
        this.f8127a.mo8861L(2);
        abstractC1910k.readFully(this.f8127a.mo8870d(), 0, 2);
        int mo8859J = this.f8127a.mo8859J();
        this.f8130d = mo8859J;
        if (mo8859J == 65498) {
            if (this.f8132f == -1) {
                m9012a();
                return;
            }
            i = 4;
        } else if ((mo8859J >= 65488 && mo8859J <= 65497) || mo8859J == 65281) {
            return;
        } else {
            i = 1;
        }
        this.f8129c = i;
    }

    /* renamed from: i */
    private void m9016i(AbstractC1910k abstractC1910k) {
        String mo8890x;
        if (this.f8130d == 65505) {
            C2419b0 c2419b0 = new C2419b0(this.f8131e);
            abstractC1910k.readFully(c2419b0.mo8870d(), 0, this.f8131e);
            if (this.f8133g == null && "http://ns.adobe.com/xap/1.0/".equals(c2419b0.mo8890x()) && (mo8890x = c2419b0.mo8890x()) != null) {
                C2149c m9013d = m9013d(mo8890x, abstractC1910k.mo7642b());
                this.f8133g = m9013d;
                if (m9013d != null) {
                    this.f8132f = m9013d.f9302d;
                }
            }
        } else {
            abstractC1910k.mo7651l(this.f8131e);
        }
        this.f8129c = 0;
    }

    /* renamed from: j */
    private void m9017j(AbstractC1910k abstractC1910k) {
        this.f8127a.mo8861L(2);
        abstractC1910k.readFully(this.f8127a.mo8870d(), 0, 2);
        this.f8131e = this.f8127a.mo8859J() - 2;
        this.f8129c = 2;
    }

    /* renamed from: k */
    private void m9018k(AbstractC1910k abstractC1910k) {
        if (abstractC1910k.mo7644e(this.f8127a.mo8870d(), 0, 1, true)) {
            abstractC1910k.mo7650k();
            if (this.f8136j == null) {
                this.f8136j = new C1933k();
            }
            C1881c c1881c = new C1881c(abstractC1910k, this.f8132f);
            this.f8135i = c1881c;
            if (this.f8136j.mo7638e(c1881c)) {
                this.f8136j.mo7636b(new C1882d(this.f8132f, (AbstractC1944l) C2427f.m11766e(this.f8128b)));
                m9019l();
                return;
            }
        }
        m9012a();
    }

    /* renamed from: l */
    private void m9019l() {
        m9014f((C2092a.AbstractC2094b) C2427f.m11766e(this.f8133g));
        this.f8129c = 5;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: b */
    public void mo7636b(AbstractC1944l abstractC1944l) {
        this.f8128b = abstractC1944l;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: c */
    public void mo7637c(long j, long j2) {
        if (j == 0) {
            this.f8129c = 0;
        } else if (this.f8129c != 5) {
        } else {
            ((C1933k) C2427f.m11766e(this.f8136j)).mo7637c(j, j2);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: e */
    public boolean mo7638e(AbstractC1910k abstractC1910k) {
        abstractC1910k.mo7653o(this.f8127a.mo8870d(), 0, 12);
        if (this.f8127a.mo8859J() == 65496 && this.f8127a.mo8859J() == 65505) {
            this.f8127a.mo8866Q(2);
            return this.f8127a.mo8855F() == 1165519206 && this.f8127a.mo8859J() == 0;
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: g */
    public int mo7639g(AbstractC1910k abstractC1910k, C2041x c2041x) {
        int i = this.f8129c;
        if (i == 0) {
            m9015h(abstractC1910k);
            return 0;
        } else if (i == 1) {
            m9017j(abstractC1910k);
            return 0;
        } else if (i == 2) {
            m9016i(abstractC1910k);
            return 0;
        } else if (i == 4) {
            long position = abstractC1910k.getPosition();
            long j = this.f8132f;
            if (position != j) {
                c2041x.f9021a = j;
                return 1;
            }
            m9018k(abstractC1910k);
            return 0;
        } else if (i != 5) {
            if (i != 6) {
                throw new IllegalStateException();
            }
            return -1;
        } else {
            if (this.f8135i == null || abstractC1910k != this.f8134h) {
                this.f8134h = abstractC1910k;
                this.f8135i = new C1881c(abstractC1910k, this.f8132f);
            }
            int mo7639g = ((C1933k) C2427f.m11766e(this.f8136j)).mo7639g(this.f8135i, c2041x);
            if (mo7639g == 1) {
                c2041x.f9021a += this.f8132f;
            }
            return mo7639g;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    public void release() {
        C1933k c1933k = this.f8136j;
        if (c1933k != null) {
            c1933k.release();
        }
    }
}
