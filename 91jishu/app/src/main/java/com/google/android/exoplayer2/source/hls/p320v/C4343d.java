package com.google.android.exoplayer2.source.hls.p320v;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.source.hls.AbstractC4321j;
import com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k;
import com.google.android.exoplayer2.source.hls.p320v.C4343d;
import com.google.android.exoplayer2.source.hls.p320v.C4346f;
import com.google.android.exoplayer2.source.hls.p320v.C4349g;
import com.google.android.exoplayer2.source.hls.p320v.C4357i;
import com.google.android.exoplayer2.upstream.AbstractC4498c0;
import com.google.android.exoplayer2.upstream.AbstractC4509e0;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4512f0;
import com.google.android.exoplayer2.upstream.C4529h0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0;
import p063c.p118i.p119a.p120a.p151m2.C2207a0;
import p063c.p118i.p119a.p120a.p151m2.C2297w;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p184b.C2751v;

/* renamed from: com.google.android.exoplayer2.source.hls.v.d */
/* loaded from: classes.dex */
public final class C4343d implements AbstractC4361k, C4512f0.AbstractC4514b<C4529h0<AbstractC4356h>> {

    /* renamed from: a */
    public static final AbstractC4361k.AbstractC4362a f16352a = C4341b.f16351a;

    /* renamed from: b */
    private final AbstractC4321j f16353b;

    /* renamed from: c */
    private final AbstractC4360j f16354c;

    /* renamed from: d */
    private final AbstractC4509e0 f16355d;

    /* renamed from: e */
    private final HashMap<Uri, C4344a> f16356e;

    /* renamed from: f */
    private final List<AbstractC4361k.AbstractC4363b> f16357f;

    /* renamed from: g */
    private final double f16358g;

    /* renamed from: h */
    private AbstractC2222g0.C2223a f16359h;

    /* renamed from: i */
    private C4512f0 f16360i;

    /* renamed from: j */
    private Handler f16361j;

    /* renamed from: k */
    private AbstractC4361k.AbstractC4366e f16362k;

    /* renamed from: l */
    private C4346f f16363l;

    /* renamed from: m */
    private Uri f16364m;

    /* renamed from: n */
    private C4349g f16365n;

    /* renamed from: o */
    private boolean f16366o;

    /* renamed from: p */
    private long f16367p;

    /* renamed from: com.google.android.exoplayer2.source.hls.v.d$a */
    /* loaded from: classes.dex */
    public final class C4344a implements C4512f0.AbstractC4514b<C4529h0<AbstractC4356h>> {

        /* renamed from: a */
        private final Uri f16368a;

        /* renamed from: b */
        private final C4512f0 f16369b = new C4512f0("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* renamed from: c */
        private final AbstractC4576o f16370c;

        /* renamed from: d */
        private C4349g f16371d;

        /* renamed from: e */
        private long f16372e;

        /* renamed from: f */
        private long f16373f;

        /* renamed from: g */
        private long f16374g;

        /* renamed from: h */
        private long f16375h;

        /* renamed from: i */
        private boolean f16376i;

        /* renamed from: j */
        private IOException f16377j;

        public C4344a(Uri uri) {
            C4343d.this = r2;
            this.f16368a = uri;
            this.f16370c = r2.f16353b.mo11976a(4);
        }

        /* renamed from: e */
        private boolean m11826e(long j) {
            this.f16375h = SystemClock.elapsedRealtime() + j;
            return this.f16368a.equals(C4343d.this.f16364m) && !C4343d.this.m11850G();
        }

        /* renamed from: f */
        private Uri m11825f() {
            C4349g c4349g = this.f16371d;
            if (c4349g != null) {
                C4349g.C4355f c4355f = c4349g.f16418t;
                if (c4355f.f16437a != -9223372036854775807L || c4355f.f16441e) {
                    Uri.Builder buildUpon = this.f16368a.buildUpon();
                    C4349g c4349g2 = this.f16371d;
                    if (c4349g2.f16418t.f16441e) {
                        buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(c4349g2.f16407i + c4349g2.f16414p.size()));
                        C4349g c4349g3 = this.f16371d;
                        if (c4349g3.f16410l != -9223372036854775807L) {
                            List<C4349g.C4351b> list = c4349g3.f16415q;
                            int size = list.size();
                            if (!list.isEmpty() && ((C4349g.C4351b) C2751v.m16135b(list)).f16420m) {
                                size--;
                            }
                            buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                        }
                    }
                    C4349g.C4355f c4355f2 = this.f16371d.f16418t;
                    if (c4355f2.f16437a != -9223372036854775807L) {
                        buildUpon.appendQueryParameter("_HLS_skip", c4355f2.f16438b ? "v2" : "YES");
                    }
                    return buildUpon.build();
                }
            }
            return this.f16368a;
        }

