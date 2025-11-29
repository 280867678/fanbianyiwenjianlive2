package p063c.p118i.p119a.p120a;

import com.google.android.exoplayer2.upstream.AbstractC4511f;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0;
import p063c.p118i.p119a.p120a.p151m2.C2247n;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p151m2.C2267t;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2417h;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2428n;
import p063c.p118i.p119a.p120a.p164o2.C2430o;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.c1 */
/* loaded from: classes.dex */
final class C1680c1 {

    /* renamed from: a */
    public final AbstractC2209b0 f7360a;

    /* renamed from: b */
    public final Object f7361b;

    /* renamed from: c */
    public final AbstractC2249n0[] f7362c;

    /* renamed from: d */
    public boolean f7363d;

    /* renamed from: e */
    public boolean f7364e;

    /* renamed from: f */
    public C1750d1 f7365f;

    /* renamed from: g */
    public boolean f7366g;

    /* renamed from: h */
    private final boolean[] f7367h;

    /* renamed from: i */
    private final AbstractC2513s1[] f7368i;

    /* renamed from: j */
    private final AbstractC2428n f7369j;

    /* renamed from: k */
    private final C1782g1 f7370k;

    /* renamed from: l */
    private C1680c1 f7371l;

    /* renamed from: m */
    private C2265s0 f7372m = C2265s0.f9639a;

    /* renamed from: n */
    private C2430o f7373n;

    /* renamed from: o */
    private long f7374o;

    public C1680c1(AbstractC2513s1[] abstractC2513s1Arr, long j, AbstractC2428n abstractC2428n, AbstractC4511f abstractC4511f, C1782g1 c1782g1, C1750d1 c1750d1, C2430o c2430o) {
        this.f7368i = abstractC2513s1Arr;
        this.f7374o = j;
        this.f7369j = abstractC2428n;
        this.f7370k = c1782g1;
        AbstractC2216e0.C2217a c2217a = c1750d1.f7676a;
        this.f7361b = c2217a.f9419a;
        this.f7365f = c1750d1;
        this.f7373n = c2430o;
        this.f7362c = new AbstractC2249n0[abstractC2513s1Arr.length];
        this.f7367h = new boolean[abstractC2513s1Arr.length];
        this.f7360a = m20210e(c2217a, c1782g1, abstractC4511f, c1750d1.f7677b, c1750d1.f7679d);
    }

