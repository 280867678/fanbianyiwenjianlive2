package p063c.p120j.p121a.p122a.p123b2;

import android.os.Looper;
import android.util.SparseArray;
import android.view.Surface;
import com.google.android.exoplayer2.upstream.AbstractC4598h;
import com.google.android.exoplayer2.video.AbstractC4709z;
import com.google.android.exoplayer2.video.C4708y;
import com.just.agentweb.DefaultWebClient;
import java.io.IOException;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.AbstractC2225m1;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2090j1;
import p063c.p120j.p121a.p122a.C2218l1;
import p063c.p120j.p121a.p122a.C2456p0;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1747s;
import p063c.p120j.p121a.p122a.p124c2.C1746r;
import p063c.p120j.p121a.p122a.p126e2.C1788d;
import p063c.p120j.p121a.p122a.p126e2.C1792g;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1867w;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0;
import p063c.p120j.p121a.p122a.p153m2.C2231a0;
import p063c.p120j.p121a.p122a.p153m2.C2236c0;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p153m2.C2321w;
import p063c.p120j.p121a.p122a.p166o2.C2448l;
import p063c.p120j.p121a.p122a.p167p2.AbstractC2476h;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2505t;
import p063c.p120j.p121a.p122a.p167p2.C2515y;
import p063c.p120j.p184b.p185a.C2668f;
import p063c.p120j.p184b.p186b.AbstractC2758q;
import p063c.p120j.p184b.p186b.AbstractC2766s;
import p063c.p120j.p184b.p186b.C2775v;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: c.j.a.a.b2.d1 */
/* loaded from: classes.dex */
public class C1652d1 implements AbstractC2225m1.AbstractC2226a, AbstractC1747s, AbstractC4709z, AbstractC2246g0, AbstractC4598h.AbstractC4599a, AbstractC1867w {

    /* renamed from: a */
    private final AbstractC2476h f7258a;

    /* renamed from: b */
    private final AbstractC2563y1.C2565b f7259b;

    /* renamed from: d */
    private final C1653a f7261d;

    /* renamed from: f */
    private C2505t<AbstractC1659f1, AbstractC1659f1.C1661b> f7263f;

    /* renamed from: g */
    private AbstractC2225m1 f7264g;

    /* renamed from: h */
    private boolean f7265h;

    /* renamed from: c */
    private final AbstractC2563y1.C2566c f7260c = new AbstractC2563y1.C2566c();

    /* renamed from: e */
    private final SparseArray<AbstractC1659f1.C1660a> f7262e = new SparseArray<>();

    /* renamed from: c.j.a.a.b2.d1$a */
    /* loaded from: classes.dex */
    public static final class C1653a {

        /* renamed from: a */
        private final AbstractC2563y1.C2565b f7266a;

        /* renamed from: b */
        private AbstractC2758q<AbstractC2240e0.C2241a> f7267b = AbstractC2758q.m17206p();

        /* renamed from: c */
        private AbstractC2766s<AbstractC2240e0.C2241a, AbstractC2563y1> f7268c = AbstractC2766s.m17176j();

        /* renamed from: d */
        private AbstractC2240e0.C2241a f7269d;

        /* renamed from: e */
        private AbstractC2240e0.C2241a f7270e;

        /* renamed from: f */
        private AbstractC2240e0.C2241a f7271f;

        public C1653a(AbstractC2563y1.C2565b c2565b) {
            this.f7266a = c2565b;
        }

        /* renamed from: b */
        private void m21271b(AbstractC2766s.C2767a<AbstractC2240e0.C2241a, AbstractC2563y1> c2767a, AbstractC2240e0.C2241a c2241a, AbstractC2563y1 abstractC2563y1) {
            if (c2241a == null) {
                return;
            }
            if (abstractC2563y1.mo13136b(c2241a.f9447a) == -1 && (abstractC2563y1 = this.f7268c.get(c2241a)) == null) {
                return;
            }
            c2767a.m17172c(c2241a, abstractC2563y1);
        }

