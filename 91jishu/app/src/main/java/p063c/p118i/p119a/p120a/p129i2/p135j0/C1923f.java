package p063c.p118i.p119a.p120a.p129i2.p135j0;

import java.io.EOFException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.C1690d0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p129i2.C1903i;
import p063c.p118i.p119a.p120a.p129i2.C2056u;
import p063c.p118i.p119a.p120a.p129i2.C2057v;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p129i2.p135j0.AbstractC1924g;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2150h;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2156k;
import p063c.p118i.p119a.p120a.p142k2.p147m.C2160m;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.i2.j0.f */
/* loaded from: classes.dex */
public final class C1923f implements AbstractC1917j {

    /* renamed from: a */
    public static final AbstractC2038o f8301a = C1918a.f8292b;

    /* renamed from: b */
    private static final C2150h.AbstractC2151a f8302b = C1919b.f8293a;

    /* renamed from: c */
    private final int f8303c;

    /* renamed from: d */
    private final long f8304d;

    /* renamed from: e */
    private final C2437b0 f8305e;

    /* renamed from: f */
    private final C1690d0.C1691a f8306f;

    /* renamed from: g */
    private final C2056u f8307g;

    /* renamed from: h */
    private final C2057v f8308h;

    /* renamed from: i */
    private final AbstractC1867b0 f8309i;

    /* renamed from: j */
    private AbstractC1962l f8310j;

    /* renamed from: k */
    private AbstractC1867b0 f8311k;

    /* renamed from: l */
    private AbstractC1867b0 f8312l;

    /* renamed from: m */
    private int f8313m;

    /* renamed from: n */
    private C2110a f8314n;

    /* renamed from: o */
    private long f8315o;

    /* renamed from: p */
    private long f8316p;

    /* renamed from: q */
    private long f8317q;

    /* renamed from: r */
    private int f8318r;

    /* renamed from: s */
    private AbstractC1924g f8319s;

    /* renamed from: t */
    private boolean f8320t;

    /* renamed from: u */
    private boolean f8321u;

    /* renamed from: v */
    private long f8322v;

    public C1923f() {
        this(0);
    }

    public C1923f(int i) {
        this(i, -9223372036854775807L);
    }

    public C1923f(int i, long j) {
        this.f8303c = i;
        this.f8304d = j;
        this.f8305e = new C2437b0(10);
        this.f8306f = new C1690d0.C1691a();
        this.f8307g = new C2056u();
        this.f8315o = -9223372036854775807L;
        this.f8308h = new C2057v();
        C1903i c1903i = new C1903i();
        this.f8309i = c1903i;
        this.f8312l = c1903i;
    }

    @EnsuresNonNull({"extractorOutput", "realTrackOutput"})
    /* renamed from: a */
    private void m19370a() {
        C2445f.m17557h(this.f8311k);
        C2476p0.m17387i(this.f8310j);
    }

    /* renamed from: d */
    private AbstractC1924g m19369d(AbstractC1928k abstractC1928k) {
        long m19365j;
        long j;
        long mo18881i;
        long mo19350d;
        AbstractC1924g m19359p = m19359p(abstractC1928k);
        C1922e m19360o = m19360o(this.f8314n, abstractC1928k.getPosition());
        if (this.f8320t) {
            return new AbstractC1924g.C1925a();
        }
        if ((this.f8303c & 2) != 0) {
            if (m19360o != null) {
                mo18881i = m19360o.mo18881i();
                mo19350d = m19360o.mo19350d();
            } else if (m19359p != null) {
                mo18881i = m19359p.mo18881i();
                mo19350d = m19359p.mo19350d();
            } else {
                m19365j = m19365j(this.f8314n);
                j = -1;
                m19359p = new C1921d(m19365j, abstractC1928k.getPosition(), j);
            }
            j = mo19350d;
            m19365j = mo18881i;
            m19359p = new C1921d(m19365j, abstractC1928k.getPosition(), j);
        } else if (m19360o != null) {
            m19359p = m19360o;
        } else if (m19359p == null) {
            m19359p = null;
        }
        return (m19359p == null || (!m19359p.mo18883f() && (this.f8303c & 1) != 0)) ? m19366i(abstractC1928k) : m19359p;
    }

    /* renamed from: f */
    private long m19368f(long j) {
        return this.f8315o + ((j * 1000000) / this.f8306f.f7411d);
    }

    /* renamed from: i */
    private AbstractC1924g m19366i(AbstractC1928k abstractC1928k) {
        abstractC1928k.mo18889o(this.f8305e.m17604d(), 0, 4);
        this.f8305e.m17609P(0);
        this.f8306f.m20158a(this.f8305e.m17594n());
        return new C1920c(abstractC1928k.mo18899b(), abstractC1928k.getPosition(), this.f8306f);
    }

