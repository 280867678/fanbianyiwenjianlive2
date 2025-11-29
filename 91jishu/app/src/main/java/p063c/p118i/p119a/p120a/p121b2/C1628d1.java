package p063c.p118i.p119a.p120a.p121b2;

import android.os.Looper;
import android.util.SparseArray;
import android.view.Surface;
import com.google.android.exoplayer2.upstream.AbstractC4525h;
import com.google.android.exoplayer2.video.AbstractC4636z;
import com.google.android.exoplayer2.video.C4635y;
import com.just.agentweb.DefaultWebClient;
import java.io.IOException;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.AbstractC2201m1;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2066j1;
import p063c.p118i.p119a.p120a.C2194l1;
import p063c.p118i.p119a.p120a.C2432p0;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1723s;
import p063c.p118i.p119a.p120a.p122c2.C1722r;
import p063c.p118i.p119a.p120a.p124e2.C1764d;
import p063c.p118i.p119a.p120a.p124e2.C1768g;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1843w;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0;
import p063c.p118i.p119a.p120a.p151m2.C2207a0;
import p063c.p118i.p119a.p120a.p151m2.C2212c0;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p151m2.C2297w;
import p063c.p118i.p119a.p120a.p164o2.C2424l;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2452h;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2481t;
import p063c.p118i.p119a.p120a.p165p2.C2491y;
import p063c.p118i.p182b.p183a.C2644f;
import p063c.p118i.p182b.p184b.AbstractC2734q;
import p063c.p118i.p182b.p184b.AbstractC2742s;
import p063c.p118i.p182b.p184b.C2751v;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: c.i.a.a.b2.d1 */
/* loaded from: classes.dex */
public class C1628d1 implements AbstractC2201m1.AbstractC2202a, AbstractC1723s, AbstractC4636z, AbstractC2222g0, AbstractC4525h.AbstractC4526a, AbstractC1843w {

    /* renamed from: a */
    private final AbstractC2452h f7230a;

    /* renamed from: b */
    private final AbstractC2539y1.C2541b f7231b;

    /* renamed from: d */
    private final C1629a f7233d;

    /* renamed from: f */
    private C2481t<AbstractC1635f1, AbstractC1635f1.C1637b> f7235f;

    /* renamed from: g */
    private AbstractC2201m1 f7236g;

    /* renamed from: h */
    private boolean f7237h;

    /* renamed from: c */
    private final AbstractC2539y1.C2542c f7232c = new AbstractC2539y1.C2542c();

    /* renamed from: e */
    private final SparseArray<AbstractC1635f1.C1636a> f7234e = new SparseArray<>();

    /* renamed from: c.i.a.a.b2.d1$a */
    /* loaded from: classes.dex */
    public static final class C1629a {

        /* renamed from: a */
        private final AbstractC2539y1.C2541b f7238a;

        /* renamed from: b */
        private AbstractC2734q<AbstractC2216e0.C2217a> f7239b = AbstractC2734q.m16199p();

        /* renamed from: c */
        private AbstractC2742s<AbstractC2216e0.C2217a, AbstractC2539y1> f7240c = AbstractC2742s.m16169j();

        /* renamed from: d */
        private AbstractC2216e0.C2217a f7241d;

        /* renamed from: e */
        private AbstractC2216e0.C2217a f7242e;

        /* renamed from: f */
        private AbstractC2216e0.C2217a f7243f;

        public C1629a(AbstractC2539y1.C2541b c2541b) {
            this.f7238a = c2541b;
        }

        /* renamed from: b */
        private void m20264b(AbstractC2742s.C2743a<AbstractC2216e0.C2217a, AbstractC2539y1> c2743a, AbstractC2216e0.C2217a c2217a, AbstractC2539y1 abstractC2539y1) {
            if (c2217a == null) {
                return;
            }
            if (abstractC2539y1.mo12226b(c2217a.f9419a) == -1 && (abstractC2539y1 = this.f7240c.get(c2217a)) == null) {
                return;
            }
            c2743a.m16165c(c2217a, abstractC2539y1);
        }

