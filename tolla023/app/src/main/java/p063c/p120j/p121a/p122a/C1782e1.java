package p063c.p120j.p121a.p122a;

import android.os.Handler;
import android.util.Pair;
import com.google.android.exoplayer2.upstream.AbstractC4584f;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.p123b2.C1652d1;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2452n;
import p063c.p120j.p121a.p122a.p166o2.C2454o;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p184b.p186b.AbstractC2758q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.e1 */
/* loaded from: classes.dex */
public final class C1782e1 {

    /* renamed from: a */
    private final AbstractC2563y1.C2565b f7719a = new AbstractC2563y1.C2565b();

    /* renamed from: b */
    private final AbstractC2563y1.C2566c f7720b = new AbstractC2563y1.C2566c();

    /* renamed from: c */
    private final C1652d1 f7721c;

    /* renamed from: d */
    private final Handler f7722d;

    /* renamed from: e */
    private long f7723e;

    /* renamed from: f */
    private int f7724f;

    /* renamed from: g */
    private boolean f7725g;

    /* renamed from: h */
    private C1704c1 f7726h;

    /* renamed from: i */
    private C1704c1 f7727i;

    /* renamed from: j */
    private C1704c1 f7728j;

    /* renamed from: k */
    private int f7729k;

    /* renamed from: l */
    private Object f7730l;

    /* renamed from: m */
    private long f7731m;

    public C1782e1(C1652d1 c1652d1, Handler handler) {
        this.f7721c = c1652d1;
        this.f7722d = handler;
    }

    /* renamed from: A */
    private static AbstractC2240e0.C2241a m20888A(AbstractC2563y1 abstractC2563y1, Object obj, long j, long j2, AbstractC2563y1.C2565b c2565b) {
        abstractC2563y1.mo17834h(obj, c2565b);
        int m17823e = c2565b.m17823e(j);
        return m17823e == -1 ? new AbstractC2240e0.C2241a(obj, j2, c2565b.m17824d(j)) : new AbstractC2240e0.C2241a(obj, m17823e, c2565b.m17818j(m17823e), j2);
    }

    /* renamed from: B */
    private long m20887B(AbstractC2563y1 abstractC2563y1, Object obj) {
        int mo13136b;
        int i = abstractC2563y1.mo17834h(obj, this.f7719a).f10834c;
        Object obj2 = this.f7730l;
        if (obj2 == null || (mo13136b = abstractC2563y1.mo13136b(obj2)) == -1 || abstractC2563y1.m17835f(mo13136b, this.f7719a).f10834c != i) {
            C1704c1 c1704c1 = this.f7726h;
            while (true) {
                if (c1704c1 == null) {
                    c1704c1 = this.f7726h;
                    while (c1704c1 != null) {
                        int mo13136b2 = abstractC2563y1.mo13136b(c1704c1.f7389b);
                        if (mo13136b2 == -1 || abstractC2563y1.m17835f(mo13136b2, this.f7719a).f10834c != i) {
                            c1704c1 = c1704c1.m21212j();
                        }
                    }
                    long j = this.f7723e;
                    this.f7723e = 1 + j;
                    if (this.f7726h == null) {
                        this.f7730l = obj;
                        this.f7731m = j;
                    }
                    return j;
                } else if (c1704c1.f7389b.equals(obj)) {
                    break;
                } else {
                    c1704c1 = c1704c1.m21212j();
                }
            }
            return c1704c1.f7393f.f7704a.f9450d;
        }
        return this.f7731m;
    }

    /* renamed from: D */
    private boolean m20885D(AbstractC2563y1 abstractC2563y1) {
        C1704c1 c1704c1 = this.f7726h;
        if (c1704c1 == null) {
            return true;
        }
        int mo13136b = abstractC2563y1.mo13136b(c1704c1.f7389b);
        while (true) {
            mo13136b = abstractC2563y1.m17837d(mo13136b, this.f7719a, this.f7720b, this.f7724f, this.f7725g);
            while (c1704c1.m21212j() != null && !c1704c1.f7393f.f7709f) {
                c1704c1 = c1704c1.m21212j();
            }
            C1704c1 m21212j = c1704c1.m21212j();
            if (mo13136b == -1 || m21212j == null || abstractC2563y1.mo13136b(m21212j.f7389b) != mo13136b) {
                break;
            }
            c1704c1 = m21212j;
        }
        boolean m20857y = m20857y(c1704c1);
        c1704c1.f7393f = m20866p(abstractC2563y1, c1704c1.f7393f);
        return !m20857y;
    }

