package p063c.p118i.p119a.p120a;

import android.os.Handler;
import android.util.Pair;
import com.google.android.exoplayer2.upstream.AbstractC4511f;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.p121b2.C1628d1;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2428n;
import p063c.p118i.p119a.p120a.p164o2.C2430o;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p182b.p184b.AbstractC2734q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.e1 */
/* loaded from: classes.dex */
public final class C1758e1 {

    /* renamed from: a */
    private final AbstractC2539y1.C2541b f7691a = new AbstractC2539y1.C2541b();

    /* renamed from: b */
    private final AbstractC2539y1.C2542c f7692b = new AbstractC2539y1.C2542c();

    /* renamed from: c */
    private final C1628d1 f7693c;

    /* renamed from: d */
    private final Handler f7694d;

    /* renamed from: e */
    private long f7695e;

    /* renamed from: f */
    private int f7696f;

    /* renamed from: g */
    private boolean f7697g;

    /* renamed from: h */
    private C1680c1 f7698h;

    /* renamed from: i */
    private C1680c1 f7699i;

    /* renamed from: j */
    private C1680c1 f7700j;

    /* renamed from: k */
    private int f7701k;

    /* renamed from: l */
    private Object f7702l;

    /* renamed from: m */
    private long f7703m;

    public C1758e1(C1628d1 c1628d1, Handler handler) {
        this.f7693c = c1628d1;
        this.f7694d = handler;
    }

    /* renamed from: A */
    private static AbstractC2216e0.C2217a m19881A(AbstractC2539y1 abstractC2539y1, Object obj, long j, long j2, AbstractC2539y1.C2541b c2541b) {
        abstractC2539y1.mo16827h(obj, c2541b);
        int m16816e = c2541b.m16816e(j);
        return m16816e == -1 ? new AbstractC2216e0.C2217a(obj, j2, c2541b.m16817d(j)) : new AbstractC2216e0.C2217a(obj, m16816e, c2541b.m16811j(m16816e), j2);
    }

    /* renamed from: B */
    private long m19880B(AbstractC2539y1 abstractC2539y1, Object obj) {
        int mo12226b;
        int i = abstractC2539y1.mo16827h(obj, this.f7691a).f10806c;
        Object obj2 = this.f7702l;
        if (obj2 == null || (mo12226b = abstractC2539y1.mo12226b(obj2)) == -1 || abstractC2539y1.m16828f(mo12226b, this.f7691a).f10806c != i) {
            C1680c1 c1680c1 = this.f7698h;
            while (true) {
                if (c1680c1 == null) {
                    c1680c1 = this.f7698h;
                    while (c1680c1 != null) {
                        int mo12226b2 = abstractC2539y1.mo12226b(c1680c1.f7361b);
                        if (mo12226b2 == -1 || abstractC2539y1.m16828f(mo12226b2, this.f7691a).f10806c != i) {
                            c1680c1 = c1680c1.m20205j();
                        }
                    }
                    long j = this.f7695e;
                    this.f7695e = 1 + j;
                    if (this.f7698h == null) {
                        this.f7702l = obj;
                        this.f7703m = j;
                    }
                    return j;
                } else if (c1680c1.f7361b.equals(obj)) {
                    break;
                } else {
                    c1680c1 = c1680c1.m20205j();
                }
            }
            return c1680c1.f7365f.f7676a.f9422d;
        }
        return this.f7703m;
    }

    /* renamed from: D */
    private boolean m19878D(AbstractC2539y1 abstractC2539y1) {
        C1680c1 c1680c1 = this.f7698h;
        if (c1680c1 == null) {
            return true;
        }
        int mo12226b = abstractC2539y1.mo12226b(c1680c1.f7361b);
        while (true) {
            mo12226b = abstractC2539y1.m16830d(mo12226b, this.f7691a, this.f7692b, this.f7696f, this.f7697g);
            while (c1680c1.m20205j() != null && !c1680c1.f7365f.f7681f) {
                c1680c1 = c1680c1.m20205j();
            }
            C1680c1 m20205j = c1680c1.m20205j();
            if (mo12226b == -1 || m20205j == null || abstractC2539y1.mo12226b(m20205j.f7361b) != mo12226b) {
                break;
            }
            c1680c1 = m20205j;
        }
        boolean m19850y = m19850y(c1680c1);
        c1680c1.f7365f = m19859p(abstractC2539y1, c1680c1.f7365f);
        return !m19850y;
    }

