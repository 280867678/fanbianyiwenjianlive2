package com.google.android.exoplayer2.source.hls.p321v;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.source.hls.AbstractC4299j;
import com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k;
import com.google.android.exoplayer2.source.hls.p321v.C4321d;
import com.google.android.exoplayer2.source.hls.p321v.C4324f;
import com.google.android.exoplayer2.source.hls.p321v.C4327g;
import com.google.android.exoplayer2.source.hls.p321v.C4335i;
import com.google.android.exoplayer2.upstream.AbstractC4476c0;
import com.google.android.exoplayer2.upstream.AbstractC4487e0;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4490f0;
import com.google.android.exoplayer2.upstream.C4507h0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0;
import p063c.p118i.p119a.p120a.p151m2.C2189a0;
import p063c.p118i.p119a.p120a.p151m2.C2279w;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p184b.C2733v;

/* renamed from: com.google.android.exoplayer2.source.hls.v.d */
/* loaded from: classes.dex */
public final class C4321d implements AbstractC4339k, C4490f0.AbstractC4492b<C4507h0<AbstractC4334h>> {

    /* renamed from: a */
    public static final AbstractC4339k.AbstractC4340a f16339a = C4319b.f16338a;

    /* renamed from: b */
    private final AbstractC4299j f16340b;

    /* renamed from: c */
    private final AbstractC4338j f16341c;

    /* renamed from: d */
    private final AbstractC4487e0 f16342d;

    /* renamed from: e */
    private final HashMap<Uri, C4322a> f16343e;

    /* renamed from: f */
    private final List<AbstractC4339k.AbstractC4341b> f16344f;

    /* renamed from: g */
    private final double f16345g;

    /* renamed from: h */
    private AbstractC2204g0.C2205a f16346h;

    /* renamed from: i */
    private C4490f0 f16347i;

    /* renamed from: j */
    private Handler f16348j;

    /* renamed from: k */
    private AbstractC4339k.AbstractC4344e f16349k;

    /* renamed from: l */
    private C4324f f16350l;

    /* renamed from: m */
    private Uri f16351m;

    /* renamed from: n */
    private C4327g f16352n;

    /* renamed from: o */
    private boolean f16353o;

    /* renamed from: p */
    private long f16354p;

    /* renamed from: com.google.android.exoplayer2.source.hls.v.d$a */
    /* loaded from: classes.dex */
    public final class C4322a implements C4490f0.AbstractC4492b<C4507h0<AbstractC4334h>> {

        /* renamed from: a */
        private final Uri f16355a;

        /* renamed from: b */
        private final C4490f0 f16356b = new C4490f0("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* renamed from: c */
        private final AbstractC4554o f16357c;

        /* renamed from: d */
        private C4327g f16358d;

        /* renamed from: e */
        private long f16359e;

        /* renamed from: f */
        private long f16360f;

        /* renamed from: g */
        private long f16361g;

        /* renamed from: h */
        private long f16362h;

        /* renamed from: i */
        private boolean f16363i;

        /* renamed from: j */
        private IOException f16364j;

        public C4322a(Uri uri) {
            C4321d.this = r2;
            this.f16355a = uri;
            this.f16357c = r2.f16340b.mo15187a(4);
        }

        /* renamed from: e */
        private boolean m18794e(long j) {
            this.f16362h = SystemClock.elapsedRealtime() + j;
            return this.f16355a.equals(C4321d.this.f16351m) && !C4321d.this.m18757G();
        }

        /* renamed from: f */
        private Uri m18795f() {
            C4327g c4327g = this.f16358d;
            if (c4327g != null) {
                C4327g.C4333f c4333f = c4327g.f16405t;
                if (c4333f.f16424a != -9223372036854775807L || c4333f.f16428e) {
                    Uri.Builder buildUpon = this.f16355a.buildUpon();
                    C4327g c4327g2 = this.f16358d;
                    if (c4327g2.f16405t.f16428e) {
                        buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(c4327g2.f16394i + c4327g2.f16401p.size()));
                        C4327g c4327g3 = this.f16358d;
                        if (c4327g3.f16397l != -9223372036854775807L) {
                            List<C4327g.C4329b> list = c4327g3.f16402q;
                            int size = list.size();
                            if (!list.isEmpty() && ((C4327g.C4329b) C2733v.m13405b(list)).f16407m) {
                                size--;
                            }
                            buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                        }
                    }
                    C4327g.C4333f c4333f2 = this.f16358d.f16405t;
                    if (c4333f2.f16424a != -9223372036854775807L) {
                        buildUpon.appendQueryParameter("_HLS_skip", c4333f2.f16425b ? "v2" : "YES");
                    }
                    return buildUpon.build();
                }
            }
            return this.f16355a;
        }

