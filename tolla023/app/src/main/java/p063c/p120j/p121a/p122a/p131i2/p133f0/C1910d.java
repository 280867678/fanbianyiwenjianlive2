package p063c.p120j.p121a.p122a.p131i2.p133f0;

import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C2072p;
import p063c.p120j.p121a.p122a.p131i2.C2074q;
import p063c.p120j.p121a.p122a.p131i2.C2076r;
import p063c.p120j.p121a.p122a.p131i2.C2077s;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.f0.d */
/* loaded from: classes.dex */
public final class C1910d implements AbstractC1941j {

    /* renamed from: a */
    public static final AbstractC2062o f8094a = C1905a.f8089b;

    /* renamed from: b */
    private final byte[] f8095b;

    /* renamed from: c */
    private final C2461b0 f8096c;

    /* renamed from: d */
    private final boolean f8097d;

    /* renamed from: e */
    private final C2072p.C2073a f8098e;

    /* renamed from: f */
    private AbstractC1986l f8099f;

    /* renamed from: g */
    private AbstractC1891b0 f8100g;

    /* renamed from: h */
    private int f8101h;

    /* renamed from: i */
    private C2134a f8102i;

    /* renamed from: j */
    private C2077s f8103j;

    /* renamed from: k */
    private int f8104k;

    /* renamed from: l */
    private int f8105l;

    /* renamed from: m */
    private C1907c f8106m;

    /* renamed from: n */
    private int f8107n;

    /* renamed from: o */
    private long f8108o;

    public C1910d() {
        this(0);
    }