    /* renamed from: j */
    private static long m19365j(C2110a c2110a) {
        if (c2110a != null) {
            int m18638E = c2110a.m18638E();
            for (int i = 0; i < m18638E; i++) {
                C2110a.AbstractC2112b m18639D = c2110a.m18639D(i);
                if (m18639D instanceof C2160m) {
                    C2160m c2160m = (C2160m) m18639D;
                    if (c2160m.f9285a.equals("TLEN")) {
                        return C1856i0.m19599c(Long.parseLong(c2160m.f9297c));
                    }
                }
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }

    /* renamed from: k */
    private static int m19364k(C2437b0 c2437b0, int i) {
        if (c2437b0.m17602f() >= i + 4) {
            c2437b0.m17609P(i);
            int m17594n = c2437b0.m17594n();
            if (m17594n == 1483304551 || m17594n == 1231971951) {
                return m17594n;
            }
        }
        if (c2437b0.m17602f() >= 40) {
            c2437b0.m17609P(36);
            return c2437b0.m17594n() == 1447187017 ? 1447187017 : 0;
        }
        return 0;
    }

    /* renamed from: l */
    private static boolean m19363l(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    /* renamed from: m */
    public static /* synthetic */ AbstractC1917j[] m19362m() {
        return new AbstractC1917j[]{new C1923f()};
    }

    /* renamed from: n */
    public static /* synthetic */ boolean m19361n(int i, int i2, int i3, int i4, int i5) {
        return (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) || (i2 == 77 && i3 == 76 && i4 == 76 && (i5 == 84 || i == 2));
    }

    /* renamed from: o */
    private static C1922e m19360o(C2110a c2110a, long j) {
        if (c2110a != null) {
            int m18638E = c2110a.m18638E();
            for (int i = 0; i < m18638E; i++) {
                C2110a.AbstractC2112b m18639D = c2110a.m18639D(i);
                if (m18639D instanceof C2156k) {
                    return C1922e.m19372b(j, (C2156k) m18639D, m19365j(c2110a));
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: p */
    private AbstractC1924g m19359p(AbstractC1928k abstractC1928k) {
        int i;
        C2437b0 c2437b0 = new C2437b0(this.f8306f.f7410c);
        abstractC1928k.mo18889o(c2437b0.m17604d(), 0, this.f8306f.f7410c);
        C1690d0.C1691a c1691a = this.f8306f;
        int i2 = c1691a.f7408a & 1;
        int i3 = c1691a.f7412e;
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
        int m19364k = m19364k(c2437b0, i);
        if (m19364k != 1483304551 && m19364k != 1231971951) {
            if (m19364k != 1447187017) {
                abstractC1928k.mo18892k();
                return null;
            }
            C1926h m19354b = C1926h.m19354b(abstractC1928k.mo18899b(), abstractC1928k.getPosition(), this.f8306f, c2437b0);
            abstractC1928k.mo18891l(this.f8306f.f7410c);
            return m19354b;
        }
        C1927i m19352b = C1927i.m19352b(abstractC1928k.mo18899b(), abstractC1928k.getPosition(), this.f8306f, c2437b0);
        if (m19352b != null && !this.f8307g.m18888a()) {
            abstractC1928k.mo18892k();
            abstractC1928k.mo18895g(i + 141);
            abstractC1928k.mo18889o(this.f8305e.m17604d(), 0, 3);
            this.f8305e.m17609P(0);
            this.f8307g.m18885d(this.f8305e.m17618G());
        }
        abstractC1928k.mo18891l(this.f8306f.f7410c);
        return (m19352b == null || m19352b.mo18883f() || m19364k != 1231971951) ? m19352b : m19366i(abstractC1928k);
    }

    /* renamed from: q */
    private boolean m19358q(AbstractC1928k abstractC1928k) {
        AbstractC1924g abstractC1924g = this.f8319s;
        if (abstractC1924g != null) {
            long mo19350d = abstractC1924g.mo19350d();
            if (mo19350d != -1 && abstractC1928k.mo18896f() > mo19350d - 4) {
                return true;
            }
        }
        try {
            return !abstractC1928k.mo18897e(this.f8305e.m17604d(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    @RequiresNonNull({"extractorOutput", "realTrackOutput"})
    /* renamed from: r */
    private int m19357r(AbstractC1928k abstractC1928k) {
        if (this.f8313m == 0) {
            try {
                m19355t(abstractC1928k, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f8319s == null) {
            AbstractC1924g m19369d = m19369d(abstractC1928k);
            this.f8319s = m19369d;
            this.f8310j.mo11902i(m19369d);
            this.f8312l.mo11880e(new C2521v0.C2523b().m17007e0(this.f8306f.f7409b).m17020W(4096).m17035H(this.f8306f.f7412e).m17005f0(this.f8306f.f7411d).m17030M(this.f8307g.f9020b).m17029N(this.f8307g.f9021c).m17019X((this.f8303c & 4) != 0 ? null : this.f8314n).m17038E());
            this.f8317q = abstractC1928k.getPosition();
        } else if (this.f8317q != 0) {
            long position = abstractC1928k.getPosition();
            long j = this.f8317q;
            if (position < j) {
                abstractC1928k.mo18891l((int) (j - position));
            }
        }
        return m19356s(abstractC1928k);
    }

    @RequiresNonNull({"realTrackOutput", "seeker"})
    /* renamed from: s */
    private int m19356s(AbstractC1928k abstractC1928k) {
        C1690d0.C1691a c1691a;
        if (this.f8318r == 0) {
            abstractC1928k.mo18892k();
            if (m19358q(abstractC1928k)) {
                return -1;
            }
            this.f8305e.m17609P(0);
            int m17594n = this.f8305e.m17594n();
            if (!m19363l(m17594n, this.f8313m) || C1690d0.m20162j(m17594n) == -1) {
                abstractC1928k.mo18891l(1);
                this.f8313m = 0;
                return 0;
            }
            this.f8306f.m20158a(m17594n);
            if (this.f8315o == -9223372036854775807L) {
                this.f8315o = this.f8319s.mo19353a(abstractC1928k.getPosition());
                if (this.f8304d != -9223372036854775807L) {
                    this.f8315o += this.f8304d - this.f8319s.mo19353a(0L);
                }
            }
            this.f8318r = this.f8306f.f7410c;
            AbstractC1924g abstractC1924g = this.f8319s;
            if (abstractC1924g instanceof C1921d) {
                C1921d c1921d = (C1921d) abstractC1924g;
                c1921d.m19374c(m19368f(this.f8316p + c1691a.f7414g), abstractC1928k.getPosition() + this.f8306f.f7410c);
                if (this.f8321u && c1921d.m19375b(this.f8322v)) {
                    this.f8321u = false;
                    this.f8312l = this.f8311k;
                }
            }
        }
        int mo11882b = this.f8312l.mo11882b(abstractC1928k, this.f8318r, true);
        if (mo11882b == -1) {
            return -1;
        }
        int i = this.f8318r - mo11882b;
        this.f8318r = i;
        if (i > 0) {
            return 0;
        }
        this.f8312l.mo11875d(m19368f(this.f8316p), 1, this.f8306f.f7410c, 0, null);
        this.f8316p += this.f8306f.f7414g;
        this.f8318r = 0;
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x009d, code lost:
        if (r13 == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x009f, code lost:
        r12.mo18891l(r2 + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a7, code lost:
        r11.f8313m = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a9, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a4, code lost:
        r12.mo18892k();
     */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m19355t(AbstractC1928k abstractC1928k, boolean z) {
        int i;
        int i2;
        int m20162j;
        int i3 = z ? 32768 : 131072;
        abstractC1928k.mo18892k();
        if (abstractC1928k.getPosition() == 0) {
            C2110a m18884a = this.f8308h.m18884a(abstractC1928k, (this.f8303c & 4) == 0 ? null : f8302b);
            this.f8314n = m18884a;
            if (m18884a != null) {
                this.f8307g.m18886c(m18884a);
            }
            i2 = (int) abstractC1928k.mo18896f();
            if (!z) {
                abstractC1928k.mo18891l(i2);
            }
            i = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (!m19358q(abstractC1928k)) {
                this.f8305e.m17609P(0);
                int m17594n = this.f8305e.m17594n();
                if ((i == 0 || m19363l(m17594n, i)) && (m20162j = C1690d0.m20162j(m17594n)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.f8306f.m20158a(m17594n);
                        i = m17594n;
                    }
                    abstractC1928k.mo18895g(m20162j - 4);
                } else {
                    int i6 = i5 + 1;
                    if (i5 == i3) {
                        if (!z) {
                            throw new C1852h1("Searched too many bytes.");
                        }
                        return false;
                    }
                    if (z) {
                        abstractC1928k.mo18892k();
                        abstractC1928k.mo18895g(i2 + i6);
                    } else {
                        abstractC1928k.mo18891l(1);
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

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: b */
    public void mo11861b(AbstractC1962l abstractC1962l) {
        this.f8310j = abstractC1962l;
        AbstractC1867b0 mo11906f = abstractC1962l.mo11906f(0, 1);
        this.f8311k = mo11906f;
        this.f8312l = mo11906f;
        this.f8310j.mo11894o();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: c */
    public void mo11860c(long j, long j2) {
        this.f8313m = 0;
        this.f8315o = -9223372036854775807L;
        this.f8316p = 0L;
        this.f8318r = 0;
        this.f8322v = j2;
        AbstractC1924g abstractC1924g = this.f8319s;
        if (!(abstractC1924g instanceof C1921d) || ((C1921d) abstractC1924g).m19375b(j2)) {
            return;
        }
        this.f8321u = true;
        this.f8312l = this.f8309i;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: e */
    public boolean mo11858e(AbstractC1928k abstractC1928k) {
        return m19355t(abstractC1928k, true);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: g */
    public int mo11857g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        m19370a();
        int m19357r = m19357r(abstractC1928k);
        if (m19357r == -1 && (this.f8319s instanceof C1921d)) {
            long m19368f = m19368f(this.f8316p);
            if (this.f8319s.mo18881i() != m19368f) {
                ((C1921d) this.f8319s).m19373e(m19368f);
                this.f8310j.mo11902i(this.f8319s);
            }
        }
        return m19357r;
    }

    /* renamed from: h */
    public void m19367h() {
        this.f8320t = true;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    public void release() {
    }
}