    /* renamed from: c */
    private boolean m20879c(long j, long j2) {
        return j == -9223372036854775807L || j == j2;
    }

    /* renamed from: d */
    private boolean m20878d(C1774d1 c1774d1, C1774d1 c1774d12) {
        return c1774d1.f7705b == c1774d12.f7705b && c1774d1.f7704a.equals(c1774d12.f7704a);
    }

    /* renamed from: g */
    private C1774d1 m20875g(C1881i1 c1881i1) {
        return m20872j(c1881i1.f7983b, c1881i1.f7984c, c1881i1.f7985d, c1881i1.f8000s);
    }

    /* renamed from: h */
    private C1774d1 m20874h(AbstractC2563y1 abstractC2563y1, C1704c1 c1704c1, long j) {
        long j2;
        C1774d1 c1774d1 = c1704c1.f7393f;
        long m21210l = (c1704c1.m21210l() + c1774d1.f7708e) - j;
        if (c1774d1.f7709f) {
            long j3 = 0;
            int m17837d = abstractC2563y1.m17837d(abstractC2563y1.mo13136b(c1774d1.f7704a.f9447a), this.f7719a, this.f7720b, this.f7724f, this.f7725g);
            if (m17837d == -1) {
                return null;
            }
            int i = abstractC2563y1.mo13135g(m17837d, this.f7719a, true).f10834c;
            Object obj = this.f7719a.f10833b;
            long j4 = c1774d1.f7704a.f9450d;
            if (abstractC2563y1.m17830n(i, this.f7720b).f10852o == m17837d) {
                Pair<Object, Long> m17832k = abstractC2563y1.m17832k(this.f7720b, this.f7719a, i, -9223372036854775807L, Math.max(0L, m21210l));
                if (m17832k == null) {
                    return null;
                }
                obj = m17832k.first;
                long longValue = ((Long) m17832k.second).longValue();
                C1704c1 m21212j = c1704c1.m21212j();
                if (m21212j == null || !m21212j.f7389b.equals(obj)) {
                    j4 = this.f7723e;
                    this.f7723e = 1 + j4;
                } else {
                    j4 = m21212j.f7393f.f7704a.f9450d;
                }
                j2 = longValue;
                j3 = -9223372036854775807L;
            } else {
                j2 = 0;
            }
            return m20872j(abstractC2563y1, m20888A(abstractC2563y1, obj, j2, j4, this.f7719a), j3, j2);
        }
        AbstractC2240e0.C2241a c2241a = c1774d1.f7704a;
        abstractC2563y1.mo17834h(c2241a.f9447a, this.f7719a);
        if (!c2241a.m19484b()) {
            int m17823e = this.f7719a.m17823e(c1774d1.f7707d);
            if (m17823e != -1) {
                return m20871k(abstractC2563y1, c2241a.f9447a, m17823e, this.f7719a.m17818j(m17823e), c1774d1.f7708e, c2241a.f9450d);
            }
            Object obj2 = c2241a.f9447a;
            long j5 = c1774d1.f7708e;
            return m20870l(abstractC2563y1, obj2, j5, j5, c2241a.f9450d);
        }
        int i2 = c2241a.f9448b;
        int m17827a = this.f7719a.m17827a(i2);
        if (m17827a == -1) {
            return null;
        }
        int m17817k = this.f7719a.m17817k(i2, c2241a.f9449c);
        if (m17817k < m17827a) {
            return m20871k(abstractC2563y1, c2241a.f9447a, i2, m17817k, c1774d1.f7706c, c2241a.f9450d);
        }
        long j6 = c1774d1.f7706c;
        if (j6 == -9223372036854775807L) {
            AbstractC2563y1.C2566c c2566c = this.f7720b;
            AbstractC2563y1.C2565b c2565b = this.f7719a;
            Pair<Object, Long> m17832k2 = abstractC2563y1.m17832k(c2566c, c2565b, c2565b.f10834c, -9223372036854775807L, Math.max(0L, m21210l));
            if (m17832k2 == null) {
                return null;
            }
            j6 = ((Long) m17832k2.second).longValue();
        }
        return m20870l(abstractC2563y1, c2241a.f9447a, j6, c1774d1.f7706c, c2241a.f9450d);
    }

