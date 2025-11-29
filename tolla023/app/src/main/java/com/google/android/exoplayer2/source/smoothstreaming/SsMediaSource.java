package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.source.smoothstreaming.AbstractC4445c;
import com.google.android.exoplayer2.source.smoothstreaming.C4442b;
import com.google.android.exoplayer2.source.smoothstreaming.p326e.C4448a;
import com.google.android.exoplayer2.source.smoothstreaming.p326e.C4451b;
import com.google.android.exoplayer2.upstream.AbstractC4582e0;
import com.google.android.exoplayer2.upstream.AbstractC4584f;
import com.google.android.exoplayer2.upstream.AbstractC4596g0;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4585f0;
import com.google.android.exoplayer2.upstream.C4602h0;
import com.google.android.exoplayer2.upstream.C4667y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2539t0;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1871y;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1873z;
import p063c.p120j.p121a.p122a.p128g2.C1859s;
import p063c.p120j.p121a.p122a.p152l2.C2220b;
import p063c.p120j.p121a.p122a.p152l2.C2221c;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2250h0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2260k;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2283q;
import p063c.p120j.p121a.p122a.p153m2.C2231a0;
import p063c.p120j.p121a.p122a.p153m2.C2284q0;
import p063c.p120j.p121a.p122a.p153m2.C2285r;
import p063c.p120j.p121a.p122a.p153m2.C2321w;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* loaded from: classes.dex */
public final class SsMediaSource extends AbstractC2260k implements C4585f0.AbstractC4587b<C4602h0<C4448a>> {

    /* renamed from: g */
    private final boolean f16676g;

    /* renamed from: h */
    private final Uri f16677h;

    /* renamed from: i */
    private final C1627a1.C1634g f16678i;

    /* renamed from: j */
    private final C1627a1 f16679j;

    /* renamed from: k */
    private final AbstractC4649o.AbstractC4650a f16680k;

    /* renamed from: l */
    private final AbstractC4445c.AbstractC4446a f16681l;

    /* renamed from: m */
    private final AbstractC2283q f16682m;

    /* renamed from: n */
    private final AbstractC1871y f16683n;

    /* renamed from: o */
    private final AbstractC4582e0 f16684o;

    /* renamed from: p */
    private final long f16685p;

    /* renamed from: q */
    private final AbstractC2246g0.C2247a f16686q;

    /* renamed from: r */
    private final C4602h0.AbstractC4603a<? extends C4448a> f16687r;

    /* renamed from: s */
    private final ArrayList<C4447d> f16688s;

    /* renamed from: t */
    private AbstractC4649o f16689t;

    /* renamed from: u */
    private C4585f0 f16690u;

    /* renamed from: v */
    private AbstractC4596g0 f16691v;

    /* renamed from: w */
    private AbstractC4612l0 f16692w;

    /* renamed from: x */
    private long f16693x;

    /* renamed from: y */
    private C4448a f16694y;

    /* renamed from: z */
    private Handler f16695z;

    /* loaded from: classes.dex */
    public static final class Factory implements AbstractC2250h0 {

        /* renamed from: a */
        private final AbstractC4445c.AbstractC4446a f16696a;

        /* renamed from: b */
        private final AbstractC4649o.AbstractC4650a f16697b;

        /* renamed from: c */
        private AbstractC2283q f16698c;

        /* renamed from: d */
        private AbstractC1873z f16699d;

        /* renamed from: e */
        private AbstractC4582e0 f16700e;

        /* renamed from: f */
        private long f16701f;

        /* renamed from: g */
        private C4602h0.AbstractC4603a<? extends C4448a> f16702g;

        /* renamed from: h */
        private List<C2221c> f16703h;

        /* renamed from: i */
        private Object f16704i;

        public Factory(AbstractC4445c.AbstractC4446a abstractC4446a, AbstractC4649o.AbstractC4650a abstractC4650a) {
            this.f16696a = (AbstractC4445c.AbstractC4446a) C2469f.m18567e(abstractC4446a);
            this.f16697b = abstractC4650a;
            this.f16699d = new C1859s();
            this.f16700e = new C4667y();
            this.f16701f = 30000L;
            this.f16698c = new C2285r();
            this.f16703h = Collections.emptyList();
        }

        public Factory(AbstractC4649o.AbstractC4650a abstractC4650a) {
            this(new C4442b.C4443a(abstractC4650a), abstractC4650a);
        }