        /* renamed from: c */
        private static AbstractC2216e0.C2217a m20263c(AbstractC2201m1 abstractC2201m1, AbstractC2734q<AbstractC2216e0.C2217a> abstractC2734q, AbstractC2216e0.C2217a c2217a, AbstractC2539y1.C2541b c2541b) {
            AbstractC2539y1 mo16945R = abstractC2201m1.mo16945R();
            int mo16897q = abstractC2201m1.mo16897q();
            Object mo12223m = mo16945R.m16822q() ? null : mo16945R.mo12223m(mo16897q);
            int m16817d = (abstractC2201m1.mo16919f() || mo16945R.m16822q()) ? -1 : mo16945R.m16828f(mo16897q, c2541b).m16817d(C1856i0.m19599c(abstractC2201m1.getCurrentPosition()) - c2541b.m16808m());
            for (int i = 0; i < abstractC2734q.size(); i++) {
                AbstractC2216e0.C2217a c2217a2 = abstractC2734q.get(i);
                if (m20257i(c2217a2, mo12223m, abstractC2201m1.mo16919f(), abstractC2201m1.mo16960J(), abstractC2201m1.mo16890u(), m16817d)) {
                    return c2217a2;
                }
            }
            if (abstractC2734q.isEmpty() && c2217a != null) {
                if (m20257i(c2217a, mo12223m, abstractC2201m1.mo16919f(), abstractC2201m1.mo16960J(), abstractC2201m1.mo16890u(), m16817d)) {
                    return c2217a;
                }
            }
            return null;
        }

