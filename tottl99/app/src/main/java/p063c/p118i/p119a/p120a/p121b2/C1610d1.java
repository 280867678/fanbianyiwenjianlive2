package p063c.p118i.p119a.p120a.p121b2;

import android.os.Looper;
import android.util.SparseArray;
import android.view.Surface;
import com.google.android.exoplayer2.upstream.AbstractC4503h;
import com.google.android.exoplayer2.video.AbstractC4614z;
import com.google.android.exoplayer2.video.C4613y;
import com.just.agentweb.DefaultWebClient;
import java.io.IOException;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.AbstractC2183m1;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.C2048j1;
import p063c.p118i.p119a.p120a.C2176l1;
import p063c.p118i.p119a.p120a.C2414p0;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1705s;
import p063c.p118i.p119a.p120a.p122c2.C1704r;
import p063c.p118i.p119a.p120a.p124e2.C1746d;
import p063c.p118i.p119a.p120a.p124e2.C1750g;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1825w;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0;
import p063c.p118i.p119a.p120a.p151m2.C2189a0;
import p063c.p118i.p119a.p120a.p151m2.C2194c0;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p151m2.C2279w;
import p063c.p118i.p119a.p120a.p164o2.C2406l;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2434h;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2463t;
import p063c.p118i.p119a.p120a.p165p2.C2473y;
import p063c.p118i.p182b.p183a.C2626f;
import p063c.p118i.p182b.p184b.AbstractC2716q;
import p063c.p118i.p182b.p184b.AbstractC2724s;
import p063c.p118i.p182b.p184b.C2733v;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: c.i.a.a.b2.d1 */
/* loaded from: classes.dex */
public class C1610d1 implements AbstractC2183m1.AbstractC2184a, AbstractC1705s, AbstractC4614z, AbstractC2204g0, AbstractC4503h.AbstractC4504a, AbstractC1825w {

    /* renamed from: a */
    private final AbstractC2434h f7224a;

    /* renamed from: b */
    private final AbstractC2521y1.C2523b f7225b;

    /* renamed from: d */
    private final C1611a f7227d;

    /* renamed from: f */
    private C2463t<AbstractC1617f1, AbstractC1617f1.C1619b> f7229f;

    /* renamed from: g */
    private AbstractC2183m1 f7230g;

    /* renamed from: h */
    private boolean f7231h;

    /* renamed from: c */
    private final AbstractC2521y1.C2524c f7226c = new AbstractC2521y1.C2524c();

    /* renamed from: e */
    private final SparseArray<AbstractC1617f1.C1618a> f7228e = new SparseArray<>();

    /* renamed from: c.i.a.a.b2.d1$a */
    /* loaded from: classes.dex */
    public static final class C1611a {

        /* renamed from: a */
        private final AbstractC2521y1.C2523b f7232a;

        /* renamed from: b */
        private AbstractC2716q<AbstractC2198e0.C2199a> f7233b = AbstractC2716q.m13328p();

        /* renamed from: c */
        private AbstractC2724s<AbstractC2198e0.C2199a, AbstractC2521y1> f7234c = AbstractC2724s.m13365j();

        /* renamed from: d */
        private AbstractC2198e0.C2199a f7235d;

        /* renamed from: e */
        private AbstractC2198e0.C2199a f7236e;

        /* renamed from: f */
        private AbstractC2198e0.C2199a f7237f;

        public C1611a(AbstractC2521y1.C2523b c2523b) {
            this.f7232a = c2523b;
        }

        /* renamed from: b */
        private void m7869b(AbstractC2724s.C2725a<AbstractC2198e0.C2199a, AbstractC2521y1> c2725a, AbstractC2198e0.C2199a c2199a, AbstractC2521y1 abstractC2521y1) {
            if (c2199a == null) {
                return;
            }
            if (abstractC2521y1.mo7335b(c2199a.f9413a) == -1 && (abstractC2521y1 = this.f7234c.get(c2199a)) == null) {
                return;
            }
            c2725a.mo9779c(c2199a, abstractC2521y1);
        }

