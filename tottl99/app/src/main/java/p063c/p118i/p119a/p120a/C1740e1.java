package p063c.p118i.p119a.p120a;

import android.os.Handler;
import android.util.Pair;
import com.google.android.exoplayer2.upstream.AbstractC4489f;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.p121b2.C1610d1;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2410n;
import p063c.p118i.p119a.p120a.p164o2.C2412o;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p182b.p184b.AbstractC2716q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.e1 */
/* loaded from: classes.dex */
public final class C1740e1 {

    /* renamed from: a */
    private final AbstractC2521y1.C2523b f7685a = new AbstractC2521y1.C2523b();

    /* renamed from: b */
    private final AbstractC2521y1.C2524c f7686b = new AbstractC2521y1.C2524c();

    /* renamed from: c */
    private final C1610d1 f7687c;

    /* renamed from: d */
    private final Handler f7688d;

    /* renamed from: e */
    private long f7689e;

    /* renamed from: f */
    private int f7690f;

    /* renamed from: g */
    private boolean f7691g;

    /* renamed from: h */
    private C1662c1 f7692h;

    /* renamed from: i */
    private C1662c1 f7693i;

    /* renamed from: j */
    private C1662c1 f7694j;

    /* renamed from: k */
    private int f7695k;

    /* renamed from: l */
    private Object f7696l;

    /* renamed from: m */
    private long f7697m;

    public C1740e1(C1610d1 c1610d1, Handler handler) {
        this.f7687c = c1610d1;
        this.f7688d = handler;
    }

    /* renamed from: A */
    private static AbstractC2198e0.C2199a m8412A(AbstractC2521y1 abstractC2521y1, Object obj, long j, long j2, AbstractC2521y1.C2523b c2523b) {
        abstractC2521y1.mo7339h(obj, c2523b);
        int mo9128e = c2523b.mo9128e(j);
        return mo9128e == -1 ? new AbstractC2198e0.C2199a(obj, j2, c2523b.mo9127d(j)) : new AbstractC2198e0.C2199a(obj, mo9128e, c2523b.mo9135j(mo9128e), j2);
    }

    /* renamed from: B */
    private long m8413B(AbstractC2521y1 abstractC2521y1, Object obj) {
        int mo7335b;
        int i = abstractC2521y1.mo7339h(obj, this.f7685a).f10800c;
        Object obj2 = this.f7696l;
        if (obj2 == null || (mo7335b = abstractC2521y1.mo7335b(obj2)) == -1 || abstractC2521y1.mo9117f(mo7335b, this.f7685a).f10800c != i) {
            C1662c1 c1662c1 = this.f7692h;
            while (true) {
                if (c1662c1 == null) {
                    c1662c1 = this.f7692h;
                    while (c1662c1 != null) {
                        int mo7335b2 = abstractC2521y1.mo7335b(c1662c1.f7355b);
                        if (mo7335b2 == -1 || abstractC2521y1.mo9117f(mo7335b2, this.f7685a).f10800c != i) {
                            c1662c1 = c1662c1.mo7136j();
                        }
                    }
                    long j = this.f7689e;
                    this.f7689e = 1 + j;
                    if (this.f7692h == null) {
                        this.f7696l = obj;
                        this.f7697m = j;
                    }
                    return j;
                } else if (c1662c1.f7355b.equals(obj)) {
                    break;
                } else {
                    c1662c1 = c1662c1.mo7136j();
                }
            }
            return c1662c1.f7359f.f7670a.f9416d;
        }
        return this.f7697m;
    }

    /* renamed from: D */
    private boolean m8414D(AbstractC2521y1 abstractC2521y1) {
        C1662c1 c1662c1 = this.f7692h;
        if (c1662c1 == null) {
            return true;
        }
        int mo7335b = abstractC2521y1.mo7335b(c1662c1.f7355b);
        while (true) {
            mo7335b = abstractC2521y1.mo9115d(mo7335b, this.f7685a, this.f7686b, this.f7690f, this.f7691g);
            while (c1662c1.mo7136j() != null && !c1662c1.f7359f.f7675f) {
                c1662c1 = c1662c1.mo7136j();
            }
            C1662c1 mo7136j = c1662c1.mo7136j();
            if (mo7335b == -1 || mo7136j == null || abstractC2521y1.mo7335b(mo7136j.f7355b) != mo7335b) {
                break;
            }
            c1662c1 = mo7136j;
        }
        boolean mo7374y = mo7374y(c1662c1);
        c1662c1.f7359f = mo7370p(abstractC2521y1, c1662c1.f7359f);
        return !mo7374y;
    }

