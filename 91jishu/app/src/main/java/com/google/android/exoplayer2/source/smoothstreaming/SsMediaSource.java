package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.source.smoothstreaming.AbstractC4372c;
import com.google.android.exoplayer2.source.smoothstreaming.C4369b;
import com.google.android.exoplayer2.source.smoothstreaming.p321e.C4375a;
import com.google.android.exoplayer2.source.smoothstreaming.p321e.C4378b;
import com.google.android.exoplayer2.upstream.AbstractC4509e0;
import com.google.android.exoplayer2.upstream.AbstractC4511f;
import com.google.android.exoplayer2.upstream.AbstractC4523g0;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4512f0;
import com.google.android.exoplayer2.upstream.C4529h0;
import com.google.android.exoplayer2.upstream.C4594y;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2515t0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1847y;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1849z;
import p063c.p118i.p119a.p120a.p126g2.C1835s;
import p063c.p118i.p119a.p120a.p150l2.C2196b;
import p063c.p118i.p119a.p120a.p150l2.C2197c;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2226h0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2236k;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2259q;
import p063c.p118i.p119a.p120a.p151m2.C2207a0;
import p063c.p118i.p119a.p120a.p151m2.C2260q0;
import p063c.p118i.p119a.p120a.p151m2.C2261r;
import p063c.p118i.p119a.p120a.p151m2.C2297w;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* loaded from: classes.dex */
public final class SsMediaSource extends AbstractC2236k implements C4512f0.AbstractC4514b<C4529h0<C4375a>> {

    /* renamed from: g */
    private final boolean f16503g;

    /* renamed from: h */
    private final Uri f16504h;

    /* renamed from: i */
    private final C1603a1.C1610g f16505i;

    /* renamed from: j */
    private final C1603a1 f16506j;

    /* renamed from: k */
    private final AbstractC4576o.AbstractC4577a f16507k;

    /* renamed from: l */
    private final AbstractC4372c.AbstractC4373a f16508l;

    /* renamed from: m */
    private final AbstractC2259q f16509m;

    /* renamed from: n */
    private final AbstractC1847y f16510n;

    /* renamed from: o */
    private final AbstractC4509e0 f16511o;

    /* renamed from: p */
    private final long f16512p;

    /* renamed from: q */
    private final AbstractC2222g0.C2223a f16513q;

    /* renamed from: r */
    private final C4529h0.AbstractC4530a<? extends C4375a> f16514r;

    /* renamed from: s */
    private final ArrayList<C4374d> f16515s;

    /* renamed from: t */
    private AbstractC4576o f16516t;

    /* renamed from: u */
    private C4512f0 f16517u;

    /* renamed from: v */
    private AbstractC4523g0 f16518v;

    /* renamed from: w */
    private AbstractC4539l0 f16519w;

    /* renamed from: x */
    private long f16520x;

    /* renamed from: y */
    private C4375a f16521y;

    /* renamed from: z */
    private Handler f16522z;

    /* loaded from: classes.dex */
    public static final class Factory implements AbstractC2226h0 {

        /* renamed from: a */
        private final AbstractC4372c.AbstractC4373a f16523a;

        /* renamed from: b */
        private final AbstractC4576o.AbstractC4577a f16524b;

        /* renamed from: c */
        private AbstractC2259q f16525c;

        /* renamed from: d */
        private AbstractC1849z f16526d;

        /* renamed from: e */
        private AbstractC4509e0 f16527e;

        /* renamed from: f */
        private long f16528f;

        /* renamed from: g */
        private C4529h0.AbstractC4530a<? extends C4375a> f16529g;

        /* renamed from: h */
        private List<C2197c> f16530h;

        /* renamed from: i */
        private Object f16531i;

        public Factory(AbstractC4372c.AbstractC4373a abstractC4373a, AbstractC4576o.AbstractC4577a abstractC4577a) {
            this.f16523a = (AbstractC4372c.AbstractC4373a) C2445f.m17560e(abstractC4373a);
            this.f16524b = abstractC4577a;
            this.f16526d = new C1835s();
            this.f16527e = new C4594y();
            this.f16528f = 30000L;
            this.f16525c = new C2261r();
            this.f16530h = Collections.emptyList();
        }

        public Factory(AbstractC4576o.AbstractC4577a abstractC4577a) {
            this(new C4369b.C4370a(abstractC4577a), abstractC4577a);
        }

