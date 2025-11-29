package p063c.p118i.p119a.p120a.p129i2.p131f0;

import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2020o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2030p;
import p063c.p118i.p119a.p120a.p129i2.C2032q;
import p063c.p118i.p119a.p120a.p129i2.C2034r;
import p063c.p118i.p119a.p120a.p129i2.C2035s;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.f0.d */
/* loaded from: classes.dex */
public final class C1868d implements AbstractC1899j {

    /* renamed from: a */
    public static final AbstractC2020o f8060a = C1863a.f8055b;

    /* renamed from: b */
    private final byte[] f8061b;

    /* renamed from: c */
    private final C2419b0 f8062c;

    /* renamed from: d */
    private final boolean f8063d;

    /* renamed from: e */
    private final C2030p.C2031a f8064e;

    /* renamed from: f */
    private AbstractC1944l f8065f;

    /* renamed from: g */
    private AbstractC1849b0 f8066g;

    /* renamed from: h */
    private int f8067h;

    /* renamed from: i */
    private C2092a f8068i;

    /* renamed from: j */
    private C2035s f8069j;

    /* renamed from: k */
    private int f8070k;

    /* renamed from: l */
    private int f8071l;

    /* renamed from: m */
    private C1865c f8072m;

    /* renamed from: n */
    private int f8073n;

    /* renamed from: o */
    private long f8074o;

    public C1868d() {
        this(0);
    }