        /* renamed from: i */
        public /* synthetic */ void mo15289j(Uri uri) {
            this.f16363i = false;
            m18797n(uri);
        }

        /* renamed from: n */
        private void m18797n(Uri uri) {
            C4507h0 c4507h0 = new C4507h0(this.f16357c, uri, 4, C4321d.this.f16341c.mo15270a(C4321d.this.f16350l, this.f16358d));
            C4321d.this.f16346h.mo8340z(new C2279w(c4507h0.f17376a, c4507h0.f17377b, this.f16356b.mo15733n(c4507h0, this, C4321d.this.f16342d.mo15720d(c4507h0.f17378c))), c4507h0.f17378c);
        }

        /* renamed from: o */
        public void m18798o(final Uri uri) {
            this.f16362h = 0L;
            if (this.f16363i || this.f16356b.mo15729j() || this.f16356b.mo15728i()) {
                return;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime >= this.f16361g) {
                m18797n(uri);
                return;
            }
            this.f16363i = true;
            C4321d.this.f16348j.postDelayed(new Runnable() { // from class: com.google.android.exoplayer2.source.hls.v.a
                {
                    C4321d.C4322a.this = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C4321d.C4322a.this.mo15289j(uri);
                }
            }, this.f16361g - elapsedRealtime);
        }

        /* renamed from: u */
        public void m18799u(C4327g c4327g, C2279w c2279w) {
            C4327g c4327g2 = this.f16358d;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f16359e = elapsedRealtime;
            C4327g m18752B = C4321d.this.m18752B(c4327g2, c4327g);
            this.f16358d = m18752B;
            boolean z = true;
            if (m18752B != c4327g2) {
                this.f16364j = null;
                this.f16360f = elapsedRealtime;
                C4321d.this.m18760M(this.f16355a, m18752B);
            } else if (!m18752B.f16398m) {
                C4327g c4327g3 = this.f16358d;
                if (c4327g.f16394i + c4327g.f16401p.size() < c4327g3.f16394i) {
                    this.f16364j = new AbstractC4339k.C4342c(this.f16355a);
                    C4321d.this.m18759I(this.f16355a, -9223372036854775807L);
                } else if (elapsedRealtime - this.f16360f > C1838i0.m8818d(c4327g3.f16396k) * C4321d.this.f16345g) {
                    this.f16364j = new AbstractC4339k.C4343d(this.f16355a);
                    long mo15719c = C4321d.this.f16342d.mo15719c(new AbstractC4487e0.C4488a(c2279w, new C2189a0(4), this.f16364j, 1));
                    C4321d.this.m18759I(this.f16355a, mo15719c);
                    if (mo15719c != -9223372036854775807L) {
                        m18794e(mo15719c);
                    }
                }
            }
            long j = 0;
            C4327g c4327g4 = this.f16358d;
            if (!c4327g4.f16405t.f16428e) {
                j = c4327g4.f16396k;
                if (c4327g4 == c4327g2) {
                    j /= 2;
                }
            }
            this.f16361g = elapsedRealtime + C1838i0.m8818d(j);
            if (this.f16358d.f16397l == -9223372036854775807L && !this.f16355a.equals(C4321d.this.f16351m)) {
                z = false;
            }
            if (!z || this.f16358d.f16398m) {
                return;
            }
            m18798o(m18795f());
        }

