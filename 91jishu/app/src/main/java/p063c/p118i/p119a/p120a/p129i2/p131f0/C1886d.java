package p063c.p118i.p119a.p120a.p129i2.p131f0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2048p;
import p063c.p118i.p119a.p120a.p129i2.C2050q;
import p063c.p118i.p119a.p120a.p129i2.C2052r;
import p063c.p118i.p119a.p120a.p129i2.C2053s;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.f0.d */
/* loaded from: classes.dex */
public final class C1886d implements AbstractC1917j {

    /* renamed from: a */
    public static final AbstractC2038o f8066a = C1881a.f8061b;

    /* renamed from: b */
    private final byte[] f8067b;

    /* renamed from: c */
    private final C2437b0 f8068c;

    /* renamed from: d */
    private final boolean f8069d;

    /* renamed from: e */
    private final C2048p.C2049a f8070e;

    /* renamed from: f */
    private AbstractC1962l f8071f;

    /* renamed from: g */
    private AbstractC1867b0 f8072g;

    /* renamed from: h */
    private int f8073h;

    /* renamed from: i */
    private C2110a f8074i;

    /* renamed from: j */
    private C2053s f8075j;

    /* renamed from: k */
    private int f8076k;

    /* renamed from: l */
    private int f8077l;

    /* renamed from: m */
    private C1883c f8078m;

    /* renamed from: n */
    private int f8079n;

    /* renamed from: o */
    private long f8080o;

    public C1886d() {
        this(0);
    }

