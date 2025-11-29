package p063c.p120j.p121a.p122a;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import com.google.android.exoplayer2.upstream.AbstractC4598h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.AbstractC2225m1;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.C1806g1;
import p063c.p120j.p121a.p122a.C2333n1;
import p063c.p120j.p121a.p122a.C2528s0;
import p063c.p120j.p121a.p122a.p123b2.C1652d1;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2250h0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2441h;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2452n;
import p063c.p120j.p121a.p122a.p166o2.C2448l;
import p063c.p120j.p121a.p122a.p166o2.C2454o;
import p063c.p120j.p121a.p122a.p167p2.AbstractC2476h;
import p063c.p120j.p121a.p122a.p167p2.AbstractC2503r;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2505t;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p121a.p122a.p167p2.C2515y;
import p063c.p120j.p184b.p186b.AbstractC2758q;

/* renamed from: c.j.a.a.r0 */
/* loaded from: classes.dex */
public final class C2524r0 extends AbstractC1805g0 implements AbstractC2520q0 {

    /* renamed from: A */
    private int f10567A;

    /* renamed from: B */
    private int f10568B;

    /* renamed from: C */
    private long f10569C;

    /* renamed from: b */
    final C2454o f10570b;

    /* renamed from: c */
    private final AbstractC2521q1[] f10571c;

    /* renamed from: d */
    private final AbstractC2452n f10572d;

    /* renamed from: e */
    private final AbstractC2503r f10573e;

    /* renamed from: f */
    private final C2528s0.AbstractC2534f f10574f;

    /* renamed from: g */
    private final C2528s0 f10575g;

    /* renamed from: h */
    private final C2505t<AbstractC2225m1.AbstractC2226a, AbstractC2225m1.C2227b> f10576h;

    /* renamed from: i */
    private final AbstractC2563y1.C2565b f10577i;

    /* renamed from: j */
    private final List<C2525a> f10578j;

    /* renamed from: k */
    private final boolean f10579k;

    /* renamed from: l */
    private final AbstractC2250h0 f10580l;

    /* renamed from: m */
    private final C1652d1 f10581m;

    /* renamed from: n */
    private final Looper f10582n;

    /* renamed from: o */
    private final AbstractC4598h f10583o;

    /* renamed from: p */
    private final AbstractC2476h f10584p;

    /* renamed from: q */
    private int f10585q;

    /* renamed from: r */
    private boolean f10586r;

    /* renamed from: s */
    private int f10587s;

    /* renamed from: t */
    private boolean f10588t;

    /* renamed from: u */
    private int f10589u;

    /* renamed from: v */
    private int f10590v;

    /* renamed from: w */
    private C2548v1 f10591w;

    /* renamed from: x */
    private AbstractC2280p0 f10592x;

    /* renamed from: y */
    private boolean f10593y;

    /* renamed from: z */
    private C1881i1 f10594z;

    /* renamed from: c.j.a.a.r0$a */
    /* loaded from: classes.dex */
    public static final class C2525a implements AbstractC1801f1 {

        /* renamed from: a */
        private final Object f10595a;

        /* renamed from: b */
        private AbstractC2563y1 f10596b;