    /* renamed from: j */
    private C1774d1 m20872j(AbstractC2563y1 abstractC2563y1, AbstractC2240e0.C2241a c2241a, long j, long j2) {
        abstractC2563y1.mo17834h(c2241a.f9447a, this.f7719a);
        boolean m19484b = c2241a.m19484b();
        Object obj = c2241a.f9447a;
        return m19484b ? m20871k(abstractC2563y1, obj, c2241a.f9448b, c2241a.f9449c, j, c2241a.f9450d) : m20870l(abstractC2563y1, obj, j2, j, c2241a.f9450d);
    }

    /* renamed from: k */
    private C1774d1 m20871k(AbstractC2563y1 abstractC2563y1, Object obj, int i, int i2, long j, long j2) {
        AbstractC2240e0.C2241a c2241a = new AbstractC2240e0.C2241a(obj, i, i2, j2);
        long m17826b = abstractC2563y1.mo17834h(c2241a.f9447a, this.f7719a).m17826b(c2241a.f9448b, c2241a.f9449c);
        long m17821g = i2 == this.f7719a.m17818j(i) ? this.f7719a.m17821g() : 0L;
        return new C1774d1(c2241a, (m17826b == -9223372036854775807L || m17821g < m17826b) ? m17821g : Math.max(0L, m17826b - 1), j, -9223372036854775807L, m17826b, false, false, false);
    }

    /* renamed from: l */
    private C1774d1 m20870l(AbstractC2563y1 abstractC2563y1, Object obj, long j, long j2, long j3) {
        long j4 = j;
        abstractC2563y1.mo17834h(obj, this.f7719a);
        int m17824d = this.f7719a.m17824d(j4);
        AbstractC2240e0.C2241a c2241a = new AbstractC2240e0.C2241a(obj, j3, m17824d);
        boolean m20865q = m20865q(c2241a);
        boolean m20863s = m20863s(abstractC2563y1, c2241a);
        boolean m20864r = m20864r(abstractC2563y1, c2241a, m20865q);
        long m17822f = m17824d != -1 ? this.f7719a.m17822f(m17824d) : -9223372036854775807L;
        long j5 = (m17822f == -9223372036854775807L || m17822f == Long.MIN_VALUE) ? this.f7719a.f10835d : m17822f;
        if (j5 != -9223372036854775807L && j4 >= j5) {
            j4 = Math.max(0L, j5 - 1);
        }
        return new C1774d1(c2241a, j4, j2, m17822f, j5, m20865q, m20863s, m20864r);
    }

    /* renamed from: q */
    private boolean m20865q(AbstractC2240e0.C2241a c2241a) {
        return !c2241a.m19484b() && c2241a.f9451e == -1;
    }

    /* renamed from: r */
    private boolean m20864r(AbstractC2563y1 abstractC2563y1, AbstractC2240e0.C2241a c2241a, boolean z) {
        int mo13136b = abstractC2563y1.mo13136b(c2241a.f9447a);
        return !abstractC2563y1.m17830n(abstractC2563y1.m17835f(mo13136b, this.f7719a).f10834c, this.f7720b).f10848k && abstractC2563y1.m17828r(mo13136b, this.f7719a, this.f7720b, this.f7724f, this.f7725g) && z;
    }