        /* renamed from: i */
        public /* synthetic */ void m11821j(Uri uri) {
            this.f16376i = false;
            m11819n(uri);
        }

        /* renamed from: n */
        private void m11819n(Uri uri) {
            C4529h0 c4529h0 = new C4529h0(this.f16370c, uri, 4, C4343d.this.f16354c.mo11767a(C4343d.this.f16363l, this.f16371d));
            C4343d.this.f16359h.m18435z(new C2297w(c4529h0.f17389a, c4529h0.f17390b, this.f16369b.m11222n(c4529h0, this, C4343d.this.f16355d.mo10948d(c4529h0.f17391c))), c4529h0.f17391c);
        }

        /* renamed from: o */
        public void m11818o(final Uri uri) {
            this.f16375h = 0L;
            if (this.f16376i || this.f16369b.m11226j() || this.f16369b.m11227i()) {
                return;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime >= this.f16374g) {
                m11819n(uri);
                return;
            }
            this.f16376i = true;
            C4343d.this.f16361j.postDelayed(new Runnable() { // from class: com.google.android.exoplayer2.source.hls.v.a
                {
                    C4343d.C4344a.this = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C4343d.C4344a.this.m11821j(uri);
                }
            }, this.f16374g - elapsedRealtime);
        }

        /* renamed from: u */
        public void m11813u(C4349g c4349g, C2297w c2297w) {
            C4349g c4349g2 = this.f16371d;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f16372e = elapsedRealtime;
            C4349g m11855B = C4343d.this.m11855B(c4349g2, c4349g);
            this.f16371d = m11855B;
            boolean z = true;
            if (m11855B != c4349g2) {
                this.f16377j = null;
                this.f16373f = elapsedRealtime;
                C4343d.this.m11844M(this.f16368a, m11855B);
            } else if (!m11855B.f16411m) {
                C4349g c4349g3 = this.f16371d;
                if (c4349g.f16407i + c4349g.f16414p.size() < c4349g3.f16407i) {
                    this.f16377j = new AbstractC4361k.C4364c(this.f16368a);
                    C4343d.this.m11848I(this.f16368a, -9223372036854775807L);
                } else if (elapsedRealtime - this.f16373f > C1856i0.m19598d(c4349g3.f16409k) * C4343d.this.f16358g) {
                    this.f16377j = new AbstractC4361k.C4365d(this.f16368a);
                    long mo10949c = C4343d.this.f16355d.mo10949c(new AbstractC4509e0.C4510a(c2297w, new C2207a0(4), this.f16377j, 1));
                    C4343d.this.m11848I(this.f16368a, mo10949c);
                    if (mo10949c != -9223372036854775807L) {
                        m11826e(mo10949c);
                    }
                }
            }
            long j = 0;
            C4349g c4349g4 = this.f16371d;
            if (!c4349g4.f16418t.f16441e) {
                j = c4349g4.f16409k;
                if (c4349g4 == c4349g2) {
                    j /= 2;
                }
            }
            this.f16374g = elapsedRealtime + C1856i0.m19598d(j);
            if (this.f16371d.f16410l == -9223372036854775807L && !this.f16368a.equals(C4343d.this.f16364m)) {
                z = false;
            }
            if (!z || this.f16371d.f16411m) {
                return;
            }
            m11818o(m11825f());
        }

