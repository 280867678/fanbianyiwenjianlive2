package com.google.android.exoplayer2.source.hls.p325v;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.source.hls.AbstractC4394j;
import com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k;
import com.google.android.exoplayer2.source.hls.p325v.C4416d;
import com.google.android.exoplayer2.source.hls.p325v.C4419f;
import com.google.android.exoplayer2.source.hls.p325v.C4422g;
import com.google.android.exoplayer2.source.hls.p325v.C4430i;
import com.google.android.exoplayer2.upstream.AbstractC4571c0;
import com.google.android.exoplayer2.upstream.AbstractC4582e0;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4585f0;
import com.google.android.exoplayer2.upstream.C4602h0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0;
import p063c.p120j.p121a.p122a.p153m2.C2231a0;
import p063c.p120j.p121a.p122a.p153m2.C2321w;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p184b.p186b.C2775v;

/* renamed from: com.google.android.exoplayer2.source.hls.v.d */
/* loaded from: classes.dex */
public final class C4416d implements AbstractC4434k, C4585f0.AbstractC4587b<C4602h0<AbstractC4429h>> {

    /* renamed from: a */
    public static final AbstractC4434k.AbstractC4435a f16525a = C4414b.f16524a;

    /* renamed from: b */
    private final AbstractC4394j f16526b;

    /* renamed from: c */
    private final AbstractC4433j f16527c;

    /* renamed from: d */
    private final AbstractC4582e0 f16528d;

    /* renamed from: e */
    private final HashMap<Uri, C4417a> f16529e;

    /* renamed from: f */
    private final List<AbstractC4434k.AbstractC4436b> f16530f;

    /* renamed from: g */
    private final double f16531g;

    /* renamed from: h */
    private AbstractC2246g0.C2247a f16532h;

    /* renamed from: i */
    private C4585f0 f16533i;

    /* renamed from: j */
    private Handler f16534j;

    /* renamed from: k */
    private AbstractC4434k.AbstractC4439e f16535k;

    /* renamed from: l */
    private C4419f f16536l;

    /* renamed from: m */
    private Uri f16537m;

    /* renamed from: n */
    private C4422g f16538n;

    /* renamed from: o */
    private boolean f16539o;

    /* renamed from: p */
    private long f16540p;

    /* renamed from: com.google.android.exoplayer2.source.hls.v.d$a */
    /* loaded from: classes.dex */
    public final class C4417a implements C4585f0.AbstractC4587b<C4602h0<AbstractC4429h>> {

        /* renamed from: a */
        private final Uri f16541a;

        /* renamed from: b */
        private final C4585f0 f16542b = new C4585f0("DefaultHlsPlaylistTracker:MediaPlaylist");

        /* renamed from: c */
        private final AbstractC4649o f16543c;

        /* renamed from: d */
        private C4422g f16544d;

        /* renamed from: e */
        private long f16545e;

        /* renamed from: f */
        private long f16546f;

        /* renamed from: g */
        private long f16547g;

        /* renamed from: h */
        private long f16548h;

        /* renamed from: i */
        private boolean f16549i;

        /* renamed from: j */
        private IOException f16550j;

        public C4417a(Uri uri) {
            C4416d.this = r2;
            this.f16541a = uri;
            this.f16543c = r2.f16526b.mo12886a(4);
        }

        /* renamed from: e */
        private boolean m12736e(long j) {
            this.f16548h = SystemClock.elapsedRealtime() + j;
            return this.f16541a.equals(C4416d.this.f16537m) && !C4416d.this.m12760G();
        }

