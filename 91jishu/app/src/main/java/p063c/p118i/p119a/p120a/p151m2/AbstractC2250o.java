package p063c.p118i.p119a.p120a.p151m2;

import android.os.Handler;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;
import java.io.IOException;
import java.util.HashMap;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1843w;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.m2.o */
/* loaded from: classes.dex */
public abstract class AbstractC2250o<T> extends AbstractC2236k {

    /* renamed from: g */
    private final HashMap<T, C2252b> f9599g = new HashMap<>();

    /* renamed from: h */
    private Handler f9600h;

    /* renamed from: i */
    private AbstractC4539l0 f9601i;

    /* renamed from: c.i.a.a.m2.o$a */
    /* loaded from: classes.dex */
    private final class C2251a implements AbstractC2222g0, AbstractC1843w {

        /* renamed from: a */
        private final T f9602a;

        /* renamed from: b */
        private AbstractC2222g0.C2223a f9603b;

        /* renamed from: c */
        private AbstractC1843w.C1844a f9604c;

        public C2251a(T t) {
            this.f9603b = AbstractC2250o.this.m18375v(null);
            this.f9604c = AbstractC2250o.this.m18377s(null);
            this.f9602a = t;
        }

        /* renamed from: g */
        private boolean m18277g(int i, AbstractC2216e0.C2217a c2217a) {
            AbstractC2216e0.C2217a c2217a2;
            if (c2217a != null) {
                c2217a2 = AbstractC2250o.this.mo18180D(this.f9602a, c2217a);
                if (c2217a2 == null) {
                    return false;
                }
            } else {
                c2217a2 = null;
            }
            int m18289F = AbstractC2250o.this.m18289F(this.f9602a, i);
            AbstractC2222g0.C2223a c2223a = this.f9603b;
            if (c2223a.f9439a != m18289F || !C2476p0.m17401b(c2223a.f9440b, c2217a2)) {
                this.f9603b = AbstractC2250o.this.m18376u(m18289F, c2217a2, 0L);
            }
            AbstractC1843w.C1844a c1844a = this.f9604c;
            if (c1844a.f7925a != m18289F || !C2476p0.m17401b(c1844a.f7926b, c2217a2)) {
                this.f9604c = AbstractC2250o.this.m18378r(m18289F, c2217a2);
                return true;
            }
            return true;
        }

