package p063c.p118i.p119a.p120a;

import com.google.android.exoplayer2.upstream.AbstractC4489f;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0;
import p063c.p118i.p119a.p120a.p151m2.C2229n;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p151m2.C2249t;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2399h;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2410n;
import p063c.p118i.p119a.p120a.p164o2.C2412o;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.c1 */
/* loaded from: classes.dex */
final class C1662c1 {

    /* renamed from: a */
    public final AbstractC2191b0 f7354a;

    /* renamed from: b */
    public final Object f7355b;

    /* renamed from: c */
    public final AbstractC2231n0[] f7356c;

    /* renamed from: d */
    public boolean f7357d;

    /* renamed from: e */
    public boolean f7358e;

    /* renamed from: f */
    public C1732d1 f7359f;

    /* renamed from: g */
    public boolean f7360g;

    /* renamed from: h */
    private final boolean[] f7361h;

    /* renamed from: i */
    private final AbstractC2495s1[] f7362i;

    /* renamed from: j */
    private final AbstractC2410n f7363j;

    /* renamed from: k */
    private final C1764g1 f7364k;

    /* renamed from: l */
    private C1662c1 f7365l;

    /* renamed from: m */
    private C2247s0 f7366m = C2247s0.f9633a;

    /* renamed from: n */
    private C2412o f7367n;

    /* renamed from: o */
    private long f7368o;

    public C1662c1(AbstractC2495s1[] abstractC2495s1Arr, long j, AbstractC2410n abstractC2410n, AbstractC4489f abstractC4489f, C1764g1 c1764g1, C1732d1 c1732d1, C2412o c2412o) {
        this.f7362i = abstractC2495s1Arr;
        this.f7368o = j;
        this.f7363j = abstractC2410n;
        this.f7364k = c1764g1;
        AbstractC2198e0.C2199a c2199a = c1732d1.f7670a;
        this.f7355b = c2199a.f9413a;
        this.f7359f = c1732d1;
        this.f7367n = c2412o;
        this.f7356c = new AbstractC2231n0[abstractC2495s1Arr.length];
        this.f7361h = new boolean[abstractC2495s1Arr.length];
        this.f7354a = m7967e(c2199a, c1764g1, abstractC4489f, c1732d1.f7671b, c1732d1.f7673d);
    }

