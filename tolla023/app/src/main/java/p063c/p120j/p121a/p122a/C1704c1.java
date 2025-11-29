package p063c.p120j.p121a.p122a;

import com.google.android.exoplayer2.upstream.AbstractC4584f;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0;
import p063c.p120j.p121a.p122a.p153m2.C2271n;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p153m2.C2291t;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2441h;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2452n;
import p063c.p120j.p121a.p122a.p166o2.C2454o;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.c1 */
/* loaded from: classes.dex */
final class C1704c1 {

    /* renamed from: a */
    public final AbstractC2233b0 f7388a;

    /* renamed from: b */
    public final Object f7389b;

    /* renamed from: c */
    public final AbstractC2273n0[] f7390c;

    /* renamed from: d */
    public boolean f7391d;

    /* renamed from: e */
    public boolean f7392e;

    /* renamed from: f */
    public C1774d1 f7393f;

    /* renamed from: g */
    public boolean f7394g;

    /* renamed from: h */
    private final boolean[] f7395h;

    /* renamed from: i */
    private final AbstractC2537s1[] f7396i;

    /* renamed from: j */
    private final AbstractC2452n f7397j;

    /* renamed from: k */
    private final C1806g1 f7398k;

    /* renamed from: l */
    private C1704c1 f7399l;

    /* renamed from: m */
    private C2289s0 f7400m = C2289s0.f9667a;

    /* renamed from: n */
    private C2454o f7401n;

    /* renamed from: o */
    private long f7402o;

    public C1704c1(AbstractC2537s1[] abstractC2537s1Arr, long j, AbstractC2452n abstractC2452n, AbstractC4584f abstractC4584f, C1806g1 c1806g1, C1774d1 c1774d1, C2454o c2454o) {
        this.f7396i = abstractC2537s1Arr;
        this.f7402o = j;
        this.f7397j = abstractC2452n;
        this.f7398k = c1806g1;
        AbstractC2240e0.C2241a c2241a = c1774d1.f7704a;
        this.f7389b = c2241a.f9447a;
        this.f7393f = c1774d1;
        this.f7401n = c2454o;
        this.f7390c = new AbstractC2273n0[abstractC2537s1Arr.length];
        this.f7395h = new boolean[abstractC2537s1Arr.length];
        this.f7388a = m21217e(c2241a, c1806g1, abstractC4584f, c1774d1.f7705b, c1774d1.f7707d);
    }

