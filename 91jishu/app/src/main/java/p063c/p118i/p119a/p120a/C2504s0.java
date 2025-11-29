package p063c.p118i.p119a.p120a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.upstream.AbstractC4525h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p063c.p118i.p119a.p120a.AbstractC2497q1;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.C1782g1;
import p063c.p118i.p119a.p120a.C2307n0;
import p063c.p118i.p119a.p120a.C2309n1;
import p063c.p118i.p119a.p120a.p121b2.C1628d1;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2256p0;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2417h;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2428n;
import p063c.p118i.p119a.p120a.p164o2.C2430o;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2452h;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2479r;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2472n0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p182b.p183a.AbstractC2653k;
import p063c.p118i.p182b.p184b.AbstractC2734q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.s0 */
/* loaded from: classes.dex */
public final class C2504s0 implements Handler.Callback, AbstractC2209b0.AbstractC2210a, AbstractC2428n.AbstractC2429a, C1782g1.AbstractC1786d, C2307n0.AbstractC2308a, C2309n1.AbstractC2310a {

    /* renamed from: A */
    private boolean f10570A;

    /* renamed from: B */
    private boolean f10571B;

    /* renamed from: C */
    private boolean f10572C;

    /* renamed from: D */
    private int f10573D;

    /* renamed from: G */
    private boolean f10574G;

    /* renamed from: H */
    private boolean f10575H;

    /* renamed from: I */
    private boolean f10576I;

    /* renamed from: J */
    private boolean f10577J;

    /* renamed from: K */
    private int f10578K;

    /* renamed from: L */
    private C2512h f10579L;

    /* renamed from: M */
    private long f10580M;

    /* renamed from: N */
    private int f10581N;

    /* renamed from: O */
    private boolean f10582O;

    /* renamed from: P */
    private C2432p0 f10583P;

    /* renamed from: Q */
    private long f10584Q;

    /* renamed from: a */
    private final AbstractC2497q1[] f10585a;

    /* renamed from: b */
    private final AbstractC2513s1[] f10586b;

    /* renamed from: c */
    private final AbstractC2428n f10587c;

    /* renamed from: d */
    private final C2430o f10588d;

    /* renamed from: e */
    private final AbstractC2544z0 f10589e;

    /* renamed from: f */
    private final AbstractC4525h f10590f;

    /* renamed from: g */
    private final AbstractC2479r f10591g;

    /* renamed from: h */
    private final HandlerThread f10592h;

    /* renamed from: i */
    private final Looper f10593i;

    /* renamed from: j */
    private final AbstractC2539y1.C2542c f10594j;

    /* renamed from: k */
    private final AbstractC2539y1.C2541b f10595k;

    /* renamed from: l */
    private final long f10596l;

    /* renamed from: m */
    private final boolean f10597m;

    /* renamed from: n */
    private final C2307n0 f10598n;

    /* renamed from: o */
    private final ArrayList<C2508d> f10599o;

    /* renamed from: p */
    private final AbstractC2452h f10600p;

    /* renamed from: q */
    private final AbstractC2510f f10601q;

    /* renamed from: r */
    private final C1758e1 f10602r;

    /* renamed from: s */
    private final C1782g1 f10603s;

    /* renamed from: t */
    private final AbstractC2538y0 f10604t;

    /* renamed from: u */
    private final long f10605u;

    /* renamed from: v */
    private C2524v1 f10606v;

    /* renamed from: w */
    private C1857i1 f10607w;

    /* renamed from: x */
    private C2509e f10608x;

    /* renamed from: y */
    private boolean f10609y;