    /* renamed from: c */
    private void m7966c(AbstractC2231n0[] abstractC2231n0Arr) {
        int i = 0;
        while (true) {
            AbstractC2495s1[] abstractC2495s1Arr = this.f7362i;
            if (i < abstractC2495s1Arr.length) {
                if (abstractC2495s1Arr[i].getTrackType() == 7 && this.f7367n.mo8828c(i)) {
                    abstractC2231n0Arr[i] = new C2249t();
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: e */
    private static AbstractC2191b0 m7967e(AbstractC2198e0.C2199a c2199a, C1764g1 c1764g1, AbstractC4489f abstractC4489f, long j, long j2) {
        AbstractC2191b0 mo7442g = c1764g1.mo7442g(c2199a, abstractC4489f, j);
        return (j2 == -9223372036854775807L || j2 == Long.MIN_VALUE) ? mo7442g : new C2229n(mo7442g, true, 0L, j2);
    }

    /* renamed from: f */
    private void m7968f() {
        if (!m7971r()) {
            return;
        }
        int i = 0;
        while (true) {
            C2412o c2412o = this.f7367n;
            if (i >= c2412o.f10374a) {
                return;
            }
            boolean mo8828c = c2412o.mo8828c(i);
            AbstractC2399h abstractC2399h = this.f7367n.f10376c[i];
            if (mo8828c && abstractC2399h != null) {
                abstractC2399h.mo8730e();
            }
            i++;
        }
    }

    /* renamed from: g */
    private void m7969g(AbstractC2231n0[] abstractC2231n0Arr) {
        int i = 0;
        while (true) {
            AbstractC2495s1[] abstractC2495s1Arr = this.f7362i;
            if (i < abstractC2495s1Arr.length) {
                if (abstractC2495s1Arr[i].getTrackType() == 7) {
                    abstractC2231n0Arr[i] = null;
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: h */
    private void m7970h() {
        if (!m7971r()) {
            return;
        }
        int i = 0;
        while (true) {
            C2412o c2412o = this.f7367n;
            if (i >= c2412o.f10374a) {
                return;
            }
            boolean mo8828c = c2412o.mo8828c(i);
            AbstractC2399h abstractC2399h = this.f7367n.f10376c[i];
            if (mo8828c && abstractC2399h != null) {
                abstractC2399h.mo8731h();
            }
            i++;
        }
    }

    /* renamed from: r */
    private boolean m7971r() {
        return this.f7365l == null;
    }

    /* renamed from: u */
    private static void m7972u(long j, C1764g1 c1764g1, AbstractC2191b0 abstractC2191b0) {
        try {
            if (j == -9223372036854775807L || j == Long.MIN_VALUE) {
                c1764g1.mo7450z(abstractC2191b0);
            } else {
                c1764g1.mo7450z(((C2229n) abstractC2191b0).f9584a);
            }
        } catch (RuntimeException e) {
            C2467u.m12050d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    /* renamed from: a */
    public long mo7132a(C2412o c2412o, long j, boolean z) {
        return mo7133b(c2412o, j, z, new boolean[this.f7362i.length]);
    }

    /* renamed from: b */
    public long mo7133b(C2412o c2412o, long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= c2412o.f10374a) {
                break;
            }
            boolean[] zArr2 = this.f7361h;
            if (z || !c2412o.mo8827b(this.f7367n, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        m7969g(this.f7356c);
        m7968f();
        this.f7367n = c2412o;
        m7970h();
        long mo8289r = this.f7354a.mo8289r(c2412o.f10376c, this.f7361h, this.f7356c, zArr, j);
        m7966c(this.f7356c);
        this.f7358e = false;
        int i2 = 0;
        while (true) {
            AbstractC2231n0[] abstractC2231n0Arr = this.f7356c;
            if (i2 < abstractC2231n0Arr.length) {
                if (abstractC2231n0Arr[i2] != null) {
                    C2427f.m11767f(c2412o.mo8828c(i2));
                    if (this.f7362i[i2].getTrackType() != 7) {
                        this.f7358e = true;
                    }
                } else {
                    C2427f.m11767f(c2412o.f10376c[i2] == null);
                }
                i2++;
            } else {
                return mo8289r;
            }
        }
    }

    /* renamed from: d */
    public void mo7134d(long j) {
        C2427f.m11767f(m7971r());
        this.f7354a.mo8280c(mo7149y(j));
    }

    /* renamed from: i */
    public long mo7135i() {
        if (!this.f7357d) {
            return this.f7359f.f7671b;
        }
        long mo8283g = this.f7358e ? this.f7354a.mo8283g() : Long.MIN_VALUE;
        return mo8283g == Long.MIN_VALUE ? this.f7359f.f7674e : mo8283g;
    }

    /* renamed from: j */
    public C1662c1 mo7136j() {
        return this.f7365l;
    }

    /* renamed from: k */
    public long mo7137k() {
        if (!this.f7357d) {
            return 0L;
        }
        return this.f7354a.mo8279b();
    }

    /* renamed from: l */
    public long mo7138l() {
        return this.f7368o;
    }

    /* renamed from: m */
    public long mo7139m() {
        return this.f7359f.f7671b + this.f7368o;
    }

    /* renamed from: n */
    public C2247s0 mo7140n() {
        return this.f7366m;
    }

    /* renamed from: o */
    public C2412o mo7141o() {
        return this.f7367n;
    }

    /* renamed from: p */
    public void mo7142p(float f, AbstractC2521y1 abstractC2521y1) {
        this.f7357d = true;
        this.f7366m = this.f7354a.mo8290s();
        C2412o mo7146v = mo7146v(f, abstractC2521y1);
        C1732d1 c1732d1 = this.f7359f;
        long j = c1732d1.f7671b;
        long j2 = c1732d1.f7674e;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        long mo7132a = mo7132a(mo7146v, j, false);
        long j3 = this.f7368o;
        C1732d1 c1732d12 = this.f7359f;
        this.f7368o = j3 + (c1732d12.f7671b - mo7132a);
        this.f7359f = c1732d12.mo7349b(mo7132a);
    }

    /* renamed from: q */
    public boolean mo7143q() {
        return this.f7357d && (!this.f7358e || this.f7354a.mo8283g() == Long.MIN_VALUE);
    }

    /* renamed from: s */
    public void mo7144s(long j) {
        C2427f.m11767f(m7971r());
        if (this.f7357d) {
            this.f7354a.mo8284h(mo7149y(j));
        }
    }

    /* renamed from: t */
    public void mo7145t() {
        m7968f();
        m7972u(this.f7359f.f7673d, this.f7364k, this.f7354a);
    }

    /* renamed from: v */
    public C2412o mo7146v(float f, AbstractC2521y1 abstractC2521y1) {
        AbstractC2399h[] abstractC2399hArr;
        C2412o mo8806e = this.f7363j.mo8806e(this.f7362i, mo7140n(), this.f7359f.f7670a, abstractC2521y1);
        for (AbstractC2399h abstractC2399h : mo8806e.f10376c) {
            if (abstractC2399h != null) {
                abstractC2399h.mo8735p(f);
            }
        }
        return mo8806e;
    }

    /* renamed from: w */
    public void mo7147w(C1662c1 c1662c1) {
        if (c1662c1 == this.f7365l) {
            return;
        }
        m7968f();
        this.f7365l = c1662c1;
        m7970h();
    }

    /* renamed from: x */
    public void mo7148x(long j) {
        this.f7368o = j;
    }

    /* renamed from: y */
    public long mo7149y(long j) {
        return j - mo7138l();
    }

    /* renamed from: z */
    public long mo7150z(long j) {
        return j + mo7138l();
    }
}
