package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.source.smoothstreaming.AbstractC4350c;
import com.google.android.exoplayer2.source.smoothstreaming.C4347b;
import com.google.android.exoplayer2.source.smoothstreaming.p322e.C4353a;
import com.google.android.exoplayer2.source.smoothstreaming.p322e.C4356b;
import com.google.android.exoplayer2.upstream.AbstractC4487e0;
import com.google.android.exoplayer2.upstream.AbstractC4489f;
import com.google.android.exoplayer2.upstream.AbstractC4501g0;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4490f0;
import com.google.android.exoplayer2.upstream.C4507h0;
import com.google.android.exoplayer2.upstream.C4572y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.C2497t0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1829y;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1831z;
import p063c.p118i.p119a.p120a.p126g2.C1817s;
import p063c.p118i.p119a.p120a.p150l2.C2178b;
import p063c.p118i.p119a.p120a.p150l2.C2179c;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2208h0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2218k;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2241q;
import p063c.p118i.p119a.p120a.p151m2.C2189a0;
import p063c.p118i.p119a.p120a.p151m2.C2242q0;
import p063c.p118i.p119a.p120a.p151m2.C2243r;
import p063c.p118i.p119a.p120a.p151m2.C2279w;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* loaded from: classes.dex */
public final class SsMediaSource extends AbstractC2218k implements C4490f0.AbstractC4492b<C4507h0<C4353a>> {

    /* renamed from: g */
    private final boolean f16490g;

    /* renamed from: h */
    private final Uri f16491h;

    /* renamed from: i */
    private final C1585a1.C1592g f16492i;

    /* renamed from: j */
    private final C1585a1 f16493j;

    /* renamed from: k */
    private final AbstractC4554o.AbstractC4555a f16494k;

    /* renamed from: l */
    private final AbstractC4350c.AbstractC4351a f16495l;

    /* renamed from: m */
    private final AbstractC2241q f16496m;

    /* renamed from: n */
    private final AbstractC1829y f16497n;

    /* renamed from: o */
    private final AbstractC4487e0 f16498o;

    /* renamed from: p */
    private final long f16499p;

    /* renamed from: q */
    private final AbstractC2204g0.C2205a f16500q;

    /* renamed from: r */
    private final C4507h0.AbstractC4508a<? extends C4353a> f16501r;

    /* renamed from: s */
    private final ArrayList<C4352d> f16502s;

    /* renamed from: t */
    private AbstractC4554o f16503t;

    /* renamed from: u */
    private C4490f0 f16504u;

    /* renamed from: v */
    private AbstractC4501g0 f16505v;

    /* renamed from: w */
    private AbstractC4517l0 f16506w;

    /* renamed from: x */
    private long f16507x;

    /* renamed from: y */
    private C4353a f16508y;

    /* renamed from: z */
    private Handler f16509z;

    /* loaded from: classes.dex */
    public static final class Factory implements AbstractC2208h0 {

        /* renamed from: a */
        private final AbstractC4350c.AbstractC4351a f16510a;

        /* renamed from: b */
        private final AbstractC4554o.AbstractC4555a f16511b;

        /* renamed from: c */
        private AbstractC2241q f16512c;

        /* renamed from: d */
        private AbstractC1831z f16513d;

        /* renamed from: e */
        private AbstractC4487e0 f16514e;

        /* renamed from: f */
        private long f16515f;

        /* renamed from: g */
        private C4507h0.AbstractC4508a<? extends C4353a> f16516g;

        /* renamed from: h */
        private List<C2179c> f16517h;

        /* renamed from: i */
        private Object f16518i;

        public Factory(AbstractC4350c.AbstractC4351a abstractC4351a, AbstractC4554o.AbstractC4555a abstractC4555a) {
            this.f16510a = (AbstractC4350c.AbstractC4351a) C2427f.m11766e(abstractC4351a);
            this.f16511b = abstractC4555a;
            this.f16513d = new C1817s();
            this.f16514e = new C4572y();
            this.f16515f = 30000L;
            this.f16512c = new C2243r();
            this.f16517h = Collections.emptyList();
        }

        public Factory(AbstractC4554o.AbstractC4555a abstractC4555a) {
            this(new C4347b.C4348a(abstractC4555a), abstractC4555a);
        }