        public C2525a(Object obj, AbstractC2563y1 abstractC2563y1) {
            this.f10595a = obj;
            this.f10596b = abstractC2563y1;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC1801f1
        /* renamed from: a */
        public Object mo18198a() {
            return this.f10595a;
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC1801f1
        /* renamed from: b */
        public AbstractC2563y1 mo18197b() {
            return this.f10596b;
        }
    }

    @SuppressLint({"HandlerLeak"})
    public C2524r0(AbstractC2521q1[] abstractC2521q1Arr, AbstractC2452n abstractC2452n, AbstractC2250h0 abstractC2250h0, AbstractC2568z0 abstractC2568z0, AbstractC4598h abstractC4598h, C1652d1 c1652d1, boolean z, C2548v1 c2548v1, AbstractC2562y0 abstractC2562y0, long j, boolean z2, AbstractC2476h abstractC2476h, Looper looper, AbstractC2225m1 abstractC2225m1) {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = C2500p0.f10504e;
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 30 + String.valueOf(str).length());
        sb.append("Init ");
        sb.append(hexString);
        sb.append(" [");
        sb.append("ExoPlayerLib/2.13.2");
        sb.append("] [");
        sb.append(str);
        sb.append("]");
        C2509u.m18305f("ExoPlayerImpl", sb.toString());
        C2469f.m18566f(abstractC2521q1Arr.length > 0);
        this.f10571c = (AbstractC2521q1[]) C2469f.m18567e(abstractC2521q1Arr);
        this.f10572d = (AbstractC2452n) C2469f.m18567e(abstractC2452n);
        this.f10580l = abstractC2250h0;
        this.f10583o = abstractC4598h;
        this.f10581m = c1652d1;
        this.f10579k = z;
        this.f10591w = c2548v1;
        this.f10593y = z2;
        this.f10582n = looper;
        this.f10584p = abstractC2476h;
        this.f10585q = 0;
        final AbstractC2225m1 abstractC2225m12 = abstractC2225m1 != null ? abstractC2225m1 : this;
        this.f10576h = new C2505t<>(looper, abstractC2476h, C1637b0.f7233a, new C2505t.AbstractC2507b() { // from class: c.j.a.a.l
            @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2507b
            /* renamed from: a */
            public final void mo18314a(Object obj, C2515y c2515y) {
                ((AbstractC2225m1.AbstractC2226a) obj).onEvents(abstractC2225m12, (AbstractC2225m1.C2227b) c2515y);
            }
        });
        this.f10578j = new ArrayList();
        this.f10592x = new AbstractC2280p0.C2281a(0);
        C2454o c2454o = new C2454o(new C2540t1[abstractC2521q1Arr.length], new AbstractC2441h[abstractC2521q1Arr.length], null);
        this.f10570b = c2454o;
        this.f10577i = new AbstractC2563y1.C2565b();
        this.f10567A = -1;
        this.f10573e = abstractC2476h.mo18517b(looper, null);
        C2528s0.AbstractC2534f abstractC2534f = new C2528s0.AbstractC2534f() { // from class: c.j.a.a.o
            {
                C2524r0.this = this;
            }

            @Override // p063c.p120j.p121a.p122a.C2528s0.AbstractC2534f
            /* renamed from: a */
            public final void mo18063a(C2528s0.C2533e c2533e) {
                C2524r0.this.m18204u0(c2533e);
            }
        };
        this.f10574f = abstractC2534f;
        this.f10594z = C1881i1.m20594k(c2454o);
        if (c1652d1 != null) {
            c1652d1.m21275y0(abstractC2225m12, looper);
            mo17899t(c1652d1);
            abstractC4598h.mo11903g(new Handler(looper), c1652d1);
        }
        this.f10575g = new C2528s0(abstractC2521q1Arr, abstractC2452n, c2454o, abstractC2568z0, abstractC4598h, this.f10585q, this.f10586r, c1652d1, c2548v1, abstractC2562y0, j, z2, looper, abstractC2476h, abstractC2534f);
    }

    /* renamed from: N0 */
    private C1881i1 m18232N0(C1881i1 c1881i1, AbstractC2563y1 abstractC2563y1, Pair<Object, Long> pair) {
        long j;
        C1881i1 m20603b;
        int i;
        C2469f.m18571a(abstractC2563y1.m17829q() || pair != null);
        AbstractC2563y1 abstractC2563y12 = c1881i1.f7983b;
        C1881i1 m20595j = c1881i1.m20595j(abstractC2563y1);
        if (abstractC2563y1.m17829q()) {
            AbstractC2240e0.C2241a m20593l = C1881i1.m20593l();
            C1881i1 m20603b2 = m20595j.m20602c(m20593l, C1880i0.m20606c(this.f10569C), C1880i0.m20606c(this.f10569C), 0L, C2289s0.f9667a, this.f10570b, AbstractC2758q.m17206p()).m20603b(m20593l);
            m20603b2.f7998q = m20603b2.f8000s;
            return m20603b2;
        }
        Object obj = m20595j.f7984c.f9447a;
        boolean z = !obj.equals(((Pair) C2500p0.m18394i(pair)).first);
        AbstractC2240e0.C2241a c2241a = z ? new AbstractC2240e0.C2241a(pair.first) : m20595j.f7984c;
        long longValue = ((Long) pair.second).longValue();
        long m20606c = C1880i0.m20606c(mo17978D());
        if (!abstractC2563y12.m17829q()) {
            m20606c -= abstractC2563y12.mo17834h(obj, this.f10577i).m17815m();
        }
        if (z || longValue < m20606c) {
            C2469f.m18566f(!c2241a.m19484b());
            j = longValue;
            m20603b = m20595j.m20602c(c2241a, longValue, longValue, 0L, z ? C2289s0.f9667a : m20595j.f7989h, z ? this.f10570b : m20595j.f7990i, z ? AbstractC2758q.m17206p() : m20595j.f7991j).m20603b(c2241a);
        } else if (i == 0) {
            int mo13136b = abstractC2563y1.mo13136b(m20595j.f7992k.f9447a);
            if (mo13136b != -1 && abstractC2563y1.m17835f(mo13136b, this.f10577i).f10834c == abstractC2563y1.mo17834h(c2241a.f9447a, this.f10577i).f10834c) {
                return m20595j;
            }
            abstractC2563y1.mo17834h(c2241a.f9447a, this.f10577i);
            long m17826b = c2241a.m19484b() ? this.f10577i.m17826b(c2241a.f9448b, c2241a.f9449c) : this.f10577i.f10835d;
            C1881i1 m20603b3 = m20595j.m20602c(c2241a, m20595j.f8000s, m20595j.f8000s, m17826b - m20595j.f8000s, m20595j.f7989h, m20595j.f7990i, m20595j.f7991j).m20603b(c2241a);
            m20603b3.f7998q = m17826b;
            return m20603b3;
        } else {
            C2469f.m18566f(!c2241a.m19484b());
            long max = Math.max(0L, m20595j.f7999r - (longValue - m20606c));
            j = m20595j.f7998q;
            if (m20595j.f7992k.equals(m20595j.f7984c)) {
                j = longValue + max;
            }
            m20603b = m20595j.m20602c(c2241a, longValue, longValue, max, m20595j.f7989h, m20595j.f7990i, m20595j.f7991j);
        }
        m20603b.f7998q = j;
        return m20603b;
    }