        /* renamed from: c */
        private static AbstractC2198e0.C2199a m7870c(AbstractC2183m1 abstractC2183m1, AbstractC2716q<AbstractC2198e0.C2199a> abstractC2716q, AbstractC2198e0.C2199a c2199a, AbstractC2521y1.C2523b c2523b) {
            AbstractC2521y1 mo8238R = abstractC2183m1.mo8238R();
            int mo8257q = abstractC2183m1.mo8257q();
            Object mo7341m = mo8238R.mo9122q() ? null : mo8238R.mo7341m(mo8257q);
            int mo9127d = (abstractC2183m1.mo8248f() || mo8238R.mo9122q()) ? -1 : mo8238R.mo9117f(mo8257q, c2523b).mo9127d(C1838i0.m8817c(abstractC2183m1.getCurrentPosition()) - c2523b.mo9138m());
            for (int i = 0; i < abstractC2716q.size(); i++) {
                AbstractC2198e0.C2199a c2199a2 = abstractC2716q.get(i);
                if (m7871i(c2199a2, mo7341m, abstractC2183m1.mo8248f(), abstractC2183m1.mo8233J(), abstractC2183m1.mo8259u(), mo9127d)) {
                    return c2199a2;
                }
            }
            if (abstractC2716q.isEmpty() && c2199a != null) {
                if (m7871i(c2199a, mo7341m, abstractC2183m1.mo8248f(), abstractC2183m1.mo8233J(), abstractC2183m1.mo8259u(), mo9127d)) {
                    return c2199a;
                }
            }
            return null;
        }

        /* renamed from: i */
        private static boolean m7871i(AbstractC2198e0.C2199a c2199a, Object obj, boolean z, int i, int i2, int i3) {
            if (!c2199a.f9413a.equals(obj)) {
                return false;
            }
            return (z && c2199a.f9414b == i && c2199a.f9415c == i2) || (!z && c2199a.f9414b == -1 && c2199a.f9417e == i3);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0056, code lost:
            m7869b(r0, r3.f7235d, r4);
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
            if (r3.f7233b.contains(r3.f7235d) == false) goto L10;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
            if (p063c.p118i.p182b.p183a.C2626f.m13052a(r3.f7235d, r3.f7237f) == false) goto L10;
         */
        /* renamed from: m */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void m7872m(AbstractC2521y1 abstractC2521y1) {
            AbstractC2724s.C2725a<AbstractC2198e0.C2199a, AbstractC2521y1> m13362a = AbstractC2724s.m13362a();
            if (this.f7233b.isEmpty()) {
                m7869b(m13362a, this.f7236e, abstractC2521y1);
                if (!C2626f.m13052a(this.f7237f, this.f7236e)) {
                    m7869b(m13362a, this.f7237f, abstractC2521y1);
                }
                if (!C2626f.m13052a(this.f7235d, this.f7236e)) {
                }
            } else {
                for (int i = 0; i < this.f7233b.size(); i++) {
                    m7869b(m13362a, this.f7233b.get(i), abstractC2521y1);
                }
            }
            this.f7234c = m13362a.mo9778a();
        }

        /* renamed from: d */
        public AbstractC2198e0.C2199a mo7058d() {
            return this.f7235d;
        }

        /* renamed from: e */
        public AbstractC2198e0.C2199a mo7059e() {
            if (this.f7233b.isEmpty()) {
                return null;
            }
            return (AbstractC2198e0.C2199a) C2733v.m13405b(this.f7233b);
        }

        /* renamed from: f */
        public AbstractC2521y1 mo7060f(AbstractC2198e0.C2199a c2199a) {
            return this.f7234c.get(c2199a);
        }

        /* renamed from: g */
        public AbstractC2198e0.C2199a mo7061g() {
            return this.f7236e;
        }

        /* renamed from: h */
        public AbstractC2198e0.C2199a mo7062h() {
            return this.f7237f;
        }

        /* renamed from: j */
        public void mo7063j(AbstractC2183m1 abstractC2183m1) {
            this.f7235d = m7870c(abstractC2183m1, this.f7233b, this.f7236e, this.f7232a);
        }

        /* renamed from: k */
        public void mo7064k(List<AbstractC2198e0.C2199a> list, AbstractC2198e0.C2199a c2199a, AbstractC2183m1 abstractC2183m1) {
            this.f7233b = AbstractC2716q.m13327m(list);
            if (!list.isEmpty()) {
                this.f7236e = list.get(0);
                this.f7237f = (AbstractC2198e0.C2199a) C2427f.m11766e(c2199a);
            }
            if (this.f7235d == null) {
                this.f7235d = m7870c(abstractC2183m1, this.f7233b, this.f7236e, this.f7232a);
            }
            m7872m(abstractC2183m1.mo8238R());
        }

        /* renamed from: l */
        public void mo7065l(AbstractC2183m1 abstractC2183m1) {
            this.f7235d = m7870c(abstractC2183m1, this.f7233b, this.f7236e, this.f7232a);
            m7872m(abstractC2183m1.mo8238R());
        }
    }

