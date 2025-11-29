package p063c.p120j.p121a.p122a;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.upstream.AbstractC4598h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p063c.p120j.p121a.p122a.AbstractC2521q1;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.C1806g1;
import p063c.p120j.p121a.p122a.C2331n0;
import p063c.p120j.p121a.p122a.C2333n1;
import p063c.p120j.p121a.p122a.p123b2.C1652d1;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2280p0;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2441h;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2452n;
import p063c.p120j.p121a.p122a.p166o2.C2454o;
import p063c.p120j.p121a.p122a.p167p2.AbstractC2476h;
import p063c.p120j.p121a.p122a.p167p2.AbstractC2503r;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2496n0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p184b.p185a.AbstractC2677k;
import p063c.p120j.p184b.p186b.AbstractC2758q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.a.a.s0 */
/* loaded from: classes.dex */
public final class C2528s0 implements Handler.Callback, AbstractC2233b0.AbstractC2234a, AbstractC2452n.AbstractC2453a, C1806g1.AbstractC1810d, C2331n0.AbstractC2332a, C2333n1.AbstractC2334a {

    /* renamed from: A */
    private boolean f10598A;

    /* renamed from: B */
    private boolean f10599B;

    /* renamed from: C */
    private boolean f10600C;

    /* renamed from: D */
    private int f10601D;

    /* renamed from: G */
    private boolean f10602G;

    /* renamed from: H */
    private boolean f10603H;

    /* renamed from: I */
    private boolean f10604I;

    /* renamed from: J */
    private boolean f10605J;

    /* renamed from: K */
    private int f10606K;

    /* renamed from: L */
    private C2536h f10607L;

    /* renamed from: M */
    private long f10608M;

    /* renamed from: N */
    private int f10609N;

    /* renamed from: O */
    private boolean f10610O;

    /* renamed from: P */
    private C2456p0 f10611P;

    /* renamed from: Q */
    private long f10612Q;

    /* renamed from: a */
    private final AbstractC2521q1[] f10613a;

    /* renamed from: b */
    private final AbstractC2537s1[] f10614b;

    /* renamed from: c */
    private final AbstractC2452n f10615c;

    /* renamed from: d */
    private final C2454o f10616d;

    /* renamed from: e */
    private final AbstractC2568z0 f10617e;

    /* renamed from: f */
    private final AbstractC4598h f10618f;

    /* renamed from: g */
    private final AbstractC2503r f10619g;

    /* renamed from: h */
    private final HandlerThread f10620h;

    /* renamed from: i */
    private final Looper f10621i;

    /* renamed from: j */
    private final AbstractC2563y1.C2566c f10622j;

    /* renamed from: k */
    private final AbstractC2563y1.C2565b f10623k;

    /* renamed from: l */
    private final long f10624l;

    /* renamed from: m */
    private final boolean f10625m;

    /* renamed from: n */
    private final C2331n0 f10626n;

    /* renamed from: o */
    private final ArrayList<C2532d> f10627o;

    /* renamed from: p */
    private final AbstractC2476h f10628p;

    /* renamed from: q */
    private final AbstractC2534f f10629q;

    /* renamed from: r */
    private final C1782e1 f10630r;

    /* renamed from: s */
    private final C1806g1 f10631s;

    /* renamed from: t */
    private final AbstractC2562y0 f10632t;

    /* renamed from: u */
    private final long f10633u;

    /* renamed from: v */
    private C2548v1 f10634v;

    /* renamed from: w */
    private C1881i1 f10635w;

    /* renamed from: x */
    private C2533e f10636x;

    /* renamed from: y */
    private boolean f10637y;

