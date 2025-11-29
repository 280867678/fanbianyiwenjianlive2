package p063c.p118i.p119a.p120a;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import com.google.android.exoplayer2.upstream.AbstractC4503h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.AbstractC2183m1;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.C1764g1;
import p063c.p118i.p119a.p120a.C2291n1;
import p063c.p118i.p119a.p120a.C2486s0;
import p063c.p118i.p119a.p120a.p121b2.C1610d1;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2208h0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2238p0;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2399h;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2410n;
import p063c.p118i.p119a.p120a.p164o2.C2406l;
import p063c.p118i.p119a.p120a.p164o2.C2412o;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2434h;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2461r;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2463t;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p119a.p120a.p165p2.C2473y;
import p063c.p118i.p182b.p184b.AbstractC2716q;

/* renamed from: c.i.a.a.r0 */
/* loaded from: classes.dex */
public final class C2482r0 extends AbstractC1763g0 implements AbstractC2478q0 {

    /* renamed from: A */
    private int f10533A;

    /* renamed from: B */
    private int f10534B;

    /* renamed from: C */
    private long f10535C;

    /* renamed from: b */
    final C2412o f10536b;

    /* renamed from: c */
    private final AbstractC2479q1[] f10537c;

    /* renamed from: d */
    private final AbstractC2410n f10538d;

    /* renamed from: e */
    private final AbstractC2461r f10539e;

    /* renamed from: f */
    private final C2486s0.AbstractC2492f f10540f;

    /* renamed from: g */
    private final C2486s0 f10541g;

    /* renamed from: h */
    private final C2463t<AbstractC2183m1.AbstractC2184a, AbstractC2183m1.C2185b> f10542h;

    /* renamed from: i */
    private final AbstractC2521y1.C2523b f10543i;

    /* renamed from: j */
    private final List<C2483a> f10544j;

    /* renamed from: k */
    private final boolean f10545k;

    /* renamed from: l */
    private final AbstractC2208h0 f10546l;

    /* renamed from: m */
    private final C1610d1 f10547m;

    /* renamed from: n */
    private final Looper f10548n;

    /* renamed from: o */
    private final AbstractC4503h f10549o;

    /* renamed from: p */
    private final AbstractC2434h f10550p;

    /* renamed from: q */
    private int f10551q;

    /* renamed from: r */
    private boolean f10552r;

    /* renamed from: s */
    private int f10553s;

    /* renamed from: t */
    private boolean f10554t;

    /* renamed from: u */
    private int f10555u;

    /* renamed from: v */
    private int f10556v;

    /* renamed from: w */
    private C2506v1 f10557w;

    /* renamed from: x */
    private AbstractC2238p0 f10558x;

    /* renamed from: y */
    private boolean f10559y;

    /* renamed from: z */
    private C1839i1 f10560z;

    /* renamed from: c.i.a.a.r0$a */
    /* loaded from: classes.dex */
    public static final class C2483a implements AbstractC1759f1 {

        /* renamed from: a */
        private final Object f10561a;

        /* renamed from: b */
        private AbstractC2521y1 f10562b;