        /* renamed from: g */
        public C4327g mo15287g() {
            return this.f16358d;
        }

        /* renamed from: h */
        public boolean mo15288h() {
            int i;
            if (this.f16358d == null) {
                return false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long max = Math.max(30000L, C1838i0.m8818d(this.f16358d.f16404s));
            C4327g c4327g = this.f16358d;
            return c4327g.f16398m || (i = c4327g.f16389d) == 2 || i == 1 || this.f16359e + max > elapsedRealtime;
        }

        /* renamed from: m */
        public void mo15290m() {
            m18798o(this.f16355a);
        }

        /* renamed from: p */
        public void mo15291p() {
            this.f16356b.mo15042a();
            IOException iOException = this.f16364j;
            if (iOException == null) {
                return;
            }
            throw iOException;
        }

        @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
        /* renamed from: q */
        public void mo8364k(C4507h0<AbstractC4334h> c4507h0, long j, long j2, boolean z) {
            C2279w c2279w = new C2279w(c4507h0.f17376a, c4507h0.f17377b, c4507h0.mo15752f(), c4507h0.mo15750d(), j, j2, c4507h0.mo15749b());
            C4321d.this.f16342d.mo15718b(c4507h0.f17376a);
            C4321d.this.f16346h.mo8331q(c2279w, 4);
        }

        @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
        /* renamed from: r */
        public void mo8365l(C4507h0<AbstractC4334h> c4507h0, long j, long j2) {
            AbstractC4334h mo15751e = c4507h0.mo15751e();
            C2279w c2279w = new C2279w(c4507h0.f17376a, c4507h0.f17377b, c4507h0.mo15752f(), c4507h0.mo15750d(), j, j2, c4507h0.mo15749b());
            if (mo15751e instanceof C4327g) {
                m18799u((C4327g) mo15751e, c2279w);
                C4321d.this.f16346h.mo8334t(c2279w, 4);
            } else {
                this.f16364j = new C1834h1("Loaded playlist has unexpected type.");
                C4321d.this.f16346h.mo8338x(c2279w, 4, this.f16364j, true);
            }
            C4321d.this.f16342d.mo15718b(c4507h0.f17376a);
        }

        @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
        /* renamed from: s */
        public C4490f0.C4493c mo8366t(C4507h0<AbstractC4334h> c4507h0, long j, long j2, IOException iOException, int i) {
            C4490f0.C4493c c4493c;
            C2279w c2279w = new C2279w(c4507h0.f17376a, c4507h0.f17377b, c4507h0.mo15752f(), c4507h0.mo15750d(), j, j2, c4507h0.mo15749b());
            boolean z = iOException instanceof C4335i.C4336a;
            if ((c4507h0.mo15752f().getQueryParameter("_HLS_msn") != null) || z) {
                int i2 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                if (iOException instanceof AbstractC4476c0.C4482f) {
                    i2 = ((AbstractC4476c0.C4482f) iOException).f17334c;
                }
                if (z || i2 == 400 || i2 == 503) {
                    this.f16361g = SystemClock.elapsedRealtime();
                    mo15290m();
                    ((AbstractC2204g0.C2205a) C2458p0.m11962i(C4321d.this.f16346h)).mo8338x(c2279w, c4507h0.f17378c, iOException, true);
                    return C4490f0.f17349c;
                }
            }
            AbstractC4487e0.C4488a c4488a = new AbstractC4487e0.C4488a(c2279w, new C2189a0(c4507h0.f17378c), iOException, i);
            long mo15719c = C4321d.this.f16342d.mo15719c(c4488a);
            boolean z2 = mo15719c != -9223372036854775807L;
            boolean z3 = C4321d.this.m18759I(this.f16355a, mo15719c) || !z2;
            if (z2) {
                z3 |= m18794e(mo15719c);
            }
            if (z3) {
                long mo15717a = C4321d.this.f16342d.mo15717a(c4488a);
                c4493c = mo15717a != -9223372036854775807L ? C4490f0.m19458h(false, mo15717a) : C4490f0.f17350d;
            } else {
                c4493c = C4490f0.f17349c;
            }
            boolean z4 = !c4493c.mo15734c();
            C4321d.this.f16346h.mo8338x(c2279w, c4507h0.f17378c, iOException, z4);
            if (z4) {
                C4321d.this.f16342d.mo15718b(c4507h0.f17376a);
            }
            return c4493c;
        }

        /* renamed from: v */
        public void mo15295v() {
            this.f16356b.mo15731l();
        }
    }