    public C1610d1(AbstractC2434h abstractC2434h) {
        this.f7224a = (AbstractC2434h) C2427f.m11766e(abstractC2434h);
        this.f7229f = new C2463t<>(C2458p0.m11922O(), abstractC2434h, C1599a.f7202a, C1630l.f7285a);
        AbstractC2521y1.C2523b c2523b = new AbstractC2521y1.C2523b();
        this.f7225b = c2523b;
        this.f7227d = new C1611a(c2523b);
    }

    /* renamed from: g0 */
    public static /* synthetic */ void m7822g0(AbstractC1617f1.C1618a c1618a, String str, long j, AbstractC1617f1 abstractC1617f1) {
        abstractC1617f1.onVideoDecoderInitialized(c1618a, str, j);
        abstractC1617f1.onDecoderInitialized(c1618a, 2, str, j);
    }

    /* renamed from: i0 */
    public static /* synthetic */ void m7824i0(AbstractC1617f1.C1618a c1618a, C1746d c1746d, AbstractC1617f1 abstractC1617f1) {
        abstractC1617f1.onVideoDisabled(c1618a, c1746d);
        abstractC1617f1.onDecoderDisabled(c1618a, 2, c1746d);
    }

    /* renamed from: j */
    private AbstractC1617f1.C1618a m7825j(AbstractC2198e0.C2199a c2199a) {
        C2427f.m11766e(this.f7230g);
        AbstractC2521y1 mo7060f = c2199a == null ? null : this.f7227d.mo7060f(c2199a);
        if (c2199a == null || mo7060f == null) {
            int mo8261y = this.f7230g.mo8261y();
            AbstractC2521y1 mo8238R = this.f7230g.mo8238R();
            if (!(mo8261y < mo8238R.mo8452p())) {
                mo8238R = AbstractC2521y1.f10797a;
            }
            return mo6999i(mo8238R, mo8261y, null);
        }
        return mo6999i(mo7060f, mo7060f.mo7339h(c2199a.f9413a, this.f7225b).f10800c, c2199a);
    }

    /* renamed from: j0 */
    public static /* synthetic */ void m7826j0(AbstractC1617f1.C1618a c1618a, C1746d c1746d, AbstractC1617f1 abstractC1617f1) {
        abstractC1617f1.onVideoEnabled(c1618a, c1746d);
        abstractC1617f1.onDecoderEnabled(c1618a, 2, c1746d);
    }

    /* renamed from: k */
    private AbstractC1617f1.C1618a m7827k() {
        return m7825j(this.f7227d.mo7059e());
    }

    /* renamed from: l */
    private AbstractC1617f1.C1618a m7829l(int i, AbstractC2198e0.C2199a c2199a) {
        C2427f.m11766e(this.f7230g);
        boolean z = true;
        if (c2199a != null) {
            if (this.f7227d.mo7060f(c2199a) == null) {
                z = false;
            }
            return z ? m7825j(c2199a) : mo6999i(AbstractC2521y1.f10797a, i, c2199a);
        }
        AbstractC2521y1 mo8238R = this.f7230g.mo8238R();
        if (i >= mo8238R.mo8452p()) {
            z = false;
        }
        if (!z) {
            mo8238R = AbstractC2521y1.f10797a;
        }
        return mo6999i(mo8238R, i, null);
    }

    /* renamed from: l0 */
    public static /* synthetic */ void m7830l0(AbstractC1617f1.C1618a c1618a, C2503v0 c2503v0, C1750g c1750g, AbstractC1617f1 abstractC1617f1) {
        abstractC1617f1.onVideoInputFormatChanged(c1618a, c2503v0, c1750g);
        abstractC1617f1.onDecoderInputFormatChanged(c1618a, 2, c2503v0);
    }

    /* renamed from: m */
    private AbstractC1617f1.C1618a m7831m() {
        return m7825j(this.f7227d.mo7061g());
    }

    /* renamed from: n */
    private AbstractC1617f1.C1618a m7833n() {
        return m7825j(this.f7227d.mo7062h());
    }