        /* renamed from: g */
        public C4349g m11824g() {
            return this.f16371d;
        }

        /* renamed from: h */
        public boolean m11823h() {
            int i;
            if (this.f16371d == null) {
                return false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long max = Math.max(30000L, C1856i0.m19598d(this.f16371d.f16417s));
            C4349g c4349g = this.f16371d;
            return c4349g.f16411m || (i = c4349g.f16402d) == 2 || i == 1 || this.f16372e + max > elapsedRealtime;
        }

        /* renamed from: m */
        public void m11820m() {
            m11818o(this.f16368a);
        }

        /* renamed from: p */
        public void m11817p() {
            this.f16369b.mo11208a();
            IOException iOException = this.f16377j;
            if (iOException == null) {
                return;
            }
            throw iOException;
        }

        @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
        /* renamed from: q */
        public void mo11221k(C4529h0<AbstractC4356h> c4529h0, long j, long j2, boolean z) {
            C2297w c2297w = new C2297w(c4529h0.f17389a, c4529h0.f17390b, c4529h0.m11194f(), c4529h0.m11196d(), j, j2, c4529h0.m11198b());
            C4343d.this.f16355d.mo10950b(c4529h0.f17389a);
            C4343d.this.f16359h.m18444q(c2297w, 4);
        }

        @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
        /* renamed from: r */
        public void mo11220l(C4529h0<AbstractC4356h> c4529h0, long j, long j2) {
            AbstractC4356h m11195e = c4529h0.m11195e();
            C2297w c2297w = new C2297w(c4529h0.f17389a, c4529h0.f17390b, c4529h0.m11194f(), c4529h0.m11196d(), j, j2, c4529h0.m11198b());
            if (m11195e instanceof C4349g) {
                m11813u((C4349g) m11195e, c2297w);
                C4343d.this.f16359h.m18441t(c2297w, 4);
            } else {
                this.f16377j = new C1852h1("Loaded playlist has unexpected type.");
                C4343d.this.f16359h.m18437x(c2297w, 4, this.f16377j, true);
            }
            C4343d.this.f16355d.mo10950b(c4529h0.f17389a);
        }

        @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
        /* renamed from: s */
        public C4512f0.C4515c mo11219t(C4529h0<AbstractC4356h> c4529h0, long j, long j2, IOException iOException, int i) {
            C4512f0.C4515c c4515c;
            C2297w c2297w = new C2297w(c4529h0.f17389a, c4529h0.f17390b, c4529h0.m11194f(), c4529h0.m11196d(), j, j2, c4529h0.m11198b());
            boolean z = iOException instanceof C4357i.C4358a;
            if ((c4529h0.m11194f().getQueryParameter("_HLS_msn") != null) || z) {
                int i2 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                if (iOException instanceof AbstractC4498c0.C4504f) {
                    i2 = ((AbstractC4498c0.C4504f) iOException).f17347c;
                }
                if (z || i2 == 400 || i2 == 503) {
                    this.f16374g = SystemClock.elapsedRealtime();
                    m11820m();
                    ((AbstractC2222g0.C2223a) C2476p0.m17387i(C4343d.this.f16359h)).m18437x(c2297w, c4529h0.f17391c, iOException, true);
                    return C4512f0.f17362c;
                }
            }
            AbstractC4509e0.C4510a c4510a = new AbstractC4509e0.C4510a(c2297w, new C2207a0(c4529h0.f17391c), iOException, i);
            long mo10949c = C4343d.this.f16355d.mo10949c(c4510a);
            boolean z2 = mo10949c != -9223372036854775807L;
            boolean z3 = C4343d.this.m11848I(this.f16368a, mo10949c) || !z2;
            if (z2) {
                z3 |= m11826e(mo10949c);
            }
            if (z3) {
                long mo10951a = C4343d.this.f16355d.mo10951a(c4510a);
                c4515c = mo10951a != -9223372036854775807L ? C4512f0.m11228h(false, mo10951a) : C4512f0.f17363d;
            } else {
                c4515c = C4512f0.f17362c;
            }
            boolean z4 = !c4515c.m11216c();
            C4343d.this.f16359h.m18437x(c2297w, c4529h0.f17391c, iOException, z4);
            if (z4) {
                C4343d.this.f16355d.mo10950b(c4529h0.f17389a);
            }
            return c4515c;
        }

        /* renamed from: v */
        public void m11812v() {
            this.f16369b.m11224l();
        }
    }