    /* renamed from: c */
    private void m21219c(AbstractC2273n0[] abstractC2273n0Arr) {
        int i = 0;
        while (true) {
            AbstractC2537s1[] abstractC2537s1Arr = this.f7396i;
            if (i < abstractC2537s1Arr.length) {
                if (abstractC2537s1Arr[i].getTrackType() == 7 && this.f7401n.m18658c(i)) {
                    abstractC2273n0Arr[i] = new C2291t();
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: e */
    private static AbstractC2233b0 m21217e(AbstractC2240e0.C2241a c2241a, C1806g1 c1806g1, AbstractC4584f abstractC4584f, long j, long j2) {
        AbstractC2233b0 m20783g = c1806g1.m20783g(c2241a, abstractC4584f, j);
        return (j2 == -9223372036854775807L || j2 == Long.MIN_VALUE) ? m20783g : new C2271n(m20783g, true, 0L, j2);
    }

    /* renamed from: f */
    private void m21216f() {
        if (!m21204r()) {
            return;
        }
        int i = 0;
        while (true) {
            C2454o c2454o = this.f7401n;
            if (i >= c2454o.f10408a) {
                return;
            }
            boolean m18658c = c2454o.m18658c(i);
            AbstractC2441h abstractC2441h = this.f7401n.f10410c[i];
            if (m18658c && abstractC2441h != null) {
                abstractC2441h.mo18698e();
            }
            i++;
        }
    }

    /* renamed from: g */
    private void m21215g(AbstractC2273n0[] abstractC2273n0Arr) {
        int i = 0;
        while (true) {
            AbstractC2537s1[] abstractC2537s1Arr = this.f7396i;
            if (i < abstractC2537s1Arr.length) {
                if (abstractC2537s1Arr[i].getTrackType() == 7) {
                    abstractC2273n0Arr[i] = null;
                }
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: h */
    private void m21214h() {
        if (!m21204r()) {
            return;
        }
        int i = 0;
        while (true) {
            C2454o c2454o = this.f7401n;
            if (i >= c2454o.f10408a) {
                return;
            }
            boolean m18658c = c2454o.m18658c(i);
            AbstractC2441h abstractC2441h = this.f7401n.f10410c[i];
            if (m18658c && abstractC2441h != null) {
                abstractC2441h.mo18696h();
            }
            i++;
        }
    }

    /* renamed from: r */
    private boolean m21204r() {
        return this.f7399l == null;
    }

    /* renamed from: u */
    private static void m21201u(long j, C1806g1 c1806g1, AbstractC2233b0 abstractC2233b0) {
        try {
            if (j == -9223372036854775807L || j == Long.MIN_VALUE) {
                c1806g1.m20764z(abstractC2233b0);
            } else {
                c1806g1.m20764z(((C2271n) abstractC2233b0).f9618a);
            }
        } catch (RuntimeException e) {
            C2509u.m18307d("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    /* renamed from: a */
    public long m21221a(C2454o c2454o, long j, boolean z) {
        return m21220b(c2454o, j, z, new boolean[this.f7396i.length]);
    }

    /* renamed from: b */
    public long m21220b(C2454o c2454o, long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= c2454o.f10408a) {
                break;
            }
            boolean[] zArr2 = this.f7395h;
            if (z || !c2454o.m18659b(this.f7401n, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        m21215g(this.f7390c);
        m21216f();
        this.f7401n = c2454o;
        m21214h();
        long mo12620r = this.f7388a.mo12620r(c2454o.f10410c, this.f7395h, this.f7390c, zArr, j);
        m21219c(this.f7390c);
        this.f7392e = false;
        int i2 = 0;
        while (true) {
            AbstractC2273n0[] abstractC2273n0Arr = this.f7390c;
            if (i2 < abstractC2273n0Arr.length) {
                if (abstractC2273n0Arr[i2] != null) {
                    C2469f.m18566f(c2454o.m18658c(i2));
                    if (this.f7396i[i2].getTrackType() != 7) {
                        this.f7392e = true;
                    }
                } else {
                    C2469f.m18566f(c2454o.f10410c[i2] == null);
                }
                i2++;
            } else {
                return mo12620r;
            }
        }
    }

    /* renamed from: d */
    public void m21218d(long j) {
        C2469f.m18566f(m21204r());
        this.f7388a.mo12633c(m21197y(j));
    }

    /* renamed from: i */
    public long m21213i() {
        if (!this.f7391d) {
            return this.f7393f.f7705b;
        }
        long mo12629g = this.f7392e ? this.f7388a.mo12629g() : Long.MIN_VALUE;
        return mo12629g == Long.MIN_VALUE ? this.f7393f.f7708e : mo12629g;
    }

    /* renamed from: j */
    public C1704c1 m21212j() {
        return this.f7399l;
    }

    /* renamed from: k */
    public long m21211k() {
        if (!this.f7391d) {
            return 0L;
        }
        return this.f7388a.mo12634b();
    }

    /* renamed from: l */
    public long m21210l() {
        return this.f7402o;
    }

    /* renamed from: m */
    public long m21209m() {
        return this.f7393f.f7705b + this.f7402o;
    }

    /* renamed from: n */
    public C2289s0 m21208n() {
        return this.f7400m;
    }

    /* renamed from: o */
    public C2454o m21207o() {
        return this.f7401n;
    }

    /* renamed from: p */
    public void m21206p(float f, AbstractC2563y1 abstractC2563y1) {
        this.f7391d = true;
        this.f7400m = this.f7388a.mo12619s();
        C2454o m21200v = m21200v(f, abstractC2563y1);
        C1774d1 c1774d1 = this.f7393f;
        long j = c1774d1.f7705b;
        long j2 = c1774d1.f7708e;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        long m21221a = m21221a(m21200v, j, false);
        long j3 = this.f7402o;
        C1774d1 c1774d12 = this.f7393f;
        this.f7402o = j3 + (c1774d12.f7705b - m21221a);
        this.f7393f = c1774d12.m20897b(m21221a);
    }

    /* renamed from: q */
    public boolean m21205q() {
        return this.f7391d && (!this.f7392e || this.f7388a.mo12629g() == Long.MIN_VALUE);
    }

    /* renamed from: s */
    public void m21203s(long j) {
        C2469f.m18566f(m21204r());
        if (this.f7391d) {
            this.f7388a.mo12628h(m21197y(j));
        }
    }

    /* renamed from: t */
    public void m21202t() {
        m21216f();
        m21201u(this.f7393f.f7707d, this.f7398k, this.f7388a);
    }

    /* renamed from: v */
    public C2454o m21200v(float f, AbstractC2563y1 abstractC2563y1) {
        AbstractC2441h[] abstractC2441hArr;
        C2454o mo18661e = this.f7397j.mo18661e(this.f7396i, m21208n(), this.f7393f.f7704a, abstractC2563y1);
        for (AbstractC2441h abstractC2441h : mo18661e.f10410c) {
            if (abstractC2441h != null) {
                abstractC2441h.mo18692p(f);
            }
        }
        return mo18661e;
    }

    /* renamed from: w */
    public void m21199w(C1704c1 c1704c1) {
        if (c1704c1 == this.f7399l) {
            return;
        }
        m21216f();
        this.f7399l = c1704c1;
        m21214h();
    }

    /* renamed from: x */
    public void m21198x(long j) {
        this.f7402o = j;
    }

    /* renamed from: y */
    public long m21197y(long j) {
        return j - m21210l();
    }

    /* renamed from: z */
    public long m21196z(long j) {
        return j + m21210l();
    }
}
