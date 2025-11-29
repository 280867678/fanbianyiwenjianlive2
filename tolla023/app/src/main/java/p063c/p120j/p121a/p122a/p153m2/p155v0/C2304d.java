package p063c.p120j.p121a.p122a.p153m2.p155v0;

import android.util.SparseArray;
import com.google.android.exoplayer2.upstream.AbstractC4609k;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C1883a0;
import p063c.p120j.p121a.p122a.p131i2.C1901e;
import p063c.p120j.p121a.p122a.p131i2.C1927i;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2307f;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.m2.v0.d */
/* loaded from: classes.dex */
public final class C2304d implements AbstractC1986l, AbstractC2307f {

    /* renamed from: a */
    private static final C2083x f9701a = new C2083x();

    /* renamed from: b */
    private final AbstractC1941j f9702b;

    /* renamed from: c */
    private final int f9703c;

    /* renamed from: d */
    private final C2545v0 f9704d;

    /* renamed from: e */
    private final SparseArray<C2305a> f9705e = new SparseArray<>();

    /* renamed from: f */
    private boolean f9706f;

    /* renamed from: g */
    private AbstractC2307f.AbstractC2308a f9707g;

    /* renamed from: h */
    private long f9708h;

    /* renamed from: i */
    private AbstractC2084y f9709i;

    /* renamed from: j */
    private C2545v0[] f9710j;

    /* renamed from: c.j.a.a.m2.v0.d$a */
    /* loaded from: classes.dex */
    private static final class C2305a implements AbstractC1891b0 {

        /* renamed from: a */
        private final int f9711a;

        /* renamed from: b */
        private final int f9712b;

        /* renamed from: c */
        private final C2545v0 f9713c;

        /* renamed from: d */
        private final C1927i f9714d = new C1927i();

        /* renamed from: e */
        public C2545v0 f9715e;

        /* renamed from: f */
        private AbstractC1891b0 f9716f;

        /* renamed from: g */
        private long f9717g;

        public C2305a(int i, int i2, C2545v0 c2545v0) {
            this.f9711a = i;
            this.f9712b = i2;
            this.f9713c = c2545v0;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: a */
        public int mo12793a(AbstractC4609k abstractC4609k, int i, boolean z, int i2) {
            return ((AbstractC1891b0) C2500p0.m18394i(this.f9716f)).mo12792b(abstractC4609k, i, z);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: b */
        public /* synthetic */ int mo12792b(AbstractC4609k abstractC4609k, int i, boolean z) {
            return C1883a0.m20592a(this, abstractC4609k, i, z);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: c */
        public /* synthetic */ void mo12791c(C2461b0 c2461b0, int i) {
            C1883a0.m20591b(this, c2461b0, i);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: d */
        public void mo12785d(long j, int i, int i2, int i3, AbstractC1891b0.C1892a c1892a) {
            long j2 = this.f9717g;
            if (j2 != -9223372036854775807L && j >= j2) {
                this.f9716f = this.f9714d;
            }
            ((AbstractC1891b0) C2500p0.m18394i(this.f9716f)).mo12785d(j, i, i2, i3, c1892a);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: e */
        public void mo12790e(C2545v0 c2545v0) {
            C2545v0 c2545v02 = this.f9713c;
            if (c2545v02 != null) {
                c2545v0 = c2545v0.m18053G(c2545v02);
            }
            this.f9715e = c2545v0;
            ((AbstractC1891b0) C2500p0.m18394i(this.f9716f)).mo12790e(this.f9715e);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0
        /* renamed from: f */
        public void mo12789f(C2461b0 c2461b0, int i, int i2) {
            ((AbstractC1891b0) C2500p0.m18394i(this.f9716f)).mo12791c(c2461b0, i);
        }

        /* renamed from: g */
        public void m19247g(AbstractC2307f.AbstractC2308a abstractC2308a, long j) {
            if (abstractC2308a == null) {
                this.f9716f = this.f9714d;
                return;
            }
            this.f9717g = j;
            AbstractC1891b0 mo19238f = abstractC2308a.mo19238f(this.f9711a, this.f9712b);
            this.f9716f = mo19238f;
            C2545v0 c2545v0 = this.f9715e;
            if (c2545v0 == null) {
                return;
            }
            mo19238f.mo12790e(c2545v0);
        }
    }

    public C2304d(AbstractC1941j abstractC1941j, int i, C2545v0 c2545v0) {
        this.f9702b = abstractC1941j;
        this.f9703c = i;
        this.f9704d = c2545v0;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2307f
    /* renamed from: a */
    public boolean mo19242a(AbstractC1952k abstractC1952k) {
        int mo12767g = this.f9702b.mo12767g(abstractC1952k, f9701a);
        C2469f.m18566f(mo12767g != 1);
        return mo12767g == 0;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2307f
    /* renamed from: b */
    public C2545v0[] mo19241b() {
        return this.f9710j;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2307f
    /* renamed from: c */
    public void mo19240c(AbstractC2307f.AbstractC2308a abstractC2308a, long j, long j2) {
        this.f9707g = abstractC2308a;
        this.f9708h = j2;
        if (!this.f9706f) {
            this.f9702b.mo12771b(this);
            if (j != -9223372036854775807L) {
                this.f9702b.mo12770c(0L, j);
            }
            this.f9706f = true;
            return;
        }
        AbstractC1941j abstractC1941j = this.f9702b;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        abstractC1941j.mo12770c(0L, j);
        for (int i = 0; i < this.f9705e.size(); i++) {
            this.f9705e.valueAt(i).m19247g(abstractC2308a, j2);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2307f
    /* renamed from: d */
    public C1901e mo19239d() {
        AbstractC2084y abstractC2084y = this.f9709i;
        if (abstractC2084y instanceof C1901e) {
            return (C1901e) abstractC2084y;
        }
        return null;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1986l
    /* renamed from: f */
    public AbstractC1891b0 mo12816f(int i, int i2) {
        C2305a c2305a = this.f9705e.get(i);
        if (c2305a == null) {
            C2469f.m18566f(this.f9710j == null);
            c2305a = new C2305a(i, i2, i2 == this.f9703c ? this.f9704d : null);
            c2305a.m19247g(this.f9707g, this.f9708h);
            this.f9705e.put(i, c2305a);
        }
        return c2305a;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1986l
    /* renamed from: i */
    public void mo12812i(AbstractC2084y abstractC2084y) {
        this.f9709i = abstractC2084y;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1986l
    /* renamed from: o */
    public void mo12804o() {
        C2545v0[] c2545v0Arr = new C2545v0[this.f9705e.size()];
        for (int i = 0; i < this.f9705e.size(); i++) {
            c2545v0Arr[i] = (C2545v0) C2469f.m18564h(this.f9705e.valueAt(i).f9715e);
        }
        this.f9710j = c2545v0Arr;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2307f
    public void release() {
        this.f9702b.release();
    }
}