        public C2483a(Object obj, AbstractC2521y1 abstractC2521y1) {
            this.f10561a = obj;
            this.f10562b = abstractC2521y1;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1759f1
        /* renamed from: a */
        public Object mo7422a() {
            return this.f10561a;
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC1759f1
        /* renamed from: b */
        public AbstractC2521y1 mo7423b() {
            return this.f10562b;
        }
    }

    @SuppressLint({"HandlerLeak"})
    public C2482r0(AbstractC2479q1[] abstractC2479q1Arr, AbstractC2410n abstractC2410n, AbstractC2208h0 abstractC2208h0, AbstractC2526z0 abstractC2526z0, AbstractC4503h abstractC4503h, C1610d1 c1610d1, boolean z, C2506v1 c2506v1, AbstractC2520y0 abstractC2520y0, long j, boolean z2, AbstractC2434h abstractC2434h, Looper looper, AbstractC2183m1 abstractC2183m1) {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = C2458p0.f10470e;
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 30 + String.valueOf(str).length());
        sb.append("Init ");
        sb.append(hexString);
        sb.append(" [");
        sb.append("ExoPlayerLib/2.13.2");
        sb.append("] [");
        sb.append(str);
        sb.append("]");
        C2467u.m12052f("ExoPlayerImpl", sb.toString());
        C2427f.m11767f(abstractC2479q1Arr.length > 0);
        this.f10537c = (AbstractC2479q1[]) C2427f.m11766e(abstractC2479q1Arr);
        this.f10538d = (AbstractC2410n) C2427f.m11766e(abstractC2410n);
        this.f10546l = abstractC2208h0;
        this.f10549o = abstractC4503h;
        this.f10547m = c1610d1;
        this.f10545k = z;
        this.f10557w = c2506v1;
        this.f10559y = z2;
        this.f10548n = looper;
        this.f10550p = abstractC2434h;
        this.f10551q = 0;
        final AbstractC2183m1 abstractC2183m12 = abstractC2183m1 != null ? abstractC2183m1 : this;
        this.f10542h = new C2463t<>(looper, abstractC2434h, C1595b0.f7199a, new C2463t.AbstractC2465b() { // from class: c.i.a.a.l
            @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2465b
            /* renamed from: a */
            public final void mo6990a(Object obj, C2473y c2473y) {
                ((AbstractC2183m1.AbstractC2184a) obj).onEvents(abstractC2183m12, (AbstractC2183m1.C2185b) c2473y);
            }
        });
        this.f10544j = new ArrayList();
        this.f10558x = new AbstractC2238p0.C2239a(0);
        C2412o c2412o = new C2412o(new C2498t1[abstractC2479q1Arr.length], new AbstractC2399h[abstractC2479q1Arr.length], null);
        this.f10536b = c2412o;
        this.f10543i = new AbstractC2521y1.C2523b();
        this.f10533A = -1;
        this.f10539e = abstractC2434h.mo8924b(looper, null);
        C2486s0.AbstractC2492f abstractC2492f = new C2486s0.AbstractC2492f() { // from class: c.i.a.a.o
            {
                C2482r0.this = this;
            }

            @Override // p063c.p118i.p119a.p120a.C2486s0.AbstractC2492f
            /* renamed from: a */
            public final void mo8713a(C2486s0.C2491e c2491e) {
                C2482r0.this.mo9009u0(c2491e);
            }
        };
        this.f10540f = abstractC2492f;
        this.f10560z = C1839i1.m8819k(c2412o);
        if (c1610d1 != null) {
            c1610d1.mo7056y0(abstractC2183m12, looper);
            mo8258t(c1610d1);
            abstractC4503h.mo15744g(new Handler(looper), c1610d1);
        }
        this.f10541g = new C2486s0(abstractC2479q1Arr, abstractC2410n, c2412o, abstractC2526z0, abstractC4503h, this.f10551q, this.f10552r, c1610d1, c2506v1, abstractC2520y0, j, z2, looper, abstractC2434h, abstractC2492f);
    }

    /* renamed from: N0 */
    private C1839i1 m12133N0(C1839i1 c1839i1, AbstractC2521y1 abstractC2521y1, Pair<Object, Long> pair) {
        long j;
        C1839i1 mo7595b;
        int i;
        C2427f.m11762a(abstractC2521y1.mo9122q() || pair != null);
        AbstractC2521y1 abstractC2521y12 = c1839i1.f7949b;
        C1839i1 mo7603j = c1839i1.mo7603j(abstractC2521y1);
        if (abstractC2521y1.mo9122q()) {
            AbstractC2198e0.C2199a m8820l = C1839i1.m8820l();
            C1839i1 mo7595b2 = mo7603j.mo7596c(m8820l, C1838i0.m8817c(this.f10535C), C1838i0.m8817c(this.f10535C), 0L, C2247s0.f9633a, this.f10536b, AbstractC2716q.m13328p()).mo7595b(m8820l);
            mo7595b2.f7964q = mo7595b2.f7966s;
            return mo7595b2;
        }
        Object obj = mo7603j.f7950c.f9413a;
        boolean z = !obj.equals(((Pair) C2458p0.m11962i(pair)).first);
        AbstractC2198e0.C2199a c2199a = z ? new AbstractC2198e0.C2199a(pair.first) : mo7603j.f7950c;
        long longValue = ((Long) pair.second).longValue();
        long m8817c = C1838i0.m8817c(mo8230D());
        if (!abstractC2521y12.mo9122q()) {
            m8817c -= abstractC2521y12.mo7339h(obj, this.f10543i).mo9138m();
        }
        if (z || longValue < m8817c) {
            C2427f.m11767f(!c2199a.mo8295b());
            j = longValue;
            mo7595b = mo7603j.mo7596c(c2199a, longValue, longValue, 0L, z ? C2247s0.f9633a : mo7603j.f7955h, z ? this.f10536b : mo7603j.f7956i, z ? AbstractC2716q.m13328p() : mo7603j.f7957j).mo7595b(c2199a);
        } else if (i == 0) {
            int mo7335b = abstractC2521y1.mo7335b(mo7603j.f7958k.f9413a);
            if (mo7335b != -1 && abstractC2521y1.mo9117f(mo7335b, this.f10543i).f10800c == abstractC2521y1.mo7339h(c2199a.f9413a, this.f10543i).f10800c) {
                return mo7603j;
            }
            abstractC2521y1.mo7339h(c2199a.f9413a, this.f10543i);
            long mo9125b = c2199a.mo8295b() ? this.f10543i.mo9125b(c2199a.f9414b, c2199a.f9415c) : this.f10543i.f10801d;
            C1839i1 mo7595b3 = mo7603j.mo7596c(c2199a, mo7603j.f7966s, mo7603j.f7966s, mo9125b - mo7603j.f7966s, mo7603j.f7955h, mo7603j.f7956i, mo7603j.f7957j).mo7595b(c2199a);
            mo7595b3.f7964q = mo9125b;
            return mo7595b3;
        } else {
            C2427f.m11767f(!c2199a.mo8295b());
            long max = Math.max(0L, mo7603j.f7965r - (longValue - m8817c));
            j = mo7603j.f7964q;
            if (mo7603j.f7958k.equals(mo7603j.f7950c)) {
                j = longValue + max;
            }
            mo7595b = mo7603j.mo7596c(c2199a, longValue, longValue, max, mo7603j.f7955h, mo7603j.f7956i, mo7603j.f7957j);
        }
        mo7595b.f7964q = j;
        return mo7595b;
    }