    public C1868d(int i) {
        this.f8061b = new byte[42];
        this.f8062c = new C2419b0(new byte[32768], 0);
        this.f8063d = (i & 1) == 0 ? false : true;
        this.f8064e = new C2030p.C2031a();
        this.f8067h = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
        r5.mo8865P(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
        return r4.f8064e.f8994a;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private long m8942a(C2419b0 c2419b0, boolean z) {
        boolean z2;
        C2427f.m11766e(this.f8069j);
        int mo8871e = c2419b0.mo8871e();
        while (true) {
            if (mo8871e > c2419b0.mo8872f() - 16) {
                if (!z) {
                    c2419b0.mo8865P(mo8871e);
                    return -1L;
                }
                while (mo8871e <= c2419b0.mo8872f() - this.f8070k) {
                    c2419b0.mo8865P(mo8871e);
                    boolean z3 = false;
                    try {
                        z2 = C2030p.m9807d(c2419b0, this.f8069j, this.f8071l, this.f8064e);
                    } catch (IndexOutOfBoundsException unused) {
                        z2 = false;
                    }
                    if (c2419b0.mo8871e() <= c2419b0.mo8872f()) {
                        z3 = z2;
                    }
                    if (!z3) {
                        mo8871e++;
                    }
                }
                c2419b0.mo8865P(c2419b0.mo8872f());
                return -1L;
            }
            c2419b0.mo8865P(mo8871e);
            if (C2030p.m9807d(c2419b0, this.f8069j, this.f8071l, this.f8064e)) {
                break;
            }
            mo8871e++;
        }
    }

    /* renamed from: d */
    private void m8943d(AbstractC1910k abstractC1910k) {
        this.f8071l = C2032q.m9815b(abstractC1910k);
        ((AbstractC1944l) C2458p0.m11962i(this.f8065f)).mo7664i(m8944f(abstractC1910k.getPosition(), abstractC1910k.mo7642b()));
        this.f8067h = 5;
    }

    /* renamed from: f */
    private AbstractC2042y m8944f(long j, long j2) {
        C2427f.m11766e(this.f8069j);
        C2035s c2035s = this.f8069j;
        if (c2035s.f9008k != null) {
            return new C2034r(c2035s, j);
        }
        if (j2 == -1 || c2035s.f9007j <= 0) {
            return new AbstractC2042y.C2044b(c2035s.mo7832g());
        }
        C1865c c1865c = new C1865c(c2035s, this.f8071l, j, j2);
        this.f8072m = c1865c;
        return c1865c.mo7607b();
    }

    /* renamed from: h */
    private void m8945h(AbstractC1910k abstractC1910k) {
        byte[] bArr = this.f8061b;
        abstractC1910k.mo7653o(bArr, 0, bArr.length);
        abstractC1910k.mo7650k();
        this.f8067h = 2;
    }

    /* renamed from: i */
    public static /* synthetic */ AbstractC1899j[] m8946i() {
        return new AbstractC1899j[]{new C1868d()};
    }

    /* renamed from: j */
    private void m8947j() {
        ((AbstractC1849b0) C2458p0.m11962i(this.f8066g)).mo7625d((this.f8074o * 1000000) / ((C2035s) C2458p0.m11962i(this.f8069j)).f9002e, 1, this.f8073n, 0, null);
    }

    /* renamed from: k */
    private int m8948k(AbstractC1910k abstractC1910k, C2041x c2041x) {
        boolean z;
        C2427f.m11766e(this.f8066g);
        C2427f.m11766e(this.f8069j);
        C1865c c1865c = this.f8072m;
        if (c1865c == null || !c1865c.mo7609d()) {
            if (this.f8074o == -1) {
                this.f8074o = C2030p.m9812i(abstractC1910k, this.f8069j);
                return 0;
            }
            int mo8872f = this.f8062c.mo8872f();
            if (mo8872f < 32768) {
                int read = abstractC1910k.read(this.f8062c.mo8870d(), mo8872f, 32768 - mo8872f);
                z = read == -1;
                if (!z) {
                    this.f8062c.mo8864O(mo8872f + read);
                } else if (this.f8062c.mo8867a() == 0) {
                    m8947j();
                    return -1;
                }
            } else {
                z = false;
            }
            int mo8871e = this.f8062c.mo8871e();
            int i = this.f8073n;
            int i2 = this.f8070k;
            if (i < i2) {
                C2419b0 c2419b0 = this.f8062c;
                c2419b0.mo8866Q(Math.min(i2 - i, c2419b0.mo8867a()));
            }
            long m8942a = m8942a(this.f8062c, z);
            int mo8871e2 = this.f8062c.mo8871e() - mo8871e;
            this.f8062c.mo8865P(mo8871e);
            this.f8066g.mo7624c(this.f8062c, mo8871e2);
            this.f8073n += mo8871e2;
            if (m8942a != -1) {
                m8947j();
                this.f8073n = 0;
                this.f8074o = m8942a;
            }
            if (this.f8062c.mo8867a() < 16) {
                int mo8867a = this.f8062c.mo8867a();
                System.arraycopy(this.f8062c.mo8870d(), this.f8062c.mo8871e(), this.f8062c.mo8870d(), 0, mo8867a);
                this.f8062c.mo8865P(0);
                this.f8062c.mo8864O(mo8867a);
            }
            return 0;
        }
        return this.f8072m.mo7608c(abstractC1910k, c2041x);
    }

    /* renamed from: l */
    private void m8949l(AbstractC1910k abstractC1910k) {
        this.f8068i = C2032q.m9817d(abstractC1910k, !this.f8063d);
        this.f8067h = 1;
    }

    /* renamed from: m */
    private void m8950m(AbstractC1910k abstractC1910k) {
        C2032q.C2033a c2033a = new C2032q.C2033a(this.f8069j);
        boolean z = false;
        while (!z) {
            z = C2032q.m9818e(abstractC1910k, c2033a);
            this.f8069j = (C2035s) C2458p0.m11962i(c2033a.f8995a);
        }
        C2427f.m11766e(this.f8069j);
        this.f8070k = Math.max(this.f8069j.f9000c, 6);
        ((AbstractC1849b0) C2458p0.m11962i(this.f8066g)).mo7626e(this.f8069j.mo7833h(this.f8061b, this.f8068i));
        this.f8067h = 4;
    }

    /* renamed from: n */
    private void m8951n(AbstractC1910k abstractC1910k) {
        C2032q.m9823j(abstractC1910k);
        this.f8067h = 3;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: b */
    public void mo7636b(AbstractC1944l abstractC1944l) {
        this.f8065f = abstractC1944l;
        this.f8066g = abstractC1944l.mo7663f(0, 1);
        abstractC1944l.mo7665o();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: c */
    public void mo7637c(long j, long j2) {
        long j3 = 0;
        if (j == 0) {
            this.f8067h = 0;
        } else {
            C1865c c1865c = this.f8072m;
            if (c1865c != null) {
                c1865c.mo7613h(j2);
            }
        }
        if (j2 != 0) {
            j3 = -1;
        }
        this.f8074o = j3;
        this.f8073n = 0;
        this.f8062c.mo8861L(0);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: e */
    public boolean mo7638e(AbstractC1910k abstractC1910k) {
        C2032q.m9816c(abstractC1910k, false);
        return C2032q.m9814a(abstractC1910k);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: g */
    public int mo7639g(AbstractC1910k abstractC1910k, C2041x c2041x) {
        int i = this.f8067h;
        if (i == 0) {
            m8949l(abstractC1910k);
            return 0;
        } else if (i == 1) {
            m8945h(abstractC1910k);
            return 0;
        } else if (i == 2) {
            m8951n(abstractC1910k);
            return 0;
        } else if (i == 3) {
            m8950m(abstractC1910k);
            return 0;
        } else if (i == 4) {
            m8943d(abstractC1910k);
            return 0;
        } else if (i != 5) {
            throw new IllegalStateException();
        } else {
            return m8948k(abstractC1910k, c2041x);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    public void release() {
    }
}