    /* renamed from: s */
    private boolean m20863s(AbstractC2563y1 abstractC2563y1, AbstractC2240e0.C2241a c2241a) {
        if (!m20865q(c2241a)) {
            return false;
        }
        return abstractC2563y1.m17830n(abstractC2563y1.mo17834h(c2241a.f9447a, this.f7719a).f10834c, this.f7720b).f10853p == abstractC2563y1.mo13136b(c2241a.f9447a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public /* synthetic */ void m20860v(AbstractC2758q.C2759a c2759a, AbstractC2240e0.C2241a c2241a) {
        this.f7721c.m21273z0(c2759a.m17199e(), c2241a);
    }

    /* renamed from: w */
    private void m20859w() {
        if (this.f7721c != null) {
            final AbstractC2758q.C2759a m17211k = AbstractC2758q.m17211k();
            for (C1704c1 c1704c1 = this.f7726h; c1704c1 != null; c1704c1 = c1704c1.m21212j()) {
                m17211k.m17200d(c1704c1.f7393f.f7704a);
            }
            C1704c1 c1704c12 = this.f7727i;
            final AbstractC2240e0.C2241a c2241a = c1704c12 == null ? null : c1704c12.f7393f.f7704a;
            this.f7722d.post(new Runnable() { // from class: c.j.a.a.z
                @Override // java.lang.Runnable
                public final void run() {
                    C1782e1.this.m20860v(m17211k, c2241a);
                }
            });
        }
    }

    /* renamed from: C */
    public boolean m20886C() {
        C1704c1 c1704c1 = this.f7728j;
        return c1704c1 == null || (!c1704c1.f7393f.f7711h && c1704c1.m21205q() && this.f7728j.f7393f.f7708e != -9223372036854775807L && this.f7729k < 100);
    }

    /* renamed from: E */
    public boolean m20884E(AbstractC2563y1 abstractC2563y1, long j, long j2) {
        C1774d1 c1774d1;
        C1704c1 c1704c1 = this.f7726h;
        C1704c1 c1704c12 = null;
        while (c1704c1 != null) {
            C1774d1 c1774d12 = c1704c1.f7393f;
            if (c1704c12 != null) {
                C1774d1 m20874h = m20874h(abstractC2563y1, c1704c12, j);
                if (m20874h != null && m20878d(c1774d12, m20874h)) {
                    c1774d1 = m20874h;
                }
                return !m20857y(c1704c12);
            }
            c1774d1 = m20866p(abstractC2563y1, c1774d12);
            c1704c1.f7393f = c1774d1.m20898a(c1774d12.f7706c);
            if (!m20879c(c1774d12.f7708e, c1774d1.f7708e)) {
                long j3 = c1774d1.f7708e;
                return !m20857y(c1704c1) && !(c1704c1 == this.f7727i && ((j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j2 > ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : c1704c1.m21196z(j3)) ? 1 : (j2 == ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : c1704c1.m21196z(j3)) ? 0 : -1)) >= 0));
            }
            c1704c12 = c1704c1;
            c1704c1 = c1704c1.m21212j();
        }
        return true;
    }

    /* renamed from: F */
    public boolean m20883F(AbstractC2563y1 abstractC2563y1, int i) {
        this.f7724f = i;
        return m20885D(abstractC2563y1);
    }

    /* renamed from: G */
    public boolean m20882G(AbstractC2563y1 abstractC2563y1, boolean z) {
        this.f7725g = z;
        return m20885D(abstractC2563y1);
    }

    /* renamed from: a */
    public C1704c1 m20881a() {
        C1704c1 c1704c1 = this.f7726h;
        if (c1704c1 == null) {
            return null;
        }
        if (c1704c1 == this.f7727i) {
            this.f7727i = c1704c1.m21212j();
        }
        this.f7726h.m21202t();
        int i = this.f7729k - 1;
        this.f7729k = i;
        if (i == 0) {
            this.f7728j = null;
            C1704c1 c1704c12 = this.f7726h;
            this.f7730l = c1704c12.f7389b;
            this.f7731m = c1704c12.f7393f.f7704a.f9450d;
        }
        this.f7726h = this.f7726h.m21212j();
        m20859w();
        return this.f7726h;
    }

    /* renamed from: b */
    public C1704c1 m20880b() {
        C1704c1 c1704c1 = this.f7727i;
        C2469f.m18566f((c1704c1 == null || c1704c1.m21212j() == null) ? false : true);
        this.f7727i = this.f7727i.m21212j();
        m20859w();
        return this.f7727i;
    }

