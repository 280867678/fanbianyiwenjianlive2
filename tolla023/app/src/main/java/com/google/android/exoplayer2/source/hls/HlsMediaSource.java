package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.source.hls.p325v.AbstractC4433j;
import com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k;
import com.google.android.exoplayer2.source.hls.p325v.C4415c;
import com.google.android.exoplayer2.source.hls.p325v.C4416d;
import com.google.android.exoplayer2.source.hls.p325v.C4418e;
import com.google.android.exoplayer2.source.hls.p325v.C4419f;
import com.google.android.exoplayer2.source.hls.p325v.C4422g;
import com.google.android.exoplayer2.upstream.AbstractC4582e0;
import com.google.android.exoplayer2.upstream.AbstractC4584f;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4667y;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2539t0;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1871y;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1873z;
import p063c.p120j.p121a.p122a.p128g2.C1859s;
import p063c.p120j.p121a.p122a.p152l2.C2221c;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2250h0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2260k;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2283q;
import p063c.p120j.p121a.p122a.p153m2.C2284q0;
import p063c.p120j.p121a.p122a.p153m2.C2285r;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* loaded from: classes.dex */
public final class HlsMediaSource extends AbstractC2260k implements AbstractC4434k.AbstractC4439e {

    /* renamed from: g */
    private final AbstractC4395k f16314g;

    /* renamed from: h */
    private final C1627a1.C1634g f16315h;

    /* renamed from: i */
    private final AbstractC4394j f16316i;

    /* renamed from: j */
    private final AbstractC2283q f16317j;

    /* renamed from: k */
    private final AbstractC1871y f16318k;

    /* renamed from: l */
    private final AbstractC4582e0 f16319l;

    /* renamed from: m */
    private final boolean f16320m;

    /* renamed from: n */
    private final int f16321n;

    /* renamed from: o */
    private final boolean f16322o;

    /* renamed from: p */
    private final AbstractC4434k f16323p;

    /* renamed from: q */
    private final long f16324q;

    /* renamed from: r */
    private final C1627a1 f16325r;

    /* renamed from: s */
    private C1627a1.C1633f f16326s;

    /* renamed from: t */
    private AbstractC4612l0 f16327t;

    /* loaded from: classes.dex */
    public static final class Factory implements AbstractC2250h0 {

        /* renamed from: a */
        private final AbstractC4394j f16328a;

        /* renamed from: b */
        private AbstractC4395k f16329b;

        /* renamed from: c */
        private AbstractC4433j f16330c;

        /* renamed from: d */
        private AbstractC4434k.AbstractC4435a f16331d;

        /* renamed from: e */
        private AbstractC2283q f16332e;

        /* renamed from: f */
        private AbstractC1873z f16333f;

        /* renamed from: g */
        private AbstractC4582e0 f16334g;

        /* renamed from: h */
        private boolean f16335h;

        /* renamed from: i */
        private int f16336i;

        /* renamed from: j */
        private boolean f16337j;

        /* renamed from: k */
        private List<C2221c> f16338k;

        /* renamed from: l */
        private Object f16339l;

        /* renamed from: m */
        private long f16340m;

        public Factory(AbstractC4394j abstractC4394j) {
            this.f16328a = (AbstractC4394j) C2469f.m18567e(abstractC4394j);
            this.f16333f = new C1859s();
            this.f16330c = new C4415c();
            this.f16331d = C4416d.f16525a;
            this.f16329b = AbstractC4395k.f16388a;
            this.f16334g = new C4667y();
            this.f16332e = new C2285r();
            this.f16336i = 1;
            this.f16338k = Collections.emptyList();
            this.f16340m = -9223372036854775807L;
        }

        public Factory(AbstractC4649o.AbstractC4650a abstractC4650a) {
            this(new C4384f(abstractC4650a));
        }

