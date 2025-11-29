package p063c.p118i.p119a.p120a.p151m2;

import android.os.Handler;
import com.google.android.exoplayer2.upstream.AbstractC4517l0;
import java.io.IOException;
import java.util.HashMap;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1825w;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.m2.o */
/* loaded from: classes.dex */
public abstract class AbstractC2232o<T> extends AbstractC2218k {

    /* renamed from: g */
    private final HashMap<T, C2234b> f9593g = new HashMap<>();

    /* renamed from: h */
    private Handler f9594h;

    /* renamed from: i */
    private AbstractC4517l0 f9595i;

    /* renamed from: c.i.a.a.m2.o$a */
    /* loaded from: classes.dex */
    private final class C2233a implements AbstractC2204g0, AbstractC1825w {

        /* renamed from: a */
        private final T f9596a;

        /* renamed from: b */
        private AbstractC2204g0.C2205a f9597b;

        /* renamed from: c */
        private AbstractC1825w.C1826a f9598c;

        public C2233a(T t) {
            this.f9597b = AbstractC2232o.this.mo8383v(null);
            this.f9598c = AbstractC2232o.this.mo8381s(null);
            this.f9596a = t;
        }

        /* renamed from: g */
        private boolean m10768g(int i, AbstractC2198e0.C2199a c2199a) {
            AbstractC2198e0.C2199a c2199a2;
            if (c2199a != null) {
                c2199a2 = AbstractC2232o.this.mo8436D(this.f9596a, c2199a);
                if (c2199a2 == null) {
                    return false;
                }
            } else {
                c2199a2 = null;
            }
            int mo8438F = AbstractC2232o.this.mo8438F(this.f9596a, i);
            AbstractC2204g0.C2205a c2205a = this.f9597b;
            if (c2205a.f9433a != mo8438F || !C2458p0.m11948b(c2205a.f9434b, c2199a2)) {
                this.f9597b = AbstractC2232o.this.mo8382u(mo8438F, c2199a2, 0L);
            }
            AbstractC1825w.C1826a c1826a = this.f9598c;
            if (c1826a.f7919a != mo8438F || !C2458p0.m11948b(c1826a.f7920b, c2199a2)) {
                this.f9598c = AbstractC2232o.this.mo8380r(mo8438F, c2199a2);
                return true;
            }
            return true;
        }