        /* renamed from: a */
        public SsMediaSource m11738a(C1603a1 c1603a1) {
            C1603a1.C1606c m20351a;
            C1603a1.C1606c m20344f;
            C1603a1 c1603a12 = c1603a1;
            C2445f.m17560e(c1603a12.f7138b);
            C4529h0.AbstractC4530a abstractC4530a = this.f16529g;
            if (abstractC4530a == null) {
                abstractC4530a = new C4378b();
            }
            List<C2197c> list = !c1603a12.f7138b.f7195e.isEmpty() ? c1603a12.f7138b.f7195e : this.f16530h;
            C2196b c2196b = !list.isEmpty() ? new C2196b(abstractC4530a, list) : abstractC4530a;
            C1603a1.C1610g c1610g = c1603a12.f7138b;
            boolean z = true;
            boolean z2 = c1610g.f7198h == null && this.f16531i != null;
            if (!c1610g.f7195e.isEmpty() || list.isEmpty()) {
                z = false;
            }
            if (!z2 || !z) {
                if (z2) {
                    m20344f = c1603a1.m20351a().m20344f(this.f16531i);
                    c1603a12 = m20344f.m20349a();
                    C1603a1 c1603a13 = c1603a12;
                    return new SsMediaSource(c1603a13, null, this.f16524b, c2196b, this.f16523a, this.f16525c, this.f16526d.mo19612a(c1603a13), this.f16527e, this.f16528f);
                }
                if (z) {
                    m20351a = c1603a1.m20351a();
                }
                C1603a1 c1603a132 = c1603a12;
                return new SsMediaSource(c1603a132, null, this.f16524b, c2196b, this.f16523a, this.f16525c, this.f16526d.mo19612a(c1603a132), this.f16527e, this.f16528f);
            }
            m20351a = c1603a1.m20351a().m20344f(this.f16531i);
            m20344f = m20351a.m20345e(list);
            c1603a12 = m20344f.m20349a();
            C1603a1 c1603a1322 = c1603a12;
            return new SsMediaSource(c1603a1322, null, this.f16524b, c2196b, this.f16523a, this.f16525c, this.f16526d.mo19612a(c1603a1322), this.f16527e, this.f16528f);
        }
    }

    static {
        C2515t0.m17054a("goog.exo.smoothstreaming");
    }

    private SsMediaSource(C1603a1 c1603a1, C4375a c4375a, AbstractC4576o.AbstractC4577a abstractC4577a, C4529h0.AbstractC4530a<? extends C4375a> abstractC4530a, AbstractC4372c.AbstractC4373a abstractC4373a, AbstractC2259q abstractC2259q, AbstractC1847y abstractC1847y, AbstractC4509e0 abstractC4509e0, long j) {
        boolean z = false;
        C2445f.m17559f(c4375a == null || !c4375a.f16561d);
        this.f16506j = c1603a1;
        C1603a1.C1610g c1610g = (C1603a1.C1610g) C2445f.m17560e(c1603a1.f7138b);
        this.f16505i = c1610g;
        this.f16521y = c4375a;
        this.f16504h = c1610g.f7191a.equals(Uri.EMPTY) ? null : C2476p0.m17453B(c1610g.f7191a);
        this.f16507k = abstractC4577a;
        this.f16514r = abstractC4530a;
        this.f16508l = abstractC4373a;
        this.f16509m = abstractC2259q;
        this.f16510n = abstractC1847y;
        this.f16511o = abstractC4509e0;
        this.f16512p = j;
        this.f16513q = m18375v(null);
        this.f16503g = c4375a != null ? true : z;
        this.f16515s = new ArrayList<>();
    }

    /* renamed from: H */
    private void m11745H() {
        C4375a.C4377b[] c4377bArr;
        C2260q0 c2260q0;
        for (int i = 0; i < this.f16515s.size(); i++) {
            this.f16515s.get(i).m11706v(this.f16521y);
        }
        long j = Long.MIN_VALUE;
        long j2 = Long.MAX_VALUE;
        for (C4375a.C4377b c4377b : this.f16521y.f16563f) {
            if (c4377b.f16579k > 0) {
                j2 = Math.min(j2, c4377b.m11699e(0));
                j = Math.max(j, c4377b.m11699e(c4377b.f16579k - 1) + c4377b.m11701c(c4377b.f16579k - 1));
            }
        }
        if (j2 == Long.MAX_VALUE) {
            long j3 = this.f16521y.f16561d ? -9223372036854775807L : 0L;
            C4375a c4375a = this.f16521y;
            boolean z = c4375a.f16561d;
            c2260q0 = new C2260q0(j3, 0L, 0L, 0L, true, z, z, c4375a, this.f16506j);
        } else {
            C4375a c4375a2 = this.f16521y;
            if (c4375a2.f16561d) {
                long j4 = c4375a2.f16565h;
                if (j4 != -9223372036854775807L && j4 > 0) {
                    j2 = Math.max(j2, j - j4);
                }
                long j5 = j2;
                long j6 = j - j5;
                long m19599c = j6 - C1856i0.m19599c(this.f16512p);
                if (m19599c < 5000000) {
                    m19599c = Math.min(5000000L, j6 / 2);
                }
                c2260q0 = new C2260q0(-9223372036854775807L, j6, j5, m19599c, true, true, true, this.f16521y, this.f16506j);
            } else {
                long j7 = c4375a2.f16564g;
                long j8 = j7 != -9223372036854775807L ? j7 : j - j2;
                c2260q0 = new C2260q0(j2 + j8, j8, j2, 0L, true, false, false, this.f16521y, this.f16506j);
            }
        }
        m18386B(c2260q0);
    }