    /* renamed from: c */
    private boolean m19872c(long j, long j2) {
        return j == -9223372036854775807L || j == j2;
    }

    /* renamed from: d */
    private boolean m19871d(C1750d1 c1750d1, C1750d1 c1750d12) {
        return c1750d1.f7677b == c1750d12.f7677b && c1750d1.f7676a.equals(c1750d12.f7676a);
    }

    /* renamed from: g */
    private C1750d1 m19868g(C1857i1 c1857i1) {
        return m19865j(c1857i1.f7955b, c1857i1.f7956c, c1857i1.f7957d, c1857i1.f7972s);
    }

    /* renamed from: h */
    private C1750d1 m19867h(AbstractC2539y1 abstractC2539y1, C1680c1 c1680c1, long j) {
        long j2;
        C1750d1 c1750d1 = c1680c1.f7365f;
        long m20203l = (c1680c1.m20203l() + c1750d1.f7680e) - j;
        if (c1750d1.f7681f) {
            long j3 = 0;
            int m16830d = abstractC2539y1.m16830d(abstractC2539y1.mo12226b(c1750d1.f7676a.f9419a), this.f7691a, this.f7692b, this.f7696f, this.f7697g);
            if (m16830d == -1) {
                return null;
            }
            int i = abstractC2539y1.mo12225g(m16830d, this.f7691a, true).f10806c;
            Object obj = this.f7691a.f10805b;
            long j4 = c1750d1.f7676a.f9422d;
            if (abstractC2539y1.m16823n(i, this.f7692b).f10824o == m16830d) {
                Pair<Object, Long> m16825k = abstractC2539y1.m16825k(this.f7692b, this.f7691a, i, -9223372036854775807L, Math.max(0L, m20203l));
                if (m16825k == null) {
                    return null;
                }
                obj = m16825k.first;
                long longValue = ((Long) m16825k.second).longValue();
                C1680c1 m20205j = c1680c1.m20205j();
                if (m20205j == null || !m20205j.f7361b.equals(obj)) {
                    j4 = this.f7695e;
                    this.f7695e = 1 + j4;
                } else {
                    j4 = m20205j.f7365f.f7676a.f9422d;
                }
                j2 = longValue;
                j3 = -9223372036854775807L;
            } else {
                j2 = 0;
            }
            return m19865j(abstractC2539y1, m19881A(abstractC2539y1, obj, j2, j4, this.f7691a), j3, j2);
        }
        AbstractC2216e0.C2217a c2217a = c1750d1.f7676a;
        abstractC2539y1.mo16827h(c2217a.f9419a, this.f7691a);
        if (!c2217a.m18477b()) {
            int m16816e = this.f7691a.m16816e(c1750d1.f7679d);
            if (m16816e != -1) {
                return m19864k(abstractC2539y1, c2217a.f9419a, m16816e, this.f7691a.m16811j(m16816e), c1750d1.f7680e, c2217a.f9422d);
            }
            Object obj2 = c2217a.f9419a;
            long j5 = c1750d1.f7680e;
            return m19863l(abstractC2539y1, obj2, j5, j5, c2217a.f9422d);
        }
        int i2 = c2217a.f9420b;
        int m16820a = this.f7691a.m16820a(i2);
        if (m16820a == -1) {
            return null;
        }
        int m16810k = this.f7691a.m16810k(i2, c2217a.f9421c);
        if (m16810k < m16820a) {
            return m19864k(abstractC2539y1, c2217a.f9419a, i2, m16810k, c1750d1.f7678c, c2217a.f9422d);
        }
        long j6 = c1750d1.f7678c;
        if (j6 == -9223372036854775807L) {
            AbstractC2539y1.C2542c c2542c = this.f7692b;
            AbstractC2539y1.C2541b c2541b = this.f7691a;
            Pair<Object, Long> m16825k2 = abstractC2539y1.m16825k(c2542c, c2541b, c2541b.f10806c, -9223372036854775807L, Math.max(0L, m20203l));
            if (m16825k2 == null) {
                return null;
            }
            j6 = ((Long) m16825k2.second).longValue();
        }
        return m19863l(abstractC2539y1, c2217a.f9419a, j6, c1750d1.f7678c, c2217a.f9422d);
    }

