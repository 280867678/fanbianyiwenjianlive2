package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.source.hls.p321v.AbstractC4338j;
import com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k;
import com.google.android.exoplayer2.source.hls.p321v.C4320c;
import com.google.android.exoplayer2.source.hls.p321v.C4321d;
import com.google.android.exoplayer2.source.hls.p321v.C4323e;
import com.google.android.exoplayer2.source.hls.p321v.C4324f;
import com.google.android.exoplayer2.source.hls.p321v.C4327g;
import com.google.android.exoplayer2.upstream.AbstractC4487e0;
import com.google.android.exoplayer2.upstream.AbstractC4489f;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4572y;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.C2497t0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1829y;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1831z;
import p063c.p118i.p119a.p120a.p126g2.C1817s;
import p063c.p118i.p119a.p120a.p150l2.C2179c;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2208h0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2218k;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2241q;
import p063c.p118i.p119a.p120a.p151m2.C2242q0;
import p063c.p118i.p119a.p120a.p151m2.C2243r;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* loaded from: classes.dex */
public final class HlsMediaSource extends AbstractC2218k implements AbstractC4339k.AbstractC4344e {

    /* renamed from: g */
    private final AbstractC4300k f16128g;

    /* renamed from: h */
    private final C1585a1.C1592g f16129h;

    /* renamed from: i */
    private final AbstractC4299j f16130i;

    /* renamed from: j */
    private final AbstractC2241q f16131j;

    /* renamed from: k */
    private final AbstractC1829y f16132k;

    /* renamed from: l */
    private final AbstractC4487e0 f16133l;

    /* renamed from: m */
    private final boolean f16134m;

    /* renamed from: n */
    private final int f16135n;

    /* renamed from: o */
    private final boolean f16136o;

    /* renamed from: p */
    private final AbstractC4339k f16137p;

    /* renamed from: q */
    private final long f16138q;

    /* renamed from: r */
    private final C1585a1 f16139r;

    /* renamed from: s */
    private C1585a1.C1591f f16140s;

    /* renamed from: t */
    private AbstractC4517l0 f16141t;

    /* loaded from: classes.dex */
    public static final class Factory implements AbstractC2208h0 {

        /* renamed from: a */
        private final AbstractC4299j f16142a;

        /* renamed from: b */
        private AbstractC4300k f16143b;

        /* renamed from: c */
        private AbstractC4338j f16144c;

        /* renamed from: d */
        private AbstractC4339k.AbstractC4340a f16145d;

        /* renamed from: e */
        private AbstractC2241q f16146e;

        /* renamed from: f */
        private AbstractC1831z f16147f;

        /* renamed from: g */
        private AbstractC4487e0 f16148g;

        /* renamed from: h */
        private boolean f16149h;

        /* renamed from: i */
        private int f16150i;

        /* renamed from: j */
        private boolean f16151j;

        /* renamed from: k */
        private List<C2179c> f16152k;

        /* renamed from: l */
        private Object f16153l;

        /* renamed from: m */
        private long f16154m;

        public Factory(AbstractC4299j abstractC4299j) {
            this.f16142a = (AbstractC4299j) C2427f.m11766e(abstractC4299j);
            this.f16147f = new C1817s();
            this.f16144c = new C4320c();
            this.f16145d = C4321d.f16339a;
            this.f16143b = AbstractC4300k.f16202a;
            this.f16148g = new C4572y();
            this.f16146e = new C2243r();
            this.f16150i = 1;
            this.f16152k = Collections.emptyList();
            this.f16154m = -9223372036854775807L;
        }

        public Factory(AbstractC4554o.AbstractC4555a abstractC4555a) {
            this(new C4289f(abstractC4555a));
        }

