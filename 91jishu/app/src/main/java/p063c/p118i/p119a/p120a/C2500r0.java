package p063c.p118i.p119a.p120a;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import com.google.android.exoplayer2.upstream.AbstractC4525h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.AbstractC2201m1;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.C1782g1;
import p063c.p118i.p119a.p120a.C2309n1;
import p063c.p118i.p119a.p120a.C2504s0;
import p063c.p118i.p119a.p120a.p121b2.C1628d1;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2226h0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2417h;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2428n;
import p063c.p118i.p119a.p120a.p164o2.C2424l;
import p063c.p118i.p119a.p120a.p164o2.C2430o;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2452h;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2479r;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2481t;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p119a.p120a.p165p2.C2491y;
import p063c.p118i.p182b.p184b.AbstractC2734q;

/* renamed from: c.i.a.a.r0 */
/* loaded from: classes.dex */
public final class C2500r0 extends AbstractC1781g0 implements AbstractC2496q0 {

    /* renamed from: A */
    private int f10539A;

    /* renamed from: B */
    private int f10540B;

    /* renamed from: C */
    private long f10541C;

    /* renamed from: b */
    final C2430o f10542b;

    /* renamed from: c */
    private final AbstractC2497q1[] f10543c;

    /* renamed from: d */
    private final AbstractC2428n f10544d;

    /* renamed from: e */
    private final AbstractC2479r f10545e;

    /* renamed from: f */
    private final C2504s0.AbstractC2510f f10546f;

    /* renamed from: g */
    private final C2504s0 f10547g;

    /* renamed from: h */
    private final C2481t<AbstractC2201m1.AbstractC2202a, AbstractC2201m1.C2203b> f10548h;

    /* renamed from: i */
    private final AbstractC2539y1.C2541b f10549i;

    /* renamed from: j */
    private final List<C2501a> f10550j;

    /* renamed from: k */
    private final boolean f10551k;

    /* renamed from: l */
    private final AbstractC2226h0 f10552l;

    /* renamed from: m */
    private final C1628d1 f10553m;

    /* renamed from: n */
    private final Looper f10554n;

    /* renamed from: o */
    private final AbstractC4525h f10555o;

    /* renamed from: p */
    private final AbstractC2452h f10556p;

    /* renamed from: q */
    private int f10557q;

    /* renamed from: r */
    private boolean f10558r;

    /* renamed from: s */
    private int f10559s;

    /* renamed from: t */
    private boolean f10560t;

    /* renamed from: u */
    private int f10561u;

    /* renamed from: v */
    private int f10562v;

    /* renamed from: w */
    private C2524v1 f10563w;

    /* renamed from: x */
    private AbstractC2256p0 f10564x;

    /* renamed from: y */
    private boolean f10565y;

    /* renamed from: z */
    private C1857i1 f10566z;

    /* renamed from: c.i.a.a.r0$a */
    /* loaded from: classes.dex */
    public static final class C2501a implements AbstractC1777f1 {

        /* renamed from: a */
        private final Object f10567a;

        /* renamed from: b */
        private AbstractC2539y1 f10568b;