        /* renamed from: f */
        private Uri m12735f() {
            C4422g c4422g = this.f16544d;
            if (c4422g != null) {
                C4422g.C4428f c4428f = c4422g.f16591t;
                if (c4428f.f16610a != -9223372036854775807L || c4428f.f16614e) {
                    Uri.Builder buildUpon = this.f16541a.buildUpon();
                    C4422g c4422g2 = this.f16544d;
                    if (c4422g2.f16591t.f16614e) {
                        buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(c4422g2.f16580i + c4422g2.f16587p.size()));
                        C4422g c4422g3 = this.f16544d;
                        if (c4422g3.f16583l != -9223372036854775807L) {
                            List<C4422g.C4424b> list = c4422g3.f16588q;
                            int size = list.size();
                            if (!list.isEmpty() && ((C4422g.C4424b) C2775v.m17142b(list)).f16593m) {
                                size--;
                            }
                            buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                        }
                    }
                    C4422g.C4428f c4428f2 = this.f16544d.f16591t;
                    if (c4428f2.f16610a != -9223372036854775807L) {
                        buildUpon.appendQueryParameter("_HLS_skip", c4428f2.f16611b ? "v2" : "YES");
                    }
                    return buildUpon.build();
                }
            }
            return this.f16541a;
        }

        /* renamed from: i */
        public /* synthetic */ void m12731j(Uri uri) {
            this.f16549i = false;
            m12729n(uri);
        }

        /* renamed from: n */
        private void m12729n(Uri uri) {
            C4602h0 c4602h0 = new C4602h0(this.f16543c, uri, 4, C4416d.this.f16527c.mo12677a(C4416d.this.f16536l, this.f16544d));
            C4416d.this.f16532h.m19442z(new C2321w(c4602h0.f17562a, c4602h0.f17563b, this.f16542b.m12132n(c4602h0, this, C4416d.this.f16528d.mo11858d(c4602h0.f17564c))), c4602h0.f17564c);
        }

        /* renamed from: o */
        public void m12728o(final Uri uri) {
            this.f16548h = 0L;
            if (this.f16549i || this.f16542b.m12136j() || this.f16542b.m12137i()) {
                return;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime >= this.f16547g) {
                m12729n(uri);
                return;
            }
            this.f16549i = true;
            C4416d.this.f16534j.postDelayed(new Runnable() { // from class: com.google.android.exoplayer2.source.hls.v.a
                {
                    C4416d.C4417a.this = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C4416d.C4417a.this.m12731j(uri);
                }
            }, this.f16547g - elapsedRealtime);
        }

        /* renamed from: u */
        public void m12723u(C4422g c4422g, C2321w c2321w) {
            C4422g c4422g2 = this.f16544d;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f16545e = elapsedRealtime;
            C4422g m12765B = C4416d.this.m12765B(c4422g2, c4422g);
            this.f16544d = m12765B;
            boolean z = true;
            if (m12765B != c4422g2) {
                this.f16550j = null;
                this.f16546f = elapsedRealtime;
                C4416d.this.m12754M(this.f16541a, m12765B);
            } else if (!m12765B.f16584m) {
                C4422g c4422g3 = this.f16544d;
                if (c4422g.f16580i + c4422g.f16587p.size() < c4422g3.f16580i) {
                    this.f16550j = new AbstractC4434k.C4437c(this.f16541a);
                    C4416d.this.m12758I(this.f16541a, -9223372036854775807L);
                } else if (elapsedRealtime - this.f16546f > C1880i0.m20605d(c4422g3.f16582k) * C4416d.this.f16531g) {
                    this.f16550j = new AbstractC4434k.C4438d(this.f16541a);
                    long mo11859c = C4416d.this.f16528d.mo11859c(new AbstractC4582e0.C4583a(c2321w, new C2231a0(4), this.f16550j, 1));
                    C4416d.this.m12758I(this.f16541a, mo11859c);
                    if (mo11859c != -9223372036854775807L) {
                        m12736e(mo11859c);
                    }
                }
            }
            long j = 0;
            C4422g c4422g4 = this.f16544d;
            if (!c4422g4.f16591t.f16614e) {
                j = c4422g4.f16582k;
                if (c4422g4 == c4422g2) {
                    j /= 2;
                }
            }
            this.f16547g = elapsedRealtime + C1880i0.m20605d(j);
            if (this.f16544d.f16583l == -9223372036854775807L && !this.f16541a.equals(C4416d.this.f16537m)) {
                z = false;
            }
            if (!z || this.f16544d.f16584m) {
                return;
            }
            m12728o(m12735f());
        }

