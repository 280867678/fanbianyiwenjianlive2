package p063c.p118i.p119a.p120a.p129i2.p135j0;

import java.io.EOFException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p122c2.C1672d0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2020o;
import p063c.p118i.p119a.p120a.p129i2.C1885i;
import p063c.p118i.p119a.p120a.p129i2.C2038u;
import p063c.p118i.p119a.p120a.p129i2.C2039v;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1906g;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2132h;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2138k;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2142m;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.i2.j0.f */
/* loaded from: classes.dex */
public final class C1905f implements AbstractC1899j {

    /* renamed from: a */
    public static final AbstractC2020o f8295a = C1900a.f8286b;

    /* renamed from: b */
    private static final C2132h.AbstractC2133a f8296b = C1901b.f8287a;

    /* renamed from: c */
    private final int f8297c;

    /* renamed from: d */
    private final long f8298d;

    /* renamed from: e */
    private final C2419b0 f8299e;

    /* renamed from: f */
    private final C1672d0.C1673a f8300f;

    /* renamed from: g */
    private final C2038u f8301g;

    /* renamed from: h */
    private final C2039v f8302h;

    /* renamed from: i */
    private final AbstractC1849b0 f8303i;

    /* renamed from: j */
    private AbstractC1944l f8304j;

    /* renamed from: k */
    private AbstractC1849b0 f8305k;

    /* renamed from: l */
    private AbstractC1849b0 f8306l;

    /* renamed from: m */
    private int f8307m;

    /* renamed from: n */
    private C2092a f8308n;

    /* renamed from: o */
    private long f8309o;

    /* renamed from: p */
    private long f8310p;

    /* renamed from: q */
    private long f8311q;

    /* renamed from: r */
    private int f8312r;

    /* renamed from: s */
    private AbstractC1906g f8313s;

    /* renamed from: t */
    private boolean f8314t;

    /* renamed from: u */
    private boolean f8315u;

    /* renamed from: v */
    private long f8316v;

    public C1905f() {
        this(0);
    }

    public C1905f(int i) {
        this(i, -9223372036854775807L);
    }

    public C1905f(int i, long j) {
        this.f8297c = i;
        this.f8298d = j;
        this.f8299e = new C2419b0(10);
        this.f8300f = new C1672d0.C1673a();
        this.f8301g = new C2038u();
        this.f8309o = -9223372036854775807L;
        this.f8302h = new C2039v();
        C1885i c1885i = new C1885i();
        this.f8303i = c1885i;
        this.f8306l = c1885i;
    }

    @EnsuresNonNull({"extractorOutput", "realTrackOutput"})
    /* renamed from: a */
    private void m9159a() {
        C2427f.m11769h(this.f8305k);
        C2458p0.m11962i(this.f8304j);
    }

    /* renamed from: d */
    private AbstractC1906g m9160d(AbstractC1910k abstractC1910k) {
        long m9163j;
        long j;
        long mo7617i;
        long mo7700d;
        AbstractC1906g m9169p = m9169p(abstractC1910k);
        C1904e m9168o = m9168o(this.f8308n, abstractC1910k.getPosition());
        if (this.f8314t) {
            return new AbstractC1906g.C1907a();
        }
        if ((this.f8297c & 2) != 0) {
            if (m9168o != null) {
                mo7617i = m9168o.mo7617i();
                mo7700d = m9168o.mo7700d();
            } else if (m9169p != null) {
                mo7617i = m9169p.mo7617i();
                mo7700d = m9169p.mo7700d();
            } else {
                m9163j = m9163j(this.f8308n);
                j = -1;
                m9169p = new C1903d(m9163j, abstractC1910k.getPosition(), j);
            }
            j = mo7700d;
            m9163j = mo7617i;
            m9169p = new C1903d(m9163j, abstractC1910k.getPosition(), j);
        } else if (m9168o != null) {
            m9169p = m9168o;
        } else if (m9169p == null) {
            m9169p = null;
        }
        return (m9169p == null || (!m9169p.mo7615f() && (this.f8297c & 1) != 0)) ? m9162i(abstractC1910k) : m9169p;
    }