    /* renamed from: O0 */
    private long m12134O0(AbstractC2198e0.C2199a c2199a, long j) {
        long m8818d = C1838i0.m8818d(j);
        this.f10560z.f7949b.mo7339h(c2199a.f9413a, this.f10543i);
        return m8818d + this.f10543i.mo9137l();
    }

    /* renamed from: Q0 */
    private C1839i1 m12135Q0(int i, int i2) {
        boolean z = false;
        C2427f.m11762a(i >= 0 && i2 >= i && i2 <= this.f10544j.size());
        int mo8261y = mo8261y();
        AbstractC2521y1 mo8238R = mo8238R();
        int size = this.f10544j.size();
        this.f10553s++;
        m12136R0(i, i2);
        AbstractC2521y1 m12140g0 = m12140g0();
        C1839i1 m12133N0 = m12133N0(this.f10560z, m12140g0, m12143l0(mo8238R, m12140g0));
        int i3 = m12133N0.f7952e;
        if (i3 != 1 && i3 != 4 && i < i2 && i2 == size && mo8261y >= m12133N0.f7949b.mo8452p()) {
            z = true;
        }
        if (z) {
            m12133N0 = m12133N0.mo7601h(4);
        }
        this.f10541g.mo9023i0(i, i2, this.f10558x);
        return m12133N0;
    }

    /* renamed from: R0 */
    private void m12136R0(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            this.f10544j.remove(i3);
        }
        this.f10558x = this.f10558x.mo8442a(i, i2);
    }

    /* renamed from: V0 */
    private void m12137V0(List<AbstractC2198e0> list, int i, long j, boolean z) {
        int i2 = i;
        int m12142k0 = m12142k0();
        long currentPosition = getCurrentPosition();
        this.f10553s++;
        if (!this.f10544j.isEmpty()) {
            m12136R0(0, this.f10544j.size());
        }
        List<C1764g1.C1767c> m12139f0 = m12139f0(0, list);
        AbstractC2521y1 m12140g0 = m12140g0();
        if (m12140g0.mo9122q() || i2 < m12140g0.mo8452p()) {
            long j2 = j;
            if (z) {
                i2 = m12140g0.mo7334a(this.f10552r);
                j2 = -9223372036854775807L;
            } else if (i2 == -1) {
                i2 = m12142k0;
                j2 = currentPosition;
            }
            C1839i1 m12133N0 = m12133N0(this.f10560z, m12140g0, m12144m0(m12140g0, i2, j2));
            int i3 = m12133N0.f7952e;
            if (i2 != -1 && i3 != 1) {
                i3 = (m12140g0.mo9122q() || i2 >= m12140g0.mo8452p()) ? 4 : 2;
            }
            C1839i1 mo7601h = m12133N0.mo7601h(i3);
            this.f10541g.mo9010G0(m12139f0, i2, C1838i0.m8817c(j2), this.f10558x);
            m12138Z0(mo7601h, false, 4, 0, 1, false);
            return;
        }
        throw new C2514x0(m12140g0, i2, j);
    }