    public C4343d(AbstractC4321j abstractC4321j, AbstractC4509e0 abstractC4509e0, AbstractC4360j abstractC4360j) {
        this(abstractC4321j, abstractC4509e0, abstractC4360j, 3.5d);
    }

    public C4343d(AbstractC4321j abstractC4321j, AbstractC4509e0 abstractC4509e0, AbstractC4360j abstractC4360j, double d) {
        this.f16353b = abstractC4321j;
        this.f16354c = abstractC4360j;
        this.f16355d = abstractC4509e0;
        this.f16358g = d;
        this.f16357f = new ArrayList();
        this.f16356e = new HashMap<>();
        this.f16367p = -9223372036854775807L;
    }

    /* renamed from: A */
    private static C4349g.C4353d m11856A(C4349g c4349g, C4349g c4349g2) {
        int i = (int) (c4349g2.f16407i - c4349g.f16407i);
        List<C4349g.C4353d> list = c4349g.f16414p;
        if (i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    /* renamed from: B */
    public C4349g m11855B(C4349g c4349g, C4349g c4349g2) {
        return !c4349g2.m11800f(c4349g) ? c4349g2.f16411m ? c4349g.m11802d() : c4349g : c4349g2.m11803c(m11853D(c4349g, c4349g2), m11854C(c4349g, c4349g2));
    }

    /* renamed from: C */
    private int m11854C(C4349g c4349g, C4349g c4349g2) {
        C4349g.C4353d m11856A;
        if (c4349g2.f16405g) {
            return c4349g2.f16406h;
        }
        C4349g c4349g3 = this.f16365n;
        int i = c4349g3 != null ? c4349g3.f16406h : 0;
        return (c4349g == null || (m11856A = m11856A(c4349g, c4349g2)) == null) ? i : (c4349g.f16406h + m11856A.f16429d) - c4349g2.f16414p.get(0).f16429d;
    }

    /* renamed from: D */
    private long m11853D(C4349g c4349g, C4349g c4349g2) {
        if (c4349g2.f16412n) {
            return c4349g2.f16404f;
        }
        C4349g c4349g3 = this.f16365n;
        long j = c4349g3 != null ? c4349g3.f16404f : 0L;
        if (c4349g == null) {
            return j;
        }
        int size = c4349g.f16414p.size();
        C4349g.C4353d m11856A = m11856A(c4349g, c4349g2);
        return m11856A != null ? c4349g.f16404f + m11856A.f16430e : ((long) size) == c4349g2.f16407i - c4349g.f16407i ? c4349g.m11801e() : j;
    }

    /* renamed from: E */
    private Uri m11852E(Uri uri) {
        C4349g.C4352c c4352c;
        C4349g c4349g = this.f16365n;
        if (c4349g == null || !c4349g.f16418t.f16441e || (c4352c = c4349g.f16416r.get(uri)) == null) {
            return uri;
        }
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(c4352c.f16422b));
        int i = c4352c.f16423c;
        if (i != -1) {
            buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
        }
        return buildUpon.build();
    }

    /* renamed from: F */
    private boolean m11851F(Uri uri) {
        List<C4346f.C4348b> list = this.f16363l.f16383f;
        for (int i = 0; i < list.size(); i++) {
            if (uri.equals(list.get(i).f16396a)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: G */
    public boolean m11850G() {
        List<C4346f.C4348b> list = this.f16363l.f16383f;
        int size = list.size();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            C4344a c4344a = (C4344a) C2445f.m17560e(this.f16356e.get(list.get(i).f16396a));
            if (elapsedRealtime > c4344a.f16375h) {
                Uri uri = c4344a.f16368a;
                this.f16364m = uri;
                c4344a.m11818o(m11852E(uri));
                return true;
            }
        }
        return false;
    }

    /* renamed from: H */
    private void m11849H(Uri uri) {
        if (uri.equals(this.f16364m) || !m11851F(uri)) {
            return;
        }
        C4349g c4349g = this.f16365n;
        if (c4349g != null && c4349g.f16411m) {
            return;
        }
        this.f16364m = uri;
        this.f16356e.get(uri).m11818o(m11852E(uri));
    }

    /* renamed from: I */
    public boolean m11848I(Uri uri, long j) {
        int size = this.f16357f.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            z |= !this.f16357f.get(i).mo11753f(uri, j);
        }
        return z;
    }

    /* renamed from: M */
    public void m11844M(Uri uri, C4349g c4349g) {
        if (uri.equals(this.f16364m)) {
            if (this.f16365n == null) {
                this.f16366o = !c4349g.f16411m;
                this.f16367p = c4349g.f16404f;
            }
            this.f16365n = c4349g;
            this.f16362k.mo11752c(c4349g);
        }
        int size = this.f16357f.size();
        for (int i = 0; i < size; i++) {
            this.f16357f.get(i).mo11754a();
        }
    }

    /* renamed from: z */
    private void m11831z(List<Uri> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Uri uri = list.get(i);
            this.f16356e.put(uri, new C4344a(uri));
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
    /* renamed from: J */
    public void mo11221k(C4529h0<AbstractC4356h> c4529h0, long j, long j2, boolean z) {
        C2297w c2297w = new C2297w(c4529h0.f17389a, c4529h0.f17390b, c4529h0.m11194f(), c4529h0.m11196d(), j, j2, c4529h0.m11198b());
        this.f16355d.mo10950b(c4529h0.f17389a);
        this.f16359h.m18444q(c2297w, 4);
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
    /* renamed from: K */
    public void mo11220l(C4529h0<AbstractC4356h> c4529h0, long j, long j2) {
        AbstractC4356h m11195e = c4529h0.m11195e();
        boolean z = m11195e instanceof C4349g;
        C4346f m11808e = z ? C4346f.m11808e(m11195e.f16442a) : (C4346f) m11195e;
        this.f16363l = m11808e;
        this.f16364m = m11808e.f16383f.get(0).f16396a;
        m11831z(m11808e.f16382e);
        C2297w c2297w = new C2297w(c4529h0.f17389a, c4529h0.f17390b, c4529h0.m11194f(), c4529h0.m11196d(), j, j2, c4529h0.m11198b());
        C4344a c4344a = this.f16356e.get(this.f16364m);
        if (z) {
            c4344a.m11813u((C4349g) m11195e, c2297w);
        } else {
            c4344a.m11820m();
        }
        this.f16355d.mo10950b(c4529h0.f17389a);
        this.f16359h.m18441t(c2297w, 4);
    }

    @Override // com.google.android.exoplayer2.upstream.C4512f0.AbstractC4514b
    /* renamed from: L */
    public C4512f0.C4515c mo11219t(C4529h0<AbstractC4356h> c4529h0, long j, long j2, IOException iOException, int i) {
        C2297w c2297w = new C2297w(c4529h0.f17389a, c4529h0.f17390b, c4529h0.m11194f(), c4529h0.m11196d(), j, j2, c4529h0.m11198b());
        long mo10951a = this.f16355d.mo10951a(new AbstractC4509e0.C4510a(c2297w, new C2207a0(c4529h0.f17391c), iOException, i));
        boolean z = mo10951a == -9223372036854775807L;
        this.f16359h.m18437x(c2297w, c4529h0.f17391c, iOException, z);
        if (z) {
            this.f16355d.mo10950b(c4529h0.f17389a);
        }
        return z ? C4512f0.f17363d : C4512f0.m11228h(false, mo10951a);
    }

    @Override // com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k
    /* renamed from: a */
    public boolean mo11765a(Uri uri) {
        return this.f16356e.get(uri).m11823h();
    }

    @Override // com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k
    /* renamed from: b */
    public void mo11764b(AbstractC4361k.AbstractC4363b abstractC4363b) {
        this.f16357f.remove(abstractC4363b);
    }

    @Override // com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k
    /* renamed from: c */
    public void mo11763c(Uri uri) {
        this.f16356e.get(uri).m11817p();
    }

    @Override // com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k
    /* renamed from: d */
    public long mo11762d() {
        return this.f16367p;
    }

    @Override // com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k
    /* renamed from: e */
    public C4346f mo11761e() {
        return this.f16363l;
    }

    @Override // com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k
    /* renamed from: f */
    public void mo11760f(Uri uri, AbstractC2222g0.C2223a c2223a, AbstractC4361k.AbstractC4366e abstractC4366e) {
        this.f16361j = C2476p0.m17359w();
        this.f16359h = c2223a;
        this.f16362k = abstractC4366e;
        C4529h0 c4529h0 = new C4529h0(this.f16353b.mo11976a(4), uri, 4, this.f16354c.mo11766b());
        C2445f.m17559f(this.f16360i == null);
        C4512f0 c4512f0 = new C4512f0("DefaultHlsPlaylistTracker:MasterPlaylist");
        this.f16360i = c4512f0;
        c2223a.m18435z(new C2297w(c4529h0.f17389a, c4529h0.f17390b, c4512f0.m11222n(c4529h0, this, this.f16355d.mo10948d(c4529h0.f17391c))), c4529h0.f17391c);
    }

    @Override // com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k
    /* renamed from: g */
    public void mo11759g() {
        C4512f0 c4512f0 = this.f16360i;
        if (c4512f0 != null) {
            c4512f0.mo11208a();
        }
        Uri uri = this.f16364m;
        if (uri != null) {
            mo11763c(uri);
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k
    /* renamed from: h */
    public void mo11758h(Uri uri) {
        this.f16356e.get(uri).m11820m();
    }

    @Override // com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k
    /* renamed from: i */
    public void mo11757i(AbstractC4361k.AbstractC4363b abstractC4363b) {
        C2445f.m17560e(abstractC4363b);
        this.f16357f.add(abstractC4363b);
    }

    @Override // com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k
    public boolean isLive() {
        return this.f16366o;
    }

    @Override // com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k
    /* renamed from: j */
    public C4349g mo11756j(Uri uri, boolean z) {
        C4349g m11824g = this.f16356e.get(uri).m11824g();
        if (m11824g != null && z) {
            m11849H(uri);
        }
        return m11824g;
    }

    @Override // com.google.android.exoplayer2.source.hls.p320v.AbstractC4361k
    public void stop() {
        this.f16364m = null;
        this.f16365n = null;
        this.f16363l = null;
        this.f16367p = -9223372036854775807L;
        this.f16360i.m11224l();
        this.f16360i = null;
        for (C4344a c4344a : this.f16356e.values()) {
            c4344a.m11812v();
        }
        this.f16361j.removeCallbacksAndMessages(null);
        this.f16361j = null;
        this.f16356e.clear();
    }
}
