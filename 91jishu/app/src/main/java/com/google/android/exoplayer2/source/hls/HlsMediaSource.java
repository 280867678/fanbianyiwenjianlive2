package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.source.hls.p320v.AbstractC4360j;
import com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k;
import com.google.android.exoplayer2.source.hls.p320v.C4342c;
import com.google.android.exoplayer2.source.hls.p320v.C4343d;
import com.google.android.exoplayer2.source.hls.p320v.C4345e;
import com.google.android.exoplayer2.source.hls.p320v.C4346f;
import com.google.android.exoplayer2.source.hls.p320v.C4349g;
import com.google.android.exoplayer2.upstream.AbstractC4509e0;
import com.google.android.exoplayer2.upstream.AbstractC4511f;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4594y;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2515t0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1847y;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1849z;
import p063c.p118i.p119a.p120a.p126g2.C1835s;
import p063c.p118i.p119a.p120a.p150l2.C2197c;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2226h0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2236k;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2259q;
import p063c.p118i.p119a.p120a.p151m2.C2260q0;
import p063c.p118i.p119a.p120a.p151m2.C2261r;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* loaded from: classes.dex */
public final class HlsMediaSource extends AbstractC2236k implements AbstractC4361k.AbstractC4366e {

    /* renamed from: g */
    private final AbstractC4322k f16141g;

    /* renamed from: h */
    private final C1603a1.C1610g f16142h;

    /* renamed from: i */
    private final AbstractC4321j f16143i;

    /* renamed from: j */
    private final AbstractC2259q f16144j;

    /* renamed from: k */
    private final AbstractC1847y f16145k;

    /* renamed from: l */
    private final AbstractC4509e0 f16146l;

    /* renamed from: m */
    private final boolean f16147m;

    /* renamed from: n */
    private final int f16148n;

    /* renamed from: o */
    private final boolean f16149o;

    /* renamed from: p */
    private final AbstractC4361k f16150p;

    /* renamed from: q */
    private final long f16151q;

    /* renamed from: r */
    private final C1603a1 f16152r;

    /* renamed from: s */
    private C1603a1.C1609f f16153s;

    /* renamed from: t */
    private AbstractC4539l0 f16154t;

    /* loaded from: classes.dex */
    public static final class Factory implements AbstractC2226h0 {

        /* renamed from: a */
        private final AbstractC4321j f16155a;

        /* renamed from: b */
        private AbstractC4322k f16156b;

        /* renamed from: c */
        private AbstractC4360j f16157c;

        /* renamed from: d */
        private AbstractC4361k.AbstractC4362a f16158d;

        /* renamed from: e */
        private AbstractC2259q f16159e;

        /* renamed from: f */
        private AbstractC1849z f16160f;

        /* renamed from: g */
        private AbstractC4509e0 f16161g;

        /* renamed from: h */
        private boolean f16162h;

        /* renamed from: i */
        private int f16163i;

        /* renamed from: j */
        private boolean f16164j;

        /* renamed from: k */
        private List<C2197c> f16165k;

        /* renamed from: l */
        private Object f16166l;

        /* renamed from: m */
        private long f16167m;

        public Factory(AbstractC4321j abstractC4321j) {
            this.f16155a = (AbstractC4321j) C2445f.m17560e(abstractC4321j);
            this.f16160f = new C1835s();
            this.f16157c = new C4342c();
            this.f16158d = C4343d.f16352a;
            this.f16156b = AbstractC4322k.f16215a;
            this.f16161g = new C4594y();
            this.f16159e = new C2261r();
            this.f16163i = 1;
            this.f16165k = Collections.emptyList();
            this.f16167m = -9223372036854775807L;
        }

        public Factory(AbstractC4576o.AbstractC4577a abstractC4577a) {
            this(new C4311f(abstractC4577a));
        }

