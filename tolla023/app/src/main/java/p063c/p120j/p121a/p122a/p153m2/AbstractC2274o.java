package p063c.p120j.p121a.p122a.p153m2;

import android.os.Handler;
import com.google.android.exoplayer2.upstream.AbstractC4612l0;
import java.io.IOException;
import java.util.HashMap;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1867w;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.m2.o */
/* loaded from: classes.dex */
public abstract class AbstractC2274o<T> extends AbstractC2260k {

    /* renamed from: g */
    private final HashMap<T, C2276b> f9627g = new HashMap<>();

    /* renamed from: h */
    private Handler f9628h;

    /* renamed from: i */
    private AbstractC4612l0 f9629i;

    /* renamed from: c.j.a.a.m2.o$a */
    /* loaded from: classes.dex */
    private final class C2275a implements AbstractC2246g0, AbstractC1867w {

        /* renamed from: a */
        private final T f9630a;

        /* renamed from: b */
        private AbstractC2246g0.C2247a f9631b;

        /* renamed from: c */
        private AbstractC1867w.C1868a f9632c;

        public C2275a(T t) {
            this.f9631b = AbstractC2274o.this.m19382v(null);
            this.f9632c = AbstractC2274o.this.m19384s(null);
            this.f9630a = t;
        }

        /* renamed from: g */
        private boolean m19284g(int i, AbstractC2240e0.C2241a c2241a) {
            AbstractC2240e0.C2241a c2241a2;
            if (c2241a != null) {
                c2241a2 = AbstractC2274o.this.mo19187D(this.f9630a, c2241a);
                if (c2241a2 == null) {
                    return false;
                }
            } else {
                c2241a2 = null;
            }
            int m19296F = AbstractC2274o.this.m19296F(this.f9630a, i);
            AbstractC2246g0.C2247a c2247a = this.f9631b;
            if (c2247a.f9467a != m19296F || !C2500p0.m18408b(c2247a.f9468b, c2241a2)) {
                this.f9631b = AbstractC2274o.this.m19383u(m19296F, c2241a2, 0L);
            }
            AbstractC1867w.C1868a c1868a = this.f9632c;
            if (c1868a.f7953a != m19296F || !C2500p0.m18408b(c1868a.f7954b, c2241a2)) {
                this.f9632c = AbstractC2274o.this.m19385r(m19296F, c2241a2);
                return true;
            }
            return true;
        }