    /* renamed from: e */
    public void m20877e() {
        if (this.f7729k == 0) {
            return;
        }
        C1704c1 c1704c1 = (C1704c1) C2469f.m18564h(this.f7726h);
        this.f7730l = c1704c1.f7389b;
        this.f7731m = c1704c1.f7393f.f7704a.f9450d;
        while (c1704c1 != null) {
            c1704c1.m21202t();
            c1704c1 = c1704c1.m21212j();
        }
        this.f7726h = null;
        this.f7728j = null;
        this.f7727i = null;
        this.f7729k = 0;
        m20859w();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
        if (r1 != (-9223372036854775807L)) goto L7;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1704c1 m20876f(AbstractC2537s1[] abstractC2537s1Arr, AbstractC2452n abstractC2452n, AbstractC4584f abstractC4584f, C1806g1 c1806g1, C1774d1 c1774d1, C2454o c2454o) {
        long m21210l;
        C1704c1 c1704c1 = this.f7728j;
        if (c1704c1 == null) {
            if (c1774d1.f7704a.m19484b()) {
                m21210l = c1774d1.f7706c;
            }
            m21210l = 0;
        } else {
            m21210l = (c1704c1.m21210l() + this.f7728j.f7393f.f7708e) - c1774d1.f7705b;
        }
        C1704c1 c1704c12 = new C1704c1(abstractC2537s1Arr, m21210l, abstractC2452n, abstractC4584f, c1806g1, c1774d1, c2454o);
        C1704c1 c1704c13 = this.f7728j;
        if (c1704c13 != null) {
            c1704c13.m21199w(c1704c12);
        } else {
            this.f7726h = c1704c12;
            this.f7727i = c1704c12;
        }
        this.f7730l = null;
        this.f7728j = c1704c12;
        this.f7729k++;
        m20859w();
        return c1704c12;
    }

    /* renamed from: i */
    public C1704c1 m20873i() {
        return this.f7728j;
    }

    /* renamed from: m */
    public C1774d1 m20869m(long j, C1881i1 c1881i1) {
        C1704c1 c1704c1 = this.f7728j;
        return c1704c1 == null ? m20875g(c1881i1) : m20874h(c1881i1.f7983b, c1704c1, j);
    }

    /* renamed from: n */
    public C1704c1 m20868n() {
        return this.f7726h;
    }

    /* renamed from: o */
    public C1704c1 m20867o() {
        return this.f7727i;
    }

    /* renamed from: p */
    public C1774d1 m20866p(AbstractC2563y1 abstractC2563y1, C1774d1 c1774d1) {
        long j;
        AbstractC2240e0.C2241a c2241a = c1774d1.f7704a;
        boolean m20865q = m20865q(c2241a);
        boolean m20863s = m20863s(abstractC2563y1, c2241a);
        boolean m20864r = m20864r(abstractC2563y1, c2241a, m20865q);
        abstractC2563y1.mo17834h(c1774d1.f7704a.f9447a, this.f7719a);
        if (c2241a.m19484b()) {
            j = this.f7719a.m17826b(c2241a.f9448b, c2241a.f9449c);
        } else {
            j = c1774d1.f7707d;
            if (j == -9223372036854775807L || j == Long.MIN_VALUE) {
                j = this.f7719a.m17819i();
            }
        }
        return new C1774d1(c2241a, c1774d1.f7705b, c1774d1.f7706c, c1774d1.f7707d, j, m20865q, m20863s, m20864r);
    }

    /* renamed from: t */
    public boolean m20862t(AbstractC2233b0 abstractC2233b0) {
        C1704c1 c1704c1 = this.f7728j;
        return c1704c1 != null && c1704c1.f7388a == abstractC2233b0;
    }

    /* renamed from: x */
    public void m20858x(long j) {
        C1704c1 c1704c1 = this.f7728j;
        if (c1704c1 != null) {
            c1704c1.m21203s(j);
        }
    }

    /* renamed from: y */
    public boolean m20857y(C1704c1 c1704c1) {
        boolean z = false;
        C2469f.m18566f(c1704c1 != null);
        if (c1704c1.equals(this.f7728j)) {
            return false;
        }
        this.f7728j = c1704c1;
        while (c1704c1.m21212j() != null) {
            c1704c1 = c1704c1.m21212j();
            if (c1704c1 == this.f7727i) {
                this.f7727i = this.f7726h;
                z = true;
            }
            c1704c1.m21202t();
            this.f7729k--;
        }
        this.f7728j.m21199w(null);
        m20859w();
        return z;
    }

    /* renamed from: z */
    public AbstractC2240e0.C2241a m20856z(AbstractC2563y1 abstractC2563y1, Object obj, long j) {
        return m20888A(abstractC2563y1, obj, j, m20887B(abstractC2563y1, obj), this.f7719a);
    }
}