        /* renamed from: h */
        private C2189a0 m10769h(C2189a0 c2189a0) {
            long mo8437E = AbstractC2232o.this.mo8437E(this.f9596a, c2189a0.f9401f);
            long mo8437E2 = AbstractC2232o.this.mo8437E(this.f9596a, c2189a0.f9402g);
            return (mo8437E == c2189a0.f9401f && mo8437E2 == c2189a0.f9402g) ? c2189a0 : new C2189a0(c2189a0.f9396a, c2189a0.f9397b, c2189a0.f9398c, c2189a0.f9399d, c2189a0.f9400e, mo8437E, mo8437E2);
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
        /* renamed from: a */
        public void mo6991a(int i, AbstractC2198e0.C2199a c2199a, Exception exc) {
            if (m10768g(i, c2199a)) {
                this.f9598c.mo7550f(exc);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
        /* renamed from: b */
        public void mo6992b(int i, AbstractC2198e0.C2199a c2199a) {
            if (m10768g(i, c2199a)) {
                this.f9598c.mo7547c();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
        /* renamed from: c */
        public void mo6993c(int i, AbstractC2198e0.C2199a c2199a) {
            if (m10768g(i, c2199a)) {
                this.f9598c.mo7549e();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
        /* renamed from: d */
        public void mo6994d(int i, AbstractC2198e0.C2199a c2199a) {
            if (m10768g(i, c2199a)) {
                this.f9598c.mo7546b();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
        /* renamed from: e */
        public void mo6995e(int i, AbstractC2198e0.C2199a c2199a) {
            if (m10768g(i, c2199a)) {
                this.f9598c.mo7551g();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p126g2.AbstractC1825w
        /* renamed from: f */
        public void mo6996f(int i, AbstractC2198e0.C2199a c2199a) {
            if (m10768g(i, c2199a)) {
                this.f9598c.mo7548d();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
        public void onDownstreamFormatChanged(int i, AbstractC2198e0.C2199a c2199a, C2189a0 c2189a0) {
            if (m10768g(i, c2199a)) {
                this.f9597b.mo8324d(m10769h(c2189a0));
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
        public void onLoadCanceled(int i, AbstractC2198e0.C2199a c2199a, C2279w c2279w, C2189a0 c2189a0) {
            if (m10768g(i, c2199a)) {
                this.f9597b.mo8333s(c2279w, m10769h(c2189a0));
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
        public void onLoadCompleted(int i, AbstractC2198e0.C2199a c2199a, C2279w c2279w, C2189a0 c2189a0) {
            if (m10768g(i, c2199a)) {
                this.f9597b.mo8336v(c2279w, m10769h(c2189a0));
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
        public void onLoadError(int i, AbstractC2198e0.C2199a c2199a, C2279w c2279w, C2189a0 c2189a0, IOException iOException, boolean z) {
            if (m10768g(i, c2199a)) {
                this.f9597b.mo8339y(c2279w, m10769h(c2189a0), iOException, z);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
        public void onLoadStarted(int i, AbstractC2198e0.C2199a c2199a, C2279w c2279w, C2189a0 c2189a0) {
            if (m10768g(i, c2199a)) {
                this.f9597b.mo8317B(c2279w, m10769h(c2189a0));
            }
        }

        @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2204g0
        public void onUpstreamDiscarded(int i, AbstractC2198e0.C2199a c2199a, C2189a0 c2189a0) {
            if (m10768g(i, c2199a)) {
                this.f9597b.mo8320E(m10769h(c2189a0));
            }
        }
    }

    /* renamed from: c.i.a.a.m2.o$b */
    /* loaded from: classes.dex */
    private static final class C2234b {

        /* renamed from: a */
        public final AbstractC2198e0 f9600a;

        /* renamed from: b */
        public final AbstractC2198e0.AbstractC2200b f9601b;

        /* renamed from: c */
        public final AbstractC2204g0 f9602c;

        public C2234b(AbstractC2198e0 abstractC2198e0, AbstractC2198e0.AbstractC2200b abstractC2200b, AbstractC2204g0 abstractC2204g0) {
            this.f9600a = abstractC2198e0;
            this.f9601b = abstractC2200b;
            this.f9602c = abstractC2204g0;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2218k
    /* renamed from: A */
    public void mo8377A(AbstractC4517l0 abstractC4517l0) {
        this.f9595i = abstractC4517l0;
        this.f9594h = C2458p0.m11990w();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2218k
    /* renamed from: C */
    public void mo8379C() {
        for (C2234b c2234b : this.f9593g.values()) {
            c2234b.f9600a.mo8301b(c2234b.f9601b);
            c2234b.f9600a.mo8303e(c2234b.f9602c);
        }
        this.f9593g.clear();
    }

    /* renamed from: D */
    protected abstract AbstractC2198e0.C2199a mo8436D(T t, AbstractC2198e0.C2199a c2199a);

    /* renamed from: E */
    protected long mo8437E(T t, long j) {
        return j;
    }

    /* renamed from: F */
    protected int mo8438F(T t, int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: I */
    public abstract void mo8439H(T t, AbstractC2198e0 abstractC2198e0, AbstractC2521y1 abstractC2521y1);

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: J */
    public final void mo8441J(final T t, AbstractC2198e0 abstractC2198e0) {
        C2427f.m11762a(!this.f9593g.containsKey(t));
        AbstractC2198e0.AbstractC2200b abstractC2200b = new AbstractC2198e0.AbstractC2200b() { // from class: c.i.a.a.m2.a
            @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0.AbstractC2200b
            /* renamed from: a */
            public final void mo6961a(AbstractC2198e0 abstractC2198e02, AbstractC2521y1 abstractC2521y1) {
                AbstractC2232o.this.mo8439H(t, abstractC2198e02, abstractC2521y1);
            }
        };
        C2233a c2233a = new C2233a(t);
        this.f9593g.put(t, new C2234b(abstractC2198e0, abstractC2200b, c2233a));
        abstractC2198e0.mo8302d((Handler) C2427f.m11766e(this.f9594h), c2233a);
        abstractC2198e0.mo8306i((Handler) C2427f.m11766e(this.f9594h), c2233a);
        abstractC2198e0.mo8311p(abstractC2200b, this.f9595i);
        if (!mo8387z()) {
            abstractC2198e0.mo8304f(abstractC2200b);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0
    /* renamed from: j */
    public void mo8307j() {
        for (C2234b c2234b : this.f9593g.values()) {
            c2234b.f9600a.mo8307j();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2218k
    /* renamed from: x */
    protected void mo8385x() {
        for (C2234b c2234b : this.f9593g.values()) {
            c2234b.f9600a.mo8304f(c2234b.f9601b);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2218k
    /* renamed from: y */
    protected void mo8386y() {
        for (C2234b c2234b : this.f9593g.values()) {
            c2234b.f9600a.mo8312q(c2234b.f9601b);
        }
    }
}