        /* renamed from: a */
        public SsMediaSource m12648a(C1627a1 c1627a1) {
            C1627a1.C1630c m21358a;
            C1627a1.C1630c m21351f;
            C1627a1 c1627a12 = c1627a1;
            C2469f.m18567e(c1627a12.f7166b);
            C4602h0.AbstractC4603a abstractC4603a = this.f16702g;
            if (abstractC4603a == null) {
                abstractC4603a = new C4451b();
            }
            List<C2221c> list = !c1627a12.f7166b.f7223e.isEmpty() ? c1627a12.f7166b.f7223e : this.f16703h;
            C2220b c2220b = !list.isEmpty() ? new C2220b(abstractC4603a, list) : abstractC4603a;
            C1627a1.C1634g c1634g = c1627a12.f7166b;
            boolean z = true;
            boolean z2 = c1634g.f7226h == null && this.f16704i != null;
            if (!c1634g.f7223e.isEmpty() || list.isEmpty()) {
                z = false;
            }
            if (!z2 || !z) {
                if (z2) {
                    m21351f = c1627a1.m21358a().m21351f(this.f16704i);
                    c1627a12 = m21351f.m21356a();
                    C1627a1 c1627a13 = c1627a12;
                    return new SsMediaSource(c1627a13, null, this.f16697b, c2220b, this.f16696a, this.f16698c, this.f16699d.mo20619a(c1627a13), this.f16700e, this.f16701f);
                }
                if (z) {
                    m21358a = c1627a1.m21358a();
                }
                C1627a1 c1627a132 = c1627a12;
                return new SsMediaSource(c1627a132, null, this.f16697b, c2220b, this.f16696a, this.f16698c, this.f16699d.mo20619a(c1627a132), this.f16700e, this.f16701f);
            }
            m21358a = c1627a1.m21358a().m21351f(this.f16704i);
            m21351f = m21358a.m21352e(list);
            c1627a12 = m21351f.m21356a();
            C1627a1 c1627a1322 = c1627a12;
            return new SsMediaSource(c1627a1322, null, this.f16697b, c2220b, this.f16696a, this.f16698c, this.f16699d.mo20619a(c1627a1322), this.f16700e, this.f16701f);
        }
    }

    static {
        C2539t0.m18061a("goog.exo.smoothstreaming");
    }

    private SsMediaSource(C1627a1 c1627a1, C4448a c4448a, AbstractC4649o.AbstractC4650a abstractC4650a, C4602h0.AbstractC4603a<? extends C4448a> abstractC4603a, AbstractC4445c.AbstractC4446a abstractC4446a, AbstractC2283q abstractC2283q, AbstractC1871y abstractC1871y, AbstractC4582e0 abstractC4582e0, long j) {
        boolean z = false;
        C2469f.m18566f(c4448a == null || !c4448a.f16734d);
        this.f16679j = c1627a1;
        C1627a1.C1634g c1634g = (C1627a1.C1634g) C2469f.m18567e(c1627a1.f7166b);
        this.f16678i = c1634g;
        this.f16694y = c4448a;
        this.f16677h = c1634g.f7219a.equals(Uri.EMPTY) ? null : C2500p0.m18460B(c1634g.f7219a);
        this.f16680k = abstractC4650a;
        this.f16687r = abstractC4603a;
        this.f16681l = abstractC4446a;
        this.f16682m = abstractC2283q;
        this.f16683n = abstractC1871y;
        this.f16684o = abstractC4582e0;
        this.f16685p = j;
        this.f16686q = m19382v(null);
        this.f16676g = c4448a != null ? true : z;
        this.f16688s = new ArrayList<>();
    }

    /* renamed from: H */
    private void m12655H() {
        C4448a.C4450b[] c4450bArr;
        C2284q0 c2284q0;
        for (int i = 0; i < this.f16688s.size(); i++) {
            this.f16688s.get(i).m12616v(this.f16694y);
        }
        long j = Long.MIN_VALUE;
        long j2 = Long.MAX_VALUE;
        for (C4448a.C4450b c4450b : this.f16694y.f16736f) {
            if (c4450b.f16752k > 0) {
                j2 = Math.min(j2, c4450b.m12609e(0));
                j = Math.max(j, c4450b.m12609e(c4450b.f16752k - 1) + c4450b.m12611c(c4450b.f16752k - 1));
            }
        }
        if (j2 == Long.MAX_VALUE) {
            long j3 = this.f16694y.f16734d ? -9223372036854775807L : 0L;
            C4448a c4448a = this.f16694y;
            boolean z = c4448a.f16734d;
            c2284q0 = new C2284q0(j3, 0L, 0L, 0L, true, z, z, c4448a, this.f16679j);
        } else {
            C4448a c4448a2 = this.f16694y;
            if (c4448a2.f16734d) {
                long j4 = c4448a2.f16738h;
                if (j4 != -9223372036854775807L && j4 > 0) {
                    j2 = Math.max(j2, j - j4);
                }
                long j5 = j2;
                long j6 = j - j5;
                long m20606c = j6 - C1880i0.m20606c(this.f16685p);
                if (m20606c < 5000000) {
                    m20606c = Math.min(5000000L, j6 / 2);
                }
                c2284q0 = new C2284q0(-9223372036854775807L, j6, j5, m20606c, true, true, true, this.f16694y, this.f16679j);
            } else {
                long j7 = c4448a2.f16737g;
                long j8 = j7 != -9223372036854775807L ? j7 : j - j2;
                c2284q0 = new C2284q0(j2 + j8, j8, j2, 0L, true, false, false, this.f16694y, this.f16679j);
            }
        }
        m19393B(c2284q0);
    }