    /* renamed from: z */
    private boolean f10638z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.a.a.s0$a */
    /* loaded from: classes.dex */
    public class C2529a implements AbstractC2521q1.AbstractC2522a {
        C2529a() {
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2521q1.AbstractC2522a
        /* renamed from: a */
        public void mo18076a() {
            C2528s0.this.f10619g.mo18336e(2);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2521q1.AbstractC2522a
        /* renamed from: b */
        public void mo18075b(long j) {
            if (j >= 2000) {
                C2528s0.this.f10604I = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.s0$b */
    /* loaded from: classes.dex */
    public static final class C2530b {

        /* renamed from: a */
        private final List<C1806g1.C1809c> f10640a;

        /* renamed from: b */
        private final AbstractC2280p0 f10641b;

        /* renamed from: c */
        private final int f10642c;

        /* renamed from: d */
        private final long f10643d;

        private C2530b(List<C1806g1.C1809c> list, AbstractC2280p0 abstractC2280p0, int i, long j) {
            this.f10640a = list;
            this.f10641b = abstractC2280p0;
            this.f10642c = i;
            this.f10643d = j;
        }

        /* synthetic */ C2530b(List list, AbstractC2280p0 abstractC2280p0, int i, long j, C2529a c2529a) {
            this(list, abstractC2280p0, i, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.s0$c */
    /* loaded from: classes.dex */
    public static class C2531c {

        /* renamed from: a */
        public final int f10644a;

        /* renamed from: b */
        public final int f10645b;

        /* renamed from: c */
        public final int f10646c;

        /* renamed from: d */
        public final AbstractC2280p0 f10647d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.s0$d */
    /* loaded from: classes.dex */
    public static final class C2532d implements Comparable<C2532d> {

        /* renamed from: a */
        public final C2333n1 f10648a;

        /* renamed from: b */
        public int f10649b;

        /* renamed from: c */
        public long f10650c;

        /* renamed from: d */
        public Object f10651d;

        public C2532d(C2333n1 c2333n1) {
            this.f10648a = c2333n1;
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(C2532d c2532d) {
            Object obj = this.f10651d;
            if ((obj == null) != (c2532d.f10651d == null)) {
                return obj != null ? -1 : 1;
            } else if (obj == null) {
                return 0;
            } else {
                int i = this.f10649b - c2532d.f10649b;
                return i != 0 ? i : C2500p0.m18382o(this.f10650c, c2532d.f10650c);
            }
        }

        /* renamed from: b */
        public void m18069b(int i, long j, Object obj) {
            this.f10649b = i;
            this.f10650c = j;
            this.f10651d = obj;
        }
    }

    /* renamed from: c.j.a.a.s0$e */
    /* loaded from: classes.dex */
    public static final class C2533e {

        /* renamed from: a */
        private boolean f10652a;

        /* renamed from: b */
        public C1881i1 f10653b;

        /* renamed from: c */
        public int f10654c;

        /* renamed from: d */
        public boolean f10655d;

        /* renamed from: e */
        public int f10656e;

        /* renamed from: f */
        public boolean f10657f;

        /* renamed from: g */
        public int f10658g;

        public C2533e(C1881i1 c1881i1) {
            this.f10653b = c1881i1;
        }

        /* renamed from: b */
        public void m18067b(int i) {
            this.f10652a |= i > 0;
            this.f10654c += i;
        }

        /* renamed from: c */
        public void m18066c(int i) {
            this.f10652a = true;
            this.f10657f = true;
            this.f10658g = i;
        }

        /* renamed from: d */
        public void m18065d(C1881i1 c1881i1) {
            this.f10652a |= this.f10653b != c1881i1;
            this.f10653b = c1881i1;
        }

        /* renamed from: e */
        public void m18064e(int i) {
            boolean z = true;
            if (!this.f10655d || this.f10656e == 4) {
                this.f10652a = true;
                this.f10655d = true;
                this.f10656e = i;
                return;
            }
            if (i != 4) {
                z = false;
            }
            C2469f.m18571a(z);
        }
    }

    /* renamed from: c.j.a.a.s0$f */
    /* loaded from: classes.dex */
    public interface AbstractC2534f {
        /* renamed from: a */
        void mo18063a(C2533e c2533e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.s0$g */
    /* loaded from: classes.dex */
    public static final class C2535g {

        /* renamed from: a */
        public final AbstractC2240e0.C2241a f10659a;

        /* renamed from: b */
        public final long f10660b;

        /* renamed from: c */
        public final long f10661c;

        /* renamed from: d */
        public final boolean f10662d;

        /* renamed from: e */
        public final boolean f10663e;

        /* renamed from: f */
        public final boolean f10664f;

        public C2535g(AbstractC2240e0.C2241a c2241a, long j, long j2, boolean z, boolean z2, boolean z3) {
            this.f10659a = c2241a;
            this.f10660b = j;
            this.f10661c = j2;
            this.f10662d = z;
            this.f10663e = z2;
            this.f10664f = z3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.s0$h */
    /* loaded from: classes.dex */
    public static final class C2536h {

        /* renamed from: a */
        public final AbstractC2563y1 f10665a;

        /* renamed from: b */
        public final int f10666b;

        /* renamed from: c */
        public final long f10667c;

        public C2536h(AbstractC2563y1 abstractC2563y1, int i, long j) {
            this.f10665a = abstractC2563y1;
            this.f10666b = i;
            this.f10667c = j;
        }
    }

    public C2528s0(AbstractC2521q1[] abstractC2521q1Arr, AbstractC2452n abstractC2452n, C2454o c2454o, AbstractC2568z0 abstractC2568z0, AbstractC4598h abstractC4598h, int i, boolean z, C1652d1 c1652d1, C2548v1 c2548v1, AbstractC2562y0 abstractC2562y0, long j, boolean z2, Looper looper, AbstractC2476h abstractC2476h, AbstractC2534f abstractC2534f) {
        this.f10629q = abstractC2534f;
        this.f10613a = abstractC2521q1Arr;
        this.f10615c = abstractC2452n;
        this.f10616d = c2454o;
        this.f10617e = abstractC2568z0;
        this.f10618f = abstractC4598h;
        this.f10601D = i;
        this.f10602G = z;
        this.f10634v = c2548v1;
        this.f10632t = abstractC2562y0;
        this.f10633u = j;
        this.f10612Q = j;
        this.f10638z = z2;
        this.f10628p = abstractC2476h;
        this.f10624l = abstractC2568z0.mo17803b();
        this.f10625m = abstractC2568z0.mo17804a();
        C1881i1 m20594k = C1881i1.m20594k(c2454o);
        this.f10635w = m20594k;
        this.f10636x = new C2533e(m20594k);
        this.f10614b = new AbstractC2537s1[abstractC2521q1Arr.length];
        for (int i2 = 0; i2 < abstractC2521q1Arr.length; i2++) {
            abstractC2521q1Arr[i2].mo18253l(i2);
            this.f10614b[i2] = abstractC2521q1Arr[i2].mo18254i();
        }
        this.f10626n = new C2331n0(this, abstractC2476h);
        this.f10627o = new ArrayList<>();
        this.f10622j = new AbstractC2563y1.C2566c();
        this.f10623k = new AbstractC2563y1.C2565b();
        abstractC2452n.m18664b(this, abstractC4598h);
        this.f10610O = true;
        Handler handler = new Handler(looper);
        this.f10630r = new C1782e1(c1652d1, handler);
        this.f10631s = new C1806g1(this, c1652d1, handler);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f10620h = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f10621i = looper2;
        this.f10619g = abstractC2476h.mo18517b(looper2, this);
    }

    /* renamed from: A */
    private void m18190A(AbstractC2233b0 abstractC2233b0) {
        if (!this.f10630r.m20862t(abstractC2233b0)) {
            return;
        }
        this.f10630r.m20858x(this.f10608M);
        m18160P();
    }

    /* renamed from: A0 */
    private void m18189A0(C2333n1 c2333n1) {
        if (c2333n1.m19162e() == -9223372036854775807L) {
            m18187B0(c2333n1);
        } else if (this.f10635w.f7983b.m17829q()) {
            this.f10627o.add(new C2532d(c2333n1));
        } else {
            C2532d c2532d = new C2532d(c2333n1);
            AbstractC2563y1 abstractC2563y1 = this.f10635w.f7983b;
            if (!m18097p0(c2532d, abstractC2563y1, abstractC2563y1, this.f10601D, this.f10602G, this.f10622j, this.f10623k)) {
                c2333n1.m19156k(false);
                return;
            }
            this.f10627o.add(c2532d);
            Collections.sort(this.f10627o);
        }
    }

    /* renamed from: B */
    private void m18188B(boolean z) {
        C1704c1 m20873i = this.f10630r.m20873i();
        AbstractC2240e0.C2241a c2241a = m20873i == null ? this.f10635w.f7984c : m20873i.f7393f.f7704a;
        boolean z2 = !this.f10635w.f7992k.equals(c2241a);
        if (z2) {
            this.f10635w = this.f10635w.m20603b(c2241a);
        }
        C1881i1 c1881i1 = this.f10635w;
        c1881i1.f7998q = m20873i == null ? c1881i1.f8000s : m20873i.m21213i();
        this.f10635w.f7999r = m18080y();
        if ((z2 || z) && m20873i != null && m20873i.f7391d) {
            m18115h1(m20873i.m21208n(), m20873i.m21207o());
        }
    }

    /* renamed from: B0 */
    private void m18187B0(C2333n1 c2333n1) {
        if (c2333n1.m19164c() != this.f10621i) {
            this.f10619g.mo18332i(15, c2333n1).sendToTarget();
            return;
        }
        m18117h(c2333n1);
        int i = this.f10635w.f7986e;
        if (i != 3 && i != 2) {
            return;
        }
        this.f10619g.mo18336e(2);
    }

    /* renamed from: C */
    private void m18186C(AbstractC2563y1 abstractC2563y1) {
        C2536h c2536h;
        C2535g m18093r0 = m18093r0(abstractC2563y1, this.f10635w, this.f10607L, this.f10630r, this.f10601D, this.f10602G, this.f10622j, this.f10623k);
        AbstractC2240e0.C2241a c2241a = m18093r0.f10659a;
        long j = m18093r0.f10661c;
        boolean z = m18093r0.f10662d;
        long j2 = m18093r0.f10660b;
        boolean z2 = !this.f10635w.f7984c.equals(c2241a) || j2 != this.f10635w.f8000s;
        long j3 = -9223372036854775807L;
        try {
            if (m18093r0.f10663e) {
                if (this.f10635w.f7986e != 1) {
                    m18149U0(4);
                }
                m18106l0(false, false, false, true);
            }
            try {
                if (!z2) {
                    if (!this.f10630r.m20884E(abstractC2563y1, this.f10608M, m18086v())) {
                        m18083w0(false);
                    }
                } else if (!abstractC2563y1.m17829q()) {
                    for (C1704c1 m20868n = this.f10630r.m20868n(); m20868n != null; m20868n = m20868n.m21212j()) {
                        if (m20868n.f7393f.f7704a.equals(c2241a)) {
                            m20868n.f7393f = this.f10630r.m20866p(abstractC2563y1, m20868n.f7393f);
                        }
                    }
                    j2 = m18079y0(c2241a, j2, z);
                }
                C1881i1 c1881i1 = this.f10635w;
                AbstractC2563y1 abstractC2563y12 = c1881i1.f7983b;
                AbstractC2240e0.C2241a c2241a2 = c1881i1.f7984c;
                if (m18093r0.f10664f) {
                    j3 = j2;
                }
                m18118g1(abstractC2563y1, c2241a, abstractC2563y12, c2241a2, j3);
                if (z2 || j != this.f10635w.f7985d) {
                    this.f10635w = m18178G(c2241a, j2, j);
                }
                m18103m0();
                m18095q0(abstractC2563y1, this.f10635w.f7983b);
                this.f10635w = this.f10635w.m20595j(abstractC2563y1);
                if (!abstractC2563y1.m17829q()) {
                    this.f10607L = null;
                }
                m18188B(false);
            } catch (Throwable th) {
                th = th;
                c2536h = null;
                C1881i1 c1881i12 = this.f10635w;
                AbstractC2563y1 abstractC2563y13 = c1881i12.f7983b;
                AbstractC2240e0.C2241a c2241a3 = c1881i12.f7984c;
                if (m18093r0.f10664f) {
                    j3 = j2;
                }
                C2536h c2536h2 = c2536h;
                m18118g1(abstractC2563y1, c2241a, abstractC2563y13, c2241a3, j3);
                if (z2 || j != this.f10635w.f7985d) {
                    this.f10635w = m18178G(c2241a, j2, j);
                }
                m18103m0();
                m18095q0(abstractC2563y1, this.f10635w.f7983b);
                this.f10635w = this.f10635w.m20595j(abstractC2563y1);
                if (!abstractC2563y1.m17829q()) {
                    this.f10607L = c2536h2;
                }
                m18188B(false);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            c2536h = null;
        }
    }

    /* renamed from: C0 */
    private void m18185C0(final C2333n1 c2333n1) {
        Looper m19164c = c2333n1.m19164c();
        if (m19164c.getThread().isAlive()) {
            this.f10628p.mo18517b(m19164c, null).mo18339b(new Runnable() { // from class: c.j.a.a.y
                @Override // java.lang.Runnable
                public final void run() {
                    C2528s0.this.m18162O(c2333n1);
                }
            });
            return;
        }
        C2509u.m18303h("TAG", "Trying to send message on a dead thread.");
        c2333n1.m19156k(false);
    }

    /* renamed from: D */
    private void m18184D(AbstractC2233b0 abstractC2233b0) {
        if (!this.f10630r.m20862t(abstractC2233b0)) {
            return;
        }
        C1704c1 m20873i = this.f10630r.m20873i();
        m20873i.m21206p(this.f10626n.mo18297c().f9065b, this.f10635w.f7983b);
        m18115h1(m20873i.m21208n(), m20873i.m21207o());
        if (m20873i == this.f10630r.m20868n()) {
            m18101n0(m20873i.f7393f.f7705b);
            m18100o();
            C1881i1 c1881i1 = this.f10635w;
            this.f10635w = m18178G(c1881i1.f7984c, m20873i.f7393f.f7705b, c1881i1.f7985d);
        }
        m18160P();
    }

    /* renamed from: D0 */
    private void m18183D0() {
        AbstractC2521q1[] abstractC2521q1Arr;
        for (AbstractC2521q1 abstractC2521q1 : this.f10613a) {
            if (abstractC2521q1.mo18251q() != null) {
                abstractC2521q1.mo18255h();
            }
        }
    }

    /* renamed from: E */
    private void m18182E(C2090j1 c2090j1, float f, boolean z, boolean z2) {
        AbstractC2521q1[] abstractC2521q1Arr;
        if (z) {
            if (z2) {
                this.f10636x.m18067b(1);
            }
            this.f10635w = this.f10635w.m20598g(c2090j1);
        }
        m18108k1(c2090j1.f9065b);
        for (AbstractC2521q1 abstractC2521q1 : this.f10613a) {
            if (abstractC2521q1 != null) {
                abstractC2521q1.mo11756k(f, c2090j1.f9065b);
            }
        }
    }

    /* renamed from: E0 */
    private void m18181E0(boolean z, AtomicBoolean atomicBoolean) {
        AbstractC2521q1[] abstractC2521q1Arr;
        if (this.f10603H != z) {
            this.f10603H = z;
            if (!z) {
                for (AbstractC2521q1 abstractC2521q1 : this.f10613a) {
                    if (!m18172J(abstractC2521q1)) {
                        abstractC2521q1.reset();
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
    private void m18180F(C2090j1 c2090j1, boolean z) {
        m18182E(c2090j1, c2090j1.f9065b, true, z);
    }

    /* renamed from: F0 */
    private void m18179F0(C2530b c2530b) {
        this.f10636x.m18067b(1);
        if (c2530b.f10642c != -1) {
            this.f10607L = new C2536h(new C2421o1(c2530b.f10640a, c2530b.f10641b), c2530b.f10642c, c2530b.f10643d);
        }
        m18186C(this.f10631s.m20791C(c2530b.f10640a, c2530b.f10641b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: G */
    private C1881i1 m18178G(AbstractC2240e0.C2241a c2241a, long j, long j2) {
        List list;
        C2289s0 c2289s0;
        C2454o c2454o;
        this.f10610O = this.f10610O || j != this.f10635w.f8000s || !c2241a.equals(this.f10635w.f7984c);
        m18103m0();
        C1881i1 c1881i1 = this.f10635w;
        C2289s0 c2289s02 = c1881i1.f7989h;
        C2454o c2454o2 = c1881i1.f7990i;
        List list2 = c1881i1.f7991j;
        if (this.f10631s.m20772r()) {
            C1704c1 m20868n = this.f10630r.m20868n();
            C2289s0 m21208n = m20868n == null ? C2289s0.f9667a : m20868n.m21208n();
            C2454o m21207o = m20868n == null ? this.f10616d : m20868n.m21207o();
            List m18094r = m18094r(m21207o.f10410c);
            if (m20868n != null) {
                C1774d1 c1774d1 = m20868n.f7393f;
                if (c1774d1.f7706c != j2) {
                    m20868n.f7393f = c1774d1.m20898a(j2);
                }
            }
            c2289s0 = m21208n;
            c2454o = m21207o;
            list = m18094r;
        } else if (!c2241a.equals(this.f10635w.f7984c)) {
            c2289s0 = C2289s0.f9667a;
            c2454o = this.f10616d;
            list = AbstractC2758q.m17206p();
        } else {
            list = list2;
            c2289s0 = c2289s02;
            c2454o = c2454o2;
        }
        return this.f10635w.m20602c(c2241a, j, j2, m18080y(), c2289s0, c2454o, list);
    }

    /* renamed from: H */
    private boolean m18176H() {
        C1704c1 m20867o = this.f10630r.m20867o();
        if (!m20867o.f7391d) {
            return false;
        }
        int i = 0;
        while (true) {
            AbstractC2521q1[] abstractC2521q1Arr = this.f10613a;
            if (i >= abstractC2521q1Arr.length) {
                return true;
            }
            AbstractC2521q1 abstractC2521q1 = abstractC2521q1Arr[i];
            AbstractC2273n0 abstractC2273n0 = m20867o.f7390c[i];
            if (abstractC2521q1.mo18251q() != abstractC2273n0 || (abstractC2273n0 != null && !abstractC2521q1.mo18257f())) {
                break;
            }
            i++;
        }
        return false;
    }

    /* renamed from: H0 */
    private void m18175H0(boolean z) {
        if (z == this.f10605J) {
            return;
        }
        this.f10605J = z;
        C1881i1 c1881i1 = this.f10635w;
        int i = c1881i1.f7986e;
        if (z || i == 4 || i == 1) {
            this.f10635w = c1881i1.m20601d(z);
        } else {
            this.f10619g.mo18336e(2);
        }
    }

    /* renamed from: I */
    private boolean m18174I() {
        C1704c1 m20873i = this.f10630r.m20873i();
        return (m20873i == null || m20873i.m21211k() == Long.MIN_VALUE) ? false : true;
    }

    /* renamed from: I0 */
    private void m18173I0(boolean z) {
        this.f10638z = z;
        m18103m0();
        if (!this.f10598A || this.f10630r.m20867o() == this.f10630r.m20868n()) {
            return;
        }
        m18083w0(true);
        m18188B(false);
    }

    /* renamed from: J */
    private static boolean m18172J(AbstractC2521q1 abstractC2521q1) {
        return abstractC2521q1.getState() != 0;
    }

    /* renamed from: K */
    private boolean m18170K() {
        C1704c1 m20868n = this.f10630r.m20868n();
        long j = m20868n.f7393f.f7708e;
        return m20868n.f7391d && (j == -9223372036854775807L || this.f10635w.f8000s < j || !m18143X0());
    }

    /* renamed from: K0 */
    private void m18169K0(boolean z, int i, boolean z2, int i2) {
        this.f10636x.m18067b(z2 ? 1 : 0);
        this.f10636x.m18066c(i2);
        this.f10635w = this.f10635w.m20600e(z, i);
        this.f10599B = false;
        m18137a0(z);
        if (!m18143X0()) {
            m18124e1();
            m18111j1();
            return;
        }
        int i3 = this.f10635w.f7986e;
        if (i3 == 3) {
            m18133b1();
        } else if (i3 != 2) {
            return;
        }
        this.f10619g.mo18336e(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public /* synthetic */ Boolean m18166M() {
        return Boolean.valueOf(this.f10637y);
    }

    /* renamed from: M0 */
    private void m18165M0(C2090j1 c2090j1) {
        this.f10626n.mo18296d(c2090j1);
        m18180F(this.f10626n.mo18297c(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public /* synthetic */ void m18162O(C2333n1 c2333n1) {
        try {
            m18117h(c2333n1);
        } catch (C2456p0 e) {
            C2509u.m18307d("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }

    /* renamed from: O0 */
    private void m18161O0(int i) {
        this.f10601D = i;
        if (!this.f10630r.m20883F(this.f10635w.f7983b, i)) {
            m18083w0(true);
        }
        m18188B(false);
    }

    /* renamed from: P */
    private void m18160P() {
        boolean m18145W0 = m18145W0();
        this.f10600C = m18145W0;
        if (m18145W0) {
            this.f10630r.m20873i().m21218d(this.f10608M);
        }
        m18121f1();
    }

    /* renamed from: Q */
    private void m18158Q() {
        this.f10636x.m18065d(this.f10635w);
        if (this.f10636x.f10652a) {
            this.f10629q.mo18063a(this.f10636x);
            this.f10636x = new C2533e(this.f10635w);
        }
    }

    /* renamed from: Q0 */
    private void m18157Q0(C2548v1 c2548v1) {
        this.f10634v = c2548v1;
    }

    /* renamed from: R */
    private boolean m18156R(long j, long j2) {
        if (!this.f10605J || !this.f10604I) {
            m18087u0(j, j2);
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
        r3 = r7.f10627o.get(r1 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0045, code lost:
        if (r3 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0047, code lost:
        r4 = r3.f10649b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
        if (r4 > r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        if (r4 != r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
        if (r3.f10650c <= r8) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
        r1 = r1 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
        if (r1 <= 0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
        if (r1 >= r7.f10627o.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
        r3 = r7.f10627o.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
        if (r3 == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006e, code lost:
        if (r3.f10651d == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0070, code lost:
        r4 = r3.f10649b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
        if (r4 < r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0074, code lost:
        if (r4 != r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
        if (r3.f10650c > r8) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007c, code lost:
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
        if (r1 >= r7.f10627o.size()) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0087, code lost:
        if (r3 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
        if (r3.f10651d == null) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
        if (r3.f10649b != r0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0091, code lost:
        r4 = r3.f10650c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0095, code lost:
        if (r4 <= r8) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0099, code lost:
        if (r4 > r10) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009b, code lost:
        m18187B0(r3.f10648a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a6, code lost:
        if (r3.f10648a.m19165b() != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ae, code lost:
        if (r3.f10648a.m19157j() == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b1, code lost:
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bf, code lost:
        if (r1 >= r7.f10627o.size()) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ca, code lost:
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c1, code lost:
        r3 = r7.f10627o.get(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b4, code lost:
        r7.f10627o.remove(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00cc, code lost:
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d3, code lost:
        if (r3.f10648a.m19165b() != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e2, code lost:
        throw r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00dd, code lost:
        r7.f10627o.remove(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e3, code lost:
        r7.f10609N = r1;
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
    private void m18154S(long j, long j2) {
        if (this.f10627o.isEmpty() || this.f10635w.f7984c.m19484b()) {
            return;
        }
        if (this.f10610O) {
            j--;
            this.f10610O = false;
        }
        C1881i1 c1881i1 = this.f10635w;
        int mo13136b = c1881i1.f7983b.mo13136b(c1881i1.f7984c.f9447a);
        int min = Math.min(this.f10609N, this.f10627o.size());
    }

    /* renamed from: S0 */
    private void m18153S0(boolean z) {
        this.f10602G = z;
        if (!this.f10630r.m20882G(this.f10635w.f7983b, z)) {
            m18083w0(true);
        }
        m18188B(false);
    }

    /* renamed from: T */
    private void m18152T() {
        C1774d1 m20869m;
        this.f10630r.m20858x(this.f10608M);
        if (this.f10630r.m20886C() && (m20869m = this.f10630r.m20869m(this.f10608M, this.f10635w)) != null) {
            C1704c1 m20876f = this.f10630r.m20876f(this.f10614b, this.f10615c, this.f10617e.mo17798g(), this.f10631s, m20869m, this.f10616d);
            m20876f.f7388a.mo12621q(this, m20869m.f7705b);
            if (this.f10630r.m20868n() == m20876f) {
                m18101n0(m20876f.m21209m());
            }
            m18188B(false);
        }
        if (!this.f10600C) {
            m18160P();
            return;
        }
        this.f10600C = m18174I();
        m18121f1();
    }

    /* renamed from: T0 */
    private void m18151T0(AbstractC2280p0 abstractC2280p0) {
        this.f10636x.m18067b(1);
        m18186C(this.f10631s.m20790D(abstractC2280p0));
    }

    /* renamed from: U */
    private void m18150U() {
        boolean z = false;
        while (m18147V0()) {
            if (z) {
                m18158Q();
            }
            C1704c1 m20868n = this.f10630r.m20868n();
            C1704c1 m20881a = this.f10630r.m20881a();
            C1774d1 c1774d1 = m20881a.f7393f;
            this.f10635w = m18178G(c1774d1.f7704a, c1774d1.f7705b, c1774d1.f7706c);
            this.f10636x.m18064e(m20868n.f7393f.f7709f ? 0 : 3);
            AbstractC2563y1 abstractC2563y1 = this.f10635w.f7983b;
            m18118g1(abstractC2563y1, m20881a.f7393f.f7704a, abstractC2563y1, m20868n.f7393f.f7704a, -9223372036854775807L);
            m18103m0();
            m18111j1();
            z = true;
        }
    }

    /* renamed from: U0 */
    private void m18149U0(int i) {
        C1881i1 c1881i1 = this.f10635w;
        if (c1881i1.f7986e != i) {
            this.f10635w = c1881i1.m20597h(i);
        }
    }

    /* renamed from: V */
    private void m18148V() {
        C1704c1 m20867o = this.f10630r.m20867o();
        if (m20867o == null) {
            return;
        }
        int i = 0;
        if (m20867o.m21212j() != null && !this.f10598A) {
            if (!m18176H()) {
                return;
            }
            if (!m20867o.m21212j().f7391d && this.f10608M < m20867o.m21212j().m21209m()) {
                return;
            }
            C2454o m21207o = m20867o.m21207o();
            C1704c1 m20880b = this.f10630r.m20880b();
            C2454o m21207o2 = m20880b.m21207o();
            if (m20880b.f7391d && m20880b.f7388a.mo12622p() != -9223372036854775807L) {
                m18183D0();
                return;
            }
            for (int i2 = 0; i2 < this.f10613a.length; i2++) {
                boolean m18658c = m21207o.m18658c(i2);
                boolean m18658c2 = m21207o2.m18658c(i2);
                if (m18658c && !this.f10613a[i2].mo18247u()) {
                    boolean z = this.f10614b[i2].getTrackType() == 7;
                    C2540t1 c2540t1 = m21207o.f10409b[i2];
                    C2540t1 c2540t12 = m21207o2.f10409b[i2];
                    if (!m18658c2 || !c2540t12.equals(c2540t1) || z) {
                        this.f10613a[i2].mo18255h();
                    }
                }
            }
        } else if (m20867o.f7393f.f7711h || this.f10598A) {
            while (true) {
                AbstractC2521q1[] abstractC2521q1Arr = this.f10613a;
                if (i >= abstractC2521q1Arr.length) {
                    return;
                }
                AbstractC2521q1 abstractC2521q1 = abstractC2521q1Arr[i];
                AbstractC2273n0 abstractC2273n0 = m20867o.f7390c[i];
                if (abstractC2273n0 != null && abstractC2521q1.mo18251q() == abstractC2273n0 && abstractC2521q1.mo18257f()) {
                    abstractC2521q1.mo18255h();
                }
                i++;
            }
        }
    }

    /* renamed from: V0 */
    private boolean m18147V0() {
        C1704c1 m20868n;
        C1704c1 m21212j;
        return m18143X0() && !this.f10598A && (m20868n = this.f10630r.m20868n()) != null && (m21212j = m20868n.m21212j()) != null && this.f10608M >= m21212j.m21209m() && m21212j.f7394g;
    }

    /* renamed from: W */
    private void m18146W() {
        C1704c1 m20867o = this.f10630r.m20867o();
        if (m20867o == null || this.f10630r.m20868n() == m20867o || m20867o.f7394g || !m18112j0()) {
            return;
        }
        m18100o();
    }

    /* renamed from: W0 */
    private boolean m18145W0() {
        if (!m18174I()) {
            return false;
        }
        C1704c1 m20873i = this.f10630r.m20873i();
        return this.f10617e.mo17799f(m20873i == this.f10630r.m20868n() ? m20873i.m21197y(this.f10608M) : m20873i.m21197y(this.f10608M) - m20873i.f7393f.f7705b, m18078z(m20873i.m21211k()), this.f10626n.mo18297c().f9065b);
    }

    /* renamed from: X */
    private void m18144X() {
        m18186C(this.f10631s.m20782h());
    }

    /* renamed from: X0 */
    private boolean m18143X0() {
        C1881i1 c1881i1 = this.f10635w;
        return c1881i1.f7993l && c1881i1.f7994m == 0;
    }

    /* renamed from: Y */
    private void m18142Y(C2531c c2531c) {
        this.f10636x.m18067b(1);
        m18186C(this.f10631s.m20768v(c2531c.f10644a, c2531c.f10645b, c2531c.f10646c, c2531c.f10647d));
    }

    /* renamed from: Y0 */
    private boolean m18141Y0(boolean z) {
        if (this.f10606K == 0) {
            return m18170K();
        }
        if (!z) {
            return false;
        }
        C1881i1 c1881i1 = this.f10635w;
        if (!c1881i1.f7988g) {
            return true;
        }
        long mo17842c = m18139Z0(c1881i1.f7983b, this.f10630r.m20868n().f7393f.f7704a) ? this.f10632t.mo17842c() : -9223372036854775807L;
        C1704c1 m20873i = this.f10630r.m20873i();
        return (m20873i.m21205q() && m20873i.f7393f.f7711h) || (m20873i.f7393f.f7704a.m19484b() && !m20873i.f7391d) || this.f10617e.mo17800e(m18080y(), this.f10626n.mo18297c().f9065b, this.f10599B, mo17842c);
    }

    /* renamed from: Z */
    private void m18140Z() {
        AbstractC2441h[] abstractC2441hArr;
        for (C1704c1 m20868n = this.f10630r.m20868n(); m20868n != null; m20868n = m20868n.m21212j()) {
            for (AbstractC2441h abstractC2441h : m20868n.m21207o().f10410c) {
                if (abstractC2441h != null) {
                    abstractC2441h.mo18691r();
                }
            }
        }
    }

    /* renamed from: Z0 */
    private boolean m18139Z0(AbstractC2563y1 abstractC2563y1, AbstractC2240e0.C2241a c2241a) {
        if (c2241a.m19484b() || abstractC2563y1.m17829q()) {
            return false;
        }
        abstractC2563y1.m17830n(abstractC2563y1.mo17834h(c2241a.f9447a, this.f10623k).f10834c, this.f10622j);
        if (!this.f10622j.m17806f()) {
            return false;
        }
        AbstractC2563y1.C2566c c2566c = this.f10622j;
        return c2566c.f10848k && c2566c.f10845h != -9223372036854775807L;
    }

    /* renamed from: a0 */
    private void m18137a0(boolean z) {
        AbstractC2441h[] abstractC2441hArr;
        for (C1704c1 m20868n = this.f10630r.m20868n(); m20868n != null; m20868n = m20868n.m21212j()) {
            for (AbstractC2441h abstractC2441h : m20868n.m21207o().f10410c) {
                if (abstractC2441h != null) {
                    abstractC2441h.mo18697f(z);
                }
            }
        }
    }

    /* renamed from: a1 */
    private static boolean m18136a1(C1881i1 c1881i1, AbstractC2563y1.C2565b c2565b, AbstractC2563y1.C2566c c2566c) {
        AbstractC2240e0.C2241a c2241a = c1881i1.f7984c;
        AbstractC2563y1 abstractC2563y1 = c1881i1.f7983b;
        return c2241a.m19484b() || abstractC2563y1.m17829q() || abstractC2563y1.m17830n(abstractC2563y1.mo17834h(c2241a.f9447a, c2565b).f10834c, c2566c).f10851n;
    }

    /* renamed from: b0 */
    private void m18134b0() {
        AbstractC2441h[] abstractC2441hArr;
        for (C1704c1 m20868n = this.f10630r.m20868n(); m20868n != null; m20868n = m20868n.m21212j()) {
            for (AbstractC2441h abstractC2441h : m20868n.m21207o().f10410c) {
                if (abstractC2441h != null) {
                    abstractC2441h.mo18690s();
                }
            }
        }
    }

    /* renamed from: b1 */
    private void m18133b1() {
        AbstractC2521q1[] abstractC2521q1Arr;
        this.f10599B = false;
        this.f10626n.m19170g();
        for (AbstractC2521q1 abstractC2521q1 : this.f10613a) {
            if (m18172J(abstractC2521q1)) {
                abstractC2521q1.start();
            }
        }
    }

    /* renamed from: d1 */
    private void m18127d1(boolean z, boolean z2) {
        m18106l0(z || !this.f10603H, false, true, false);
        this.f10636x.m18067b(z2 ? 1 : 0);
        this.f10617e.mo17797h();
        m18149U0(1);
    }

    /* renamed from: e0 */
    private void m18125e0() {
        this.f10636x.m18067b(1);
        m18106l0(false, false, false, true);
        this.f10617e.onPrepared();
        m18149U0(this.f10635w.f7983b.m17829q() ? 4 : 2);
        this.f10631s.m20767w(this.f10618f.mo11907c());
        this.f10619g.mo18336e(2);
    }

    /* renamed from: e1 */
    private void m18124e1() {
        AbstractC2521q1[] abstractC2521q1Arr;
        this.f10626n.m19169h();
        for (AbstractC2521q1 abstractC2521q1 : this.f10613a) {
            if (m18172J(abstractC2521q1)) {
                m18096q(abstractC2521q1);
            }
        }
    }

    /* renamed from: f */
    private void m18123f(C2530b c2530b, int i) {
        this.f10636x.m18067b(1);
        C1806g1 c1806g1 = this.f10631s;
        if (i == -1) {
            i = c1806g1.m20774p();
        }
        m18186C(c1806g1.m20785e(i, c2530b.f10640a, c2530b.f10641b));
    }

    /* renamed from: f1 */
    private void m18121f1() {
        C1704c1 m20873i = this.f10630r.m20873i();
        boolean z = this.f10600C || (m20873i != null && m20873i.f7388a.mo12632d());
        C1881i1 c1881i1 = this.f10635w;
        if (z != c1881i1.f7988g) {
            this.f10635w = c1881i1.m20604a(z);
        }
    }

    /* renamed from: g */
    private void m18120g(C2456p0 c2456p0) {
        C2469f.m18571a(c2456p0.f10420h && c2456p0.f10413a == 1);
        try {
            m18083w0(true);
        } catch (Exception e) {
            c2456p0.addSuppressed(e);
            throw c2456p0;
        }
    }

    /* renamed from: g0 */
    private void m18119g0() {
        m18106l0(true, false, true, false);
        this.f10617e.mo17801d();
        m18149U0(1);
        this.f10620h.quit();
        synchronized (this) {
            this.f10637y = true;
            notifyAll();
        }
    }

    /* renamed from: g1 */
    private void m18118g1(AbstractC2563y1 abstractC2563y1, AbstractC2240e0.C2241a c2241a, AbstractC2563y1 abstractC2563y12, AbstractC2240e0.C2241a c2241a2, long j) {
        if (abstractC2563y1.m17829q() || !m18139Z0(abstractC2563y1, c2241a)) {
            return;
        }
        abstractC2563y1.m17830n(abstractC2563y1.mo17834h(c2241a.f9447a, this.f10623k).f10834c, this.f10622j);
        this.f10632t.mo17844a((C1627a1.C1633f) C2500p0.m18394i(this.f10622j.f10850m));
        if (j != -9223372036854775807L) {
            this.f10632t.mo17840e(m18088u(abstractC2563y1, c2241a.f9447a, j));
            return;
        }
        Object obj = this.f10622j.f10840c;
        Object obj2 = null;
        if (!abstractC2563y12.m17829q()) {
            obj2 = abstractC2563y12.m17830n(abstractC2563y12.mo17834h(c2241a2.f9447a, this.f10623k).f10834c, this.f10622j).f10840c;
        }
        if (C2500p0.m18408b(obj2, obj)) {
            return;
        }
        this.f10632t.mo17840e(-9223372036854775807L);
    }

    /* renamed from: h */
    private void m18117h(C2333n1 c2333n1) {
        if (c2333n1.m19157j()) {
            return;
        }
        try {
            c2333n1.m19161f().mo11752p(c2333n1.m19159h(), c2333n1.m19163d());
        } finally {
            c2333n1.m19156k(true);
        }
    }

    /* renamed from: h0 */
    private void m18116h0(int i, int i2, AbstractC2280p0 abstractC2280p0) {
        this.f10636x.m18067b(1);
        m18186C(this.f10631s.m20793A(i, i2, abstractC2280p0));
    }

    /* renamed from: h1 */
    private void m18115h1(C2289s0 c2289s0, C2454o c2454o) {
        this.f10617e.mo17802c(this.f10613a, c2289s0, c2454o.f10410c);
    }

    /* renamed from: i1 */
    private void m18113i1() {
        if (this.f10635w.f7983b.m17829q() || !this.f10631s.m20772r()) {
            return;
        }
        m18152T();
        m18148V();
        m18146W();
        m18150U();
    }

    /* renamed from: j0 */
    private boolean m18112j0() {
        C1704c1 m20867o = this.f10630r.m20867o();
        C2454o m21207o = m20867o.m21207o();
        int i = 0;
        boolean z = false;
        while (true) {
            AbstractC2521q1[] abstractC2521q1Arr = this.f10613a;
            if (i < abstractC2521q1Arr.length) {
                AbstractC2521q1 abstractC2521q1 = abstractC2521q1Arr[i];
                if (m18172J(abstractC2521q1)) {
                    boolean z2 = abstractC2521q1.mo18251q() != m20867o.f7390c[i];
                    if (!m21207o.m18658c(i) || z2) {
                        if (!abstractC2521q1.mo18247u()) {
                            abstractC2521q1.mo18256g(m18090t(m21207o.f10410c[i]), m20867o.f7390c[i], m20867o.m21209m(), m20867o.m21210l());
                        } else if (abstractC2521q1.mo11848b()) {
                            m18107l(abstractC2521q1);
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
    private void m18111j1() {
        C1704c1 m20868n = this.f10630r.m20868n();
        if (m20868n == null) {
            return;
        }
        long mo12622p = m20868n.f7391d ? m20868n.f7388a.mo12622p() : -9223372036854775807L;
        if (mo12622p != -9223372036854775807L) {
            m18101n0(mo12622p);
            if (mo12622p != this.f10635w.f8000s) {
                C1881i1 c1881i1 = this.f10635w;
                this.f10635w = m18178G(c1881i1.f7984c, mo12622p, c1881i1.f7985d);
                this.f10636x.m18064e(4);
            }
        } else {
            long m19168i = this.f10626n.m19168i(m20868n != this.f10630r.m20867o());
            this.f10608M = m19168i;
            long m21197y = m20868n.m21197y(m19168i);
            m18154S(this.f10635w.f8000s, m21197y);
            this.f10635w.f8000s = m21197y;
        }
        this.f10635w.f7998q = this.f10630r.m20873i().m21213i();
        this.f10635w.f7999r = m18080y();
        C1881i1 c1881i12 = this.f10635w;
        if (!c1881i12.f7993l || c1881i12.f7986e != 3 || !m18139Z0(c1881i12.f7983b, c1881i12.f7984c) || this.f10635w.f7995n.f9065b != 1.0f) {
            return;
        }
        float mo17843b = this.f10632t.mo17843b(m18092s(), m18080y());
        if (this.f10626n.mo18297c().f9065b == mo17843b) {
            return;
        }
        this.f10626n.mo18296d(this.f10635w.f7995n.m19886b(mo17843b));
        m18182E(this.f10635w.f7995n, this.f10626n.mo18297c().f9065b, false, false);
    }

    /* renamed from: k0 */
    private void m18109k0() {
        float f = this.f10626n.mo18297c().f9065b;
        C1704c1 m20867o = this.f10630r.m20867o();
        boolean z = true;
        for (C1704c1 m20868n = this.f10630r.m20868n(); m20868n != null && m20868n.f7391d; m20868n = m20868n.m21212j()) {
            C2454o m21200v = m20868n.m21200v(f, this.f10635w.f7983b);
            int i = 0;
            if (!m21200v.m18660a(m20868n.m21207o())) {
                C1782e1 c1782e1 = this.f10630r;
                if (z) {
                    C1704c1 m20868n2 = c1782e1.m20868n();
                    boolean m20857y = this.f10630r.m20857y(m20868n2);
                    boolean[] zArr = new boolean[this.f10613a.length];
                    long m21220b = m20868n2.m21220b(m21200v, this.f10635w.f8000s, m20857y, zArr);
                    C1881i1 c1881i1 = this.f10635w;
                    C1881i1 m18178G = m18178G(c1881i1.f7984c, m21220b, c1881i1.f7985d);
                    this.f10635w = m18178G;
                    if (m18178G.f7986e != 4 && m21220b != m18178G.f8000s) {
                        this.f10636x.m18064e(4);
                        m18101n0(m21220b);
                    }
                    boolean[] zArr2 = new boolean[this.f10613a.length];
                    while (true) {
                        AbstractC2521q1[] abstractC2521q1Arr = this.f10613a;
                        if (i >= abstractC2521q1Arr.length) {
                            break;
                        }
                        AbstractC2521q1 abstractC2521q1 = abstractC2521q1Arr[i];
                        zArr2[i] = m18172J(abstractC2521q1);
                        AbstractC2273n0 abstractC2273n0 = m20868n2.f7390c[i];
                        if (zArr2[i]) {
                            if (abstractC2273n0 != abstractC2521q1.mo18251q()) {
                                m18107l(abstractC2521q1);
                            } else if (zArr[i]) {
                                abstractC2521q1.mo18248t(this.f10608M);
                            }
                        }
                        i++;
                    }
                    m18098p(zArr2);
                } else {
                    c1782e1.m20857y(m20868n);
                    if (m20868n.f7391d) {
                        m20868n.m21221a(m21200v, Math.max(m20868n.f7393f.f7705b, m20868n.m21197y(this.f10608M)), false);
                    }
                }
                m18188B(true);
                if (this.f10635w.f7986e == 4) {
                    return;
                }
                m18160P();
                m18111j1();
                this.f10619g.mo18336e(2);
                return;
            }
            if (m20868n == m20867o) {
                z = false;
            }
        }
    }

    /* renamed from: k1 */
    private void m18108k1(float f) {
        AbstractC2441h[] abstractC2441hArr;
        for (C1704c1 m20868n = this.f10630r.m20868n(); m20868n != null; m20868n = m20868n.m21212j()) {
            for (AbstractC2441h abstractC2441h : m20868n.m21207o().f10410c) {
                if (abstractC2441h != null) {
                    abstractC2441h.mo18692p(f);
                }
            }
        }
    }

    /* renamed from: l */
    private void m18107l(AbstractC2521q1 abstractC2521q1) {
        if (!m18172J(abstractC2521q1)) {
            return;
        }
        this.f10626n.m19174a(abstractC2521q1);
        m18096q(abstractC2521q1);
        abstractC2521q1.mo18258e();
        this.f10606K--;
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
    private void m18106l0(boolean z, boolean z2, boolean z3, boolean z4) {
        AbstractC2240e0.C2241a c2241a;
        long j;
        long j2;
        boolean z5;
        this.f10619g.mo18333h(2);
        this.f10599B = false;
        this.f10626n.m19169h();
        this.f10608M = 0L;
        for (AbstractC2521q1 abstractC2521q1 : this.f10613a) {
            try {
                m18107l(abstractC2521q1);
            } catch (C2456p0 | RuntimeException e) {
                C2509u.m18307d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        if (z) {
            for (AbstractC2521q1 abstractC2521q12 : this.f10613a) {
                try {
                    abstractC2521q12.reset();
                } catch (RuntimeException e2) {
                    C2509u.m18307d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.f10606K = 0;
        C1881i1 c1881i1 = this.f10635w;
        AbstractC2240e0.C2241a c2241a2 = c1881i1.f7984c;
        long j3 = c1881i1.f8000s;
        long j4 = m18136a1(this.f10635w, this.f10623k, this.f10622j) ? this.f10635w.f7985d : this.f10635w.f8000s;
        if (z2) {
            this.f10607L = null;
            Pair<AbstractC2240e0.C2241a, Long> m18084w = m18084w(this.f10635w.f7983b);
            AbstractC2240e0.C2241a c2241a3 = (AbstractC2240e0.C2241a) m18084w.first;
            long longValue = ((Long) m18084w.second).longValue();
            if (!c2241a3.equals(this.f10635w.f7984c)) {
                z5 = true;
                c2241a = c2241a3;
                j = longValue;
                j2 = -9223372036854775807L;
                this.f10630r.m20877e();
                this.f10600C = false;
                C1881i1 c1881i12 = this.f10635w;
                AbstractC2563y1 abstractC2563y1 = c1881i12.f7983b;
                int i = c1881i12.f7986e;
                C2456p0 c2456p0 = !z4 ? null : c1881i12.f7987f;
                C2289s0 c2289s0 = !z5 ? C2289s0.f9667a : c1881i12.f7989h;
                C2454o c2454o = !z5 ? this.f10616d : c1881i12.f7990i;
                List m17206p = !z5 ? AbstractC2758q.m17206p() : c1881i12.f7991j;
                C1881i1 c1881i13 = this.f10635w;
                this.f10635w = new C1881i1(abstractC2563y1, c2241a, j2, i, c2456p0, false, c2289s0, c2454o, m17206p, c2241a, c1881i13.f7993l, c1881i13.f7994m, c1881i13.f7995n, j, 0L, j, this.f10605J, false);
                if (z3) {
                    this.f10631s.m20765y();
                }
                this.f10611P = null;
            }
            c2241a = c2241a3;
            j = longValue;
            j2 = -9223372036854775807L;
        } else {
            c2241a = c2241a2;
            j = j3;
            j2 = j4;
        }
        z5 = false;
        this.f10630r.m20877e();
        this.f10600C = false;
        C1881i1 c1881i122 = this.f10635w;
        AbstractC2563y1 abstractC2563y12 = c1881i122.f7983b;
        int i2 = c1881i122.f7986e;
        if (!z4) {
        }
        C2289s0 c2289s02 = !z5 ? C2289s0.f9667a : c1881i122.f7989h;
        C2454o c2454o2 = !z5 ? this.f10616d : c1881i122.f7990i;
        List m17206p2 = !z5 ? AbstractC2758q.m17206p() : c1881i122.f7991j;
        C1881i1 c1881i132 = this.f10635w;
        this.f10635w = new C1881i1(abstractC2563y12, c2241a, j2, i2, c2456p0, false, c2289s02, c2454o2, m17206p2, c2241a, c1881i132.f7993l, c1881i132.f7994m, c1881i132.f7995n, j, 0L, j, this.f10605J, false);
        if (z3) {
        }
        this.f10611P = null;
    }

    /* renamed from: l1 */
    private synchronized void m18105l1(AbstractC2677k<Boolean> abstractC2677k, long j) {
        long mo18516c = this.f10628p.mo18516c() + j;
        boolean z = false;
        while (!abstractC2677k.get().booleanValue() && j > 0) {
            try {
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            j = mo18516c - this.f10628p.mo18516c();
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
    private void m18104m() {
        boolean z;
        boolean z2;
        boolean z3;
        C1881i1 c1881i1;
        int i;
        boolean z4;
        C1881i1 c1881i12;
        long mo18518a = this.f10628p.mo18518a();
        m18113i1();
        int i2 = this.f10635w.f7986e;
        if (i2 == 1 || i2 == 4) {
            this.f10619g.mo18333h(2);
            return;
        }
        C1704c1 m20868n = this.f10630r.m20868n();
        if (m20868n == null) {
            m18087u0(mo18518a, 10L);
            return;
        }
        C2496n0.m18474a("doSomeWork");
        m18111j1();
        if (m20868n.f7391d) {
            long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            m20868n.f7388a.mo12617u(this.f10635w.f8000s - this.f10624l, this.f10625m);
            int i3 = 0;
            z = true;
            z2 = true;
            while (true) {
                AbstractC2521q1[] abstractC2521q1Arr = this.f10613a;
                if (i3 >= abstractC2521q1Arr.length) {
                    break;
                }
                AbstractC2521q1 abstractC2521q1 = abstractC2521q1Arr[i3];
                if (m18172J(abstractC2521q1)) {
                    abstractC2521q1.mo11847o(this.f10608M, elapsedRealtime);
                    z = z && abstractC2521q1.mo11848b();
                    boolean z5 = m20868n.f7390c[i3] != abstractC2521q1.mo18251q();
                    boolean z6 = z5 || (!z5 && abstractC2521q1.mo18257f()) || abstractC2521q1.isReady() || abstractC2521q1.mo11848b();
                    z2 = z2 && z6;
                    if (!z6) {
                        abstractC2521q1.mo18250r();
                    }
                }
                i3++;
            }
        } else {
            m20868n.f7388a.mo12625m();
            z = true;
            z2 = true;
        }
        long j = m20868n.f7393f.f7708e;
        boolean z7 = z && m20868n.f7391d && (j == -9223372036854775807L || j <= this.f10635w.f8000s);
        if (z7 && this.f10598A) {
            this.f10598A = false;
            m18169K0(false, this.f10635w.f7994m, false, 5);
        }
        if (!z7 || !m20868n.f7393f.f7711h) {
            if (this.f10635w.f7986e == 2 && m18141Y0(z2)) {
                m18149U0(3);
                this.f10611P = null;
                if (m18143X0()) {
                    m18133b1();
                }
            } else if (this.f10635w.f7986e == 3 && (this.f10606K != 0 ? !z2 : !m18170K())) {
                this.f10599B = m18143X0();
                m18149U0(2);
                if (this.f10599B) {
                    m18134b0();
                    this.f10632t.mo17841d();
                }
            }
            if (this.f10635w.f7986e == 2) {
                int i4 = 0;
                while (true) {
                    AbstractC2521q1[] abstractC2521q1Arr2 = this.f10613a;
                    if (i4 >= abstractC2521q1Arr2.length) {
                        break;
                    }
                    if (m18172J(abstractC2521q1Arr2[i4]) && this.f10613a[i4].mo18251q() == m20868n.f7390c[i4]) {
                        this.f10613a[i4].mo18250r();
                    }
                    i4++;
                }
                C1881i1 c1881i13 = this.f10635w;
                if (!c1881i13.f7988g && c1881i13.f7999r < 500000 && m18174I()) {
                    throw new IllegalStateException("Playback stuck buffering and not loading");
                }
            }
            z3 = this.f10605J;
            c1881i1 = this.f10635w;
            if (z3 != c1881i1.f7996o) {
                this.f10635w = c1881i1.m20601d(z3);
            }
            if ((m18143X0() || this.f10635w.f7986e != 3) && (i = this.f10635w.f7986e) != 2) {
                if (this.f10606K != 0 || i == 4) {
                    this.f10619g.mo18333h(2);
                } else {
                    m18087u0(mo18518a, 1000L);
                }
                z4 = false;
            } else {
                z4 = !m18156R(mo18518a, 10L);
            }
            c1881i12 = this.f10635w;
            if (c1881i12.f7997p != z4) {
                this.f10635w = c1881i12.m20596i(z4);
            }
            this.f10604I = false;
            C2496n0.m18472c();
        }
        m18149U0(4);
        m18124e1();
        if (this.f10635w.f7986e == 2) {
        }
        z3 = this.f10605J;
        c1881i1 = this.f10635w;
        if (z3 != c1881i1.f7996o) {
        }
        if (m18143X0()) {
        }
        if (this.f10606K != 0) {
        }
        this.f10619g.mo18333h(2);
        z4 = false;
        c1881i12 = this.f10635w;
        if (c1881i12.f7997p != z4) {
        }
        this.f10604I = false;
        C2496n0.m18472c();
    }

    /* renamed from: m0 */
    private void m18103m0() {
        C1704c1 m20868n = this.f10630r.m20868n();
        this.f10598A = m20868n != null && m20868n.f7393f.f7710g && this.f10638z;
    }

    /* renamed from: n */
    private void m18102n(int i, boolean z) {
        AbstractC2521q1 abstractC2521q1 = this.f10613a[i];
        if (m18172J(abstractC2521q1)) {
            return;
        }
        C1704c1 m20867o = this.f10630r.m20867o();
        boolean z2 = m20867o == this.f10630r.m20868n();
        C2454o m21207o = m20867o.m21207o();
        C2540t1 c2540t1 = m21207o.f10409b[i];
        C2545v0[] m18090t = m18090t(m21207o.f10410c[i]);
        boolean z3 = m18143X0() && this.f10635w.f7986e == 3;
        boolean z4 = !z && z3;
        this.f10606K++;
        abstractC2521q1.mo18252m(c2540t1, m18090t, m20867o.f7390c[i], this.f10608M, z4, z2, m20867o.m21209m(), m20867o.m21210l());
        abstractC2521q1.mo11752p(103, new C2529a());
        this.f10626n.m19173b(abstractC2521q1);
        if (!z3) {
            return;
        }
        abstractC2521q1.start();
    }

    /* renamed from: n0 */
    private void m18101n0(long j) {
        AbstractC2521q1[] abstractC2521q1Arr;
        C1704c1 m20868n = this.f10630r.m20868n();
        if (m20868n != null) {
            j = m20868n.m21196z(j);
        }
        this.f10608M = j;
        this.f10626n.m19172e(j);
        for (AbstractC2521q1 abstractC2521q1 : this.f10613a) {
            if (m18172J(abstractC2521q1)) {
                abstractC2521q1.mo18248t(this.f10608M);
            }
        }
        m18140Z();
    }

    /* renamed from: o */
    private void m18100o() {
        m18098p(new boolean[this.f10613a.length]);
    }

    /* renamed from: o0 */
    private static void m18099o0(AbstractC2563y1 abstractC2563y1, C2532d c2532d, AbstractC2563y1.C2566c c2566c, AbstractC2563y1.C2565b c2565b) {
        int i = abstractC2563y1.m17830n(abstractC2563y1.mo17834h(c2532d.f10651d, c2565b).f10834c, c2566c).f10853p;
        Object obj = abstractC2563y1.mo13135g(i, c2565b, true).f10833b;
        long j = c2565b.f10835d;
        c2532d.m18069b(i, j != -9223372036854775807L ? j - 1 : Long.MAX_VALUE, obj);
    }

    /* renamed from: p */
    private void m18098p(boolean[] zArr) {
        C1704c1 m20867o = this.f10630r.m20867o();
        C2454o m21207o = m20867o.m21207o();
        for (int i = 0; i < this.f10613a.length; i++) {
            if (!m21207o.m18658c(i)) {
                this.f10613a[i].reset();
            }
        }
        for (int i2 = 0; i2 < this.f10613a.length; i2++) {
            if (m21207o.m18658c(i2)) {
                m18102n(i2, zArr[i2]);
            }
        }
        m20867o.f7394g = true;
    }

    /* renamed from: p0 */
    private static boolean m18097p0(C2532d c2532d, AbstractC2563y1 abstractC2563y1, AbstractC2563y1 abstractC2563y12, int i, boolean z, AbstractC2563y1.C2566c c2566c, AbstractC2563y1.C2565b c2565b) {
        Object obj = c2532d.f10651d;
        if (obj == null) {
            Pair<Object, Long> m18091s0 = m18091s0(abstractC2563y1, new C2536h(c2532d.f10648a.m19160g(), c2532d.f10648a.m19158i(), c2532d.f10648a.m19162e() == Long.MIN_VALUE ? -9223372036854775807L : C1880i0.m20606c(c2532d.f10648a.m19162e())), false, i, z, c2566c, c2565b);
            if (m18091s0 == null) {
                return false;
            }
            c2532d.m18069b(abstractC2563y1.mo13136b(m18091s0.first), ((Long) m18091s0.second).longValue(), m18091s0.first);
            if (c2532d.f10648a.m19162e() == Long.MIN_VALUE) {
                m18099o0(abstractC2563y1, c2532d, c2566c, c2565b);
            }
            return true;
        }
        int mo13136b = abstractC2563y1.mo13136b(obj);
        if (mo13136b == -1) {
            return false;
        }
        if (c2532d.f10648a.m19162e() == Long.MIN_VALUE) {
            m18099o0(abstractC2563y1, c2532d, c2566c, c2565b);
            return true;
        }
        c2532d.f10649b = mo13136b;
        abstractC2563y12.mo17834h(c2532d.f10651d, c2565b);
        if (abstractC2563y12.m17830n(c2565b.f10834c, c2566c).f10851n) {
            Pair<Object, Long> m17833j = abstractC2563y1.m17833j(c2566c, c2565b, abstractC2563y1.mo17834h(c2532d.f10651d, c2565b).f10834c, c2532d.f10650c + c2565b.m17815m());
            c2532d.m18069b(abstractC2563y1.mo13136b(m17833j.first), ((Long) m17833j.second).longValue(), m17833j.first);
        }
        return true;
    }

    /* renamed from: q */
    private void m18096q(AbstractC2521q1 abstractC2521q1) {
        if (abstractC2521q1.getState() == 2) {
            abstractC2521q1.stop();
        }
    }

    /* renamed from: q0 */
    private void m18095q0(AbstractC2563y1 abstractC2563y1, AbstractC2563y1 abstractC2563y12) {
        if (!abstractC2563y1.m17829q() || !abstractC2563y12.m17829q()) {
            for (int size = this.f10627o.size() - 1; size >= 0; size--) {
                if (!m18097p0(this.f10627o.get(size), abstractC2563y1, abstractC2563y12, this.f10601D, this.f10602G, this.f10622j, this.f10623k)) {
                    this.f10627o.get(size).f10648a.m19156k(false);
                    this.f10627o.remove(size);
                }
            }
            Collections.sort(this.f10627o);
        }
    }

    /* renamed from: r */
    private AbstractC2758q<C2134a> m18094r(AbstractC2441h[] abstractC2441hArr) {
        AbstractC2758q.C2759a c2759a = new AbstractC2758q.C2759a();
        boolean z = false;
        for (AbstractC2441h abstractC2441h : abstractC2441hArr) {
            if (abstractC2441h != null) {
                C2134a c2134a = abstractC2441h.mo18675g(0).f10694j;
                if (c2134a == null) {
                    c2759a.m17200d(new C2134a(new C2134a.AbstractC2136b[0]));
                } else {
                    c2759a.m17200d(c2134a);
                    z = true;
                }
            }
        }
        return z ? c2759a.m17199e() : AbstractC2758q.m17206p();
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
    private static C2535g m18093r0(AbstractC2563y1 abstractC2563y1, C1881i1 c1881i1, C2536h c2536h, C1782e1 c1782e1, int i, boolean z, AbstractC2563y1.C2566c c2566c, AbstractC2563y1.C2565b c2565b) {
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        boolean z4;
        boolean z5;
        C1782e1 c1782e12;
        long j;
        long j2;
        AbstractC2240e0.C2241a m20856z;
        int i6;
        boolean z6;
        int i7;
        boolean z7;
        boolean z8;
        boolean z9;
        if (abstractC2563y1.m17829q()) {
            return new C2535g(C1881i1.m20593l(), 0L, -9223372036854775807L, false, true, false);
        }
        AbstractC2240e0.C2241a c2241a = c1881i1.f7984c;
        Object obj = c2241a.f9447a;
        boolean m18136a1 = m18136a1(c1881i1, c2565b, c2566c);
        long j3 = m18136a1 ? c1881i1.f7985d : c1881i1.f8000s;
        boolean z10 = false;
        if (c2536h == null) {
            i2 = -1;
            if (c1881i1.f7983b.m17829q()) {
                i4 = abstractC2563y1.mo17839a(z);
            } else if (abstractC2563y1.mo13136b(obj) == -1) {
                Object m18089t0 = m18089t0(c2566c, c2565b, i, z, obj, c1881i1.f7983b, abstractC2563y1);
                if (m18089t0 == null) {
                    i5 = abstractC2563y1.mo17839a(z);
                    z4 = true;
                } else {
                    i5 = abstractC2563y1.mo17834h(m18089t0, c2565b).f10834c;
                    z4 = false;
                }
                z5 = z4;
                z2 = false;
                z3 = false;
            } else if (!m18136a1) {
                i3 = -1;
                z2 = false;
                z3 = false;
                z5 = false;
                if (i3 == i2) {
                }
                m20856z = c1782e12.m20856z(abstractC2563y1, obj, j);
                if (m20856z.f9451e != i2) {
                }
                if (c2241a.f9447a.equals(obj)) {
                    z10 = true;
                }
                if (z10) {
                }
                if (m20856z.m19484b()) {
                }
                return new C2535g(m20856z, j, j2, z2, z5, z3);
            } else if (j3 != -9223372036854775807L) {
                c1881i1.f7983b.mo17834h(c2241a.f9447a, c2565b);
                Pair<Object, Long> m17833j = abstractC2563y1.m17833j(c2566c, c2565b, abstractC2563y1.mo17834h(obj, c2565b).f10834c, j3 + c2565b.m17815m());
                obj = m17833j.first;
                j3 = ((Long) m17833j.second).longValue();
                i3 = -1;
                z2 = false;
                z3 = true;
                z5 = false;
                if (i3 == i2) {
                    Pair<Object, Long> m17833j2 = abstractC2563y1.m17833j(c2566c, c2565b, i3, -9223372036854775807L);
                    obj = m17833j2.first;
                    c1782e12 = c1782e1;
                    j = ((Long) m17833j2.second).longValue();
                    j2 = -9223372036854775807L;
                } else {
                    c1782e12 = c1782e1;
                    j = j3;
                    j2 = j;
                }
                m20856z = c1782e12.m20856z(abstractC2563y1, obj, j);
                boolean z11 = m20856z.f9451e != i2 || ((i6 = c2241a.f9451e) != i2 && m20856z.f9448b >= i6);
                if (c2241a.f9447a.equals(obj) && !c2241a.m19484b() && !m20856z.m19484b() && z11) {
                    z10 = true;
                }
                if (z10) {
                    m20856z = c2241a;
                }
                if (m20856z.m19484b()) {
                    if (m20856z.equals(c2241a)) {
                        j = c1881i1.f8000s;
                    } else {
                        abstractC2563y1.mo17834h(m20856z.f9447a, c2565b);
                        j = m20856z.f9449c == c2565b.m17818j(m20856z.f9448b) ? c2565b.m17821g() : 0L;
                    }
                }
                return new C2535g(m20856z, j, j2, z2, z5, z3);
            } else {
                i4 = abstractC2563y1.mo17834h(obj, c2565b).f10834c;
            }
            i3 = i4;
            z2 = false;
            z3 = false;
            z5 = false;
            if (i3 == i2) {
            }
            m20856z = c1782e12.m20856z(abstractC2563y1, obj, j);
            if (m20856z.f9451e != i2) {
            }
            if (c2241a.f9447a.equals(obj)) {
            }
            if (z10) {
            }
            if (m20856z.m19484b()) {
            }
            return new C2535g(m20856z, j, j2, z2, z5, z3);
        }
        i2 = -1;
        Pair<Object, Long> m18091s0 = m18091s0(abstractC2563y1, c2536h, true, i, z, c2566c, c2565b);
        if (m18091s0 == null) {
            i5 = abstractC2563y1.mo17839a(z);
            z9 = false;
            z7 = false;
            z8 = true;
        } else {
            if (c2536h.f10667c == -9223372036854775807L) {
                i7 = abstractC2563y1.mo17834h(m18091s0.first, c2565b).f10834c;
                z6 = false;
            } else {
                obj = m18091s0.first;
                j3 = ((Long) m18091s0.second).longValue();
                z6 = true;
                i7 = -1;
            }
            z7 = c1881i1.f7986e == 4;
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
        m20856z = c1782e12.m20856z(abstractC2563y1, obj, j);
        if (m20856z.f9451e != i2) {
        }
        if (c2241a.f9447a.equals(obj)) {
        }
        if (z10) {
        }
        if (m20856z.m19484b()) {
        }
        return new C2535g(m20856z, j, j2, z2, z5, z3);
    }

    /* renamed from: s */
    private long m18092s() {
        C1881i1 c1881i1 = this.f10635w;
        return m18088u(c1881i1.f7983b, c1881i1.f7984c.f9447a, c1881i1.f8000s);
    }

    /* renamed from: s0 */
    private static Pair<Object, Long> m18091s0(AbstractC2563y1 abstractC2563y1, C2536h c2536h, boolean z, int i, boolean z2, AbstractC2563y1.C2566c c2566c, AbstractC2563y1.C2565b c2565b) {
        Pair<Object, Long> m17833j;
        Object m18089t0;
        AbstractC2563y1 abstractC2563y12 = c2536h.f10665a;
        if (abstractC2563y1.m17829q()) {
            return null;
        }
        AbstractC2563y1 abstractC2563y13 = abstractC2563y12.m17829q() ? abstractC2563y1 : abstractC2563y12;
        try {
            m17833j = abstractC2563y13.m17833j(c2566c, c2565b, c2536h.f10666b, c2536h.f10667c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (abstractC2563y1.equals(abstractC2563y13)) {
            return m17833j;
        }
        if (abstractC2563y1.mo13136b(m17833j.first) != -1) {
            abstractC2563y13.mo17834h(m17833j.first, c2565b);
            return abstractC2563y13.m17830n(c2565b.f10834c, c2566c).f10851n ? abstractC2563y1.m17833j(c2566c, c2565b, abstractC2563y1.mo17834h(m17833j.first, c2565b).f10834c, c2536h.f10667c) : m17833j;
        }
        if (z && (m18089t0 = m18089t0(c2566c, c2565b, i, z2, m17833j.first, abstractC2563y13, abstractC2563y1)) != null) {
            return abstractC2563y1.m17833j(c2566c, c2565b, abstractC2563y1.mo17834h(m18089t0, c2565b).f10834c, -9223372036854775807L);
        }
        return null;
    }

    /* renamed from: t */
    private static C2545v0[] m18090t(AbstractC2441h abstractC2441h) {
        int length = abstractC2441h != null ? abstractC2441h.length() : 0;
        C2545v0[] c2545v0Arr = new C2545v0[length];
        for (int i = 0; i < length; i++) {
            c2545v0Arr[i] = abstractC2441h.mo18675g(i);
        }
        return c2545v0Arr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t0 */
    public static Object m18089t0(AbstractC2563y1.C2566c c2566c, AbstractC2563y1.C2565b c2565b, int i, boolean z, Object obj, AbstractC2563y1 abstractC2563y1, AbstractC2563y1 abstractC2563y12) {
        int mo13136b = abstractC2563y1.mo13136b(obj);
        int mo13134i = abstractC2563y1.mo13134i();
        int i2 = mo13136b;
        int i3 = -1;
        for (int i4 = 0; i4 < mo13134i && i3 == -1; i4++) {
            i2 = abstractC2563y1.m17837d(i2, c2565b, c2566c, i, z);
            if (i2 == -1) {
                break;
            }
            i3 = abstractC2563y12.mo13136b(abstractC2563y1.mo13133m(i2));
        }
        if (i3 == -1) {
            return null;
        }
        return abstractC2563y12.mo13133m(i3);
    }

    /* renamed from: u */
    private long m18088u(AbstractC2563y1 abstractC2563y1, Object obj, long j) {
        abstractC2563y1.m17830n(abstractC2563y1.mo17834h(obj, this.f10623k).f10834c, this.f10622j);
        AbstractC2563y1.C2566c c2566c = this.f10622j;
        if (c2566c.f10845h != -9223372036854775807L && c2566c.m17806f()) {
            AbstractC2563y1.C2566c c2566c2 = this.f10622j;
            if (c2566c2.f10848k) {
                return C1880i0.m20606c(c2566c2.m17811a() - this.f10622j.f10845h) - (j + this.f10623k.m17815m());
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: u0 */
    private void m18087u0(long j, long j2) {
        this.f10619g.mo18333h(2);
        this.f10619g.mo18334g(2, j + j2);
    }

    /* renamed from: v */
    private long m18086v() {
        C1704c1 m20867o = this.f10630r.m20867o();
        if (m20867o == null) {
            return 0L;
        }
        long m21210l = m20867o.m21210l();
        if (!m20867o.f7391d) {
            return m21210l;
        }
        int i = 0;
        while (true) {
            AbstractC2521q1[] abstractC2521q1Arr = this.f10613a;
            if (i >= abstractC2521q1Arr.length) {
                return m21210l;
            }
            if (m18172J(abstractC2521q1Arr[i]) && this.f10613a[i].mo18251q() == m20867o.f7390c[i]) {
                long mo18249s = this.f10613a[i].mo18249s();
                if (mo18249s == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                m21210l = Math.max(mo18249s, m21210l);
            }
            i++;
        }
    }

    /* renamed from: w */
    private Pair<AbstractC2240e0.C2241a, Long> m18084w(AbstractC2563y1 abstractC2563y1) {
        long j = 0;
        if (abstractC2563y1.m17829q()) {
            return Pair.create(C1881i1.m20593l(), 0L);
        }
        Pair<Object, Long> m17833j = abstractC2563y1.m17833j(this.f10622j, this.f10623k, abstractC2563y1.mo17839a(this.f10602G), -9223372036854775807L);
        AbstractC2240e0.C2241a m20856z = this.f10630r.m20856z(abstractC2563y1, m17833j.first, 0L);
        long longValue = ((Long) m17833j.second).longValue();
        if (m20856z.m19484b()) {
            abstractC2563y1.mo17834h(m20856z.f9447a, this.f10623k);
            if (m20856z.f9449c == this.f10623k.m17818j(m20856z.f9448b)) {
                j = this.f10623k.m17821g();
            }
            longValue = j;
        }
        return Pair.create(m20856z, Long.valueOf(longValue));
    }

    /* renamed from: w0 */
    private void m18083w0(boolean z) {
        AbstractC2240e0.C2241a c2241a = this.f10630r.m20868n().f7393f.f7704a;
        long m18077z0 = m18077z0(c2241a, this.f10635w.f8000s, true, false);
        if (m18077z0 != this.f10635w.f8000s) {
            this.f10635w = m18178G(c2241a, m18077z0, this.f10635w.f7985d);
            if (!z) {
                return;
            }
            this.f10636x.m18064e(4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0166  */
    /* renamed from: x0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m18081x0(C2536h c2536h) {
        long longValue;
        long j;
        AbstractC2240e0.C2241a c2241a;
        boolean z;
        int i;
        long j2;
        long j3;
        long j4;
        C1881i1 c1881i1;
        int i2;
        boolean z2 = true;
        this.f10636x.m18067b(1);
        Pair<Object, Long> m18091s0 = m18091s0(this.f10635w.f7983b, c2536h, true, this.f10601D, this.f10602G, this.f10622j, this.f10623k);
        if (m18091s0 == null) {
            Pair<AbstractC2240e0.C2241a, Long> m18084w = m18084w(this.f10635w.f7983b);
            c2241a = (AbstractC2240e0.C2241a) m18084w.first;
            longValue = ((Long) m18084w.second).longValue();
            z = !this.f10635w.f7983b.m17829q();
            j = -9223372036854775807L;
        } else {
            Object obj = m18091s0.first;
            longValue = ((Long) m18091s0.second).longValue();
            j = c2536h.f10667c == -9223372036854775807L ? -9223372036854775807L : longValue;
            AbstractC2240e0.C2241a m20856z = this.f10630r.m20856z(this.f10635w.f7983b, obj, longValue);
            if (m20856z.m19484b()) {
                this.f10635w.f7983b.mo17834h(m20856z.f9447a, this.f10623k);
                longValue = this.f10623k.m17818j(m20856z.f9448b) == m20856z.f9449c ? this.f10623k.m17821g() : 0L;
                c2241a = m20856z;
                z = true;
            } else {
                c2241a = m20856z;
                z = c2536h.f10667c == -9223372036854775807L;
            }
        }
        try {
            try {
                if (this.f10635w.f7983b.m17829q()) {
                    this.f10607L = c2536h;
                } else if (m18091s0 != null) {
                    if (c2241a.equals(this.f10635w.f7984c)) {
                        C1704c1 m20868n = this.f10630r.m20868n();
                        long mo12631e = (m20868n == null || !m20868n.f7391d || longValue == 0) ? longValue : m20868n.f7388a.mo12631e(longValue, this.f10634v);
                        long j5 = mo12631e;
                        if (C1880i0.m20605d(mo12631e) == C1880i0.m20605d(this.f10635w.f8000s) && ((i2 = (c1881i1 = this.f10635w).f7986e) == 2 || i2 == 3)) {
                            this.f10635w = m18178G(c2241a, c1881i1.f8000s, j);
                            if (!z) {
                                return;
                            }
                            this.f10636x.m18064e(2);
                            return;
                        }
                        i = 2;
                        j3 = j5;
                    } else {
                        i = 2;
                        j3 = longValue;
                    }
                    try {
                        long m18079y0 = m18079y0(c2241a, j3, this.f10635w.f7986e == 4);
                        if (longValue == m18079y0) {
                            z2 = false;
                        }
                        boolean z3 = z2 | z;
                        try {
                            C1881i1 c1881i12 = this.f10635w;
                            AbstractC2563y1 abstractC2563y1 = c1881i12.f7983b;
                            m18118g1(abstractC2563y1, c2241a, abstractC2563y1, c1881i12.f7984c, j);
                            z = z3;
                            j4 = m18079y0;
                            this.f10635w = m18178G(c2241a, j4, j);
                            if (z) {
                                return;
                            }
                            this.f10636x.m18064e(i);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            z = z3;
                            j2 = m18079y0;
                            this.f10635w = m18178G(c2241a, j2, j);
                            if (z) {
                                this.f10636x.m18064e(i);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j2 = longValue;
                        this.f10635w = m18178G(c2241a, j2, j);
                        if (z) {
                        }
                        throw th;
                    }
                } else {
                    if (this.f10635w.f7986e != 1) {
                        m18149U0(4);
                    }
                    m18106l0(false, true, false, true);
                }
                j4 = longValue;
                i = 2;
                this.f10635w = m18178G(c2241a, j4, j);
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
    private long m18080y() {
        return m18078z(this.f10635w.f7998q);
    }

    /* renamed from: y0 */
    private long m18079y0(AbstractC2240e0.C2241a c2241a, long j, boolean z) {
        return m18077z0(c2241a, j, this.f10630r.m20868n() != this.f10630r.m20867o(), z);
    }

    /* renamed from: z */
    private long m18078z(long j) {
        C1704c1 m20873i = this.f10630r.m20873i();
        if (m20873i == null) {
            return 0L;
        }
        return Math.max(0L, j - m20873i.m21197y(this.f10608M));
    }

    /* renamed from: z0 */
    private long m18077z0(AbstractC2240e0.C2241a c2241a, long j, boolean z, boolean z2) {
        m18124e1();
        this.f10599B = false;
        if (z2 || this.f10635w.f7986e == 3) {
            m18149U0(2);
        }
        C1704c1 m20868n = this.f10630r.m20868n();
        C1704c1 c1704c1 = m20868n;
        while (c1704c1 != null && !c2241a.equals(c1704c1.f7393f.f7704a)) {
            c1704c1 = c1704c1.m21212j();
        }
        if (z || m20868n != c1704c1 || (c1704c1 != null && c1704c1.m21196z(j) < 0)) {
            for (AbstractC2521q1 abstractC2521q1 : this.f10613a) {
                m18107l(abstractC2521q1);
            }
            if (c1704c1 != null) {
                while (this.f10630r.m20868n() != c1704c1) {
                    this.f10630r.m20881a();
                }
                this.f10630r.m20857y(c1704c1);
                c1704c1.m21198x(0L);
                m18100o();
            }
        }
        C1782e1 c1782e1 = this.f10630r;
        if (c1704c1 != null) {
            c1782e1.m20857y(c1704c1);
            if (!c1704c1.f7391d) {
                c1704c1.f7393f = c1704c1.f7393f.m20897b(j);
            } else {
                long j2 = c1704c1.f7393f.f7708e;
                if (j2 != -9223372036854775807L && j >= j2) {
                    j = Math.max(0L, j2 - 1);
                }
                if (c1704c1.f7392e) {
                    long mo12624n = c1704c1.f7388a.mo12624n(j);
                    c1704c1.f7388a.mo12617u(mo12624n - this.f10624l, this.f10625m);
                    j = mo12624n;
                }
            }
            m18101n0(j);
            m18160P();
        } else {
            c1782e1.m20877e();
            m18101n0(j);
        }
        m18188B(false);
        this.f10619g.mo18336e(2);
        return j;
    }

    /* renamed from: G0 */
    public void m18177G0(List<C1806g1.C1809c> list, int i, long j, AbstractC2280p0 abstractC2280p0) {
        this.f10619g.mo18332i(17, new C2530b(list, abstractC2280p0, i, j, null)).sendToTarget();
    }

    /* renamed from: J0 */
    public void m18171J0(boolean z, int i) {
        this.f10619g.mo18340a(1, z ? 1 : 0, i).sendToTarget();
    }

    /* renamed from: L0 */
    public void m18167L0(C2090j1 c2090j1) {
        this.f10619g.mo18332i(4, c2090j1).sendToTarget();
    }

    /* renamed from: N0 */
    public void m18163N0(int i) {
        this.f10619g.mo18340a(11, i, 0).sendToTarget();
    }

    /* renamed from: P0 */
    public void m18159P0(C2548v1 c2548v1) {
        this.f10619g.mo18332i(5, c2548v1).sendToTarget();
    }

    /* renamed from: R0 */
    public void m18155R0(boolean z) {
        this.f10619g.mo18340a(12, z ? 1 : 0, 0).sendToTarget();
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2452n.AbstractC2453a
    /* renamed from: a */
    public void mo18138a() {
        this.f10619g.mo18336e(10);
    }

    @Override // p063c.p120j.p121a.p122a.C2333n1.AbstractC2334a
    /* renamed from: b */
    public synchronized void mo18135b(C2333n1 c2333n1) {
        if (!this.f10637y && this.f10620h.isAlive()) {
            this.f10619g.mo18332i(14, c2333n1).sendToTarget();
            return;
        }
        C2509u.m18303h("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        c2333n1.m19156k(false);
    }

    @Override // p063c.p120j.p121a.p122a.C1806g1.AbstractC1810d
    /* renamed from: c */
    public void mo18132c() {
        this.f10619g.mo18336e(22);
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0.AbstractC2278a
    /* renamed from: c0 */
    public void mo12627i(AbstractC2233b0 abstractC2233b0) {
        this.f10619g.mo18332i(9, abstractC2233b0).sendToTarget();
    }

    /* renamed from: c1 */
    public void m18130c1() {
        this.f10619g.mo18338c(6).sendToTarget();
    }

    /* renamed from: d0 */
    public void m18128d0() {
        this.f10619g.mo18338c(0).sendToTarget();
    }

    /* renamed from: f0 */
    public synchronized boolean m18122f0() {
        if (!this.f10637y && this.f10620h.isAlive()) {
            this.f10619g.mo18336e(7);
            m18105l1(new AbstractC2677k() { // from class: c.j.a.a.x
                @Override // p063c.p120j.p184b.p185a.AbstractC2677k
                public final Object get() {
                    return C2528s0.this.m18166M();
                }
            }, this.f10633u);
            return this.f10637y;
        }
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        C2456p0 e;
        C1704c1 m20867o;
        try {
            switch (message.what) {
                case 0:
                    m18125e0();
                    break;
                case 1:
                    m18169K0(message.arg1 != 0, message.arg2, true, 1);
                    break;
                case 2:
                    m18104m();
                    break;
                case 3:
                    m18081x0((C2536h) message.obj);
                    break;
                case 4:
                    m18165M0((C2090j1) message.obj);
                    break;
                case 5:
                    m18157Q0((C2548v1) message.obj);
                    break;
                case 6:
                    m18127d1(false, true);
                    break;
                case 7:
                    m18119g0();
                    return true;
                case 8:
                    m18184D((AbstractC2233b0) message.obj);
                    break;
                case 9:
                    m18190A((AbstractC2233b0) message.obj);
                    break;
                case 10:
                    m18109k0();
                    break;
                case 11:
                    m18161O0(message.arg1);
                    break;
                case 12:
                    m18153S0(message.arg1 != 0);
                    break;
                case 13:
                    m18181E0(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    m18189A0((C2333n1) message.obj);
                    break;
                case 15:
                    m18185C0((C2333n1) message.obj);
                    break;
                case 16:
                    m18180F((C2090j1) message.obj, false);
                    break;
                case 17:
                    m18179F0((C2530b) message.obj);
                    break;
                case 18:
                    m18123f((C2530b) message.obj, message.arg1);
                    break;
                case 19:
                    m18142Y((C2531c) message.obj);
                    break;
                case 20:
                    m18116h0(message.arg1, message.arg2, (AbstractC2280p0) message.obj);
                    break;
                case 21:
                    m18151T0((AbstractC2280p0) message.obj);
                    break;
                case 22:
                    m18144X();
                    break;
                case 23:
                    m18173I0(message.arg1 != 0);
                    break;
                case 24:
                    m18175H0(message.arg1 == 1);
                    break;
                case 25:
                    m18120g((C2456p0) message.obj);
                    break;
                default:
                    return false;
            }
            m18158Q();
        } catch (C2456p0 e2) {
            e = e2;
            if (e.f10413a == 1 && (m20867o = this.f10630r.m20867o()) != null) {
                e = e.m18657a(m20867o.f7393f.f7704a);
            }
            if (e.f10420h && this.f10611P == null) {
                C2509u.m18302i("ExoPlayerImplInternal", "Recoverable playback error", e);
                this.f10611P = e;
                Message mo18332i = this.f10619g.mo18332i(25, e);
                mo18332i.getTarget().sendMessageAtFrontOfQueue(mo18332i);
                m18158Q();
                return true;
            }
            C2456p0 c2456p0 = this.f10611P;
            if (c2456p0 != null) {
                e.addSuppressed(c2456p0);
                this.f10611P = null;
            }
            C2509u.m18307d("ExoPlayerImplInternal", "Playback error", e);
            m18127d1(true, false);
            this.f10635w = this.f10635w.m20599f(e);
            m18158Q();
            return true;
        } catch (IOException e3) {
            e = C2456p0.m18654d(e3);
            C1704c1 m20868n = this.f10630r.m20868n();
            if (m20868n != null) {
                e = e.m18657a(m20868n.f7393f.f7704a);
            }
            C2509u.m18307d("ExoPlayerImplInternal", "Playback error", e);
            m18127d1(false, false);
            this.f10635w = this.f10635w.m20599f(e);
            m18158Q();
            return true;
        } catch (RuntimeException e4) {
            e = C2456p0.m18653e(e4);
            C2509u.m18307d("ExoPlayerImplInternal", "Playback error", e);
            m18127d1(true, false);
            this.f10635w = this.f10635w.m20599f(e);
            m18158Q();
            return true;
        }
        return true;
    }

    /* renamed from: i0 */
    public void m18114i0(int i, int i2, AbstractC2280p0 abstractC2280p0) {
        this.f10619g.mo18335f(20, i, i2, abstractC2280p0).sendToTarget();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0.AbstractC2234a
    /* renamed from: k */
    public void mo18110k(AbstractC2233b0 abstractC2233b0) {
        this.f10619g.mo18332i(8, abstractC2233b0).sendToTarget();
    }

    @Override // p063c.p120j.p121a.p122a.C2331n0.AbstractC2332a
    public void onPlaybackParametersChanged(C2090j1 c2090j1) {
        this.f10619g.mo18332i(16, c2090j1).sendToTarget();
    }

    /* renamed from: v0 */
    public void m18085v0(AbstractC2563y1 abstractC2563y1, int i, long j) {
        this.f10619g.mo18332i(3, new C2536h(abstractC2563y1, i, j)).sendToTarget();
    }

    /* renamed from: x */
    public Looper m18082x() {
        return this.f10621i;
    }
}