        /* renamed from: a */
        public HlsMediaSource mo15176a(C1585a1 c1585a1) {
            C1585a1.C1588c mo6962a;
            C1585a1.C1588c mo6972f;
            C1585a1 c1585a12 = c1585a1;
            C2427f.m11766e(c1585a12.f7132b);
            AbstractC4338j abstractC4338j = this.f16144c;
            List<C2179c> list = c1585a12.f7132b.f7189e.isEmpty() ? this.f16152k : c1585a12.f7132b.f7189e;
            if (!list.isEmpty()) {
                abstractC4338j = new C4323e(abstractC4338j, list);
            }
            C1585a1.C1592g c1592g = c1585a12.f7132b;
            boolean z = true;
            boolean z2 = c1592g.f7192h == null && this.f16153l != null;
            if (!c1592g.f7189e.isEmpty() || list.isEmpty()) {
                z = false;
            }
            if (!z2 || !z) {
                if (z2) {
                    mo6972f = c1585a1.mo6962a().mo6972f(this.f16153l);
                    c1585a12 = mo6972f.mo6967a();
                    C1585a1 c1585a13 = c1585a12;
                    AbstractC4299j abstractC4299j = this.f16142a;
                    AbstractC4300k abstractC4300k = this.f16143b;
                    AbstractC2241q abstractC2241q = this.f16146e;
                    AbstractC1829y mo7519a = this.f16147f.mo7519a(c1585a13);
                    AbstractC4487e0 abstractC4487e0 = this.f16148g;
                    return new HlsMediaSource(c1585a13, abstractC4299j, abstractC4300k, abstractC2241q, mo7519a, abstractC4487e0, this.f16145d.mo15269a(this.f16142a, abstractC4487e0, abstractC4338j), this.f16154m, this.f16149h, this.f16150i, this.f16151j);
                }
                if (z) {
                    mo6962a = c1585a1.mo6962a();
                }
                C1585a1 c1585a132 = c1585a12;
                AbstractC4299j abstractC4299j2 = this.f16142a;
                AbstractC4300k abstractC4300k2 = this.f16143b;
                AbstractC2241q abstractC2241q2 = this.f16146e;
                AbstractC1829y mo7519a2 = this.f16147f.mo7519a(c1585a132);
                AbstractC4487e0 abstractC4487e02 = this.f16148g;
                return new HlsMediaSource(c1585a132, abstractC4299j2, abstractC4300k2, abstractC2241q2, mo7519a2, abstractC4487e02, this.f16145d.mo15269a(this.f16142a, abstractC4487e02, abstractC4338j), this.f16154m, this.f16149h, this.f16150i, this.f16151j);
            }
            mo6962a = c1585a1.mo6962a().mo6972f(this.f16153l);
            mo6972f = mo6962a.mo6971e(list);
            c1585a12 = mo6972f.mo6967a();
            C1585a1 c1585a1322 = c1585a12;
            AbstractC4299j abstractC4299j22 = this.f16142a;
            AbstractC4300k abstractC4300k22 = this.f16143b;
            AbstractC2241q abstractC2241q22 = this.f16146e;
            AbstractC1829y mo7519a22 = this.f16147f.mo7519a(c1585a1322);
            AbstractC4487e0 abstractC4487e022 = this.f16148g;
            return new HlsMediaSource(c1585a1322, abstractC4299j22, abstractC4300k22, abstractC2241q22, mo7519a22, abstractC4487e022, this.f16145d.mo15269a(this.f16142a, abstractC4487e022, abstractC4338j), this.f16154m, this.f16149h, this.f16150i, this.f16151j);
        }
    }

    static {
        C2497t0.m12341a("goog.exo.hls");
    }

    private HlsMediaSource(C1585a1 c1585a1, AbstractC4299j abstractC4299j, AbstractC4300k abstractC4300k, AbstractC2241q abstractC2241q, AbstractC1829y abstractC1829y, AbstractC4487e0 abstractC4487e0, AbstractC4339k abstractC4339k, long j, boolean z, int i, boolean z2) {
        this.f16129h = (C1585a1.C1592g) C2427f.m11766e(c1585a1.f7132b);
        this.f16139r = c1585a1;
        this.f16140s = c1585a1.f7133c;
        this.f16130i = abstractC4299j;
        this.f16128g = abstractC4300k;
        this.f16131j = abstractC2241q;
        this.f16132k = abstractC1829y;
        this.f16133l = abstractC4487e0;
        this.f16137p = abstractC4339k;
        this.f16138q = j;
        this.f16134m = z;
        this.f16135n = i;
        this.f16136o = z2;
    }

    /* renamed from: D */
    private long m18536D(C4327g c4327g) {
        if (c4327g.f16399n) {
            return C1838i0.m8817c(C2458p0.m11940X(this.f16138q)) - c4327g.mo15301e();
        }
        return 0L;
    }