        /* renamed from: i */
        private static boolean m20257i(AbstractC2216e0.C2217a c2217a, Object obj, boolean z, int i, int i2, int i3) {
            if (!c2217a.f9419a.equals(obj)) {
                return false;
            }
            return (z && c2217a.f9420b == i && c2217a.f9421c == i2) || (!z && c2217a.f9420b == -1 && c2217a.f9423e == i3);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0056, code lost:
            m20264b(r0, r3.f7241d, r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
            if (r3.f7239b.contains(r3.f7241d) == false) goto L10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
            if (p063c.p118i.p182b.p183a.C2644f.m16396a(r3.f7241d, r3.f7243f) == false) goto L10;
         */
        /* renamed from: m */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m20253m(AbstractC2539y1 abstractC2539y1) {
            AbstractC2742s.C2743a<AbstractC2216e0.C2217a, AbstractC2539y1> m16178a = AbstractC2742s.m16178a();
            if (this.f7239b.isEmpty()) {
                m20264b(m16178a, this.f7242e, abstractC2539y1);
                if (!C2644f.m16396a(this.f7243f, this.f7242e)) {
                    m20264b(m16178a, this.f7243f, abstractC2539y1);
                }
                if (!C2644f.m16396a(this.f7241d, this.f7242e)) {
                }
            } else {
                for (int i = 0; i < this.f7239b.size(); i++) {
                    m20264b(m16178a, this.f7239b.get(i), abstractC2539y1);
                }
            }
            this.f7240c = m16178a.m16167a();
        }

        /* renamed from: d */
        public AbstractC2216e0.C2217a m20262d() {
            return this.f7241d;
        }

        /* renamed from: e */
        public AbstractC2216e0.C2217a m20261e() {
            if (this.f7239b.isEmpty()) {
                return null;
            }
            return (AbstractC2216e0.C2217a) C2751v.m16135b(this.f7239b);
        }

        /* renamed from: f */
        public AbstractC2539y1 m20260f(AbstractC2216e0.C2217a c2217a) {
            return this.f7240c.get(c2217a);
        }

        /* renamed from: g */
        public AbstractC2216e0.C2217a m20259g() {
            return this.f7242e;
        }

        /* renamed from: h */
        public AbstractC2216e0.C2217a m20258h() {
            return this.f7243f;
        }

        /* renamed from: j */
        public void m20256j(AbstractC2201m1 abstractC2201m1) {
            this.f7241d = m20263c(abstractC2201m1, this.f7239b, this.f7242e, this.f7238a);
        }

        /* renamed from: k */
        public void m20255k(List<AbstractC2216e0.C2217a> list, AbstractC2216e0.C2217a c2217a, AbstractC2201m1 abstractC2201m1) {
            this.f7239b = AbstractC2734q.m16202m(list);
            if (!list.isEmpty()) {
                this.f7242e = list.get(0);
                this.f7243f = (AbstractC2216e0.C2217a) C2445f.m17560e(c2217a);
            }
            if (this.f7241d == null) {
                this.f7241d = m20263c(abstractC2201m1, this.f7239b, this.f7242e, this.f7238a);
            }
            m20253m(abstractC2201m1.mo16945R());
        }

        /* renamed from: l */
        public void m20254l(AbstractC2201m1 abstractC2201m1) {
            this.f7241d = m20263c(abstractC2201m1, this.f7239b, this.f7242e, this.f7238a);
            m20253m(abstractC2201m1.mo16945R());
        }
    }

    public C1628d1(AbstractC2452h abstractC2452h) {
        this.f7230a = (AbstractC2452h) C2445f.m17560e(abstractC2452h);
        this.f7235f = new C2481t<>(C2476p0.m17427O(), abstractC2452h, C1617a.f7208a, C1648l.f7291a);
        AbstractC2539y1.C2541b c2541b = new AbstractC2539y1.C2541b();
        this.f7231b = c2541b;
        this.f7233d = new C1629a(c2541b);
    }

    /* renamed from: g0 */
    public static /* synthetic */ void m20304g0(AbstractC1635f1.C1636a c1636a, String str, long j, AbstractC1635f1 abstractC1635f1) {
        abstractC1635f1.onVideoDecoderInitialized(c1636a, str, j);
        abstractC1635f1.onDecoderInitialized(c1636a, 2, str, j);
    }

    /* renamed from: i0 */
    public static /* synthetic */ void m20300i0(AbstractC1635f1.C1636a c1636a, C1764d c1764d, AbstractC1635f1 abstractC1635f1) {
        abstractC1635f1.onVideoDisabled(c1636a, c1764d);
        abstractC1635f1.onDecoderDisabled(c1636a, 2, c1764d);
    }

    /* renamed from: j */
    private AbstractC1635f1.C1636a m20299j(AbstractC2216e0.C2217a c2217a) {
        C2445f.m17560e(this.f7236g);
        AbstractC2539y1 m20260f = c2217a == null ? null : this.f7233d.m20260f(c2217a);
        if (c2217a == null || m20260f == null) {
            int mo16882y = this.f7236g.mo16882y();
            AbstractC2539y1 mo16945R = this.f7236g.mo16945R();
            if (!(mo16882y < mo16945R.mo12221p())) {
                mo16945R = AbstractC2539y1.f10803a;
            }
            return m20301i(mo16945R, mo16882y, null);
        }
        return m20301i(m20260f, m20260f.mo16827h(c2217a.f9419a, this.f7231b).f10806c, c2217a);
    }

    /* renamed from: j0 */
    public static /* synthetic */ void m20298j0(AbstractC1635f1.C1636a c1636a, C1764d c1764d, AbstractC1635f1 abstractC1635f1) {
        abstractC1635f1.onVideoEnabled(c1636a, c1764d);
        abstractC1635f1.onDecoderEnabled(c1636a, 2, c1764d);
    }

    /* renamed from: k */
    private AbstractC1635f1.C1636a m20297k() {
        return m20299j(this.f7233d.m20261e());
    }

    /* renamed from: l */
    private AbstractC1635f1.C1636a m20295l(int i, AbstractC2216e0.C2217a c2217a) {
        C2445f.m17560e(this.f7236g);
        boolean z = true;
        if (c2217a != null) {
            if (this.f7233d.m20260f(c2217a) == null) {
                z = false;
            }
            return z ? m20299j(c2217a) : m20301i(AbstractC2539y1.f10803a, i, c2217a);
        }
        AbstractC2539y1 mo16945R = this.f7236g.mo16945R();
        if (i >= mo16945R.mo12221p()) {
            z = false;
        }
        if (!z) {
            mo16945R = AbstractC2539y1.f10803a;
        }
        return m20301i(mo16945R, i, null);
    }

    /* renamed from: l0 */
    public static /* synthetic */ void m20294l0(AbstractC1635f1.C1636a c1636a, C2521v0 c2521v0, C1768g c1768g, AbstractC1635f1 abstractC1635f1) {
        abstractC1635f1.onVideoInputFormatChanged(c1636a, c2521v0, c1768g);
        abstractC1635f1.onDecoderInputFormatChanged(c1636a, 2, c2521v0);
    }

    /* renamed from: m */
    private AbstractC1635f1.C1636a m20293m() {
        return m20299j(this.f7233d.m20259g());
    }

    /* renamed from: n */
    private AbstractC1635f1.C1636a m20291n() {
        return m20299j(this.f7233d.m20258h());
    }

    /* renamed from: o */
    public static /* synthetic */ void m20289o(AbstractC1635f1 abstractC1635f1, AbstractC1635f1.C1637b c1637b) {
    }

    /* renamed from: p0 */
    public /* synthetic */ void m20284q0(AbstractC2201m1 abstractC2201m1, AbstractC1635f1 abstractC1635f1, AbstractC1635f1.C1637b c1637b) {
        c1637b.m20215f(this.f7234e);
        abstractC1635f1.onEvents(abstractC2201m1, c1637b);
    }

    /* renamed from: q */
    public static /* synthetic */ void m20285q(AbstractC1635f1.C1636a c1636a, String str, long j, AbstractC1635f1 abstractC1635f1) {
        abstractC1635f1.onAudioDecoderInitialized(c1636a, str, j);
        abstractC1635f1.onDecoderInitialized(c1636a, 1, str, j);
    }

    /* renamed from: s */
    public static /* synthetic */ void m20281s(AbstractC1635f1.C1636a c1636a, C1764d c1764d, AbstractC1635f1 abstractC1635f1) {
        abstractC1635f1.onAudioDisabled(c1636a, c1764d);
        abstractC1635f1.onDecoderDisabled(c1636a, 1, c1764d);
    }

    /* renamed from: t */
    public static /* synthetic */ void m20279t(AbstractC1635f1.C1636a c1636a, C1764d c1764d, AbstractC1635f1 abstractC1635f1) {
        abstractC1635f1.onAudioEnabled(c1636a, c1764d);
        abstractC1635f1.onDecoderEnabled(c1636a, 1, c1764d);
    }

    /* renamed from: u */
    public static /* synthetic */ void m20277u(AbstractC1635f1.C1636a c1636a, C2521v0 c2521v0, C1768g c1768g, AbstractC1635f1 abstractC1635f1) {
        abstractC1635f1.onAudioInputFormatChanged(c1636a, c2521v0, c1768g);
        abstractC1635f1.onDecoderInputFormatChanged(c1636a, 1, c2521v0);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
    /* renamed from: a */
    public final void mo18283a(int i, AbstractC2216e0.C2217a c2217a, final Exception exc) {
        final AbstractC1635f1.C1636a m20295l = m20295l(i, c2217a);
        m20270x0(m20295l, 1032, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.s
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onDrmSessionManagerError(m20295l, exc);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
    /* renamed from: b */
    public final void mo18282b(int i, AbstractC2216e0.C2217a c2217a) {
        final AbstractC1635f1.C1636a m20295l = m20295l(i, c2217a);
        m20270x0(m20295l, 1034, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.e0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onDrmKeysRemoved(m20295l);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
    /* renamed from: c */
    public final void mo18281c(int i, AbstractC2216e0.C2217a c2217a) {
        final AbstractC1635f1.C1636a m20295l = m20295l(i, c2217a);
        m20270x0(m20295l, 1030, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.a0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onDrmSessionAcquired(m20295l);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
    /* renamed from: d */
    public final void mo18280d(int i, AbstractC2216e0.C2217a c2217a) {
        final AbstractC1635f1.C1636a m20295l = m20295l(i, c2217a);
        m20270x0(m20295l, 1031, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.y
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onDrmKeysLoaded(m20295l);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
    /* renamed from: e */
    public final void mo18279e(int i, AbstractC2216e0.C2217a c2217a) {
        final AbstractC1635f1.C1636a m20295l = m20295l(i, c2217a);
        m20270x0(m20295l, 1035, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.l0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onDrmSessionReleased(m20295l);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
    /* renamed from: f */
    public final void mo18278f(int i, AbstractC2216e0.C2217a c2217a) {
        final AbstractC1635f1.C1636a m20295l = m20295l(i, c2217a);
        m20270x0(m20295l, 1033, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.p
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onDrmKeysRestored(m20295l);
            }
        });
    }

    /* renamed from: g */
    public void m20305g(AbstractC1635f1 abstractC1635f1) {
        C2445f.m17560e(abstractC1635f1);
        this.f7235f.m17318a(abstractC1635f1);
    }

    /* renamed from: h */
    protected final AbstractC1635f1.C1636a m20303h() {
        return m20299j(this.f7233d.m20262d());
    }

    @RequiresNonNull({"player"})
    /* renamed from: i */
    protected final AbstractC1635f1.C1636a m20301i(AbstractC2539y1 abstractC2539y1, int i, AbstractC2216e0.C2217a c2217a) {
        long mo16971D;
        AbstractC2216e0.C2217a c2217a2 = abstractC2539y1.m16822q() ? null : c2217a;
        long mo17509c = this.f7230a.mo17509c();
        boolean z = true;
        boolean z2 = abstractC2539y1.equals(this.f7236g.mo16945R()) && i == this.f7236g.mo16882y();
        long j = 0;
        if (c2217a2 != null && c2217a2.m18477b()) {
            if (!z2 || this.f7236g.mo16960J() != c2217a2.f9420b || this.f7236g.mo16890u() != c2217a2.f9421c) {
                z = false;
            }
            if (z) {
                j = this.f7236g.getCurrentPosition();
            }
        } else if (z2) {
            mo16971D = this.f7236g.mo16971D();
            return new AbstractC1635f1.C1636a(mo17509c, abstractC2539y1, i, c2217a2, mo16971D, this.f7236g.mo16945R(), this.f7236g.mo16882y(), this.f7233d.m20262d(), this.f7236g.getCurrentPosition(), this.f7236g.mo16917g());
        } else if (!abstractC2539y1.m16822q()) {
            j = abstractC2539y1.m16823n(i, this.f7232c).m16803b();
        }
        mo16971D = j;
        return new AbstractC1635f1.C1636a(mo17509c, abstractC2539y1, i, c2217a2, mo16971D, this.f7236g.mo16945R(), this.f7236g.mo16882y(), this.f7233d.m20262d(), this.f7236g.getCurrentPosition(), this.f7236g.mo16917g());
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public final void onAudioDecoderInitialized(final String str, long j, final long j2) {
        final AbstractC1635f1.C1636a m20291n = m20291n();
        m20270x0(m20291n, 1009, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.w0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                C1628d1.m20285q(m20291n, str, j2, (AbstractC1635f1) obj);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public final void onAudioDecoderReleased(final String str) {
        final AbstractC1635f1.C1636a m20291n = m20291n();
        m20270x0(m20291n, 1013, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.f
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onAudioDecoderReleased(m20291n, str);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public final void onAudioDisabled(final C1764d c1764d) {
        final AbstractC1635f1.C1636a m20293m = m20293m();
        m20270x0(m20293m, 1014, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.t
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                C1628d1.m20281s(m20293m, c1764d, (AbstractC1635f1) obj);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public final void onAudioEnabled(final C1764d c1764d) {
        final AbstractC1635f1.C1636a m20291n = m20291n();
        m20270x0(m20291n, 1008, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.r
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                C1628d1.m20279t(m20291n, c1764d, (AbstractC1635f1) obj);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public /* synthetic */ void onAudioInputFormatChanged(C2521v0 c2521v0) {
        C1722r.m20079b(this, c2521v0);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public final void onAudioInputFormatChanged(final C2521v0 c2521v0, final C1768g c1768g) {
        final AbstractC1635f1.C1636a m20291n = m20291n();
        m20270x0(m20291n, 1010, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.n0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                C1628d1.m20277u(m20291n, c2521v0, c1768g, (AbstractC1635f1) obj);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public final void onAudioPositionAdvancing(final long j) {
        final AbstractC1635f1.C1636a m20291n = m20291n();
        m20270x0(m20291n, 1011, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.z0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onAudioPositionAdvancing(m20291n, j);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public final void onAudioSinkError(final Exception exc) {
        final AbstractC1635f1.C1636a m20291n = m20291n();
        m20270x0(m20291n, 1018, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.g
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onAudioSinkError(m20291n, exc);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public final void onAudioUnderrun(final int i, final long j, final long j2) {
        final AbstractC1635f1.C1636a m20291n = m20291n();
        m20270x0(m20291n, 1012, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.a1
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onAudioUnderrun(m20291n, i, j, j2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4525h.AbstractC4526a
    public final void onBandwidthSample(final int i, final long j, final long j2) {
        final AbstractC1635f1.C1636a m20297k = m20297k();
        m20270x0(m20297k, 1006, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.k
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onBandwidthEstimate(m20297k, i, j, j2);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
    public final void onDownstreamFormatChanged(int i, AbstractC2216e0.C2217a c2217a, final C2207a0 c2207a0) {
        final AbstractC1635f1.C1636a m20295l = m20295l(i, c2217a);
        m20270x0(m20295l, 1004, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.e
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onDownstreamFormatChanged(m20295l, c2207a0);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public final void onDroppedFrames(final int i, final long j) {
        final AbstractC1635f1.C1636a m20293m = m20293m();
        m20270x0(m20293m, 1023, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.z
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onDroppedVideoFrames(m20293m, i, j);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* synthetic */ void onEvents(AbstractC2201m1 abstractC2201m1, AbstractC2201m1.C2203b c2203b) {
        C2194l1.m18510a(this, abstractC2201m1, c2203b);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
    public /* synthetic */ void mo12x285eed75(boolean z) {
        C2194l1.m18509b(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    /* renamed from: onExperimentalSleepingForOffloadChanged */
    public /* synthetic */ void mo11x87d9a236(boolean z) {
        C2194l1.m18508c(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public final void onIsLoadingChanged(final boolean z) {
        final AbstractC1635f1.C1636a m20303h = m20303h();
        m20270x0(m20303h, 4, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.b
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onIsLoadingChanged(m20303h, z);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onIsPlayingChanged(final boolean z) {
        final AbstractC1635f1.C1636a m20303h = m20303h();
        m20270x0(m20303h, 8, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.y0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onIsPlayingChanged(m20303h, z);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
    public final void onLoadCanceled(int i, AbstractC2216e0.C2217a c2217a, final C2297w c2297w, final C2207a0 c2207a0) {
        final AbstractC1635f1.C1636a m20295l = m20295l(i, c2217a);
        m20270x0(m20295l, 1002, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.j0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onLoadCanceled(m20295l, c2297w, c2207a0);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
    public final void onLoadCompleted(int i, AbstractC2216e0.C2217a c2217a, final C2297w c2297w, final C2207a0 c2207a0) {
        final AbstractC1635f1.C1636a m20295l = m20295l(i, c2217a);
        m20270x0(m20295l, DefaultWebClient.DERECT_OPEN_OTHER_PAGE, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.w
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onLoadCompleted(m20295l, c2297w, c2207a0);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
    public final void onLoadError(int i, AbstractC2216e0.C2217a c2217a, final C2297w c2297w, final C2207a0 c2207a0, final IOException iOException, final boolean z) {
        final AbstractC1635f1.C1636a m20295l = m20295l(i, c2217a);
        m20270x0(m20295l, 1003, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.f0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onLoadError(m20295l, c2297w, c2207a0, iOException, z);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
    public final void onLoadStarted(int i, AbstractC2216e0.C2217a c2217a, final C2297w c2297w, final C2207a0 c2207a0) {
        final AbstractC1635f1.C1636a m20295l = m20295l(i, c2217a);
        m20270x0(m20295l, IjkMediaCodecInfo.RANK_MAX, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.o0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onLoadStarted(m20295l, c2297w, c2207a0);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* synthetic */ void onLoadingChanged(boolean z) {
        C2194l1.m18505f(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public final void onMediaItemTransition(final C1603a1 c1603a1, final int i) {
        final AbstractC1635f1.C1636a m20303h = m20303h();
        m20270x0(m20303h, 1, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.o
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onMediaItemTransition(m20303h, c1603a1, i);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public final void onPlayWhenReadyChanged(final boolean z, final int i) {
        final AbstractC1635f1.C1636a m20303h = m20303h();
        m20270x0(m20303h, 6, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.u0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onPlayWhenReadyChanged(m20303h, z, i);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public final void onPlaybackParametersChanged(final C2066j1 c2066j1) {
        final AbstractC1635f1.C1636a m20303h = m20303h();
        m20270x0(m20303h, 13, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.c0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onPlaybackParametersChanged(m20303h, c2066j1);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public final void onPlaybackStateChanged(final int i) {
        final AbstractC1635f1.C1636a m20303h = m20303h();
        m20270x0(m20303h, 5, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.b0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onPlaybackStateChanged(m20303h, i);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    /* renamed from: onPlaybackSuppressionReasonChanged */
    public final void mo10x54c8497(final int i) {
        final AbstractC1635f1.C1636a m20303h = m20303h();
        m20270x0(m20303h, 7, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.c
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).mo13x54c8497(m20303h, i);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public final void onPlayerError(final C2432p0 c2432p0) {
        C2212c0 c2212c0 = c2432p0.f10391g;
        final AbstractC1635f1.C1636a m20299j = c2212c0 != null ? m20299j(new AbstractC2216e0.C2217a(c2212c0)) : m20303h();
        m20270x0(m20299j, 11, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.q
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onPlayerError(m20299j, c2432p0);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public final void onPlayerStateChanged(final boolean z, final int i) {
        final AbstractC1635f1.C1636a m20303h = m20303h();
        m20270x0(m20303h, -1, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.t0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onPlayerStateChanged(m20303h, z, i);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public final void onPositionDiscontinuity(final int i) {
        if (i == 1) {
            this.f7237h = false;
        }
        this.f7233d.m20256j((AbstractC2201m1) C2445f.m17560e(this.f7236g));
        final AbstractC1635f1.C1636a m20303h = m20303h();
        m20270x0(m20303h, 12, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.r0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onPositionDiscontinuity(m20303h, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public final void onRenderedFirstFrame(final Surface surface) {
        final AbstractC1635f1.C1636a m20291n = m20291n();
        m20270x0(m20291n, 1027, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.v0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onRenderedFirstFrame(m20291n, surface);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public final void onRepeatModeChanged(final int i) {
        final AbstractC1635f1.C1636a m20303h = m20303h();
        m20270x0(m20303h, 9, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.q0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onRepeatModeChanged(m20303h, i);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public final void onSeekProcessed() {
        final AbstractC1635f1.C1636a m20303h = m20303h();
        m20270x0(m20303h, -1, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.k0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onSeekProcessed(m20303h);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public final void onShuffleModeEnabledChanged(final boolean z) {
        final AbstractC1635f1.C1636a m20303h = m20303h();
        m20270x0(m20303h, 10, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.v
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onShuffleModeChanged(m20303h, z);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
    public final void onSkipSilenceEnabledChanged(final boolean z) {
        final AbstractC1635f1.C1636a m20291n = m20291n();
        m20270x0(m20291n, 1017, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.g0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onSkipSilenceEnabledChanged(m20291n, z);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public final void onStaticMetadataChanged(final List<C2110a> list) {
        final AbstractC1635f1.C1636a m20303h = m20303h();
        m20270x0(m20303h, 3, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.d0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onStaticMetadataChanged(m20303h, list);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public final void onTimelineChanged(AbstractC2539y1 abstractC2539y1, final int i) {
        this.f7233d.m20254l((AbstractC2201m1) C2445f.m17560e(this.f7236g));
        final AbstractC1635f1.C1636a m20303h = m20303h();
        m20270x0(m20303h, 0, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.u
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onTimelineChanged(m20303h, i);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* synthetic */ void onTimelineChanged(AbstractC2539y1 abstractC2539y1, Object obj, int i) {
        C2194l1.m18491t(this, abstractC2539y1, obj, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public final void onTracksChanged(final C2265s0 c2265s0, final C2424l c2424l) {
        final AbstractC1635f1.C1636a m20303h = m20303h();
        m20270x0(m20303h, 2, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.h
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onTracksChanged(m20303h, c2265s0, c2424l);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
    public final void onUpstreamDiscarded(int i, AbstractC2216e0.C2217a c2217a, final C2207a0 c2207a0) {
        final AbstractC1635f1.C1636a m20295l = m20295l(i, c2217a);
        m20270x0(m20295l, 1005, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.i0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onUpstreamDiscarded(m20295l, c2207a0);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public final void onVideoDecoderInitialized(final String str, long j, final long j2) {
        final AbstractC1635f1.C1636a m20291n = m20291n();
        m20270x0(m20291n, 1021, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.m
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                C1628d1.m20304g0(m20291n, str, j2, (AbstractC1635f1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public final void onVideoDecoderReleased(final String str) {
        final AbstractC1635f1.C1636a m20291n = m20291n();
        m20270x0(m20291n, 1024, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.h0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onVideoDecoderReleased(m20291n, str);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public final void onVideoDisabled(final C1764d c1764d) {
        final AbstractC1635f1.C1636a m20293m = m20293m();
        m20270x0(m20293m, 1025, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.i
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                C1628d1.m20300i0(m20293m, c1764d, (AbstractC1635f1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public final void onVideoEnabled(final C1764d c1764d) {
        final AbstractC1635f1.C1636a m20291n = m20291n();
        m20270x0(m20291n, 1020, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.b1
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                C1628d1.m20298j0(m20291n, c1764d, (AbstractC1635f1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public final void onVideoFrameProcessingOffset(final long j, final int i) {
        final AbstractC1635f1.C1636a m20293m = m20293m();
        m20270x0(m20293m, 1026, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.p0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onVideoFrameProcessingOffset(m20293m, j, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public /* synthetic */ void onVideoInputFormatChanged(C2521v0 c2521v0) {
        C4635y.m10788c(this, c2521v0);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public final void onVideoInputFormatChanged(final C2521v0 c2521v0, final C1768g c1768g) {
        final AbstractC1635f1.C1636a m20291n = m20291n();
        m20270x0(m20291n, 1022, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.m0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                C1628d1.m20294l0(m20291n, c2521v0, c1768g, (AbstractC1635f1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4636z
    public final void onVideoSizeChanged(final int i, final int i2, final int i3, final float f) {
        final AbstractC1635f1.C1636a m20291n = m20291n();
        m20270x0(m20291n, 1028, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.j
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onVideoSizeChanged(m20291n, i, i2, i3, f);
            }
        });
    }

    /* renamed from: r0 */
    public final void m20282r0() {
        if (!this.f7237h) {
            final AbstractC1635f1.C1636a m20303h = m20303h();
            this.f7237h = true;
            m20270x0(m20303h, -1, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.x0
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    ((AbstractC1635f1) obj).onSeekStarted(m20303h);
                }
            });
        }
    }

    /* renamed from: s0 */
    public final void m20280s0(final C2110a c2110a) {
        final AbstractC1635f1.C1636a m20303h = m20303h();
        m20270x0(m20303h, 1007, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.d
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onMetadata(m20303h, c2110a);
            }
        });
    }

    /* renamed from: t0 */
    public void m20278t0(final int i, final int i2) {
        final AbstractC1635f1.C1636a m20291n = m20291n();
        m20270x0(m20291n, 1029, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.n
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onSurfaceSizeChanged(m20291n, i, i2);
            }
        });
    }

    /* renamed from: u0 */
    public final void m20276u0(final float f) {
        final AbstractC1635f1.C1636a m20291n = m20291n();
        m20270x0(m20291n, 1019, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.s0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onVolumeChanged(m20291n, f);
            }
        });
    }

    /* renamed from: v0 */
    public void m20274v0() {
        final AbstractC1635f1.C1636a m20303h = m20303h();
        this.f7234e.put(1036, m20303h);
        this.f7235f.m17312g(1036, new C2481t.AbstractC2482a() { // from class: c.i.a.a.b2.x
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
            /* renamed from: a */
            public final void mo16979a(Object obj) {
                ((AbstractC1635f1) obj).onPlayerReleased(m20303h);
            }
        });
    }

    /* renamed from: w0 */
    public final void m20272w0() {
    }

    /* renamed from: x0 */
    protected final void m20270x0(AbstractC1635f1.C1636a c1636a, int i, C2481t.AbstractC2482a<AbstractC1635f1> abstractC2482a) {
        this.f7234e.put(i, c1636a);
        this.f7235f.m17308k(i, abstractC2482a);
    }

    /* renamed from: y0 */
    public void m20268y0(final AbstractC2201m1 abstractC2201m1, Looper looper) {
        C2445f.m17559f(this.f7236g == null || this.f7233d.f7239b.isEmpty());
        this.f7236g = (AbstractC2201m1) C2445f.m17560e(abstractC2201m1);
        this.f7235f = this.f7235f.m17317b(looper, new C2481t.AbstractC2483b() { // from class: c.i.a.a.b2.c1
            {
                C1628d1.this = this;
            }

            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2483b
            /* renamed from: a */
            public final void mo17307a(Object obj, C2491y c2491y) {
                C1628d1.this.m20284q0(abstractC2201m1, (AbstractC1635f1) obj, (AbstractC1635f1.C1637b) c2491y);
            }
        });
    }

    /* renamed from: z0 */
    public final void m20266z0(List<AbstractC2216e0.C2217a> list, AbstractC2216e0.C2217a c2217a) {
        this.f7233d.m20255k(list, c2217a, (AbstractC2201m1) C2445f.m17560e(this.f7236g));
    }
}