    /* renamed from: O0 */
    private long m18231O0(AbstractC2240e0.C2241a c2241a, long j) {
        long m20605d = C1880i0.m20605d(j);
        this.f10594z.f7983b.mo17834h(c2241a.f9447a, this.f10577i);
        return m20605d + this.f10577i.m17816l();
    }

    /* renamed from: Q0 */
    private C1881i1 m18229Q0(int i, int i2) {
        boolean z = false;
        C2469f.m18571a(i >= 0 && i2 >= i && i2 <= this.f10578j.size());
        int mo17889y = mo17889y();
        AbstractC2563y1 mo17952R = mo17952R();
        int size = this.f10578j.size();
        this.f10587s++;
        m18228R0(i, i2);
        AbstractC2563y1 m18218g0 = m18218g0();
        C1881i1 m18232N0 = m18232N0(this.f10594z, m18218g0, m18213l0(mo17952R, m18218g0));
        int i3 = m18232N0.f7986e;
        if (i3 != 1 && i3 != 4 && i < i2 && i2 == size && mo17889y >= m18232N0.f7983b.mo13131p()) {
            z = true;
        }
        if (z) {
            m18232N0 = m18232N0.m20597h(4);
        }
        this.f10575g.m18114i0(i, i2, this.f10592x);
        return m18232N0;
    }

    /* renamed from: R0 */
    private void m18228R0(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            this.f10578j.remove(i3);
        }
        this.f10592x = this.f10592x.mo19281a(i, i2);
    }

    /* renamed from: V0 */
    private void m18224V0(List<AbstractC2240e0> list, int i, long j, boolean z) {
        int i2 = i;
        int m18214k0 = m18214k0();
        long currentPosition = getCurrentPosition();
        this.f10587s++;
        if (!this.f10578j.isEmpty()) {
            m18228R0(0, this.f10578j.size());
        }
        List<C1806g1.C1809c> m18219f0 = m18219f0(0, list);
        AbstractC2563y1 m18218g0 = m18218g0();
        if (m18218g0.m17829q() || i2 < m18218g0.mo13131p()) {
            long j2 = j;
            if (z) {
                i2 = m18218g0.mo17839a(this.f10586r);
                j2 = -9223372036854775807L;
            } else if (i2 == -1) {
                i2 = m18214k0;
                j2 = currentPosition;
            }
            C1881i1 m18232N0 = m18232N0(this.f10594z, m18218g0, m18212m0(m18218g0, i2, j2));
            int i3 = m18232N0.f7986e;
            if (i2 != -1 && i3 != 1) {
                i3 = (m18218g0.m17829q() || i2 >= m18218g0.mo13131p()) ? 4 : 2;
            }
            C1881i1 m20597h = m18232N0.m20597h(i3);
            this.f10575g.m18177G0(m18219f0, i2, C1880i0.m20606c(j2), this.f10592x);
            m18220Z0(m20597h, false, 4, 0, 1, false);
            return;
        }
        throw new C2556x0(m18218g0, i2, j);
    }