    /* renamed from: E */
    private static long m18537E(C4327g c4327g, long j) {
        C4327g.C4333f c4333f = c4327g.f16405t;
        long j2 = c4333f.f16427d;
        if (j2 == -9223372036854775807L || c4327g.f16397l == -9223372036854775807L) {
            j2 = c4333f.f16426c;
            if (j2 == -9223372036854775807L) {
                j2 = c4327g.f16396k * 3;
            }
        }
        return j2 + j;
    }

    /* renamed from: F */
    private long m18538F(C4327g c4327g, long j) {
        List<C4327g.C4331d> list = c4327g.f16401p;
        int size = list.size() - 1;
        long m8817c = (c4327g.f16404s + j) - C1838i0.m8817c(this.f16140s.f7180b);
        while (size > 0 && list.get(size).f16417e > m8817c) {
            size--;
        }
        return list.get(size).f16417e;
    }

    /* renamed from: G */
    private void m18539G(long j) {
        long m8818d = C1838i0.m8818d(j);
        if (m8818d != this.f16140s.f7180b) {
            this.f16140s = this.f16139r.mo6962a().mo6969c(m8818d).mo6967a().f7133c;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2218k
    /* renamed from: A */
    protected void mo8377A(AbstractC4517l0 abstractC4517l0) {
        this.f16141t = abstractC4517l0;
        this.f16132k.mo7510e();
        this.f16137p.mo15280f(this.f16129h.f7185a, mo8383v(null), this);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2218k
    /* renamed from: C */
    protected void mo8379C() {
        this.f16137p.stop();
        this.f16132k.release();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: a */
    public AbstractC2191b0 mo8300a(AbstractC2198e0.C2199a c2199a, AbstractC4489f abstractC4489f, long j) {
        AbstractC2204g0.C2205a mo8383v = mo8383v(c2199a);
        return new C4304o(this.f16128g, this.f16137p, this.f16130i, this.f16141t, this.f16132k, mo8381s(c2199a), this.f16133l, mo8383v, abstractC4489f, this.f16131j, this.f16134m, this.f16135n, this.f16136o);
    }

    @Override // com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k.AbstractC4344e
    /* renamed from: c */
    public void mo15175c(C4327g c4327g) {
        C2242q0 c2242q0;
        long m8818d = c4327g.f16399n ? C1838i0.m8818d(c4327g.f16391f) : -9223372036854775807L;
        int i = c4327g.f16389d;
        long j = (i == 2 || i == 1) ? m8818d : -9223372036854775807L;
        long j2 = c4327g.f16390e;
        C4301l c4301l = new C4301l((C4324f) C2427f.m11766e(this.f16137p.mo15279e()), c4327g);
        if (this.f16137p.isLive()) {
            long m18536D = m18536D(c4327g);
            long j3 = this.f16140s.f7180b;
            m18539G(C2458p0.m11980r(j3 != -9223372036854775807L ? C1838i0.m8817c(j3) : m18537E(c4327g, m18536D), m18536D, c4327g.f16404s + m18536D));
            long mo15278d = c4327g.f16391f - this.f16137p.mo15278d();
            c2242q0 = new C2242q0(j, m8818d, -9223372036854775807L, c4327g.f16398m ? mo15278d + c4327g.f16404s : -9223372036854775807L, c4327g.f16404s, mo15278d, !c4327g.f16401p.isEmpty() ? m18538F(c4327g, m18536D) : j2 == -9223372036854775807L ? 0L : j2, true, !c4327g.f16398m, c4301l, this.f16139r, this.f16140s);
        } else {
            long j4 = j2 == -9223372036854775807L ? 0L : j2;
            long j5 = c4327g.f16404s;
            c2242q0 = new C2242q0(j, m8818d, -9223372036854775807L, j5, j5, 0L, j4, true, false, c4301l, this.f16139r, null);
        }
        mo8378B(c2242q0);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: h */
    public C1585a1 mo8305h() {
        return this.f16139r;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: j */
    public void mo8307j() {
        this.f16137p.mo15281g();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: n */
    public void mo8309n(AbstractC2191b0 abstractC2191b0) {
        ((C4304o) abstractC2191b0).mo15215A();
    }
}