    /* renamed from: c */
    private boolean m8415c(long j, long j2) {
        return j == -9223372036854775807L || j == j2;
    }

    /* renamed from: d */
    private boolean m8416d(C1732d1 c1732d1, C1732d1 c1732d12) {
        return c1732d1.f7671b == c1732d12.f7671b && c1732d1.f7670a.equals(c1732d12.f7670a);
    }

    /* renamed from: g */
    private C1732d1 m8417g(C1839i1 c1839i1) {
        return m8419j(c1839i1.f7949b, c1839i1.f7950c, c1839i1.f7951d, c1839i1.f7966s);
    }

    /* renamed from: h */
    private C1732d1 m8418h(AbstractC2521y1 abstractC2521y1, C1662c1 c1662c1, long j) {
        long j2;
        C1732d1 c1732d1 = c1662c1.f7359f;
        long mo7138l = (c1662c1.mo7138l() + c1732d1.f7674e) - j;
        if (c1732d1.f7675f) {
            long j3 = 0;
            int mo9115d = abstractC2521y1.mo9115d(abstractC2521y1.mo7335b(c1732d1.f7670a.f9413a), this.f7685a, this.f7686b, this.f7690f, this.f7691g);
            if (mo9115d == -1) {
                return null;
            }
            int i = abstractC2521y1.mo7338g(mo9115d, this.f7685a, true).f10800c;
            Object obj = this.f7685a.f10799b;
            long j4 = c1732d1.f7670a.f9416d;
            if (abstractC2521y1.mo9121n(i, this.f7686b).f10818o == mo9115d) {
                Pair<Object, Long> mo9120k = abstractC2521y1.mo9120k(this.f7686b, this.f7685a, i, -9223372036854775807L, Math.max(0L, mo7138l));
                if (mo9120k == null) {
                    return null;
                }
                obj = mo9120k.first;
                long longValue = ((Long) mo9120k.second).longValue();
                C1662c1 mo7136j = c1662c1.mo7136j();
                if (mo7136j == null || !mo7136j.f7355b.equals(obj)) {
                    j4 = this.f7689e;
                    this.f7689e = 1 + j4;
                } else {
                    j4 = mo7136j.f7359f.f7670a.f9416d;
                }
                j2 = longValue;
                j3 = -9223372036854775807L;
            } else {
                j2 = 0;
            }
            return m8419j(abstractC2521y1, m8412A(abstractC2521y1, obj, j2, j4, this.f7685a), j3, j2);
        }
        AbstractC2198e0.C2199a c2199a = c1732d1.f7670a;
        abstractC2521y1.mo7339h(c2199a.f9413a, this.f7685a);
        if (!c2199a.mo8295b()) {
            int mo9128e = this.f7685a.mo9128e(c1732d1.f7673d);
            if (mo9128e != -1) {
                return m8420k(abstractC2521y1, c2199a.f9413a, mo9128e, this.f7685a.mo9135j(mo9128e), c1732d1.f7674e, c2199a.f9416d);
            }
            Object obj2 = c2199a.f9413a;
            long j5 = c1732d1.f7674e;
            return m8421l(abstractC2521y1, obj2, j5, j5, c2199a.f9416d);
        }
        int i2 = c2199a.f9414b;
        int mo9124a = this.f7685a.mo9124a(i2);
        if (mo9124a == -1) {
            return null;
        }
        int mo9136k = this.f7685a.mo9136k(i2, c2199a.f9415c);
        if (mo9136k < mo9124a) {
            return m8420k(abstractC2521y1, c2199a.f9413a, i2, mo9136k, c1732d1.f7672c, c2199a.f9416d);
        }
        long j6 = c1732d1.f7672c;
        if (j6 == -9223372036854775807L) {
            AbstractC2521y1.C2524c c2524c = this.f7686b;
            AbstractC2521y1.C2523b c2523b = this.f7685a;
            Pair<Object, Long> mo9120k2 = abstractC2521y1.mo9120k(c2524c, c2523b, c2523b.f10800c, -9223372036854775807L, Math.max(0L, mo7138l));
            if (mo9120k2 == null) {
                return null;
            }
            j6 = ((Long) mo9120k2.second).longValue();
        }
        return m8421l(abstractC2521y1, c2199a.f9413a, j6, c1732d1.f7672c, c2199a.f9416d);
    }

