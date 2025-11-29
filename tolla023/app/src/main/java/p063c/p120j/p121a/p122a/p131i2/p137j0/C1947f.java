package p063c.p120j.p121a.p122a.p131i2.p137j0;

import java.io.EOFException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.C1714d0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.C1927i;
import p063c.p120j.p121a.p122a.p131i2.C2080u;
import p063c.p120j.p121a.p122a.p131i2.C2081v;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p131i2.p137j0.AbstractC1948g;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2174h;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2180k;
import p063c.p120j.p121a.p122a.p144k2.p149m.C2184m;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.i2.j0.f */
/* loaded from: classes.dex */
public final class C1947f implements AbstractC1941j {

    /* renamed from: a */
    public static final AbstractC2062o f8329a = C1942a.f8320b;

    /* renamed from: b */
    private static final C2174h.AbstractC2175a f8330b = C1943b.f8321a;

    /* renamed from: c */
    private final int f8331c;

    /* renamed from: d */
    private final long f8332d;

    /* renamed from: e */
    private final C2461b0 f8333e;

    /* renamed from: f */
    private final C1714d0.C1715a f8334f;

    /* renamed from: g */
    private final C2080u f8335g;

    /* renamed from: h */
    private final C2081v f8336h;

    /* renamed from: i */
    private final AbstractC1891b0 f8337i;

    /* renamed from: j */
    private AbstractC1986l f8338j;

    /* renamed from: k */
    private AbstractC1891b0 f8339k;

    /* renamed from: l */
    private AbstractC1891b0 f8340l;

    /* renamed from: m */
    private int f8341m;

    /* renamed from: n */
    private C2134a f8342n;

    /* renamed from: o */
    private long f8343o;

    /* renamed from: p */
    private long f8344p;

    /* renamed from: q */
    private long f8345q;

    /* renamed from: r */
    private int f8346r;

    /* renamed from: s */
    private AbstractC1948g f8347s;

    /* renamed from: t */
    private boolean f8348t;

    /* renamed from: u */
    private boolean f8349u;

    /* renamed from: v */
    private long f8350v;

    public C1947f() {
        this(0);
    }

    public C1947f(int i) {
        this(i, -9223372036854775807L);
    }

    public C1947f(int i, long j) {
        this.f8331c = i;
        this.f8332d = j;
        this.f8333e = new C2461b0(10);
        this.f8334f = new C1714d0.C1715a();
        this.f8335g = new C2080u();
        this.f8343o = -9223372036854775807L;
        this.f8336h = new C2081v();
        C1927i c1927i = new C1927i();
        this.f8337i = c1927i;
        this.f8340l = c1927i;
    }

    @EnsuresNonNull({"extractorOutput", "realTrackOutput"})
    /* renamed from: a */
    private void m20377a() {
        C2469f.m18564h(this.f8339k);
        C2500p0.m18394i(this.f8338j);
    }

    /* renamed from: d */
    private AbstractC1948g m20376d(AbstractC1952k abstractC1952k) {
        long m20372j;
        long j;
        long mo19888i;
        long mo20357d;
        AbstractC1948g m20366p = m20366p(abstractC1952k);
        C1946e m20367o = m20367o(this.f8342n, abstractC1952k.getPosition());
        if (this.f8348t) {
            return new AbstractC1948g.C1949a();
        }
        if ((this.f8331c & 2) != 0) {
            if (m20367o != null) {
                mo19888i = m20367o.mo19888i();
                mo20357d = m20367o.mo20357d();
            } else if (m20366p != null) {
                mo19888i = m20366p.mo19888i();
                mo20357d = m20366p.mo20357d();
            } else {
                m20372j = m20372j(this.f8342n);
                j = -1;
                m20366p = new C1945d(m20372j, abstractC1952k.getPosition(), j);
            }
            j = mo20357d;
            m20372j = mo19888i;
            m20366p = new C1945d(m20372j, abstractC1952k.getPosition(), j);
        } else if (m20367o != null) {
            m20366p = m20367o;
        } else if (m20366p == null) {
            m20366p = null;
        }
        return (m20366p == null || (!m20366p.mo19890f() && (this.f8331c & 1) != 0)) ? m20373i(abstractC1952k) : m20366p;
    }

    /* renamed from: f */
    private long m20375f(long j) {
        return this.f8343o + ((j * 1000000) / this.f8334f.f7439d);
    }

    /* renamed from: i */
    private AbstractC1948g m20373i(AbstractC1952k abstractC1952k) {
        abstractC1952k.mo19896o(this.f8333e.m18611d(), 0, 4);
        this.f8333e.m18616P(0);
        this.f8334f.m21165a(this.f8333e.m18601n());
        return new C1944c(abstractC1952k.mo19906b(), abstractC1952k.getPosition(), this.f8334f);
    }