    /* renamed from: c */
    private void m20212c(AbstractC2249n0[] abstractC2249n0Arr) {
        int i = 0;
        while (true) {
            AbstractC2513s1[] abstractC2513s1Arr = this.f7368i;
            if (i < abstractC2513s1Arr.length) {
                if (abstractC2513s1Arr[i].getTrackType() == 7 && this.f7373n.m17651c(i)) {
                    abstractC2249n0Arr[i] = new C2267t();
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: e */
    private static AbstractC2209b0 m20210e(AbstractC2216e0.C2217a c2217a, C1782g1 c1782g1, AbstractC4511f abstractC4511f, long j, long j2) {
        AbstractC2209b0 m19776g = c1782g1.m19776g(c2217a, abstractC4511f, j);
        return (j2 == -9223372036854775807L || j2 == Long.MIN_VALUE) ? m19776g : new C2247n(m19776g, true, 0L, j2);
    }

    /* renamed from: f */
    private void m20209f() {
        if (!m20197r()) {
            return;
        }
        int i = 0;
        while (true) {
            C2430o c2430o = this.f7373n;
            if (i >= c2430o.f10380a) {
                return;
            }
            boolean m17651c = c2430o.m17651c(i);
            AbstractC2417h abstractC2417h = this.f7373n.f10382c[i];
            if (m17651c && abstractC2417h != null) {
                abstractC2417h.mo17691e();
            }
            i++;
        }
    }

    /* renamed from: g */
    private void m20208g(AbstractC2249n0[] abstractC2249n0Arr) {
        int i = 0;
        while (true) {
            AbstractC2513s1[] abstractC2513s1Arr = this.f7368i;
            if (i < abstractC2513s1Arr.length) {
                if (abstractC2513s1Arr[i].getTrackType() == 7) {
                    abstractC2249n0Arr[i] = null;
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: h */
    private void m20207h() {
        if (!m20197r()) {
            return;
        }
        int i = 0;
        while (true) {
            C2430o c2430o = this.f7373n;
            if (i >= c2430o.f10380a) {
                return;
            }
            boolean m17651c = c2430o.m17651c(i);
            AbstractC2417h abstractC2417h = this.f7373n.f10382c[i];
            if (m17651c && abstractC2417h != null) {
                abstractC2417h.mo17689h();
            }
            i++;
        }
    }

    /* renamed from: r */
    private boolean m20197r() {
        return this.f7371l == null;
    }

    /* renamed from: u */
    private static void m20194u(long j, C1782g1 c1782g1, AbstractC2209b0 abstractC2209b0) {
        try {
            if (j == -9223372036854775807L || j == Long.MIN_VALUE) {
                c1782g1.m19757z(abstractC2209b0);
            } else {
                c1782g1.m19757z(((C2247n) abstractC2209b0).f9590a);
            }
        } catch (RuntimeException e) {
            C2485u.m17300d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    /* renamed from: a */
    public long m20214a(C2430o c2430o, long j, boolean z) {
        return m20213b(c2430o, j, z, new boolean[this.f7368i.length]);
    }

    /* renamed from: b */
    public long m20213b(C2430o c2430o, long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= c2430o.f10380a) {
                break;
            }
            boolean[] zArr2 = this.f7367h;
            if (z || !c2430o.m17652b(this.f7373n, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        m20208g(this.f7362c);
        m20209f();
        this.f7373n = c2430o;
        m20207h();
        long mo11710r = this.f7360a.mo11710r(c2430o.f10382c, this.f7367h, this.f7362c, zArr, j);
        m20212c(this.f7362c);
        this.f7364e = false;
        int i2 = 0;
        while (true) {
            AbstractC2249n0[] abstractC2249n0Arr = this.f7362c;
            if (i2 < abstractC2249n0Arr.length) {
                if (abstractC2249n0Arr[i2] != null) {
                    C2445f.m17559f(c2430o.m17651c(i2));
                    if (this.f7368i[i2].getTrackType() != 7) {
                        this.f7364e = true;
                    }
                } else {
                    C2445f.m17559f(c2430o.f10382c[i2] == null);
                }
                i2++;
            } else {
                return mo11710r;
            }
        }
    }

    /* renamed from: d */
    public void m20211d(long j) {
        C2445f.m17559f(m20197r());
        this.f7360a.mo11723c(m20190y(j));
    }

    /* renamed from: i */
    public long m20206i() {
        if (!this.f7363d) {
            return this.f7365f.f7677b;
        }
        long mo11719g = this.f7364e ? this.f7360a.mo11719g() : Long.MIN_VALUE;
        return mo11719g == Long.MIN_VALUE ? this.f7365f.f7680e : mo11719g;
    }

    /* renamed from: j */
    public C1680c1 m20205j() {
        return this.f7371l;
    }

    /* renamed from: k */
    public long m20204k() {
        if (!this.f7363d) {
            return 0L;
        }
        return this.f7360a.mo11724b();
    }

    /* renamed from: l */
    public long m20203l() {
        return this.f7374o;
    }

    /* renamed from: m */
    public long m20202m() {
        return this.f7365f.f7677b + this.f7374o;
    }

    /* renamed from: n */
    public C2265s0 m20201n() {
        return this.f7372m;
    }

    /* renamed from: o */
    public C2430o m20200o() {
        return this.f7373n;
    }

    /* renamed from: p */
    public void m20199p(float f, AbstractC2539y1 abstractC2539y1) {
        this.f7363d = true;
        this.f7372m = this.f7360a.mo11709s();
        C2430o m20193v = m20193v(f, abstractC2539y1);
        C1750d1 c1750d1 = this.f7365f;
        long j = c1750d1.f7677b;
        long j2 = c1750d1.f7680e;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        long m20214a = m20214a(m20193v, j, false);
        long j3 = this.f7374o;
        C1750d1 c1750d12 = this.f7365f;
        this.f7374o = j3 + (c1750d12.f7677b - m20214a);
        this.f7365f = c1750d12.m19890b(m20214a);
    }

    /* renamed from: q */
    public boolean m20198q() {
        return this.f7363d && (!this.f7364e || this.f7360a.mo11719g() == Long.MIN_VALUE);
    }

    /* renamed from: s */
    public void m20196s(long j) {
        C2445f.m17559f(m20197r());
        if (this.f7363d) {
            this.f7360a.mo11718h(m20190y(j));
        }
    }

    /* renamed from: t */
    public void m20195t() {
        m20209f();
        m20194u(this.f7365f.f7679d, this.f7370k, this.f7360a);
    }

    /* renamed from: v */
    public C2430o m20193v(float f, AbstractC2539y1 abstractC2539y1) {
        AbstractC2417h[] abstractC2417hArr;
        C2430o mo17654e = this.f7369j.mo17654e(this.f7368i, m20201n(), this.f7365f.f7676a, abstractC2539y1);
        for (AbstractC2417h abstractC2417h : mo17654e.f10382c) {
            if (abstractC2417h != null) {
                abstractC2417h.mo17685p(f);
            }
        }
        return mo17654e;
    }

    /* renamed from: w */
    public void m20192w(C1680c1 c1680c1) {
        if (c1680c1 == this.f7371l) {
            return;
        }
        m20209f();
        this.f7371l = c1680c1;
        m20207h();
    }

    /* renamed from: x */
    public void m20191x(long j) {
        this.f7374o = j;
    }

    /* renamed from: y */
    public long m20190y(long j) {
        return j - m20203l();
    }

    /* renamed from: z */
    public long m20189z(long j) {
        return j + m20203l();
    }
}