    /* renamed from: j */
    private C1732d1 m8419j(AbstractC2521y1 abstractC2521y1, AbstractC2198e0.C2199a c2199a, long j, long j2) {
        abstractC2521y1.mo7339h(c2199a.f9413a, this.f7685a);
        boolean mo8295b = c2199a.mo8295b();
        Object obj = c2199a.f9413a;
        return mo8295b ? m8420k(abstractC2521y1, obj, c2199a.f9414b, c2199a.f9415c, j, c2199a.f9416d) : m8421l(abstractC2521y1, obj, j2, j, c2199a.f9416d);
    }

    /* renamed from: k */
    private C1732d1 m8420k(AbstractC2521y1 abstractC2521y1, Object obj, int i, int i2, long j, long j2) {
        AbstractC2198e0.C2199a c2199a = new AbstractC2198e0.C2199a(obj, i, i2, j2);
        long mo9125b = abstractC2521y1.mo7339h(c2199a.f9413a, this.f7685a).mo9125b(c2199a.f9414b, c2199a.f9415c);
        long mo9131g = i2 == this.f7685a.mo9135j(i) ? this.f7685a.mo9131g() : 0L;
        return new C1732d1(c2199a, (mo9125b == -9223372036854775807L || mo9131g < mo9125b) ? mo9131g : Math.max(0L, mo9125b - 1), j, -9223372036854775807L, mo9125b, false, false, false);
    }

    /* renamed from: l */
    private C1732d1 m8421l(AbstractC2521y1 abstractC2521y1, Object obj, long j, long j2, long j3) {
        long j4 = j;
        abstractC2521y1.mo7339h(obj, this.f7685a);
        int mo9127d = this.f7685a.mo9127d(j4);
        AbstractC2198e0.C2199a c2199a = new AbstractC2198e0.C2199a(obj, j3, mo9127d);
        boolean m8422q = m8422q(c2199a);
        boolean m8424s = m8424s(abstractC2521y1, c2199a);
        boolean m8423r = m8423r(abstractC2521y1, c2199a, m8422q);
        long mo9130f = mo9127d != -1 ? this.f7685a.mo9130f(mo9127d) : -9223372036854775807L;
        long j5 = (mo9130f == -9223372036854775807L || mo9130f == Long.MIN_VALUE) ? this.f7685a.f10801d : mo9130f;
        if (j5 != -9223372036854775807L && j4 >= j5) {
            j4 = Math.max(0L, j5 - 1);
        }
        return new C1732d1(c2199a, j4, j2, mo9130f, j5, m8422q, m8424s, m8423r);
    }

    /* renamed from: q */
    private boolean m8422q(AbstractC2198e0.C2199a c2199a) {
        return !c2199a.mo8295b() && c2199a.f9417e == -1;
    }

    /* renamed from: r */
    private boolean m8423r(AbstractC2521y1 abstractC2521y1, AbstractC2198e0.C2199a c2199a, boolean z) {
        int mo7335b = abstractC2521y1.mo7335b(c2199a.f9413a);
        return !abstractC2521y1.mo9121n(abstractC2521y1.mo9117f(mo7335b, this.f7685a).f10800c, this.f7686b).f10814k && abstractC2521y1.mo9123r(mo7335b, this.f7685a, this.f7686b, this.f7690f, this.f7691g) && z;
    }