    /* renamed from: j */
    private C1750d1 m19865j(AbstractC2539y1 abstractC2539y1, AbstractC2216e0.C2217a c2217a, long j, long j2) {
        abstractC2539y1.mo16827h(c2217a.f9419a, this.f7691a);
        boolean m18477b = c2217a.m18477b();
        Object obj = c2217a.f9419a;
        return m18477b ? m19864k(abstractC2539y1, obj, c2217a.f9420b, c2217a.f9421c, j, c2217a.f9422d) : m19863l(abstractC2539y1, obj, j2, j, c2217a.f9422d);
    }

    /* renamed from: k */
    private C1750d1 m19864k(AbstractC2539y1 abstractC2539y1, Object obj, int i, int i2, long j, long j2) {
        AbstractC2216e0.C2217a c2217a = new AbstractC2216e0.C2217a(obj, i, i2, j2);
        long m16819b = abstractC2539y1.mo16827h(c2217a.f9419a, this.f7691a).m16819b(c2217a.f9420b, c2217a.f9421c);
        long m16814g = i2 == this.f7691a.m16811j(i) ? this.f7691a.m16814g() : 0L;
        return new C1750d1(c2217a, (m16819b == -9223372036854775807L || m16814g < m16819b) ? m16814g : Math.max(0L, m16819b - 1), j, -9223372036854775807L, m16819b, false, false, false);
    }

    /* renamed from: l */
    private C1750d1 m19863l(AbstractC2539y1 abstractC2539y1, Object obj, long j, long j2, long j3) {
        long j4 = j;
        abstractC2539y1.mo16827h(obj, this.f7691a);
        int m16817d = this.f7691a.m16817d(j4);
        AbstractC2216e0.C2217a c2217a = new AbstractC2216e0.C2217a(obj, j3, m16817d);
        boolean m19858q = m19858q(c2217a);
        boolean m19856s = m19856s(abstractC2539y1, c2217a);
        boolean m19857r = m19857r(abstractC2539y1, c2217a, m19858q);
        long m16815f = m16817d != -1 ? this.f7691a.m16815f(m16817d) : -9223372036854775807L;
        long j5 = (m16815f == -9223372036854775807L || m16815f == Long.MIN_VALUE) ? this.f7691a.f10807d : m16815f;
        if (j5 != -9223372036854775807L && j4 >= j5) {
            j4 = Math.max(0L, j5 - 1);
        }
        return new C1750d1(c2217a, j4, j2, m16815f, j5, m19858q, m19856s, m19857r);
    }

    /* renamed from: q */
    private boolean m19858q(AbstractC2216e0.C2217a c2217a) {
        return !c2217a.m18477b() && c2217a.f9423e == -1;
    }

    /* renamed from: r */
    private boolean m19857r(AbstractC2539y1 abstractC2539y1, AbstractC2216e0.C2217a c2217a, boolean z) {
        int mo12226b = abstractC2539y1.mo12226b(c2217a.f9419a);
        return !abstractC2539y1.m16823n(abstractC2539y1.m16828f(mo12226b, this.f7691a).f10806c, this.f7692b).f10820k && abstractC2539y1.m16821r(mo12226b, this.f7691a, this.f7692b, this.f7696f, this.f7697g) && z;
    }