    /* renamed from: I */
    private void m11744I() {
        if (!this.f16521y.f16561d) {
            return;
        }
        this.f16522z.postDelayed(new Runnable() { // from class: com.google.android.exoplayer2.source.smoothstreaming.a
            @Override // java.lang.Runnable
            public final void run() {
                SsMediaSource.this.m11743J();
            }
        }, Math.max(0L, (this.f16520x + 5000) - SystemClock.elapsedRealtime()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m11743J() {
        if (this.f16517u.m11227i()) {
            return;
        }
        C4529h0 c4529h0 = new C4529h0(this.f16516t, this.f16504h, 4, this.f16514r);
        this.f16513q.m18435z(new C2297w(c4529h0.f17389a, c4529h0.f17390b, this.f16517u.m11222n(c4529h0, this, this.f16511o.mo10948d(c4529h0.f17391c))), c4529h0.f17391c);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2236k
    /* renamed from: A */
    protected void mo11751A(AbstractC4539l0 abstractC4539l0) {
        this.f16519w = abstractC4539l0;
        this.f16510n.mo19613e();
        if (this.f16503g) {
            this.f16518v = new AbstractC4523g0.C4524a();
            m11745H();
            return;
        }
        this.f16516t = this.f16507k.mo26626createDataSource();
        C4512f0 c4512f0 = new C4512f0("Loader:Manifest");
        this.f16517u = c4512f0;
        this.f16518v = c4512f0;
        this.f16522z = C2476p0.m17359w();
        m11743J();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2236k
    /* renamed from: C */
    protected void mo11750C() {
        this.f16521y = this.f16503g ? this.f16521y : null;
        this.f16516t = null;
        this.f16520x = 0L;
        C4512f0 c4512f0 = this.f16517u;
        if (c4512f0 != null) {
            c4512f0.m11224l();
            this.f16517u = null;
        }
        Handler handler = this.f16522z;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f16522z = null;
        }
        this.f16510n.release();
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
    /* renamed from: E */
    public void mo11221k(C4529h0<C4375a> c4529h0, long j, long j2, boolean z) {
        C2297w c2297w = new C2297w(c4529h0.f17389a, c4529h0.f17390b, c4529h0.m11194f(), c4529h0.m11196d(), j, j2, c4529h0.m11198b());
        this.f16511o.mo10950b(c4529h0.f17389a);
        this.f16513q.m18444q(c2297w, c4529h0.f17391c);
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
    /* renamed from: F */
    public void mo11220l(C4529h0<C4375a> c4529h0, long j, long j2) {
        C2297w c2297w = new C2297w(c4529h0.f17389a, c4529h0.f17390b, c4529h0.m11194f(), c4529h0.m11196d(), j, j2, c4529h0.m11198b());
        this.f16511o.mo10950b(c4529h0.f17389a);
        this.f16513q.m18441t(c2297w, c4529h0.f17391c);
        this.f16521y = c4529h0.m11195e();
        this.f16520x = j - j2;
        m11745H();
        m11744I();
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
    /* renamed from: G */
    public C4512f0.C4515c mo11219t(C4529h0<C4375a> c4529h0, long j, long j2, IOException iOException, int i) {
        C2297w c2297w = new C2297w(c4529h0.f17389a, c4529h0.f17390b, c4529h0.m11194f(), c4529h0.m11196d(), j, j2, c4529h0.m11198b());
        long mo10951a = this.f16511o.mo10951a(new AbstractC4509e0.C4510a(c2297w, new C2207a0(c4529h0.f17391c), iOException, i));
        C4512f0.C4515c m11228h = mo10951a == -9223372036854775807L ? C4512f0.f17363d : C4512f0.m11228h(false, mo10951a);
        boolean z = !m11228h.m11216c();
        this.f16513q.m18437x(c2297w, c4529h0.f17391c, iOException, z);
        if (z) {
            this.f16511o.mo10950b(c4529h0.f17389a);
        }
        return m11228h;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: a */
    public AbstractC2209b0 mo11742a(AbstractC2216e0.C2217a c2217a, AbstractC4511f abstractC4511f, long j) {
        AbstractC2222g0.C2223a m18375v = m18375v(c2217a);
        C4374d c4374d = new C4374d(this.f16521y, this.f16508l, this.f16519w, this.f16509m, this.f16510n, m18377s(c2217a), this.f16511o, m18375v, this.f16518v, abstractC4511f);
        this.f16515s.add(c4374d);
        return c4374d;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: h */
    public C1603a1 mo11741h() {
        return this.f16506j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: j */
    public void mo11740j() {
        this.f16518v.mo11208a();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: n */
    public void mo11739n(AbstractC2209b0 abstractC2209b0) {
        ((C4374d) abstractC2209b0).m11708t();
        this.f16515s.remove(abstractC2209b0);
    }
}