        /* renamed from: g */
        public C4422g m12734g() {
            return this.f16544d;
        }

        /* renamed from: h */
        public boolean m12733h() {
            int i;
            if (this.f16544d == null) {
                return false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long max = Math.max(30000L, C1880i0.m20605d(this.f16544d.f16590s));
            C4422g c4422g = this.f16544d;
            return c4422g.f16584m || (i = c4422g.f16575d) == 2 || i == 1 || this.f16545e + max > elapsedRealtime;
        }

        /* renamed from: m */
        public void m12730m() {
            m12728o(this.f16541a);
        }

        /* renamed from: p */
        public void m12727p() {
            this.f16542b.mo12118a();
            IOException iOException = this.f16550j;
            if (iOException == null) {
                return;
            }
            throw iOException;
        }

        @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
        /* renamed from: q */
        public void mo12131k(C4602h0<AbstractC4429h> c4602h0, long j, long j2, boolean z) {
            C2321w c2321w = new C2321w(c4602h0.f17562a, c4602h0.f17563b, c4602h0.m12104f(), c4602h0.m12106d(), j, j2, c4602h0.m12108b());
            C4416d.this.f16528d.mo11860b(c4602h0.f17562a);
            C4416d.this.f16532h.m19451q(c2321w, 4);
        }

        @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
        /* renamed from: r */
        public void mo12130l(C4602h0<AbstractC4429h> c4602h0, long j, long j2) {
            AbstractC4429h m12105e = c4602h0.m12105e();
            C2321w c2321w = new C2321w(c4602h0.f17562a, c4602h0.f17563b, c4602h0.m12104f(), c4602h0.m12106d(), j, j2, c4602h0.m12108b());
            if (m12105e instanceof C4422g) {
                m12723u((C4422g) m12105e, c2321w);
                C4416d.this.f16532h.m19448t(c2321w, 4);
            } else {
                this.f16550j = new C1876h1("Loaded playlist has unexpected type.");
                C4416d.this.f16532h.m19444x(c2321w, 4, this.f16550j, true);
            }
            C4416d.this.f16528d.mo11860b(c4602h0.f17562a);
        }

        @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
        /* renamed from: s */
        public C4585f0.C4588c mo12129t(C4602h0<AbstractC4429h> c4602h0, long j, long j2, IOException iOException, int i) {
            C4585f0.C4588c c4588c;
            C2321w c2321w = new C2321w(c4602h0.f17562a, c4602h0.f17563b, c4602h0.m12104f(), c4602h0.m12106d(), j, j2, c4602h0.m12108b());
            boolean z = iOException instanceof C4430i.C4431a;
            if ((c4602h0.m12104f().getQueryParameter("_HLS_msn") != null) || z) {
                int i2 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
                if (iOException instanceof AbstractC4571c0.C4577f) {
                    i2 = ((AbstractC4571c0.C4577f) iOException).f17520c;
                }
                if (z || i2 == 400 || i2 == 503) {
                    this.f16547g = SystemClock.elapsedRealtime();
                    m12730m();
                    ((AbstractC2246g0.C2247a) C2500p0.m18394i(C4416d.this.f16532h)).m19444x(c2321w, c4602h0.f17564c, iOException, true);
                    return C4585f0.f17535c;
                }
            }
            AbstractC4582e0.C4583a c4583a = new AbstractC4582e0.C4583a(c2321w, new C2231a0(c4602h0.f17564c), iOException, i);
            long mo11859c = C4416d.this.f16528d.mo11859c(c4583a);
            boolean z2 = mo11859c != -9223372036854775807L;
            boolean z3 = C4416d.this.m12758I(this.f16541a, mo11859c) || !z2;
            if (z2) {
                z3 |= m12736e(mo11859c);
            }
            if (z3) {
                long mo11861a = C4416d.this.f16528d.mo11861a(c4583a);
                c4588c = mo11861a != -9223372036854775807L ? C4585f0.m12138h(false, mo11861a) : C4585f0.f17536d;
            } else {
                c4588c = C4585f0.f17535c;
            }
            boolean z4 = !c4588c.m12126c();
            C4416d.this.f16532h.m19444x(c2321w, c4602h0.f17564c, iOException, z4);
            if (z4) {
                C4416d.this.f16528d.mo11860b(c4602h0.f17562a);
            }
            return c4588c;
        }

        /* renamed from: v */
        public void m12722v() {
            this.f16542b.m12134l();
        }
    }