        /* renamed from: a */
        public HlsMediaSource m12926a(C1627a1 c1627a1) {
            C1627a1.C1630c m21358a;
            C1627a1.C1630c m21351f;
            C1627a1 c1627a12 = c1627a1;
            C2469f.m18567e(c1627a12.f7166b);
            AbstractC4433j abstractC4433j = this.f16330c;
            List<C2221c> list = c1627a12.f7166b.f7223e.isEmpty() ? this.f16338k : c1627a12.f7166b.f7223e;
            if (!list.isEmpty()) {
                abstractC4433j = new C4418e(abstractC4433j, list);
            }
            C1627a1.C1634g c1634g = c1627a12.f7166b;
            boolean z = true;
            boolean z2 = c1634g.f7226h == null && this.f16339l != null;
            if (!c1634g.f7223e.isEmpty() || list.isEmpty()) {
                z = false;
            }
            if (!z2 || !z) {
                if (z2) {
                    m21351f = c1627a1.m21358a().m21351f(this.f16339l);
                    c1627a12 = m21351f.m21356a();
                    C1627a1 c1627a13 = c1627a12;
                    AbstractC4394j abstractC4394j = this.f16328a;
                    AbstractC4395k abstractC4395k = this.f16329b;
                    AbstractC2283q abstractC2283q = this.f16332e;
                    AbstractC1871y mo20619a = this.f16333f.mo20619a(c1627a13);
                    AbstractC4582e0 abstractC4582e0 = this.f16334g;
                    return new HlsMediaSource(c1627a13, abstractC4394j, abstractC4395k, abstractC2283q, mo20619a, abstractC4582e0, this.f16331d.mo12665a(this.f16328a, abstractC4582e0, abstractC4433j), this.f16340m, this.f16335h, this.f16336i, this.f16337j);
                }
                if (z) {
                    m21358a = c1627a1.m21358a();
                }
                C1627a1 c1627a132 = c1627a12;
                AbstractC4394j abstractC4394j2 = this.f16328a;
                AbstractC4395k abstractC4395k2 = this.f16329b;
                AbstractC2283q abstractC2283q2 = this.f16332e;
                AbstractC1871y mo20619a2 = this.f16333f.mo20619a(c1627a132);
                AbstractC4582e0 abstractC4582e02 = this.f16334g;
                return new HlsMediaSource(c1627a132, abstractC4394j2, abstractC4395k2, abstractC2283q2, mo20619a2, abstractC4582e02, this.f16331d.mo12665a(this.f16328a, abstractC4582e02, abstractC4433j), this.f16340m, this.f16335h, this.f16336i, this.f16337j);
            }
            m21358a = c1627a1.m21358a().m21351f(this.f16339l);
            m21351f = m21358a.m21352e(list);
            c1627a12 = m21351f.m21356a();
            C1627a1 c1627a1322 = c1627a12;
            AbstractC4394j abstractC4394j22 = this.f16328a;
            AbstractC4395k abstractC4395k22 = this.f16329b;
            AbstractC2283q abstractC2283q22 = this.f16332e;
            AbstractC1871y mo20619a22 = this.f16333f.mo20619a(c1627a1322);
            AbstractC4582e0 abstractC4582e022 = this.f16334g;
            return new HlsMediaSource(c1627a1322, abstractC4394j22, abstractC4395k22, abstractC2283q22, mo20619a22, abstractC4582e022, this.f16331d.mo12665a(this.f16328a, abstractC4582e022, abstractC4433j), this.f16340m, this.f16335h, this.f16336i, this.f16337j);
        }
    }

    static {
        C2539t0.m18061a("goog.exo.hls");
    }

    private HlsMediaSource(C1627a1 c1627a1, AbstractC4394j abstractC4394j, AbstractC4395k abstractC4395k, AbstractC2283q abstractC2283q, AbstractC1871y abstractC1871y, AbstractC4582e0 abstractC4582e0, AbstractC4434k abstractC4434k, long j, boolean z, int i, boolean z2) {
        this.f16315h = (C1627a1.C1634g) C2469f.m18567e(c1627a1.f7166b);
        this.f16325r = c1627a1;
        this.f16326s = c1627a1.f7167c;
        this.f16316i = abstractC4394j;
        this.f16314g = abstractC4395k;
        this.f16317j = abstractC2283q;
        this.f16318k = abstractC1871y;
        this.f16319l = abstractC4582e0;
        this.f16323p = abstractC4434k;
        this.f16324q = j;
        this.f16320m = z;
        this.f16321n = i;
        this.f16322o = z2;
    }

    /* renamed from: D */
    private long m12930D(C4422g c4422g) {
        if (c4422g.f16585n) {
            return C1880i0.m20606c(C2500p0.m18416X(this.f16324q)) - c4422g.m12711e();
        }
        return 0L;
    }