    /* renamed from: Z0 */
    private void m18220Z0(final C1881i1 c1881i1, boolean z, final int i, final int i2, final int i3, boolean z2) {
        final C1627a1 c1627a1;
        C1881i1 c1881i12 = this.f10594z;
        this.f10594z = c1881i1;
        Pair<Boolean, Integer> m18216i0 = m18216i0(c1881i1, c1881i12, z, i, !c1881i12.f7983b.equals(c1881i1.f7983b));
        boolean booleanValue = ((Boolean) m18216i0.first).booleanValue();
        final int intValue = ((Integer) m18216i0.second).intValue();
        if (!c1881i12.f7983b.equals(c1881i1.f7983b)) {
            this.f10576h.m18318h(0, new C2505t.AbstractC2506a() { // from class: c.j.a.a.c
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    AbstractC2225m1.AbstractC2226a abstractC2226a = (AbstractC2225m1.AbstractC2226a) obj;
                    abstractC2226a.onTimelineChanged(c1881i1.f7983b, i2);
                }
            });
        }
        if (z) {
            this.f10576h.m18318h(12, new C2505t.AbstractC2506a() { // from class: c.j.a.a.d
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    ((AbstractC2225m1.AbstractC2226a) obj).onPositionDiscontinuity(i);
                }
            });
        }
        if (booleanValue) {
            if (!c1881i1.f7983b.m17829q()) {
                c1627a1 = c1881i1.f7983b.m17830n(c1881i1.f7983b.mo17834h(c1881i1.f7984c.f9447a, this.f10577i).f10834c, this.f7803a).f10842e;
            } else {
                c1627a1 = null;
            }
            this.f10576h.m18318h(1, new C2505t.AbstractC2506a() { // from class: c.j.a.a.r
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    ((AbstractC2225m1.AbstractC2226a) obj).onMediaItemTransition(c1627a1, intValue);
                }
            });
        }
        C2456p0 c2456p0 = c1881i12.f7987f;
        C2456p0 c2456p02 = c1881i1.f7987f;
        if (c2456p0 != c2456p02 && c2456p02 != null) {
            this.f10576h.m18318h(11, new C2505t.AbstractC2506a() { // from class: c.j.a.a.n
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    ((AbstractC2225m1.AbstractC2226a) obj).onPlayerError(c1881i1.f7987f);
                }
            });
        }
        C2454o c2454o = c1881i12.f7990i;
        C2454o c2454o2 = c1881i1.f7990i;
        if (c2454o != c2454o2) {
            this.f10572d.mo18662d(c2454o2.f10411d);
            final C2448l c2448l = new C2448l(c1881i1.f7990i.f10410c);
            this.f10576h.m18318h(2, new C2505t.AbstractC2506a() { // from class: c.j.a.a.m
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    AbstractC2225m1.AbstractC2226a abstractC2226a = (AbstractC2225m1.AbstractC2226a) obj;
                    abstractC2226a.onTracksChanged(c1881i1.f7989h, c2448l);
                }
            });
        }
        if (!c1881i12.f7991j.equals(c1881i1.f7991j)) {
            this.f10576h.m18318h(3, new C2505t.AbstractC2506a() { // from class: c.j.a.a.j
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    ((AbstractC2225m1.AbstractC2226a) obj).onStaticMetadataChanged(c1881i1.f7991j);
                }
            });
        }
        if (c1881i12.f7988g != c1881i1.f7988g) {
            this.f10576h.m18318h(4, new C2505t.AbstractC2506a() { // from class: c.j.a.a.f
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    ((AbstractC2225m1.AbstractC2226a) obj).onIsLoadingChanged(c1881i1.f7988g);
                }
            });
        }
        if (c1881i12.f7986e != c1881i1.f7986e || c1881i12.f7993l != c1881i1.f7993l) {
            this.f10576h.m18318h(-1, new C2505t.AbstractC2506a() { // from class: c.j.a.a.p
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    ((AbstractC2225m1.AbstractC2226a) obj).onPlayerStateChanged(r0.f7993l, c1881i1.f7986e);
                }
            });
        }
        if (c1881i12.f7986e != c1881i1.f7986e) {
            this.f10576h.m18318h(5, new C2505t.AbstractC2506a() { // from class: c.j.a.a.k
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    ((AbstractC2225m1.AbstractC2226a) obj).onPlaybackStateChanged(c1881i1.f7986e);
                }
            });
        }
        if (c1881i12.f7993l != c1881i1.f7993l) {
            this.f10576h.m18318h(6, new C2505t.AbstractC2506a() { // from class: c.j.a.a.v
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    AbstractC2225m1.AbstractC2226a abstractC2226a = (AbstractC2225m1.AbstractC2226a) obj;
                    abstractC2226a.onPlayWhenReadyChanged(c1881i1.f7993l, i3);
                }
            });
        }
        if (c1881i12.f7994m != c1881i1.f7994m) {
            this.f10576h.m18318h(7, new C2505t.AbstractC2506a() { // from class: c.j.a.a.s
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    ((AbstractC2225m1.AbstractC2226a) obj).mo10x54c8497(c1881i1.f7994m);
                }
            });
        }
        if (m18209p0(c1881i12) != m18209p0(c1881i1)) {
            this.f10576h.m18318h(8, new C2505t.AbstractC2506a() { // from class: c.j.a.a.i
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    ((AbstractC2225m1.AbstractC2226a) obj).onIsPlayingChanged(C2524r0.m18209p0(c1881i1));
                }
            });
        }
        if (!c1881i12.f7995n.equals(c1881i1.f7995n)) {
            this.f10576h.m18318h(13, new C2505t.AbstractC2506a() { // from class: c.j.a.a.w
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    ((AbstractC2225m1.AbstractC2226a) obj).onPlaybackParametersChanged(c1881i1.f7995n);
                }
            });
        }
        if (z2) {
            this.f10576h.m18318h(-1, C1625a.f7163a);
        }
        if (c1881i12.f7996o != c1881i1.f7996o) {
            this.f10576h.m18318h(-1, new C2505t.AbstractC2506a() { // from class: c.j.a.a.g
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    ((AbstractC2225m1.AbstractC2226a) obj).mo12x285eed75(c1881i1.f7996o);
                }
            });
        }
        if (c1881i12.f7997p != c1881i1.f7997p) {
            this.f10576h.m18318h(-1, new C2505t.AbstractC2506a() { // from class: c.j.a.a.u
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    ((AbstractC2225m1.AbstractC2226a) obj).mo11x87d9a236(c1881i1.f7997p);
                }
            });
        }
        this.f10576h.m18323c();
    }

    /* renamed from: f0 */
    private List<C1806g1.C1809c> m18219f0(int i, List<AbstractC2240e0> list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            C1806g1.C1809c c1809c = new C1806g1.C1809c(list.get(i2), this.f10579k);
            arrayList.add(c1809c);
            this.f10578j.add(i2 + i, new C2525a(c1809c.f7823b, c1809c.f7822a.m19181O()));
        }
        this.f10592x = this.f10592x.mo19276f(i, arrayList.size());
        return arrayList;
    }

    /* renamed from: g0 */
    private AbstractC2563y1 m18218g0() {
        return new C2421o1(this.f10578j, this.f10592x);
    }

    /* renamed from: i0 */
    private Pair<Boolean, Integer> m18216i0(C1881i1 c1881i1, C1881i1 c1881i12, boolean z, int i, boolean z2) {
        AbstractC2563y1 abstractC2563y1 = c1881i12.f7983b;
        AbstractC2563y1 abstractC2563y12 = c1881i1.f7983b;
        if (!abstractC2563y12.m17829q() || !abstractC2563y1.m17829q()) {
            int i2 = 3;
            if (abstractC2563y12.m17829q() != abstractC2563y1.m17829q()) {
                return new Pair<>(Boolean.TRUE, 3);
            }
            Object obj = abstractC2563y1.m17830n(abstractC2563y1.mo17834h(c1881i12.f7984c.f9447a, this.f10577i).f10834c, this.f7803a).f10840c;
            Object obj2 = abstractC2563y12.m17830n(abstractC2563y12.mo17834h(c1881i1.f7984c.f9447a, this.f10577i).f10834c, this.f7803a).f10840c;
            int i3 = this.f7803a.f10852o;
            if (obj.equals(obj2)) {
                return (z && i == 0 && abstractC2563y12.mo13136b(c1881i1.f7984c.f9447a) == i3) ? new Pair<>(Boolean.TRUE, 0) : new Pair<>(Boolean.FALSE, -1);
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
    private int m18214k0() {
        if (this.f10594z.f7983b.m17829q()) {
            return this.f10567A;
        }
        C1881i1 c1881i1 = this.f10594z;
        return c1881i1.f7983b.mo17834h(c1881i1.f7984c.f9447a, this.f10577i).f10834c;
    }

    /* renamed from: l0 */
    private Pair<Object, Long> m18213l0(AbstractC2563y1 abstractC2563y1, AbstractC2563y1 abstractC2563y12) {
        long mo17978D = mo17978D();
        int i = -1;
        if (abstractC2563y1.m17829q() || abstractC2563y12.m17829q()) {
            boolean z = !abstractC2563y1.m17829q() && abstractC2563y12.m17829q();
            if (!z) {
                i = m18214k0();
            }
            if (z) {
                mo17978D = -9223372036854775807L;
            }
            return m18212m0(abstractC2563y12, i, mo17978D);
        }
        Pair<Object, Long> m17833j = abstractC2563y1.m17833j(this.f7803a, this.f10577i, mo17889y(), C1880i0.m20606c(mo17978D));
        Object obj = ((Pair) C2500p0.m18394i(m17833j)).first;
        if (abstractC2563y12.mo13136b(obj) != -1) {
            return m17833j;
        }
        Object m18089t0 = C2528s0.m18089t0(this.f7803a, this.f10577i, this.f10585q, this.f10586r, obj, abstractC2563y1, abstractC2563y12);
        if (m18089t0 == null) {
            return m18212m0(abstractC2563y12, -1, -9223372036854775807L);
        }
        abstractC2563y12.mo17834h(m18089t0, this.f10577i);
        int i2 = this.f10577i.f10834c;
        return m18212m0(abstractC2563y12, i2, abstractC2563y12.m17830n(i2, this.f7803a).m17810b());
    }

    /* renamed from: m0 */
    private Pair<Object, Long> m18212m0(AbstractC2563y1 abstractC2563y1, int i, long j) {
        if (abstractC2563y1.m17829q()) {
            this.f10567A = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.f10569C = j;
            this.f10568B = 0;
            return null;
        }
        if (i == -1 || i >= abstractC2563y1.mo13131p()) {
            i = abstractC2563y1.mo17839a(this.f10586r);
            j = abstractC2563y1.m17830n(i, this.f7803a).m17810b();
        }
        return abstractC2563y1.m17833j(this.f7803a, this.f10577i, i, C1880i0.m20606c(j));
    }

    /* renamed from: o0 */
    public void m18206s0(C2528s0.C2533e c2533e) {
        int i = this.f10587s - c2533e.f10654c;
        this.f10587s = i;
        boolean z = true;
        if (c2533e.f10655d) {
            this.f10588t = true;
            this.f10589u = c2533e.f10656e;
        }
        if (c2533e.f10657f) {
            this.f10590v = c2533e.f10658g;
        }
        if (i == 0) {
            AbstractC2563y1 abstractC2563y1 = c2533e.f10653b.f7983b;
            if (!this.f10594z.f7983b.m17829q() && abstractC2563y1.m17829q()) {
                this.f10567A = -1;
                this.f10569C = 0L;
                this.f10568B = 0;
            }
            if (!abstractC2563y1.m17829q()) {
                List<AbstractC2563y1> m18781E = ((C2421o1) abstractC2563y1).m18781E();
                if (m18781E.size() != this.f10578j.size()) {
                    z = false;
                }
                C2469f.m18566f(z);
                for (int i2 = 0; i2 < m18781E.size(); i2++) {
                    this.f10578j.get(i2).f10596b = m18781E.get(i2);
                }
            }
            boolean z2 = this.f10588t;
            this.f10588t = false;
            m18220Z0(c2533e.f10653b, z2, this.f10589u, 1, this.f10590v, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p0 */
    public static boolean m18209p0(C1881i1 c1881i1) {
        return c1881i1.f7986e == 3 && c1881i1.f7993l && c1881i1.f7994m == 0;
    }

    /* renamed from: t0 */
    public /* synthetic */ void m18204u0(final C2528s0.C2533e c2533e) {
        this.f10573e.mo18339b(new Runnable() { // from class: c.j.a.a.t
            {
                C2524r0.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C2524r0.this.m18206s0(c2533e);
            }
        });
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: A */
    public C2456p0 mo17984A() {
        return this.f10594z.f7987f;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: B */
    public void mo17982B(boolean z) {
        m18223W0(z, 0, 1);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: C */
    public AbstractC2225m1.AbstractC2229d mo17980C() {
        return null;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: D */
    public long mo17978D() {
        if (mo17926f()) {
            C1881i1 c1881i1 = this.f10594z;
            c1881i1.f7983b.mo17834h(c1881i1.f7984c.f9447a, this.f10577i);
            C1881i1 c1881i12 = this.f10594z;
            return c1881i12.f7985d == -9223372036854775807L ? c1881i12.f7983b.m17830n(mo17889y(), this.f7803a).m17810b() : this.f10577i.m17816l() + C1880i0.m20605d(this.f10594z.f7985d);
        }
        return getCurrentPosition();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: F */
    public long mo17975F() {
        if (mo17926f()) {
            C1881i1 c1881i1 = this.f10594z;
            return c1881i1.f7992k.equals(c1881i1.f7984c) ? C1880i0.m20605d(this.f10594z.f7998q) : getDuration();
        }
        return mo17946U();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: G */
    public int mo17973G() {
        return this.f10594z.f7986e;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: J */
    public int mo17967J() {
        if (mo17926f()) {
            return this.f10594z.f7984c.f9448b;
        }
        return -1;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: K */
    public void mo17965K(final int i) {
        if (this.f10585q != i) {
            this.f10585q = i;
            this.f10575g.m18163N0(i);
            this.f10576h.m18315k(9, new C2505t.AbstractC2506a() { // from class: c.j.a.a.e
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    ((AbstractC2225m1.AbstractC2226a) obj).onRepeatModeChanged(i);
                }
            });
        }
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: O */
    public int mo17958O() {
        return this.f10594z.f7994m;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: P */
    public C2289s0 mo17956P() {
        return this.f10594z.f7989h;
    }

    /* renamed from: P0 */
    public void m18230P0() {
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str = C2500p0.f10504e;
        String m18060b = C2539t0.m18060b();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + 36 + String.valueOf(str).length() + String.valueOf(m18060b).length());
        sb.append("Release ");
        sb.append(hexString);
        sb.append(" [");
        sb.append("ExoPlayerLib/2.13.2");
        sb.append("] [");
        sb.append(str);
        sb.append("] [");
        sb.append(m18060b);
        sb.append("]");
        C2509u.m18305f("ExoPlayerImpl", sb.toString());
        if (!this.f10575g.m18122f0()) {
            this.f10576h.m18315k(11, C2519q.f10564a);
        }
        this.f10576h.m18317i();
        this.f10573e.mo18331j(null);
        C1652d1 c1652d1 = this.f10581m;
        if (c1652d1 != null) {
            this.f10583o.mo11906d(c1652d1);
        }
        C1881i1 m20597h = this.f10594z.m20597h(1);
        this.f10594z = m20597h;
        C1881i1 m20603b = m20597h.m20603b(m20597h.f7984c);
        this.f10594z = m20603b;
        m20603b.f7998q = m20603b.f8000s;
        this.f10594z.f7999r = 0L;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: Q */
    public int mo17954Q() {
        return this.f10585q;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: R */
    public AbstractC2563y1 mo17952R() {
        return this.f10594z.f7983b;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: S */
    public Looper mo17950S() {
        return this.f10582n;
    }

    /* renamed from: S0 */
    public void m18227S0(AbstractC2240e0 abstractC2240e0) {
        m18226T0(Collections.singletonList(abstractC2240e0));
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: T */
    public boolean mo17948T() {
        return this.f10586r;
    }

    /* renamed from: T0 */
    public void m18226T0(List<AbstractC2240e0> list) {
        m18225U0(list, true);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: U */
    public long mo17946U() {
        if (this.f10594z.f7983b.m17829q()) {
            return this.f10569C;
        }
        C1881i1 c1881i1 = this.f10594z;
        if (c1881i1.f7992k.f9450d != c1881i1.f7984c.f9450d) {
            return c1881i1.f7983b.m17830n(mo17889y(), this.f7803a).m17808d();
        }
        long j = c1881i1.f7998q;
        if (this.f10594z.f7992k.m19484b()) {
            C1881i1 c1881i12 = this.f10594z;
            AbstractC2563y1.C2565b mo17834h = c1881i12.f7983b.mo17834h(c1881i12.f7992k.f9447a, this.f10577i);
            long m17822f = mo17834h.m17822f(this.f10594z.f7992k.f9448b);
            j = m17822f == Long.MIN_VALUE ? mo17834h.f10835d : m17822f;
        }
        return m18231O0(this.f10594z.f7992k, j);
    }

    /* renamed from: U0 */
    public void m18225U0(List<AbstractC2240e0> list, boolean z) {
        m18224V0(list, -1, -9223372036854775807L, z);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: W */
    public C2448l mo17942W() {
        return new C2448l(this.f10594z.f7990i.f10410c);
    }

    /* renamed from: W0 */
    public void m18223W0(boolean z, int i, int i2) {
        C1881i1 c1881i1 = this.f10594z;
        if (c1881i1.f7993l == z && c1881i1.f7994m == i) {
            return;
        }
        this.f10587s++;
        C1881i1 m20600e = c1881i1.m20600e(z, i);
        this.f10575g.m18171J0(z, i);
        m18220Z0(m20600e, false, 4, 0, i2, false);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: X */
    public int mo17940X(int i) {
        return this.f10571c[i].getTrackType();
    }

    /* renamed from: X0 */
    public void m18222X0(C2548v1 c2548v1) {
        if (c2548v1 == null) {
            c2548v1 = C2548v1.f10745e;
        }
        if (!this.f10591w.equals(c2548v1)) {
            this.f10591w = c2548v1;
            this.f10575g.m18159P0(c2548v1);
        }
    }

    /* renamed from: Y0 */
    public void m18221Y0(boolean z, C2456p0 c2456p0) {
        C1881i1 m20603b;
        if (z) {
            m20603b = m18229Q0(0, this.f10578j.size()).m20599f(null);
        } else {
            C1881i1 c1881i1 = this.f10594z;
            m20603b = c1881i1.m20603b(c1881i1.f7984c);
            m20603b.f7998q = m20603b.f8000s;
            m20603b.f7999r = 0L;
        }
        C1881i1 m20597h = m20603b.m20597h(1);
        if (c2456p0 != null) {
            m20597h = m20597h.m20599f(c2456p0);
        }
        this.f10587s++;
        this.f10575g.m18130c1();
        m18220Z0(m20597h, false, 4, 0, 1, false);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: Z */
    public AbstractC2225m1.AbstractC2228c mo17936Z() {
        return null;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: c */
    public C2090j1 mo17930c() {
        return this.f10594z.f7995n;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: d */
    public void mo17928d(C2090j1 c2090j1) {
        if (c2090j1 == null) {
            c2090j1 = C2090j1.f9064a;
        }
        if (this.f10594z.f7995n.equals(c2090j1)) {
            return;
        }
        C1881i1 m20598g = this.f10594z.m20598g(c2090j1);
        this.f10587s++;
        this.f10575g.m18167L0(c2090j1);
        m18220Z0(m20598g, false, 4, 0, 1, false);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: e */
    public void mo17927e() {
        C1881i1 c1881i1 = this.f10594z;
        if (c1881i1.f7986e != 1) {
            return;
        }
        C1881i1 m20599f = c1881i1.m20599f(null);
        C1881i1 m20597h = m20599f.m20597h(m20599f.f7983b.m17829q() ? 4 : 2);
        this.f10587s++;
        this.f10575g.m18128d0();
        m18220Z0(m20597h, false, 4, 1, 1, false);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: f */
    public boolean mo17926f() {
        return this.f10594z.f7984c.m19484b();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: g */
    public long mo17924g() {
        return C1880i0.m20605d(this.f10594z.f7999r);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    public long getCurrentPosition() {
        if (this.f10594z.f7983b.m17829q()) {
            return this.f10569C;
        }
        if (this.f10594z.f7984c.m19484b()) {
            return C1880i0.m20605d(this.f10594z.f8000s);
        }
        C1881i1 c1881i1 = this.f10594z;
        return m18231O0(c1881i1.f7984c, c1881i1.f8000s);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    public long getDuration() {
        if (mo17926f()) {
            C1881i1 c1881i1 = this.f10594z;
            AbstractC2240e0.C2241a c2241a = c1881i1.f7984c;
            c1881i1.f7983b.mo17834h(c2241a.f9447a, this.f10577i);
            return C1880i0.m20605d(this.f10577i.m17826b(c2241a.f9448b, c2241a.f9449c));
        }
        return m20797b0();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: h */
    public void mo17922h(int i, long j) {
        AbstractC2563y1 abstractC2563y1 = this.f10594z.f7983b;
        if (i < 0 || (!abstractC2563y1.m17829q() && i >= abstractC2563y1.mo13131p())) {
            throw new C2556x0(abstractC2563y1, i, j);
        }
        int i2 = 1;
        this.f10587s++;
        if (mo17926f()) {
            C2509u.m18303h("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            C2528s0.C2533e c2533e = new C2528s0.C2533e(this.f10594z);
            c2533e.m18067b(1);
            this.f10574f.mo18063a(c2533e);
            return;
        }
        if (mo17973G() != 1) {
            i2 = 2;
        }
        C1881i1 m18232N0 = m18232N0(this.f10594z.m20597h(i2), abstractC2563y1, m18212m0(abstractC2563y1, i, j));
        this.f10575g.m18085v0(abstractC2563y1, i, C1880i0.m20606c(j));
        m18220Z0(m18232N0, true, 1, 0, 1, true);
    }

    /* renamed from: h0 */
    public C2333n1 m18217h0(C2333n1.AbstractC2335b abstractC2335b) {
        return new C2333n1(this.f10575g, abstractC2335b, this.f10594z.f7983b, mo17889y(), this.f10584p, this.f10575g.m18082x());
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: j */
    public boolean mo17918j() {
        return this.f10594z.f7993l;
    }

    /* renamed from: j0 */
    public boolean m18215j0() {
        return this.f10594z.f7997p;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: l */
    public void mo17914l(final boolean z) {
        if (this.f10586r != z) {
            this.f10586r = z;
            this.f10575g.m18155R0(z);
            this.f10576h.m18315k(10, new C2505t.AbstractC2506a() { // from class: c.j.a.a.h
                @Override // p063c.p120j.p121a.p122a.p167p2.C2505t.AbstractC2506a
                /* renamed from: a */
                public final void mo17986a(Object obj) {
                    ((AbstractC2225m1.AbstractC2226a) obj).onShuffleModeEnabledChanged(z);
                }
            });
        }
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: m */
    public void mo17912m(boolean z) {
        m18221Y0(z, null);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2520q0
    /* renamed from: n */
    public AbstractC2452n mo17910n() {
        return this.f10572d;
    }

    /* renamed from: n0 */
    public int m18211n0() {
        return this.f10571c.length;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: o */
    public List<C2134a> mo17908o() {
        return this.f10594z.f7991j;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: q */
    public int mo17904q() {
        if (this.f10594z.f7983b.m17829q()) {
            return this.f10568B;
        }
        C1881i1 c1881i1 = this.f10594z;
        return c1881i1.f7983b.mo13136b(c1881i1.f7984c.f9447a);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: t */
    public void mo17899t(AbstractC2225m1.AbstractC2226a abstractC2226a) {
        this.f10576h.m18325a(abstractC2226a);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: u */
    public int mo17897u() {
        if (mo17926f()) {
            return this.f10594z.f7984c.f9449c;
        }
        return -1;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: x */
    public void mo17891x(AbstractC2225m1.AbstractC2226a abstractC2226a) {
        this.f10576h.m18316j(abstractC2226a);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: y */
    public int mo17889y() {
        int m18214k0 = m18214k0();
        if (m18214k0 == -1) {
            return 0;
        }
        return m18214k0;
    }
}