    /* renamed from: s */
    private boolean m8424s(AbstractC2521y1 abstractC2521y1, AbstractC2198e0.C2199a c2199a) {
        if (!m8422q(c2199a)) {
            return false;
        }
        return abstractC2521y1.mo9121n(abstractC2521y1.mo7339h(c2199a.f9413a, this.f7685a).f10800c, this.f7686b).f10819p == abstractC2521y1.mo7335b(c2199a.f9413a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public /* synthetic */ void mo7372v(AbstractC2716q.C2717a c2717a, AbstractC2198e0.C2199a c2199a) {
        this.f7687c.mo7057z0(c2717a.mo9748e(), c2199a);
    }

    /* renamed from: w */
    private void m8426w() {
        if (this.f7687c != null) {
            final AbstractC2716q.C2717a m13325k = AbstractC2716q.m13325k();
            for (C1662c1 c1662c1 = this.f7692h; c1662c1 != null; c1662c1 = c1662c1.mo7136j()) {
                m13325k.mo9747d(c1662c1.f7359f.f7670a);
            }
            C1662c1 c1662c12 = this.f7693i;
            final AbstractC2198e0.C2199a c2199a = c1662c12 == null ? null : c1662c12.f7359f.f7670a;
            this.f7688d.post(new Runnable() { // from class: c.i.a.a.z
                @Override // java.lang.Runnable
                public final void run() {
                    C1740e1.this.mo7372v(m13325k, c2199a);
                }
            });
        }
    }

    /* renamed from: C */
    public boolean mo7358C() {
        C1662c1 c1662c1 = this.f7694j;
        return c1662c1 == null || (!c1662c1.f7359f.f7677h && c1662c1.mo7143q() && this.f7694j.f7359f.f7674e != -9223372036854775807L && this.f7695k < 100);
    }

    /* renamed from: E */
    public boolean mo7359E(AbstractC2521y1 abstractC2521y1, long j, long j2) {
        C1732d1 c1732d1;
        C1662c1 c1662c1 = this.f7692h;
        C1662c1 c1662c12 = null;
        while (c1662c1 != null) {
            C1732d1 c1732d12 = c1662c1.f7359f;
            if (c1662c12 != null) {
                C1732d1 m8418h = m8418h(abstractC2521y1, c1662c12, j);
                if (m8418h != null && m8416d(c1732d12, m8418h)) {
                    c1732d1 = m8418h;
                }
                return !mo7374y(c1662c12);
            }
            c1732d1 = mo7370p(abstractC2521y1, c1732d12);
            c1662c1.f7359f = c1732d1.mo7348a(c1732d12.f7672c);
            if (!m8415c(c1732d12.f7674e, c1732d1.f7674e)) {
                long j3 = c1732d1.f7674e;
                return !mo7374y(c1662c1) && !(c1662c1 == this.f7693i && ((j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j2 > ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : c1662c1.mo7150z(j3)) ? 1 : (j2 == ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : c1662c1.mo7150z(j3)) ? 0 : -1)) >= 0));
            }
            c1662c12 = c1662c1;
            c1662c1 = c1662c1.mo7136j();
        }
        return true;
    }

    /* renamed from: F */
    public boolean mo7360F(AbstractC2521y1 abstractC2521y1, int i) {
        this.f7690f = i;
        return m8414D(abstractC2521y1);
    }

    /* renamed from: G */
    public boolean mo7361G(AbstractC2521y1 abstractC2521y1, boolean z) {
        this.f7691g = z;
        return m8414D(abstractC2521y1);
    }

    /* renamed from: a */
    public C1662c1 mo7362a() {
        C1662c1 c1662c1 = this.f7692h;
        if (c1662c1 == null) {
            return null;
        }
        if (c1662c1 == this.f7693i) {
            this.f7693i = c1662c1.mo7136j();
        }
        this.f7692h.mo7145t();
        int i = this.f7695k - 1;
        this.f7695k = i;
        if (i == 0) {
            this.f7694j = null;
            C1662c1 c1662c12 = this.f7692h;
            this.f7696l = c1662c12.f7355b;
            this.f7697m = c1662c12.f7359f.f7670a.f9416d;
        }
        this.f7692h = this.f7692h.mo7136j();
        m8426w();
        return this.f7692h;
    }

    /* renamed from: b */
    public C1662c1 mo7363b() {
        C1662c1 c1662c1 = this.f7693i;
        C2427f.m11767f((c1662c1 == null || c1662c1.mo7136j() == null) ? false : true);
        this.f7693i = this.f7693i.mo7136j();
        m8426w();
        return this.f7693i;
    }