        /* renamed from: a */
        public HlsMediaSource m12016a(C1603a1 c1603a1) {
            C1603a1.C1606c m20351a;
            C1603a1.C1606c m20344f;
            C1603a1 c1603a12 = c1603a1;
            C2445f.m17560e(c1603a12.f7138b);
            AbstractC4360j abstractC4360j = this.f16157c;
            List<C2197c> list = c1603a12.f7138b.f7195e.isEmpty() ? this.f16165k : c1603a12.f7138b.f7195e;
            if (!list.isEmpty()) {
                abstractC4360j = new C4345e(abstractC4360j, list);
            }
            C1603a1.C1610g c1610g = c1603a12.f7138b;
            boolean z = true;
            boolean z2 = c1610g.f7198h == null && this.f16166l != null;
            if (!c1610g.f7195e.isEmpty() || list.isEmpty()) {
                z = false;
            }
            if (!z2 || !z) {
                if (z2) {
                    m20344f = c1603a1.m20351a().m20344f(this.f16166l);
                    c1603a12 = m20344f.m20349a();
                    C1603a1 c1603a13 = c1603a12;
                    AbstractC4321j abstractC4321j = this.f16155a;
                    AbstractC4322k abstractC4322k = this.f16156b;
                    AbstractC2259q abstractC2259q = this.f16159e;
                    AbstractC1847y mo19612a = this.f16160f.mo19612a(c1603a13);
                    AbstractC4509e0 abstractC4509e0 = this.f16161g;
                    return new HlsMediaSource(c1603a13, abstractC4321j, abstractC4322k, abstractC2259q, mo19612a, abstractC4509e0, this.f16158d.mo11755a(this.f16155a, abstractC4509e0, abstractC4360j), this.f16167m, this.f16162h, this.f16163i, this.f16164j);
                }
                if (z) {
                    m20351a = c1603a1.m20351a();
                }
                C1603a1 c1603a132 = c1603a12;
                AbstractC4321j abstractC4321j2 = this.f16155a;
                AbstractC4322k abstractC4322k2 = this.f16156b;
                AbstractC2259q abstractC2259q2 = this.f16159e;
                AbstractC1847y mo19612a2 = this.f16160f.mo19612a(c1603a132);
                AbstractC4509e0 abstractC4509e02 = this.f16161g;
                return new HlsMediaSource(c1603a132, abstractC4321j2, abstractC4322k2, abstractC2259q2, mo19612a2, abstractC4509e02, this.f16158d.mo11755a(this.f16155a, abstractC4509e02, abstractC4360j), this.f16167m, this.f16162h, this.f16163i, this.f16164j);
            }
            m20351a = c1603a1.m20351a().m20344f(this.f16166l);
            m20344f = m20351a.m20345e(list);
            c1603a12 = m20344f.m20349a();
            C1603a1 c1603a1322 = c1603a12;
            AbstractC4321j abstractC4321j22 = this.f16155a;
            AbstractC4322k abstractC4322k22 = this.f16156b;
            AbstractC2259q abstractC2259q22 = this.f16159e;
            AbstractC1847y mo19612a22 = this.f16160f.mo19612a(c1603a1322);
            AbstractC4509e0 abstractC4509e022 = this.f16161g;
            return new HlsMediaSource(c1603a1322, abstractC4321j22, abstractC4322k22, abstractC2259q22, mo19612a22, abstractC4509e022, this.f16158d.mo11755a(this.f16155a, abstractC4509e022, abstractC4360j), this.f16167m, this.f16162h, this.f16163i, this.f16164j);
        }
    }

    static {
        C2515t0.m17054a("goog.exo.hls");
    }

    private HlsMediaSource(C1603a1 c1603a1, AbstractC4321j abstractC4321j, AbstractC4322k abstractC4322k, AbstractC2259q abstractC2259q, AbstractC1847y abstractC1847y, AbstractC4509e0 abstractC4509e0, AbstractC4361k abstractC4361k, long j, boolean z, int i, boolean z2) {
        this.f16142h = (C1603a1.C1610g) C2445f.m17560e(c1603a1.f7138b);
        this.f16152r = c1603a1;
        this.f16153s = c1603a1.f7139c;
        this.f16143i = abstractC4321j;
        this.f16141g = abstractC4322k;
        this.f16144j = abstractC2259q;
        this.f16145k = abstractC1847y;
        this.f16146l = abstractC4509e0;
        this.f16150p = abstractC4361k;
        this.f16151q = j;
        this.f16147m = z;
        this.f16148n = i;
        this.f16149o = z2;
    }

    /* renamed from: D */
    private long m12020D(C4349g c4349g) {
        if (c4349g.f16412n) {
            return C1856i0.m19599c(C2476p0.m17409X(this.f16151q)) - c4349g.m11801e();
        }
        return 0L;
    }