    /* renamed from: s */
    private boolean m19856s(AbstractC2539y1 abstractC2539y1, AbstractC2216e0.C2217a c2217a) {
        if (!m19858q(c2217a)) {
            return false;
        }
        return abstractC2539y1.m16823n(abstractC2539y1.mo16827h(c2217a.f9419a, this.f7691a).f10806c, this.f7692b).f10825p == abstractC2539y1.mo12226b(c2217a.f9419a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public /* synthetic */ void m19853v(AbstractC2734q.C2735a c2735a, AbstractC2216e0.C2217a c2217a) {
        this.f7693c.m20266z0(c2735a.m16192e(), c2217a);
    }

    /* renamed from: w */
    private void m19852w() {
        if (this.f7693c != null) {
            final AbstractC2734q.C2735a m16204k = AbstractC2734q.m16204k();
            for (C1680c1 c1680c1 = this.f7698h; c1680c1 != null; c1680c1 = c1680c1.m20205j()) {
                m16204k.m16193d(c1680c1.f7365f.f7676a);
            }
            C1680c1 c1680c12 = this.f7699i;
            final AbstractC2216e0.C2217a c2217a = c1680c12 == null ? null : c1680c12.f7365f.f7676a;
            this.f7694d.post(new Runnable() { // from class: c.i.a.a.z
                @Override // java.lang.Runnable
                public final void run() {
                    C1758e1.this.m19853v(m16204k, c2217a);
                }
            });
        }
    }

    /* renamed from: C */
    public boolean m19879C() {
        C1680c1 c1680c1 = this.f7700j;
        return c1680c1 == null || (!c1680c1.f7365f.f7683h && c1680c1.m20198q() && this.f7700j.f7365f.f7680e != -9223372036854775807L && this.f7701k < 100);
    }

    /* renamed from: E */
    public boolean m19877E(AbstractC2539y1 abstractC2539y1, long j, long j2) {
        C1750d1 c1750d1;
        C1680c1 c1680c1 = this.f7698h;
        C1680c1 c1680c12 = null;
        while (c1680c1 != null) {
            C1750d1 c1750d12 = c1680c1.f7365f;
            if (c1680c12 != null) {
                C1750d1 m19867h = m19867h(abstractC2539y1, c1680c12, j);
                if (m19867h != null && m19871d(c1750d12, m19867h)) {
                    c1750d1 = m19867h;
                }
                return !m19850y(c1680c12);
            }
            c1750d1 = m19859p(abstractC2539y1, c1750d12);
            c1680c1.f7365f = c1750d1.m19891a(c1750d12.f7678c);
            if (!m19872c(c1750d12.f7680e, c1750d1.f7680e)) {
                long j3 = c1750d1.f7680e;
                return !m19850y(c1680c1) && !(c1680c1 == this.f7699i && ((j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j2 > ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : c1680c1.m20189z(j3)) ? 1 : (j2 == ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : c1680c1.m20189z(j3)) ? 0 : -1)) >= 0));
            }
            c1680c12 = c1680c1;
            c1680c1 = c1680c1.m20205j();
        }
        return true;
    }

    /* renamed from: F */
    public boolean m19876F(AbstractC2539y1 abstractC2539y1, int i) {
        this.f7696f = i;
        return m19878D(abstractC2539y1);
    }

    /* renamed from: G */
    public boolean m19875G(AbstractC2539y1 abstractC2539y1, boolean z) {
        this.f7697g = z;
        return m19878D(abstractC2539y1);
    }

    /* renamed from: a */
    public C1680c1 m19874a() {
        C1680c1 c1680c1 = this.f7698h;
        if (c1680c1 == null) {
            return null;
        }
        if (c1680c1 == this.f7699i) {
            this.f7699i = c1680c1.m20205j();
        }
        this.f7698h.m20195t();
        int i = this.f7701k - 1;
        this.f7701k = i;
        if (i == 0) {
            this.f7700j = null;
            C1680c1 c1680c12 = this.f7698h;
            this.f7702l = c1680c12.f7361b;
            this.f7703m = c1680c12.f7365f.f7676a.f9422d;
        }
        this.f7698h = this.f7698h.m20205j();
        m19852w();
        return this.f7698h;
    }

    /* renamed from: b */
    public C1680c1 m19873b() {
        C1680c1 c1680c1 = this.f7699i;
        C2445f.m17559f((c1680c1 == null || c1680c1.m20205j() == null) ? false : true);
        this.f7699i = this.f7699i.m20205j();
        m19852w();
        return this.f7699i;
    }