    /* renamed from: z */
    private boolean f10610z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.a.s0$a */
    /* loaded from: classes.dex */
    public class C2505a implements AbstractC2497q1.AbstractC2498a {
        C2505a() {
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2497q1.AbstractC2498a
        /* renamed from: a */
        public void mo17069a() {
            C2504s0.this.f10591g.mo17329e(2);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2497q1.AbstractC2498a
        /* renamed from: b */
        public void mo17068b(long j) {
            if (j >= 2000) {
                C2504s0.this.f10576I = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.s0$b */
    /* loaded from: classes.dex */
    public static final class C2506b {

        /* renamed from: a */
        private final List<C1782g1.C1785c> f10612a;

        /* renamed from: b */
        private final AbstractC2256p0 f10613b;

        /* renamed from: c */
        private final int f10614c;

        /* renamed from: d */
        private final long f10615d;

        private C2506b(List<C1782g1.C1785c> list, AbstractC2256p0 abstractC2256p0, int i, long j) {
            this.f10612a = list;
            this.f10613b = abstractC2256p0;
            this.f10614c = i;
            this.f10615d = j;
        }

        /* synthetic */ C2506b(List list, AbstractC2256p0 abstractC2256p0, int i, long j, C2505a c2505a) {
            this(list, abstractC2256p0, i, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.s0$c */
    /* loaded from: classes.dex */
    public static class C2507c {

        /* renamed from: a */
        public final int f10616a;

        /* renamed from: b */
        public final int f10617b;

        /* renamed from: c */
        public final int f10618c;

        /* renamed from: d */
        public final AbstractC2256p0 f10619d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.s0$d */
    /* loaded from: classes.dex */
    public static final class C2508d implements Comparable<C2508d> {

        /* renamed from: a */
        public final C2309n1 f10620a;

        /* renamed from: b */
        public int f10621b;

        /* renamed from: c */
        public long f10622c;

        /* renamed from: d */
        public Object f10623d;

        public C2508d(C2309n1 c2309n1) {
            this.f10620a = c2309n1;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2508d c2508d) {
            Object obj = this.f10623d;
            if ((obj == null) != (c2508d.f10623d == null)) {
                return obj != null ? -1 : 1;
            } else if (obj == null) {
                return 0;
            } else {
                int i = this.f10621b - c2508d.f10621b;
                return i != 0 ? i : C2476p0.m17375o(this.f10622c, c2508d.f10622c);
            }
        }

        /* renamed from: b */
        public void m17062b(int i, long j, Object obj) {
            this.f10621b = i;
            this.f10622c = j;
            this.f10623d = obj;
        }
    }

    /* renamed from: c.i.a.a.s0$e */
    /* loaded from: classes.dex */
    public static final class C2509e {

        /* renamed from: a */
        private boolean f10624a;

        /* renamed from: b */
        public C1857i1 f10625b;

        /* renamed from: c */
        public int f10626c;

        /* renamed from: d */
        public boolean f10627d;

        /* renamed from: e */
        public int f10628e;

        /* renamed from: f */
        public boolean f10629f;

        /* renamed from: g */
        public int f10630g;

        public C2509e(C1857i1 c1857i1) {
            this.f10625b = c1857i1;
        }

        /* renamed from: b */
        public void m17060b(int i) {
            this.f10624a |= i > 0;
            this.f10626c += i;
        }

        /* renamed from: c */
        public void m17059c(int i) {
            this.f10624a = true;
            this.f10629f = true;
            this.f10630g = i;
        }

        /* renamed from: d */
        public void m17058d(C1857i1 c1857i1) {
            this.f10624a |= this.f10625b != c1857i1;
            this.f10625b = c1857i1;
        }

        /* renamed from: e */
        public void m17057e(int i) {
            boolean z = true;
            if (!this.f10627d || this.f10628e == 4) {
                this.f10624a = true;
                this.f10627d = true;
                this.f10628e = i;
                return;
            }
            if (i != 4) {
                z = false;
            }
            C2445f.m17564a(z);
        }
    }

    /* renamed from: c.i.a.a.s0$f */
    /* loaded from: classes.dex */
    public interface AbstractC2510f {
        /* renamed from: a */
        void mo17056a(C2509e c2509e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.s0$g */
    /* loaded from: classes.dex */
    public static final class C2511g {

        /* renamed from: a */
        public final AbstractC2216e0.C2217a f10631a;

        /* renamed from: b */
        public final long f10632b;

        /* renamed from: c */
        public final long f10633c;

        /* renamed from: d */
        public final boolean f10634d;

        /* renamed from: e */
        public final boolean f10635e;

        /* renamed from: f */
        public final boolean f10636f;

        public C2511g(AbstractC2216e0.C2217a c2217a, long j, long j2, boolean z, boolean z2, boolean z3) {
            this.f10631a = c2217a;
            this.f10632b = j;
            this.f10633c = j2;
            this.f10634d = z;
            this.f10635e = z2;
            this.f10636f = z3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.s0$h */
    /* loaded from: classes.dex */
    public static final class C2512h {

        /* renamed from: a */
        public final AbstractC2539y1 f10637a;

        /* renamed from: b */
        public final int f10638b;

        /* renamed from: c */
        public final long f10639c;

        public C2512h(AbstractC2539y1 abstractC2539y1, int i, long j) {
            this.f10637a = abstractC2539y1;
            this.f10638b = i;
            this.f10639c = j;
        }
    }

    public C2504s0(AbstractC2497q1[] abstractC2497q1Arr, AbstractC2428n abstractC2428n, C2430o c2430o, AbstractC2544z0 abstractC2544z0, AbstractC4525h abstractC4525h, int i, boolean z, C1628d1 c1628d1, C2524v1 c2524v1, AbstractC2538y0 abstractC2538y0, long j, boolean z2, Looper looper, AbstractC2452h abstractC2452h, AbstractC2510f abstractC2510f) {
        this.f10601q = abstractC2510f;
        this.f10585a = abstractC2497q1Arr;
        this.f10587c = abstractC2428n;
        this.f10588d = c2430o;
        this.f10589e = abstractC2544z0;
        this.f10590f = abstractC4525h;
        this.f10573D = i;
        this.f10574G = z;
        this.f10606v = c2524v1;
        this.f10604t = abstractC2538y0;
        this.f10605u = j;
        this.f10584Q = j;
        this.f10610z = z2;
        this.f10600p = abstractC2452h;
        this.f10596l = abstractC2544z0.mo16796b();
        this.f10597m = abstractC2544z0.mo16797a();
        C1857i1 m19587k = C1857i1.m19587k(c2430o);
        this.f10607w = m19587k;
        this.f10608x = new C2509e(m19587k);
        this.f10586b = new AbstractC2513s1[abstractC2497q1Arr.length];
        for (int i2 = 0; i2 < abstractC2497q1Arr.length; i2++) {
            abstractC2497q1Arr[i2].mo17246l(i2);
            this.f10586b[i2] = abstractC2497q1Arr[i2].mo17247i();
        }
        this.f10598n = new C2307n0(this, abstractC2452h);
        this.f10599o = new ArrayList<>();
        this.f10594j = new AbstractC2539y1.C2542c();
        this.f10595k = new AbstractC2539y1.C2541b();
        abstractC2428n.m17657b(this, abstractC4525h);
        this.f10582O = true;
        Handler handler = new Handler(looper);
        this.f10602r = new C1758e1(c1628d1, handler);
        this.f10603s = new C1782g1(this, c1628d1, handler);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f10592h = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f10593i = looper2;
        this.f10591g = abstractC2452h.mo17510b(looper2, this);
    }

    /* renamed from: A */
    private void m17183A(AbstractC2209b0 abstractC2209b0) {
        if (!this.f10602r.m19855t(abstractC2209b0)) {
            return;
        }
        this.f10602r.m19851x(this.f10580M);
        m17153P();
    }

    /* renamed from: A0 */
    private void m17182A0(C2309n1 c2309n1) {
        if (c2309n1.m18155e() == -9223372036854775807L) {
            m17180B0(c2309n1);
        } else if (this.f10607w.f7955b.m16822q()) {
            this.f10599o.add(new C2508d(c2309n1));
        } else {
            C2508d c2508d = new C2508d(c2309n1);
            AbstractC2539y1 abstractC2539y1 = this.f10607w.f7955b;
            if (!m17090p0(c2508d, abstractC2539y1, abstractC2539y1, this.f10573D, this.f10574G, this.f10594j, this.f10595k)) {
                c2309n1.m18149k(false);
                return;
            }
            this.f10599o.add(c2508d);
            Collections.sort(this.f10599o);
        }
    }

    /* renamed from: B */
    private void m17181B(boolean z) {
        C1680c1 m19866i = this.f10602r.m19866i();
        AbstractC2216e0.C2217a c2217a = m19866i == null ? this.f10607w.f7956c : m19866i.f7365f.f7676a;
        boolean z2 = !this.f10607w.f7964k.equals(c2217a);
        if (z2) {
            this.f10607w = this.f10607w.m19596b(c2217a);
        }
        C1857i1 c1857i1 = this.f10607w;
        c1857i1.f7970q = m19866i == null ? c1857i1.f7972s : m19866i.m20206i();
        this.f10607w.f7971r = m17073y();
        if ((z2 || z) && m19866i != null && m19866i.f7363d) {
            m17108h1(m19866i.m20201n(), m19866i.m20200o());
        }
    }

    /* renamed from: B0 */
    private void m17180B0(C2309n1 c2309n1) {
        if (c2309n1.m18157c() != this.f10593i) {
            this.f10591g.mo17325i(15, c2309n1).sendToTarget();
            return;
        }
        m17110h(c2309n1);
        int i = this.f10607w.f7958e;
        if (i != 3 && i != 2) {
            return;
        }
        this.f10591g.mo17329e(2);
    }

    /* renamed from: C */
    private void m17179C(AbstractC2539y1 abstractC2539y1) {
        C2512h c2512h;
        C2511g m17086r0 = m17086r0(abstractC2539y1, this.f10607w, this.f10579L, this.f10602r, this.f10573D, this.f10574G, this.f10594j, this.f10595k);
        AbstractC2216e0.C2217a c2217a = m17086r0.f10631a;
        long j = m17086r0.f10633c;
        boolean z = m17086r0.f10634d;
        long j2 = m17086r0.f10632b;
        boolean z2 = !this.f10607w.f7956c.equals(c2217a) || j2 != this.f10607w.f7972s;
        long j3 = -9223372036854775807L;
        try {
            if (m17086r0.f10635e) {
                if (this.f10607w.f7958e != 1) {
                    m17142U0(4);
                }
                m17099l0(false, false, false, true);
            }
            try {
                if (!z2) {
                    if (!this.f10602r.m19877E(abstractC2539y1, this.f10580M, m17079v())) {
                        m17076w0(false);
                    }
                } else if (!abstractC2539y1.m16822q()) {
                    for (C1680c1 m19861n = this.f10602r.m19861n(); m19861n != null; m19861n = m19861n.m20205j()) {
                        if (m19861n.f7365f.f7676a.equals(c2217a)) {
                            m19861n.f7365f = this.f10602r.m19859p(abstractC2539y1, m19861n.f7365f);
                        }
                    }
                    j2 = m17072y0(c2217a, j2, z);
                }
                C1857i1 c1857i1 = this.f10607w;
                AbstractC2539y1 abstractC2539y12 = c1857i1.f7955b;
                AbstractC2216e0.C2217a c2217a2 = c1857i1.f7956c;
                if (m17086r0.f10636f) {
                    j3 = j2;
                }
                m17111g1(abstractC2539y1, c2217a, abstractC2539y12, c2217a2, j3);
                if (z2 || j != this.f10607w.f7957d) {
                    this.f10607w = m17171G(c2217a, j2, j);
                }
                m17096m0();
                m17088q0(abstractC2539y1, this.f10607w.f7955b);
                this.f10607w = this.f10607w.m19588j(abstractC2539y1);
                if (!abstractC2539y1.m16822q()) {
                    this.f10579L = null;
                }
                m17181B(false);
            } catch (Throwable th) {
                th = th;
                c2512h = null;
                C1857i1 c1857i12 = this.f10607w;
                AbstractC2539y1 abstractC2539y13 = c1857i12.f7955b;
                AbstractC2216e0.C2217a c2217a3 = c1857i12.f7956c;
                if (m17086r0.f10636f) {
                    j3 = j2;
                }
                C2512h c2512h2 = c2512h;
                m17111g1(abstractC2539y1, c2217a, abstractC2539y13, c2217a3, j3);
                if (z2 || j != this.f10607w.f7957d) {
                    this.f10607w = m17171G(c2217a, j2, j);
                }
                m17096m0();
                m17088q0(abstractC2539y1, this.f10607w.f7955b);
                this.f10607w = this.f10607w.m19588j(abstractC2539y1);
                if (!abstractC2539y1.m16822q()) {
                    this.f10579L = c2512h2;
                }
                m17181B(false);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            c2512h = null;
        }
    }

    /* renamed from: C0 */
    private void m17178C0(final C2309n1 c2309n1) {
        Looper m18157c = c2309n1.m18157c();
        if (m18157c.getThread().isAlive()) {
            this.f10600p.mo17510b(m18157c, null).mo17332b(new Runnable() { // from class: c.i.a.a.y
                @Override // java.lang.Runnable
                public final void run() {
                    C2504s0.this.m17155O(c2309n1);
                }
            });
            return;
        }
        C2485u.m17296h("TAG", "Trying to send message on a dead thread.");
        c2309n1.m18149k(false);
    }

    /* renamed from: D */
    private void m17177D(AbstractC2209b0 abstractC2209b0) {
        if (!this.f10602r.m19855t(abstractC2209b0)) {
            return;
        }
        C1680c1 m19866i = this.f10602r.m19866i();
        m19866i.m20199p(this.f10598n.mo17290c().f9037b, this.f10607w.f7955b);
        m17108h1(m19866i.m20201n(), m19866i.m20200o());
        if (m19866i == this.f10602r.m19861n()) {
            m17094n0(m19866i.f7365f.f7677b);
            m17093o();
            C1857i1 c1857i1 = this.f10607w;
            this.f10607w = m17171G(c1857i1.f7956c, m19866i.f7365f.f7677b, c1857i1.f7957d);
        }
        m17153P();
    }

    /* renamed from: D0 */
    private void m17176D0() {
        AbstractC2497q1[] abstractC2497q1Arr;
        for (AbstractC2497q1 abstractC2497q1 : this.f10585a) {
            if (abstractC2497q1.mo17244q() != null) {
                abstractC2497q1.mo17248h();
            }
        }
    }

    /* renamed from: E */
    private void m17175E(C2066j1 c2066j1, float f, boolean z, boolean z2) {
        AbstractC2497q1[] abstractC2497q1Arr;
        if (z) {
            if (z2) {
                this.f10608x.m17060b(1);
            }
            this.f10607w = this.f10607w.m19591g(c2066j1);
        }
        m17101k1(c2066j1.f9037b);
        for (AbstractC2497q1 abstractC2497q1 : this.f10585a) {
            if (abstractC2497q1 != null) {
                abstractC2497q1.mo10846k(f, c2066j1.f9037b);
            }
        }
    }

    /* renamed from: E0 */
    private void m17174E0(boolean z, AtomicBoolean atomicBoolean) {
        AbstractC2497q1[] abstractC2497q1Arr;
        if (this.f10575H != z) {
            this.f10575H = z;
            if (!z) {
                for (AbstractC2497q1 abstractC2497q1 : this.f10585a) {
                    if (!m17165J(abstractC2497q1)) {
                        abstractC2497q1.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    /* renamed from: F */
    private void m17173F(C2066j1 c2066j1, boolean z) {
        m17175E(c2066j1, c2066j1.f9037b, true, z);
    }

    /* renamed from: F0 */
    private void m17172F0(C2506b c2506b) {
        this.f10608x.m17060b(1);
        if (c2506b.f10614c != -1) {
            this.f10579L = new C2512h(new C2397o1(c2506b.f10612a, c2506b.f10613b), c2506b.f10614c, c2506b.f10615d);
        }
        m17179C(this.f10603s.m19784C(c2506b.f10612a, c2506b.f10613b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: G */
    private C1857i1 m17171G(AbstractC2216e0.C2217a c2217a, long j, long j2) {
        List list;
        C2265s0 c2265s0;
        C2430o c2430o;
        this.f10582O = this.f10582O || j != this.f10607w.f7972s || !c2217a.equals(this.f10607w.f7956c);
        m17096m0();
        C1857i1 c1857i1 = this.f10607w;
        C2265s0 c2265s02 = c1857i1.f7961h;
        C2430o c2430o2 = c1857i1.f7962i;
        List list2 = c1857i1.f7963j;
        if (this.f10603s.m19765r()) {
            C1680c1 m19861n = this.f10602r.m19861n();
            C2265s0 m20201n = m19861n == null ? C2265s0.f9639a : m19861n.m20201n();
            C2430o m20200o = m19861n == null ? this.f10588d : m19861n.m20200o();
            List m17087r = m17087r(m20200o.f10382c);
            if (m19861n != null) {
                C1750d1 c1750d1 = m19861n.f7365f;
                if (c1750d1.f7678c != j2) {
                    m19861n.f7365f = c1750d1.m19891a(j2);
                }
            }
            c2265s0 = m20201n;
            c2430o = m20200o;
            list = m17087r;
        } else if (!c2217a.equals(this.f10607w.f7956c)) {
            c2265s0 = C2265s0.f9639a;
            c2430o = this.f10588d;
            list = AbstractC2734q.m16199p();
        } else {
            list = list2;
            c2265s0 = c2265s02;
            c2430o = c2430o2;
        }
        return this.f10607w.m19595c(c2217a, j, j2, m17073y(), c2265s0, c2430o, list);
    }

    /* renamed from: H */
    private boolean m17169H() {
        C1680c1 m19860o = this.f10602r.m19860o();
        if (!m19860o.f7363d) {
            return false;
        }
        int i = 0;
        while (true) {
            AbstractC2497q1[] abstractC2497q1Arr = this.f10585a;
            if (i >= abstractC2497q1Arr.length) {
                return true;
            }
            AbstractC2497q1 abstractC2497q1 = abstractC2497q1Arr[i];
            AbstractC2249n0 abstractC2249n0 = m19860o.f7362c[i];
            if (abstractC2497q1.mo17244q() != abstractC2249n0 || (abstractC2249n0 != null && !abstractC2497q1.mo17250f())) {
                break;
            }
            i++;
        }
        return false;
    }

    /* renamed from: H0 */
    private void m17168H0(boolean z) {
        if (z == this.f10577J) {
            return;
        }
        this.f10577J = z;
        C1857i1 c1857i1 = this.f10607w;
        int i = c1857i1.f7958e;
        if (z || i == 4 || i == 1) {
            this.f10607w = c1857i1.m19594d(z);
        } else {
            this.f10591g.mo17329e(2);
        }
    }

    /* renamed from: I */
    private boolean m17167I() {
        C1680c1 m19866i = this.f10602r.m19866i();
        return (m19866i == null || m19866i.m20204k() == Long.MIN_VALUE) ? false : true;
    }

    /* renamed from: I0 */
    private void m17166I0(boolean z) {
        this.f10610z = z;
        m17096m0();
        if (!this.f10570A || this.f10602r.m19860o() == this.f10602r.m19861n()) {
            return;
        }
        m17076w0(true);
        m17181B(false);
    }

    /* renamed from: J */
    private static boolean m17165J(AbstractC2497q1 abstractC2497q1) {
        return abstractC2497q1.getState() != 0;
    }

    /* renamed from: K */
    private boolean m17163K() {
        C1680c1 m19861n = this.f10602r.m19861n();
        long j = m19861n.f7365f.f7680e;
        return m19861n.f7363d && (j == -9223372036854775807L || this.f10607w.f7972s < j || !m17136X0());
    }

    /* renamed from: K0 */
    private void m17162K0(boolean z, int i, boolean z2, int i2) {
        this.f10608x.m17060b(z2 ? 1 : 0);
        this.f10608x.m17059c(i2);
        this.f10607w = this.f10607w.m19593e(z, i);
        this.f10571B = false;
        m17130a0(z);
        if (!m17136X0()) {
            m17117e1();
            m17104j1();
            return;
        }
        int i3 = this.f10607w.f7958e;
        if (i3 == 3) {
            m17126b1();
        } else if (i3 != 2) {
            return;
        }
        this.f10591g.mo17329e(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public /* synthetic */ Boolean m17159M() {
        return Boolean.valueOf(this.f10609y);
    }

    /* renamed from: M0 */
    private void m17158M0(C2066j1 c2066j1) {
        this.f10598n.mo17289d(c2066j1);
        m17173F(this.f10598n.mo17290c(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public /* synthetic */ void m17155O(C2309n1 c2309n1) {
        try {
            m17110h(c2309n1);
        } catch (C2432p0 e) {
            C2485u.m17300d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }

    /* renamed from: O0 */
    private void m17154O0(int i) {
        this.f10573D = i;
        if (!this.f10602r.m19876F(this.f10607w.f7955b, i)) {
            m17076w0(true);
        }
        m17181B(false);
    }

    /* renamed from: P */
    private void m17153P() {
        boolean m17138W0 = m17138W0();
        this.f10572C = m17138W0;
        if (m17138W0) {
            this.f10602r.m19866i().m20211d(this.f10580M);
        }
        m17114f1();
    }

    /* renamed from: Q */
    private void m17151Q() {
        this.f10608x.m17058d(this.f10607w);
        if (this.f10608x.f10624a) {
            this.f10601q.mo17056a(this.f10608x);
            this.f10608x = new C2509e(this.f10607w);
        }
    }

    /* renamed from: Q0 */
    private void m17150Q0(C2524v1 c2524v1) {
        this.f10606v = c2524v1;
    }

    /* renamed from: R */
    private boolean m17149R(long j, long j2) {
        if (!this.f10577J || !this.f10576I) {
            m17080u0(j, j2);
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
        r3 = r7.f10599o.get(r1 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0045, code lost:
        if (r3 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0047, code lost:
        r4 = r3.f10621b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
        if (r4 > r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        if (r4 != r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
        if (r3.f10622c <= r8) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
        r1 = r1 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
        if (r1 <= 0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
        if (r1 >= r7.f10599o.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
        r3 = r7.f10599o.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
        if (r3 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
        if (r3.f10623d == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
        r4 = r3.f10621b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
        if (r4 < r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:
        if (r4 != r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
        if (r3.f10622c > r8) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007c, code lost:
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
        if (r1 >= r7.f10599o.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0087, code lost:
        if (r3 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
        if (r3.f10623d == null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
        if (r3.f10621b != r0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0091, code lost:
        r4 = r3.f10622c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0095, code lost:
        if (r4 <= r8) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0099, code lost:
        if (r4 > r10) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009b, code lost:
        m17180B0(r3.f10620a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a6, code lost:
        if (r3.f10620a.m18158b() != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ae, code lost:
        if (r3.f10620a.m18150j() == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b1, code lost:
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bf, code lost:
        if (r1 >= r7.f10599o.size()) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ca, code lost:
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c1, code lost:
        r3 = r7.f10599o.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b4, code lost:
        r7.f10599o.remove(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00cc, code lost:
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d3, code lost:
        if (r3.f10620a.m18158b() != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e2, code lost:
        throw r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00dd, code lost:
        r7.f10599o.remove(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e3, code lost:
        r7.f10581N = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00e5, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0069, code lost:
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0044, code lost:
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
        if (r1 > 0) goto L10;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0055 -> B:10:0x0039). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0084 -> B:21:0x0060). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0069 -> B:22:0x006a). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0044 -> B:11:0x0045). Please submit an issue!!! */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m17147S(long j, long j2) {
        if (this.f10599o.isEmpty() || this.f10607w.f7956c.m18477b()) {
            return;
        }
        if (this.f10582O) {
            j--;
            this.f10582O = false;
        }
        C1857i1 c1857i1 = this.f10607w;
        int mo12226b = c1857i1.f7955b.mo12226b(c1857i1.f7956c.f9419a);
        int min = Math.min(this.f10581N, this.f10599o.size());
    }

    /* renamed from: S0 */
    private void m17146S0(boolean z) {
        this.f10574G = z;
        if (!this.f10602r.m19875G(this.f10607w.f7955b, z)) {
            m17076w0(true);
        }
        m17181B(false);
    }

    /* renamed from: T */
    private void m17145T() {
        C1750d1 m19862m;
        this.f10602r.m19851x(this.f10580M);
        if (this.f10602r.m19879C() && (m19862m = this.f10602r.m19862m(this.f10580M, this.f10607w)) != null) {
            C1680c1 m19869f = this.f10602r.m19869f(this.f10586b, this.f10587c, this.f10589e.mo16791g(), this.f10603s, m19862m, this.f10588d);
            m19869f.f7360a.mo11711q(this, m19862m.f7677b);
            if (this.f10602r.m19861n() == m19869f) {
                m17094n0(m19869f.m20202m());
            }
            m17181B(false);
        }
        if (!this.f10572C) {
            m17153P();
            return;
        }
        this.f10572C = m17167I();
        m17114f1();
    }

    /* renamed from: T0 */
    private void m17144T0(AbstractC2256p0 abstractC2256p0) {
        this.f10608x.m17060b(1);
        m17179C(this.f10603s.m19783D(abstractC2256p0));
    }

    /* renamed from: U */
    private void m17143U() {
        boolean z = false;
        while (m17140V0()) {
            if (z) {
                m17151Q();
            }
            C1680c1 m19861n = this.f10602r.m19861n();
            C1680c1 m19874a = this.f10602r.m19874a();
            C1750d1 c1750d1 = m19874a.f7365f;
            this.f10607w = m17171G(c1750d1.f7676a, c1750d1.f7677b, c1750d1.f7678c);
            this.f10608x.m17057e(m19861n.f7365f.f7681f ? 0 : 3);
            AbstractC2539y1 abstractC2539y1 = this.f10607w.f7955b;
            m17111g1(abstractC2539y1, m19874a.f7365f.f7676a, abstractC2539y1, m19861n.f7365f.f7676a, -9223372036854775807L);
            m17096m0();
            m17104j1();
            z = true;
        }
    }

    /* renamed from: U0 */
    private void m17142U0(int i) {
        C1857i1 c1857i1 = this.f10607w;
        if (c1857i1.f7958e != i) {
            this.f10607w = c1857i1.m19590h(i);
        }
    }

    /* renamed from: V */
    private void m17141V() {
        C1680c1 m19860o = this.f10602r.m19860o();
        if (m19860o == null) {
            return;
        }
        int i = 0;
        if (m19860o.m20205j() != null && !this.f10570A) {
            if (!m17169H()) {
                return;
            }
            if (!m19860o.m20205j().f7363d && this.f10580M < m19860o.m20205j().m20202m()) {
                return;
            }
            C2430o m20200o = m19860o.m20200o();
            C1680c1 m19873b = this.f10602r.m19873b();
            C2430o m20200o2 = m19873b.m20200o();
            if (m19873b.f7363d && m19873b.f7360a.mo11712p() != -9223372036854775807L) {
                m17176D0();
                return;
            }
            for (int i2 = 0; i2 < this.f10585a.length; i2++) {
                boolean m17651c = m20200o.m17651c(i2);
                boolean m17651c2 = m20200o2.m17651c(i2);
                if (m17651c && !this.f10585a[i2].mo17240u()) {
                    boolean z = this.f10586b[i2].getTrackType() == 7;
                    C2516t1 c2516t1 = m20200o.f10381b[i2];
                    C2516t1 c2516t12 = m20200o2.f10381b[i2];
                    if (!m17651c2 || !c2516t12.equals(c2516t1) || z) {
                        this.f10585a[i2].mo17248h();
                    }
                }
            }
        } else if (m19860o.f7365f.f7683h || this.f10570A) {
            while (true) {
                AbstractC2497q1[] abstractC2497q1Arr = this.f10585a;
                if (i >= abstractC2497q1Arr.length) {
                    return;
                }
                AbstractC2497q1 abstractC2497q1 = abstractC2497q1Arr[i];
                AbstractC2249n0 abstractC2249n0 = m19860o.f7362c[i];
                if (abstractC2249n0 != null && abstractC2497q1.mo17244q() == abstractC2249n0 && abstractC2497q1.mo17250f()) {
                    abstractC2497q1.mo17248h();
                }
                i++;
            }
        }
    }

    /* renamed from: V0 */
    private boolean m17140V0() {
        C1680c1 m19861n;
        C1680c1 m20205j;
        return m17136X0() && !this.f10570A && (m19861n = this.f10602r.m19861n()) != null && (m20205j = m19861n.m20205j()) != null && this.f10580M >= m20205j.m20202m() && m20205j.f7366g;
    }

    /* renamed from: W */
    private void m17139W() {
        C1680c1 m19860o = this.f10602r.m19860o();
        if (m19860o == null || this.f10602r.m19861n() == m19860o || m19860o.f7366g || !m17105j0()) {
            return;
        }
        m17093o();
    }

    /* renamed from: W0 */
    private boolean m17138W0() {
        if (!m17167I()) {
            return false;
        }
        C1680c1 m19866i = this.f10602r.m19866i();
        return this.f10589e.mo16792f(m19866i == this.f10602r.m19861n() ? m19866i.m20190y(this.f10580M) : m19866i.m20190y(this.f10580M) - m19866i.f7365f.f7677b, m17071z(m19866i.m20204k()), this.f10598n.mo17290c().f9037b);
    }

    /* renamed from: X */
    private void m17137X() {
        m17179C(this.f10603s.m19775h());
    }

    /* renamed from: X0 */
    private boolean m17136X0() {
        C1857i1 c1857i1 = this.f10607w;
        return c1857i1.f7965l && c1857i1.f7966m == 0;
    }

    /* renamed from: Y */
    private void m17135Y(C2507c c2507c) {
        this.f10608x.m17060b(1);
        m17179C(this.f10603s.m19761v(c2507c.f10616a, c2507c.f10617b, c2507c.f10618c, c2507c.f10619d));
    }

    /* renamed from: Y0 */
    private boolean m17134Y0(boolean z) {
        if (this.f10578K == 0) {
            return m17163K();
        }
        if (!z) {
            return false;
        }
        C1857i1 c1857i1 = this.f10607w;
        if (!c1857i1.f7960g) {
            return true;
        }
        long mo16835c = m17132Z0(c1857i1.f7955b, this.f10602r.m19861n().f7365f.f7676a) ? this.f10604t.mo16835c() : -9223372036854775807L;
        C1680c1 m19866i = this.f10602r.m19866i();
        return (m19866i.m20198q() && m19866i.f7365f.f7683h) || (m19866i.f7365f.f7676a.m18477b() && !m19866i.f7363d) || this.f10589e.mo16793e(m17073y(), this.f10598n.mo17290c().f9037b, this.f10571B, mo16835c);
    }

    /* renamed from: Z */
    private void m17133Z() {
        AbstractC2417h[] abstractC2417hArr;
        for (C1680c1 m19861n = this.f10602r.m19861n(); m19861n != null; m19861n = m19861n.m20205j()) {
            for (AbstractC2417h abstractC2417h : m19861n.m20200o().f10382c) {
                if (abstractC2417h != null) {
                    abstractC2417h.mo17684r();
                }
            }
        }
    }

    /* renamed from: Z0 */
    private boolean m17132Z0(AbstractC2539y1 abstractC2539y1, AbstractC2216e0.C2217a c2217a) {
        if (c2217a.m18477b() || abstractC2539y1.m16822q()) {
            return false;
        }
        abstractC2539y1.m16823n(abstractC2539y1.mo16827h(c2217a.f9419a, this.f10595k).f10806c, this.f10594j);
        if (!this.f10594j.m16799f()) {
            return false;
        }
        AbstractC2539y1.C2542c c2542c = this.f10594j;
        return c2542c.f10820k && c2542c.f10817h != -9223372036854775807L;
    }

    /* renamed from: a0 */
    private void m17130a0(boolean z) {
        AbstractC2417h[] abstractC2417hArr;
        for (C1680c1 m19861n = this.f10602r.m19861n(); m19861n != null; m19861n = m19861n.m20205j()) {
            for (AbstractC2417h abstractC2417h : m19861n.m20200o().f10382c) {
                if (abstractC2417h != null) {
                    abstractC2417h.mo17690f(z);
                }
            }
        }
    }

    /* renamed from: a1 */
    private static boolean m17129a1(C1857i1 c1857i1, AbstractC2539y1.C2541b c2541b, AbstractC2539y1.C2542c c2542c) {
        AbstractC2216e0.C2217a c2217a = c1857i1.f7956c;
        AbstractC2539y1 abstractC2539y1 = c1857i1.f7955b;
        return c2217a.m18477b() || abstractC2539y1.m16822q() || abstractC2539y1.m16823n(abstractC2539y1.mo16827h(c2217a.f9419a, c2541b).f10806c, c2542c).f10823n;
    }

    /* renamed from: b0 */
    private void m17127b0() {
        AbstractC2417h[] abstractC2417hArr;
        for (C1680c1 m19861n = this.f10602r.m19861n(); m19861n != null; m19861n = m19861n.m20205j()) {
            for (AbstractC2417h abstractC2417h : m19861n.m20200o().f10382c) {
                if (abstractC2417h != null) {
                    abstractC2417h.mo17683s();
                }
            }
        }
    }

    /* renamed from: b1 */
    private void m17126b1() {
        AbstractC2497q1[] abstractC2497q1Arr;
        this.f10571B = false;
        this.f10598n.m18163g();
        for (AbstractC2497q1 abstractC2497q1 : this.f10585a) {
            if (m17165J(abstractC2497q1)) {
                abstractC2497q1.start();
            }
        }
    }

    /* renamed from: d1 */
    private void m17120d1(boolean z, boolean z2) {
        m17099l0(z || !this.f10575H, false, true, false);
        this.f10608x.m17060b(z2 ? 1 : 0);
        this.f10589e.mo16790h();
        m17142U0(1);
    }

    /* renamed from: e0 */
    private void m17118e0() {
        this.f10608x.m17060b(1);
        m17099l0(false, false, false, true);
        this.f10589e.onPrepared();
        m17142U0(this.f10607w.f7955b.m16822q() ? 4 : 2);
        this.f10603s.m19760w(this.f10590f.mo10997c());
        this.f10591g.mo17329e(2);
    }

    /* renamed from: e1 */
    private void m17117e1() {
        AbstractC2497q1[] abstractC2497q1Arr;
        this.f10598n.m18162h();
        for (AbstractC2497q1 abstractC2497q1 : this.f10585a) {
            if (m17165J(abstractC2497q1)) {
                m17089q(abstractC2497q1);
            }
        }
    }

    /* renamed from: f */
    private void m17116f(C2506b c2506b, int i) {
        this.f10608x.m17060b(1);
        C1782g1 c1782g1 = this.f10603s;
        if (i == -1) {
            i = c1782g1.m19767p();
        }
        m17179C(c1782g1.m19778e(i, c2506b.f10612a, c2506b.f10613b));
    }

    /* renamed from: f1 */
    private void m17114f1() {
        C1680c1 m19866i = this.f10602r.m19866i();
        boolean z = this.f10572C || (m19866i != null && m19866i.f7360a.mo11722d());
        C1857i1 c1857i1 = this.f10607w;
        if (z != c1857i1.f7960g) {
            this.f10607w = c1857i1.m19597a(z);
        }
    }

    /* renamed from: g */
    private void m17113g(C2432p0 c2432p0) {
        C2445f.m17564a(c2432p0.f10392h && c2432p0.f10385a == 1);
        try {
            m17076w0(true);
        } catch (Exception e) {
            c2432p0.addSuppressed(e);
            throw c2432p0;
        }
    }

    /* renamed from: g0 */
    private void m17112g0() {
        m17099l0(true, false, true, false);
        this.f10589e.mo16794d();
        m17142U0(1);
        this.f10592h.quit();
        synchronized (this) {
            this.f10609y = true;
            notifyAll();
        }
    }

    /* renamed from: g1 */
    private void m17111g1(AbstractC2539y1 abstractC2539y1, AbstractC2216e0.C2217a c2217a, AbstractC2539y1 abstractC2539y12, AbstractC2216e0.C2217a c2217a2, long j) {
        if (abstractC2539y1.m16822q() || !m17132Z0(abstractC2539y1, c2217a)) {
            return;
        }
        abstractC2539y1.m16823n(abstractC2539y1.mo16827h(c2217a.f9419a, this.f10595k).f10806c, this.f10594j);
        this.f10604t.mo16837a((C1603a1.C1609f) C2476p0.m17387i(this.f10594j.f10822m));
        if (j != -9223372036854775807L) {
            this.f10604t.mo16833e(m17081u(abstractC2539y1, c2217a.f9419a, j));
            return;
        }
        Object obj = this.f10594j.f10812c;
        Object obj2 = null;
        if (!abstractC2539y12.m16822q()) {
            obj2 = abstractC2539y12.m16823n(abstractC2539y12.mo16827h(c2217a2.f9419a, this.f10595k).f10806c, this.f10594j).f10812c;
        }
        if (C2476p0.m17401b(obj2, obj)) {
            return;
        }
        this.f10604t.mo16833e(-9223372036854775807L);
    }

    /* renamed from: h */
    private void m17110h(C2309n1 c2309n1) {
        if (c2309n1.m18150j()) {
            return;
        }
        try {
            c2309n1.m18154f().mo10842p(c2309n1.m18152h(), c2309n1.m18156d());
        } finally {
            c2309n1.m18149k(true);
        }
    }

    /* renamed from: h0 */
    private void m17109h0(int i, int i2, AbstractC2256p0 abstractC2256p0) {
        this.f10608x.m17060b(1);
        m17179C(this.f10603s.m19786A(i, i2, abstractC2256p0));
    }

    /* renamed from: h1 */
    private void m17108h1(C2265s0 c2265s0, C2430o c2430o) {
        this.f10589e.mo16795c(this.f10585a, c2265s0, c2430o.f10382c);
    }

    /* renamed from: i1 */
    private void m17106i1() {
        if (this.f10607w.f7955b.m16822q() || !this.f10603s.m19765r()) {
            return;
        }
        m17145T();
        m17141V();
        m17139W();
        m17143U();
    }

    /* renamed from: j0 */
    private boolean m17105j0() {
        C1680c1 m19860o = this.f10602r.m19860o();
        C2430o m20200o = m19860o.m20200o();
        int i = 0;
        boolean z = false;
        while (true) {
            AbstractC2497q1[] abstractC2497q1Arr = this.f10585a;
            if (i < abstractC2497q1Arr.length) {
                AbstractC2497q1 abstractC2497q1 = abstractC2497q1Arr[i];
                if (m17165J(abstractC2497q1)) {
                    boolean z2 = abstractC2497q1.mo17244q() != m19860o.f7362c[i];
                    if (!m20200o.m17651c(i) || z2) {
                        if (!abstractC2497q1.mo17240u()) {
                            abstractC2497q1.mo17249g(m17083t(m20200o.f10382c[i]), m19860o.f7362c[i], m19860o.m20202m(), m19860o.m20203l());
                        } else if (abstractC2497q1.mo10938b()) {
                            m17100l(abstractC2497q1);
                        } else {
                            z = true;
                        }
                    }
                }
                i++;
            } else {
                return !z;
            }
        }
    }

    /* renamed from: j1 */
    private void m17104j1() {
        C1680c1 m19861n = this.f10602r.m19861n();
        if (m19861n == null) {
            return;
        }
        long mo11712p = m19861n.f7363d ? m19861n.f7360a.mo11712p() : -9223372036854775807L;
        if (mo11712p != -9223372036854775807L) {
            m17094n0(mo11712p);
            if (mo11712p != this.f10607w.f7972s) {
                C1857i1 c1857i1 = this.f10607w;
                this.f10607w = m17171G(c1857i1.f7956c, mo11712p, c1857i1.f7957d);
                this.f10608x.m17057e(4);
            }
        } else {
            long m18161i = this.f10598n.m18161i(m19861n != this.f10602r.m19860o());
            this.f10580M = m18161i;
            long m20190y = m19861n.m20190y(m18161i);
            m17147S(this.f10607w.f7972s, m20190y);
            this.f10607w.f7972s = m20190y;
        }
        this.f10607w.f7970q = this.f10602r.m19866i().m20206i();
        this.f10607w.f7971r = m17073y();
        C1857i1 c1857i12 = this.f10607w;
        if (!c1857i12.f7965l || c1857i12.f7958e != 3 || !m17132Z0(c1857i12.f7955b, c1857i12.f7956c) || this.f10607w.f7967n.f9037b != 1.0f) {
            return;
        }
        float mo16836b = this.f10604t.mo16836b(m17085s(), m17073y());
        if (this.f10598n.mo17290c().f9037b == mo16836b) {
            return;
        }
        this.f10598n.mo17289d(this.f10607w.f7967n.m18879b(mo16836b));
        m17175E(this.f10607w.f7967n, this.f10598n.mo17290c().f9037b, false, false);
    }

    /* renamed from: k0 */
    private void m17102k0() {
        float f = this.f10598n.mo17290c().f9037b;
        C1680c1 m19860o = this.f10602r.m19860o();
        boolean z = true;
        for (C1680c1 m19861n = this.f10602r.m19861n(); m19861n != null && m19861n.f7363d; m19861n = m19861n.m20205j()) {
            C2430o m20193v = m19861n.m20193v(f, this.f10607w.f7955b);
            int i = 0;
            if (!m20193v.m17653a(m19861n.m20200o())) {
                C1758e1 c1758e1 = this.f10602r;
                if (z) {
                    C1680c1 m19861n2 = c1758e1.m19861n();
                    boolean m19850y = this.f10602r.m19850y(m19861n2);
                    boolean[] zArr = new boolean[this.f10585a.length];
                    long m20213b = m19861n2.m20213b(m20193v, this.f10607w.f7972s, m19850y, zArr);
                    C1857i1 c1857i1 = this.f10607w;
                    C1857i1 m17171G = m17171G(c1857i1.f7956c, m20213b, c1857i1.f7957d);
                    this.f10607w = m17171G;
                    if (m17171G.f7958e != 4 && m20213b != m17171G.f7972s) {
                        this.f10608x.m17057e(4);
                        m17094n0(m20213b);
                    }
                    boolean[] zArr2 = new boolean[this.f10585a.length];
                    while (true) {
                        AbstractC2497q1[] abstractC2497q1Arr = this.f10585a;
                        if (i >= abstractC2497q1Arr.length) {
                            break;
                        }
                        AbstractC2497q1 abstractC2497q1 = abstractC2497q1Arr[i];
                        zArr2[i] = m17165J(abstractC2497q1);
                        AbstractC2249n0 abstractC2249n0 = m19861n2.f7362c[i];
                        if (zArr2[i]) {
                            if (abstractC2249n0 != abstractC2497q1.mo17244q()) {
                                m17100l(abstractC2497q1);
                            } else if (zArr[i]) {
                                abstractC2497q1.mo17241t(this.f10580M);
                            }
                        }
                        i++;
                    }
                    m17091p(zArr2);
                } else {
                    c1758e1.m19850y(m19861n);
                    if (m19861n.f7363d) {
                        m19861n.m20214a(m20193v, Math.max(m19861n.f7365f.f7677b, m19861n.m20190y(this.f10580M)), false);
                    }
                }
                m17181B(true);
                if (this.f10607w.f7958e == 4) {
                    return;
                }
                m17153P();
                m17104j1();
                this.f10591g.mo17329e(2);
                return;
            }
            if (m19861n == m19860o) {
                z = false;
            }
        }
    }

    /* renamed from: k1 */
    private void m17101k1(float f) {
        AbstractC2417h[] abstractC2417hArr;
        for (C1680c1 m19861n = this.f10602r.m19861n(); m19861n != null; m19861n = m19861n.m20205j()) {
            for (AbstractC2417h abstractC2417h : m19861n.m20200o().f10382c) {
                if (abstractC2417h != null) {
                    abstractC2417h.mo17685p(f);
                }
            }
        }
    }

    /* renamed from: l */
    private void m17100l(AbstractC2497q1 abstractC2497q1) {
        if (!m17165J(abstractC2497q1)) {
            return;
        }
        this.f10598n.m18167a(abstractC2497q1);
        m17089q(abstractC2497q1);
        abstractC2497q1.mo17251e();
        this.f10578K--;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b0  */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m17099l0(boolean z, boolean z2, boolean z3, boolean z4) {
        AbstractC2216e0.C2217a c2217a;
        long j;
        long j2;
        boolean z5;
        this.f10591g.mo17326h(2);
        this.f10571B = false;
        this.f10598n.m18162h();
        this.f10580M = 0L;
        for (AbstractC2497q1 abstractC2497q1 : this.f10585a) {
            try {
                m17100l(abstractC2497q1);
            } catch (C2432p0 | RuntimeException e) {
                C2485u.m17300d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        if (z) {
            for (AbstractC2497q1 abstractC2497q12 : this.f10585a) {
                try {
                    abstractC2497q12.reset();
                } catch (RuntimeException e2) {
                    C2485u.m17300d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.f10578K = 0;
        C1857i1 c1857i1 = this.f10607w;
        AbstractC2216e0.C2217a c2217a2 = c1857i1.f7956c;
        long j3 = c1857i1.f7972s;
        long j4 = m17129a1(this.f10607w, this.f10595k, this.f10594j) ? this.f10607w.f7957d : this.f10607w.f7972s;
        if (z2) {
            this.f10579L = null;
            Pair<AbstractC2216e0.C2217a, Long> m17077w = m17077w(this.f10607w.f7955b);
            AbstractC2216e0.C2217a c2217a3 = (AbstractC2216e0.C2217a) m17077w.first;
            long longValue = ((Long) m17077w.second).longValue();
            if (!c2217a3.equals(this.f10607w.f7956c)) {
                z5 = true;
                c2217a = c2217a3;
                j = longValue;
                j2 = -9223372036854775807L;
                this.f10602r.m19870e();
                this.f10572C = false;
                C1857i1 c1857i12 = this.f10607w;
                AbstractC2539y1 abstractC2539y1 = c1857i12.f7955b;
                int i = c1857i12.f7958e;
                C2432p0 c2432p0 = !z4 ? null : c1857i12.f7959f;
                C2265s0 c2265s0 = !z5 ? C2265s0.f9639a : c1857i12.f7961h;
                C2430o c2430o = !z5 ? this.f10588d : c1857i12.f7962i;
                List m16199p = !z5 ? AbstractC2734q.m16199p() : c1857i12.f7963j;
                C1857i1 c1857i13 = this.f10607w;
                this.f10607w = new C1857i1(abstractC2539y1, c2217a, j2, i, c2432p0, false, c2265s0, c2430o, m16199p, c2217a, c1857i13.f7965l, c1857i13.f7966m, c1857i13.f7967n, j, 0L, j, this.f10577J, false);
                if (z3) {
                    this.f10603s.m19758y();
                }
                this.f10583P = null;
            }
            c2217a = c2217a3;
            j = longValue;
            j2 = -9223372036854775807L;
        } else {
            c2217a = c2217a2;
            j = j3;
            j2 = j4;
        }
        z5 = false;
        this.f10602r.m19870e();
        this.f10572C = false;
        C1857i1 c1857i122 = this.f10607w;
        AbstractC2539y1 abstractC2539y12 = c1857i122.f7955b;
        int i2 = c1857i122.f7958e;
        if (!z4) {
        }
        C2265s0 c2265s02 = !z5 ? C2265s0.f9639a : c1857i122.f7961h;
        C2430o c2430o2 = !z5 ? this.f10588d : c1857i122.f7962i;
        List m16199p2 = !z5 ? AbstractC2734q.m16199p() : c1857i122.f7963j;
        C1857i1 c1857i132 = this.f10607w;
        this.f10607w = new C1857i1(abstractC2539y12, c2217a, j2, i2, c2432p0, false, c2265s02, c2430o2, m16199p2, c2217a, c1857i132.f7965l, c1857i132.f7966m, c1857i132.f7967n, j, 0L, j, this.f10577J, false);
        if (z3) {
        }
        this.f10583P = null;
    }

    /* renamed from: l1 */
    private synchronized void m17098l1(AbstractC2653k<Boolean> abstractC2653k, long j) {
        long mo17509c = this.f10600p.mo17509c() + j;
        boolean z = false;
        while (!abstractC2653k.get().booleanValue() && j > 0) {
            try {
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            j = mo17509c - this.f10600p.mo17509c();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0184  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m17097m() {
        boolean z;
        boolean z2;
        boolean z3;
        C1857i1 c1857i1;
        int i;
        boolean z4;
        C1857i1 c1857i12;
        long mo17511a = this.f10600p.mo17511a();
        m17106i1();
        int i2 = this.f10607w.f7958e;
        if (i2 == 1 || i2 == 4) {
            this.f10591g.mo17326h(2);
            return;
        }
        C1680c1 m19861n = this.f10602r.m19861n();
        if (m19861n == null) {
            m17080u0(mo17511a, 10L);
            return;
        }
        C2472n0.m17467a("doSomeWork");
        m17104j1();
        if (m19861n.f7363d) {
            long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            m19861n.f7360a.mo11707u(this.f10607w.f7972s - this.f10596l, this.f10597m);
            int i3 = 0;
            z = true;
            z2 = true;
            while (true) {
                AbstractC2497q1[] abstractC2497q1Arr = this.f10585a;
                if (i3 >= abstractC2497q1Arr.length) {
                    break;
                }
                AbstractC2497q1 abstractC2497q1 = abstractC2497q1Arr[i3];
                if (m17165J(abstractC2497q1)) {
                    abstractC2497q1.mo10937o(this.f10580M, elapsedRealtime);
                    z = z && abstractC2497q1.mo10938b();
                    boolean z5 = m19861n.f7362c[i3] != abstractC2497q1.mo17244q();
                    boolean z6 = z5 || (!z5 && abstractC2497q1.mo17250f()) || abstractC2497q1.isReady() || abstractC2497q1.mo10938b();
                    z2 = z2 && z6;
                    if (!z6) {
                        abstractC2497q1.mo17243r();
                    }
                }
                i3++;
            }
        } else {
            m19861n.f7360a.mo11715m();
            z = true;
            z2 = true;
        }
        long j = m19861n.f7365f.f7680e;
        boolean z7 = z && m19861n.f7363d && (j == -9223372036854775807L || j <= this.f10607w.f7972s);
        if (z7 && this.f10570A) {
            this.f10570A = false;
            m17162K0(false, this.f10607w.f7966m, false, 5);
        }
        if (!z7 || !m19861n.f7365f.f7683h) {
            if (this.f10607w.f7958e == 2 && m17134Y0(z2)) {
                m17142U0(3);
                this.f10583P = null;
                if (m17136X0()) {
                    m17126b1();
                }
            } else if (this.f10607w.f7958e == 3 && (this.f10578K != 0 ? !z2 : !m17163K())) {
                this.f10571B = m17136X0();
                m17142U0(2);
                if (this.f10571B) {
                    m17127b0();
                    this.f10604t.mo16834d();
                }
            }
            if (this.f10607w.f7958e == 2) {
                int i4 = 0;
                while (true) {
                    AbstractC2497q1[] abstractC2497q1Arr2 = this.f10585a;
                    if (i4 >= abstractC2497q1Arr2.length) {
                        break;
                    }
                    if (m17165J(abstractC2497q1Arr2[i4]) && this.f10585a[i4].mo17244q() == m19861n.f7362c[i4]) {
                        this.f10585a[i4].mo17243r();
                    }
                    i4++;
                }
                C1857i1 c1857i13 = this.f10607w;
                if (!c1857i13.f7960g && c1857i13.f7971r < 500000 && m17167I()) {
                    throw new IllegalStateException("Playback stuck buffering and not loading");
                }
            }
            z3 = this.f10577J;
            c1857i1 = this.f10607w;
            if (z3 != c1857i1.f7968o) {
                this.f10607w = c1857i1.m19594d(z3);
            }
            if ((m17136X0() || this.f10607w.f7958e != 3) && (i = this.f10607w.f7958e) != 2) {
                if (this.f10578K != 0 || i == 4) {
                    this.f10591g.mo17326h(2);
                } else {
                    m17080u0(mo17511a, 1000L);
                }
                z4 = false;
            } else {
                z4 = !m17149R(mo17511a, 10L);
            }
            c1857i12 = this.f10607w;
            if (c1857i12.f7969p != z4) {
                this.f10607w = c1857i12.m19589i(z4);
            }
            this.f10576I = false;
            C2472n0.m17465c();
        }
        m17142U0(4);
        m17117e1();
        if (this.f10607w.f7958e == 2) {
        }
        z3 = this.f10577J;
        c1857i1 = this.f10607w;
        if (z3 != c1857i1.f7968o) {
        }
        if (m17136X0()) {
        }
        if (this.f10578K != 0) {
        }
        this.f10591g.mo17326h(2);
        z4 = false;
        c1857i12 = this.f10607w;
        if (c1857i12.f7969p != z4) {
        }
        this.f10576I = false;
        C2472n0.m17465c();
    }

    /* renamed from: m0 */
    private void m17096m0() {
        C1680c1 m19861n = this.f10602r.m19861n();
        this.f10570A = m19861n != null && m19861n.f7365f.f7682g && this.f10610z;
    }

    /* renamed from: n */
    private void m17095n(int i, boolean z) {
        AbstractC2497q1 abstractC2497q1 = this.f10585a[i];
        if (m17165J(abstractC2497q1)) {
            return;
        }
        C1680c1 m19860o = this.f10602r.m19860o();
        boolean z2 = m19860o == this.f10602r.m19861n();
        C2430o m20200o = m19860o.m20200o();
        C2516t1 c2516t1 = m20200o.f10381b[i];
        C2521v0[] m17083t = m17083t(m20200o.f10382c[i]);
        boolean z3 = m17136X0() && this.f10607w.f7958e == 3;
        boolean z4 = !z && z3;
        this.f10578K++;
        abstractC2497q1.mo17245m(c2516t1, m17083t, m19860o.f7362c[i], this.f10580M, z4, z2, m19860o.m20202m(), m19860o.m20203l());
        abstractC2497q1.mo10842p(103, new C2505a());
        this.f10598n.m18166b(abstractC2497q1);
        if (!z3) {
            return;
        }
        abstractC2497q1.start();
    }

    /* renamed from: n0 */
    private void m17094n0(long j) {
        AbstractC2497q1[] abstractC2497q1Arr;
        C1680c1 m19861n = this.f10602r.m19861n();
        if (m19861n != null) {
            j = m19861n.m20189z(j);
        }
        this.f10580M = j;
        this.f10598n.m18165e(j);
        for (AbstractC2497q1 abstractC2497q1 : this.f10585a) {
            if (m17165J(abstractC2497q1)) {
                abstractC2497q1.mo17241t(this.f10580M);
            }
        }
        m17133Z();
    }

    /* renamed from: o */
    private void m17093o() {
        m17091p(new boolean[this.f10585a.length]);
    }

    /* renamed from: o0 */
    private static void m17092o0(AbstractC2539y1 abstractC2539y1, C2508d c2508d, AbstractC2539y1.C2542c c2542c, AbstractC2539y1.C2541b c2541b) {
        int i = abstractC2539y1.m16823n(abstractC2539y1.mo16827h(c2508d.f10623d, c2541b).f10806c, c2542c).f10825p;
        Object obj = abstractC2539y1.mo12225g(i, c2541b, true).f10805b;
        long j = c2541b.f10807d;
        c2508d.m17062b(i, j != -9223372036854775807L ? j - 1 : Long.MAX_VALUE, obj);
    }

    /* renamed from: p */
    private void m17091p(boolean[] zArr) {
        C1680c1 m19860o = this.f10602r.m19860o();
        C2430o m20200o = m19860o.m20200o();
        for (int i = 0; i < this.f10585a.length; i++) {
            if (!m20200o.m17651c(i)) {
                this.f10585a[i].reset();
            }
        }
        for (int i2 = 0; i2 < this.f10585a.length; i2++) {
            if (m20200o.m17651c(i2)) {
                m17095n(i2, zArr[i2]);
            }
        }
        m19860o.f7366g = true;
    }

    /* renamed from: p0 */
    private static boolean m17090p0(C2508d c2508d, AbstractC2539y1 abstractC2539y1, AbstractC2539y1 abstractC2539y12, int i, boolean z, AbstractC2539y1.C2542c c2542c, AbstractC2539y1.C2541b c2541b) {
        Object obj = c2508d.f10623d;
        if (obj == null) {
            Pair<Object, Long> m17084s0 = m17084s0(abstractC2539y1, new C2512h(c2508d.f10620a.m18153g(), c2508d.f10620a.m18151i(), c2508d.f10620a.m18155e() == Long.MIN_VALUE ? -9223372036854775807L : C1856i0.m19599c(c2508d.f10620a.m18155e())), false, i, z, c2542c, c2541b);
            if (m17084s0 == null) {
                return false;
            }
            c2508d.m17062b(abstractC2539y1.mo12226b(m17084s0.first), ((Long) m17084s0.second).longValue(), m17084s0.first);
            if (c2508d.f10620a.m18155e() == Long.MIN_VALUE) {
                m17092o0(abstractC2539y1, c2508d, c2542c, c2541b);
            }
            return true;
        }
        int mo12226b = abstractC2539y1.mo12226b(obj);
        if (mo12226b == -1) {
            return false;
        }
        if (c2508d.f10620a.m18155e() == Long.MIN_VALUE) {
            m17092o0(abstractC2539y1, c2508d, c2542c, c2541b);
            return true;
        }
        c2508d.f10621b = mo12226b;
        abstractC2539y12.mo16827h(c2508d.f10623d, c2541b);
        if (abstractC2539y12.m16823n(c2541b.f10806c, c2542c).f10823n) {
            Pair<Object, Long> m16826j = abstractC2539y1.m16826j(c2542c, c2541b, abstractC2539y1.mo16827h(c2508d.f10623d, c2541b).f10806c, c2508d.f10622c + c2541b.m16808m());
            c2508d.m17062b(abstractC2539y1.mo12226b(m16826j.first), ((Long) m16826j.second).longValue(), m16826j.first);
        }
        return true;
    }

    /* renamed from: q */
    private void m17089q(AbstractC2497q1 abstractC2497q1) {
        if (abstractC2497q1.getState() == 2) {
            abstractC2497q1.stop();
        }
    }

    /* renamed from: q0 */
    private void m17088q0(AbstractC2539y1 abstractC2539y1, AbstractC2539y1 abstractC2539y12) {
        if (!abstractC2539y1.m16822q() || !abstractC2539y12.m16822q()) {
            for (int size = this.f10599o.size() - 1; size >= 0; size--) {
                if (!m17090p0(this.f10599o.get(size), abstractC2539y1, abstractC2539y12, this.f10573D, this.f10574G, this.f10594j, this.f10595k)) {
                    this.f10599o.get(size).f10620a.m18149k(false);
                    this.f10599o.remove(size);
                }
            }
            Collections.sort(this.f10599o);
        }
    }

    /* renamed from: r */
    private AbstractC2734q<C2110a> m17087r(AbstractC2417h[] abstractC2417hArr) {
        AbstractC2734q.C2735a c2735a = new AbstractC2734q.C2735a();
        boolean z = false;
        for (AbstractC2417h abstractC2417h : abstractC2417hArr) {
            if (abstractC2417h != null) {
                C2110a c2110a = abstractC2417h.mo17668g(0).f10666j;
                if (c2110a == null) {
                    c2735a.m16193d(new C2110a(new C2110a.AbstractC2112b[0]));
                } else {
                    c2735a.m16193d(c2110a);
                    z = true;
                }
            }
        }
        return z ? c2735a.m16192e() : AbstractC2734q.m16199p();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0125  */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static C2511g m17086r0(AbstractC2539y1 abstractC2539y1, C1857i1 c1857i1, C2512h c2512h, C1758e1 c1758e1, int i, boolean z, AbstractC2539y1.C2542c c2542c, AbstractC2539y1.C2541b c2541b) {
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        boolean z4;
        boolean z5;
        C1758e1 c1758e12;
        long j;
        long j2;
        AbstractC2216e0.C2217a m19849z;
        int i6;
        boolean z6;
        int i7;
        boolean z7;
        boolean z8;
        boolean z9;
        if (abstractC2539y1.m16822q()) {
            return new C2511g(C1857i1.m19586l(), 0L, -9223372036854775807L, false, true, false);
        }
        AbstractC2216e0.C2217a c2217a = c1857i1.f7956c;
        Object obj = c2217a.f9419a;
        boolean m17129a1 = m17129a1(c1857i1, c2541b, c2542c);
        long j3 = m17129a1 ? c1857i1.f7957d : c1857i1.f7972s;
        boolean z10 = false;
        if (c2512h == null) {
            i2 = -1;
            if (c1857i1.f7955b.m16822q()) {
                i4 = abstractC2539y1.mo16832a(z);
            } else if (abstractC2539y1.mo12226b(obj) == -1) {
                Object m17082t0 = m17082t0(c2542c, c2541b, i, z, obj, c1857i1.f7955b, abstractC2539y1);
                if (m17082t0 == null) {
                    i5 = abstractC2539y1.mo16832a(z);
                    z4 = true;
                } else {
                    i5 = abstractC2539y1.mo16827h(m17082t0, c2541b).f10806c;
                    z4 = false;
                }
                z5 = z4;
                z2 = false;
                z3 = false;
            } else if (!m17129a1) {
                i3 = -1;
                z2 = false;
                z3 = false;
                z5 = false;
                if (i3 == i2) {
                }
                m19849z = c1758e12.m19849z(abstractC2539y1, obj, j);
                if (m19849z.f9423e != i2) {
                }
                if (c2217a.f9419a.equals(obj)) {
                    z10 = true;
                }
                if (z10) {
                }
                if (m19849z.m18477b()) {
                }
                return new C2511g(m19849z, j, j2, z2, z5, z3);
            } else if (j3 != -9223372036854775807L) {
                c1857i1.f7955b.mo16827h(c2217a.f9419a, c2541b);
                Pair<Object, Long> m16826j = abstractC2539y1.m16826j(c2542c, c2541b, abstractC2539y1.mo16827h(obj, c2541b).f10806c, j3 + c2541b.m16808m());
                obj = m16826j.first;
                j3 = ((Long) m16826j.second).longValue();
                i3 = -1;
                z2 = false;
                z3 = true;
                z5 = false;
                if (i3 == i2) {
                    Pair<Object, Long> m16826j2 = abstractC2539y1.m16826j(c2542c, c2541b, i3, -9223372036854775807L);
                    obj = m16826j2.first;
                    c1758e12 = c1758e1;
                    j = ((Long) m16826j2.second).longValue();
                    j2 = -9223372036854775807L;
                } else {
                    c1758e12 = c1758e1;
                    j = j3;
                    j2 = j;
                }
                m19849z = c1758e12.m19849z(abstractC2539y1, obj, j);
                boolean z11 = m19849z.f9423e != i2 || ((i6 = c2217a.f9423e) != i2 && m19849z.f9420b >= i6);
                if (c2217a.f9419a.equals(obj) && !c2217a.m18477b() && !m19849z.m18477b() && z11) {
                    z10 = true;
                }
                if (z10) {
                    m19849z = c2217a;
                }
                if (m19849z.m18477b()) {
                    if (m19849z.equals(c2217a)) {
                        j = c1857i1.f7972s;
                    } else {
                        abstractC2539y1.mo16827h(m19849z.f9419a, c2541b);
                        j = m19849z.f9421c == c2541b.m16811j(m19849z.f9420b) ? c2541b.m16814g() : 0L;
                    }
                }
                return new C2511g(m19849z, j, j2, z2, z5, z3);
            } else {
                i4 = abstractC2539y1.mo16827h(obj, c2541b).f10806c;
            }
            i3 = i4;
            z2 = false;
            z3 = false;
            z5 = false;
            if (i3 == i2) {
            }
            m19849z = c1758e12.m19849z(abstractC2539y1, obj, j);
            if (m19849z.f9423e != i2) {
            }
            if (c2217a.f9419a.equals(obj)) {
            }
            if (z10) {
            }
            if (m19849z.m18477b()) {
            }
            return new C2511g(m19849z, j, j2, z2, z5, z3);
        }
        i2 = -1;
        Pair<Object, Long> m17084s0 = m17084s0(abstractC2539y1, c2512h, true, i, z, c2542c, c2541b);
        if (m17084s0 == null) {
            i5 = abstractC2539y1.mo16832a(z);
            z9 = false;
            z7 = false;
            z8 = true;
        } else {
            if (c2512h.f10639c == -9223372036854775807L) {
                i7 = abstractC2539y1.mo16827h(m17084s0.first, c2541b).f10806c;
                z6 = false;
            } else {
                obj = m17084s0.first;
                j3 = ((Long) m17084s0.second).longValue();
                z6 = true;
                i7 = -1;
            }
            z7 = c1857i1.f7958e == 4;
            z8 = false;
            z9 = z6;
            i5 = i7;
        }
        z3 = z9;
        z2 = z7;
        z5 = z8;
        i3 = i5;
        if (i3 == i2) {
        }
        m19849z = c1758e12.m19849z(abstractC2539y1, obj, j);
        if (m19849z.f9423e != i2) {
        }
        if (c2217a.f9419a.equals(obj)) {
        }
        if (z10) {
        }
        if (m19849z.m18477b()) {
        }
        return new C2511g(m19849z, j, j2, z2, z5, z3);
    }

    /* renamed from: s */
    private long m17085s() {
        C1857i1 c1857i1 = this.f10607w;
        return m17081u(c1857i1.f7955b, c1857i1.f7956c.f9419a, c1857i1.f7972s);
    }

    /* renamed from: s0 */
    private static Pair<Object, Long> m17084s0(AbstractC2539y1 abstractC2539y1, C2512h c2512h, boolean z, int i, boolean z2, AbstractC2539y1.C2542c c2542c, AbstractC2539y1.C2541b c2541b) {
        Pair<Object, Long> m16826j;
        Object m17082t0;
        AbstractC2539y1 abstractC2539y12 = c2512h.f10637a;
        if (abstractC2539y1.m16822q()) {
            return null;
        }
        AbstractC2539y1 abstractC2539y13 = abstractC2539y12.m16822q() ? abstractC2539y1 : abstractC2539y12;
        try {
            m16826j = abstractC2539y13.m16826j(c2542c, c2541b, c2512h.f10638b, c2512h.f10639c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (abstractC2539y1.equals(abstractC2539y13)) {
            return m16826j;
        }
        if (abstractC2539y1.mo12226b(m16826j.first) != -1) {
            abstractC2539y13.mo16827h(m16826j.first, c2541b);
            return abstractC2539y13.m16823n(c2541b.f10806c, c2542c).f10823n ? abstractC2539y1.m16826j(c2542c, c2541b, abstractC2539y1.mo16827h(m16826j.first, c2541b).f10806c, c2512h.f10639c) : m16826j;
        }
        if (z && (m17082t0 = m17082t0(c2542c, c2541b, i, z2, m16826j.first, abstractC2539y13, abstractC2539y1)) != null) {
            return abstractC2539y1.m16826j(c2542c, c2541b, abstractC2539y1.mo16827h(m17082t0, c2541b).f10806c, -9223372036854775807L);
        }
        return null;
    }

    /* renamed from: t */
    private static C2521v0[] m17083t(AbstractC2417h abstractC2417h) {
        int length = abstractC2417h != null ? abstractC2417h.length() : 0;
        C2521v0[] c2521v0Arr = new C2521v0[length];
        for (int i = 0; i < length; i++) {
            c2521v0Arr[i] = abstractC2417h.mo17668g(i);
        }
        return c2521v0Arr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t0 */
    public static Object m17082t0(AbstractC2539y1.C2542c c2542c, AbstractC2539y1.C2541b c2541b, int i, boolean z, Object obj, AbstractC2539y1 abstractC2539y1, AbstractC2539y1 abstractC2539y12) {
        int mo12226b = abstractC2539y1.mo12226b(obj);
        int mo12224i = abstractC2539y1.mo12224i();
        int i2 = mo12226b;
        int i3 = -1;
        for (int i4 = 0; i4 < mo12224i && i3 == -1; i4++) {
            i2 = abstractC2539y1.m16830d(i2, c2541b, c2542c, i, z);
            if (i2 == -1) {
                break;
            }
            i3 = abstractC2539y12.mo12226b(abstractC2539y1.mo12223m(i2));
        }
        if (i3 == -1) {
            return null;
        }
        return abstractC2539y12.mo12223m(i3);
    }

    /* renamed from: u */
    private long m17081u(AbstractC2539y1 abstractC2539y1, Object obj, long j) {
        abstractC2539y1.m16823n(abstractC2539y1.mo16827h(obj, this.f10595k).f10806c, this.f10594j);
        AbstractC2539y1.C2542c c2542c = this.f10594j;
        if (c2542c.f10817h != -9223372036854775807L && c2542c.m16799f()) {
            AbstractC2539y1.C2542c c2542c2 = this.f10594j;
            if (c2542c2.f10820k) {
                return C1856i0.m19599c(c2542c2.m16804a() - this.f10594j.f10817h) - (j + this.f10595k.m16808m());
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: u0 */
    private void m17080u0(long j, long j2) {
        this.f10591g.mo17326h(2);
        this.f10591g.mo17327g(2, j + j2);
    }

    /* renamed from: v */
    private long m17079v() {
        C1680c1 m19860o = this.f10602r.m19860o();
        if (m19860o == null) {
            return 0L;
        }
        long m20203l = m19860o.m20203l();
        if (!m19860o.f7363d) {
            return m20203l;
        }
        int i = 0;
        while (true) {
            AbstractC2497q1[] abstractC2497q1Arr = this.f10585a;
            if (i >= abstractC2497q1Arr.length) {
                return m20203l;
            }
            if (m17165J(abstractC2497q1Arr[i]) && this.f10585a[i].mo17244q() == m19860o.f7362c[i]) {
                long mo17242s = this.f10585a[i].mo17242s();
                if (mo17242s == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                m20203l = Math.max(mo17242s, m20203l);
            }
            i++;
        }
    }

    /* renamed from: w */
    private Pair<AbstractC2216e0.C2217a, Long> m17077w(AbstractC2539y1 abstractC2539y1) {
        long j = 0;
        if (abstractC2539y1.m16822q()) {
            return Pair.create(C1857i1.m19586l(), 0L);
        }
        Pair<Object, Long> m16826j = abstractC2539y1.m16826j(this.f10594j, this.f10595k, abstractC2539y1.mo16832a(this.f10574G), -9223372036854775807L);
        AbstractC2216e0.C2217a m19849z = this.f10602r.m19849z(abstractC2539y1, m16826j.first, 0L);
        long longValue = ((Long) m16826j.second).longValue();
        if (m19849z.m18477b()) {
            abstractC2539y1.mo16827h(m19849z.f9419a, this.f10595k);
            if (m19849z.f9421c == this.f10595k.m16811j(m19849z.f9420b)) {
                j = this.f10595k.m16814g();
            }
            longValue = j;
        }
        return Pair.create(m19849z, Long.valueOf(longValue));
    }

    /* renamed from: w0 */
    private void m17076w0(boolean z) {
        AbstractC2216e0.C2217a c2217a = this.f10602r.m19861n().f7365f.f7676a;
        long m17070z0 = m17070z0(c2217a, this.f10607w.f7972s, true, false);
        if (m17070z0 != this.f10607w.f7972s) {
            this.f10607w = m17171G(c2217a, m17070z0, this.f10607w.f7957d);
            if (!z) {
                return;
            }
            this.f10608x.m17057e(4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0166  */
    /* renamed from: x0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m17074x0(C2512h c2512h) {
        long longValue;
        long j;
        AbstractC2216e0.C2217a c2217a;
        boolean z;
        int i;
        long j2;
        long j3;
        long j4;
        C1857i1 c1857i1;
        int i2;
        boolean z2 = true;
        this.f10608x.m17060b(1);
        Pair<Object, Long> m17084s0 = m17084s0(this.f10607w.f7955b, c2512h, true, this.f10573D, this.f10574G, this.f10594j, this.f10595k);
        if (m17084s0 == null) {
            Pair<AbstractC2216e0.C2217a, Long> m17077w = m17077w(this.f10607w.f7955b);
            c2217a = (AbstractC2216e0.C2217a) m17077w.first;
            longValue = ((Long) m17077w.second).longValue();
            z = !this.f10607w.f7955b.m16822q();
            j = -9223372036854775807L;
        } else {
            Object obj = m17084s0.first;
            longValue = ((Long) m17084s0.second).longValue();
            j = c2512h.f10639c == -9223372036854775807L ? -9223372036854775807L : longValue;
            AbstractC2216e0.C2217a m19849z = this.f10602r.m19849z(this.f10607w.f7955b, obj, longValue);
            if (m19849z.m18477b()) {
                this.f10607w.f7955b.mo16827h(m19849z.f9419a, this.f10595k);
                longValue = this.f10595k.m16811j(m19849z.f9420b) == m19849z.f9421c ? this.f10595k.m16814g() : 0L;
                c2217a = m19849z;
                z = true;
            } else {
                c2217a = m19849z;
                z = c2512h.f10639c == -9223372036854775807L;
            }
        }
        try {
            try {
                if (this.f10607w.f7955b.m16822q()) {
                    this.f10579L = c2512h;
                } else if (m17084s0 != null) {
                    if (c2217a.equals(this.f10607w.f7956c)) {
                        C1680c1 m19861n = this.f10602r.m19861n();
                        long mo11721e = (m19861n == null || !m19861n.f7363d || longValue == 0) ? longValue : m19861n.f7360a.mo11721e(longValue, this.f10606v);
                        long j5 = mo11721e;
                        if (C1856i0.m19598d(mo11721e) == C1856i0.m19598d(this.f10607w.f7972s) && ((i2 = (c1857i1 = this.f10607w).f7958e) == 2 || i2 == 3)) {
                            this.f10607w = m17171G(c2217a, c1857i1.f7972s, j);
                            if (!z) {
                                return;
                            }
                            this.f10608x.m17057e(2);
                            return;
                        }
                        i = 2;
                        j3 = j5;
                    } else {
                        i = 2;
                        j3 = longValue;
                    }
                    try {
                        long m17072y0 = m17072y0(c2217a, j3, this.f10607w.f7958e == 4);
                        if (longValue == m17072y0) {
                            z2 = false;
                        }
                        boolean z3 = z2 | z;
                        try {
                            C1857i1 c1857i12 = this.f10607w;
                            AbstractC2539y1 abstractC2539y1 = c1857i12.f7955b;
                            m17111g1(abstractC2539y1, c2217a, abstractC2539y1, c1857i12.f7956c, j);
                            z = z3;
                            j4 = m17072y0;
                            this.f10607w = m17171G(c2217a, j4, j);
                            if (z) {
                                return;
                            }
                            this.f10608x.m17057e(i);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            z = z3;
                            j2 = m17072y0;
                            this.f10607w = m17171G(c2217a, j2, j);
                            if (z) {
                                this.f10608x.m17057e(i);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j2 = longValue;
                        this.f10607w = m17171G(c2217a, j2, j);
                        if (z) {
                        }
                        throw th;
                    }
                } else {
                    if (this.f10607w.f7958e != 1) {
                        m17142U0(4);
                    }
                    m17099l0(false, true, false, true);
                }
                j4 = longValue;
                i = 2;
                this.f10607w = m17171G(c2217a, j4, j);
                if (z) {
                }
            } catch (Throwable th3) {
                th = th3;
                j2 = longValue;
                i = 2;
            }
        } catch (Throwable th4) {
            th = th4;
            i = 2;
        }
    }

    /* renamed from: y */
    private long m17073y() {
        return m17071z(this.f10607w.f7970q);
    }

    /* renamed from: y0 */
    private long m17072y0(AbstractC2216e0.C2217a c2217a, long j, boolean z) {
        return m17070z0(c2217a, j, this.f10602r.m19861n() != this.f10602r.m19860o(), z);
    }

    /* renamed from: z */
    private long m17071z(long j) {
        C1680c1 m19866i = this.f10602r.m19866i();
        if (m19866i == null) {
            return 0L;
        }
        return Math.max(0L, j - m19866i.m20190y(this.f10580M));
    }

    /* renamed from: z0 */
    private long m17070z0(AbstractC2216e0.C2217a c2217a, long j, boolean z, boolean z2) {
        m17117e1();
        this.f10571B = false;
        if (z2 || this.f10607w.f7958e == 3) {
            m17142U0(2);
        }
        C1680c1 m19861n = this.f10602r.m19861n();
        C1680c1 c1680c1 = m19861n;
        while (c1680c1 != null && !c2217a.equals(c1680c1.f7365f.f7676a)) {
            c1680c1 = c1680c1.m20205j();
        }
        if (z || m19861n != c1680c1 || (c1680c1 != null && c1680c1.m20189z(j) < 0)) {
            for (AbstractC2497q1 abstractC2497q1 : this.f10585a) {
                m17100l(abstractC2497q1);
            }
            if (c1680c1 != null) {
                while (this.f10602r.m19861n() != c1680c1) {
                    this.f10602r.m19874a();
                }
                this.f10602r.m19850y(c1680c1);
                c1680c1.m20191x(0L);
                m17093o();
            }
        }
        C1758e1 c1758e1 = this.f10602r;
        if (c1680c1 != null) {
            c1758e1.m19850y(c1680c1);
            if (!c1680c1.f7363d) {
                c1680c1.f7365f = c1680c1.f7365f.m19890b(j);
            } else {
                long j2 = c1680c1.f7365f.f7680e;
                if (j2 != -9223372036854775807L && j >= j2) {
                    j = Math.max(0L, j2 - 1);
                }
                if (c1680c1.f7364e) {
                    long mo11714n = c1680c1.f7360a.mo11714n(j);
                    c1680c1.f7360a.mo11707u(mo11714n - this.f10596l, this.f10597m);
                    j = mo11714n;
                }
            }
            m17094n0(j);
            m17153P();
        } else {
            c1758e1.m19870e();
            m17094n0(j);
        }
        m17181B(false);
        this.f10591g.mo17329e(2);
        return j;
    }

    /* renamed from: G0 */
    public void m17170G0(List<C1782g1.C1785c> list, int i, long j, AbstractC2256p0 abstractC2256p0) {
        this.f10591g.mo17325i(17, new C2506b(list, abstractC2256p0, i, j, null)).sendToTarget();
    }

    /* renamed from: J0 */
    public void m17164J0(boolean z, int i) {
        this.f10591g.mo17333a(1, z ? 1 : 0, i).sendToTarget();
    }

    /* renamed from: L0 */
    public void m17160L0(C2066j1 c2066j1) {
        this.f10591g.mo17325i(4, c2066j1).sendToTarget();
    }

    /* renamed from: N0 */
    public void m17156N0(int i) {
        this.f10591g.mo17333a(11, i, 0).sendToTarget();
    }

    /* renamed from: P0 */
    public void m17152P0(C2524v1 c2524v1) {
        this.f10591g.mo17325i(5, c2524v1).sendToTarget();
    }

    /* renamed from: R0 */
    public void m17148R0(boolean z) {
        this.f10591g.mo17333a(12, z ? 1 : 0, 0).sendToTarget();
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2428n.AbstractC2429a
    /* renamed from: a */
    public void mo17131a() {
        this.f10591g.mo17329e(10);
    }

    @Override // p063c.p118i.p119a.p120a.C2309n1.AbstractC2310a
    /* renamed from: b */
    public synchronized void mo17128b(C2309n1 c2309n1) {
        if (!this.f10609y && this.f10592h.isAlive()) {
            this.f10591g.mo17325i(14, c2309n1).sendToTarget();
            return;
        }
        C2485u.m17296h("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        c2309n1.m18149k(false);
    }

    @Override // p063c.p118i.p119a.p120a.C1782g1.AbstractC1786d
    /* renamed from: c */
    public void mo17125c() {
        this.f10591g.mo17329e(22);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0.AbstractC2254a
    /* renamed from: c0 */
    public void mo11717i(AbstractC2209b0 abstractC2209b0) {
        this.f10591g.mo17325i(9, abstractC2209b0).sendToTarget();
    }

    /* renamed from: c1 */
    public void m17123c1() {
        this.f10591g.mo17331c(6).sendToTarget();
    }

    /* renamed from: d0 */
    public void m17121d0() {
        this.f10591g.mo17331c(0).sendToTarget();
    }

    /* renamed from: f0 */
    public synchronized boolean m17115f0() {
        if (!this.f10609y && this.f10592h.isAlive()) {
            this.f10591g.mo17329e(7);
            m17098l1(new AbstractC2653k() { // from class: c.i.a.a.x
                @Override // p063c.p118i.p182b.p183a.AbstractC2653k
                public final Object get() {
                    return C2504s0.this.m17159M();
                }
            }, this.f10605u);
            return this.f10609y;
        }
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        C2432p0 e;
        C1680c1 m19860o;
        try {
            switch (message.what) {
                case 0:
                    m17118e0();
                    break;
                case 1:
                    m17162K0(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    m17097m();
                    break;
                case 3:
                    m17074x0((C2512h) message.obj);
                    break;
                case 4:
                    m17158M0((C2066j1) message.obj);
                    break;
                case 5:
                    m17150Q0((C2524v1) message.obj);
                    break;
                case 6:
                    m17120d1(false, true);
                    break;
                case 7:
                    m17112g0();
                    return true;
                case 8:
                    m17177D((AbstractC2209b0) message.obj);
                    break;
                case 9:
                    m17183A((AbstractC2209b0) message.obj);
                    break;
                case 10:
                    m17102k0();
                    break;
                case 11:
                    m17154O0(message.arg1);
                    break;
                case 12:
                    m17146S0(message.arg1 != 0);
                    break;
                case 13:
                    m17174E0(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    m17182A0((C2309n1) message.obj);
                    break;
                case 15:
                    m17178C0((C2309n1) message.obj);
                    break;
                case 16:
                    m17173F((C2066j1) message.obj, false);
                    break;
                case 17:
                    m17172F0((C2506b) message.obj);
                    break;
                case 18:
                    m17116f((C2506b) message.obj, message.arg1);
                    break;
                case 19:
                    m17135Y((C2507c) message.obj);
                    break;
                case 20:
                    m17109h0(message.arg1, message.arg2, (AbstractC2256p0) message.obj);
                    break;
                case 21:
                    m17144T0((AbstractC2256p0) message.obj);
                    break;
                case 22:
                    m17137X();
                    break;
                case 23:
                    m17166I0(message.arg1 != 0);
                    break;
                case 24:
                    m17168H0(message.arg1 == 1);
                    break;
                case 25:
                    m17113g((C2432p0) message.obj);
                    break;
                default:
                    return false;
            }
            m17151Q();
        } catch (C2432p0 e2) {
            e = e2;
            if (e.f10385a == 1 && (m19860o = this.f10602r.m19860o()) != null) {
                e = e.m17650a(m19860o.f7365f.f7676a);
            }
            if (e.f10392h && this.f10583P == null) {
                C2485u.m17295i("ExoPlayerImplInternal", "Recoverable playback error", e);
                this.f10583P = e;
                Message mo17325i = this.f10591g.mo17325i(25, e);
                mo17325i.getTarget().sendMessageAtFrontOfQueue(mo17325i);
                m17151Q();
                return true;
            }
            C2432p0 c2432p0 = this.f10583P;
            if (c2432p0 != null) {
                e.addSuppressed(c2432p0);
                this.f10583P = null;
            }
            C2485u.m17300d("ExoPlayerImplInternal", "Playback error", e);
            m17120d1(true, false);
            this.f10607w = this.f10607w.m19592f(e);
            m17151Q();
            return true;
        } catch (IOException e3) {
            e = C2432p0.m17647d(e3);
            C1680c1 m19861n = this.f10602r.m19861n();
            if (m19861n != null) {
                e = e.m17650a(m19861n.f7365f.f7676a);
            }
            C2485u.m17300d("ExoPlayerImplInternal", "Playback error", e);
            m17120d1(false, false);
            this.f10607w = this.f10607w.m19592f(e);
            m17151Q();
            return true;
        } catch (RuntimeException e4) {
            e = C2432p0.m17646e(e4);
            C2485u.m17300d("ExoPlayerImplInternal", "Playback error", e);
            m17120d1(true, false);
            this.f10607w = this.f10607w.m19592f(e);
            m17151Q();
            return true;
        }
        return true;
    }

    /* renamed from: i0 */
    public void m17107i0(int i, int i2, AbstractC2256p0 abstractC2256p0) {
        this.f10591g.mo17328f(20, i, i2, abstractC2256p0).sendToTarget();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2209b0.AbstractC2210a
    /* renamed from: k */
    public void mo17103k(AbstractC2209b0 abstractC2209b0) {
        this.f10591g.mo17325i(8, abstractC2209b0).sendToTarget();
    }

    @Override // p063c.p118i.p119a.p120a.C2307n0.AbstractC2308a
    public void onPlaybackParametersChanged(C2066j1 c2066j1) {
        this.f10591g.mo17325i(16, c2066j1).sendToTarget();
    }

    /* renamed from: v0 */
    public void m17078v0(AbstractC2539y1 abstractC2539y1, int i, long j) {
        this.f10591g.mo17325i(3, new C2512h(abstractC2539y1, i, j)).sendToTarget();
    }

    /* renamed from: x */
    public Looper m17075x() {
        return this.f10593i;
    }
}