    /* renamed from: E */
    private static long m12019E(C4349g c4349g, long j) {
        C4349g.C4355f c4355f = c4349g.f16418t;
        long j2 = c4355f.f16440d;
        if (j2 == -9223372036854775807L || c4349g.f16410l == -9223372036854775807L) {
            j2 = c4355f.f16439c;
            if (j2 == -9223372036854775807L) {
                j2 = c4349g.f16409k * 3;
            }
        }
        return j2 + j;
    }

    /* renamed from: F */
    private long m12018F(C4349g c4349g, long j) {
        List<C4349g.C4353d> list = c4349g.f16414p;
        int size = list.size() - 1;
        long m19599c = (c4349g.f16417s + j) - C1856i0.m19599c(this.f16153s.f7186b);
        while (size > 0 && list.get(size).f16430e > m19599c) {
            size--;
        }
        return list.get(size).f16430e;
    }

    /* renamed from: G */
    private void m12017G(long j) {
        long m19598d = C1856i0.m19598d(j);
        if (m19598d != this.f16153s.f7186b) {
            this.f16153s = this.f16152r.m20351a().m20347c(m19598d).m20349a().f7139c;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2236k
    /* renamed from: A */
    protected void mo11751A(AbstractC4539l0 abstractC4539l0) {
        this.f16154t = abstractC4539l0;
        this.f16145k.mo19613e();
        this.f16150p.mo11760f(this.f16142h.f7191a, m18375v(null), this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2236k
    /* renamed from: C */
    protected void mo11750C() {
        this.f16150p.stop();
        this.f16145k.release();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: a */
    public AbstractC2209b0 mo11742a(AbstractC2216e0.C2217a c2217a, AbstractC4511f abstractC4511f, long j) {
        AbstractC2222g0.C2223a m18375v = m18375v(c2217a);
        return new C4326o(this.f16141g, this.f16150p, this.f16143i, this.f16154t, this.f16145k, m18377s(c2217a), this.f16146l, m18375v, abstractC4511f, this.f16144j, this.f16147m, this.f16148n, this.f16149o);
    }

    @Override // com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k.AbstractC4366e
    /* renamed from: c */
    public void mo11752c(C4349g c4349g) {
        C2260q0 c2260q0;
        long m19598d = c4349g.f16412n ? C1856i0.m19598d(c4349g.f16404f) : -9223372036854775807L;
        int i = c4349g.f16402d;
        long j = (i == 2 || i == 1) ? m19598d : -9223372036854775807L;
        long j2 = c4349g.f16403e;
        C4323l c4323l = new C4323l((C4346f) C2445f.m17560e(this.f16150p.mo11761e()), c4349g);
        if (this.f16150p.isLive()) {
            long m12020D = m12020D(c4349g);
            long j3 = this.f16153s.f7186b;
            m12017G(C2476p0.m17369r(j3 != -9223372036854775807L ? C1856i0.m19599c(j3) : m12019E(c4349g, m12020D), m12020D, c4349g.f16417s + m12020D));
            long mo11762d = c4349g.f16404f - this.f16150p.mo11762d();
            c2260q0 = new C2260q0(j, m19598d, -9223372036854775807L, c4349g.f16411m ? mo11762d + c4349g.f16417s : -9223372036854775807L, c4349g.f16417s, mo11762d, !c4349g.f16414p.isEmpty() ? m12018F(c4349g, m12020D) : j2 == -9223372036854775807L ? 0L : j2, true, !c4349g.f16411m, c4323l, this.f16152r, this.f16153s);
        } else {
            long j4 = j2 == -9223372036854775807L ? 0L : j2;
            long j5 = c4349g.f16417s;
            c2260q0 = new C2260q0(j, m19598d, -9223372036854775807L, j5, j5, 0L, j4, true, false, c4323l, this.f16152r, null);
        }
        m18386B(c2260q0);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: h */
    public C1603a1 mo11741h() {
        return this.f16152r;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: j */
    public void mo11740j() {
        this.f16150p.mo11759g();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: n */
    public void mo11739n(AbstractC2209b0 abstractC2209b0) {
        ((C4326o) abstractC2209b0).m11953A();
    }
}