    public C4321d(AbstractC4299j abstractC4299j, AbstractC4487e0 abstractC4487e0, AbstractC4338j abstractC4338j) {
        this(abstractC4299j, abstractC4487e0, abstractC4338j, 3.5d);
    }

    public C4321d(AbstractC4299j abstractC4299j, AbstractC4487e0 abstractC4487e0, AbstractC4338j abstractC4338j, double d) {
        this.f16340b = abstractC4299j;
        this.f16341c = abstractC4338j;
        this.f16342d = abstractC4487e0;
        this.f16345g = d;
        this.f16344f = new ArrayList();
        this.f16343e = new HashMap<>();
        this.f16354p = -9223372036854775807L;
    }

    /* renamed from: A */
    private static C4327g.C4331d m18751A(C4327g c4327g, C4327g c4327g2) {
        int i = (int) (c4327g2.f16394i - c4327g.f16394i);
        List<C4327g.C4331d> list = c4327g.f16401p;
        if (i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    /* renamed from: B */
    public C4327g m18752B(C4327g c4327g, C4327g c4327g2) {
        return !c4327g2.mo15302f(c4327g) ? c4327g2.f16398m ? c4327g.mo15300d() : c4327g : c4327g2.mo15299c(m18754D(c4327g, c4327g2), m18753C(c4327g, c4327g2));
    }

    /* renamed from: C */
    private int m18753C(C4327g c4327g, C4327g c4327g2) {
        C4327g.C4331d m18751A;
        if (c4327g2.f16392g) {
            return c4327g2.f16393h;
        }
        C4327g c4327g3 = this.f16352n;
        int i = c4327g3 != null ? c4327g3.f16393h : 0;
        return (c4327g == null || (m18751A = m18751A(c4327g, c4327g2)) == null) ? i : (c4327g.f16393h + m18751A.f16416d) - c4327g2.f16401p.get(0).f16416d;
    }

    /* renamed from: D */
    private long m18754D(C4327g c4327g, C4327g c4327g2) {
        if (c4327g2.f16399n) {
            return c4327g2.f16391f;
        }
        C4327g c4327g3 = this.f16352n;
        long j = c4327g3 != null ? c4327g3.f16391f : 0L;
        if (c4327g == null) {
            return j;
        }
        int size = c4327g.f16401p.size();
        C4327g.C4331d m18751A = m18751A(c4327g, c4327g2);
        return m18751A != null ? c4327g.f16391f + m18751A.f16417e : ((long) size) == c4327g2.f16394i - c4327g.f16394i ? c4327g.mo15301e() : j;
    }

    /* renamed from: E */
    private Uri m18755E(Uri uri) {
        C4327g.C4330c c4330c;
        C4327g c4327g = this.f16352n;
        if (c4327g == null || !c4327g.f16405t.f16428e || (c4330c = c4327g.f16403r.get(uri)) == null) {
            return uri;
        }
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(c4330c.f16409b));
        int i = c4330c.f16410c;
        if (i != -1) {
            buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
        }
        return buildUpon.build();
    }

    /* renamed from: F */
    private boolean m18756F(Uri uri) {
        List<C4324f.C4326b> list = this.f16350l.f16370f;
        for (int i = 0; i < list.size(); i++) {
            if (uri.equals(list.get(i).f16383a)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: G */
    public boolean m18757G() {
        List<C4324f.C4326b> list = this.f16350l.f16370f;
        int size = list.size();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            C4322a c4322a = (C4322a) C2427f.m11766e(this.f16343e.get(list.get(i).f16383a));
            if (elapsedRealtime > c4322a.f16362h) {
                Uri uri = c4322a.f16355a;
                this.f16351m = uri;
                c4322a.m18798o(m18755E(uri));
                return true;
            }
        }
        return false;
    }

    /* renamed from: H */
    private void m18758H(Uri uri) {
        if (uri.equals(this.f16351m) || !m18756F(uri)) {
            return;
        }
        C4327g c4327g = this.f16352n;
        if (c4327g != null && c4327g.f16398m) {
            return;
        }
        this.f16351m = uri;
        this.f16343e.get(uri).m18798o(m18755E(uri));
    }

    /* renamed from: I */
    public boolean m18759I(Uri uri, long j) {
        int size = this.f16344f.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            z |= !this.f16344f.get(i).mo15217f(uri, j);
        }
        return z;
    }

    /* renamed from: M */
    public void m18760M(Uri uri, C4327g c4327g) {
        if (uri.equals(this.f16351m)) {
            if (this.f16352n == null) {
                this.f16353o = !c4327g.f16398m;
                this.f16354p = c4327g.f16391f;
            }
            this.f16352n = c4327g;
            this.f16349k.mo15175c(c4327g);
        }
        int size = this.f16344f.size();
        for (int i = 0; i < size; i++) {
            this.f16344f.get(i).mo15216a();
        }
    }

    /* renamed from: z */
    private void m18773z(List<Uri> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Uri uri = list.get(i);
            this.f16343e.put(uri, new C4322a(uri));
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
    /* renamed from: J */
    public void mo8364k(C4507h0<AbstractC4334h> c4507h0, long j, long j2, boolean z) {
        C2279w c2279w = new C2279w(c4507h0.f17376a, c4507h0.f17377b, c4507h0.mo15752f(), c4507h0.mo15750d(), j, j2, c4507h0.mo15749b());
        this.f16342d.mo15718b(c4507h0.f17376a);
        this.f16346h.mo8331q(c2279w, 4);
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
    /* renamed from: K */
    public void mo8365l(C4507h0<AbstractC4334h> c4507h0, long j, long j2) {
        AbstractC4334h mo15751e = c4507h0.mo15751e();
        boolean z = mo15751e instanceof C4327g;
        C4324f m18816e = z ? C4324f.m18816e(mo15751e.f16429a) : (C4324f) mo15751e;
        this.f16350l = m18816e;
        this.f16351m = m18816e.f16370f.get(0).f16383a;
        m18773z(m18816e.f16369e);
        C2279w c2279w = new C2279w(c4507h0.f17376a, c4507h0.f17377b, c4507h0.mo15752f(), c4507h0.mo15750d(), j, j2, c4507h0.mo15749b());
        C4322a c4322a = this.f16343e.get(this.f16351m);
        if (z) {
            c4322a.m18799u((C4327g) mo15751e, c2279w);
        } else {
            c4322a.mo15290m();
        }
        this.f16342d.mo15718b(c4507h0.f17376a);
        this.f16346h.mo8334t(c2279w, 4);
    }

    @Override // com.google.android.exoplayer2.upstream.C4490f0.AbstractC4492b
    /* renamed from: L */
    public C4490f0.C4493c mo8366t(C4507h0<AbstractC4334h> c4507h0, long j, long j2, IOException iOException, int i) {
        C2279w c2279w = new C2279w(c4507h0.f17376a, c4507h0.f17377b, c4507h0.mo15752f(), c4507h0.mo15750d(), j, j2, c4507h0.mo15749b());
        long mo15717a = this.f16342d.mo15717a(new AbstractC4487e0.C4488a(c2279w, new C2189a0(c4507h0.f17378c), iOException, i));
        boolean z = mo15717a == -9223372036854775807L;
        this.f16346h.mo8338x(c2279w, c4507h0.f17378c, iOException, z);
        if (z) {
            this.f16342d.mo15718b(c4507h0.f17376a);
        }
        return z ? C4490f0.f17350d : C4490f0.m19458h(false, mo15717a);
    }

    @Override // com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k
    /* renamed from: a */
    public boolean mo15275a(Uri uri) {
        return this.f16343e.get(uri).mo15288h();
    }

    @Override // com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k
    /* renamed from: b */
    public void mo15276b(AbstractC4339k.AbstractC4341b abstractC4341b) {
        this.f16344f.remove(abstractC4341b);
    }

    @Override // com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k
    /* renamed from: c */
    public void mo15277c(Uri uri) {
        this.f16343e.get(uri).mo15291p();
    }

    @Override // com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k
    /* renamed from: d */
    public long mo15278d() {
        return this.f16354p;
    }

    @Override // com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k
    /* renamed from: e */
    public C4324f mo15279e() {
        return this.f16350l;
    }

    @Override // com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k
    /* renamed from: f */
    public void mo15280f(Uri uri, AbstractC2204g0.C2205a c2205a, AbstractC4339k.AbstractC4344e abstractC4344e) {
        this.f16348j = C2458p0.m11990w();
        this.f16346h = c2205a;
        this.f16349k = abstractC4344e;
        C4507h0 c4507h0 = new C4507h0(this.f16340b.mo15187a(4), uri, 4, this.f16341c.mo15271b());
        C2427f.m11767f(this.f16347i == null);
        C4490f0 c4490f0 = new C4490f0("DefaultHlsPlaylistTracker:MasterPlaylist");
        this.f16347i = c4490f0;
        c2205a.mo8340z(new C2279w(c4507h0.f17376a, c4507h0.f17377b, c4490f0.mo15733n(c4507h0, this, this.f16342d.mo15720d(c4507h0.f17378c))), c4507h0.f17378c);
    }

    @Override // com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k
    /* renamed from: g */
    public void mo15281g() {
        C4490f0 c4490f0 = this.f16347i;
        if (c4490f0 != null) {
            c4490f0.mo15042a();
        }
        Uri uri = this.f16351m;
        if (uri != null) {
            mo15277c(uri);
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k
    /* renamed from: h */
    public void mo15282h(Uri uri) {
        this.f16343e.get(uri).mo15290m();
    }

    @Override // com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k
    /* renamed from: i */
    public void mo15283i(AbstractC4339k.AbstractC4341b abstractC4341b) {
        C2427f.m11766e(abstractC4341b);
        this.f16344f.add(abstractC4341b);
    }

    @Override // com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k
    public boolean isLive() {
        return this.f16353o;
    }

    @Override // com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k
    /* renamed from: j */
    public C4327g mo15285j(Uri uri, boolean z) {
        C4327g mo15287g = this.f16343e.get(uri).mo15287g();
        if (mo15287g != null && z) {
            m18758H(uri);
        }
        return mo15287g;
    }

    @Override // com.google.android.exoplayer2.source.hls.p321v.AbstractC4339k
    public void stop() {
        this.f16351m = null;
        this.f16352n = null;
        this.f16350l = null;
        this.f16354p = -9223372036854775807L;
        this.f16347i.mo15731l();
        this.f16347i = null;
        for (C4322a c4322a : this.f16343e.values()) {
            c4322a.mo15295v();
        }
        this.f16348j.removeCallbacksAndMessages(null);
        this.f16348j = null;
        this.f16343e.clear();
    }
}