        public C2501a(Object obj, AbstractC2539y1 abstractC2539y1) {
            this.f10567a = obj;
            this.f10568b = abstractC2539y1;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1777f1
        /* renamed from: a */
        public Object mo17191a() {
            return this.f10567a;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1777f1
        /* renamed from: b */
        public AbstractC2539y1 mo17190b() {
            return this.f10568b;
        }
    }

    @SuppressLint({"HandlerLeak"})
    public C2500r0(AbstractC2497q1[] abstractC2497q1Arr, AbstractC2428n abstractC2428n, AbstractC2226h0 abstractC2226h0, AbstractC2544z0 abstractC2544z0, AbstractC4525h abstractC4525h, C1628d1 c1628d1, boolean z, C2524v1 c2524v1, AbstractC2538y0 abstractC2538y0, long j, boolean z2, AbstractC2452h abstractC2452h, Looper looper, AbstractC2201m1 abstractC2201m1) {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = C2476p0.f10476e;
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 30 + String.valueOf(str).length());
        sb.append("Init ");
        sb.append(hexString);
        sb.append(" [");
        sb.append("ExoPlayerLib/2.13.2");
        sb.append("] [");
        sb.append(str);
        sb.append("]");
        C2485u.m17298f("ExoPlayerImpl", sb.toString());
        C2445f.m17559f(abstractC2497q1Arr.length > 0);
        this.f10543c = (AbstractC2497q1[]) C2445f.m17560e(abstractC2497q1Arr);
        this.f10544d = (AbstractC2428n) C2445f.m17560e(abstractC2428n);
        this.f10552l = abstractC2226h0;
        this.f10555o = abstractC4525h;
        this.f10553m = c1628d1;
        this.f10551k = z;
        this.f10563w = c2524v1;
        this.f10565y = z2;
        this.f10554n = looper;
        this.f10556p = abstractC2452h;
        this.f10557q = 0;
        final AbstractC2201m1 abstractC2201m12 = abstractC2201m1 != null ? abstractC2201m1 : this;
        this.f10548h = new C2481t<>(looper, abstractC2452h, C1613b0.f7205a, new C2481t.AbstractC2483b() { // from class: c.i.a.a.l
            @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2483b
            /* renamed from: a */
            public final void mo17307a(Object obj, C2491y c2491y) {
                ((AbstractC2201m1.AbstractC2202a) obj).onEvents(abstractC2201m12, (AbstractC2201m1.C2203b) c2491y);
            }
        });
        this.f10550j = new ArrayList();
        this.f10564x = new AbstractC2256p0.C2257a(0);
        C2430o c2430o = new C2430o(new C2516t1[abstractC2497q1Arr.length], new AbstractC2417h[abstractC2497q1Arr.length], null);
        this.f10542b = c2430o;
        this.f10549i = new AbstractC2539y1.C2541b();
        this.f10539A = -1;
        this.f10545e = abstractC2452h.mo17510b(looper, null);
        C2504s0.AbstractC2510f abstractC2510f = new C2504s0.AbstractC2510f() { // from class: c.i.a.a.o
            {
                C2500r0.this = this;
            }

            @Override // p063c.p118i.p119a.p120a.C2504s0.AbstractC2510f
            /* renamed from: a */
            public final void mo17056a(C2504s0.C2509e c2509e) {
                C2500r0.this.m17197u0(c2509e);
            }
        };
        this.f10546f = abstractC2510f;
        this.f10566z = C1857i1.m19587k(c2430o);
        if (c1628d1 != null) {
            c1628d1.m20268y0(abstractC2201m12, looper);
            mo16892t(c1628d1);
            abstractC4525h.mo10993g(new Handler(looper), c1628d1);
        }
        this.f10547g = new C2504s0(abstractC2497q1Arr, abstractC2428n, c2430o, abstractC2544z0, abstractC4525h, this.f10557q, this.f10558r, c1628d1, c2524v1, abstractC2538y0, j, z2, looper, abstractC2452h, abstractC2510f);
    }

    /* renamed from: N0 */
    private C1857i1 m17225N0(C1857i1 c1857i1, AbstractC2539y1 abstractC2539y1, Pair<Object, Long> pair) {
        long j;
        C1857i1 m19596b;
        int i;
        C2445f.m17564a(abstractC2539y1.m16822q() || pair != null);
        AbstractC2539y1 abstractC2539y12 = c1857i1.f7955b;
        C1857i1 m19588j = c1857i1.m19588j(abstractC2539y1);
        if (abstractC2539y1.m16822q()) {
            AbstractC2216e0.C2217a m19586l = C1857i1.m19586l();
            C1857i1 m19596b2 = m19588j.m19595c(m19586l, C1856i0.m19599c(this.f10541C), C1856i0.m19599c(this.f10541C), 0L, C2265s0.f9639a, this.f10542b, AbstractC2734q.m16199p()).m19596b(m19586l);
            m19596b2.f7970q = m19596b2.f7972s;
            return m19596b2;
        }
        Object obj = m19588j.f7956c.f9419a;
        boolean z = !obj.equals(((Pair) C2476p0.m17387i(pair)).first);
        AbstractC2216e0.C2217a c2217a = z ? new AbstractC2216e0.C2217a(pair.first) : m19588j.f7956c;
        long longValue = ((Long) pair.second).longValue();
        long m19599c = C1856i0.m19599c(mo16971D());
        if (!abstractC2539y12.m16822q()) {
            m19599c -= abstractC2539y12.mo16827h(obj, this.f10549i).m16808m();
        }
        if (z || longValue < m19599c) {
            C2445f.m17559f(!c2217a.m18477b());
            j = longValue;
            m19596b = m19588j.m19595c(c2217a, longValue, longValue, 0L, z ? C2265s0.f9639a : m19588j.f7961h, z ? this.f10542b : m19588j.f7962i, z ? AbstractC2734q.m16199p() : m19588j.f7963j).m19596b(c2217a);
        } else if (i == 0) {
            int mo12226b = abstractC2539y1.mo12226b(m19588j.f7964k.f9419a);
            if (mo12226b != -1 && abstractC2539y1.m16828f(mo12226b, this.f10549i).f10806c == abstractC2539y1.mo16827h(c2217a.f9419a, this.f10549i).f10806c) {
                return m19588j;
            }
            abstractC2539y1.mo16827h(c2217a.f9419a, this.f10549i);
            long m16819b = c2217a.m18477b() ? this.f10549i.m16819b(c2217a.f9420b, c2217a.f9421c) : this.f10549i.f10807d;
            C1857i1 m19596b3 = m19588j.m19595c(c2217a, m19588j.f7972s, m19588j.f7972s, m16819b - m19588j.f7972s, m19588j.f7961h, m19588j.f7962i, m19588j.f7963j).m19596b(c2217a);
            m19596b3.f7970q = m16819b;
            return m19596b3;
        } else {
            C2445f.m17559f(!c2217a.m18477b());
            long max = Math.max(0L, m19588j.f7971r - (longValue - m19599c));
            j = m19588j.f7970q;
            if (m19588j.f7964k.equals(m19588j.f7956c)) {
                j = longValue + max;
            }
            m19596b = m19588j.m19595c(c2217a, longValue, longValue, max, m19588j.f7961h, m19588j.f7962i, m19588j.f7963j);
        }
        m19596b.f7970q = j;
        return m19596b;
    }