    public C1910d(int i) {
        this.f8095b = new byte[42];
        this.f8096c = new C2461b0(new byte[32768], 0);
        this.f8097d = (i & 1) == 0 ? false : true;
        this.f8098e = new C2072p.C2073a();
        this.f8101h = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
        r5.m18616P(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
        return r4.f8098e.f9028a;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private long m20512a(C2461b0 c2461b0, boolean z) {
        boolean z2;
        C2469f.m18567e(this.f8103j);
        int m18610e = c2461b0.m18610e();
        while (true) {
            if (m18610e > c2461b0.m18609f() - 16) {
                if (!z) {
                    c2461b0.m18616P(m18610e);
                    return -1L;
                }
                while (m18610e <= c2461b0.m18609f() - this.f8104k) {
                    c2461b0.m18616P(m18610e);
                    boolean z3 = false;
                    try {
                        z2 = C2072p.m19936d(c2461b0, this.f8103j, this.f8105l, this.f8098e);
                    } catch (IndexOutOfBoundsException unused) {
                        z2 = false;
                    }
                    if (c2461b0.m18610e() <= c2461b0.m18609f()) {
                        z3 = z2;
                    }
                    if (!z3) {
                        m18610e++;
                    }
                }
                c2461b0.m18616P(c2461b0.m18609f());
                return -1L;
            }
            c2461b0.m18616P(m18610e);
            if (C2072p.m19936d(c2461b0, this.f8103j, this.f8105l, this.f8098e)) {
                break;
            }
            m18610e++;
        }
    }

    /* renamed from: d */
    private void m20511d(AbstractC1952k abstractC1952k) {
        this.f8105l = C2074q.m19928b(abstractC1952k);
        ((AbstractC1986l) C2500p0.m18394i(this.f8099f)).mo12812i(m20510f(abstractC1952k.getPosition(), abstractC1952k.mo19906b()));
        this.f8101h = 5;
    }

    /* renamed from: f */
    private AbstractC2084y m20510f(long j, long j2) {
        C2469f.m18567e(this.f8103j);
        C2077s c2077s = this.f8103j;
        if (c2077s.f9042k != null) {
            return new C2076r(c2077s, j);
        }
        if (j2 == -1 || c2077s.f9041j <= 0) {
            return new AbstractC2084y.C2086b(c2077s.m19911g());
        }
        C1907c c1907c = new C1907c(c2077s, this.f8105l, j, j2);
        this.f8106m = c1907c;
        return c1907c.m20589b();
    }

    /* renamed from: h */
    private void m20509h(AbstractC1952k abstractC1952k) {
        byte[] bArr = this.f8095b;
        abstractC1952k.mo19896o(bArr, 0, bArr.length);
        abstractC1952k.mo19899k();
        this.f8101h = 2;
    }

    /* renamed from: i */
    public static /* synthetic */ AbstractC1941j[] m20508i() {
        return new AbstractC1941j[]{new C1910d()};
    }

    /* renamed from: j */
    private void m20507j() {
        ((AbstractC1891b0) C2500p0.m18394i(this.f8100g)).mo12785d((this.f8108o * 1000000) / ((C2077s) C2500p0.m18394i(this.f8103j)).f9036e, 1, this.f8107n, 0, null);
    }

    /* renamed from: k */
    private int m20506k(AbstractC1952k abstractC1952k, C2083x c2083x) {
        boolean z;
        C2469f.m18567e(this.f8100g);
        C2469f.m18567e(this.f8103j);
        C1907c c1907c = this.f8106m;
        if (c1907c == null || !c1907c.m20587d()) {
            if (this.f8108o == -1) {
                this.f8108o = C2072p.m19931i(abstractC1952k, this.f8103j);
                return 0;
            }
            int m18609f = this.f8096c.m18609f();
            if (m18609f < 32768) {
                int read = abstractC1952k.read(this.f8096c.m18611d(), m18609f, 32768 - m18609f);
                z = read == -1;
                if (!z) {
                    this.f8096c.m18617O(m18609f + read);
                } else if (this.f8096c.m18614a() == 0) {
                    m20507j();
                    return -1;
                }
            } else {
                z = false;
            }
            int m18610e = this.f8096c.m18610e();
            int i = this.f8107n;
            int i2 = this.f8104k;
            if (i < i2) {
                C2461b0 c2461b0 = this.f8096c;
                c2461b0.m18615Q(Math.min(i2 - i, c2461b0.m18614a()));
            }
            long m20512a = m20512a(this.f8096c, z);
            int m18610e2 = this.f8096c.m18610e() - m18610e;
            this.f8096c.m18616P(m18610e);
            this.f8100g.mo12791c(this.f8096c, m18610e2);
            this.f8107n += m18610e2;
            if (m20512a != -1) {
                m20507j();
                this.f8107n = 0;
                this.f8108o = m20512a;
            }
            if (this.f8096c.m18614a() < 16) {
                int m18614a = this.f8096c.m18614a();
                System.arraycopy(this.f8096c.m18611d(), this.f8096c.m18610e(), this.f8096c.m18611d(), 0, m18614a);
                this.f8096c.m18616P(0);
                this.f8096c.m18617O(m18614a);
            }
            return 0;
        }
        return this.f8106m.m20588c(abstractC1952k, c2083x);
    }

    /* renamed from: l */
    private void m20505l(AbstractC1952k abstractC1952k) {
        this.f8102i = C2074q.m19926d(abstractC1952k, !this.f8097d);
        this.f8101h = 1;
    }

    /* renamed from: m */
    private void m20504m(AbstractC1952k abstractC1952k) {
        C2074q.C2075a c2075a = new C2074q.C2075a(this.f8103j);
        boolean z = false;
        while (!z) {
            z = C2074q.m19925e(abstractC1952k, c2075a);
            this.f8103j = (C2077s) C2500p0.m18394i(c2075a.f9029a);
        }
        C2469f.m18567e(this.f8103j);
        this.f8104k = Math.max(this.f8103j.f9034c, 6);
        ((AbstractC1891b0) C2500p0.m18394i(this.f8100g)).mo12790e(this.f8103j.m19910h(this.f8095b, this.f8102i));
        this.f8101h = 4;
    }

    /* renamed from: n */
    private void m20503n(AbstractC1952k abstractC1952k) {
        C2074q.m19920j(abstractC1952k);
        this.f8101h = 3;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: b */
    public void mo12771b(AbstractC1986l abstractC1986l) {
        this.f8099f = abstractC1986l;
        this.f8100g = abstractC1986l.mo12816f(0, 1);
        abstractC1986l.mo12804o();
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: c */
    public void mo12770c(long j, long j2) {
        long j3 = 0;
        if (j == 0) {
            this.f8101h = 0;
        } else {
            C1907c c1907c = this.f8106m;
            if (c1907c != null) {
                c1907c.m20583h(j2);
            }
        }
        if (j2 != 0) {
            j3 = -1;
        }
        this.f8108o = j3;
        this.f8107n = 0;
        this.f8096c.m18620L(0);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: e */
    public boolean mo12768e(AbstractC1952k abstractC1952k) {
        C2074q.m19927c(abstractC1952k, false);
        return C2074q.m19929a(abstractC1952k);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: g */
    public int mo12767g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        int i = this.f8101h;
        if (i == 0) {
            m20505l(abstractC1952k);
            return 0;
        } else if (i == 1) {
            m20509h(abstractC1952k);
            return 0;
        } else if (i == 2) {
            m20503n(abstractC1952k);
            return 0;
        } else if (i == 3) {
            m20504m(abstractC1952k);
            return 0;
        } else if (i == 4) {
            m20511d(abstractC1952k);
            return 0;
        } else if (i != 5) {
            throw new IllegalStateException();
        } else {
            return m20506k(abstractC1952k, c2083x);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    public void release() {
    }
}