        /* renamed from: c */
        private static AbstractC2240e0.C2241a m21270c(AbstractC2225m1 abstractC2225m1, AbstractC2758q<AbstractC2240e0.C2241a> abstractC2758q, AbstractC2240e0.C2241a c2241a, AbstractC2563y1.C2565b c2565b) {
            AbstractC2563y1 mo17952R = abstractC2225m1.mo17952R();
            int mo17904q = abstractC2225m1.mo17904q();
            Object mo13133m = mo17952R.m17829q() ? null : mo17952R.mo13133m(mo17904q);
            int m17824d = (abstractC2225m1.mo17926f() || mo17952R.m17829q()) ? -1 : mo17952R.m17835f(mo17904q, c2565b).m17824d(C1880i0.m20606c(abstractC2225m1.getCurrentPosition()) - c2565b.m17815m());
            for (int i = 0; i < abstractC2758q.size(); i++) {
                AbstractC2240e0.C2241a c2241a2 = abstractC2758q.get(i);
                if (m21264i(c2241a2, mo13133m, abstractC2225m1.mo17926f(), abstractC2225m1.mo17967J(), abstractC2225m1.mo17897u(), m17824d)) {
                    return c2241a2;
                }
            }
            if (abstractC2758q.isEmpty() && c2241a != null) {
                if (m21264i(c2241a, mo13133m, abstractC2225m1.mo17926f(), abstractC2225m1.mo17967J(), abstractC2225m1.mo17897u(), m17824d)) {
                    return c2241a;
                }
            }
            return null;
        }