    /* renamed from: E */
    private static long m12929E(C4422g c4422g, long j) {
        C4422g.C4428f c4428f = c4422g.f16591t;
        long j2 = c4428f.f16613d;
        if (j2 == -9223372036854775807L || c4422g.f16583l == -9223372036854775807L) {
            j2 = c4428f.f16612c;
            if (j2 == -9223372036854775807L) {
                j2 = c4422g.f16582k * 3;
            }
        }
        return j2 + j;
    }

    /* renamed from: F */
    private long m12928F(C4422g c4422g, long j) {
        List<C4422g.C4426d> list = c4422g.f16587p;
        int size = list.size() - 1;
        long m20606c = (c4422g.f16590s + j) - C1880i0.m20606c(this.f16326s.f7214b);
        while (size > 0 && list.get(size).f16603e > m20606c) {
            size--;
        }
        return list.get(size).f16603e;
    }

    /* renamed from: G */
    private void m12927G(long j) {
        long m20605d = C1880i0.m20605d(j);
        if (m20605d != this.f16326s.f7214b) {
            this.f16326s = this.f16325r.m21358a().m21354c(m20605d).m21356a().f7167c;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2260k
    /* renamed from: A */
    protected void mo12661A(AbstractC4612l0 abstractC4612l0) {
        this.f16327t = abstractC4612l0;
        this.f16318k.mo20620e();
        this.f16323p.mo12670f(this.f16315h.f7219a, m19382v(null), this);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2260k
    /* renamed from: C */
    protected void mo12660C() {
        this.f16323p.stop();
        this.f16318k.release();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: a */
    public AbstractC2233b0 mo12652a(AbstractC2240e0.C2241a c2241a, AbstractC4584f abstractC4584f, long j) {
        AbstractC2246g0.C2247a m19382v = m19382v(c2241a);
        return new C4399o(this.f16314g, this.f16323p, this.f16316i, this.f16327t, this.f16318k, m19384s(c2241a), this.f16319l, m19382v, abstractC4584f, this.f16317j, this.f16320m, this.f16321n, this.f16322o);
    }

    @Override // com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k.AbstractC4439e
    /* renamed from: c */
    public void mo12662c(C4422g c4422g) {
        C2284q0 c2284q0;
        long m20605d = c4422g.f16585n ? C1880i0.m20605d(c4422g.f16577f) : -9223372036854775807L;
        int i = c4422g.f16575d;
        long j = (i == 2 || i == 1) ? m20605d : -9223372036854775807L;
        long j2 = c4422g.f16576e;
        C4396l c4396l = new C4396l((C4419f) C2469f.m18567e(this.f16323p.mo12671e()), c4422g);
        if (this.f16323p.isLive()) {
            long m12930D = m12930D(c4422g);
            long j3 = this.f16326s.f7214b;
            m12927G(C2500p0.m18376r(j3 != -9223372036854775807L ? C1880i0.m20606c(j3) : m12929E(c4422g, m12930D), m12930D, c4422g.f16590s + m12930D));
            long mo12672d = c4422g.f16577f - this.f16323p.mo12672d();
            c2284q0 = new C2284q0(j, m20605d, -9223372036854775807L, c4422g.f16584m ? mo12672d + c4422g.f16590s : -9223372036854775807L, c4422g.f16590s, mo12672d, !c4422g.f16587p.isEmpty() ? m12928F(c4422g, m12930D) : j2 == -9223372036854775807L ? 0L : j2, true, !c4422g.f16584m, c4396l, this.f16325r, this.f16326s);
        } else {
            long j4 = j2 == -9223372036854775807L ? 0L : j2;
            long j5 = c4422g.f16590s;
            c2284q0 = new C2284q0(j, m20605d, -9223372036854775807L, j5, j5, 0L, j4, true, false, c4396l, this.f16325r, null);
        }
        m19393B(c2284q0);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: h */
    public C1627a1 mo12651h() {
        return this.f16325r;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: j */
    public void mo12650j() {
        this.f16323p.mo12669g();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: n */
    public void mo12649n(AbstractC2233b0 abstractC2233b0) {
        ((C4399o) abstractC2233b0).m12863A();
    }
}
