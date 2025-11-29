package p063c.p118i.p119a.p120a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.upstream.AbstractC4503h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p063c.p118i.p119a.p120a.AbstractC2479q1;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.C1764g1;
import p063c.p118i.p119a.p120a.C2289n0;
import p063c.p118i.p119a.p120a.C2291n1;
import p063c.p118i.p119a.p120a.p121b2.C1610d1;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2238p0;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2399h;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2410n;
import p063c.p118i.p119a.p120a.p164o2.C2412o;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2434h;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2461r;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2454n0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p182b.p183a.AbstractC2635k;
import p063c.p118i.p182b.p184b.AbstractC2716q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.s0 */
/* loaded from: classes.dex */
public final class C2486s0 implements Handler.Callback, AbstractC2191b0.AbstractC2192a, AbstractC2410n.AbstractC2411a, C1764g1.AbstractC1768d, C2289n0.AbstractC2290a, C2291n1.AbstractC2292a {

    /* renamed from: A */
    private boolean f10564A;

    /* renamed from: B */
    private boolean f10565B;

    /* renamed from: C */
    private boolean f10566C;

    /* renamed from: D */
    private int f10567D;

    /* renamed from: G */
    private boolean f10568G;

    /* renamed from: H */
    private boolean f10569H;

    /* renamed from: I */
    private boolean f10570I;

    /* renamed from: J */
    private boolean f10571J;

    /* renamed from: K */
    private int f10572K;

    /* renamed from: L */
    private C2494h f10573L;

    /* renamed from: M */
    private long f10574M;

    /* renamed from: N */
    private int f10575N;

    /* renamed from: O */
    private boolean f10576O;

    /* renamed from: P */
    private C2414p0 f10577P;

    /* renamed from: Q */
    private long f10578Q;

    /* renamed from: a */
    private final AbstractC2479q1[] f10579a;

    /* renamed from: b */
    private final AbstractC2495s1[] f10580b;

    /* renamed from: c */
    private final AbstractC2410n f10581c;

    /* renamed from: d */
    private final C2412o f10582d;

    /* renamed from: e */
    private final AbstractC2526z0 f10583e;

    /* renamed from: f */
    private final AbstractC4503h f10584f;

    /* renamed from: g */
    private final AbstractC2461r f10585g;

    /* renamed from: h */
    private final HandlerThread f10586h;

    /* renamed from: i */
    private final Looper f10587i;

    /* renamed from: j */
    private final AbstractC2521y1.C2524c f10588j;

    /* renamed from: k */
    private final AbstractC2521y1.C2523b f10589k;

    /* renamed from: l */
    private final long f10590l;

    /* renamed from: m */
    private final boolean f10591m;

    /* renamed from: n */
    private final C2289n0 f10592n;

    /* renamed from: o */
    private final ArrayList<C2490d> f10593o;

    /* renamed from: p */
    private final AbstractC2434h f10594p;

    /* renamed from: q */
    private final AbstractC2492f f10595q;

    /* renamed from: r */
    private final C1740e1 f10596r;

    /* renamed from: s */
    private final C1764g1 f10597s;

    /* renamed from: t */
    private final AbstractC2520y0 f10598t;

    /* renamed from: u */
    private final long f10599u;

    /* renamed from: v */
    private C2506v1 f10600v;

    /* renamed from: w */
    private C1839i1 f10601w;

    /* renamed from: x */
    private C2491e f10602x;

    /* renamed from: y */
    private boolean f10603y;