    public C1886d(int i) {
        this.f8067b = new byte[42];
        this.f8068c = new C2437b0(new byte[32768], 0);
        this.f8069d = (i & 1) == 0 ? false : true;
        this.f8070e = new C2048p.C2049a();
        this.f8073h = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
        r5.m17609P(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
        return r4.f8070e.f9000a;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private long m19505a(C2437b0 c2437b0, boolean z) {
        boolean z2;
        C2445f.m17560e(this.f8075j);
        int m17603e = c2437b0.m17603e();
        while (true) {
            if (m17603e > c2437b0.m17602f() - 16) {
                if (!z) {
                    c2437b0.m17609P(m17603e);
                    return -1L;
                }
                while (m17603e <= c2437b0.m17602f() - this.f8076k) {
                    c2437b0.m17609P(m17603e);
                    boolean z3 = false;
                    try {
                        z2 = C2048p.m18929d(c2437b0, this.f8075j, this.f8077l, this.f8070e);
                    } catch (IndexOutOfBoundsException unused) {
                        z2 = false;
                    }
                    if (c2437b0.m17603e() <= c2437b0.m17602f()) {
                        z3 = z2;
                    }
                    if (!z3) {
                        m17603e++;
                    }
                }
                c2437b0.m17609P(c2437b0.m17602f());
                return -1L;
            }
            c2437b0.m17609P(m17603e);
            if (C2048p.m18929d(c2437b0, this.f8075j, this.f8077l, this.f8070e)) {
                break;
            }
            m17603e++;
        }
    }

    /* renamed from: d */
    private void m19504d(AbstractC1928k abstractC1928k) {
        this.f8077l = C2050q.m18921b(abstractC1928k);
        ((AbstractC1962l) C2476p0.m17387i(this.f8071f)).mo11902i(m19503f(abstractC1928k.getPosition(), abstractC1928k.mo18899b()));
        this.f8073h = 5;
    }

    /* renamed from: f */
    private AbstractC2060y m19503f(long j, long j2) {
        C2445f.m17560e(this.f8075j);
        C2053s c2053s = this.f8075j;
        if (c2053s.f9014k != null) {
            return new C2052r(c2053s, j);
        }
        if (j2 == -1 || c2053s.f9013j <= 0) {
            return new AbstractC2060y.C2062b(c2053s.m18904g());
        }
        C1883c c1883c = new C1883c(c2053s, this.f8077l, j, j2);
        this.f8078m = c1883c;
        return c1883c.m19582b();
    }

    /* renamed from: h */
    private void m19502h(AbstractC1928k abstractC1928k) {
        byte[] bArr = this.f8067b;
        abstractC1928k.mo18889o(bArr, 0, bArr.length);
        abstractC1928k.mo18892k();
        this.f8073h = 2;
    }

    /* renamed from: i */
    public static /* synthetic */ AbstractC1917j[] m19501i() {
        return new AbstractC1917j[]{new C1886d()};
    }

    /* renamed from: j */
    private void m19500j() {
        ((AbstractC1867b0) C2476p0.m17387i(this.f8072g)).mo11875d((this.f8080o * 1000000) / ((C2053s) C2476p0.m17387i(this.f8075j)).f9008e, 1, this.f8079n, 0, null);
    }

    /* renamed from: k */
    private int m19499k(AbstractC1928k abstractC1928k, C2059x c2059x) {
        boolean z;
        C2445f.m17560e(this.f8072g);
        C2445f.m17560e(this.f8075j);
        C1883c c1883c = this.f8078m;
        if (c1883c == null || !c1883c.m19580d()) {
            if (this.f8080o == -1) {
                this.f8080o = C2048p.m18924i(abstractC1928k, this.f8075j);
                return 0;
            }
            int m17602f = this.f8068c.m17602f();
            if (m17602f < 32768) {
                int read = abstractC1928k.read(this.f8068c.m17604d(), m17602f, 32768 - m17602f);
                z = read == -1;
                if (!z) {
                    this.f8068c.m17610O(m17602f + read);
                } else if (this.f8068c.m17607a() == 0) {
                    m19500j();
                    return -1;
                }
            } else {
                z = false;
            }
            int m17603e = this.f8068c.m17603e();
            int i = this.f8079n;
            int i2 = this.f8076k;
            if (i < i2) {
                C2437b0 c2437b0 = this.f8068c;
                c2437b0.m17608Q(Math.min(i2 - i, c2437b0.m17607a()));
            }
            long m19505a = m19505a(this.f8068c, z);
            int m17603e2 = this.f8068c.m17603e() - m17603e;
            this.f8068c.m17609P(m17603e);
            this.f8072g.mo11881c(this.f8068c, m17603e2);
            this.f8079n += m17603e2;
            if (m19505a != -1) {
                m19500j();
                this.f8079n = 0;
                this.f8080o = m19505a;
            }
            if (this.f8068c.m17607a() < 16) {
                int m17607a = this.f8068c.m17607a();
                System.arraycopy(this.f8068c.m17604d(), this.f8068c.m17603e(), this.f8068c.m17604d(), 0, m17607a);
                this.f8068c.m17609P(0);
                this.f8068c.m17610O(m17607a);
            }
            return 0;
        }
        return this.f8078m.m19581c(abstractC1928k, c2059x);
    }

    /* renamed from: l */
    private void m19498l(AbstractC1928k abstractC1928k) {
        this.f8074i = C2050q.m18919d(abstractC1928k, !this.f8069d);
        this.f8073h = 1;
    }

    /* renamed from: m */
    private void m19497m(AbstractC1928k abstractC1928k) {
        C2050q.C2051a c2051a = new C2050q.C2051a(this.f8075j);
        boolean z = false;
        while (!z) {
            z = C2050q.m18918e(abstractC1928k, c2051a);
            this.f8075j = (C2053s) C2476p0.m17387i(c2051a.f9001a);
        }
        C2445f.m17560e(this.f8075j);
        this.f8076k = Math.max(this.f8075j.f9006c, 6);
        ((AbstractC1867b0) C2476p0.m17387i(this.f8072g)).mo11880e(this.f8075j.m18903h(this.f8067b, this.f8074i));
        this.f8073h = 4;
    }

    /* renamed from: n */
    private void m19496n(AbstractC1928k abstractC1928k) {
        C2050q.m18913j(abstractC1928k);
        this.f8073h = 3;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: b */
    public void mo11861b(AbstractC1962l abstractC1962l) {
        this.f8071f = abstractC1962l;
        this.f8072g = abstractC1962l.mo11906f(0, 1);
        abstractC1962l.mo11894o();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: c */
    public void mo11860c(long j, long j2) {
        long j3 = 0;
        if (j == 0) {
            this.f8073h = 0;
        } else {
            C1883c c1883c = this.f8078m;
            if (c1883c != null) {
                c1883c.m19576h(j2);
            }
        }
        if (j2 != 0) {
            j3 = -1;
        }
        this.f8080o = j3;
        this.f8079n = 0;
        this.f8068c.m17613L(0);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: e */
    public boolean mo11858e(AbstractC1928k abstractC1928k) {
        C2050q.m18920c(abstractC1928k, false);
        return C2050q.m18922a(abstractC1928k);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: g */
    public int mo11857g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        int i = this.f8073h;
        if (i == 0) {
            m19498l(abstractC1928k);
            return 0;
        } else if (i == 1) {
            m19502h(abstractC1928k);
            return 0;
        } else if (i == 2) {
            m19496n(abstractC1928k);
            return 0;
        } else if (i == 3) {
            m19497m(abstractC1928k);
            return 0;
        } else if (i == 4) {
            m19504d(abstractC1928k);
            return 0;
        } else if (i != 5) {
            throw new IllegalStateException();
        } else {
            return m19499k(abstractC1928k, c2059x);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    public void release() {
    }
}