    /* renamed from: e */
    public void m19870e() {
        if (this.f7701k == 0) {
            return;
        }
        C1680c1 c1680c1 = (C1680c1) C2445f.m17557h(this.f7698h);
        this.f7702l = c1680c1.f7361b;
        this.f7703m = c1680c1.f7365f.f7676a.f9422d;
        while (c1680c1 != null) {
            c1680c1.m20195t();
            c1680c1 = c1680c1.m20205j();
        }
        this.f7698h = null;
        this.f7700j = null;
        this.f7699i = null;
        this.f7701k = 0;
        m19852w();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
        if (r1 != (-9223372036854775807L)) goto L7;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1680c1 m19869f(AbstractC2513s1[] abstractC2513s1Arr, AbstractC2428n abstractC2428n, AbstractC4511f abstractC4511f, C1782g1 c1782g1, C1750d1 c1750d1, C2430o c2430o) {
        long m20203l;
        C1680c1 c1680c1 = this.f7700j;
        if (c1680c1 == null) {
            if (c1750d1.f7676a.m18477b()) {
                m20203l = c1750d1.f7678c;
            }
            m20203l = 0;
        } else {
            m20203l = (c1680c1.m20203l() + this.f7700j.f7365f.f7680e) - c1750d1.f7677b;
        }
        C1680c1 c1680c12 = new C1680c1(abstractC2513s1Arr, m20203l, abstractC2428n, abstractC4511f, c1782g1, c1750d1, c2430o);
        C1680c1 c1680c13 = this.f7700j;
        if (c1680c13 != null) {
            c1680c13.m20192w(c1680c12);
        } else {
            this.f7698h = c1680c12;
            this.f7699i = c1680c12;
        }
        this.f7702l = null;
        this.f7700j = c1680c12;
        this.f7701k++;
        m19852w();
        return c1680c12;
    }

    /* renamed from: i */
    public C1680c1 m19866i() {
        return this.f7700j;
    }

    /* renamed from: m */
    public C1750d1 m19862m(long j, C1857i1 c1857i1) {
        C1680c1 c1680c1 = this.f7700j;
        return c1680c1 == null ? m19868g(c1857i1) : m19867h(c1857i1.f7955b, c1680c1, j);
    }

    /* renamed from: n */
    public C1680c1 m19861n() {
        return this.f7698h;
    }

    /* renamed from: o */
    public C1680c1 m19860o() {
        return this.f7699i;
    }

    /* renamed from: p */
    public C1750d1 m19859p(AbstractC2539y1 abstractC2539y1, C1750d1 c1750d1) {
        long j;
        AbstractC2216e0.C2217a c2217a = c1750d1.f7676a;
        boolean m19858q = m19858q(c2217a);
        boolean m19856s = m19856s(abstractC2539y1, c2217a);
        boolean m19857r = m19857r(abstractC2539y1, c2217a, m19858q);
        abstractC2539y1.mo16827h(c1750d1.f7676a.f9419a, this.f7691a);
        if (c2217a.m18477b()) {
            j = this.f7691a.m16819b(c2217a.f9420b, c2217a.f9421c);
        } else {
            j = c1750d1.f7679d;
            if (j == -9223372036854775807L || j == Long.MIN_VALUE) {
                j = this.f7691a.m16812i();
            }
        }
        return new C1750d1(c2217a, c1750d1.f7677b, c1750d1.f7678c, c1750d1.f7679d, j, m19858q, m19856s, m19857r);
    }

    /* renamed from: t */
    public boolean m19855t(AbstractC2209b0 abstractC2209b0) {
        C1680c1 c1680c1 = this.f7700j;
        return c1680c1 != null && c1680c1.f7360a == abstractC2209b0;
    }

    /* renamed from: x */
    public void m19851x(long j) {
        C1680c1 c1680c1 = this.f7700j;
        if (c1680c1 != null) {
            c1680c1.m20196s(j);
        }
    }

    /* renamed from: y */
    public boolean m19850y(C1680c1 c1680c1) {
        boolean z = false;
        C2445f.m17559f(c1680c1 != null);
        if (c1680c1.equals(this.f7700j)) {
            return false;
        }
        this.f7700j = c1680c1;
        while (c1680c1.m20205j() != null) {
            c1680c1 = c1680c1.m20205j();
            if (c1680c1 == this.f7699i) {
                this.f7699i = this.f7698h;
                z = true;
            }
            c1680c1.m20195t();
            this.f7701k--;
        }
        this.f7700j.m20192w(null);
        m19852w();
        return z;
    }

    /* renamed from: z */
    public AbstractC2216e0.C2217a m19849z(AbstractC2539y1 abstractC2539y1, Object obj, long j) {
        return m19881A(abstractC2539y1, obj, j, m19880B(abstractC2539y1, obj), this.f7691a);
    }
}