    /* renamed from: z */
    private boolean f10604z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.a.s0$a */
    /* loaded from: classes.dex */
    public class C2487a implements AbstractC2479q1.AbstractC2480a {
        C2487a() {
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2479q1.AbstractC2480a
        /* renamed from: a */
        public void mo8996a() {
            C2486s0.this.f10585g.mo8939e(2);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2479q1.AbstractC2480a
        /* renamed from: b */
        public void mo8997b(long j) {
            if (j >= 2000) {
                C2486s0.this.f10570I = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.s0$b */
    /* loaded from: classes.dex */
    public static final class C2488b {

        /* renamed from: a */
        private final List<C1764g1.C1767c> f10606a;

        /* renamed from: b */
        private final AbstractC2238p0 f10607b;

        /* renamed from: c */
        private final int f10608c;

        /* renamed from: d */
        private final long f10609d;

        private C2488b(List<C1764g1.C1767c> list, AbstractC2238p0 abstractC2238p0, int i, long j) {
            this.f10606a = list;
            this.f10607b = abstractC2238p0;
            this.f10608c = i;
            this.f10609d = j;
        }

        /* synthetic */ C2488b(List list, AbstractC2238p0 abstractC2238p0, int i, long j, C2487a c2487a) {
            this(list, abstractC2238p0, i, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.s0$c */
    /* loaded from: classes.dex */
    public static class C2489c {

        /* renamed from: a */
        public final int f10610a;

        /* renamed from: b */
        public final int f10611b;

        /* renamed from: c */
        public final int f10612c;

        /* renamed from: d */
        public final AbstractC2238p0 f10613d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.s0$d */
    /* loaded from: classes.dex */
    public static final class C2490d implements Comparable<C2490d> {

        /* renamed from: a */
        public final C2291n1 f10614a;

        /* renamed from: b */
        public int f10615b;

        /* renamed from: c */
        public long f10616c;

        /* renamed from: d */
        public Object f10617d;

        public C2490d(C2291n1 c2291n1) {
            this.f10614a = c2291n1;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2490d c2490d) {
            Object obj = this.f10617d;
            if ((obj == null) != (c2490d.f10617d == null)) {
                return obj != null ? -1 : 1;
            } else if (obj == null) {
                return 0;
            } else {
                int i = this.f10615b - c2490d.f10615b;
                return i != 0 ? i : C2458p0.m11974o(this.f10616c, c2490d.f10616c);
            }
        }

        /* renamed from: b */
        public void mo9027b(int i, long j, Object obj) {
            this.f10615b = i;
            this.f10616c = j;
            this.f10617d = obj;
        }
    }

    /* renamed from: c.i.a.a.s0$e */
    /* loaded from: classes.dex */
    public static final class C2491e {

        /* renamed from: a */
        private boolean f10618a;

        /* renamed from: b */
        public C1839i1 f10619b;

        /* renamed from: c */
        public int f10620c;

        /* renamed from: d */
        public boolean f10621d;

        /* renamed from: e */
        public int f10622e;

        /* renamed from: f */
        public boolean f10623f;

        /* renamed from: g */
        public int f10624g;

        public C2491e(C1839i1 c1839i1) {
            this.f10619b = c1839i1;
        }

        /* renamed from: b */
        public void mo9029b(int i) {
            this.f10618a |= i > 0;
            this.f10620c += i;
        }

        /* renamed from: c */
        public void mo9030c(int i) {
            this.f10618a = true;
            this.f10623f = true;
            this.f10624g = i;
        }

        /* renamed from: d */
        public void mo9031d(C1839i1 c1839i1) {
            this.f10618a |= this.f10619b != c1839i1;
            this.f10619b = c1839i1;
        }

        /* renamed from: e */
        public void mo9032e(int i) {
            boolean z = true;
            if (!this.f10621d || this.f10622e == 4) {
                this.f10618a = true;
                this.f10621d = true;
                this.f10622e = i;
                return;
            }
            if (i != 4) {
                z = false;
            }
            C2427f.m11762a(z);
        }
    }

    /* renamed from: c.i.a.a.s0$f */
    /* loaded from: classes.dex */
    public interface AbstractC2492f {
        /* renamed from: a */
        void mo8713a(C2491e c2491e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.s0$g */
    /* loaded from: classes.dex */
    public static final class C2493g {

        /* renamed from: a */
        public final AbstractC2198e0.C2199a f10625a;

        /* renamed from: b */
        public final long f10626b;

        /* renamed from: c */
        public final long f10627c;

        /* renamed from: d */
        public final boolean f10628d;

        /* renamed from: e */
        public final boolean f10629e;

        /* renamed from: f */
        public final boolean f10630f;

        public C2493g(AbstractC2198e0.C2199a c2199a, long j, long j2, boolean z, boolean z2, boolean z3) {
            this.f10625a = c2199a;
            this.f10626b = j;
            this.f10627c = j2;
            this.f10628d = z;
            this.f10629e = z2;
            this.f10630f = z3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.s0$h */
    /* loaded from: classes.dex */
    public static final class C2494h {

        /* renamed from: a */
        public final AbstractC2521y1 f10631a;

        /* renamed from: b */
        public final int f10632b;

        /* renamed from: c */
        public final long f10633c;

        public C2494h(AbstractC2521y1 abstractC2521y1, int i, long j) {
            this.f10631a = abstractC2521y1;
            this.f10632b = i;
            this.f10633c = j;
        }
    }

    public C2486s0(AbstractC2479q1[] abstractC2479q1Arr, AbstractC2410n abstractC2410n, C2412o c2412o, AbstractC2526z0 abstractC2526z0, AbstractC4503h abstractC4503h, int i, boolean z, C1610d1 c1610d1, C2506v1 c2506v1, AbstractC2520y0 abstractC2520y0, long j, boolean z2, Looper looper, AbstractC2434h abstractC2434h, AbstractC2492f abstractC2492f) {
        this.f10595q = abstractC2492f;
        this.f10579a = abstractC2479q1Arr;
        this.f10581c = abstractC2410n;
        this.f10582d = c2412o;
        this.f10583e = abstractC2526z0;
        this.f10584f = abstractC4503h;
        this.f10567D = i;
        this.f10568G = z;
        this.f10600v = c2506v1;
        this.f10598t = abstractC2520y0;
        this.f10599u = j;
        this.f10578Q = j;
        this.f10604z = z2;
        this.f10594p = abstractC2434h;
        this.f10590l = abstractC2526z0.mo8218b();
        this.f10591m = abstractC2526z0.mo8217a();
        C1839i1 m8819k = C1839i1.m8819k(c2412o);
        this.f10601w = m8819k;
        this.f10602x = new C2491e(m8819k);
        this.f10580b = new AbstractC2495s1[abstractC2479q1Arr.length];
        for (int i2 = 0; i2 < abstractC2479q1Arr.length; i2++) {
            abstractC2479q1Arr[i2].mo7573l(i2);
            this.f10580b[i2] = abstractC2479q1Arr[i2].mo7571i();
        }
        this.f10592n = new C2289n0(this, abstractC2434h);
        this.f10593o = new ArrayList<>();
        this.f10588j = new AbstractC2521y1.C2524c();
        this.f10589k = new AbstractC2521y1.C2523b();
        abstractC2410n.mo8823b(this, abstractC4503h);
        this.f10576O = true;
        Handler handler = new Handler(looper);
        this.f10596r = new C1740e1(c1610d1, handler);
        this.f10597s = new C1764g1(this, c1610d1, handler);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f10586h = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f10587i = looper2;
        this.f10585g = abstractC2434h.mo8924b(looper2, this);
    }

    /* renamed from: A */
    private void m12210A(AbstractC2191b0 abstractC2191b0) {
        if (!this.f10596r.mo7371t(abstractC2191b0)) {
            return;
        }
        this.f10596r.mo7373x(this.f10574M);
        m12234P();
    }

    /* renamed from: A0 */
    private void m12211A0(C2291n1 c2291n1) {
        if (c2291n1.mo8558e() == -9223372036854775807L) {
            m12213B0(c2291n1);
        } else if (this.f10601w.f7949b.mo9122q()) {
            this.f10593o.add(new C2490d(c2291n1));
        } else {
            C2490d c2490d = new C2490d(c2291n1);
            AbstractC2521y1 abstractC2521y1 = this.f10601w.f7949b;
            if (!m12286p0(c2490d, abstractC2521y1, abstractC2521y1, this.f10567D, this.f10568G, this.f10588j, this.f10589k)) {
                c2291n1.mo8564k(false);
                return;
            }
            this.f10593o.add(c2490d);
            Collections.sort(this.f10593o);
        }
    }

    /* renamed from: B */
    private void m12212B(boolean z) {
        C1662c1 mo7366i = this.f10596r.mo7366i();
        AbstractC2198e0.C2199a c2199a = mo7366i == null ? this.f10601w.f7950c : mo7366i.f7359f.f7670a;
        boolean z2 = !this.f10601w.f7958k.equals(c2199a);
        if (z2) {
            this.f10601w = this.f10601w.mo7595b(c2199a);
        }
        C1839i1 c1839i1 = this.f10601w;
        c1839i1.f7964q = mo7366i == null ? c1839i1.f7966s : mo7366i.mo7135i();
        this.f10601w.f7965r = m12301y();
        if ((z2 || z) && mo7366i != null && mo7366i.f7357d) {
            m12270h1(mo7366i.mo7140n(), mo7366i.mo7141o());
        }
    }

    /* renamed from: B0 */
    private void m12213B0(C2291n1 c2291n1) {
        if (c2291n1.mo8556c() != this.f10587i) {
            this.f10585g.mo8943i(15, c2291n1).sendToTarget();
            return;
        }
        m12268h(c2291n1);
        int i = this.f10601w.f7952e;
        if (i != 3 && i != 2) {
            return;
        }
        this.f10585g.mo8939e(2);
    }

    /* renamed from: C */
    private void m12214C(AbstractC2521y1 abstractC2521y1) {
        C2494h c2494h;
        C2493g m12290r0 = m12290r0(abstractC2521y1, this.f10601w, this.f10573L, this.f10596r, this.f10567D, this.f10568G, this.f10588j, this.f10589k);
        AbstractC2198e0.C2199a c2199a = m12290r0.f10625a;
        long j = m12290r0.f10627c;
        boolean z = m12290r0.f10628d;
        long j2 = m12290r0.f10626b;
        boolean z2 = !this.f10601w.f7950c.equals(c2199a) || j2 != this.f10601w.f7966s;
        long j3 = -9223372036854775807L;
        try {
            if (m12290r0.f10629e) {
                if (this.f10601w.f7952e != 1) {
                    m12243U0(4);
                }
                m12277l0(false, false, false, true);
            }
            try {
                if (!z2) {
                    if (!this.f10596r.mo7359E(abstractC2521y1, this.f10574M, m12297v())) {
                        m12299w0(false);
                    }
                } else if (!abstractC2521y1.mo9122q()) {
                    for (C1662c1 mo7368n = this.f10596r.mo7368n(); mo7368n != null; mo7368n = mo7368n.mo7136j()) {
                        if (mo7368n.f7359f.f7670a.equals(c2199a)) {
                            mo7368n.f7359f = this.f10596r.mo7370p(abstractC2521y1, mo7368n.f7359f);
                        }
                    }
                    j2 = m12302y0(c2199a, j2, z);
                }
                C1839i1 c1839i1 = this.f10601w;
                AbstractC2521y1 abstractC2521y12 = c1839i1.f7949b;
                AbstractC2198e0.C2199a c2199a2 = c1839i1.f7950c;
                if (m12290r0.f10630f) {
                    j3 = j2;
                }
                m12267g1(abstractC2521y1, c2199a, abstractC2521y12, c2199a2, j3);
                if (z2 || j != this.f10601w.f7951d) {
                    this.f10601w = m12222G(c2199a, j2, j);
                }
                m12280m0();
                m12288q0(abstractC2521y1, this.f10601w.f7949b);
                this.f10601w = this.f10601w.mo7603j(abstractC2521y1);
                if (!abstractC2521y1.mo9122q()) {
                    this.f10573L = null;
                }
                m12212B(false);
            } catch (Throwable th) {
                th = th;
                c2494h = null;
                C1839i1 c1839i12 = this.f10601w;
                AbstractC2521y1 abstractC2521y13 = c1839i12.f7949b;
                AbstractC2198e0.C2199a c2199a3 = c1839i12.f7950c;
                if (m12290r0.f10630f) {
                    j3 = j2;
                }
                C2494h c2494h2 = c2494h;
                m12267g1(abstractC2521y1, c2199a, abstractC2521y13, c2199a3, j3);
                if (z2 || j != this.f10601w.f7951d) {
                    this.f10601w = m12222G(c2199a, j2, j);
                }
                m12280m0();
                m12288q0(abstractC2521y1, this.f10601w.f7949b);
                this.f10601w = this.f10601w.mo7603j(abstractC2521y1);
                if (!abstractC2521y1.mo9122q()) {
                    this.f10573L = c2494h2;
                }
                m12212B(false);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            c2494h = null;
        }
    }

    /* renamed from: C0 */
    private void m12215C0(final C2291n1 c2291n1) {
        Looper mo8556c = c2291n1.mo8556c();
        if (mo8556c.getThread().isAlive()) {
            this.f10594p.mo8924b(mo8556c, null).mo8936b(new Runnable() { // from class: c.i.a.a.y
                @Override // java.lang.Runnable
                public final void run() {
                    C2486s0.this.mo9015O(c2291n1);
                }
            });
            return;
        }
        C2467u.m12054h("TAG", "Trying to send message on a dead thread.");
        c2291n1.mo8564k(false);
    }

    /* renamed from: D */
    private void m12216D(AbstractC2191b0 abstractC2191b0) {
        if (!this.f10596r.mo7371t(abstractC2191b0)) {
            return;
        }
        C1662c1 mo7366i = this.f10596r.mo7366i();
        mo7366i.mo7142p(this.f10592n.mo7173c().f9031b, this.f10601w.f7949b);
        m12270h1(mo7366i.mo7140n(), mo7366i.mo7141o());
        if (mo7366i == this.f10596r.mo7368n()) {
            m12282n0(mo7366i.f7359f.f7671b);
            m12283o();
            C1839i1 c1839i1 = this.f10601w;
            this.f10601w = m12222G(c1839i1.f7950c, mo7366i.f7359f.f7671b, c1839i1.f7951d);
        }
        m12234P();
    }

    /* renamed from: D0 */
    private void m12217D0() {
        AbstractC2479q1[] abstractC2479q1Arr;
        for (AbstractC2479q1 abstractC2479q1 : this.f10579a) {
            if (abstractC2479q1.mo7576q() != null) {
                abstractC2479q1.mo7570h();
            }
        }
    }

    /* renamed from: E */
    private void m12218E(C2048j1 c2048j1, float f, boolean z, boolean z2) {
        AbstractC2479q1[] abstractC2479q1Arr;
        if (z) {
            if (z2) {
                this.f10602x.mo9029b(1);
            }
            this.f10601w = this.f10601w.mo7600g(c2048j1);
        }
        m12275k1(c2048j1.f9031b);
        for (AbstractC2479q1 abstractC2479q1 : this.f10579a) {
            if (abstractC2479q1 != null) {
                abstractC2479q1.mo7572k(f, c2048j1.f9031b);
            }
        }
    }

    /* renamed from: E0 */
    private void m12219E0(boolean z, AtomicBoolean atomicBoolean) {
        AbstractC2479q1[] abstractC2479q1Arr;
        if (this.f10569H != z) {
            this.f10569H = z;
            if (!z) {
                for (AbstractC2479q1 abstractC2479q1 : this.f10579a) {
                    if (!m12227J(abstractC2479q1)) {
                        abstractC2479q1.reset();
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
    private void m12220F(C2048j1 c2048j1, boolean z) {
        m12218E(c2048j1, c2048j1.f9031b, true, z);
    }

    /* renamed from: F0 */
    private void m12221F0(C2488b c2488b) {
        this.f10602x.mo9029b(1);
        if (c2488b.f10608c != -1) {
            this.f10573L = new C2494h(new C2379o1(c2488b.f10606a, c2488b.f10607b), c2488b.f10608c, c2488b.f10609d);
        }
        m12214C(this.f10597s.mo7439C(c2488b.f10606a, c2488b.f10607b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: G */
    private C1839i1 m12222G(AbstractC2198e0.C2199a c2199a, long j, long j2) {
        List list;
        C2247s0 c2247s0;
        C2412o c2412o;
        this.f10576O = this.f10576O || j != this.f10601w.f7966s || !c2199a.equals(this.f10601w.f7950c);
        m12280m0();
        C1839i1 c1839i1 = this.f10601w;
        C2247s0 c2247s02 = c1839i1.f7955h;
        C2412o c2412o2 = c1839i1.f7956i;
        List list2 = c1839i1.f7957j;
        if (this.f10597s.mo7445r()) {
            C1662c1 mo7368n = this.f10596r.mo7368n();
            C2247s0 mo7140n = mo7368n == null ? C2247s0.f9633a : mo7368n.mo7140n();
            C2412o mo7141o = mo7368n == null ? this.f10582d : mo7368n.mo7141o();
            List m12289r = m12289r(mo7141o.f10376c);
            if (mo7368n != null) {
                C1732d1 c1732d1 = mo7368n.f7359f;
                if (c1732d1.f7672c != j2) {
                    mo7368n.f7359f = c1732d1.mo7348a(j2);
                }
            }
            c2247s0 = mo7140n;
            c2412o = mo7141o;
            list = m12289r;
        } else if (!c2199a.equals(this.f10601w.f7950c)) {
            c2247s0 = C2247s0.f9633a;
            c2412o = this.f10582d;
            list = AbstractC2716q.m13328p();
        } else {
            list = list2;
            c2247s0 = c2247s02;
            c2412o = c2412o2;
        }
        return this.f10601w.mo7596c(c2199a, j, j2, m12301y(), c2247s0, c2412o, list);
    }

    /* renamed from: H */
    private boolean m12223H() {
        C1662c1 mo7369o = this.f10596r.mo7369o();
        if (!mo7369o.f7357d) {
            return false;
        }
        int i = 0;
        while (true) {
            AbstractC2479q1[] abstractC2479q1Arr = this.f10579a;
            if (i >= abstractC2479q1Arr.length) {
                return true;
            }
            AbstractC2479q1 abstractC2479q1 = abstractC2479q1Arr[i];
            AbstractC2231n0 abstractC2231n0 = mo7369o.f7356c[i];
            if (abstractC2479q1.mo7576q() != abstractC2231n0 || (abstractC2231n0 != null && !abstractC2479q1.mo7566f())) {
                break;
            }
            i++;
        }
        return false;
    }

    /* renamed from: H0 */
    private void m12224H0(boolean z) {
        if (z == this.f10571J) {
            return;
        }
        this.f10571J = z;
        C1839i1 c1839i1 = this.f10601w;
        int i = c1839i1.f7952e;
        if (z || i == 4 || i == 1) {
            this.f10601w = c1839i1.mo7597d(z);
        } else {
            this.f10585g.mo8939e(2);
        }
    }

    /* renamed from: I */
    private boolean m12225I() {
        C1662c1 mo7366i = this.f10596r.mo7366i();
        return (mo7366i == null || mo7366i.mo7137k() == Long.MIN_VALUE) ? false : true;
    }

    /* renamed from: I0 */
    private void m12226I0(boolean z) {
        this.f10604z = z;
        m12280m0();
        if (!this.f10564A || this.f10596r.mo7369o() == this.f10596r.mo7368n()) {
            return;
        }
        m12299w0(true);
        m12212B(false);
    }

    /* renamed from: J */
    private static boolean m12227J(AbstractC2479q1 abstractC2479q1) {
        return abstractC2479q1.getState() != 0;
    }

    /* renamed from: K */
    private boolean m12228K() {
        C1662c1 mo7368n = this.f10596r.mo7368n();
        long j = mo7368n.f7359f.f7674e;
        return mo7368n.f7357d && (j == -9223372036854775807L || this.f10601w.f7966s < j || !m12249X0());
    }

    /* renamed from: K0 */
    private void m12229K0(boolean z, int i, boolean z2, int i2) {
        this.f10602x.mo9029b(z2 ? 1 : 0);
        this.f10602x.mo9030c(i2);
        this.f10601w = this.f10601w.mo7598e(z, i);
        this.f10565B = false;
        m12254a0(z);
        if (!m12249X0()) {
            m12262e1();
            m12273j1();
            return;
        }
        int i3 = this.f10601w.f7952e;
        if (i3 == 3) {
            m12257b1();
        } else if (i3 != 2) {
            return;
        }
        this.f10585g.mo8939e(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public /* synthetic */ Boolean mo9013M() {
        return Boolean.valueOf(this.f10603y);
    }

    /* renamed from: M0 */
    private void m12231M0(C2048j1 c2048j1) {
        this.f10592n.mo7174d(c2048j1);
        m12220F(this.f10592n.mo7173c(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public /* synthetic */ void mo9015O(C2291n1 c2291n1) {
        try {
            m12268h(c2291n1);
        } catch (C2414p0 e) {
            C2467u.m12050d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }

    /* renamed from: O0 */
    private void m12233O0(int i) {
        this.f10567D = i;
        if (!this.f10596r.mo7360F(this.f10601w.f7949b, i)) {
            m12299w0(true);
        }
        m12212B(false);
    }

    /* renamed from: P */
    private void m12234P() {
        boolean m12247W0 = m12247W0();
        this.f10566C = m12247W0;
        if (m12247W0) {
            this.f10596r.mo7366i().mo7134d(this.f10574M);
        }
        m12264f1();
    }

    /* renamed from: Q */
    private void m12235Q() {
        this.f10602x.mo9031d(this.f10601w);
        if (this.f10602x.f10618a) {
            this.f10595q.mo8713a(this.f10602x);
            this.f10602x = new C2491e(this.f10601w);
        }
    }

    /* renamed from: Q0 */
    private void m12236Q0(C2506v1 c2506v1) {
        this.f10600v = c2506v1;
    }

    /* renamed from: R */
    private boolean m12237R(long j, long j2) {
        if (!this.f10571J || !this.f10570I) {
            m12296u0(j, j2);
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
        r3 = r7.f10593o.get(r1 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0045, code lost:
        if (r3 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0047, code lost:
        r4 = r3.f10615b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
        if (r4 > r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        if (r4 != r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
        if (r3.f10616c <= r8) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
        r1 = r1 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
        if (r1 <= 0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
        if (r1 >= r7.f10593o.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
        r3 = r7.f10593o.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
        if (r3 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
        if (r3.f10617d == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
        r4 = r3.f10615b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
        if (r4 < r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:
        if (r4 != r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
        if (r3.f10616c > r8) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007c, code lost:
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
        if (r1 >= r7.f10593o.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0087, code lost:
        if (r3 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
        if (r3.f10617d == null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
        if (r3.f10615b != r0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0091, code lost:
        r4 = r3.f10616c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0095, code lost:
        if (r4 <= r8) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0099, code lost:
        if (r4 > r10) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009b, code lost:
        m12213B0(r3.f10614a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a6, code lost:
        if (r3.f10614a.mo8555b() != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ae, code lost:
        if (r3.f10614a.mo8563j() == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b1, code lost:
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bf, code lost:
        if (r1 >= r7.f10593o.size()) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ca, code lost:
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c1, code lost:
        r3 = r7.f10593o.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b4, code lost:
        r7.f10593o.remove(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00cc, code lost:
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d3, code lost:
        if (r3.f10614a.mo8555b() != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e2, code lost:
        throw r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00dd, code lost:
        r7.f10593o.remove(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e3, code lost:
        r7.f10575N = r1;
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
    private void m12238S(long j, long j2) {
        if (this.f10593o.isEmpty() || this.f10601w.f7950c.mo8295b()) {
            return;
        }
        if (this.f10576O) {
            j--;
            this.f10576O = false;
        }
        C1839i1 c1839i1 = this.f10601w;
        int mo7335b = c1839i1.f7949b.mo7335b(c1839i1.f7950c.f9413a);
        int min = Math.min(this.f10575N, this.f10593o.size());
    }

    /* renamed from: S0 */
    private void m12239S0(boolean z) {
        this.f10568G = z;
        if (!this.f10596r.mo7361G(this.f10601w.f7949b, z)) {
            m12299w0(true);
        }
        m12212B(false);
    }

    /* renamed from: T */
    private void m12240T() {
        C1732d1 mo7367m;
        this.f10596r.mo7373x(this.f10574M);
        if (this.f10596r.mo7358C() && (mo7367m = this.f10596r.mo7367m(this.f10574M, this.f10601w)) != null) {
            C1662c1 mo7365f = this.f10596r.mo7365f(this.f10580b, this.f10581c, this.f10583e.mo8223g(), this.f10597s, mo7367m, this.f10582d);
            mo7365f.f7354a.mo8288q(this, mo7367m.f7671b);
            if (this.f10596r.mo7368n() == mo7365f) {
                m12282n0(mo7365f.mo7139m());
            }
            m12212B(false);
        }
        if (!this.f10566C) {
            m12234P();
            return;
        }
        this.f10566C = m12225I();
        m12264f1();
    }

    /* renamed from: T0 */
    private void m12241T0(AbstractC2238p0 abstractC2238p0) {
        this.f10602x.mo9029b(1);
        m12214C(this.f10597s.mo7440D(abstractC2238p0));
    }

    /* renamed from: U */
    private void m12242U() {
        boolean z = false;
        while (m12245V0()) {
            if (z) {
                m12235Q();
            }
            C1662c1 mo7368n = this.f10596r.mo7368n();
            C1662c1 mo7362a = this.f10596r.mo7362a();
            C1732d1 c1732d1 = mo7362a.f7359f;
            this.f10601w = m12222G(c1732d1.f7670a, c1732d1.f7671b, c1732d1.f7672c);
            this.f10602x.mo9032e(mo7368n.f7359f.f7675f ? 0 : 3);
            AbstractC2521y1 abstractC2521y1 = this.f10601w.f7949b;
            m12267g1(abstractC2521y1, mo7362a.f7359f.f7670a, abstractC2521y1, mo7368n.f7359f.f7670a, -9223372036854775807L);
            m12280m0();
            m12273j1();
            z = true;
        }
    }

    /* renamed from: U0 */
    private void m12243U0(int i) {
        C1839i1 c1839i1 = this.f10601w;
        if (c1839i1.f7952e != i) {
            this.f10601w = c1839i1.mo7601h(i);
        }
    }

    /* renamed from: V */
    private void m12244V() {
        C1662c1 mo7369o = this.f10596r.mo7369o();
        if (mo7369o == null) {
            return;
        }
        int i = 0;
        if (mo7369o.mo7136j() != null && !this.f10564A) {
            if (!m12223H()) {
                return;
            }
            if (!mo7369o.mo7136j().f7357d && this.f10574M < mo7369o.mo7136j().mo7139m()) {
                return;
            }
            C2412o mo7141o = mo7369o.mo7141o();
            C1662c1 mo7363b = this.f10596r.mo7363b();
            C2412o mo7141o2 = mo7363b.mo7141o();
            if (mo7363b.f7357d && mo7363b.f7354a.mo8287p() != -9223372036854775807L) {
                m12217D0();
                return;
            }
            for (int i2 = 0; i2 < this.f10579a.length; i2++) {
                boolean mo8828c = mo7141o.mo8828c(i2);
                boolean mo8828c2 = mo7141o2.mo8828c(i2);
                if (mo8828c && !this.f10579a[i2].mo7583u()) {
                    boolean z = this.f10580b[i2].getTrackType() == 7;
                    C2498t1 c2498t1 = mo7141o.f10375b[i2];
                    C2498t1 c2498t12 = mo7141o2.f10375b[i2];
                    if (!mo8828c2 || !c2498t12.equals(c2498t1) || z) {
                        this.f10579a[i2].mo7570h();
                    }
                }
            }
        } else if (mo7369o.f7359f.f7677h || this.f10564A) {
            while (true) {
                AbstractC2479q1[] abstractC2479q1Arr = this.f10579a;
                if (i >= abstractC2479q1Arr.length) {
                    return;
                }
                AbstractC2479q1 abstractC2479q1 = abstractC2479q1Arr[i];
                AbstractC2231n0 abstractC2231n0 = mo7369o.f7356c[i];
                if (abstractC2231n0 != null && abstractC2479q1.mo7576q() == abstractC2231n0 && abstractC2479q1.mo7566f()) {
                    abstractC2479q1.mo7570h();
                }
                i++;
            }
        }
    }

    /* renamed from: V0 */
    private boolean m12245V0() {
        C1662c1 mo7368n;
        C1662c1 mo7136j;
        return m12249X0() && !this.f10564A && (mo7368n = this.f10596r.mo7368n()) != null && (mo7136j = mo7368n.mo7136j()) != null && this.f10574M >= mo7136j.mo7139m() && mo7136j.f7360g;
    }

    /* renamed from: W */
    private void m12246W() {
        C1662c1 mo7369o = this.f10596r.mo7369o();
        if (mo7369o == null || this.f10596r.mo7368n() == mo7369o || mo7369o.f7360g || !m12272j0()) {
            return;
        }
        m12283o();
    }

    /* renamed from: W0 */
    private boolean m12247W0() {
        if (!m12225I()) {
            return false;
        }
        C1662c1 mo7366i = this.f10596r.mo7366i();
        return this.f10583e.mo8222f(mo7366i == this.f10596r.mo7368n() ? mo7366i.mo7149y(this.f10574M) : mo7366i.mo7149y(this.f10574M) - mo7366i.f7359f.f7671b, m12303z(mo7366i.mo7137k()), this.f10592n.mo7173c().f9031b);
    }

    /* renamed from: X */
    private void m12248X() {
        m12214C(this.f10597s.mo7443h());
    }

    /* renamed from: X0 */
    private boolean m12249X0() {
        C1839i1 c1839i1 = this.f10601w;
        return c1839i1.f7959l && c1839i1.f7960m == 0;
    }

    /* renamed from: Y */
    private void m12250Y(C2489c c2489c) {
        this.f10602x.mo9029b(1);
        m12214C(this.f10597s.mo7447v(c2489c.f10610a, c2489c.f10611b, c2489c.f10612c, c2489c.f10613d));
    }

    /* renamed from: Y0 */
    private boolean m12251Y0(boolean z) {
        if (this.f10572K == 0) {
            return m12228K();
        }
        if (!z) {
            return false;
        }
        C1839i1 c1839i1 = this.f10601w;
        if (!c1839i1.f7954g) {
            return true;
        }
        long mo8199c = m12253Z0(c1839i1.f7949b, this.f10596r.mo7368n().f7359f.f7670a) ? this.f10598t.mo8199c() : -9223372036854775807L;
        C1662c1 mo7366i = this.f10596r.mo7366i();
        return (mo7366i.mo7143q() && mo7366i.f7359f.f7677h) || (mo7366i.f7359f.f7670a.mo8295b() && !mo7366i.f7357d) || this.f10583e.mo8221e(m12301y(), this.f10592n.mo7173c().f9031b, this.f10565B, mo8199c);
    }

    /* renamed from: Z */
    private void m12252Z() {
        AbstractC2399h[] abstractC2399hArr;
        for (C1662c1 mo7368n = this.f10596r.mo7368n(); mo7368n != null; mo7368n = mo7368n.mo7136j()) {
            for (AbstractC2399h abstractC2399h : mo7368n.mo7141o().f10376c) {
                if (abstractC2399h != null) {
                    abstractC2399h.mo8754r();
                }
            }
        }
    }

    /* renamed from: Z0 */
    private boolean m12253Z0(AbstractC2521y1 abstractC2521y1, AbstractC2198e0.C2199a c2199a) {
        if (c2199a.mo8295b() || abstractC2521y1.mo9122q()) {
            return false;
        }
        abstractC2521y1.mo9121n(abstractC2521y1.mo7339h(c2199a.f9413a, this.f10589k).f10800c, this.f10588j);
        if (!this.f10588j.mo9148f()) {
            return false;
        }
        AbstractC2521y1.C2524c c2524c = this.f10588j;
        return c2524c.f10814k && c2524c.f10811h != -9223372036854775807L;
    }

    /* renamed from: a0 */
    private void m12254a0(boolean z) {
        AbstractC2399h[] abstractC2399hArr;
        for (C1662c1 mo7368n = this.f10596r.mo7368n(); mo7368n != null; mo7368n = mo7368n.mo7136j()) {
            for (AbstractC2399h abstractC2399h : mo7368n.mo7141o().f10376c) {
                if (abstractC2399h != null) {
                    abstractC2399h.mo8746f(z);
                }
            }
        }
    }

    /* renamed from: a1 */
    private static boolean m12255a1(C1839i1 c1839i1, AbstractC2521y1.C2523b c2523b, AbstractC2521y1.C2524c c2524c) {
        AbstractC2198e0.C2199a c2199a = c1839i1.f7950c;
        AbstractC2521y1 abstractC2521y1 = c1839i1.f7949b;
        return c2199a.mo8295b() || abstractC2521y1.mo9122q() || abstractC2521y1.mo9121n(abstractC2521y1.mo7339h(c2199a.f9413a, c2523b).f10800c, c2524c).f10817n;
    }

    /* renamed from: b0 */
    private void m12256b0() {
        AbstractC2399h[] abstractC2399hArr;
        for (C1662c1 mo7368n = this.f10596r.mo7368n(); mo7368n != null; mo7368n = mo7368n.mo7136j()) {
            for (AbstractC2399h abstractC2399h : mo7368n.mo7141o().f10376c) {
                if (abstractC2399h != null) {
                    abstractC2399h.mo8755s();
                }
            }
        }
    }

    /* renamed from: b1 */
    private void m12257b1() {
        AbstractC2479q1[] abstractC2479q1Arr;
        this.f10565B = false;
        this.f10592n.mo8550g();
        for (AbstractC2479q1 abstractC2479q1 : this.f10579a) {
            if (m12227J(abstractC2479q1)) {
                abstractC2479q1.start();
            }
        }
    }

    /* renamed from: d1 */
    private void m12259d1(boolean z, boolean z2) {
        m12277l0(z || !this.f10569H, false, true, false);
        this.f10602x.mo9029b(z2 ? 1 : 0);
        this.f10583e.mo8224h();
        m12243U0(1);
    }

    /* renamed from: e0 */
    private void m12261e0() {
        this.f10602x.mo9029b(1);
        m12277l0(false, false, false, true);
        this.f10583e.onPrepared();
        m12243U0(this.f10601w.f7949b.mo9122q() ? 4 : 2);
        this.f10597s.mo7448w(this.f10584f.mo15741c());
        this.f10585g.mo8939e(2);
    }

    /* renamed from: e1 */
    private void m12262e1() {
        AbstractC2479q1[] abstractC2479q1Arr;
        this.f10592n.mo8551h();
        for (AbstractC2479q1 abstractC2479q1 : this.f10579a) {
            if (m12227J(abstractC2479q1)) {
                m12287q(abstractC2479q1);
            }
        }
    }

    /* renamed from: f */
    private void m12263f(C2488b c2488b, int i) {
        this.f10602x.mo9029b(1);
        C1764g1 c1764g1 = this.f10597s;
        if (i == -1) {
            i = c1764g1.mo7444p();
        }
        m12214C(c1764g1.mo7441e(i, c2488b.f10606a, c2488b.f10607b));
    }

    /* renamed from: f1 */
    private void m12264f1() {
        C1662c1 mo7366i = this.f10596r.mo7366i();
        boolean z = this.f10566C || (mo7366i != null && mo7366i.f7354a.mo8281d());
        C1839i1 c1839i1 = this.f10601w;
        if (z != c1839i1.f7954g) {
            this.f10601w = c1839i1.mo7594a(z);
        }
    }

    /* renamed from: g */
    private void m12265g(C2414p0 c2414p0) {
        C2427f.m11762a(c2414p0.f10386h && c2414p0.f10379a == 1);
        try {
            m12299w0(true);
        } catch (Exception e) {
            c2414p0.addSuppressed(e);
            throw c2414p0;
        }
    }

    /* renamed from: g0 */
    private void m12266g0() {
        m12277l0(true, false, true, false);
        this.f10583e.mo8220d();
        m12243U0(1);
        this.f10586h.quit();
        synchronized (this) {
            this.f10603y = true;
            notifyAll();
        }
    }

    /* renamed from: g1 */
    private void m12267g1(AbstractC2521y1 abstractC2521y1, AbstractC2198e0.C2199a c2199a, AbstractC2521y1 abstractC2521y12, AbstractC2198e0.C2199a c2199a2, long j) {
        if (abstractC2521y1.mo9122q() || !m12253Z0(abstractC2521y1, c2199a)) {
            return;
        }
        abstractC2521y1.mo9121n(abstractC2521y1.mo7339h(c2199a.f9413a, this.f10589k).f10800c, this.f10588j);
        this.f10598t.mo8197a((C1585a1.C1591f) C2458p0.m11962i(this.f10588j.f10816m));
        if (j != -9223372036854775807L) {
            this.f10598t.mo8201e(m12295u(abstractC2521y1, c2199a.f9413a, j));
            return;
        }
        Object obj = this.f10588j.f10806c;
        Object obj2 = null;
        if (!abstractC2521y12.mo9122q()) {
            obj2 = abstractC2521y12.mo9121n(abstractC2521y12.mo7339h(c2199a2.f9413a, this.f10589k).f10800c, this.f10588j).f10806c;
        }
        if (C2458p0.m11948b(obj2, obj)) {
            return;
        }
        this.f10598t.mo8201e(-9223372036854775807L);
    }

    /* renamed from: h */
    private void m12268h(C2291n1 c2291n1) {
        if (c2291n1.mo8563j()) {
            return;
        }
        try {
            c2291n1.mo8559f().mo7180p(c2291n1.mo8561h(), c2291n1.mo8557d());
        } finally {
            c2291n1.mo8564k(true);
        }
    }

    /* renamed from: h0 */
    private void m12269h0(int i, int i2, AbstractC2238p0 abstractC2238p0) {
        this.f10602x.mo9029b(1);
        m12214C(this.f10597s.mo7438A(i, i2, abstractC2238p0));
    }

    /* renamed from: h1 */
    private void m12270h1(C2247s0 c2247s0, C2412o c2412o) {
        this.f10583e.mo8219c(this.f10579a, c2247s0, c2412o.f10376c);
    }

    /* renamed from: i1 */
    private void m12271i1() {
        if (this.f10601w.f7949b.mo9122q() || !this.f10597s.mo7445r()) {
            return;
        }
        m12240T();
        m12244V();
        m12246W();
        m12242U();
    }

    /* renamed from: j0 */
    private boolean m12272j0() {
        C1662c1 mo7369o = this.f10596r.mo7369o();
        C2412o mo7141o = mo7369o.mo7141o();
        int i = 0;
        boolean z = false;
        while (true) {
            AbstractC2479q1[] abstractC2479q1Arr = this.f10579a;
            if (i < abstractC2479q1Arr.length) {
                AbstractC2479q1 abstractC2479q1 = abstractC2479q1Arr[i];
                if (m12227J(abstractC2479q1)) {
                    boolean z2 = abstractC2479q1.mo7576q() != mo7369o.f7356c[i];
                    if (!mo7141o.mo8828c(i) || z2) {
                        if (!abstractC2479q1.mo7583u()) {
                            abstractC2479q1.mo7567g(m12293t(mo7141o.f10376c[i]), mo7369o.f7356c[i], mo7369o.mo7139m(), mo7369o.mo7138l());
                        } else if (abstractC2479q1.mo7172b()) {
                            m12276l(abstractC2479q1);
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
    private void m12273j1() {
        C1662c1 mo7368n = this.f10596r.mo7368n();
        if (mo7368n == null) {
            return;
        }
        long mo8287p = mo7368n.f7357d ? mo7368n.f7354a.mo8287p() : -9223372036854775807L;
        if (mo8287p != -9223372036854775807L) {
            m12282n0(mo8287p);
            if (mo8287p != this.f10601w.f7966s) {
                C1839i1 c1839i1 = this.f10601w;
                this.f10601w = m12222G(c1839i1.f7950c, mo8287p, c1839i1.f7951d);
                this.f10602x.mo9032e(4);
            }
        } else {
            long mo8552i = this.f10592n.mo8552i(mo7368n != this.f10596r.mo7369o());
            this.f10574M = mo8552i;
            long mo7149y = mo7368n.mo7149y(mo8552i);
            m12238S(this.f10601w.f7966s, mo7149y);
            this.f10601w.f7966s = mo7149y;
        }
        this.f10601w.f7964q = this.f10596r.mo7366i().mo7135i();
        this.f10601w.f7965r = m12301y();
        C1839i1 c1839i12 = this.f10601w;
        if (!c1839i12.f7959l || c1839i12.f7952e != 3 || !m12253Z0(c1839i12.f7949b, c1839i12.f7950c) || this.f10601w.f7961n.f9031b != 1.0f) {
            return;
        }
        float mo8198b = this.f10598t.mo8198b(m12291s(), m12301y());
        if (this.f10592n.mo7173c().f9031b == mo8198b) {
            return;
        }
        this.f10592n.mo7174d(this.f10601w.f7961n.mo7859b(mo8198b));
        m12218E(this.f10601w.f7961n, this.f10592n.mo7173c().f9031b, false, false);
    }

    /* renamed from: k0 */
    private void m12274k0() {
        float f = this.f10592n.mo7173c().f9031b;
        C1662c1 mo7369o = this.f10596r.mo7369o();
        boolean z = true;
        for (C1662c1 mo7368n = this.f10596r.mo7368n(); mo7368n != null && mo7368n.f7357d; mo7368n = mo7368n.mo7136j()) {
            C2412o mo7146v = mo7368n.mo7146v(f, this.f10601w.f7949b);
            int i = 0;
            if (!mo7146v.mo8826a(mo7368n.mo7141o())) {
                C1740e1 c1740e1 = this.f10596r;
                if (z) {
                    C1662c1 mo7368n2 = c1740e1.mo7368n();
                    boolean mo7374y = this.f10596r.mo7374y(mo7368n2);
                    boolean[] zArr = new boolean[this.f10579a.length];
                    long mo7133b = mo7368n2.mo7133b(mo7146v, this.f10601w.f7966s, mo7374y, zArr);
                    C1839i1 c1839i1 = this.f10601w;
                    C1839i1 m12222G = m12222G(c1839i1.f7950c, mo7133b, c1839i1.f7951d);
                    this.f10601w = m12222G;
                    if (m12222G.f7952e != 4 && mo7133b != m12222G.f7966s) {
                        this.f10602x.mo9032e(4);
                        m12282n0(mo7133b);
                    }
                    boolean[] zArr2 = new boolean[this.f10579a.length];
                    while (true) {
                        AbstractC2479q1[] abstractC2479q1Arr = this.f10579a;
                        if (i >= abstractC2479q1Arr.length) {
                            break;
                        }
                        AbstractC2479q1 abstractC2479q1 = abstractC2479q1Arr[i];
                        zArr2[i] = m12227J(abstractC2479q1);
                        AbstractC2231n0 abstractC2231n0 = mo7368n2.f7356c[i];
                        if (zArr2[i]) {
                            if (abstractC2231n0 != abstractC2479q1.mo7576q()) {
                                m12276l(abstractC2479q1);
                            } else if (zArr[i]) {
                                abstractC2479q1.mo7582t(this.f10574M);
                            }
                        }
                        i++;
                    }
                    m12285p(zArr2);
                } else {
                    c1740e1.mo7374y(mo7368n);
                    if (mo7368n.f7357d) {
                        mo7368n.mo7132a(mo7146v, Math.max(mo7368n.f7359f.f7671b, mo7368n.mo7149y(this.f10574M)), false);
                    }
                }
                m12212B(true);
                if (this.f10601w.f7952e == 4) {
                    return;
                }
                m12234P();
                m12273j1();
                this.f10585g.mo8939e(2);
                return;
            }
            if (mo7368n == mo7369o) {
                z = false;
            }
        }
    }

    /* renamed from: k1 */
    private void m12275k1(float f) {
        AbstractC2399h[] abstractC2399hArr;
        for (C1662c1 mo7368n = this.f10596r.mo7368n(); mo7368n != null; mo7368n = mo7368n.mo7136j()) {
            for (AbstractC2399h abstractC2399h : mo7368n.mo7141o().f10376c) {
                if (abstractC2399h != null) {
                    abstractC2399h.mo8735p(f);
                }
            }
        }
    }

    /* renamed from: l */
    private void m12276l(AbstractC2479q1 abstractC2479q1) {
        if (!m12227J(abstractC2479q1)) {
            return;
        }
        this.f10592n.mo8547a(abstractC2479q1);
        m12287q(abstractC2479q1);
        abstractC2479q1.mo7565e();
        this.f10572K--;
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
    private void m12277l0(boolean z, boolean z2, boolean z3, boolean z4) {
        AbstractC2198e0.C2199a c2199a;
        long j;
        long j2;
        boolean z5;
        this.f10585g.mo8942h(2);
        this.f10565B = false;
        this.f10592n.mo8551h();
        this.f10574M = 0L;
        for (AbstractC2479q1 abstractC2479q1 : this.f10579a) {
            try {
                m12276l(abstractC2479q1);
            } catch (C2414p0 | RuntimeException e) {
                C2467u.m12050d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        if (z) {
            for (AbstractC2479q1 abstractC2479q12 : this.f10579a) {
                try {
                    abstractC2479q12.reset();
                } catch (RuntimeException e2) {
                    C2467u.m12050d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.f10572K = 0;
        C1839i1 c1839i1 = this.f10601w;
        AbstractC2198e0.C2199a c2199a2 = c1839i1.f7950c;
        long j3 = c1839i1.f7966s;
        long j4 = m12255a1(this.f10601w, this.f10589k, this.f10588j) ? this.f10601w.f7951d : this.f10601w.f7966s;
        if (z2) {
            this.f10573L = null;
            Pair<AbstractC2198e0.C2199a, Long> m12298w = m12298w(this.f10601w.f7949b);
            AbstractC2198e0.C2199a c2199a3 = (AbstractC2198e0.C2199a) m12298w.first;
            long longValue = ((Long) m12298w.second).longValue();
            if (!c2199a3.equals(this.f10601w.f7950c)) {
                z5 = true;
                c2199a = c2199a3;
                j = longValue;
                j2 = -9223372036854775807L;
                this.f10596r.mo7364e();
                this.f10566C = false;
                C1839i1 c1839i12 = this.f10601w;
                AbstractC2521y1 abstractC2521y1 = c1839i12.f7949b;
                int i = c1839i12.f7952e;
                C2414p0 c2414p0 = !z4 ? null : c1839i12.f7953f;
                C2247s0 c2247s0 = !z5 ? C2247s0.f9633a : c1839i12.f7955h;
                C2412o c2412o = !z5 ? this.f10582d : c1839i12.f7956i;
                List m13328p = !z5 ? AbstractC2716q.m13328p() : c1839i12.f7957j;
                C1839i1 c1839i13 = this.f10601w;
                this.f10601w = new C1839i1(abstractC2521y1, c2199a, j2, i, c2414p0, false, c2247s0, c2412o, m13328p, c2199a, c1839i13.f7959l, c1839i13.f7960m, c1839i13.f7961n, j, 0L, j, this.f10571J, false);
                if (z3) {
                    this.f10597s.mo7449y();
                }
                this.f10577P = null;
            }
            c2199a = c2199a3;
            j = longValue;
            j2 = -9223372036854775807L;
        } else {
            c2199a = c2199a2;
            j = j3;
            j2 = j4;
        }
        z5 = false;
        this.f10596r.mo7364e();
        this.f10566C = false;
        C1839i1 c1839i122 = this.f10601w;
        AbstractC2521y1 abstractC2521y12 = c1839i122.f7949b;
        int i2 = c1839i122.f7952e;
        if (!z4) {
        }
        C2247s0 c2247s02 = !z5 ? C2247s0.f9633a : c1839i122.f7955h;
        C2412o c2412o2 = !z5 ? this.f10582d : c1839i122.f7956i;
        List m13328p2 = !z5 ? AbstractC2716q.m13328p() : c1839i122.f7957j;
        C1839i1 c1839i132 = this.f10601w;
        this.f10601w = new C1839i1(abstractC2521y12, c2199a, j2, i2, c2414p0, false, c2247s02, c2412o2, m13328p2, c2199a, c1839i132.f7959l, c1839i132.f7960m, c1839i132.f7961n, j, 0L, j, this.f10571J, false);
        if (z3) {
        }
        this.f10577P = null;
    }

    /* renamed from: l1 */
    private synchronized void m12278l1(AbstractC2635k<Boolean> abstractC2635k, long j) {
        long mo8925c = this.f10594p.mo8925c() + j;
        boolean z = false;
        while (!abstractC2635k.get().booleanValue() && j > 0) {
            try {
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            j = mo8925c - this.f10594p.mo8925c();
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
    private void m12279m() {
        boolean z;
        boolean z2;
        boolean z3;
        C1839i1 c1839i1;
        int i;
        boolean z4;
        C1839i1 c1839i12;
        long mo8923a = this.f10594p.mo8923a();
        m12271i1();
        int i2 = this.f10601w.f7952e;
        if (i2 == 1 || i2 == 4) {
            this.f10585g.mo8942h(2);
            return;
        }
        C1662c1 mo7368n = this.f10596r.mo7368n();
        if (mo7368n == null) {
            m12296u0(mo8923a, 10L);
            return;
        }
        C2454n0.m11882a("doSomeWork");
        m12273j1();
        if (mo7368n.f7357d) {
            long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            mo7368n.f7354a.mo8291u(this.f10601w.f7966s - this.f10590l, this.f10591m);
            int i3 = 0;
            z = true;
            z2 = true;
            while (true) {
                AbstractC2479q1[] abstractC2479q1Arr = this.f10579a;
                if (i3 >= abstractC2479q1Arr.length) {
                    break;
                }
                AbstractC2479q1 abstractC2479q1 = abstractC2479q1Arr[i3];
                if (m12227J(abstractC2479q1)) {
                    abstractC2479q1.mo7947o(this.f10574M, elapsedRealtime);
                    z = z && abstractC2479q1.mo7172b();
                    boolean z5 = mo7368n.f7356c[i3] != abstractC2479q1.mo7576q();
                    boolean z6 = z5 || (!z5 && abstractC2479q1.mo7566f()) || abstractC2479q1.isReady() || abstractC2479q1.mo7172b();
                    z2 = z2 && z6;
                    if (!z6) {
                        abstractC2479q1.mo7577r();
                    }
                }
                i3++;
            }
        } else {
            mo7368n.f7354a.mo8285m();
            z = true;
            z2 = true;
        }
        long j = mo7368n.f7359f.f7674e;
        boolean z7 = z && mo7368n.f7357d && (j == -9223372036854775807L || j <= this.f10601w.f7966s);
        if (z7 && this.f10564A) {
            this.f10564A = false;
            m12229K0(false, this.f10601w.f7960m, false, 5);
        }
        if (!z7 || !mo7368n.f7359f.f7677h) {
            if (this.f10601w.f7952e == 2 && m12251Y0(z2)) {
                m12243U0(3);
                this.f10577P = null;
                if (m12249X0()) {
                    m12257b1();
                }
            } else if (this.f10601w.f7952e == 3 && (this.f10572K != 0 ? !z2 : !m12228K())) {
                this.f10565B = m12249X0();
                m12243U0(2);
                if (this.f10565B) {
                    m12256b0();
                    this.f10598t.mo8200d();
                }
            }
            if (this.f10601w.f7952e == 2) {
                int i4 = 0;
                while (true) {
                    AbstractC2479q1[] abstractC2479q1Arr2 = this.f10579a;
                    if (i4 >= abstractC2479q1Arr2.length) {
                        break;
                    }
                    if (m12227J(abstractC2479q1Arr2[i4]) && this.f10579a[i4].mo7576q() == mo7368n.f7356c[i4]) {
                        this.f10579a[i4].mo7577r();
                    }
                    i4++;
                }
                C1839i1 c1839i13 = this.f10601w;
                if (!c1839i13.f7954g && c1839i13.f7965r < 500000 && m12225I()) {
                    throw new IllegalStateException("Playback stuck buffering and not loading");
                }
            }
            z3 = this.f10571J;
            c1839i1 = this.f10601w;
            if (z3 != c1839i1.f7962o) {
                this.f10601w = c1839i1.mo7597d(z3);
            }
            if ((m12249X0() || this.f10601w.f7952e != 3) && (i = this.f10601w.f7952e) != 2) {
                if (this.f10572K != 0 || i == 4) {
                    this.f10585g.mo8942h(2);
                } else {
                    m12296u0(mo8923a, 1000L);
                }
                z4 = false;
            } else {
                z4 = !m12237R(mo8923a, 10L);
            }
            c1839i12 = this.f10601w;
            if (c1839i12.f7963p != z4) {
                this.f10601w = c1839i12.mo7602i(z4);
            }
            this.f10570I = false;
            C2454n0.m11884c();
        }
        m12243U0(4);
        m12262e1();
        if (this.f10601w.f7952e == 2) {
        }
        z3 = this.f10571J;
        c1839i1 = this.f10601w;
        if (z3 != c1839i1.f7962o) {
        }
        if (m12249X0()) {
        }
        if (this.f10572K != 0) {
        }
        this.f10585g.mo8942h(2);
        z4 = false;
        c1839i12 = this.f10601w;
        if (c1839i12.f7963p != z4) {
        }
        this.f10570I = false;
        C2454n0.m11884c();
    }

    /* renamed from: m0 */
    private void m12280m0() {
        C1662c1 mo7368n = this.f10596r.mo7368n();
        this.f10564A = mo7368n != null && mo7368n.f7359f.f7676g && this.f10604z;
    }

    /* renamed from: n */
    private void m12281n(int i, boolean z) {
        AbstractC2479q1 abstractC2479q1 = this.f10579a[i];
        if (m12227J(abstractC2479q1)) {
            return;
        }
        C1662c1 mo7369o = this.f10596r.mo7369o();
        boolean z2 = mo7369o == this.f10596r.mo7368n();
        C2412o mo7141o = mo7369o.mo7141o();
        C2498t1 c2498t1 = mo7141o.f10375b[i];
        C2503v0[] m12293t = m12293t(mo7141o.f10376c[i]);
        boolean z3 = m12249X0() && this.f10601w.f7952e == 3;
        boolean z4 = !z && z3;
        this.f10572K++;
        abstractC2479q1.mo7574m(c2498t1, m12293t, mo7369o.f7356c[i], this.f10574M, z4, z2, mo7369o.mo7139m(), mo7369o.mo7138l());
        abstractC2479q1.mo7180p(103, new C2487a());
        this.f10592n.mo8548b(abstractC2479q1);
        if (!z3) {
            return;
        }
        abstractC2479q1.start();
    }

    /* renamed from: n0 */
    private void m12282n0(long j) {
        AbstractC2479q1[] abstractC2479q1Arr;
        C1662c1 mo7368n = this.f10596r.mo7368n();
        if (mo7368n != null) {
            j = mo7368n.mo7150z(j);
        }
        this.f10574M = j;
        this.f10592n.mo8549e(j);
        for (AbstractC2479q1 abstractC2479q1 : this.f10579a) {
            if (m12227J(abstractC2479q1)) {
                abstractC2479q1.mo7582t(this.f10574M);
            }
        }
        m12252Z();
    }

    /* renamed from: o */
    private void m12283o() {
        m12285p(new boolean[this.f10579a.length]);
    }

    /* renamed from: o0 */
    private static void m12284o0(AbstractC2521y1 abstractC2521y1, C2490d c2490d, AbstractC2521y1.C2524c c2524c, AbstractC2521y1.C2523b c2523b) {
        int i = abstractC2521y1.mo9121n(abstractC2521y1.mo7339h(c2490d.f10617d, c2523b).f10800c, c2524c).f10819p;
        Object obj = abstractC2521y1.mo7338g(i, c2523b, true).f10799b;
        long j = c2523b.f10801d;
        c2490d.mo9027b(i, j != -9223372036854775807L ? j - 1 : Long.MAX_VALUE, obj);
    }

    /* renamed from: p */
    private void m12285p(boolean[] zArr) {
        C1662c1 mo7369o = this.f10596r.mo7369o();
        C2412o mo7141o = mo7369o.mo7141o();
        for (int i = 0; i < this.f10579a.length; i++) {
            if (!mo7141o.mo8828c(i)) {
                this.f10579a[i].reset();
            }
        }
        for (int i2 = 0; i2 < this.f10579a.length; i2++) {
            if (mo7141o.mo8828c(i2)) {
                m12281n(i2, zArr[i2]);
            }
        }
        mo7369o.f7360g = true;
    }

    /* renamed from: p0 */
    private static boolean m12286p0(C2490d c2490d, AbstractC2521y1 abstractC2521y1, AbstractC2521y1 abstractC2521y12, int i, boolean z, AbstractC2521y1.C2524c c2524c, AbstractC2521y1.C2523b c2523b) {
        Object obj = c2490d.f10617d;
        if (obj == null) {
            Pair<Object, Long> m12292s0 = m12292s0(abstractC2521y1, new C2494h(c2490d.f10614a.mo8560g(), c2490d.f10614a.mo8562i(), c2490d.f10614a.mo8558e() == Long.MIN_VALUE ? -9223372036854775807L : C1838i0.m8817c(c2490d.f10614a.mo8558e())), false, i, z, c2524c, c2523b);
            if (m12292s0 == null) {
                return false;
            }
            c2490d.mo9027b(abstractC2521y1.mo7335b(m12292s0.first), ((Long) m12292s0.second).longValue(), m12292s0.first);
            if (c2490d.f10614a.mo8558e() == Long.MIN_VALUE) {
                m12284o0(abstractC2521y1, c2490d, c2524c, c2523b);
            }
            return true;
        }
        int mo7335b = abstractC2521y1.mo7335b(obj);
        if (mo7335b == -1) {
            return false;
        }
        if (c2490d.f10614a.mo8558e() == Long.MIN_VALUE) {
            m12284o0(abstractC2521y1, c2490d, c2524c, c2523b);
            return true;
        }
        c2490d.f10615b = mo7335b;
        abstractC2521y12.mo7339h(c2490d.f10617d, c2523b);
        if (abstractC2521y12.mo9121n(c2523b.f10800c, c2524c).f10817n) {
            Pair<Object, Long> mo9119j = abstractC2521y1.mo9119j(c2524c, c2523b, abstractC2521y1.mo7339h(c2490d.f10617d, c2523b).f10800c, c2490d.f10616c + c2523b.mo9138m());
            c2490d.mo9027b(abstractC2521y1.mo7335b(mo9119j.first), ((Long) mo9119j.second).longValue(), mo9119j.first);
        }
        return true;
    }

    /* renamed from: q */
    private void m12287q(AbstractC2479q1 abstractC2479q1) {
        if (abstractC2479q1.getState() == 2) {
            abstractC2479q1.stop();
        }
    }

    /* renamed from: q0 */
    private void m12288q0(AbstractC2521y1 abstractC2521y1, AbstractC2521y1 abstractC2521y12) {
        if (!abstractC2521y1.mo9122q() || !abstractC2521y12.mo9122q()) {
            for (int size = this.f10593o.size() - 1; size >= 0; size--) {
                if (!m12286p0(this.f10593o.get(size), abstractC2521y1, abstractC2521y12, this.f10567D, this.f10568G, this.f10588j, this.f10589k)) {
                    this.f10593o.get(size).f10614a.mo8564k(false);
                    this.f10593o.remove(size);
                }
            }
            Collections.sort(this.f10593o);
        }
    }

    /* renamed from: r */
    private AbstractC2716q<C2092a> m12289r(AbstractC2399h[] abstractC2399hArr) {
        AbstractC2716q.C2717a c2717a = new AbstractC2716q.C2717a();
        boolean z = false;
        for (AbstractC2399h abstractC2399h : abstractC2399hArr) {
            if (abstractC2399h != null) {
                C2092a c2092a = abstractC2399h.mo8747g(0).f10660j;
                if (c2092a == null) {
                    c2717a.mo9747d(new C2092a(new C2092a.AbstractC2094b[0]));
                } else {
                    c2717a.mo9747d(c2092a);
                    z = true;
                }
            }
        }
        return z ? c2717a.mo9748e() : AbstractC2716q.m13328p();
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
    private static C2493g m12290r0(AbstractC2521y1 abstractC2521y1, C1839i1 c1839i1, C2494h c2494h, C1740e1 c1740e1, int i, boolean z, AbstractC2521y1.C2524c c2524c, AbstractC2521y1.C2523b c2523b) {
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        boolean z4;
        boolean z5;
        C1740e1 c1740e12;
        long j;
        long j2;
        AbstractC2198e0.C2199a mo7375z;
        int i6;
        boolean z6;
        int i7;
        boolean z7;
        boolean z8;
        boolean z9;
        if (abstractC2521y1.mo9122q()) {
            return new C2493g(C1839i1.m8820l(), 0L, -9223372036854775807L, false, true, false);
        }
        AbstractC2198e0.C2199a c2199a = c1839i1.f7950c;
        Object obj = c2199a.f9413a;
        boolean m12255a1 = m12255a1(c1839i1, c2523b, c2524c);
        long j3 = m12255a1 ? c1839i1.f7951d : c1839i1.f7966s;
        boolean z10 = false;
        if (c2494h == null) {
            i2 = -1;
            if (c1839i1.f7949b.mo9122q()) {
                i4 = abstractC2521y1.mo7334a(z);
            } else if (abstractC2521y1.mo7335b(obj) == -1) {
                Object m12294t0 = m12294t0(c2524c, c2523b, i, z, obj, c1839i1.f7949b, abstractC2521y1);
                if (m12294t0 == null) {
                    i5 = abstractC2521y1.mo7334a(z);
                    z4 = true;
                } else {
                    i5 = abstractC2521y1.mo7339h(m12294t0, c2523b).f10800c;
                    z4 = false;
                }
                z5 = z4;
                z2 = false;
                z3 = false;
            } else if (!m12255a1) {
                i3 = -1;
                z2 = false;
                z3 = false;
                z5 = false;
                if (i3 == i2) {
                }
                mo7375z = c1740e12.mo7375z(abstractC2521y1, obj, j);
                if (mo7375z.f9417e != i2) {
                }
                if (c2199a.f9413a.equals(obj)) {
                    z10 = true;
                }
                if (z10) {
                }
                if (mo7375z.mo8295b()) {
                }
                return new C2493g(mo7375z, j, j2, z2, z5, z3);
            } else if (j3 != -9223372036854775807L) {
                c1839i1.f7949b.mo7339h(c2199a.f9413a, c2523b);
                Pair<Object, Long> mo9119j = abstractC2521y1.mo9119j(c2524c, c2523b, abstractC2521y1.mo7339h(obj, c2523b).f10800c, j3 + c2523b.mo9138m());
                obj = mo9119j.first;
                j3 = ((Long) mo9119j.second).longValue();
                i3 = -1;
                z2 = false;
                z3 = true;
                z5 = false;
                if (i3 == i2) {
                    Pair<Object, Long> mo9119j2 = abstractC2521y1.mo9119j(c2524c, c2523b, i3, -9223372036854775807L);
                    obj = mo9119j2.first;
                    c1740e12 = c1740e1;
                    j = ((Long) mo9119j2.second).longValue();
                    j2 = -9223372036854775807L;
                } else {
                    c1740e12 = c1740e1;
                    j = j3;
                    j2 = j;
                }
                mo7375z = c1740e12.mo7375z(abstractC2521y1, obj, j);
                boolean z11 = mo7375z.f9417e != i2 || ((i6 = c2199a.f9417e) != i2 && mo7375z.f9414b >= i6);
                if (c2199a.f9413a.equals(obj) && !c2199a.mo8295b() && !mo7375z.mo8295b() && z11) {
                    z10 = true;
                }
                if (z10) {
                    mo7375z = c2199a;
                }
                if (mo7375z.mo8295b()) {
                    if (mo7375z.equals(c2199a)) {
                        j = c1839i1.f7966s;
                    } else {
                        abstractC2521y1.mo7339h(mo7375z.f9413a, c2523b);
                        j = mo7375z.f9415c == c2523b.mo9135j(mo7375z.f9414b) ? c2523b.mo9131g() : 0L;
                    }
                }
                return new C2493g(mo7375z, j, j2, z2, z5, z3);
            } else {
                i4 = abstractC2521y1.mo7339h(obj, c2523b).f10800c;
            }
            i3 = i4;
            z2 = false;
            z3 = false;
            z5 = false;
            if (i3 == i2) {
            }
            mo7375z = c1740e12.mo7375z(abstractC2521y1, obj, j);
            if (mo7375z.f9417e != i2) {
            }
            if (c2199a.f9413a.equals(obj)) {
            }
            if (z10) {
            }
            if (mo7375z.mo8295b()) {
            }
            return new C2493g(mo7375z, j, j2, z2, z5, z3);
        }
        i2 = -1;
        Pair<Object, Long> m12292s0 = m12292s0(abstractC2521y1, c2494h, true, i, z, c2524c, c2523b);
        if (m12292s0 == null) {
            i5 = abstractC2521y1.mo7334a(z);
            z9 = false;
            z7 = false;
            z8 = true;
        } else {
            if (c2494h.f10633c == -9223372036854775807L) {
                i7 = abstractC2521y1.mo7339h(m12292s0.first, c2523b).f10800c;
                z6 = false;
            } else {
                obj = m12292s0.first;
                j3 = ((Long) m12292s0.second).longValue();
                z6 = true;
                i7 = -1;
            }
            z7 = c1839i1.f7952e == 4;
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
        mo7375z = c1740e12.mo7375z(abstractC2521y1, obj, j);
        if (mo7375z.f9417e != i2) {
        }
        if (c2199a.f9413a.equals(obj)) {
        }
        if (z10) {
        }
        if (mo7375z.mo8295b()) {
        }
        return new C2493g(mo7375z, j, j2, z2, z5, z3);
    }

    /* renamed from: s */
    private long m12291s() {
        C1839i1 c1839i1 = this.f10601w;
        return m12295u(c1839i1.f7949b, c1839i1.f7950c.f9413a, c1839i1.f7966s);
    }

    /* renamed from: s0 */
    private static Pair<Object, Long> m12292s0(AbstractC2521y1 abstractC2521y1, C2494h c2494h, boolean z, int i, boolean z2, AbstractC2521y1.C2524c c2524c, AbstractC2521y1.C2523b c2523b) {
        Pair<Object, Long> mo9119j;
        Object m12294t0;
        AbstractC2521y1 abstractC2521y12 = c2494h.f10631a;
        if (abstractC2521y1.mo9122q()) {
            return null;
        }
        AbstractC2521y1 abstractC2521y13 = abstractC2521y12.mo9122q() ? abstractC2521y1 : abstractC2521y12;
        try {
            mo9119j = abstractC2521y13.mo9119j(c2524c, c2523b, c2494h.f10632b, c2494h.f10633c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (abstractC2521y1.equals(abstractC2521y13)) {
            return mo9119j;
        }
        if (abstractC2521y1.mo7335b(mo9119j.first) != -1) {
            abstractC2521y13.mo7339h(mo9119j.first, c2523b);
            return abstractC2521y13.mo9121n(c2523b.f10800c, c2524c).f10817n ? abstractC2521y1.mo9119j(c2524c, c2523b, abstractC2521y1.mo7339h(mo9119j.first, c2523b).f10800c, c2494h.f10633c) : mo9119j;
        }
        if (z && (m12294t0 = m12294t0(c2524c, c2523b, i, z2, mo9119j.first, abstractC2521y13, abstractC2521y1)) != null) {
            return abstractC2521y1.mo9119j(c2524c, c2523b, abstractC2521y1.mo7339h(m12294t0, c2523b).f10800c, -9223372036854775807L);
        }
        return null;
    }

    /* renamed from: t */
    private static C2503v0[] m12293t(AbstractC2399h abstractC2399h) {
        int length = abstractC2399h != null ? abstractC2399h.length() : 0;
        C2503v0[] c2503v0Arr = new C2503v0[length];
        for (int i = 0; i < length; i++) {
            c2503v0Arr[i] = abstractC2399h.mo8747g(i);
        }
        return c2503v0Arr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t0 */
    public static Object m12294t0(AbstractC2521y1.C2524c c2524c, AbstractC2521y1.C2523b c2523b, int i, boolean z, Object obj, AbstractC2521y1 abstractC2521y1, AbstractC2521y1 abstractC2521y12) {
        int mo7335b = abstractC2521y1.mo7335b(obj);
        int mo8451i = abstractC2521y1.mo8451i();
        int i2 = mo7335b;
        int i3 = -1;
        for (int i4 = 0; i4 < mo8451i && i3 == -1; i4++) {
            i2 = abstractC2521y1.mo9115d(i2, c2523b, c2524c, i, z);
            if (i2 == -1) {
                break;
            }
            i3 = abstractC2521y12.mo7335b(abstractC2521y1.mo7341m(i2));
        }
        if (i3 == -1) {
            return null;
        }
        return abstractC2521y12.mo7341m(i3);
    }

    /* renamed from: u */
    private long m12295u(AbstractC2521y1 abstractC2521y1, Object obj, long j) {
        abstractC2521y1.mo9121n(abstractC2521y1.mo7339h(obj, this.f10589k).f10800c, this.f10588j);
        AbstractC2521y1.C2524c c2524c = this.f10588j;
        if (c2524c.f10811h != -9223372036854775807L && c2524c.mo9148f()) {
            AbstractC2521y1.C2524c c2524c2 = this.f10588j;
            if (c2524c2.f10814k) {
                return C1838i0.m8817c(c2524c2.mo9142a() - this.f10588j.f10811h) - (j + this.f10589k.mo9138m());
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: u0 */
    private void m12296u0(long j, long j2) {
        this.f10585g.mo8942h(2);
        this.f10585g.mo8941g(2, j + j2);
    }

    /* renamed from: v */
    private long m12297v() {
        C1662c1 mo7369o = this.f10596r.mo7369o();
        if (mo7369o == null) {
            return 0L;
        }
        long mo7138l = mo7369o.mo7138l();
        if (!mo7369o.f7357d) {
            return mo7138l;
        }
        int i = 0;
        while (true) {
            AbstractC2479q1[] abstractC2479q1Arr = this.f10579a;
            if (i >= abstractC2479q1Arr.length) {
                return mo7138l;
            }
            if (m12227J(abstractC2479q1Arr[i]) && this.f10579a[i].mo7576q() == mo7369o.f7356c[i]) {
                long mo7579s = this.f10579a[i].mo7579s();
                if (mo7579s == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                mo7138l = Math.max(mo7579s, mo7138l);
            }
            i++;
        }
    }

    /* renamed from: w */
    private Pair<AbstractC2198e0.C2199a, Long> m12298w(AbstractC2521y1 abstractC2521y1) {
        long j = 0;
        if (abstractC2521y1.mo9122q()) {
            return Pair.create(C1839i1.m8820l(), 0L);
        }
        Pair<Object, Long> mo9119j = abstractC2521y1.mo9119j(this.f10588j, this.f10589k, abstractC2521y1.mo7334a(this.f10568G), -9223372036854775807L);
        AbstractC2198e0.C2199a mo7375z = this.f10596r.mo7375z(abstractC2521y1, mo9119j.first, 0L);
        long longValue = ((Long) mo9119j.second).longValue();
        if (mo7375z.mo8295b()) {
            abstractC2521y1.mo7339h(mo7375z.f9413a, this.f10589k);
            if (mo7375z.f9415c == this.f10589k.mo9135j(mo7375z.f9414b)) {
                j = this.f10589k.mo9131g();
            }
            longValue = j;
        }
        return Pair.create(mo7375z, Long.valueOf(longValue));
    }

    /* renamed from: w0 */
    private void m12299w0(boolean z) {
        AbstractC2198e0.C2199a c2199a = this.f10596r.mo7368n().f7359f.f7670a;
        long m12304z0 = m12304z0(c2199a, this.f10601w.f7966s, true, false);
        if (m12304z0 != this.f10601w.f7966s) {
            this.f10601w = m12222G(c2199a, m12304z0, this.f10601w.f7951d);
            if (!z) {
                return;
            }
            this.f10602x.mo9032e(4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0166  */
    /* renamed from: x0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m12300x0(C2494h c2494h) {
        long longValue;
        long j;
        AbstractC2198e0.C2199a c2199a;
        boolean z;
        int i;
        long j2;
        long j3;
        long j4;
        C1839i1 c1839i1;
        int i2;
        boolean z2 = true;
        this.f10602x.mo9029b(1);
        Pair<Object, Long> m12292s0 = m12292s0(this.f10601w.f7949b, c2494h, true, this.f10567D, this.f10568G, this.f10588j, this.f10589k);
        if (m12292s0 == null) {
            Pair<AbstractC2198e0.C2199a, Long> m12298w = m12298w(this.f10601w.f7949b);
            c2199a = (AbstractC2198e0.C2199a) m12298w.first;
            longValue = ((Long) m12298w.second).longValue();
            z = !this.f10601w.f7949b.mo9122q();
            j = -9223372036854775807L;
        } else {
            Object obj = m12292s0.first;
            longValue = ((Long) m12292s0.second).longValue();
            j = c2494h.f10633c == -9223372036854775807L ? -9223372036854775807L : longValue;
            AbstractC2198e0.C2199a mo7375z = this.f10596r.mo7375z(this.f10601w.f7949b, obj, longValue);
            if (mo7375z.mo8295b()) {
                this.f10601w.f7949b.mo7339h(mo7375z.f9413a, this.f10589k);
                longValue = this.f10589k.mo9135j(mo7375z.f9414b) == mo7375z.f9415c ? this.f10589k.mo9131g() : 0L;
                c2199a = mo7375z;
                z = true;
            } else {
                c2199a = mo7375z;
                z = c2494h.f10633c == -9223372036854775807L;
            }
        }
        try {
            try {
                if (this.f10601w.f7949b.mo9122q()) {
                    this.f10573L = c2494h;
                } else if (m12292s0 != null) {
                    if (c2199a.equals(this.f10601w.f7950c)) {
                        C1662c1 mo7368n = this.f10596r.mo7368n();
                        long mo8282e = (mo7368n == null || !mo7368n.f7357d || longValue == 0) ? longValue : mo7368n.f7354a.mo8282e(longValue, this.f10600v);
                        long j5 = mo8282e;
                        if (C1838i0.m8818d(mo8282e) == C1838i0.m8818d(this.f10601w.f7966s) && ((i2 = (c1839i1 = this.f10601w).f7952e) == 2 || i2 == 3)) {
                            this.f10601w = m12222G(c2199a, c1839i1.f7966s, j);
                            if (!z) {
                                return;
                            }
                            this.f10602x.mo9032e(2);
                            return;
                        }
                        i = 2;
                        j3 = j5;
                    } else {
                        i = 2;
                        j3 = longValue;
                    }
                    try {
                        long m12302y0 = m12302y0(c2199a, j3, this.f10601w.f7952e == 4);
                        if (longValue == m12302y0) {
                            z2 = false;
                        }
                        boolean z3 = z2 | z;
                        try {
                            C1839i1 c1839i12 = this.f10601w;
                            AbstractC2521y1 abstractC2521y1 = c1839i12.f7949b;
                            m12267g1(abstractC2521y1, c2199a, abstractC2521y1, c1839i12.f7950c, j);
                            z = z3;
                            j4 = m12302y0;
                            this.f10601w = m12222G(c2199a, j4, j);
                            if (z) {
                                return;
                            }
                            this.f10602x.mo9032e(i);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            z = z3;
                            j2 = m12302y0;
                            this.f10601w = m12222G(c2199a, j2, j);
                            if (z) {
                                this.f10602x.mo9032e(i);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j2 = longValue;
                        this.f10601w = m12222G(c2199a, j2, j);
                        if (z) {
                        }
                        throw th;
                    }
                } else {
                    if (this.f10601w.f7952e != 1) {
                        m12243U0(4);
                    }
                    m12277l0(false, true, false, true);
                }
                j4 = longValue;
                i = 2;
                this.f10601w = m12222G(c2199a, j4, j);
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
    private long m12301y() {
        return m12303z(this.f10601w.f7964q);
    }

    /* renamed from: y0 */
    private long m12302y0(AbstractC2198e0.C2199a c2199a, long j, boolean z) {
        return m12304z0(c2199a, j, this.f10596r.mo7368n() != this.f10596r.mo7369o(), z);
    }

    /* renamed from: z */
    private long m12303z(long j) {
        C1662c1 mo7366i = this.f10596r.mo7366i();
        if (mo7366i == null) {
            return 0L;
        }
        return Math.max(0L, j - mo7366i.mo7149y(this.f10574M));
    }

    /* renamed from: z0 */
    private long m12304z0(AbstractC2198e0.C2199a c2199a, long j, boolean z, boolean z2) {
        m12262e1();
        this.f10565B = false;
        if (z2 || this.f10601w.f7952e == 3) {
            m12243U0(2);
        }
        C1662c1 mo7368n = this.f10596r.mo7368n();
        C1662c1 c1662c1 = mo7368n;
        while (c1662c1 != null && !c2199a.equals(c1662c1.f7359f.f7670a)) {
            c1662c1 = c1662c1.mo7136j();
        }
        if (z || mo7368n != c1662c1 || (c1662c1 != null && c1662c1.mo7150z(j) < 0)) {
            for (AbstractC2479q1 abstractC2479q1 : this.f10579a) {
                m12276l(abstractC2479q1);
            }
            if (c1662c1 != null) {
                while (this.f10596r.mo7368n() != c1662c1) {
                    this.f10596r.mo7362a();
                }
                this.f10596r.mo7374y(c1662c1);
                c1662c1.mo7148x(0L);
                m12283o();
            }
        }
        C1740e1 c1740e1 = this.f10596r;
        if (c1662c1 != null) {
            c1740e1.mo7374y(c1662c1);
            if (!c1662c1.f7357d) {
                c1662c1.f7359f = c1662c1.f7359f.mo7349b(j);
            } else {
                long j2 = c1662c1.f7359f.f7674e;
                if (j2 != -9223372036854775807L && j >= j2) {
                    j = Math.max(0L, j2 - 1);
                }
                if (c1662c1.f7358e) {
                    long mo8286n = c1662c1.f7354a.mo8286n(j);
                    c1662c1.f7354a.mo8291u(mo8286n - this.f10590l, this.f10591m);
                    j = mo8286n;
                }
            }
            m12282n0(j);
            m12234P();
        } else {
            c1740e1.mo7364e();
            m12282n0(j);
        }
        m12212B(false);
        this.f10585g.mo8939e(2);
        return j;
    }

    /* renamed from: G0 */
    public void mo9010G0(List<C1764g1.C1767c> list, int i, long j, AbstractC2238p0 abstractC2238p0) {
        this.f10585g.mo8943i(17, new C2488b(list, abstractC2238p0, i, j, null)).sendToTarget();
    }

    /* renamed from: J0 */
    public void mo9011J0(boolean z, int i) {
        this.f10585g.mo8935a(1, z ? 1 : 0, i).sendToTarget();
    }

    /* renamed from: L0 */
    public void mo9012L0(C2048j1 c2048j1) {
        this.f10585g.mo8943i(4, c2048j1).sendToTarget();
    }

    /* renamed from: N0 */
    public void mo9014N0(int i) {
        this.f10585g.mo8935a(11, i, 0).sendToTarget();
    }

    /* renamed from: P0 */
    public void mo9016P0(C2506v1 c2506v1) {
        this.f10585g.mo8943i(5, c2506v1).sendToTarget();
    }

    /* renamed from: R0 */
    public void mo9017R0(boolean z) {
        this.f10585g.mo8935a(12, z ? 1 : 0, 0).sendToTarget();
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2410n.AbstractC2411a
    /* renamed from: a */
    public void mo8825a() {
        this.f10585g.mo8939e(10);
    }

    @Override // p063c.p118i.p119a.p120a.C2291n1.AbstractC2292a
    /* renamed from: b */
    public synchronized void mo8568b(C2291n1 c2291n1) {
        if (!this.f10603y && this.f10586h.isAlive()) {
            this.f10585g.mo8943i(14, c2291n1).sendToTarget();
            return;
        }
        C2467u.m12054h("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        c2291n1.mo8564k(false);
    }

    @Override // p063c.p118i.p119a.p120a.C1764g1.AbstractC1768d
    /* renamed from: c */
    public void mo7452c() {
        this.f10585g.mo8939e(22);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0.AbstractC2236a
    /* renamed from: c0 */
    public void mo8433i(AbstractC2191b0 abstractC2191b0) {
        this.f10585g.mo8943i(9, abstractC2191b0).sendToTarget();
    }

    /* renamed from: c1 */
    public void mo9019c1() {
        this.f10585g.mo8937c(6).sendToTarget();
    }

    /* renamed from: d0 */
    public void mo9020d0() {
        this.f10585g.mo8937c(0).sendToTarget();
    }

    /* renamed from: f0 */
    public synchronized boolean mo9021f0() {
        if (!this.f10603y && this.f10586h.isAlive()) {
            this.f10585g.mo8939e(7);
            m12278l1(new AbstractC2635k() { // from class: c.i.a.a.x
                @Override // p063c.p118i.p182b.p183a.AbstractC2635k
                public final Object get() {
                    return C2486s0.this.mo9013M();
                }
            }, this.f10599u);
            return this.f10603y;
        }
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        C2414p0 e;
        C1662c1 mo7369o;
        try {
            switch (message.what) {
                case 0:
                    m12261e0();
                    break;
                case 1:
                    m12229K0(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    m12279m();
                    break;
                case 3:
                    m12300x0((C2494h) message.obj);
                    break;
                case 4:
                    m12231M0((C2048j1) message.obj);
                    break;
                case 5:
                    m12236Q0((C2506v1) message.obj);
                    break;
                case 6:
                    m12259d1(false, true);
                    break;
                case 7:
                    m12266g0();
                    return true;
                case 8:
                    m12216D((AbstractC2191b0) message.obj);
                    break;
                case 9:
                    m12210A((AbstractC2191b0) message.obj);
                    break;
                case 10:
                    m12274k0();
                    break;
                case 11:
                    m12233O0(message.arg1);
                    break;
                case 12:
                    m12239S0(message.arg1 != 0);
                    break;
                case 13:
                    m12219E0(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    m12211A0((C2291n1) message.obj);
                    break;
                case 15:
                    m12215C0((C2291n1) message.obj);
                    break;
                case 16:
                    m12220F((C2048j1) message.obj, false);
                    break;
                case 17:
                    m12221F0((C2488b) message.obj);
                    break;
                case 18:
                    m12263f((C2488b) message.obj, message.arg1);
                    break;
                case 19:
                    m12250Y((C2489c) message.obj);
                    break;
                case 20:
                    m12269h0(message.arg1, message.arg2, (AbstractC2238p0) message.obj);
                    break;
                case 21:
                    m12241T0((AbstractC2238p0) message.obj);
                    break;
                case 22:
                    m12248X();
                    break;
                case 23:
                    m12226I0(message.arg1 != 0);
                    break;
                case 24:
                    m12224H0(message.arg1 == 1);
                    break;
                case 25:
                    m12265g((C2414p0) message.obj);
                    break;
                default:
                    return false;
            }
            m12235Q();
        } catch (C2414p0 e2) {
            e = e2;
            if (e.f10379a == 1 && (mo7369o = this.f10596r.mo7369o()) != null) {
                e = e.mo8829a(mo7369o.f7359f.f7670a);
            }
            if (e.f10386h && this.f10577P == null) {
                C2467u.m12055i("ExoPlayerImplInternal", "Recoverable playback error", e);
                this.f10577P = e;
                Message mo8943i = this.f10585g.mo8943i(25, e);
                mo8943i.getTarget().sendMessageAtFrontOfQueue(mo8943i);
                m12235Q();
                return true;
            }
            C2414p0 c2414p0 = this.f10577P;
            if (c2414p0 != null) {
                e.addSuppressed(c2414p0);
                this.f10577P = null;
            }
            C2467u.m12050d("ExoPlayerImplInternal", "Playback error", e);
            m12259d1(true, false);
            this.f10601w = this.f10601w.mo7599f(e);
            m12235Q();
            return true;
        } catch (IOException e3) {
            e = C2414p0.m11678d(e3);
            C1662c1 mo7368n = this.f10596r.mo7368n();
            if (mo7368n != null) {
                e = e.mo8829a(mo7368n.f7359f.f7670a);
            }
            C2467u.m12050d("ExoPlayerImplInternal", "Playback error", e);
            m12259d1(false, false);
            this.f10601w = this.f10601w.mo7599f(e);
            m12235Q();
            return true;
        } catch (RuntimeException e4) {
            e = C2414p0.m11679e(e4);
            C2467u.m12050d("ExoPlayerImplInternal", "Playback error", e);
            m12259d1(true, false);
            this.f10601w = this.f10601w.mo7599f(e);
            m12235Q();
            return true;
        }
        return true;
    }

    /* renamed from: i0 */
    public void mo9023i0(int i, int i2, AbstractC2238p0 abstractC2238p0) {
        this.f10585g.mo8940f(20, i, i2, abstractC2238p0).sendToTarget();
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2191b0.AbstractC2192a
    /* renamed from: k */
    public void mo8292k(AbstractC2191b0 abstractC2191b0) {
        this.f10585g.mo8943i(8, abstractC2191b0).sendToTarget();
    }

    @Override // p063c.p118i.p119a.p120a.C2289n0.AbstractC2290a
    public void onPlaybackParametersChanged(C2048j1 c2048j1) {
        this.f10585g.mo8943i(16, c2048j1).sendToTarget();
    }

    /* renamed from: v0 */
    public void mo9024v0(AbstractC2521y1 abstractC2521y1, int i, long j) {
        this.f10585g.mo8943i(3, new C2494h(abstractC2521y1, i, j)).sendToTarget();
    }

    /* renamed from: x */
    public Looper mo9025x() {
        return this.f10587i;
    }
}