    public C4416d(AbstractC4394j abstractC4394j, AbstractC4582e0 abstractC4582e0, AbstractC4433j abstractC4433j) {
        this(abstractC4394j, abstractC4582e0, abstractC4433j, 3.5d);
    }

    public C4416d(AbstractC4394j abstractC4394j, AbstractC4582e0 abstractC4582e0, AbstractC4433j abstractC4433j, double d) {
        this.f16526b = abstractC4394j;
        this.f16527c = abstractC4433j;
        this.f16528d = abstractC4582e0;
        this.f16531g = d;
        this.f16530f = new ArrayList();
        this.f16529e = new HashMap<>();
        this.f16540p = -9223372036854775807L;
    }

    /* renamed from: A */
    private static C4422g.C4426d m12766A(C4422g c4422g, C4422g c4422g2) {
        int i = (int) (c4422g2.f16580i - c4422g.f16580i);
        List<C4422g.C4426d> list = c4422g.f16587p;
        if (i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    /* renamed from: B */
    public C4422g m12765B(C4422g c4422g, C4422g c4422g2) {
        return !c4422g2.m12710f(c4422g) ? c4422g2.f16584m ? c4422g.m12712d() : c4422g : c4422g2.m12713c(m12763D(c4422g, c4422g2), m12764C(c4422g, c4422g2));
    }

    /* renamed from: C */
    private int m12764C(C4422g c4422g, C4422g c4422g2) {
        C4422g.C4426d m12766A;
        if (c4422g2.f16578g) {
            return c4422g2.f16579h;
        }
        C4422g c4422g3 = this.f16538n;
        int i = c4422g3 != null ? c4422g3.f16579h : 0;
        return (c4422g == null || (m12766A = m12766A(c4422g, c4422g2)) == null) ? i : (c4422g.f16579h + m12766A.f16602d) - c4422g2.f16587p.get(0).f16602d;
    }

    /* renamed from: D */
    private long m12763D(C4422g c4422g, C4422g c4422g2) {
        if (c4422g2.f16585n) {
            return c4422g2.f16577f;
        }
        C4422g c4422g3 = this.f16538n;
        long j = c4422g3 != null ? c4422g3.f16577f : 0L;
        if (c4422g == null) {
            return j;
        }
        int size = c4422g.f16587p.size();
        C4422g.C4426d m12766A = m12766A(c4422g, c4422g2);
        return m12766A != null ? c4422g.f16577f + m12766A.f16603e : ((long) size) == c4422g2.f16580i - c4422g.f16580i ? c4422g.m12711e() : j;
    }

    /* renamed from: E */
    private Uri m12762E(Uri uri) {
        C4422g.C4425c c4425c;
        C4422g c4422g = this.f16538n;
        if (c4422g == null || !c4422g.f16591t.f16614e || (c4425c = c4422g.f16589r.get(uri)) == null) {
            return uri;
        }
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(c4425c.f16595b));
        int i = c4425c.f16596c;
        if (i != -1) {
            buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i));
        }
        return buildUpon.build();
    }

    /* renamed from: F */
    private boolean m12761F(Uri uri) {
        List<C4419f.C4421b> list = this.f16536l.f16556f;
        for (int i = 0; i < list.size(); i++) {
            if (uri.equals(list.get(i).f16569a)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: G */
    public boolean m12760G() {
        List<C4419f.C4421b> list = this.f16536l.f16556f;
        int size = list.size();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < size; i++) {
            C4417a c4417a = (C4417a) C2469f.m18567e(this.f16529e.get(list.get(i).f16569a));
            if (elapsedRealtime > c4417a.f16548h) {
                Uri uri = c4417a.f16541a;
                this.f16537m = uri;
                c4417a.m12728o(m12762E(uri));
                return true;
            }
        }
        return false;
    }

    /* renamed from: H */
    private void m12759H(Uri uri) {
        if (uri.equals(this.f16537m) || !m12761F(uri)) {
            return;
        }
        C4422g c4422g = this.f16538n;
        if (c4422g != null && c4422g.f16584m) {
            return;
        }
        this.f16537m = uri;
        this.f16529e.get(uri).m12728o(m12762E(uri));
    }

    /* renamed from: I */
    public boolean m12758I(Uri uri, long j) {
        int size = this.f16530f.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            z |= !this.f16530f.get(i).mo12663f(uri, j);
        }
        return z;
    }

    /* renamed from: M */
    public void m12754M(Uri uri, C4422g c4422g) {
        if (uri.equals(this.f16537m)) {
            if (this.f16538n == null) {
                this.f16539o = !c4422g.f16584m;
                this.f16540p = c4422g.f16577f;
            }
            this.f16538n = c4422g;
            this.f16535k.mo12662c(c4422g);
        }
        int size = this.f16530f.size();
        for (int i = 0; i < size; i++) {
            this.f16530f.get(i).mo12664a();
        }
    }

    /* renamed from: z */
    private void m12741z(List<Uri> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Uri uri = list.get(i);
            this.f16529e.put(uri, new C4417a(uri));
        }
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
    /* renamed from: J */
    public void mo12131k(C4602h0<AbstractC4429h> c4602h0, long j, long j2, boolean z) {
        C2321w c2321w = new C2321w(c4602h0.f17562a, c4602h0.f17563b, c4602h0.m12104f(), c4602h0.m12106d(), j, j2, c4602h0.m12108b());
        this.f16528d.mo11860b(c4602h0.f17562a);
        this.f16532h.m19451q(c2321w, 4);
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
    /* renamed from: K */
    public void mo12130l(C4602h0<AbstractC4429h> c4602h0, long j, long j2) {
        AbstractC4429h m12105e = c4602h0.m12105e();
        boolean z = m12105e instanceof C4422g;
        C4419f m12718e = z ? C4419f.m12718e(m12105e.f16615a) : (C4419f) m12105e;
        this.f16536l = m12718e;
        this.f16537m = m12718e.f16556f.get(0).f16569a;
        m12741z(m12718e.f16555e);
        C2321w c2321w = new C2321w(c4602h0.f17562a, c4602h0.f17563b, c4602h0.m12104f(), c4602h0.m12106d(), j, j2, c4602h0.m12108b());
        C4417a c4417a = this.f16529e.get(this.f16537m);
        if (z) {
            c4417a.m12723u((C4422g) m12105e, c2321w);
        } else {
            c4417a.m12730m();
        }
        this.f16528d.mo11860b(c4602h0.f17562a);
        this.f16532h.m19448t(c2321w, 4);
    }

    @Override // com.google.android.exoplayer2.upstream.C4585f0.AbstractC4587b
    /* renamed from: L */
    public C4585f0.C4588c mo12129t(C4602h0<AbstractC4429h> c4602h0, long j, long j2, IOException iOException, int i) {
        C2321w c2321w = new C2321w(c4602h0.f17562a, c4602h0.f17563b, c4602h0.m12104f(), c4602h0.m12106d(), j, j2, c4602h0.m12108b());
        long mo11861a = this.f16528d.mo11861a(new AbstractC4582e0.C4583a(c2321w, new C2231a0(c4602h0.f17564c), iOException, i));
        boolean z = mo11861a == -9223372036854775807L;
        this.f16532h.m19444x(c2321w, c4602h0.f17564c, iOException, z);
        if (z) {
            this.f16528d.mo11860b(c4602h0.f17562a);
        }
        return z ? C4585f0.f17536d : C4585f0.m12138h(false, mo11861a);
    }

    @Override // com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k
    /* renamed from: a */
    public boolean mo12675a(Uri uri) {
        return this.f16529e.get(uri).m12733h();
    }

    @Override // com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k
    /* renamed from: b */
    public void mo12674b(AbstractC4434k.AbstractC4436b abstractC4436b) {
        this.f16530f.remove(abstractC4436b);
    }

    @Override // com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k
    /* renamed from: c */
    public void mo12673c(Uri uri) {
        this.f16529e.get(uri).m12727p();
    }

    @Override // com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k
    /* renamed from: d */
    public long mo12672d() {
        return this.f16540p;
    }

    @Override // com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k
    /* renamed from: e */
    public C4419f mo12671e() {
        return this.f16536l;
    }

    @Override // com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k
    /* renamed from: f */
    public void mo12670f(Uri uri, AbstractC2246g0.C2247a c2247a, AbstractC4434k.AbstractC4439e abstractC4439e) {
        this.f16534j = C2500p0.m18366w();
        this.f16532h = c2247a;
        this.f16535k = abstractC4439e;
        C4602h0 c4602h0 = new C4602h0(this.f16526b.mo12886a(4), uri, 4, this.f16527c.mo12676b());
        C2469f.m18566f(this.f16533i == null);
        C4585f0 c4585f0 = new C4585f0("DefaultHlsPlaylistTracker:MasterPlaylist");
        this.f16533i = c4585f0;
        c2247a.m19442z(new C2321w(c4602h0.f17562a, c4602h0.f17563b, c4585f0.m12132n(c4602h0, this, this.f16528d.mo11858d(c4602h0.f17564c))), c4602h0.f17564c);
    }

    @Override // com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k
    /* renamed from: g */
    public void mo12669g() {
        C4585f0 c4585f0 = this.f16533i;
        if (c4585f0 != null) {
            c4585f0.mo12118a();
        }
        Uri uri = this.f16537m;
        if (uri != null) {
            mo12673c(uri);
        }
    }

    @Override // com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k
    /* renamed from: h */
    public void mo12668h(Uri uri) {
        this.f16529e.get(uri).m12730m();
    }

    @Override // com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k
    /* renamed from: i */
    public void mo12667i(AbstractC4434k.AbstractC4436b abstractC4436b) {
        C2469f.m18567e(abstractC4436b);
        this.f16530f.add(abstractC4436b);
    }

    @Override // com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k
    public boolean isLive() {
        return this.f16539o;
    }

    @Override // com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k
    /* renamed from: j */
    public C4422g mo12666j(Uri uri, boolean z) {
        C4422g m12734g = this.f16529e.get(uri).m12734g();
        if (m12734g != null && z) {
            m12759H(uri);
        }
        return m12734g;
    }

    @Override // com.google.android.exoplayer2.source.hls.p325v.AbstractC4434k
    public void stop() {
        this.f16537m = null;
        this.f16538n = null;
        this.f16536l = null;
        this.f16540p = -9223372036854775807L;
        this.f16533i.m12134l();
        this.f16533i = null;
        for (C4417a c4417a : this.f16529e.values()) {
            c4417a.m12722v();
        }
        this.f16534j.removeCallbacksAndMessages(null);
        this.f16534j = null;
        this.f16529e.clear();
    }
}