    /* renamed from: o */
    public static /* synthetic */ void m7835o(AbstractC1617f1 abstractC1617f1, AbstractC1617f1.C1619b c1619b) {
    }

    /* renamed from: p0 */
    public /* synthetic */ void mo7048q0(AbstractC2183m1 abstractC2183m1, AbstractC1617f1 abstractC1617f1, AbstractC1617f1.C1619b c1619b) {
        c1619b.mo7130f(this.f7228e);
        abstractC1617f1.onEvents(abstractC2183m1, c1619b);
    }

    /* renamed from: q */
    public static /* synthetic */ void m7839q(AbstractC1617f1.C1618a c1618a, String str, long j, AbstractC1617f1 abstractC1617f1) {
        abstractC1617f1.onAudioDecoderInitialized(c1618a, str, j);
        abstractC1617f1.onDecoderInitialized(c1618a, 1, str, j);
    }

    /* renamed from: s */
    public static /* synthetic */ void m7841s(AbstractC1617f1.C1618a c1618a, C1746d c1746d, AbstractC1617f1 abstractC1617f1) {
        abstractC1617f1.onAudioDisabled(c1618a, c1746d);
        abstractC1617f1.onDecoderDisabled(c1618a, 1, c1746d);
    }

    /* renamed from: t */
    public static /* synthetic */ void m7842t(AbstractC1617f1.C1618a c1618a, C1746d c1746d, AbstractC1617f1 abstractC1617f1) {
        abstractC1617f1.onAudioEnabled(c1618a, c1746d);
        abstractC1617f1.onDecoderEnabled(c1618a, 1, c1746d);
    }