        /* renamed from: h */
        private C2231a0 m19283h(C2231a0 c2231a0) {
            long m19297E = AbstractC2274o.this.m19297E(this.f9630a, c2231a0.f9435f);
            long m19297E2 = AbstractC2274o.this.m19297E(this.f9630a, c2231a0.f9436g);
            return (m19297E == c2231a0.f9435f && m19297E2 == c2231a0.f9436g) ? c2231a0 : new C2231a0(c2231a0.f9430a, c2231a0.f9431b, c2231a0.f9432c, c2231a0.f9433d, c2231a0.f9434e, m19297E, m19297E2);
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
        /* renamed from: a */
        public void mo19290a(int i, AbstractC2240e0.C2241a c2241a, Exception exc) {
            if (m19284g(i, c2241a)) {
                this.f9632c.m20639f(exc);
            }
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
        /* renamed from: b */
        public void mo19289b(int i, AbstractC2240e0.C2241a c2241a) {
            if (m19284g(i, c2241a)) {
                this.f9632c.m20642c();
            }
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
        /* renamed from: c */
        public void mo19288c(int i, AbstractC2240e0.C2241a c2241a) {
            if (m19284g(i, c2241a)) {
                this.f9632c.m20640e();
            }
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
        /* renamed from: d */
        public void mo19287d(int i, AbstractC2240e0.C2241a c2241a) {
            if (m19284g(i, c2241a)) {
                this.f9632c.m20643b();
            }
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
        /* renamed from: e */
        public void mo19286e(int i, AbstractC2240e0.C2241a c2241a) {
            if (m19284g(i, c2241a)) {
                this.f9632c.m20638g();
            }
        }

        @Override // p063c.p120j.p121a.p122a.p128g2.AbstractC1867w
        /* renamed from: f */
        public void mo19285f(int i, AbstractC2240e0.C2241a c2241a) {
            if (m19284g(i, c2241a)) {
                this.f9632c.m20641d();
            }
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
        public void onDownstreamFormatChanged(int i, AbstractC2240e0.C2241a c2241a, C2231a0 c2231a0) {
            if (m19284g(i, c2241a)) {
                this.f9631b.m19464d(m19283h(c2231a0));
            }
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
        public void onLoadCanceled(int i, AbstractC2240e0.C2241a c2241a, C2321w c2321w, C2231a0 c2231a0) {
            if (m19284g(i, c2241a)) {
                this.f9631b.m19449s(c2321w, m19283h(c2231a0));
            }
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
        public void onLoadCompleted(int i, AbstractC2240e0.C2241a c2241a, C2321w c2321w, C2231a0 c2231a0) {
            if (m19284g(i, c2241a)) {
                this.f9631b.m19446v(c2321w, m19283h(c2231a0));
            }
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
        public void onLoadError(int i, AbstractC2240e0.C2241a c2241a, C2321w c2321w, C2231a0 c2231a0, IOException iOException, boolean z) {
            if (m19284g(i, c2241a)) {
                this.f9631b.m19443y(c2321w, m19283h(c2231a0), iOException, z);
            }
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
        public void onLoadStarted(int i, AbstractC2240e0.C2241a c2241a, C2321w c2321w, C2231a0 c2231a0) {
            if (m19284g(i, c2241a)) {
                this.f9631b.m19472B(c2321w, m19283h(c2231a0));
            }
        }

        @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2246g0
        public void onUpstreamDiscarded(int i, AbstractC2240e0.C2241a c2241a, C2231a0 c2231a0) {
            if (m19284g(i, c2241a)) {
                this.f9631b.m19469E(m19283h(c2231a0));
            }
        }
    }

    /* renamed from: c.j.a.a.m2.o$b */
    /* loaded from: classes.dex */
    private static final class C2276b {

        /* renamed from: a */
        public final AbstractC2240e0 f9634a;

        /* renamed from: b */
        public final AbstractC2240e0.AbstractC2242b f9635b;

        /* renamed from: c */
        public final AbstractC2246g0 f9636c;

        public C2276b(AbstractC2240e0 abstractC2240e0, AbstractC2240e0.AbstractC2242b abstractC2242b, AbstractC2246g0 abstractC2246g0) {
            this.f9634a = abstractC2240e0;
            this.f9635b = abstractC2242b;
            this.f9636c = abstractC2246g0;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2260k
    /* renamed from: A */
    public void mo12661A(AbstractC4612l0 abstractC4612l0) {
        this.f9629i = abstractC4612l0;
        this.f9628h = C2500p0.m18366w();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2260k
    /* renamed from: C */
    public void mo12660C() {
        for (C2276b c2276b : this.f9627g.values()) {
            c2276b.f9634a.mo19392b(c2276b.f9635b);
            c2276b.f9634a.mo19390e(c2276b.f9636c);
        }
        this.f9627g.clear();
    }

    /* renamed from: D */
    protected abstract AbstractC2240e0.C2241a mo19187D(T t, AbstractC2240e0.C2241a c2241a);

    /* renamed from: E */
    protected long m19297E(T t, long j) {
        return j;
    }

    /* renamed from: F */
    protected int m19296F(T t, int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: I */
    public abstract void m19294H(T t, AbstractC2240e0 abstractC2240e0, AbstractC2563y1 abstractC2563y1);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: J */
    public final void m19293J(final T t, AbstractC2240e0 abstractC2240e0) {
        C2469f.m18571a(!this.f9627g.containsKey(t));
        AbstractC2240e0.AbstractC2242b abstractC2242b = new AbstractC2240e0.AbstractC2242b() { // from class: c.j.a.a.m2.a
            @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0.AbstractC2242b
            /* renamed from: a */
            public final void mo19480a(AbstractC2240e0 abstractC2240e02, AbstractC2563y1 abstractC2563y1) {
                AbstractC2274o.this.m19294H(t, abstractC2240e02, abstractC2563y1);
            }
        };
        C2275a c2275a = new C2275a(t);
        this.f9627g.put(t, new C2276b(abstractC2240e0, abstractC2242b, c2275a));
        abstractC2240e0.mo19391d((Handler) C2469f.m18567e(this.f9628h), c2275a);
        abstractC2240e0.mo19388i((Handler) C2469f.m18567e(this.f9628h), c2275a);
        abstractC2240e0.mo19387p(abstractC2242b, this.f9629i);
        if (!m19380z()) {
            abstractC2240e0.mo19389f(abstractC2242b);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0
    /* renamed from: j */
    public void mo12650j() {
        for (C2276b c2276b : this.f9627g.values()) {
            c2276b.f9634a.mo12650j();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2260k
    /* renamed from: x */
    protected void mo19292x() {
        for (C2276b c2276b : this.f9627g.values()) {
            c2276b.f9634a.mo19389f(c2276b.f9635b);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2260k
    /* renamed from: y */
    protected void mo19291y() {
        for (C2276b c2276b : this.f9627g.values()) {
            c2276b.f9634a.mo19386q(c2276b.f9635b);
        }
    }
}
        long j2;
        boolean z;
        this.f9620c = new C2272a[abstractC2273n0Arr.length];
        AbstractC2273n0[] abstractC2273n0Arr2 = new AbstractC2273n0[abstractC2273n0Arr.length];
        int i = 0;
        while (true) {
            AbstractC2273n0 abstractC2273n0 = null;
            if (i >= abstractC2273n0Arr.length) {
                break;
            }
            C2272a[] c2272aArr = this.f9620c;
            c2272aArr[i] = (C2272a) abstractC2273n0Arr[i];
            if (c2272aArr[i] != null) {
                abstractC2273n0 = c2272aArr[i].f9624a;
            }
            abstractC2273n0Arr2[i] = abstractC2273n0;
            i++;
        }
        long mo12620r = this.f9618a.mo12620r(abstractC2441hArr, zArr, abstractC2273n0Arr2, zArr2, j);
        if (m19301f()) {
            long j3 = this.f9622e;
            if (j == j3 && m19299o(j3, abstractC2441hArr)) {
                j2 = mo12620r;
                this.f9621d = j2;
                if (mo12620r != j) {
                    if (mo12620r >= this.f9622e) {
                        long j4 = this.f9623f;
                        if (j4 != Long.MIN_VALUE) {
                        }
                    }
                    z = false;
                    C2469f.m18566f(z);
                    for (int i2 = 0; i2 < abstractC2273n0Arr.length; i2++) {
                        if (abstractC2273n0Arr2[i2] == null) {
                            this.f9620c[i2] = null;
                        } else {
                            C2272a[] c2272aArr2 = this.f9620c;
                            if (c2272aArr2[i2] == null || c2272aArr2[i2].f9624a != abstractC2273n0Arr2[i2]) {
                                c2272aArr2[i2] = new C2272a(abstractC2273n0Arr2[i2]);
                            }
                        }
                        abstractC2273n0Arr[i2] = this.f9620c[i2];
                    }
                    return mo12620r;
                }
                z = true;
                C2469f.m18566f(z);
                while (i2 < abstractC2273n0Arr.length) {
                }
                return mo12620r;
            }
        }
        j2 = -9223372036854775807L;
        this.f9621d = j2;
        if (mo12620r != j) {
        }
        z = true;
        C2469f.m18566f(z);
        while (i2 < abstractC2273n0Arr.length) {
        }
        return mo12620r;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: s */
    public C2289s0 mo12619s() {
        return this.f9618a.mo12619s();
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2233b0
    /* renamed from: u */
    public void mo12617u(long j, boolean z) {
        this.f9618a.mo12617u(j, z);
    }
}
