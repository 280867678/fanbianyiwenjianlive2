package p063c.p118i.p119a.p120a.p151m2.p153v0;

import android.util.SparseArray;
import com.google.android.exoplayer2.upstream.AbstractC4514k;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C1841a0;
import p063c.p118i.p119a.p120a.p129i2.C1859e;
import p063c.p118i.p119a.p120a.p129i2.C1885i;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2265f;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.m2.v0.d */
/* loaded from: classes.dex */
public final class C2262d implements AbstractC1944l, AbstractC2265f {

    /* renamed from: a */
    private static final C2041x f9667a = new C2041x();

    /* renamed from: b */
    private final AbstractC1899j f9668b;

    /* renamed from: c */
    private final int f9669c;

    /* renamed from: d */
    private final C2503v0 f9670d;

    /* renamed from: e */
    private final SparseArray<C2263a> f9671e = new SparseArray<>();

    /* renamed from: f */
    private boolean f9672f;

    /* renamed from: g */
    private AbstractC2265f.AbstractC2266a f9673g;

    /* renamed from: h */
    private long f9674h;

    /* renamed from: i */
    private AbstractC2042y f9675i;

    /* renamed from: j */
    private C2503v0[] f9676j;

    /* renamed from: c.i.a.a.m2.v0.d$a */
    /* loaded from: classes.dex */
    private static final class C2263a implements AbstractC1849b0 {

        /* renamed from: a */
        private final int f9677a;

        /* renamed from: b */
        private final int f9678b;

        /* renamed from: c */
        private final C2503v0 f9679c;

        /* renamed from: d */
        private final C1885i f9680d = new C1885i();

        /* renamed from: e */
        public C2503v0 f9681e;

        /* renamed from: f */
        private AbstractC1849b0 f9682f;

        /* renamed from: g */
        private long f9683g;

        public C2263a(int i, int i2, C2503v0 c2503v0) {
            this.f9677a = i;
            this.f9678b = i2;
            this.f9679c = c2503v0;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: a */
        public int mo7622a(AbstractC4514k abstractC4514k, int i, boolean z, int i2) {
            return ((AbstractC1849b0) C2458p0.m11962i(this.f9682f)).mo7623b(abstractC4514k, i, z);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: b */
        public /* synthetic */ int mo7623b(AbstractC4514k abstractC4514k, int i, boolean z) {
            return C1841a0.m8833a(this, abstractC4514k, i, z);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: c */
        public /* synthetic */ void mo7624c(C2419b0 c2419b0, int i) {
            C1841a0.m8834b(this, c2419b0, i);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: d */
        public void mo7625d(long j, int i, int i2, int i3, AbstractC1849b0.C1850a c1850a) {
            long j2 = this.f9683g;
            if (j2 != -9223372036854775807L && j >= j2) {
                this.f9682f = this.f9680d;
            }
            ((AbstractC1849b0) C2458p0.m11962i(this.f9682f)).mo7625d(j, i, i2, i3, c1850a);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: e */
        public void mo7626e(C2503v0 c2503v0) {
            C2503v0 c2503v02 = this.f9679c;
            if (c2503v02 != null) {
                c2503v0 = c2503v0.mo9039G(c2503v02);
            }
            this.f9681e = c2503v0;
            ((AbstractC1849b0) C2458p0.m11962i(this.f9682f)).mo7626e(this.f9681e);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1849b0
        /* renamed from: f */
        public void mo7627f(C2419b0 c2419b0, int i, int i2) {
            ((AbstractC1849b0) C2458p0.m11962i(this.f9682f)).mo7624c(c2419b0, i);
        }

        /* renamed from: g */
        public void mo8498g(AbstractC2265f.AbstractC2266a abstractC2266a, long j) {
            if (abstractC2266a == null) {
                this.f9682f = this.f9680d;
                return;
            }
            this.f9683g = j;
            AbstractC1849b0 mo8492f = abstractC2266a.mo8492f(this.f9677a, this.f9678b);
            this.f9682f = mo8492f;
            C2503v0 c2503v0 = this.f9681e;
            if (c2503v0 == null) {
                return;
            }
            mo8492f.mo7626e(c2503v0);
        }
    }

    public C2262d(AbstractC1899j abstractC1899j, int i, C2503v0 c2503v0) {
        this.f9668b = abstractC1899j;
        this.f9669c = i;
        this.f9670d = c2503v0;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2265f
    /* renamed from: a */
    public boolean mo8493a(AbstractC1910k abstractC1910k) {
        int mo7639g = this.f9668b.mo7639g(abstractC1910k, f9667a);
        C2427f.m11767f(mo7639g != 1);
        return mo7639g == 0;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2265f
    /* renamed from: b */
    public C2503v0[] mo8494b() {
        return this.f9676j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2265f
    /* renamed from: c */
    public void mo8495c(AbstractC2265f.AbstractC2266a abstractC2266a, long j, long j2) {
        this.f9673g = abstractC2266a;
        this.f9674h = j2;
        if (!this.f9672f) {
            this.f9668b.mo7636b(this);
            if (j != -9223372036854775807L) {
                this.f9668b.mo7637c(0L, j);
            }
            this.f9672f = true;
            return;
        }
        AbstractC1899j abstractC1899j = this.f9668b;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        abstractC1899j.mo7637c(0L, j);
        for (int i = 0; i < this.f9671e.size(); i++) {
            this.f9671e.valueAt(i).mo8498g(abstractC2266a, j2);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2265f
    /* renamed from: d */
    public C1859e mo8496d() {
        AbstractC2042y abstractC2042y = this.f9675i;
        if (abstractC2042y instanceof C1859e) {
            return (C1859e) abstractC2042y;
        }
        return null;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1944l
    /* renamed from: f */
    public AbstractC1849b0 mo7663f(int i, int i2) {
        C2263a c2263a = this.f9671e.get(i);
        if (c2263a == null) {
            C2427f.m11767f(this.f9676j == null);
            c2263a = new C2263a(i, i2, i2 == this.f9669c ? this.f9670d : null);
            c2263a.mo8498g(this.f9673g, this.f9674h);
            this.f9671e.put(i, c2263a);
        }
        return c2263a;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1944l
    /* renamed from: i */
    public void mo7664i(AbstractC2042y abstractC2042y) {
        this.f9675i = abstractC2042y;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1944l
    /* renamed from: o */
    public void mo7665o() {
        C2503v0[] c2503v0Arr = new C2503v0[this.f9671e.size()];
        for (int i = 0; i < this.f9671e.size(); i++) {
            c2503v0Arr[i] = (C2503v0) C2427f.m11769h(this.f9671e.valueAt(i).f9681e);
        }
        this.f9676j = c2503v0Arr;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2265f
    public void release() {
        this.f9668b.release();
    }
}