        /* renamed from: h */
        private C2207a0 m18276h(C2207a0 c2207a0) {
            long m18290E = AbstractC2250o.this.m18290E(this.f9602a, c2207a0.f9407f);
            long m18290E2 = AbstractC2250o.this.m18290E(this.f9602a, c2207a0.f9408g);
            return (m18290E == c2207a0.f9407f && m18290E2 == c2207a0.f9408g) ? c2207a0 : new C2207a0(c2207a0.f9402a, c2207a0.f9403b, c2207a0.f9404c, c2207a0.f9405d, c2207a0.f9406e, m18290E, m18290E2);
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
        /* renamed from: a */
        public void mo18283a(int i, AbstractC2216e0.C2217a c2217a, Exception exc) {
            if (m18277g(i, c2217a)) {
                this.f9604c.m19632f(exc);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
        /* renamed from: b */
        public void mo18282b(int i, AbstractC2216e0.C2217a c2217a) {
            if (m18277g(i, c2217a)) {
                this.f9604c.m19635c();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
        /* renamed from: c */
        public void mo18281c(int i, AbstractC2216e0.C2217a c2217a) {
            if (m18277g(i, c2217a)) {
                this.f9604c.m19633e();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
        /* renamed from: d */
        public void mo18280d(int i, AbstractC2216e0.C2217a c2217a) {
            if (m18277g(i, c2217a)) {
                this.f9604c.m19636b();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
        /* renamed from: e */
        public void mo18279e(int i, AbstractC2216e0.C2217a c2217a) {
            if (m18277g(i, c2217a)) {
                this.f9604c.m19631g();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1843w
        /* renamed from: f */
        public void mo18278f(int i, AbstractC2216e0.C2217a c2217a) {
            if (m18277g(i, c2217a)) {
                this.f9604c.m19634d();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
        public void onDownstreamFormatChanged(int i, AbstractC2216e0.C2217a c2217a, C2207a0 c2207a0) {
            if (m18277g(i, c2217a)) {
                this.f9603b.m18457d(m18276h(c2207a0));
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
        public void onLoadCanceled(int i, AbstractC2216e0.C2217a c2217a, C2297w c2297w, C2207a0 c2207a0) {
            if (m18277g(i, c2217a)) {
                this.f9603b.m18442s(c2297w, m18276h(c2207a0));
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
        public void onLoadCompleted(int i, AbstractC2216e0.C2217a c2217a, C2297w c2297w, C2207a0 c2207a0) {
            if (m18277g(i, c2217a)) {
                this.f9603b.m18439v(c2297w, m18276h(c2207a0));
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
        public void onLoadError(int i, AbstractC2216e0.C2217a c2217a, C2297w c2297w, C2207a0 c2207a0, IOException iOException, boolean z) {
            if (m18277g(i, c2217a)) {
                this.f9603b.m18436y(c2297w, m18276h(c2207a0), iOException, z);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
        public void onLoadStarted(int i, AbstractC2216e0.C2217a c2217a, C2297w c2297w, C2207a0 c2207a0) {
            if (m18277g(i, c2217a)) {
                this.f9603b.m18465B(c2297w, m18276h(c2207a0));
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2222g0
        public void onUpstreamDiscarded(int i, AbstractC2216e0.C2217a c2217a, C2207a0 c2207a0) {
            if (m18277g(i, c2217a)) {
                this.f9603b.m18462E(m18276h(c2207a0));
            }
        }
    }

    /* renamed from: c.i.a.a.m2.o$b */
    /* loaded from: classes.dex */
    private static final class C2252b {

        /* renamed from: a */
        public final AbstractC2216e0 f9606a;

        /* renamed from: b */
        public final AbstractC2216e0.AbstractC2218b f9607b;

        /* renamed from: c */
        public final AbstractC2222g0 f9608c;

        public C2252b(AbstractC2216e0 abstractC2216e0, AbstractC2216e0.AbstractC2218b abstractC2218b, AbstractC2222g0 abstractC2222g0) {
            this.f9606a = abstractC2216e0;
            this.f9607b = abstractC2218b;
            this.f9608c = abstractC2222g0;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2236k
    /* renamed from: A */
    public void mo11751A(AbstractC4539l0 abstractC4539l0) {
        this.f9601i = abstractC4539l0;
        this.f9600h = C2476p0.m17359w();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2236k
    /* renamed from: C */
    public void mo11750C() {
        for (C2252b c2252b : this.f9599g.values()) {
            c2252b.f9606a.mo18385b(c2252b.f9607b);
            c2252b.f9606a.mo18383e(c2252b.f9608c);
        }
        this.f9599g.clear();
    }

    /* renamed from: D */
    protected abstract AbstractC2216e0.C2217a mo18180D(T t, AbstractC2216e0.C2217a c2217a);

    /* renamed from: E */
    protected long m18290E(T t, long j) {
        return j;
    }

    /* renamed from: F */
    protected int m18289F(T t, int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: I */
    public abstract void m18287H(T t, AbstractC2216e0 abstractC2216e0, AbstractC2539y1 abstractC2539y1);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: J */
    public final void m18286J(final T t, AbstractC2216e0 abstractC2216e0) {
        C2445f.m17564a(!this.f9599g.containsKey(t));
        AbstractC2216e0.AbstractC2218b abstractC2218b = new AbstractC2216e0.AbstractC2218b() { // from class: c.i.a.a.m2.a
            @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0.AbstractC2218b
            /* renamed from: a */
            public final void mo18473a(AbstractC2216e0 abstractC2216e02, AbstractC2539y1 abstractC2539y1) {
                AbstractC2250o.this.m18287H(t, abstractC2216e02, abstractC2539y1);
            }
        };
        C2251a c2251a = new C2251a(t);
        this.f9599g.put(t, new C2252b(abstractC2216e0, abstractC2218b, c2251a));
        abstractC2216e0.mo18384d((Handler) C2445f.m17560e(this.f9600h), c2251a);
        abstractC2216e0.mo18381i((Handler) C2445f.m17560e(this.f9600h), c2251a);
        abstractC2216e0.mo18380p(abstractC2218b, this.f9601i);
        if (!m18373z()) {
            abstractC2216e0.mo18382f(abstractC2218b);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0
    /* renamed from: j */
    public void mo11740j() {
        for (C2252b c2252b : this.f9599g.values()) {
            c2252b.f9606a.mo11740j();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2236k
    /* renamed from: x */
    protected void mo18285x() {
        for (C2252b c2252b : this.f9599g.values()) {
            c2252b.f9606a.mo18382f(c2252b.f9607b);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2236k
    /* renamed from: y */
    protected void mo18284y() {
        for (C2252b c2252b : this.f9599g.values()) {
            c2252b.f9606a.mo18379q(c2252b.f9607b);
        }
    }
}