        /* renamed from: a */
        public SsMediaSource mo15313a(C1585a1 c1585a1) {
            C1585a1.C1588c mo6962a;
            C1585a1.C1588c mo6972f;
            C1585a1 c1585a12 = c1585a1;
            C2427f.m11766e(c1585a12.f7132b);
            C4507h0.AbstractC4508a abstractC4508a = this.f16516g;
            if (abstractC4508a == null) {
                abstractC4508a = new C4356b();
            }
            List<C2179c> list = !c1585a12.f7132b.f7189e.isEmpty() ? c1585a12.f7132b.f7189e : this.f16517h;
            C2178b c2178b = !list.isEmpty() ? new C2178b(abstractC4508a, list) : abstractC4508a;
            C1585a1.C1592g c1592g = c1585a12.f7132b;
            boolean z = true;
            boolean z2 = c1592g.f7192h == null && this.f16518i != null;
            if (!c1592g.f7189e.isEmpty() || list.isEmpty()) {
                z = false;
            }
            if (!z2 || !z) {
                if (z2) {
                    mo6972f = c1585a1.mo6962a().mo6972f(this.f16518i);
                    c1585a12 = mo6972f.mo6967a();
                    C1585a1 c1585a13 = c1585a12;
                    return new SsMediaSource(c1585a13, null, this.f16511b, c2178b, this.f16510a, this.f16512c, this.f16513d.mo7519a(c1585a13), this.f16514e, this.f16515f);
                }
                if (z) {
                    mo6962a = c1585a1.mo6962a();
                }
                C1585a1 c1585a132 = c1585a12;
                return new SsMediaSource(c1585a132, null, this.f16511b, c2178b, this.f16510a, this.f16512c, this.f16513d.mo7519a(c1585a132), this.f16514e, this.f16515f);
            }
            mo6962a = c1585a1.mo6962a().mo6972f(this.f16518i);
            mo6972f = mo6962a.mo6971e(list);
            c1585a12 = mo6972f.mo6967a();
            C1585a1 c1585a1322 = c1585a12;
            return new SsMediaSource(c1585a1322, null, this.f16511b, c2178b, this.f16510a, this.f16512c, this.f16513d.mo7519a(c1585a1322), this.f16514e, this.f16515f);
        }
    }

    static {
        C2497t0.m12341a("goog.exo.smoothstreaming");
    }

    private SsMediaSource(C1585a1 c1585a1, C4353a c4353a, AbstractC4554o.AbstractC4555a abstractC4555a, C4507h0.AbstractC4508a<? extends C4353a> abstractC4508a, AbstractC4350c.AbstractC4351a abstractC4351a, AbstractC2241q abstractC2241q, AbstractC1829y abstractC1829y, AbstractC4487e0 abstractC4487e0, long j) {
        boolean z = false;
        C2427f.m11767f(c4353a == null || !c4353a.f16548d);
        this.f16493j = c1585a1;
        C1585a1.C1592g c1592g = (C1585a1.C1592g) C2427f.m11766e(c1585a1.f7132b);
        this.f16492i = c1592g;
        this.f16508y = c4353a;
        this.f16491h = c1592g.f7185a.equals(Uri.EMPTY) ? null : C2458p0.m11896B(c1592g.f7185a);
        this.f16494k = abstractC4555a;
        this.f16501r = abstractC4508a;
        this.f16495l = abstractC4351a;
        this.f16496m = abstractC2241q;
        this.f16497n = abstractC1829y;
        this.f16498o = abstractC4487e0;
        this.f16499p = j;
        this.f16500q = mo8383v(null);
        this.f16490g = c4353a != null ? true : z;
        this.f16502s = new ArrayList<>();
    }

    /* renamed from: H */
    private void m18878H() {
        C4353a.C4355b[] c4355bArr;
        C2242q0 c2242q0;
        for (int i = 0; i < this.f16502s.size(); i++) {
            this.f16502s.get(i).mo15320v(this.f16508y);
        }
        long j = Long.MIN_VALUE;
        long j2 = Long.MAX_VALUE;
        for (C4353a.C4355b c4355b : this.f16508y.f16550f) {
            if (c4355b.f16566k > 0) {
                j2 = Math.min(j2, c4355b.mo15326e(0));
                j = Math.max(j, c4355b.mo15326e(c4355b.f16566k - 1) + c4355b.mo15324c(c4355b.f16566k - 1));
            }
        }
        if (j2 == Long.MAX_VALUE) {
            long j3 = this.f16508y.f16548d ? -9223372036854775807L : 0L;
            C4353a c4353a = this.f16508y;
            boolean z = c4353a.f16548d;
            c2242q0 = new C2242q0(j3, 0L, 0L, 0L, true, z, z, c4353a, this.f16493j);
        } else {
            C4353a c4353a2 = this.f16508y;
            if (c4353a2.f16548d) {
                long j4 = c4353a2.f16552h;
                if (j4 != -9223372036854775807L && j4 > 0) {
                    j2 = Math.max(j2, j - j4);
                }
                long j5 = j2;
                long j6 = j - j5;
                long m8817c = j6 - C1838i0.m8817c(this.f16499p);
                if (m8817c < 5000000) {
                    m8817c = Math.min(5000000L, j6 / 2);
                }
                c2242q0 = new C2242q0(-9223372036854775807L, j6, j5, m8817c, true, true, true, this.f16508y, this.f16493j);
            } else {
                long j7 = c4353a2.f16551g;
                long j8 = j7 != -9223372036854775807L ? j7 : j - j2;
                c2242q0 = new C2242q0(j2 + j8, j8, j2, 0L, true, false, false, this.f16508y, this.f16493j);
            }
        }
        mo8378B(c2242q0);
    }