    /* renamed from: O0 */
    private long m17224O0(AbstractC2216e0.C2217a c2217a, long j) {
        long m19598d = C1856i0.m19598d(j);
        this.f10566z.f7955b.mo16827h(c2217a.f9419a, this.f10549i);
        return m19598d + this.f10549i.m16809l();
    }

    /* renamed from: Q0 */
    private C1857i1 m17222Q0(int i, int i2) {
        boolean z = false;
        C2445f.m17564a(i >= 0 && i2 >= i && i2 <= this.f10550j.size());
        int mo16882y = mo16882y();
        AbstractC2539y1 mo16945R = mo16945R();
        int size = this.f10550j.size();
        this.f10559s++;
        m17221R0(i, i2);
        AbstractC2539y1 m17211g0 = m17211g0();
        C1857i1 m17225N0 = m17225N0(this.f10566z, m17211g0, m17206l0(mo16945R, m17211g0));
        int i3 = m17225N0.f7958e;
        if (i3 != 1 && i3 != 4 && i < i2 && i2 == size && mo16882y >= m17225N0.f7955b.mo12221p()) {
            z = true;
        }
        if (z) {
            m17225N0 = m17225N0.m19590h(4);
        }
        this.f10547g.m17107i0(i, i2, this.f10564x);
        return m17225N0;
    }

    /* renamed from: R0 */
    private void m17221R0(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            this.f10550j.remove(i3);
        }
        this.f10564x = this.f10564x.mo18274a(i, i2);
    }

    /* renamed from: V0 */
    private void m17217V0(List<AbstractC2216e0> list, int i, long j, boolean z) {
        int i2 = i;
        int m17207k0 = m17207k0();
        long currentPosition = getCurrentPosition();
        this.f10559s++;
        if (!this.f10550j.isEmpty()) {
            m17221R0(0, this.f10550j.size());
        }
        List<C1782g1.C1785c> m17212f0 = m17212f0(0, list);
        AbstractC2539y1 m17211g0 = m17211g0();
        if (m17211g0.m16822q() || i2 < m17211g0.mo12221p()) {
            long j2 = j;
            if (z) {
                i2 = m17211g0.mo16832a(this.f10558r);
                j2 = -9223372036854775807L;
            } else if (i2 == -1) {
                i2 = m17207k0;
                j2 = currentPosition;
            }
            C1857i1 m17225N0 = m17225N0(this.f10566z, m17211g0, m17205m0(m17211g0, i2, j2));
            int i3 = m17225N0.f7958e;
            if (i2 != -1 && i3 != 1) {
                i3 = (m17211g0.m16822q() || i2 >= m17211g0.mo12221p()) ? 4 : 2;
            }
            C1857i1 m19590h = m17225N0.m19590h(i3);
            this.f10547g.m17170G0(m17212f0, i2, C1856i0.m19599c(j2), this.f10564x);
            m17213Z0(m19590h, false, 4, 0, 1, false);
            return;
        }
        throw new C2532x0(m17211g0, i2, j);
    }