    /* renamed from: Z0 */
    private void m12138Z0(final C1839i1 c1839i1, boolean z, final int i, final int i2, final int i3, boolean z2) {
        final C1585a1 c1585a1;
        C1839i1 c1839i12 = this.f10560z;
        this.f10560z = c1839i1;
        Pair<Boolean, Integer> m12141i0 = m12141i0(c1839i1, c1839i12, z, i, !c1839i12.f7949b.equals(c1839i1.f7949b));
        boolean booleanValue = ((Boolean) m12141i0.first).booleanValue();
        final int intValue = ((Integer) m12141i0.second).intValue();
        if (!c1839i12.f7949b.equals(c1839i1.f7949b)) {
            this.f10542h.mo8978h(0, new C2463t.AbstractC2464a() { // from class: c.i.a.a.c
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    AbstractC2183m1.AbstractC2184a abstractC2184a = (AbstractC2183m1.AbstractC2184a) obj;
                    abstractC2184a.onTimelineChanged(c1839i1.f7949b, i2);
                }
            });
        }
        if (z) {
            this.f10542h.mo8978h(12, new C2463t.AbstractC2464a() { // from class: c.i.a.a.d
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    ((AbstractC2183m1.AbstractC2184a) obj).onPositionDiscontinuity(i);
                }
            });
        }
        if (booleanValue) {
            if (!c1839i1.f7949b.mo9122q()) {
                c1585a1 = c1839i1.f7949b.mo9121n(c1839i1.f7949b.mo7339h(c1839i1.f7950c.f9413a, this.f10543i).f10800c, this.f7769a).f10808e;
            } else {
                c1585a1 = null;
            }
            this.f10542h.mo8978h(1, new C2463t.AbstractC2464a() { // from class: c.i.a.a.r
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    ((AbstractC2183m1.AbstractC2184a) obj).onMediaItemTransition(c1585a1, intValue);
                }
            });
        }
        C2414p0 c2414p0 = c1839i12.f7953f;
        C2414p0 c2414p02 = c1839i1.f7953f;
        if (c2414p0 != c2414p02 && c2414p02 != null) {
            this.f10542h.mo8978h(11, new C2463t.AbstractC2464a() { // from class: c.i.a.a.n
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    ((AbstractC2183m1.AbstractC2184a) obj).onPlayerError(c1839i1.f7953f);
                }
            });
        }
        C2412o c2412o = c1839i12.f7956i;
        C2412o c2412o2 = c1839i1.f7956i;
        if (c2412o != c2412o2) {
            this.f10538d.mo8805d(c2412o2.f10377d);
            final C2406l c2406l = new C2406l(c1839i1.f7956i.f10376c);
            this.f10542h.mo8978h(2, new C2463t.AbstractC2464a() { // from class: c.i.a.a.m
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    AbstractC2183m1.AbstractC2184a abstractC2184a = (AbstractC2183m1.AbstractC2184a) obj;
                    abstractC2184a.onTracksChanged(c1839i1.f7955h, c2406l);
                }
            });
        }
        if (!c1839i12.f7957j.equals(c1839i1.f7957j)) {
            this.f10542h.mo8978h(3, new C2463t.AbstractC2464a() { // from class: c.i.a.a.j
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    ((AbstractC2183m1.AbstractC2184a) obj).onStaticMetadataChanged(c1839i1.f7957j);
                }
            });
        }
        if (c1839i12.f7954g != c1839i1.f7954g) {
            this.f10542h.mo8978h(4, new C2463t.AbstractC2464a() { // from class: c.i.a.a.f
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    ((AbstractC2183m1.AbstractC2184a) obj).onIsLoadingChanged(c1839i1.f7954g);
                }
            });
        }
        if (c1839i12.f7952e != c1839i1.f7952e || c1839i12.f7959l != c1839i1.f7959l) {
            this.f10542h.mo8978h(-1, new C2463t.AbstractC2464a() { // from class: c.i.a.a.p
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    ((AbstractC2183m1.AbstractC2184a) obj).onPlayerStateChanged(r0.f7959l, c1839i1.f7952e);
                }
            });
        }
        if (c1839i12.f7952e != c1839i1.f7952e) {
            this.f10542h.mo8978h(5, new C2463t.AbstractC2464a() { // from class: c.i.a.a.k
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    ((AbstractC2183m1.AbstractC2184a) obj).onPlaybackStateChanged(c1839i1.f7952e);
                }
            });
        }
        if (c1839i12.f7959l != c1839i1.f7959l) {
            this.f10542h.mo8978h(6, new C2463t.AbstractC2464a() { // from class: c.i.a.a.v
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    AbstractC2183m1.AbstractC2184a abstractC2184a = (AbstractC2183m1.AbstractC2184a) obj;
                    abstractC2184a.onPlayWhenReadyChanged(c1839i1.f7959l, i3);
                }
            });
        }
        if (c1839i12.f7960m != c1839i1.f7960m) {
            this.f10542h.mo8978h(7, new C2463t.AbstractC2464a() { // from class: c.i.a.a.s
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    ((AbstractC2183m1.AbstractC2184a) obj).mo32894x54c8497(c1839i1.f7960m);
                }
            });
        }
        if (m12146p0(c1839i12) != m12146p0(c1839i1)) {
            this.f10542h.mo8978h(8, new C2463t.AbstractC2464a() { // from class: c.i.a.a.i
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    ((AbstractC2183m1.AbstractC2184a) obj).onIsPlayingChanged(C2482r0.m12146p0(c1839i1));
                }
            });
        }
        if (!c1839i12.f7961n.equals(c1839i1.f7961n)) {
            this.f10542h.mo8978h(13, new C2463t.AbstractC2464a() { // from class: c.i.a.a.w
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    ((AbstractC2183m1.AbstractC2184a) obj).onPlaybackParametersChanged(c1839i1.f7961n);
                }
            });
        }
        if (z2) {
            this.f10542h.mo8978h(-1, C1583a.f7129a);
        }
        if (c1839i12.f7962o != c1839i1.f7962o) {
            this.f10542h.mo8978h(-1, new C2463t.AbstractC2464a() { // from class: c.i.a.a.g
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    ((AbstractC2183m1.AbstractC2184a) obj).mo32896x285eed75(c1839i1.f7962o);
                }
            });
        }
        if (c1839i12.f7963p != c1839i1.f7963p) {
            this.f10542h.mo8978h(-1, new C2463t.AbstractC2464a() { // from class: c.i.a.a.u
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    ((AbstractC2183m1.AbstractC2184a) obj).mo32895x87d9a236(c1839i1.f7963p);
                }
            });
        }
        this.f10542h.mo8976c();
    }

    /* renamed from: f0 */
    private List<C1764g1.C1767c> m12139f0(int i, List<AbstractC2198e0> list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            C1764g1.C1767c c1767c = new C1764g1.C1767c(list.get(i2), this.f10545k);
            arrayList.add(c1767c);
            this.f10544j.add(i2 + i, new C2483a(c1767c.f7789b, c1767c.f7788a.mo8544O()));
        }
        this.f10558x = this.f10558x.mo8447f(i, arrayList.size());
        return arrayList;
    }

    /* renamed from: g0 */
    private AbstractC2521y1 m12140g0() {
        return new C2379o1(this.f10544j, this.f10558x);
    }

    /* renamed from: i0 */
    private Pair<Boolean, Integer> m12141i0(C1839i1 c1839i1, C1839i1 c1839i12, boolean z, int i, boolean z2) {
        AbstractC2521y1 abstractC2521y1 = c1839i12.f7949b;
        AbstractC2521y1 abstractC2521y12 = c1839i1.f7949b;
        if (!abstractC2521y12.mo9122q() || !abstractC2521y1.mo9122q()) {
            int i2 = 3;
            if (abstractC2521y12.mo9122q() != abstractC2521y1.mo9122q()) {
                return new Pair<>(Boolean.TRUE, 3);
            }
            Object obj = abstractC2521y1.mo9121n(abstractC2521y1.mo7339h(c1839i12.f7950c.f9413a, this.f10543i).f10800c, this.f7769a).f10806c;
            Object obj2 = abstractC2521y12.mo9121n(abstractC2521y12.mo7339h(c1839i1.f7950c.f9413a, this.f10543i).f10800c, this.f7769a).f10806c;
            int i3 = this.f7769a.f10818o;
            if (obj.equals(obj2)) {
                return (z && i == 0 && abstractC2521y12.mo7335b(c1839i1.f7950c.f9413a) == i3) ? new Pair<>(Boolean.TRUE, 0) : new Pair<>(Boolean.FALSE, -1);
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
    private int m12142k0() {
        if (this.f10560z.f7949b.mo9122q()) {
            return this.f10533A;
        }
        C1839i1 c1839i1 = this.f10560z;
        return c1839i1.f7949b.mo7339h(c1839i1.f7950c.f9413a, this.f10543i).f10800c;
    }

    /* renamed from: l0 */
    private Pair<Object, Long> m12143l0(AbstractC2521y1 abstractC2521y1, AbstractC2521y1 abstractC2521y12) {
        long mo8230D = mo8230D();
        int i = -1;
        if (abstractC2521y1.mo9122q() || abstractC2521y12.mo9122q()) {
            boolean z = !abstractC2521y1.mo9122q() && abstractC2521y12.mo9122q();
            if (!z) {
                i = m12142k0();
            }
            if (z) {
                mo8230D = -9223372036854775807L;
            }
            return m12144m0(abstractC2521y12, i, mo8230D);
        }
        Pair<Object, Long> mo9119j = abstractC2521y1.mo9119j(this.f7769a, this.f10543i, mo8261y(), C1838i0.m8817c(mo8230D));
        Object obj = ((Pair) C2458p0.m11962i(mo9119j)).first;
        if (abstractC2521y12.mo7335b(obj) != -1) {
            return mo9119j;
        }
        Object m12294t0 = C2486s0.m12294t0(this.f7769a, this.f10543i, this.f10551q, this.f10552r, obj, abstractC2521y1, abstractC2521y12);
        if (m12294t0 == null) {
            return m12144m0(abstractC2521y12, -1, -9223372036854775807L);
        }
        abstractC2521y12.mo7339h(m12294t0, this.f10543i);
        int i2 = this.f10543i.f10800c;
        return m12144m0(abstractC2521y12, i2, abstractC2521y12.mo9121n(i2, this.f7769a).mo9143b());
    }

    /* renamed from: m0 */
    private Pair<Object, Long> m12144m0(AbstractC2521y1 abstractC2521y1, int i, long j) {
        if (abstractC2521y1.mo9122q()) {
            this.f10533A = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.f10535C = j;
            this.f10534B = 0;
            return null;
        }
        if (i == -1 || i >= abstractC2521y1.mo8452p()) {
            i = abstractC2521y1.mo7334a(this.f10552r);
            j = abstractC2521y1.mo9121n(i, this.f7769a).mo9143b();
        }
        return abstractC2521y1.mo9119j(this.f7769a, this.f10543i, i, C1838i0.m8817c(j));
    }

    /* renamed from: o0 */
    public void mo9008s0(C2486s0.C2491e c2491e) {
        int i = this.f10553s - c2491e.f10620c;
        this.f10553s = i;
        boolean z = true;
        if (c2491e.f10621d) {
            this.f10554t = true;
            this.f10555u = c2491e.f10622e;
        }
        if (c2491e.f10623f) {
            this.f10556v = c2491e.f10624g;
        }
        if (i == 0) {
            AbstractC2521y1 abstractC2521y1 = c2491e.f10619b.f7949b;
            if (!this.f10560z.f7949b.mo9122q() && abstractC2521y1.mo9122q()) {
                this.f10533A = -1;
                this.f10535C = 0L;
                this.f10534B = 0;
            }
            if (!abstractC2521y1.mo9122q()) {
                List<AbstractC2521y1> mo8723E = ((C2379o1) abstractC2521y1).mo8723E();
                if (mo8723E.size() != this.f10544j.size()) {
                    z = false;
                }
                C2427f.m11767f(z);
                for (int i2 = 0; i2 < mo8723E.size(); i2++) {
                    this.f10544j.get(i2).f10562b = mo8723E.get(i2);
                }
            }
            boolean z2 = this.f10554t;
            this.f10554t = false;
            m12138Z0(c2491e.f10619b, z2, this.f10555u, 1, this.f10556v, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p0 */
    public static boolean m12146p0(C1839i1 c1839i1) {
        return c1839i1.f7952e == 3 && c1839i1.f7959l && c1839i1.f7960m == 0;
    }

    /* renamed from: t0 */
    public /* synthetic */ void mo9009u0(final C2486s0.C2491e c2491e) {
        this.f10539e.mo8936b(new Runnable() { // from class: c.i.a.a.t
            {
                C2482r0.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C2482r0.this.mo9008s0(c2491e);
            }
        });
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: A */
    public C2414p0 mo8227A() {
        return this.f10560z.f7953f;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: B */
    public void mo8228B(boolean z) {
        mo9002W0(z, 0, 1);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: C */
    public AbstractC2183m1.AbstractC2187d mo8229C() {
        return null;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: D */
    public long mo8230D() {
        if (mo8248f()) {
            C1839i1 c1839i1 = this.f10560z;
            c1839i1.f7949b.mo7339h(c1839i1.f7950c.f9413a, this.f10543i);
            C1839i1 c1839i12 = this.f10560z;
            return c1839i12.f7951d == -9223372036854775807L ? c1839i12.f7949b.mo9121n(mo8261y(), this.f7769a).mo9143b() : this.f10543i.mo9137l() + C1838i0.m8818d(this.f10560z.f7951d);
        }
        return getCurrentPosition();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: F */
    public long mo8231F() {
        if (mo8248f()) {
            C1839i1 c1839i1 = this.f10560z;
            return c1839i1.f7958k.equals(c1839i1.f7950c) ? C1838i0.m8818d(this.f10560z.f7964q) : getDuration();
        }
        return mo8241U();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: G */
    public int mo8232G() {
        return this.f10560z.f7952e;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: J */
    public int mo8233J() {
        if (mo8248f()) {
            return this.f10560z.f7950c.f9414b;
        }
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: K */
    public void mo8234K(final int i) {
        if (this.f10551q != i) {
            this.f10551q = i;
            this.f10541g.mo9014N0(i);
            this.f10542h.mo8981k(9, new C2463t.AbstractC2464a() { // from class: c.i.a.a.e
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    ((AbstractC2183m1.AbstractC2184a) obj).onRepeatModeChanged(i);
                }
            });
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: O */
    public int mo8235O() {
        return this.f10560z.f7960m;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: P */
    public C2247s0 mo8236P() {
        return this.f10560z.f7955h;
    }

    /* renamed from: P0 */
    public void mo8998P0() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = C2458p0.f10470e;
        String m12342b = C2497t0.m12342b();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 36 + String.valueOf(str).length() + String.valueOf(m12342b).length());
        sb.append("Release ");
        sb.append(hexString);
        sb.append(" [");
        sb.append("ExoPlayerLib/2.13.2");
        sb.append("] [");
        sb.append(str);
        sb.append("] [");
        sb.append(m12342b);
        sb.append("]");
        C2467u.m12052f("ExoPlayerImpl", sb.toString());
        if (!this.f10541g.mo9021f0()) {
            this.f10542h.mo8981k(11, C2477q.f10530a);
        }
        this.f10542h.mo8979i();
        this.f10539e.mo8944j(null);
        C1610d1 c1610d1 = this.f10547m;
        if (c1610d1 != null) {
            this.f10549o.mo15742d(c1610d1);
        }
        C1839i1 mo7601h = this.f10560z.mo7601h(1);
        this.f10560z = mo7601h;
        C1839i1 mo7595b = mo7601h.mo7595b(mo7601h.f7950c);
        this.f10560z = mo7595b;
        mo7595b.f7964q = mo7595b.f7966s;
        this.f10560z.f7965r = 0L;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: Q */
    public int mo8237Q() {
        return this.f10551q;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: R */
    public AbstractC2521y1 mo8238R() {
        return this.f10560z.f7949b;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: S */
    public Looper mo8239S() {
        return this.f10548n;
    }

    /* renamed from: S0 */
    public void mo8999S0(AbstractC2198e0 abstractC2198e0) {
        mo9000T0(Collections.singletonList(abstractC2198e0));
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: T */
    public boolean mo8240T() {
        return this.f10552r;
    }

    /* renamed from: T0 */
    public void mo9000T0(List<AbstractC2198e0> list) {
        mo9001U0(list, true);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: U */
    public long mo8241U() {
        if (this.f10560z.f7949b.mo9122q()) {
            return this.f10535C;
        }
        C1839i1 c1839i1 = this.f10560z;
        if (c1839i1.f7958k.f9416d != c1839i1.f7950c.f9416d) {
            return c1839i1.f7949b.mo9121n(mo8261y(), this.f7769a).mo9145d();
        }
        long j = c1839i1.f7964q;
        if (this.f10560z.f7958k.mo8295b()) {
            C1839i1 c1839i12 = this.f10560z;
            AbstractC2521y1.C2523b mo7339h = c1839i12.f7949b.mo7339h(c1839i12.f7958k.f9413a, this.f10543i);
            long mo9130f = mo7339h.mo9130f(this.f10560z.f7958k.f9414b);
            j = mo9130f == Long.MIN_VALUE ? mo7339h.f10801d : mo9130f;
        }
        return m12134O0(this.f10560z.f7958k, j);
    }

    /* renamed from: U0 */
    public void mo9001U0(List<AbstractC2198e0> list, boolean z) {
        m12137V0(list, -1, -9223372036854775807L, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: W */
    public C2406l mo8242W() {
        return new C2406l(this.f10560z.f7956i.f10376c);
    }

    /* renamed from: W0 */
    public void mo9002W0(boolean z, int i, int i2) {
        C1839i1 c1839i1 = this.f10560z;
        if (c1839i1.f7959l == z && c1839i1.f7960m == i) {
            return;
        }
        this.f10553s++;
        C1839i1 mo7598e = c1839i1.mo7598e(z, i);
        this.f10541g.mo9011J0(z, i);
        m12138Z0(mo7598e, false, 4, 0, i2, false);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: X */
    public int mo8243X(int i) {
        return this.f10537c[i].getTrackType();
    }

    /* renamed from: X0 */
    public void mo9003X0(C2506v1 c2506v1) {
        if (c2506v1 == null) {
            c2506v1 = C2506v1.f10711e;
        }
        if (!this.f10557w.equals(c2506v1)) {
            this.f10557w = c2506v1;
            this.f10541g.mo9016P0(c2506v1);
        }
    }

    /* renamed from: Y0 */
    public void mo9004Y0(boolean z, C2414p0 c2414p0) {
        C1839i1 mo7595b;
        if (z) {
            mo7595b = m12135Q0(0, this.f10544j.size()).mo7599f(null);
        } else {
            C1839i1 c1839i1 = this.f10560z;
            mo7595b = c1839i1.mo7595b(c1839i1.f7950c);
            mo7595b.f7964q = mo7595b.f7966s;
            mo7595b.f7965r = 0L;
        }
        C1839i1 mo7601h = mo7595b.mo7601h(1);
        if (c2414p0 != null) {
            mo7601h = mo7601h.mo7599f(c2414p0);
        }
        this.f10553s++;
        this.f10541g.mo9019c1();
        m12138Z0(mo7601h, false, 4, 0, 1, false);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: Z */
    public AbstractC2183m1.AbstractC2186c mo8244Z() {
        return null;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: c */
    public C2048j1 mo8245c() {
        return this.f10560z.f7961n;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: d */
    public void mo8246d(C2048j1 c2048j1) {
        if (c2048j1 == null) {
            c2048j1 = C2048j1.f9030a;
        }
        if (this.f10560z.f7961n.equals(c2048j1)) {
            return;
        }
        C1839i1 mo7600g = this.f10560z.mo7600g(c2048j1);
        this.f10553s++;
        this.f10541g.mo9012L0(c2048j1);
        m12138Z0(mo7600g, false, 4, 0, 1, false);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: e */
    public void mo8247e() {
        C1839i1 c1839i1 = this.f10560z;
        if (c1839i1.f7952e != 1) {
            return;
        }
        C1839i1 mo7599f = c1839i1.mo7599f(null);
        C1839i1 mo7601h = mo7599f.mo7601h(mo7599f.f7949b.mo9122q() ? 4 : 2);
        this.f10553s++;
        this.f10541g.mo9020d0();
        m12138Z0(mo7601h, false, 4, 1, 1, false);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: f */
    public boolean mo8248f() {
        return this.f10560z.f7950c.mo8295b();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: g */
    public long mo8249g() {
        return C1838i0.m8818d(this.f10560z.f7965r);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    public long getCurrentPosition() {
        if (this.f10560z.f7949b.mo9122q()) {
            return this.f10535C;
        }
        if (this.f10560z.f7950c.mo8295b()) {
            return C1838i0.m8818d(this.f10560z.f7966s);
        }
        C1839i1 c1839i1 = this.f10560z;
        return m12134O0(c1839i1.f7950c, c1839i1.f7966s);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    public long getDuration() {
        if (mo8248f()) {
            C1839i1 c1839i1 = this.f10560z;
            AbstractC2198e0.C2199a c2199a = c1839i1.f7950c;
            c1839i1.f7949b.mo7339h(c2199a.f9413a, this.f10543i);
            return C1838i0.m8818d(this.f10543i.mo9125b(c2199a.f9414b, c2199a.f9415c));
        }
        return mo7431b0();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: h */
    public void mo8252h(int i, long j) {
        AbstractC2521y1 abstractC2521y1 = this.f10560z.f7949b;
        if (i < 0 || (!abstractC2521y1.mo9122q() && i >= abstractC2521y1.mo8452p())) {
            throw new C2514x0(abstractC2521y1, i, j);
        }
        int i2 = 1;
        this.f10553s++;
        if (mo8248f()) {
            C2467u.m12054h("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            C2486s0.C2491e c2491e = new C2486s0.C2491e(this.f10560z);
            c2491e.mo9029b(1);
            this.f10540f.mo8713a(c2491e);
            return;
        }
        if (mo8232G() != 1) {
            i2 = 2;
        }
        C1839i1 m12133N0 = m12133N0(this.f10560z.mo7601h(i2), abstractC2521y1, m12144m0(abstractC2521y1, i, j));
        this.f10541g.mo9024v0(abstractC2521y1, i, C1838i0.m8817c(j));
        m12138Z0(m12133N0, true, 1, 0, 1, true);
    }

    /* renamed from: h0 */
    public C2291n1 mo9005h0(C2291n1.AbstractC2293b abstractC2293b) {
        return new C2291n1(this.f10541g, abstractC2293b, this.f10560z.f7949b, mo8261y(), this.f10550p, this.f10541g.mo9025x());
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: j */
    public boolean mo8253j() {
        return this.f10560z.f7959l;
    }

    /* renamed from: j0 */
    public boolean mo9006j0() {
        return this.f10560z.f7963p;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: l */
    public void mo8254l(final boolean z) {
        if (this.f10552r != z) {
            this.f10552r = z;
            this.f10541g.mo9017R0(z);
            this.f10542h.mo8981k(10, new C2463t.AbstractC2464a() { // from class: c.i.a.a.h
                @Override // p063c.p118i.p119a.p120a.p165p2.C2463t.AbstractC2464a
                /* renamed from: a */
                public final void mo6960a(Object obj) {
                    ((AbstractC2183m1.AbstractC2184a) obj).onShuffleModeEnabledChanged(z);
                }
            });
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: m */
    public void mo8255m(boolean z) {
        mo9004Y0(z, null);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2478q0
    /* renamed from: n */
    public AbstractC2410n mo8995n() {
        return this.f10538d;
    }

    /* renamed from: n0 */
    public int mo9007n0() {
        return this.f10537c.length;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: o */
    public List<C2092a> mo8256o() {
        return this.f10560z.f7957j;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: q */
    public int mo8257q() {
        if (this.f10560z.f7949b.mo9122q()) {
            return this.f10534B;
        }
        C1839i1 c1839i1 = this.f10560z;
        return c1839i1.f7949b.mo7335b(c1839i1.f7950c.f9413a);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: t */
    public void mo8258t(AbstractC2183m1.AbstractC2184a abstractC2184a) {
        this.f10542h.mo8974a(abstractC2184a);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: u */
    public int mo8259u() {
        if (mo8248f()) {
            return this.f10560z.f7950c.f9415c;
        }
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: x */
    public void mo8260x(AbstractC2183m1.AbstractC2184a abstractC2184a) {
        this.f10542h.mo8980j(abstractC2184a);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: y */
    public int mo8261y() {
        int m12142k0 = m12142k0();
        if (m12142k0 == -1) {
            return 0;
        }
        return m12142k0;
    }
}