    /* renamed from: I */
    private void m18879I() {
        if (!this.f16508y.f16548d) {
            return;
        }
        this.f16509z.postDelayed(new Runnable() { // from class: com.google.android.exoplayer2.source.smoothstreaming.a
            @Override // java.lang.Runnable
            public final void run() {
                SsMediaSource.this.m18880J();
            }
        }, Math.max(0L, (this.f16507x + 5000) - SystemClock.elapsedRealtime()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m18880J() {
        if (this.f16504u.mo15728i()) {
            return;
        }
        C4507h0 c4507h0 = new C4507h0(this.f16503t, this.f16491h, 4, this.f16501r);
        this.f16500q.mo8340z(new C2279w(c4507h0.f17376a, c4507h0.f17377b, this.f16504u.mo15733n(c4507h0, this, this.f16498o.mo15720d(c4507h0.f17378c))), c4507h0.f17378c);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2218k
    /* renamed from: A */
    protected void mo8377A(AbstractC4517l0 abstractC4517l0) {
        this.f16506w = abstractC4517l0;
        this.f16497n.mo7510e();
        if (this.f16490g) {
            this.f16505v = new AbstractC4501g0.C4502a();
            m18878H();
            return;
        }
        this.f16503t = this.f16494k.mo33091createDataSource();
        C4490f0 c4490f0 = new C4490f0("Loader:Manifest");
        this.f16504u = c4490f0;
        this.f16505v = c4490f0;
        this.f16509z = C2458p0.m11990w();
        m18880J();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2218k
    /* renamed from: C */
    protected void mo8379C() {
        this.f16508y = this.f16490g ? this.f16508y : null;
        this.f16503t = null;
        this.f16507x = 0L;
        C4490f0 c4490f0 = this.f16504u;
        if (c4490f0 != null) {
            c4490f0.mo15731l();
            this.f16504u = null;
        }
        Handler handler = this.f16509z;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f16509z = null;
        }
        this.f16497n.release();
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
    /* renamed from: E */
    public void mo8364k(C4507h0<C4353a> c4507h0, long j, long j2, boolean z) {
        C2279w c2279w = new C2279w(c4507h0.f17376a, c4507h0.f17377b, c4507h0.mo15752f(), c4507h0.mo15750d(), j, j2, c4507h0.mo15749b());
        this.f16498o.mo15718b(c4507h0.f17376a);
        this.f16500q.mo8331q(c2279w, c4507h0.f17378c);
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
    /* renamed from: F */
    public void mo8365l(C4507h0<C4353a> c4507h0, long j, long j2) {
        C2279w c2279w = new C2279w(c4507h0.f17376a, c4507h0.f17377b, c4507h0.mo15752f(), c4507h0.mo15750d(), j, j2, c4507h0.mo15749b());
        this.f16498o.mo15718b(c4507h0.f17376a);
        this.f16500q.mo8334t(c2279w, c4507h0.f17378c);
        this.f16508y = c4507h0.mo15751e();
        this.f16507x = j - j2;
        m18878H();
        m18879I();
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
    /* renamed from: G */
    public C4490f0.C4493c mo8366t(C4507h0<C4353a> c4507h0, long j, long j2, IOException iOException, int i) {
        C2279w c2279w = new C2279w(c4507h0.f17376a, c4507h0.f17377b, c4507h0.mo15752f(), c4507h0.mo15750d(), j, j2, c4507h0.mo15749b());
        long mo15717a = this.f16498o.mo15717a(new AbstractC4487e0.C4488a(c2279w, new C2189a0(c4507h0.f17378c), iOException, i));
        C4490f0.C4493c m19458h = mo15717a == -9223372036854775807L ? C4490f0.f17350d : C4490f0.m19458h(false, mo15717a);
        boolean z = !m19458h.mo15734c();
        this.f16500q.mo8338x(c2279w, c4507h0.f17378c, iOException, z);
        if (z) {
            this.f16498o.mo15718b(c4507h0.f17376a);
        }
        return m19458h;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: a */
    public AbstractC2191b0 mo8300a(AbstractC2198e0.C2199a c2199a, AbstractC4489f abstractC4489f, long j) {
        AbstractC2204g0.C2205a mo8383v = mo8383v(c2199a);
        C4352d c4352d = new C4352d(this.f16508y, this.f16495l, this.f16506w, this.f16496m, this.f16497n, mo8381s(c2199a), this.f16498o, mo8383v, this.f16505v, abstractC4489f);
        this.f16502s.add(c4352d);
        return c4352d;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: h */
    public C1585a1 mo8305h() {
        return this.f16493j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: j */
    public void mo8307j() {
        this.f16505v.mo15042a();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: n */
    public void mo8309n(AbstractC2191b0 abstractC2191b0) {
        ((C4352d) abstractC2191b0).mo15319t();
        this.f16502s.remove(abstractC2191b0);
    }
}