    /* renamed from: I */
    private void m12654I() {
        if (!this.f16694y.f16734d) {
            return;
        }
        this.f16695z.postDelayed(new Runnable() { // from class: com.google.android.exoplayer2.source.smoothstreaming.a
            @Override // java.lang.Runnable
            public final void run() {
                SsMediaSource.this.m12653J();
            }
        }, Math.max(0L, (this.f16693x + 5000) - SystemClock.elapsedRealtime()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m12653J() {
        if (this.f16690u.m12137i()) {
            return;
        }
        C4602h0 c4602h0 = new C4602h0(this.f16689t, this.f16677h, 4, this.f16687r);
        this.f16686q.m19442z(new C2321w(c4602h0.f17562a, c4602h0.f17563b, this.f16690u.m12132n(c4602h0, this, this.f16684o.mo11858d(c4602h0.f17564c))), c4602h0.f17564c);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2260k
    /* renamed from: A */
    protected void mo12661A(AbstractC4612l0 abstractC4612l0) {
        this.f16692w = abstractC4612l0;
        this.f16683n.mo20620e();
        if (this.f16676g) {
            this.f16691v = new AbstractC4596g0.C4597a();
            m12655H();
            return;
        }
        this.f16689t = this.f16680k.mo27661createDataSource();
        C4585f0 c4585f0 = new C4585f0("Loader:Manifest");
        this.f16690u = c4585f0;
        this.f16691v = c4585f0;
        this.f16695z = C2500p0.m18366w();
        m12653J();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2260k
    /* renamed from: C */
    protected void mo12660C() {
        this.f16694y = this.f16676g ? this.f16694y : null;
        this.f16689t = null;
        this.f16693x = 0L;
        C4585f0 c4585f0 = this.f16690u;
        if (c4585f0 != null) {
            c4585f0.m12134l();
            this.f16690u = null;
        }
        Handler handler = this.f16695z;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f16695z = null;
        }
        this.f16683n.release();
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
    /* renamed from: E */
    public void mo12131k(C4602h0<C4448a> c4602h0, long j, long j2, boolean z) {
        C2321w c2321w = new C2321w(c4602h0.f17562a, c4602h0.f17563b, c4602h0.m12104f(), c4602h0.m12106d(), j, j2, c4602h0.m12108b());
        this.f16684o.mo11860b(c4602h0.f17562a);
        this.f16686q.m19451q(c2321w, c4602h0.f17564c);
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
    /* renamed from: F */
    public void mo12130l(C4602h0<C4448a> c4602h0, long j, long j2) {
        C2321w c2321w = new C2321w(c4602h0.f17562a, c4602h0.f17563b, c4602h0.m12104f(), c4602h0.m12106d(), j, j2, c4602h0.m12108b());
        this.f16684o.mo11860b(c4602h0.f17562a);
        this.f16686q.m19448t(c2321w, c4602h0.f17564c);
        this.f16694y = c4602h0.m12105e();
        this.f16693x = j - j2;
        m12655H();
        m12654I();
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
    /* renamed from: G */
    public C4585f0.C4588c mo12129t(C4602h0<C4448a> c4602h0, long j, long j2, IOException iOException, int i) {
        C2321w c2321w = new C2321w(c4602h0.f17562a, c4602h0.f17563b, c4602h0.m12104f(), c4602h0.m12106d(), j, j2, c4602h0.m12108b());
        long mo11861a = this.f16684o.mo11861a(new AbstractC4582e0.C4583a(c2321w, new C2231a0(c4602h0.f17564c), iOException, i));
        C4585f0.C4588c m12138h = mo11861a == -9223372036854775807L ? C4585f0.f17536d : C4585f0.m12138h(false, mo11861a);
        boolean z = !m12138h.m12126c();
        this.f16686q.m19444x(c2321w, c4602h0.f17564c, iOException, z);
        if (z) {
            this.f16684o.mo11860b(c4602h0.f17562a);
        }
        return m12138h;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: a */
    public AbstractC2233b0 mo12652a(AbstractC2240e0.C2241a c2241a, AbstractC4584f abstractC4584f, long j) {
        AbstractC2246g0.C2247a m19382v = m19382v(c2241a);
        C4447d c4447d = new C4447d(this.f16694y, this.f16681l, this.f16692w, this.f16682m, this.f16683n, m19384s(c2241a), this.f16684o, m19382v, this.f16691v, abstractC4584f);
        this.f16688s.add(c4447d);
        return c4447d;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: h */
    public C1627a1 mo12651h() {
        return this.f16679j;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: j */
    public void mo12650j() {
        this.f16691v.mo12118a();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: n */
    public void mo12649n(AbstractC2233b0 abstractC2233b0) {
        ((C4447d) abstractC2233b0).m12618t();
        this.f16688s.remove(abstractC2233b0);
    }
}