    /* renamed from: f */
    private long m9161f(long j) {
        return this.f8309o + ((j * 1000000) / this.f8300f.f7405d);
    }

    /* renamed from: i */
    private AbstractC1906g m9162i(AbstractC1910k abstractC1910k) {
        abstractC1910k.mo7653o(this.f8299e.mo8870d(), 0, 4);
        this.f8299e.mo8865P(0);
        this.f8300f.mo7195a(this.f8299e.mo8880n());
        return new C1902c(abstractC1910k.mo7642b(), abstractC1910k.getPosition(), this.f8300f);
    }

    /* renamed from: j */
    private static long m9163j(C2092a c2092a) {
        if (c2092a != null) {
            int mo7970E = c2092a.mo7970E();
            for (int i = 0; i < mo7970E; i++) {
                C2092a.AbstractC2094b mo7969D = c2092a.mo7969D(i);
                if (mo7969D instanceof C2142m) {
                    C2142m c2142m = (C2142m) mo7969D;
                    if (c2142m.f9279a.equals("TLEN")) {
                        return C1838i0.m8817c(Long.parseLong(c2142m.f9291c));
                    }
                }
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }

    /* renamed from: k */
    private static int m9164k(C2419b0 c2419b0, int i) {
        if (c2419b0.mo8872f() >= i + 4) {
            c2419b0.mo8865P(i);
            int mo8880n = c2419b0.mo8880n();
            if (mo8880n == 1483304551 || mo8880n == 1231971951) {
                return mo8880n;
            }
        }
        if (c2419b0.mo8872f() >= 40) {
            c2419b0.mo8865P(36);
            return c2419b0.mo8880n() == 1447187017 ? 1447187017 : 0;
        }
        return 0;
    }

    /* renamed from: l */
    private static boolean m9165l(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    /* renamed from: m */
    public static /* synthetic */ AbstractC1899j[] m9166m() {
        return new AbstractC1899j[]{new C1905f()};
    }

    /* renamed from: n */
    public static /* synthetic */ boolean m9167n(int i, int i2, int i3, int i4, int i5) {
        return (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) || (i2 == 77 && i3 == 76 && i4 == 76 && (i5 == 84 || i == 2));
    }

    /* renamed from: o */
    private static C1904e m9168o(C2092a c2092a, long j) {
        if (c2092a != null) {
            int mo7970E = c2092a.mo7970E();
            for (int i = 0; i < mo7970E; i++) {
                C2092a.AbstractC2094b mo7969D = c2092a.mo7969D(i);
                if (mo7969D instanceof C2138k) {
                    return C1904e.m9152b(j, (C2138k) mo7969D, m9163j(c2092a));
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: p */
    private AbstractC1906g m9169p(AbstractC1910k abstractC1910k) {
        int i;
        C2419b0 c2419b0 = new C2419b0(this.f8300f.f7404c);
        abstractC1910k.mo7653o(c2419b0.mo8870d(), 0, this.f8300f.f7404c);
        C1672d0.C1673a c1673a = this.f8300f;
        int i2 = c1673a.f7402a & 1;
        int i3 = c1673a.f7406e;
        if (i2 != 0) {
            if (i3 != 1) {
                i = 36;
            }
            i = 21;
        } else {
            if (i3 == 1) {
                i = 13;
            }
            i = 21;
        }
        int m9164k = m9164k(c2419b0, i);
        if (m9164k != 1483304551 && m9164k != 1231971951) {
            if (m9164k != 1447187017) {
                abstractC1910k.mo7650k();
                return null;
            }
            C1908h m9183b = C1908h.m9183b(abstractC1910k.mo7642b(), abstractC1910k.getPosition(), this.f8300f, c2419b0);
            abstractC1910k.mo7651l(this.f8300f.f7404c);
            return m9183b;
        }
        C1909i m9189b = C1909i.m9189b(abstractC1910k.mo7642b(), abstractC1910k.getPosition(), this.f8300f, c2419b0);
        if (m9189b != null && !this.f8301g.mo7836a()) {
            abstractC1910k.mo7650k();
            abstractC1910k.mo7646g(i + 141);
            abstractC1910k.mo7653o(this.f8299e.mo8870d(), 0, 3);
            this.f8299e.mo8865P(0);
            this.f8301g.mo7838d(this.f8299e.mo8856G());
        }
        abstractC1910k.mo7651l(this.f8300f.f7404c);
        return (m9189b == null || m9189b.mo7615f() || m9164k != 1231971951) ? m9189b : m9162i(abstractC1910k);
    }

    /* renamed from: q */
    private boolean m9170q(AbstractC1910k abstractC1910k) {
        AbstractC1906g abstractC1906g = this.f8313s;
        if (abstractC1906g != null) {
            long mo7700d = abstractC1906g.mo7700d();
            if (mo7700d != -1 && abstractC1910k.mo7645f() > mo7700d - 4) {
                return true;
            }
        }
        try {
            return !abstractC1910k.mo7644e(this.f8299e.mo8870d(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    @RequiresNonNull({"extractorOutput", "realTrackOutput"})
    /* renamed from: r */
    private int m9171r(AbstractC1910k abstractC1910k) {
        if (this.f8307m == 0) {
            try {
                m9173t(abstractC1910k, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f8313s == null) {
            AbstractC1906g m9160d = m9160d(abstractC1910k);
            this.f8313s = m9160d;
            this.f8304j.mo7664i(m9160d);
            this.f8306l.mo7626e(new C2503v0.C2505b().mo9076e0(this.f8300f.f7403b).mo9068W(4096).mo9053H(this.f8300f.f7406e).mo9077f0(this.f8300f.f7405d).mo9058M(this.f8301g.f9014b).mo9059N(this.f8301g.f9015c).mo9069X((this.f8297c & 4) != 0 ? null : this.f8308n).mo9050E());
            this.f8311q = abstractC1910k.getPosition();
        } else if (this.f8311q != 0) {
            long position = abstractC1910k.getPosition();
            long j = this.f8311q;
            if (position < j) {
                abstractC1910k.mo7651l((int) (j - position));
            }
        }
        return m9172s(abstractC1910k);
    }

    @RequiresNonNull({"realTrackOutput", "seeker"})
    /* renamed from: s */
    private int m9172s(AbstractC1910k abstractC1910k) {
        C1672d0.C1673a c1673a;
        if (this.f8312r == 0) {
            abstractC1910k.mo7650k();
            if (m9170q(abstractC1910k)) {
                return -1;
            }
            this.f8299e.mo8865P(0);
            int mo8880n = this.f8299e.mo8880n();
            if (!m9165l(mo8880n, this.f8307m) || C1672d0.m8051j(mo8880n) == -1) {
                abstractC1910k.mo7651l(1);
                this.f8307m = 0;
                return 0;
            }
            this.f8300f.mo7195a(mo8880n);
            if (this.f8309o == -9223372036854775807L) {
                this.f8309o = this.f8313s.mo7699a(abstractC1910k.getPosition());
                if (this.f8298d != -9223372036854775807L) {
                    this.f8309o += this.f8298d - this.f8313s.mo7699a(0L);
                }
            }
            this.f8312r = this.f8300f.f7404c;
            AbstractC1906g abstractC1906g = this.f8313s;
            if (abstractC1906g instanceof C1903d) {
                C1903d c1903d = (C1903d) abstractC1906g;
                c1903d.mo7702c(m9161f(this.f8310p + c1673a.f7408g), abstractC1910k.getPosition() + this.f8300f.f7404c);
                if (this.f8315u && c1903d.mo7701b(this.f8316v)) {
                    this.f8315u = false;
                    this.f8306l = this.f8305k;
                }
            }
        }
        int mo7623b = this.f8306l.mo7623b(abstractC1910k, this.f8312r, true);
        if (mo7623b == -1) {
            return -1;
        }
        int i = this.f8312r - mo7623b;
        this.f8312r = i;
        if (i > 0) {
            return 0;
        }
        this.f8306l.mo7625d(m9161f(this.f8310p), 1, this.f8300f.f7404c, 0, null);
        this.f8310p += this.f8300f.f7408g;
        this.f8312r = 0;
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x009d, code lost:
        if (r13 == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x009f, code lost:
        r12.mo7651l(r2 + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a7, code lost:
        r11.f8307m = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a9, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a4, code lost:
        r12.mo7650k();
     */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m9173t(AbstractC1910k abstractC1910k, boolean z) {
        int i;
        int i2;
        int m8051j;
        int i3 = z ? 32768 : 131072;
        abstractC1910k.mo7650k();
        if (abstractC1910k.getPosition() == 0) {
            C2092a mo7839a = this.f8302h.mo7839a(abstractC1910k, (this.f8297c & 4) == 0 ? null : f8296b);
            this.f8308n = mo7839a;
            if (mo7839a != null) {
                this.f8301g.mo7837c(mo7839a);
            }
            i2 = (int) abstractC1910k.mo7645f();
            if (!z) {
                abstractC1910k.mo7651l(i2);
            }
            i = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (!m9170q(abstractC1910k)) {
                this.f8299e.mo8865P(0);
                int mo8880n = this.f8299e.mo8880n();
                if ((i == 0 || m9165l(mo8880n, i)) && (m8051j = C1672d0.m8051j(mo8880n)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.f8300f.mo7195a(mo8880n);
                        i = mo8880n;
                    }
                    abstractC1910k.mo7646g(m8051j - 4);
                } else {
                    int i6 = i5 + 1;
                    if (i5 == i3) {
                        if (!z) {
                            throw new C1834h1("Searched too many bytes.");
                        }
                        return false;
                    }
                    if (z) {
                        abstractC1910k.mo7650k();
                        abstractC1910k.mo7646g(i2 + i6);
                    } else {
                        abstractC1910k.mo7651l(1);
                    }
                    i5 = i6;
                    i = 0;
                    i4 = 0;
                }
            } else if (i4 <= 0) {
                throw new EOFException();
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: b */
    public void mo7636b(AbstractC1944l abstractC1944l) {
        this.f8304j = abstractC1944l;
        AbstractC1849b0 mo7663f = abstractC1944l.mo7663f(0, 1);
        this.f8305k = mo7663f;
        this.f8306l = mo7663f;
        this.f8304j.mo7665o();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: c */
    public void mo7637c(long j, long j2) {
        this.f8307m = 0;
        this.f8309o = -9223372036854775807L;
        this.f8310p = 0L;
        this.f8312r = 0;
        this.f8316v = j2;
        AbstractC1906g abstractC1906g = this.f8313s;
        if (!(abstractC1906g instanceof C1903d) || ((C1903d) abstractC1906g).mo7701b(j2)) {
            return;
        }
        this.f8315u = true;
        this.f8306l = this.f8303i;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: e */
    public boolean mo7638e(AbstractC1910k abstractC1910k) {
        return m9173t(abstractC1910k, true);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: g */
    public int mo7639g(AbstractC1910k abstractC1910k, C2041x c2041x) {
        m9159a();
        int m9171r = m9171r(abstractC1910k);
        if (m9171r == -1 && (this.f8313s instanceof C1903d)) {
            long m9161f = m9161f(this.f8310p);
            if (this.f8313s.mo7617i() != m9161f) {
                ((C1903d) this.f8313s).mo7703e(m9161f);
                this.f8304j.mo7664i(this.f8313s);
            }
        }
        return m9171r;
    }

    /* renamed from: h */
    public void mo7704h() {
        this.f8314t = true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    public void release() {
    }
}