    /* renamed from: u */
    public static /* synthetic */ void m7843u(AbstractC1617f1.C1618a c1618a, C2503v0 c2503v0, C1750g c1750g, AbstractC1617f1 abstractC1617f1) {
        abstractC1617f1.onAudioInputFormatChanged(c1618a, c2503v0, c1750g);
        abstractC1617f1.onDecoderInputFormatChanged(c1618a, 1, c2503v0);
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
    /* renamed from: a */
    public final void mo6991a(int i, AbstractC2198e0.C2199a c2199a, final Exception exc) {
        final AbstractC1617f1.C1618a m7829l = m7829l(i, c2199a);
        mo7055x0(m7829l, 1032, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.s
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onDrmSessionManagerError(m7829l, exc);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
    /* renamed from: b */
    public final void mo6992b(int i, AbstractC2198e0.C2199a c2199a) {
        final AbstractC1617f1.C1618a m7829l = m7829l(i, c2199a);
        mo7055x0(m7829l, 1034, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.e0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onDrmKeysRemoved(m7829l);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
    /* renamed from: c */
    public final void mo6993c(int i, AbstractC2198e0.C2199a c2199a) {
        final AbstractC1617f1.C1618a m7829l = m7829l(i, c2199a);
        mo7055x0(m7829l, 1030, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.a0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onDrmSessionAcquired(m7829l);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
    /* renamed from: d */
    public final void mo6994d(int i, AbstractC2198e0.C2199a c2199a) {
        final AbstractC1617f1.C1618a m7829l = m7829l(i, c2199a);
        mo7055x0(m7829l, 1031, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.y
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onDrmKeysLoaded(m7829l);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
    /* renamed from: e */
    public final void mo6995e(int i, AbstractC2198e0.C2199a c2199a) {
        final AbstractC1617f1.C1618a m7829l = m7829l(i, c2199a);
        mo7055x0(m7829l, 1035, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.l0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onDrmSessionReleased(m7829l);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
    /* renamed from: f */
    public final void mo6996f(int i, AbstractC2198e0.C2199a c2199a) {
        final AbstractC1617f1.C1618a m7829l = m7829l(i, c2199a);
        mo7055x0(m7829l, 1033, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.p
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onDrmKeysRestored(m7829l);
            }
        });
    }

    /* renamed from: g */
    public void mo6997g(AbstractC1617f1 abstractC1617f1) {
        C2427f.m11766e(abstractC1617f1);
        this.f7229f.mo8974a(abstractC1617f1);
    }

    /* renamed from: h */
    protected final AbstractC1617f1.C1618a mo6998h() {
        return m7825j(this.f7227d.mo7058d());
    }

    @RequiresNonNull({"player"})
    /* renamed from: i */
    protected final AbstractC1617f1.C1618a mo6999i(AbstractC2521y1 abstractC2521y1, int i, AbstractC2198e0.C2199a c2199a) {
        long mo8230D;
        AbstractC2198e0.C2199a c2199a2 = abstractC2521y1.mo9122q() ? null : c2199a;
        long mo8925c = this.f7224a.mo8925c();
        boolean z = true;
        boolean z2 = abstractC2521y1.equals(this.f7230g.mo8238R()) && i == this.f7230g.mo8261y();
        long j = 0;
        if (c2199a2 != null && c2199a2.mo8295b()) {
            if (!z2 || this.f7230g.mo8233J() != c2199a2.f9414b || this.f7230g.mo8259u() != c2199a2.f9415c) {
                z = false;
            }
            if (z) {
                j = this.f7230g.getCurrentPosition();
            }
        } else if (z2) {
            mo8230D = this.f7230g.mo8230D();
            return new AbstractC1617f1.C1618a(mo8925c, abstractC2521y1, i, c2199a2, mo8230D, this.f7230g.mo8238R(), this.f7230g.mo8261y(), this.f7227d.mo7058d(), this.f7230g.getCurrentPosition(), this.f7230g.mo8249g());
        } else if (!abstractC2521y1.mo9122q()) {
            j = abstractC2521y1.mo9121n(i, this.f7226c).mo9143b();
        }
        mo8230D = j;
        return new AbstractC1617f1.C1618a(mo8925c, abstractC2521y1, i, c2199a2, mo8230D, this.f7230g.mo8238R(), this.f7230g.mo8261y(), this.f7227d.mo7058d(), this.f7230g.getCurrentPosition(), this.f7230g.mo8249g());
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public final void onAudioDecoderInitialized(final String str, long j, final long j2) {
        final AbstractC1617f1.C1618a m7833n = m7833n();
        mo7055x0(m7833n, 1009, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.w0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                C1610d1.m7839q(m7833n, str, j2, (AbstractC1617f1) obj);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public final void onAudioDecoderReleased(final String str) {
        final AbstractC1617f1.C1618a m7833n = m7833n();
        mo7055x0(m7833n, 1013, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.f
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onAudioDecoderReleased(m7833n, str);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public final void onAudioDisabled(final C1746d c1746d) {
        final AbstractC1617f1.C1618a m7831m = m7831m();
        mo7055x0(m7831m, 1014, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.t
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                C1610d1.m7841s(m7831m, c1746d, (AbstractC1617f1) obj);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public final void onAudioEnabled(final C1746d c1746d) {
        final AbstractC1617f1.C1618a m7833n = m7833n();
        mo7055x0(m7833n, 1008, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.r
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                C1610d1.m7842t(m7833n, c1746d, (AbstractC1617f1) obj);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public /* synthetic */ void onAudioInputFormatChanged(C2503v0 c2503v0) {
        C1704r.m8161b(this, c2503v0);
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public final void onAudioInputFormatChanged(final C2503v0 c2503v0, final C1750g c1750g) {
        final AbstractC1617f1.C1618a m7833n = m7833n();
        mo7055x0(m7833n, 1010, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.n0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                C1610d1.m7843u(m7833n, c2503v0, c1750g, (AbstractC1617f1) obj);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public final void onAudioPositionAdvancing(final long j) {
        final AbstractC1617f1.C1618a m7833n = m7833n();
        mo7055x0(m7833n, 1011, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.z0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onAudioPositionAdvancing(m7833n, j);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public final void onAudioSinkError(final Exception exc) {
        final AbstractC1617f1.C1618a m7833n = m7833n();
        mo7055x0(m7833n, 1018, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.g
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onAudioSinkError(m7833n, exc);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public final void onAudioUnderrun(final int i, final long j, final long j2) {
        final AbstractC1617f1.C1618a m7833n = m7833n();
        mo7055x0(m7833n, 1012, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.a1
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onAudioUnderrun(m7833n, i, j, j2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4503h.AbstractC4504a
    public final void onBandwidthSample(final int i, final long j, final long j2) {
        final AbstractC1617f1.C1618a m7827k = m7827k();
        mo7055x0(m7827k, 1006, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.k
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onBandwidthEstimate(m7827k, i, j, j2);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
    public final void onDownstreamFormatChanged(int i, AbstractC2198e0.C2199a c2199a, final C2189a0 c2189a0) {
        final AbstractC1617f1.C1618a m7829l = m7829l(i, c2199a);
        mo7055x0(m7829l, 1004, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.e
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onDownstreamFormatChanged(m7829l, c2189a0);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public final void onDroppedFrames(final int i, final long j) {
        final AbstractC1617f1.C1618a m7831m = m7831m();
        mo7055x0(m7831m, 1023, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.z
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onDroppedVideoFrames(m7831m, i, j);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* synthetic */ void onEvents(AbstractC2183m1 abstractC2183m1, AbstractC2183m1.C2185b c2185b) {
        C2176l1.m10372a(this, abstractC2183m1, c2185b);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
    public /* synthetic */ void mo32896x285eed75(boolean z) {
        C2176l1.m10373b(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    /* renamed from: onExperimentalSleepingForOffloadChanged */
    public /* synthetic */ void mo32895x87d9a236(boolean z) {
        C2176l1.m10374c(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public final void onIsLoadingChanged(final boolean z) {
        final AbstractC1617f1.C1618a mo6998h = mo6998h();
        mo7055x0(mo6998h, 4, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.b
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onIsLoadingChanged(mo6998h, z);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onIsPlayingChanged(final boolean z) {
        final AbstractC1617f1.C1618a mo6998h = mo6998h();
        mo7055x0(mo6998h, 8, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.y0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onIsPlayingChanged(mo6998h, z);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
    public final void onLoadCanceled(int i, AbstractC2198e0.C2199a c2199a, final C2279w c2279w, final C2189a0 c2189a0) {
        final AbstractC1617f1.C1618a m7829l = m7829l(i, c2199a);
        mo7055x0(m7829l, 1002, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.j0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onLoadCanceled(m7829l, c2279w, c2189a0);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
    public final void onLoadCompleted(int i, AbstractC2198e0.C2199a c2199a, final C2279w c2279w, final C2189a0 c2189a0) {
        final AbstractC1617f1.C1618a m7829l = m7829l(i, c2199a);
        mo7055x0(m7829l, DefaultWebClient.DERECT_OPEN_OTHER_PAGE, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.w
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onLoadCompleted(m7829l, c2279w, c2189a0);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
    public final void onLoadError(int i, AbstractC2198e0.C2199a c2199a, final C2279w c2279w, final C2189a0 c2189a0, final IOException iOException, final boolean z) {
        final AbstractC1617f1.C1618a m7829l = m7829l(i, c2199a);
        mo7055x0(m7829l, 1003, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.f0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onLoadError(m7829l, c2279w, c2189a0, iOException, z);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
    public final void onLoadStarted(int i, AbstractC2198e0.C2199a c2199a, final C2279w c2279w, final C2189a0 c2189a0) {
        final AbstractC1617f1.C1618a m7829l = m7829l(i, c2199a);
        mo7055x0(m7829l, IjkMediaCodecInfo.RANK_MAX, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.o0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onLoadStarted(m7829l, c2279w, c2189a0);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* synthetic */ void onLoadingChanged(boolean z) {
        C2176l1.m10377f(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public final void onMediaItemTransition(final C1585a1 c1585a1, final int i) {
        final AbstractC1617f1.C1618a mo6998h = mo6998h();
        mo7055x0(mo6998h, 1, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.o
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onMediaItemTransition(mo6998h, c1585a1, i);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public final void onPlayWhenReadyChanged(final boolean z, final int i) {
        final AbstractC1617f1.C1618a mo6998h = mo6998h();
        mo7055x0(mo6998h, 6, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.u0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onPlayWhenReadyChanged(mo6998h, z, i);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public final void onPlaybackParametersChanged(final C2048j1 c2048j1) {
        final AbstractC1617f1.C1618a mo6998h = mo6998h();
        mo7055x0(mo6998h, 13, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.c0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onPlaybackParametersChanged(mo6998h, c2048j1);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public final void onPlaybackStateChanged(final int i) {
        final AbstractC1617f1.C1618a mo6998h = mo6998h();
        mo7055x0(mo6998h, 5, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.b0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onPlaybackStateChanged(mo6998h, i);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    /* renamed from: onPlaybackSuppressionReasonChanged */
    public final void mo32894x54c8497(final int i) {
        final AbstractC1617f1.C1618a mo6998h = mo6998h();
        mo7055x0(mo6998h, 7, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.c
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).mo32897x54c8497(mo6998h, i);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public final void onPlayerError(final C2414p0 c2414p0) {
        C2194c0 c2194c0 = c2414p0.f10385g;
        final AbstractC1617f1.C1618a m7825j = c2194c0 != null ? m7825j(new AbstractC2198e0.C2199a(c2194c0)) : mo6998h();
        mo7055x0(m7825j, 11, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.q
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onPlayerError(m7825j, c2414p0);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public final void onPlayerStateChanged(final boolean z, final int i) {
        final AbstractC1617f1.C1618a mo6998h = mo6998h();
        mo7055x0(mo6998h, -1, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.t0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onPlayerStateChanged(mo6998h, z, i);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public final void onPositionDiscontinuity(final int i) {
        if (i == 1) {
            this.f7231h = false;
        }
        this.f7227d.mo7063j((AbstractC2183m1) C2427f.m11766e(this.f7230g));
        final AbstractC1617f1.C1618a mo6998h = mo6998h();
        mo7055x0(mo6998h, 12, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.r0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onPositionDiscontinuity(mo6998h, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public final void onRenderedFirstFrame(final Surface surface) {
        final AbstractC1617f1.C1618a m7833n = m7833n();
        mo7055x0(m7833n, 1027, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.v0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onRenderedFirstFrame(m7833n, surface);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public final void onRepeatModeChanged(final int i) {
        final AbstractC1617f1.C1618a mo6998h = mo6998h();
        mo7055x0(mo6998h, 9, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.q0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onRepeatModeChanged(mo6998h, i);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public final void onSeekProcessed() {
        final AbstractC1617f1.C1618a mo6998h = mo6998h();
        mo7055x0(mo6998h, -1, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.k0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onSeekProcessed(mo6998h);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public final void onShuffleModeEnabledChanged(final boolean z) {
        final AbstractC1617f1.C1618a mo6998h = mo6998h();
        mo7055x0(mo6998h, 10, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.v
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onShuffleModeChanged(mo6998h, z);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
    public final void onSkipSilenceEnabledChanged(final boolean z) {
        final AbstractC1617f1.C1618a m7833n = m7833n();
        mo7055x0(m7833n, 1017, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.g0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onSkipSilenceEnabledChanged(m7833n, z);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public final void onStaticMetadataChanged(final List<C2092a> list) {
        final AbstractC1617f1.C1618a mo6998h = mo6998h();
        mo7055x0(mo6998h, 3, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.d0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onStaticMetadataChanged(mo6998h, list);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public final void onTimelineChanged(AbstractC2521y1 abstractC2521y1, final int i) {
        this.f7227d.mo7065l((AbstractC2183m1) C2427f.m11766e(this.f7230g));
        final AbstractC1617f1.C1618a mo6998h = mo6998h();
        mo7055x0(mo6998h, 0, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.u
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onTimelineChanged(mo6998h, i);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* synthetic */ void onTimelineChanged(AbstractC2521y1 abstractC2521y1, Object obj, int i) {
        C2176l1.m10391t(this, abstractC2521y1, obj, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public final void onTracksChanged(final C2247s0 c2247s0, final C2406l c2406l) {
        final AbstractC1617f1.C1618a mo6998h = mo6998h();
        mo7055x0(mo6998h, 2, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.h
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onTracksChanged(mo6998h, c2247s0, c2406l);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
    public final void onUpstreamDiscarded(int i, AbstractC2198e0.C2199a c2199a, final C2189a0 c2189a0) {
        final AbstractC1617f1.C1618a m7829l = m7829l(i, c2199a);
        mo7055x0(m7829l, 1005, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.i0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onUpstreamDiscarded(m7829l, c2189a0);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public final void onVideoDecoderInitialized(final String str, long j, final long j2) {
        final AbstractC1617f1.C1618a m7833n = m7833n();
        mo7055x0(m7833n, 1021, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.m
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                C1610d1.m7822g0(m7833n, str, j2, (AbstractC1617f1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public final void onVideoDecoderReleased(final String str) {
        final AbstractC1617f1.C1618a m7833n = m7833n();
        mo7055x0(m7833n, 1024, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.h0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onVideoDecoderReleased(m7833n, str);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public final void onVideoDisabled(final C1746d c1746d) {
        final AbstractC1617f1.C1618a m7831m = m7831m();
        mo7055x0(m7831m, 1025, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.i
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                C1610d1.m7824i0(m7831m, c1746d, (AbstractC1617f1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public final void onVideoEnabled(final C1746d c1746d) {
        final AbstractC1617f1.C1618a m7833n = m7833n();
        mo7055x0(m7833n, 1020, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.b1
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                C1610d1.m7826j0(m7833n, c1746d, (AbstractC1617f1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public final void onVideoFrameProcessingOffset(final long j, final int i) {
        final AbstractC1617f1.C1618a m7831m = m7831m();
        mo7055x0(m7831m, 1026, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.p0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onVideoFrameProcessingOffset(m7831m, j, i);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public /* synthetic */ void onVideoInputFormatChanged(C2503v0 c2503v0) {
        C4613y.m19994c(this, c2503v0);
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public final void onVideoInputFormatChanged(final C2503v0 c2503v0, final C1750g c1750g) {
        final AbstractC1617f1.C1618a m7833n = m7833n();
        mo7055x0(m7833n, 1022, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.m0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                C1610d1.m7830l0(m7833n, c2503v0, c1750g, (AbstractC1617f1) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.video.AbstractC4614z
    public final void onVideoSizeChanged(final int i, final int i2, final int i3, final float f) {
        final AbstractC1617f1.C1618a m7833n = m7833n();
        mo7055x0(m7833n, 1028, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.j
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onVideoSizeChanged(m7833n, i, i2, i3, f);
            }
        });
    }

    /* renamed from: r0 */
    public final void mo7049r0() {
        if (!this.f7231h) {
            final AbstractC1617f1.C1618a mo6998h = mo6998h();
            this.f7231h = true;
            mo7055x0(mo6998h, -1, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.x0
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    ((AbstractC1617f1) obj).onSeekStarted(mo6998h);
                }
            });
        }
    }

    /* renamed from: s0 */
    public final void mo7050s0(final C2092a c2092a) {
        final AbstractC1617f1.C1618a mo6998h = mo6998h();
        mo7055x0(mo6998h, 1007, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.d
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onMetadata(mo6998h, c2092a);
            }
        });
    }

    /* renamed from: t0 */
    public void mo7051t0(final int i, final int i2) {
        final AbstractC1617f1.C1618a m7833n = m7833n();
        mo7055x0(m7833n, 1029, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.n
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onSurfaceSizeChanged(m7833n, i, i2);
            }
        });
    }

    /* renamed from: u0 */
    public final void mo7052u0(final float f) {
        final AbstractC1617f1.C1618a m7833n = m7833n();
        mo7055x0(m7833n, 1019, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.s0
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onVolumeChanged(m7833n, f);
            }
        });
    }

    /* renamed from: v0 */
    public void mo7053v0() {
        final AbstractC1617f1.C1618a mo6998h = mo6998h();
        this.f7228e.put(1036, mo6998h);
        this.f7229f.mo8977g(1036, new C2463t.AbstractC2464a() { // from class: c.i.a.a.b2.x
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
            /* renamed from: a */
            public final void mo6960a(Object obj) {
                ((AbstractC1617f1) obj).onPlayerReleased(mo6998h);
            }
        });
    }

    /* renamed from: w0 */
    public final void mo7054w0() {
    }

    /* renamed from: x0 */
    protected final void mo7055x0(AbstractC1617f1.C1618a c1618a, int i, C2463t.AbstractC2464a<AbstractC1617f1> abstractC2464a) {
        this.f7228e.put(i, c1618a);
        this.f7229f.mo8981k(i, abstractC2464a);
    }

    /* renamed from: y0 */
    public void mo7056y0(final AbstractC2183m1 abstractC2183m1, Looper looper) {
        C2427f.m11767f(this.f7230g == null || this.f7227d.f7233b.isEmpty());
        this.f7230g = (AbstractC2183m1) C2427f.m11766e(abstractC2183m1);
        this.f7229f = this.f7229f.mo8975b(looper, new C2463t.AbstractC2465b() { // from class: c.i.a.a.b2.c1
            {
                C1610d1.this = this;
            }

            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2465b
            /* renamed from: a */
            public final void mo6990a(Object obj, C2473y c2473y) {
                C1610d1.this.mo7048q0(abstractC2183m1, (AbstractC1617f1) obj, (AbstractC1617f1.C1619b) c2473y);
            }
        });
    }

    /* renamed from: z0 */
    public final void mo7057z0(List<AbstractC2198e0.C2199a> list, AbstractC2198e0.C2199a c2199a) {
        this.f7227d.mo7064k(list, c2199a, (AbstractC2183m1) C2427f.m11766e(this.f7230g));
    }
}