    /* renamed from: Z0 */
    private void m17213Z0(final C1857i1 c1857i1, boolean z, final int i, final int i2, final int i3, boolean z2) {
        final C1603a1 c1603a1;
        C1857i1 c1857i12 = this.f10566z;
        this.f10566z = c1857i1;
        Pair<Boolean, Integer> m17209i0 = m17209i0(c1857i1, c1857i12, z, i, !c1857i12.f7955b.equals(c1857i1.f7955b));
        boolean booleanValue = ((Boolean) m17209i0.first).booleanValue();
        final int intValue = ((Integer) m17209i0.second).intValue();
        if (!c1857i12.f7955b.equals(c1857i1.f7955b)) {
            this.f10548h.m17311h(0, new C2481t.AbstractC2482a() { // from class: c.i.a.a.c
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    AbstractC2201m1.AbstractC2202a abstractC2202a = (AbstractC2201m1.AbstractC2202a) obj;
                    abstractC2202a.onTimelineChanged(c1857i1.f7955b, i2);
                }
            });
        }
        if (z) {
            this.f10548h.m17311h(12, new C2481t.AbstractC2482a() { // from class: c.i.a.a.d
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    ((AbstractC2201m1.AbstractC2202a) obj).onPositionDiscontinuity(i);
                }
            });
        }
        if (booleanValue) {
            if (!c1857i1.f7955b.m16822q()) {
                c1603a1 = c1857i1.f7955b.m16823n(c1857i1.f7955b.mo16827h(c1857i1.f7956c.f9419a, this.f10549i).f10806c, this.f7775a).f10814e;
            } else {
                c1603a1 = null;
            }
            this.f10548h.m17311h(1, new C2481t.AbstractC2482a() { // from class: c.i.a.a.r
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    ((AbstractC2201m1.AbstractC2202a) obj).onMediaItemTransition(c1603a1, intValue);
                }
            });
        }
        C2432p0 c2432p0 = c1857i12.f7959f;
        C2432p0 c2432p02 = c1857i1.f7959f;
        if (c2432p0 != c2432p02 && c2432p02 != null) {
            this.f10548h.m17311h(11, new C2481t.AbstractC2482a() { // from class: c.i.a.a.n
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    ((AbstractC2201m1.AbstractC2202a) obj).onPlayerError(c1857i1.f7959f);
                }
            });
        }
        C2430o c2430o = c1857i12.f7962i;
        C2430o c2430o2 = c1857i1.f7962i;
        if (c2430o != c2430o2) {
            this.f10544d.mo17655d(c2430o2.f10383d);
            final C2424l c2424l = new C2424l(c1857i1.f7962i.f10382c);
            this.f10548h.m17311h(2, new C2481t.AbstractC2482a() { // from class: c.i.a.a.m
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    AbstractC2201m1.AbstractC2202a abstractC2202a = (AbstractC2201m1.AbstractC2202a) obj;
                    abstractC2202a.onTracksChanged(c1857i1.f7961h, c2424l);
                }
            });
        }
        if (!c1857i12.f7963j.equals(c1857i1.f7963j)) {
            this.f10548h.m17311h(3, new C2481t.AbstractC2482a() { // from class: c.i.a.a.j
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    ((AbstractC2201m1.AbstractC2202a) obj).onStaticMetadataChanged(c1857i1.f7963j);
                }
            });
        }
        if (c1857i12.f7960g != c1857i1.f7960g) {
            this.f10548h.m17311h(4, new C2481t.AbstractC2482a() { // from class: c.i.a.a.f
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    ((AbstractC2201m1.AbstractC2202a) obj).onIsLoadingChanged(c1857i1.f7960g);
                }
            });
        }
        if (c1857i12.f7958e != c1857i1.f7958e || c1857i12.f7965l != c1857i1.f7965l) {
            this.f10548h.m17311h(-1, new C2481t.AbstractC2482a() { // from class: c.i.a.a.p
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    ((AbstractC2201m1.AbstractC2202a) obj).onPlayerStateChanged(r0.f7965l, c1857i1.f7958e);
                }
            });
        }
        if (c1857i12.f7958e != c1857i1.f7958e) {
            this.f10548h.m17311h(5, new C2481t.AbstractC2482a() { // from class: c.i.a.a.k
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    ((AbstractC2201m1.AbstractC2202a) obj).onPlaybackStateChanged(c1857i1.f7958e);
                }
            });
        }
        if (c1857i12.f7965l != c1857i1.f7965l) {
            this.f10548h.m17311h(6, new C2481t.AbstractC2482a() { // from class: c.i.a.a.v
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    AbstractC2201m1.AbstractC2202a abstractC2202a = (AbstractC2201m1.AbstractC2202a) obj;
                    abstractC2202a.onPlayWhenReadyChanged(c1857i1.f7965l, i3);
                }
            });
        }
        if (c1857i12.f7966m != c1857i1.f7966m) {
            this.f10548h.m17311h(7, new C2481t.AbstractC2482a() { // from class: c.i.a.a.s
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    ((AbstractC2201m1.AbstractC2202a) obj).mo10x54c8497(c1857i1.f7966m);
                }
            });
        }
        if (m17202p0(c1857i12) != m17202p0(c1857i1)) {
            this.f10548h.m17311h(8, new C2481t.AbstractC2482a() { // from class: c.i.a.a.i
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    ((AbstractC2201m1.AbstractC2202a) obj).onIsPlayingChanged(C2500r0.m17202p0(c1857i1));
                }
            });
        }
        if (!c1857i12.f7967n.equals(c1857i1.f7967n)) {
            this.f10548h.m17311h(13, new C2481t.AbstractC2482a() { // from class: c.i.a.a.w
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    ((AbstractC2201m1.AbstractC2202a) obj).onPlaybackParametersChanged(c1857i1.f7967n);
                }
            });
        }
        if (z2) {
            this.f10548h.m17311h(-1, C1601a.f7135a);
        }
        if (c1857i12.f7968o != c1857i1.f7968o) {
            this.f10548h.m17311h(-1, new C2481t.AbstractC2482a() { // from class: c.i.a.a.g
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    ((AbstractC2201m1.AbstractC2202a) obj).mo12x285eed75(c1857i1.f7968o);
                }
            });
        }
        if (c1857i12.f7969p != c1857i1.f7969p) {
            this.f10548h.m17311h(-1, new C2481t.AbstractC2482a() { // from class: c.i.a.a.u
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    ((AbstractC2201m1.AbstractC2202a) obj).mo11x87d9a236(c1857i1.f7969p);
                }
            });
        }
        this.f10548h.m17316c();
    }

    /* renamed from: f0 */
    private List<C1782g1.C1785c> m17212f0(int i, List<AbstractC2216e0> list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            C1782g1.C1785c c1785c = new C1782g1.C1785c(list.get(i2), this.f10551k);
            arrayList.add(c1785c);
            this.f10550j.add(i2 + i, new C2501a(c1785c.f7795b, c1785c.f7794a.m18174O()));
        }
        this.f10564x = this.f10564x.mo18269f(i, arrayList.size());
        return arrayList;
    }

    /* renamed from: g0 */
    private AbstractC2539y1 m17211g0() {
        return new C2397o1(this.f10550j, this.f10564x);
    }

    /* renamed from: i0 */
    private Pair<Boolean, Integer> m17209i0(C1857i1 c1857i1, C1857i1 c1857i12, boolean z, int i, boolean z2) {
        AbstractC2539y1 abstractC2539y1 = c1857i12.f7955b;
        AbstractC2539y1 abstractC2539y12 = c1857i1.f7955b;
        if (!abstractC2539y12.m16822q() || !abstractC2539y1.m16822q()) {
            int i2 = 3;
            if (abstractC2539y12.m16822q() != abstractC2539y1.m16822q()) {
                return new Pair<>(Boolean.TRUE, 3);
            }
            Object obj = abstractC2539y1.m16823n(abstractC2539y1.mo16827h(c1857i12.f7956c.f9419a, this.f10549i).f10806c, this.f7775a).f10812c;
            Object obj2 = abstractC2539y12.m16823n(abstractC2539y12.mo16827h(c1857i1.f7956c.f9419a, this.f10549i).f10806c, this.f7775a).f10812c;
            int i3 = this.f7775a.f10824o;
            if (obj.equals(obj2)) {
                return (z && i == 0 && abstractC2539y12.mo12226b(c1857i1.f7956c.f9419a) == i3) ? new Pair<>(Boolean.TRUE, 0) : new Pair<>(Boolean.FALSE, -1);
            }
            if (z && i == 0) {
                i2 = 1;
            } else if (z && i == 1) {
                i2 = 2;
            } else if (!z2) {
                throw new IllegalStateException();
            }
            return new Pair<>(Boolean.TRUE, Integer.valueOf(i2));
        }
        return new Pair<>(Boolean.FALSE, -1);
    }

    /* renamed from: k0 */
    private int m17207k0() {
        if (this.f10566z.f7955b.m16822q()) {
            return this.f10539A;
        }
        C1857i1 c1857i1 = this.f10566z;
        return c1857i1.f7955b.mo16827h(c1857i1.f7956c.f9419a, this.f10549i).f10806c;
    }

    /* renamed from: l0 */
    private Pair<Object, Long> m17206l0(AbstractC2539y1 abstractC2539y1, AbstractC2539y1 abstractC2539y12) {
        long mo16971D = mo16971D();
        int i = -1;
        if (abstractC2539y1.m16822q() || abstractC2539y12.m16822q()) {
            boolean z = !abstractC2539y1.m16822q() && abstractC2539y12.m16822q();
            if (!z) {
                i = m17207k0();
            }
            if (z) {
                mo16971D = -9223372036854775807L;
            }
            return m17205m0(abstractC2539y12, i, mo16971D);
        }
        Pair<Object, Long> m16826j = abstractC2539y1.m16826j(this.f7775a, this.f10549i, mo16882y(), C1856i0.m19599c(mo16971D));
        Object obj = ((Pair) C2476p0.m17387i(m16826j)).first;
        if (abstractC2539y12.mo12226b(obj) != -1) {
            return m16826j;
        }
        Object m17082t0 = C2504s0.m17082t0(this.f7775a, this.f10549i, this.f10557q, this.f10558r, obj, abstractC2539y1, abstractC2539y12);
        if (m17082t0 == null) {
            return m17205m0(abstractC2539y12, -1, -9223372036854775807L);
        }
        abstractC2539y12.mo16827h(m17082t0, this.f10549i);
        int i2 = this.f10549i.f10806c;
        return m17205m0(abstractC2539y12, i2, abstractC2539y12.m16823n(i2, this.f7775a).m16803b());
    }

    /* renamed from: m0 */
    private Pair<Object, Long> m17205m0(AbstractC2539y1 abstractC2539y1, int i, long j) {
        if (abstractC2539y1.m16822q()) {
            this.f10539A = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.f10541C = j;
            this.f10540B = 0;
            return null;
        }
        if (i == -1 || i >= abstractC2539y1.mo12221p()) {
            i = abstractC2539y1.mo16832a(this.f10558r);
            j = abstractC2539y1.m16823n(i, this.f7775a).m16803b();
        }
        return abstractC2539y1.m16826j(this.f7775a, this.f10549i, i, C1856i0.m19599c(j));
    }

    /* renamed from: o0 */
    public void m17199s0(C2504s0.C2509e c2509e) {
        int i = this.f10559s - c2509e.f10626c;
        this.f10559s = i;
        boolean z = true;
        if (c2509e.f10627d) {
            this.f10560t = true;
            this.f10561u = c2509e.f10628e;
        }
        if (c2509e.f10629f) {
            this.f10562v = c2509e.f10630g;
        }
        if (i == 0) {
            AbstractC2539y1 abstractC2539y1 = c2509e.f10625b.f7955b;
            if (!this.f10566z.f7955b.m16822q() && abstractC2539y1.m16822q()) {
                this.f10539A = -1;
                this.f10541C = 0L;
                this.f10540B = 0;
            }
            if (!abstractC2539y1.m16822q()) {
                List<AbstractC2539y1> m17774E = ((C2397o1) abstractC2539y1).m17774E();
                if (m17774E.size() != this.f10550j.size()) {
                    z = false;
                }
                C2445f.m17559f(z);
                for (int i2 = 0; i2 < m17774E.size(); i2++) {
                    this.f10550j.get(i2).f10568b = m17774E.get(i2);
                }
            }
            boolean z2 = this.f10560t;
            this.f10560t = false;
            m17213Z0(c2509e.f10625b, z2, this.f10561u, 1, this.f10562v, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p0 */
    public static boolean m17202p0(C1857i1 c1857i1) {
        return c1857i1.f7958e == 3 && c1857i1.f7965l && c1857i1.f7966m == 0;
    }

    /* renamed from: t0 */
    public /* synthetic */ void m17197u0(final C2504s0.C2509e c2509e) {
        this.f10545e.mo17332b(new Runnable() { // from class: c.i.a.a.t
            {
                C2500r0.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C2500r0.this.m17199s0(c2509e);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: A */
    public C2432p0 mo16977A() {
        return this.f10566z.f7959f;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: B */
    public void mo16975B(boolean z) {
        m17216W0(z, 0, 1);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: C */
    public AbstractC2201m1.AbstractC2205d mo16973C() {
        return null;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: D */
    public long mo16971D() {
        if (mo16919f()) {
            C1857i1 c1857i1 = this.f10566z;
            c1857i1.f7955b.mo16827h(c1857i1.f7956c.f9419a, this.f10549i);
            C1857i1 c1857i12 = this.f10566z;
            return c1857i12.f7957d == -9223372036854775807L ? c1857i12.f7955b.m16823n(mo16882y(), this.f7775a).m16803b() : this.f10549i.m16809l() + C1856i0.m19598d(this.f10566z.f7957d);
        }
        return getCurrentPosition();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: F */
    public long mo16968F() {
        if (mo16919f()) {
            C1857i1 c1857i1 = this.f10566z;
            return c1857i1.f7964k.equals(c1857i1.f7956c) ? C1856i0.m19598d(this.f10566z.f7970q) : getDuration();
        }
        return mo16939U();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: G */
    public int mo16966G() {
        return this.f10566z.f7958e;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: J */
    public int mo16960J() {
        if (mo16919f()) {
            return this.f10566z.f7956c.f9420b;
        }
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: K */
    public void mo16958K(final int i) {
        if (this.f10557q != i) {
            this.f10557q = i;
            this.f10547g.m17156N0(i);
            this.f10548h.m17308k(9, new C2481t.AbstractC2482a() { // from class: c.i.a.a.e
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    ((AbstractC2201m1.AbstractC2202a) obj).onRepeatModeChanged(i);
                }
            });
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: O */
    public int mo16951O() {
        return this.f10566z.f7966m;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: P */
    public C2265s0 mo16949P() {
        return this.f10566z.f7961h;
    }

    /* renamed from: P0 */
    public void m17223P0() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = C2476p0.f10476e;
        String m17053b = C2515t0.m17053b();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 36 + String.valueOf(str).length() + String.valueOf(m17053b).length());
        sb.append("Release ");
        sb.append(hexString);
        sb.append(" [");
        sb.append("ExoPlayerLib/2.13.2");
        sb.append("] [");
        sb.append(str);
        sb.append("] [");
        sb.append(m17053b);
        sb.append("]");
        C2485u.m17298f("ExoPlayerImpl", sb.toString());
        if (!this.f10547g.m17115f0()) {
            this.f10548h.m17308k(11, C2495q.f10536a);
        }
        this.f10548h.m17310i();
        this.f10545e.mo17324j(null);
        C1628d1 c1628d1 = this.f10553m;
        if (c1628d1 != null) {
            this.f10555o.mo10996d(c1628d1);
        }
        C1857i1 m19590h = this.f10566z.m19590h(1);
        this.f10566z = m19590h;
        C1857i1 m19596b = m19590h.m19596b(m19590h.f7956c);
        this.f10566z = m19596b;
        m19596b.f7970q = m19596b.f7972s;
        this.f10566z.f7971r = 0L;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: Q */
    public int mo16947Q() {
        return this.f10557q;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: R */
    public AbstractC2539y1 mo16945R() {
        return this.f10566z.f7955b;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: S */
    public Looper mo16943S() {
        return this.f10554n;
    }

    /* renamed from: S0 */
    public void m17220S0(AbstractC2216e0 abstractC2216e0) {
        m17219T0(Collections.singletonList(abstractC2216e0));
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: T */
    public boolean mo16941T() {
        return this.f10558r;
    }

    /* renamed from: T0 */
    public void m17219T0(List<AbstractC2216e0> list) {
        m17218U0(list, true);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: U */
    public long mo16939U() {
        if (this.f10566z.f7955b.m16822q()) {
            return this.f10541C;
        }
        C1857i1 c1857i1 = this.f10566z;
        if (c1857i1.f7964k.f9422d != c1857i1.f7956c.f9422d) {
            return c1857i1.f7955b.m16823n(mo16882y(), this.f7775a).m16801d();
        }
        long j = c1857i1.f7970q;
        if (this.f10566z.f7964k.m18477b()) {
            C1857i1 c1857i12 = this.f10566z;
            AbstractC2539y1.C2541b mo16827h = c1857i12.f7955b.mo16827h(c1857i12.f7964k.f9419a, this.f10549i);
            long m16815f = mo16827h.m16815f(this.f10566z.f7964k.f9420b);
            j = m16815f == Long.MIN_VALUE ? mo16827h.f10807d : m16815f;
        }
        return m17224O0(this.f10566z.f7964k, j);
    }

    /* renamed from: U0 */
    public void m17218U0(List<AbstractC2216e0> list, boolean z) {
        m17217V0(list, -1, -9223372036854775807L, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: W */
    public C2424l mo16935W() {
        return new C2424l(this.f10566z.f7962i.f10382c);
    }

    /* renamed from: W0 */
    public void m17216W0(boolean z, int i, int i2) {
        C1857i1 c1857i1 = this.f10566z;
        if (c1857i1.f7965l == z && c1857i1.f7966m == i) {
            return;
        }
        this.f10559s++;
        C1857i1 m19593e = c1857i1.m19593e(z, i);
        this.f10547g.m17164J0(z, i);
        m17213Z0(m19593e, false, 4, 0, i2, false);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: X */
    public int mo16933X(int i) {
        return this.f10543c[i].getTrackType();
    }

    /* renamed from: X0 */
    public void m17215X0(C2524v1 c2524v1) {
        if (c2524v1 == null) {
            c2524v1 = C2524v1.f10717e;
        }
        if (!this.f10563w.equals(c2524v1)) {
            this.f10563w = c2524v1;
            this.f10547g.m17152P0(c2524v1);
        }
    }

    /* renamed from: Y0 */
    public void m17214Y0(boolean z, C2432p0 c2432p0) {
        C1857i1 m19596b;
        if (z) {
            m19596b = m17222Q0(0, this.f10550j.size()).m19592f(null);
        } else {
            C1857i1 c1857i1 = this.f10566z;
            m19596b = c1857i1.m19596b(c1857i1.f7956c);
            m19596b.f7970q = m19596b.f7972s;
            m19596b.f7971r = 0L;
        }
        C1857i1 m19590h = m19596b.m19590h(1);
        if (c2432p0 != null) {
            m19590h = m19590h.m19592f(c2432p0);
        }
        this.f10559s++;
        this.f10547g.m17123c1();
        m17213Z0(m19590h, false, 4, 0, 1, false);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: Z */
    public AbstractC2201m1.AbstractC2204c mo16929Z() {
        return null;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: c */
    public C2066j1 mo16923c() {
        return this.f10566z.f7967n;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: d */
    public void mo16921d(C2066j1 c2066j1) {
        if (c2066j1 == null) {
            c2066j1 = C2066j1.f9036a;
        }
        if (this.f10566z.f7967n.equals(c2066j1)) {
            return;
        }
        C1857i1 m19591g = this.f10566z.m19591g(c2066j1);
        this.f10559s++;
        this.f10547g.m17160L0(c2066j1);
        m17213Z0(m19591g, false, 4, 0, 1, false);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: e */
    public void mo16920e() {
        C1857i1 c1857i1 = this.f10566z;
        if (c1857i1.f7958e != 1) {
            return;
        }
        C1857i1 m19592f = c1857i1.m19592f(null);
        C1857i1 m19590h = m19592f.m19590h(m19592f.f7955b.m16822q() ? 4 : 2);
        this.f10559s++;
        this.f10547g.m17121d0();
        m17213Z0(m19590h, false, 4, 1, 1, false);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: f */
    public boolean mo16919f() {
        return this.f10566z.f7956c.m18477b();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: g */
    public long mo16917g() {
        return C1856i0.m19598d(this.f10566z.f7971r);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    public long getCurrentPosition() {
        if (this.f10566z.f7955b.m16822q()) {
            return this.f10541C;
        }
        if (this.f10566z.f7956c.m18477b()) {
            return C1856i0.m19598d(this.f10566z.f7972s);
        }
        C1857i1 c1857i1 = this.f10566z;
        return m17224O0(c1857i1.f7956c, c1857i1.f7972s);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    public long getDuration() {
        if (mo16919f()) {
            C1857i1 c1857i1 = this.f10566z;
            AbstractC2216e0.C2217a c2217a = c1857i1.f7956c;
            c1857i1.f7955b.mo16827h(c2217a.f9419a, this.f10549i);
            return C1856i0.m19598d(this.f10549i.m16819b(c2217a.f9420b, c2217a.f9421c));
        }
        return m19790b0();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: h */
    public void mo16915h(int i, long j) {
        AbstractC2539y1 abstractC2539y1 = this.f10566z.f7955b;
        if (i < 0 || (!abstractC2539y1.m16822q() && i >= abstractC2539y1.mo12221p())) {
            throw new C2532x0(abstractC2539y1, i, j);
        }
        int i2 = 1;
        this.f10559s++;
        if (mo16919f()) {
            C2485u.m17296h("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            C2504s0.C2509e c2509e = new C2504s0.C2509e(this.f10566z);
            c2509e.m17060b(1);
            this.f10546f.mo17056a(c2509e);
            return;
        }
        if (mo16966G() != 1) {
            i2 = 2;
        }
        C1857i1 m17225N0 = m17225N0(this.f10566z.m19590h(i2), abstractC2539y1, m17205m0(abstractC2539y1, i, j));
        this.f10547g.m17078v0(abstractC2539y1, i, C1856i0.m19599c(j));
        m17213Z0(m17225N0, true, 1, 0, 1, true);
    }

    /* renamed from: h0 */
    public C2309n1 m17210h0(C2309n1.AbstractC2311b abstractC2311b) {
        return new C2309n1(this.f10547g, abstractC2311b, this.f10566z.f7955b, mo16882y(), this.f10556p, this.f10547g.m17075x());
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: j */
    public boolean mo16911j() {
        return this.f10566z.f7965l;
    }

    /* renamed from: j0 */
    public boolean m17208j0() {
        return this.f10566z.f7969p;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: l */
    public void mo16907l(final boolean z) {
        if (this.f10558r != z) {
            this.f10558r = z;
            this.f10547g.m17148R0(z);
            this.f10548h.m17308k(10, new C2481t.AbstractC2482a() { // from class: c.i.a.a.h
                @Override // p063c.p118i.p119a.p120a.p165p2.C2481t.AbstractC2482a
                /* renamed from: a */
                public final void mo16979a(Object obj) {
                    ((AbstractC2201m1.AbstractC2202a) obj).onShuffleModeEnabledChanged(z);
                }
            });
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: m */
    public void mo16905m(boolean z) {
        m17214Y0(z, null);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2496q0
    /* renamed from: n */
    public AbstractC2428n mo16903n() {
        return this.f10544d;
    }

    /* renamed from: n0 */
    public int m17204n0() {
        return this.f10543c.length;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: o */
    public List<C2110a> mo16901o() {
        return this.f10566z.f7963j;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: q */
    public int mo16897q() {
        if (this.f10566z.f7955b.m16822q()) {
            return this.f10540B;
        }
        C1857i1 c1857i1 = this.f10566z;
        return c1857i1.f7955b.mo12226b(c1857i1.f7956c.f9419a);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: t */
    public void mo16892t(AbstractC2201m1.AbstractC2202a abstractC2202a) {
        this.f10548h.m17318a(abstractC2202a);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: u */
    public int mo16890u() {
        if (mo16919f()) {
            return this.f10566z.f7956c.f9421c;
        }
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: x */
    public void mo16884x(AbstractC2201m1.AbstractC2202a abstractC2202a) {
        this.f10548h.m17309j(abstractC2202a);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: y */
    public int mo16882y() {
        int m17207k0 = m17207k0();
        if (m17207k0 == -1) {
            return 0;
        }
        return m17207k0;
    }
}