    /* renamed from: j */
    private static long m20372j(C2134a c2134a) {
        if (c2134a != null) {
            int m19645E = c2134a.m19645E();
            for (int i = 0; i < m19645E; i++) {
                C2134a.AbstractC2136b m19646D = c2134a.m19646D(i);
                if (m19646D instanceof C2184m) {
                    C2184m c2184m = (C2184m) m19646D;
                    if (c2184m.f9313a.equals("TLEN")) {
                        return C1880i0.m20606c(Long.parseLong(c2184m.f9325c));
                    }
                }
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }

    /* renamed from: k */
    private static int m20371k(C2461b0 c2461b0, int i) {
        if (c2461b0.m18609f() >= i + 4) {
            c2461b0.m18616P(i);
            int m18601n = c2461b0.m18601n();
            if (m18601n == 1483304551 || m18601n == 1231971951) {
                return m18601n;
            }
        }
        if (c2461b0.m18609f() >= 40) {
            c2461b0.m18616P(36);
            return c2461b0.m18601n() == 1447187017 ? 1447187017 : 0;
        }
        return 0;
    }

    /* renamed from: l */
    private static boolean m20370l(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    /* renamed from: m */
    public static /* synthetic */ AbstractC1941j[] m20369m() {
        return new AbstractC1941j[]{new C1947f()};
    }

    /* renamed from: n */
    public static /* synthetic */ boolean m20368n(int i, int i2, int i3, int i4, int i5) {
        return (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) || (i2 == 77 && i3 == 76 && i4 == 76 && (i5 == 84 || i == 2));
    }

    /* renamed from: o */
    private static C1946e m20367o(C2134a c2134a, long j) {
        if (c2134a != null) {
            int m19645E = c2134a.m19645E();
            for (int i = 0; i < m19645E; i++) {
                C2134a.AbstractC2136b m19646D = c2134a.m19646D(i);
                if (m19646D instanceof C2180k) {
                    return C1946e.m20379b(j, (C2180k) m19646D, m20372j(c2134a));
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: p */
    private AbstractC1948g m20366p(AbstractC1952k abstractC1952k) {
        int i;
        C2461b0 c2461b0 = new C2461b0(this.f8334f.f7438c);
        abstractC1952k.mo19896o(c2461b0.m18611d(), 0, this.f8334f.f7438c);
        C1714d0.C1715a c1715a = this.f8334f;
        int i2 = c1715a.f7436a & 1;
        int i3 = c1715a.f7440e;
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
        int m20371k = m20371k(c2461b0, i);
        if (m20371k != 1483304551 && m20371k != 1231971951) {
            if (m20371k != 1447187017) {
                abstractC1952k.mo19899k();
                return null;
            }
            C1950h m20361b = C1950h.m20361b(abstractC1952k.mo19906b(), abstractC1952k.getPosition(), this.f8334f, c2461b0);
            abstractC1952k.mo19898l(this.f8334f.f7438c);
            return m20361b;
        }
        C1951i m20359b = C1951i.m20359b(abstractC1952k.mo19906b(), abstractC1952k.getPosition(), this.f8334f, c2461b0);
        if (m20359b != null && !this.f8335g.m19895a()) {
            abstractC1952k.mo19899k();
            abstractC1952k.mo19902g(i + 141);
            abstractC1952k.mo19896o(this.f8333e.m18611d(), 0, 3);
            this.f8333e.m18616P(0);
            this.f8335g.m19892d(this.f8333e.m18625G());
        }
        abstractC1952k.mo19898l(this.f8334f.f7438c);
        return (m20359b == null || m20359b.mo19890f() || m20371k != 1231971951) ? m20359b : m20373i(abstractC1952k);
    }

    /* renamed from: q */
    private boolean m20365q(AbstractC1952k abstractC1952k) {
        AbstractC1948g abstractC1948g = this.f8347s;
        if (abstractC1948g != null) {
            long mo20357d = abstractC1948g.mo20357d();
            if (mo20357d != -1 && abstractC1952k.mo19903f() > mo20357d - 4) {
                return true;
            }
        }
        try {
            return !abstractC1952k.mo19904e(this.f8333e.m18611d(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    @RequiresNonNull({"extractorOutput", "realTrackOutput"})
    /* renamed from: r */
    private int m20364r(AbstractC1952k abstractC1952k) {
        if (this.f8341m == 0) {
            try {
                m20362t(abstractC1952k, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f8347s == null) {
            AbstractC1948g m20376d = m20376d(abstractC1952k);
            this.f8347s = m20376d;
            this.f8338j.mo12812i(m20376d);
            this.f8340l.mo12790e(new C2545v0.C2547b().m18014e0(this.f8334f.f7437b).m18027W(4096).m18042H(this.f8334f.f7440e).m18012f0(this.f8334f.f7439d).m18037M(this.f8335g.f9048b).m18036N(this.f8335g.f9049c).m18026X((this.f8331c & 4) != 0 ? null : this.f8342n).m18045E());
            this.f8345q = abstractC1952k.getPosition();
        } else if (this.f8345q != 0) {
            long position = abstractC1952k.getPosition();
            long j = this.f8345q;
            if (position < j) {
                abstractC1952k.mo19898l((int) (j - position));
            }
        }
        return m20363s(abstractC1952k);
    }

    @RequiresNonNull({"realTrackOutput", "seeker"})
    /* renamed from: s */
    private int m20363s(AbstractC1952k abstractC1952k) {
        C1714d0.C1715a c1715a;
        if (this.f8346r == 0) {
            abstractC1952k.mo19899k();
            if (m20365q(abstractC1952k)) {
                return -1;
            }
            this.f8333e.m18616P(0);
            int m18601n = this.f8333e.m18601n();
            if (!m20370l(m18601n, this.f8341m) || C1714d0.m21169j(m18601n) == -1) {
                abstractC1952k.mo19898l(1);
                this.f8341m = 0;
                return 0;
            }
            this.f8334f.m21165a(m18601n);
            if (this.f8343o == -9223372036854775807L) {
                this.f8343o = this.f8347s.mo20360a(abstractC1952k.getPosition());
                if (this.f8332d != -9223372036854775807L) {
                    this.f8343o += this.f8332d - this.f8347s.mo20360a(0L);
                }
            }
            this.f8346r = this.f8334f.f7438c;
            AbstractC1948g abstractC1948g = this.f8347s;
            if (abstractC1948g instanceof C1945d) {
                C1945d c1945d = (C1945d) abstractC1948g;
                c1945d.m20381c(m20375f(this.f8344p + c1715a.f7442g), abstractC1952k.getPosition() + this.f8334f.f7438c);
                if (this.f8349u && c1945d.m20382b(this.f8350v)) {
                    this.f8349u = false;
                    this.f8340l = this.f8339k;
                }
            }
        }
        int mo12792b = this.f8340l.mo12792b(abstractC1952k, this.f8346r, true);
        if (mo12792b == -1) {
            return -1;
        }
        int i = this.f8346r - mo12792b;
        this.f8346r = i;
        if (i > 0) {
            return 0;
        }
        this.f8340l.mo12785d(m20375f(this.f8344p), 1, this.f8334f.f7438c, 0, null);
        this.f8344p += this.f8334f.f7442g;
        this.f8346r = 0;
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x009d, code lost:
        if (r13 == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x009f, code lost:
        r12.mo19898l(r2 + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a7, code lost:
        r11.f8341m = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a9, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a4, code lost:
        r12.mo19899k();
     */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m20362t(AbstractC1952k abstractC1952k, boolean z) {
        int i;
        int i2;
        int m21169j;
        int i3 = z ? 32768 : 131072;
        abstractC1952k.mo19899k();
        if (abstractC1952k.getPosition() == 0) {
            C2134a m19891a = this.f8336h.m19891a(abstractC1952k, (this.f8331c & 4) == 0 ? null : f8330b);
            this.f8342n = m19891a;
            if (m19891a != null) {
                this.f8335g.m19893c(m19891a);
            }
            i2 = (int) abstractC1952k.mo19903f();
            if (!z) {
                abstractC1952k.mo19898l(i2);
            }
            i = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (!m20365q(abstractC1952k)) {
                this.f8333e.m18616P(0);
                int m18601n = this.f8333e.m18601n();
                if ((i == 0 || m20370l(m18601n, i)) && (m21169j = C1714d0.m21169j(m18601n)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.f8334f.m21165a(m18601n);
                        i = m18601n;
                    }
                    abstractC1952k.mo19902g(m21169j - 4);
                } else {
                    int i6 = i5 + 1;
                    if (i5 == i3) {
                        if (!z) {
                            throw new C1876h1("Searched too many bytes.");
                        }
                        return false;
                    }
                    if (z) {
                        abstractC1952k.mo19899k();
                        abstractC1952k.mo19902g(i2 + i6);
                    } else {
                        abstractC1952k.mo19898l(1);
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

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: b */
    public void mo12771b(AbstractC1986l abstractC1986l) {
        this.f8338j = abstractC1986l;
        AbstractC1891b0 mo12816f = abstractC1986l.mo12816f(0, 1);
        this.f8339k = mo12816f;
        this.f8340l = mo12816f;
        this.f8338j.mo12804o();
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: c */
    public void mo12770c(long j, long j2) {
        this.f8341m = 0;
        this.f8343o = -9223372036854775807L;
        this.f8344p = 0L;
        this.f8346r = 0;
        this.f8350v = j2;
        AbstractC1948g abstractC1948g = this.f8347s;
        if (!(abstractC1948g instanceof C1945d) || ((C1945d) abstractC1948g).m20382b(j2)) {
            return;
        }
        this.f8349u = true;
        this.f8340l = this.f8337i;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: e */
    public boolean mo12768e(AbstractC1952k abstractC1952k) {
        return m20362t(abstractC1952k, true);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: g */
    public int mo12767g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        m20377a();
        int m20364r = m20364r(abstractC1952k);
        if (m20364r == -1 && (this.f8347s instanceof C1945d)) {
            long m20375f = m20375f(this.f8344p);
            if (this.f8347s.mo19888i() != m20375f) {
                ((C1945d) this.f8347s).m20380e(m20375f);
                this.f8338j.mo12812i(this.f8347s);
            }
        }
        return m20364r;
    }

    /* renamed from: h */
    public void m20374h() {
        this.f8348t = true;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    public void release() {
    }
}