        /* renamed from: i */
        private static boolean m21264i(AbstractC2240e0.C2241a c2241a, Object obj, boolean z, int i, int i2, int i3) {
            if (!c2241a.f9447a.equals(obj)) {
                return false;
            }
            return (z && c2241a.f9448b == i && c2241a.f9449c == i2) || (!z && c2241a.f9448b == -1 && c2241a.f9451e == i3);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0056, code lost:
            m21271b(r0, r3.f7269d, r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
            if (r3.f7267b.contains(r3.f7269d) == false) goto L10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
            if (p063c.p120j.p184b.p185a.C2668f.m17403a(r3.f7269d, r3.f7271f) == false) goto L10;
         */
        /* renamed from: m */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m21260m(AbstractC2563y1 abstractC2563y1) {
            AbstractC2766s.C2767a<AbstractC2240e0.C2241a, AbstractC2563y1> m17185a = AbstractC2766s.m17185a();
            if (this.f7267b.isEmpty()) {
                m21271b(m17185a, this.f7270e, abstractC2563y1);
                if (!C2668f.m17403a(this.f7271f, this.f7270e)) {
                    m21271b(m17185a, this.f7271f, abstractC2563y1);
                }
                if (!C2668f.m17403a(this.f7269d, this.f7270e)) {
                }
            } else {
                for (int i = 0; i < this.f7267b.size(); i++) {
                    m21271b(m17185a, this.f7267b.get(i), abstractC2563y1);
                }
            }
            this.f7268c = m17185a.m17174a();
        }

        /* renamed from: d */
        public AbstractC2240e0.C2241a m21269d() {
            return this.f7269d;
        }

        /* renamed from: e */
        public AbstractC2240e0.C2241a m21268e() {
            if (this.f7267b.isEmpty()) {
                return null;
            }
            return (AbstractC2240e0.C2241a) C2775v.m17142b(this.f7267b);
        }

        /* renamed from: f */
        public AbstractC2563y1 m21267f(AbstractC2240e0.C2241a c2241a) {
            return this.f7268c.get(c2241a);
        }

        /* renamed from: g */
        public AbstractC2240e0.C2241a m21266g() {
            return this.f7270e;
        }

        /* renamed from: h */
        public AbstractC2240e0.C2241a m21265h() {
            return this.f7271f;
        }

        /* renamed from: j */
        public void m21263j(AbstractC2225m1 abstractC2225m1) {
            this.f7269d = m21270c(abstractC2225m1, this.f7267b, this.f7270e, this.f7266a);
        }

        /* renamed from: k */
        public void m21262k(List<AbstractC2240e0.C2241a> list, AbstractC2240e0.C2241a c2241a, AbstractC2225m1 abstractC2225m1) {
            this.f7267b = AbstractC2758q.m17209m(list);
            if (!list.isEmpty()) {
                this.f7270e = list.get(0);
                this.f7271f = (AbstractC2240e0.C2241a) C2469f.m18567e(c2241a);
            }
            if (this.f7269d == null) {
                this.f7269d = m21270c(abstractC2225m1, this.f7267b, this.f7270e, this.f7266a);
            }
            m21260m(abstractC2225m1.mo17952R());
        }

        /* renamed from: l */
        public void m21261l(AbstractC2225m1 abstractC2225m1) {
            this.f7269d = m21270c(abstractC2225m1, this.f7267b, this.f7270e, this.f7266a);
            m21260m(abstractC2225m1.mo17952R());
        }
    }

    public C1652d1(AbstractC2476h abstractC2476h) {
        this.f7258a = (AbstractC2476h) C2469f.m18567e(abstractC2476h);
        this.f7263f = new C2505t<>(C2500p0.m18434O(), abstractC2476h, C1641a.f7236a, C1672l.f7319a);
        AbstractC2563y1.C2565b c2565b = new AbstractC2563y1.C2565b();
        this.f7259b = c2565b;
        this.f7261d = new C1653a(c2565b);
    }

    /* renamed from: g0 */
    public static /* synthetic */ void m21311g0(AbstractC1659f1.C1660a c1660a, String str, long j, AbstractC1659f1 abstractC1659f1) {
        abstractC1659f1.onVideoDecoderInitialized(c1660a, str, j);
        abstractC1659f1.onDecoderInitialized(c1660a, 2, str, j);
    }

    /* renamed from: i0 */
    public static /* synthetic */ void m21307i0(AbstractC1659f1.C1660a c1660a, C1788d c1788d, AbstractC1659f1 abstractC1659f1) {
        abstractC1659f1.onVideoDisabled(c1660a, c1788d);
        abstractC1659f1.onDecoderDisabled(c1660a, 2, c1788d);
    }

    /* renamed from: j */
    private AbstractC1659f1.C1660a m21306j(AbstractC2240e0.C2241a c2241a) {
        C2469f.m18567e(this.f7264g);
        AbstractC2563y1 m21267f = c2241a == null ? null : this.f7261d.m21267f(c2241a);
        if (c2241a == null || m21267f == null) {
            int mo17889y = this.f7264g.mo17889y();
            AbstractC2563y1 mo17952R = this.f7264g.mo17952R();
            if (!(mo17889y < mo17952R.mo13131p())) {
                mo17952R = AbstractC2563y1.f10831a;
            }
            return m21308i(mo17952R, mo17889y, null);
        }
        return m21308i(m21267f, m21267f.mo17834h(c2241a.f9447a, this.f7259b).f10834c, c2241a);
    }

    /* renamed from: j0 */
    public static /* synthetic */ void m21305j0(AbstractC1659f1.C1660a c1660a, C1788d c1788d, AbstractC1659f1 abstractC1659f1) {
        abstractC1659f1.onVideoEnabled(c1660a, c1788d);
        abstractC1659f1.onDecoderEnabled(c1660a, 2, c1788d);
    }

    /* renamed from: k */
    private AbstractC1659f1.C1660a m21304k() {
        return m21306j(this.f7261d.m21268e());
    }

    /* renamed from: l */
    private AbstractC1659f1.C1660a m21302l(int i, AbstractC2240e0.C2241a c2241a) {
        C2469f.m18567e(this.f7264g);
        boolean z = true;
        if (c2241a != null) {
            if (this.f7261d.m21267f(c2241a) == null) {
                z = false;
            }
            return z ? m21306j(c2241a) : m21308i(AbstractC2563y1.f10831a, i, c2241a);
        }
        AbstractC2563y1 mo17952R = this.f7264g.mo17952R();
        if (i >= mo17952R.mo13131p()) {
            z = false;
        }
        if (!z) {
            mo17952R = AbstractC2563y1.f10831a;
        }
        return m21308i(mo17952R, i, null);
    }

    /* renamed from: l0 */
    public static /* synthetic */ void m21301l0(AbstractC1659f1.C1660a c1660a, C2545v0 c2545v0, C1792g c1792g, AbstractC1659f1 abstractC1659f1) {
        abstractC1659f1.onVideoInputFormatChanged(c1660a, c2545v0, c1792g);
        abstractC1659f1.onDecoderInputFormatChanged(c1660a, 2, c2545v0);
    }

    /* renamed from: m */
    private AbstractC1659f1.C1660a m21300m() {
        return m21306j(this.f7261d.m21266g());
    }

    /* renamed from: n */
    private AbstractC1659f1.C1660a m21298n() {
        return m21306j(this.f7261d.m21265h());
    }

    /* renamed from: o */
    public static /* synthetic */ void m21296o(AbstractC1659f1 abstractC1659f1, AbstractC1659f1.C1661b c1661b) {
    }

    /* renamed from: p0 */
    public /* synthetic */ void m21291q0(AbstractC2225m1 abstractC2225m1, AbstractC1659f1 abstractC1659f1, AbstractC1659f1.C1661b c1661b) {
        c1661b.m21222f(this.f7262e);
        abstractC1659f1.onEvents(abstractC2225m1, c1661b);
    }

    /* renamed from: q */
    public static /* synthetic */ void m21292q(AbstractC1659f1.C1660a c1660a, String str, long j, AbstractC1659f1 abstractC1659f1) {
        abstractC1659f1.onAudioDecoderInitialized(c1660a, str, j);
        abstractC1659f1.onDecoderInitialized(c1660a, 1, str, j);
    }

    /* renamed from: s */
    public static /* synthetic */ void m21288s(AbstractC1659f1.C1660a c1660a, C1788d c1788d, AbstractC1659f1 abstractC1659f1) {
        abstractC1659f1.onAudioDisabled(c1660a, c1788d);
        abstractC1659f1.onDecoderDisabled(c1660a, 1, c1788d);
    }

    /* renamed from: t */
    public static /* synthetic */ void m21286t(AbstractC1659f1.C1660a c1660a, C1788d c1788d, AbstractC1659f1 abstractC1659f1) {
        abstractC1659f1.onAudioEnabled(c1660a, c1788d);
        abstractC1659f1.onDecoderEnabled(c1660a, 1, c1788d);
    }

    /* renamed from: u */
    public static /* synthetic */ void m21284u(AbstractC1659f1.C1660a c1660a, C2545v0 c2545v0, C1792g c1792g, AbstractC1659f1 abstractC1659f1) {
        abstractC1659f1.onAudioInputFormatChanged(c1660a, c2545v0, c1792g);
        abstractC1659f1.onDecoderInputFormatChanged(c1660a, 1, c2545v0);
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
    /* renamed from: a */
    public final void mo19290a(int i, AbstractC2240e0.C2241a c2241a, final Exception exc) {
        final AbstractC1659f1.C1660a m21302l = m21302l(i, c2241a);
        m21277x0(m21302l, 1032, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.s
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onDrmSessionManagerError(m21302l, exc);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
    /* renamed from: b */
    public final void mo19289b(int i, AbstractC2240e0.C2241a c2241a) {
        final AbstractC1659f1.C1660a m21302l = m21302l(i, c2241a);
        m21277x0(m21302l, 1034, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.e0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onDrmKeysRemoved(m21302l);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
    /* renamed from: c */
    public final void mo19288c(int i, AbstractC2240e0.C2241a c2241a) {
        final AbstractC1659f1.C1660a m21302l = m21302l(i, c2241a);
        m21277x0(m21302l, 1030, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.a0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onDrmSessionAcquired(m21302l);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
    /* renamed from: d */
    public final void mo19287d(int i, AbstractC2240e0.C2241a c2241a) {
        final AbstractC1659f1.C1660a m21302l = m21302l(i, c2241a);
        m21277x0(m21302l, 1031, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.y
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onDrmKeysLoaded(m21302l);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
    /* renamed from: e */
    public final void mo19286e(int i, AbstractC2240e0.C2241a c2241a) {
        final AbstractC1659f1.C1660a m21302l = m21302l(i, c2241a);
        m21277x0(m21302l, 1035, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.l0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onDrmSessionReleased(m21302l);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
    /* renamed from: f */
    public final void mo19285f(int i, AbstractC2240e0.C2241a c2241a) {
        final AbstractC1659f1.C1660a m21302l = m21302l(i, c2241a);
        m21277x0(m21302l, 1033, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.p
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onDrmKeysRestored(m21302l);
            }
        });
    }

    /* renamed from: g */
    public void m21312g(AbstractC1659f1 abstractC1659f1) {
        C2469f.m18567e(abstractC1659f1);
        this.f7263f.m18325a(abstractC1659f1);
    }

    /* renamed from: h */
    protected final AbstractC1659f1.C1660a m21310h() {
        return m21306j(this.f7261d.m21269d());
    }

    @RequiresNonNull({"player"})
    /* renamed from: i */
    protected final AbstractC1659f1.C1660a m21308i(AbstractC2563y1 abstractC2563y1, int i, AbstractC2240e0.C2241a c2241a) {
        long mo17978D;
        AbstractC2240e0.C2241a c2241a2 = abstractC2563y1.m17829q() ? null : c2241a;
        long mo18516c = this.f7258a.mo18516c();
        boolean z = true;
        boolean z2 = abstractC2563y1.equals(this.f7264g.mo17952R()) && i == this.f7264g.mo17889y();
        long j = 0;
        if (c2241a2 != null && c2241a2.m19484b()) {
            if (!z2 || this.f7264g.mo17967J() != c2241a2.f9448b || this.f7264g.mo17897u() != c2241a2.f9449c) {
                z = false;
            }
            if (z) {
                j = this.f7264g.getCurrentPosition();
            }
        } else if (z2) {
            mo17978D = this.f7264g.mo17978D();
            return new AbstractC1659f1.C1660a(mo18516c, abstractC2563y1, i, c2241a2, mo17978D, this.f7264g.mo17952R(), this.f7264g.mo17889y(), this.f7261d.m21269d(), this.f7264g.getCurrentPosition(), this.f7264g.mo17924g());
        } else if (!abstractC2563y1.m17829q()) {
            j = abstractC2563y1.m17830n(i, this.f7260c).m17810b();
        }
        mo17978D = j;
        return new AbstractC1659f1.C1660a(mo18516c, abstractC2563y1, i, c2241a2, mo17978D, this.f7264g.mo17952R(), this.f7264g.mo17889y(), this.f7261d.m21269d(), this.f7264g.getCurrentPosition(), this.f7264g.mo17924g());
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public final void onAudioDecoderInitialized(final String str, long j, final long j2) {
        final AbstractC1659f1.C1660a m21298n = m21298n();
        m21277x0(m21298n, 1009, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.w0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                C1652d1.m21292q(m21298n, str, j2, (AbstractC1659f1) obj);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public final void onAudioDecoderReleased(final String str) {
        final AbstractC1659f1.C1660a m21298n = m21298n();
        m21277x0(m21298n, 1013, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.f
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onAudioDecoderReleased(m21298n, str);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public final void onAudioDisabled(final C1788d c1788d) {
        final AbstractC1659f1.C1660a m21300m = m21300m();
        m21277x0(m21300m, 1014, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.t
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                C1652d1.m21288s(m21300m, c1788d, (AbstractC1659f1) obj);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public final void onAudioEnabled(final C1788d c1788d) {
        final AbstractC1659f1.C1660a m21298n = m21298n();
        m21277x0(m21298n, 1008, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.r
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                C1652d1.m21286t(m21298n, c1788d, (AbstractC1659f1) obj);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public /* synthetic */ void onAudioInputFormatChanged(C2545v0 c2545v0) {
        C1746r.m21086b(this, c2545v0);
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public final void onAudioInputFormatChanged(final C2545v0 c2545v0, final C1792g c1792g) {
        final AbstractC1659f1.C1660a m21298n = m21298n();
        m21277x0(m21298n, 1010, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.n0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                C1652d1.m21284u(m21298n, c2545v0, c1792g, (AbstractC1659f1) obj);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public final void onAudioPositionAdvancing(final long j) {
        final AbstractC1659f1.C1660a m21298n = m21298n();
        m21277x0(m21298n, 1011, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.z0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onAudioPositionAdvancing(m21298n, j);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public final void onAudioSinkError(final Exception exc) {
        final AbstractC1659f1.C1660a m21298n = m21298n();
        m21277x0(m21298n, 1018, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.g
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onAudioSinkError(m21298n, exc);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public final void onAudioUnderrun(final int i, final long j, final long j2) {
        final AbstractC1659f1.C1660a m21298n = m21298n();
        m21277x0(m21298n, 1012, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.a1
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onAudioUnderrun(m21298n, i, j, j2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4598h.AbstractC4599a
    public final void onBandwidthSample(final int i, final long j, final long j2) {
        final AbstractC1659f1.C1660a m21304k = m21304k();
        m21277x0(m21304k, 1006, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.k
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onBandwidthEstimate(m21304k, i, j, j2);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
    public final void onDownstreamFormatChanged(int i, AbstractC2240e0.C2241a c2241a, final C2231a0 c2231a0) {
        final AbstractC1659f1.C1660a m21302l = m21302l(i, c2241a);
        m21277x0(m21302l, 1004, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.e
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onDownstreamFormatChanged(m21302l, c2231a0);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public final void onDroppedFrames(final int i, final long j) {
        final AbstractC1659f1.C1660a m21300m = m21300m();
        m21277x0(m21300m, 1023, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.z
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onDroppedVideoFrames(m21300m, i, j);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* synthetic */ void onEvents(AbstractC2225m1 abstractC2225m1, AbstractC2225m1.C2227b c2227b) {
        C2218l1.m19517a(this, abstractC2225m1, c2227b);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
    public /* synthetic */ void mo12x285eed75(boolean z) {
        C2218l1.m19516b(this, z);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    /* renamed from: onExperimentalSleepingForOffloadChanged */
    public /* synthetic */ void mo11x87d9a236(boolean z) {
        C2218l1.m19515c(this, z);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public final void onIsLoadingChanged(final boolean z) {
        final AbstractC1659f1.C1660a m21310h = m21310h();
        m21277x0(m21310h, 4, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.b
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onIsLoadingChanged(m21310h, z);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onIsPlayingChanged(final boolean z) {
        final AbstractC1659f1.C1660a m21310h = m21310h();
        m21277x0(m21310h, 8, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.y0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onIsPlayingChanged(m21310h, z);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
    public final void onLoadCanceled(int i, AbstractC2240e0.C2241a c2241a, final C2321w c2321w, final C2231a0 c2231a0) {
        final AbstractC1659f1.C1660a m21302l = m21302l(i, c2241a);
        m21277x0(m21302l, 1002, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.j0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onLoadCanceled(m21302l, c2321w, c2231a0);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
    public final void onLoadCompleted(int i, AbstractC2240e0.C2241a c2241a, final C2321w c2321w, final C2231a0 c2231a0) {
        final AbstractC1659f1.C1660a m21302l = m21302l(i, c2241a);
        m21277x0(m21302l, DefaultWebClient.DERECT_OPEN_OTHER_PAGE, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.w
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onLoadCompleted(m21302l, c2321w, c2231a0);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
    public final void onLoadError(int i, AbstractC2240e0.C2241a c2241a, final C2321w c2321w, final C2231a0 c2231a0, final IOException iOException, final boolean z) {
        final AbstractC1659f1.C1660a m21302l = m21302l(i, c2241a);
        m21277x0(m21302l, 1003, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.f0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onLoadError(m21302l, c2321w, c2231a0, iOException, z);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
    public final void onLoadStarted(int i, AbstractC2240e0.C2241a c2241a, final C2321w c2321w, final C2231a0 c2231a0) {
        final AbstractC1659f1.C1660a m21302l = m21302l(i, c2241a);
        m21277x0(m21302l, IjkMediaCodecInfo.RANK_MAX, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.o0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onLoadStarted(m21302l, c2321w, c2231a0);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* synthetic */ void onLoadingChanged(boolean z) {
        C2218l1.m19512f(this, z);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public final void onMediaItemTransition(final C1627a1 c1627a1, final int i) {
        final AbstractC1659f1.C1660a m21310h = m21310h();
        m21277x0(m21310h, 1, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.o
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onMediaItemTransition(m21310h, c1627a1, i);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public final void onPlayWhenReadyChanged(final boolean z, final int i) {
        final AbstractC1659f1.C1660a m21310h = m21310h();
        m21277x0(m21310h, 6, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.u0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onPlayWhenReadyChanged(m21310h, z, i);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public final void onPlaybackParametersChanged(final C2090j1 c2090j1) {
        final AbstractC1659f1.C1660a m21310h = m21310h();
        m21277x0(m21310h, 13, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.c0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onPlaybackParametersChanged(m21310h, c2090j1);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public final void onPlaybackStateChanged(final int i) {
        final AbstractC1659f1.C1660a m21310h = m21310h();
        m21277x0(m21310h, 5, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.b0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onPlaybackStateChanged(m21310h, i);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    /* renamed from: onPlaybackSuppressionReasonChanged */
    public final void mo10x54c8497(final int i) {
        final AbstractC1659f1.C1660a m21310h = m21310h();
        m21277x0(m21310h, 7, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.c
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).mo13x54c8497(m21310h, i);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public final void onPlayerError(final C2456p0 c2456p0) {
        C2236c0 c2236c0 = c2456p0.f10419g;
        final AbstractC1659f1.C1660a m21306j = c2236c0 != null ? m21306j(new AbstractC2240e0.C2241a(c2236c0)) : m21310h();
        m21277x0(m21306j, 11, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.q
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onPlayerError(m21306j, c2456p0);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public final void onPlayerStateChanged(final boolean z, final int i) {
        final AbstractC1659f1.C1660a m21310h = m21310h();
        m21277x0(m21310h, -1, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.t0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onPlayerStateChanged(m21310h, z, i);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public final void onPositionDiscontinuity(final int i) {
        if (i == 1) {
            this.f7265h = false;
        }
        this.f7261d.m21263j((AbstractC2225m1) C2469f.m18567e(this.f7264g));
        final AbstractC1659f1.C1660a m21310h = m21310h();
        m21277x0(m21310h, 12, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.r0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onPositionDiscontinuity(m21310h, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public final void onRenderedFirstFrame(final Surface surface) {
        final AbstractC1659f1.C1660a m21298n = m21298n();
        m21277x0(m21298n, 1027, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.v0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onRenderedFirstFrame(m21298n, surface);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public final void onRepeatModeChanged(final int i) {
        final AbstractC1659f1.C1660a m21310h = m21310h();
        m21277x0(m21310h, 9, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.q0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onRepeatModeChanged(m21310h, i);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public final void onSeekProcessed() {
        final AbstractC1659f1.C1660a m21310h = m21310h();
        m21277x0(m21310h, -1, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.k0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onSeekProcessed(m21310h);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public final void onShuffleModeEnabledChanged(final boolean z) {
        final AbstractC1659f1.C1660a m21310h = m21310h();
        m21277x0(m21310h, 10, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.v
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onShuffleModeChanged(m21310h, z);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
    public final void onSkipSilenceEnabledChanged(final boolean z) {
        final AbstractC1659f1.C1660a m21298n = m21298n();
        m21277x0(m21298n, 1017, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.g0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onSkipSilenceEnabledChanged(m21298n, z);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public final void onStaticMetadataChanged(final List<C2134a> list) {
        final AbstractC1659f1.C1660a m21310h = m21310h();
        m21277x0(m21310h, 3, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.d0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onStaticMetadataChanged(m21310h, list);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public final void onTimelineChanged(AbstractC2563y1 abstractC2563y1, final int i) {
        this.f7261d.m21261l((AbstractC2225m1) C2469f.m18567e(this.f7264g));
        final AbstractC1659f1.C1660a m21310h = m21310h();
        m21277x0(m21310h, 0, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.u
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onTimelineChanged(m21310h, i);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* synthetic */ void onTimelineChanged(AbstractC2563y1 abstractC2563y1, Object obj, int i) {
        C2218l1.m19498t(this, abstractC2563y1, obj, i);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public final void onTracksChanged(final C2289s0 c2289s0, final C2448l c2448l) {
        final AbstractC1659f1.C1660a m21310h = m21310h();
        m21277x0(m21310h, 2, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.h
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onTracksChanged(m21310h, c2289s0, c2448l);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
    public final void onUpstreamDiscarded(int i, AbstractC2240e0.C2241a c2241a, final C2231a0 c2231a0) {
        final AbstractC1659f1.C1660a m21302l = m21302l(i, c2241a);
        m21277x0(m21302l, 1005, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.i0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onUpstreamDiscarded(m21302l, c2231a0);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public final void onVideoDecoderInitialized(final String str, long j, final long j2) {
        final AbstractC1659f1.C1660a m21298n = m21298n();
        m21277x0(m21298n, 1021, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.m
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                C1652d1.m21311g0(m21298n, str, j2, (AbstractC1659f1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public final void onVideoDecoderReleased(final String str) {
        final AbstractC1659f1.C1660a m21298n = m21298n();
        m21277x0(m21298n, 1024, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.h0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onVideoDecoderReleased(m21298n, str);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public final void onVideoDisabled(final C1788d c1788d) {
        final AbstractC1659f1.C1660a m21300m = m21300m();
        m21277x0(m21300m, 1025, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.i
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                C1652d1.m21307i0(m21300m, c1788d, (AbstractC1659f1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public final void onVideoEnabled(final C1788d c1788d) {
        final AbstractC1659f1.C1660a m21298n = m21298n();
        m21277x0(m21298n, 1020, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.b1
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                C1652d1.m21305j0(m21298n, c1788d, (AbstractC1659f1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public final void onVideoFrameProcessingOffset(final long j, final int i) {
        final AbstractC1659f1.C1660a m21300m = m21300m();
        m21277x0(m21300m, 1026, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.p0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onVideoFrameProcessingOffset(m21300m, j, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public /* synthetic */ void onVideoInputFormatChanged(C2545v0 c2545v0) {
        C4708y.m11698c(this, c2545v0);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public final void onVideoInputFormatChanged(final C2545v0 c2545v0, final C1792g c1792g) {
        final AbstractC1659f1.C1660a m21298n = m21298n();
        m21277x0(m21298n, 1022, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.m0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                C1652d1.m21301l0(m21298n, c2545v0, c1792g, (AbstractC1659f1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4709z
    public final void onVideoSizeChanged(final int i, final int i2, final int i3, final float f) {
        final AbstractC1659f1.C1660a m21298n = m21298n();
        m21277x0(m21298n, 1028, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.j
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onVideoSizeChanged(m21298n, i, i2, i3, f);
            }
        });
    }

    /* renamed from: r0 */
    public final void m21289r0() {
        if (!this.f7265h) {
            final AbstractC1659f1.C1660a m21310h = m21310h();
            this.f7265h = true;
            m21277x0(m21310h, -1, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.x0
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    ((AbstractC1659f1) obj).onSeekStarted(m21310h);
                }
            });
        }
    }

    /* renamed from: s0 */
    public final void m21287s0(final C2134a c2134a) {
        final AbstractC1659f1.C1660a m21310h = m21310h();
        m21277x0(m21310h, 1007, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.d
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onMetadata(m21310h, c2134a);
            }
        });
    }

    /* renamed from: t0 */
    public void m21285t0(final int i, final int i2) {
        final AbstractC1659f1.C1660a m21298n = m21298n();
        m21277x0(m21298n, 1029, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.n
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onSurfaceSizeChanged(m21298n, i, i2);
            }
        });
    }

    /* renamed from: u0 */
    public final void m21283u0(final float f) {
        final AbstractC1659f1.C1660a m21298n = m21298n();
        m21277x0(m21298n, 1019, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.s0
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onVolumeChanged(m21298n, f);
            }
        });
    }

    /* renamed from: v0 */
    public void m21281v0() {
        final AbstractC1659f1.C1660a m21310h = m21310h();
        this.f7262e.put(1036, m21310h);
        this.f7263f.m18319g(1036, new C2505t.AbstractC2506a() { // from class: c.j.a.a.b2.x
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
            /* renamed from: a */
            public final void mo17986a(Object obj) {
                ((AbstractC1659f1) obj).onPlayerReleased(m21310h);
            }
        });
    }

    /* renamed from: w0 */
    public final void m21279w0() {
    }

    /* renamed from: x0 */
    protected final void m21277x0(AbstractC1659f1.C1660a c1660a, int i, C2505t.AbstractC2506a<AbstractC1659f1> abstractC2506a) {
        this.f7262e.put(i, c1660a);
        this.f7263f.m18315k(i, abstractC2506a);
    }

    /* renamed from: y0 */
    public void m21275y0(final AbstractC2225m1 abstractC2225m1, Looper looper) {
        C2469f.m18566f(this.f7264g == null || this.f7261d.f7267b.isEmpty());
        this.f7264g = (AbstractC2225m1) C2469f.m18567e(abstractC2225m1);
        this.f7263f = this.f7263f.m18324b(looper, new C2505t.AbstractC2507b() { // from class: c.j.a.a.b2.c1
            {
                C1652d1.this = this;
            }

            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2507b
            /* renamed from: a */
            public final void mo18314a(Object obj, C2515y c2515y) {
                C1652d1.this.m21291q0(abstractC2225m1, (AbstractC1659f1) obj, (AbstractC1659f1.C1661b) c2515y);
            }
        });
    }

    /* renamed from: z0 */
    public final void m21273z0(List<AbstractC2240e0.C2241a> list, AbstractC2240e0.C2241a c2241a) {
        this.f7261d.m21262k(list, c2241a, (AbstractC2225m1) C2469f.m18567e(this.f7264g));
    }
}