    /* renamed from: e */
    public void mo7364e() {
        if (this.f7695k == 0) {
            return;
        }
        C1662c1 c1662c1 = (C1662c1) C2427f.m11769h(this.f7692h);
        this.f7696l = c1662c1.f7355b;
        this.f7697m = c1662c1.f7359f.f7670a.f9416d;
        while (c1662c1 != null) {
            c1662c1.mo7145t();
            c1662c1 = c1662c1.mo7136j();
        }
        this.f7692h = null;
        this.f7694j = null;
        this.f7693i = null;
        this.f7695k = 0;
        m8426w();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
        if (r1 != (-9223372036854775807L)) goto L7;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1662c1 mo7365f(AbstractC2495s1[] abstractC2495s1Arr, AbstractC2410n abstractC2410n, AbstractC4489f abstractC4489f, C1764g1 c1764g1, C1732d1 c1732d1, C2412o c2412o) {
        long mo7138l;
        C1662c1 c1662c1 = this.f7694j;
        if (c1662c1 == null) {
            if (c1732d1.f7670a.mo8295b()) {
                mo7138l = c1732d1.f7672c;
            }
            mo7138l = 0;
        } else {
            mo7138l = (c1662c1.mo7138l() + this.f7694j.f7359f.f7674e) - c1732d1.f7671b;
        }
        C1662c1 c1662c12 = new C1662c1(abstractC2495s1Arr, mo7138l, abstractC2410n, abstractC4489f, c1764g1, c1732d1, c2412o);
        C1662c1 c1662c13 = this.f7694j;
        if (c1662c13 != null) {
            c1662c13.mo7147w(c1662c12);
        } else {
            this.f7692h = c1662c12;
            this.f7693i = c1662c12;
        }
        this.f7696l = null;
        this.f7694j = c1662c12;
        this.f7695k++;
        m8426w();
        return c1662c12;
    }

    /* renamed from: i */
    public C1662c1 mo7366i() {
        return this.f7694j;
    }

    /* renamed from: m */
    public C1732d1 mo7367m(long j, C1839i1 c1839i1) {
        C1662c1 c1662c1 = this.f7694j;
        return c1662c1 == null ? m8417g(c1839i1) : m8418h(c1839i1.f7949b, c1662c1, j);
    }

    /* renamed from: n */
    public C1662c1 mo7368n() {
        return this.f7692h;
    }

    /* renamed from: o */
    public C1662c1 mo7369o() {
        return this.f7693i;
    }

    /* renamed from: p */
    public C1732d1 mo7370p(AbstractC2521y1 abstractC2521y1, C1732d1 c1732d1) {
        long j;
        AbstractC2198e0.C2199a c2199a = c1732d1.f7670a;
        boolean m8422q = m8422q(c2199a);
        boolean m8424s = m8424s(abstractC2521y1, c2199a);
        boolean m8423r = m8423r(abstractC2521y1, c2199a, m8422q);
        abstractC2521y1.mo7339h(c1732d1.f7670a.f9413a, this.f7685a);
        if (c2199a.mo8295b()) {
            j = this.f7685a.mo9125b(c2199a.f9414b, c2199a.f9415c);
        } else {
            j = c1732d1.f7673d;
            if (j == -9223372036854775807L || j == Long.MIN_VALUE) {
                j = this.f7685a.mo9134i();
            }
        }
        return new C1732d1(c2199a, c1732d1.f7671b, c1732d1.f7672c, c1732d1.f7673d, j, m8422q, m8424s, m8423r);
    }

    /* renamed from: t */
    public boolean mo7371t(AbstractC2191b0 abstractC2191b0) {
        C1662c1 c1662c1 = this.f7694j;
        return c1662c1 != null && c1662c1.f7354a == abstractC2191b0;
    }

    /* renamed from: x */
    public void mo7373x(long j) {
        C1662c1 c1662c1 = this.f7694j;
        if (c1662c1 != null) {
            c1662c1.mo7144s(j);
        }
    }

    /* renamed from: y */
    public boolean mo7374y(C1662c1 c1662c1) {
        boolean z = false;
        C2427f.m11767f(c1662c1 != null);
        if (c1662c1.equals(this.f7694j)) {
            return false;
        }
        this.f7694j = c1662c1;
        while (c1662c1.mo7136j() != null) {
            c1662c1 = c1662c1.mo7136j();
            if (c1662c1 == this.f7693i) {
                this.f7693i = this.f7692h;
                z = true;
            }
            c1662c1.mo7145t();
            this.f7695k--;
        }
        this.f7694j.mo7147w(null);
        m8426w();
        return z;
    }

    /* renamed from: z */
    public AbstractC2198e0.C2199a mo7375z(AbstractC2521y1 abstractC2521y1, Object obj, long j) {
        return m8412A(abstractC2521y1, obj, j, m8413B(abstractC2521y1, obj), this.f7685a);
    }
}
