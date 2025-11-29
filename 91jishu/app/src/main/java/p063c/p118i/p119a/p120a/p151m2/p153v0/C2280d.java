package p063c.p118i.p119a.p120a.p151m2.p153v0;

import android.util.SparseArray;
import com.google.android.exoplayer2.upstream.AbstractC4536k;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C1859a0;
import p063c.p118i.p119a.p120a.p129i2.C1877e;
import p063c.p118i.p119a.p120a.p129i2.C1903i;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2283f;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.m2.v0.d */
/* loaded from: classes.dex */
public final class C2280d implements AbstractC1962l, AbstractC2283f {

    /* renamed from: a */
    private static final C2059x f9673a = new C2059x();

    /* renamed from: b */
    private final AbstractC1917j f9674b;

    /* renamed from: c */
    private final int f9675c;

    /* renamed from: d */
    private final C2521v0 f9676d;

    /* renamed from: e */
    private final SparseArray<C2281a> f9677e = new SparseArray<>();

    /* renamed from: f */
    private boolean f9678f;

    /* renamed from: g */
    private AbstractC2283f.AbstractC2284a f9679g;

    /* renamed from: h */
    private long f9680h;

    /* renamed from: i */
    private AbstractC2060y f9681i;

    /* renamed from: j */
    private C2521v0[] f9682j;

    /* renamed from: c.i.a.a.m2.v0.d$a */
    /* loaded from: classes.dex */
    private static final class C2281a implements AbstractC1867b0 {

        /* renamed from: a */
        private final int f9683a;

        /* renamed from: b */
        private final int f9684b;

        /* renamed from: c */
        private final C2521v0 f9685c;

        /* renamed from: d */
        private final C1903i f9686d = new C1903i();

        /* renamed from: e */
        public C2521v0 f9687e;

        /* renamed from: f */
        private AbstractC1867b0 f9688f;

        /* renamed from: g */
        private long f9689g;

        public C2281a(int i, int i2, C2521v0 c2521v0) {
            this.f9683a = i;
            this.f9684b = i2;
            this.f9685c = c2521v0;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: a */
        public int mo11883a(AbstractC4536k abstractC4536k, int i, boolean z, int i2) {
            return ((AbstractC1867b0) C2476p0.m17387i(this.f9688f)).mo11882b(abstractC4536k, i, z);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: b */
        public /* synthetic */ int mo11882b(AbstractC4536k abstractC4536k, int i, boolean z) {
            return C1859a0.m19585a(this, abstractC4536k, i, z);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: c */
        public /* synthetic */ void mo11881c(C2437b0 c2437b0, int i) {
            C1859a0.m19584b(this, c2437b0, i);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: d */
        public void mo11875d(long j, int i, int i2, int i3, AbstractC1867b0.C1868a c1868a) {
            long j2 = this.f9689g;
            if (j2 != -9223372036854775807L && j >= j2) {
                this.f9688f = this.f9686d;
            }
            ((AbstractC1867b0) C2476p0.m17387i(this.f9688f)).mo11875d(j, i, i2, i3, c1868a);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: e */
        public void mo11880e(C2521v0 c2521v0) {
            C2521v0 c2521v02 = this.f9685c;
            if (c2521v02 != null) {
                c2521v0 = c2521v0.m17046G(c2521v02);
            }
            this.f9687e = c2521v0;
            ((AbstractC1867b0) C2476p0.m17387i(this.f9688f)).mo11880e(this.f9687e);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0
        /* renamed from: f */
        public void mo11879f(C2437b0 c2437b0, int i, int i2) {
            ((AbstractC1867b0) C2476p0.m17387i(this.f9688f)).mo11881c(c2437b0, i);
        }

        /* renamed from: g */
        public void m18240g(AbstractC2283f.AbstractC2284a abstractC2284a, long j) {
            if (abstractC2284a == null) {
                this.f9688f = this.f9686d;
                return;
            }
            this.f9689g = j;
            AbstractC1867b0 mo18231f = abstractC2284a.mo18231f(this.f9683a, this.f9684b);
            this.f9688f = mo18231f;
            C2521v0 c2521v0 = this.f9687e;
            if (c2521v0 == null) {
                return;
            }
            mo18231f.mo11880e(c2521v0);
        }
    }

    public C2280d(AbstractC1917j abstractC1917j, int i, C2521v0 c2521v0) {
        this.f9674b = abstractC1917j;
        this.f9675c = i;
        this.f9676d = c2521v0;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2283f
    /* renamed from: a */
    public boolean mo18235a(AbstractC1928k abstractC1928k) {
        int mo11857g = this.f9674b.mo11857g(abstractC1928k, f9673a);
        C2445f.m17559f(mo11857g != 1);
        return mo11857g == 0;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2283f
    /* renamed from: b */
    public C2521v0[] mo18234b() {
        return this.f9682j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2283f
    /* renamed from: c */
    public void mo18233c(AbstractC2283f.AbstractC2284a abstractC2284a, long j, long j2) {
        this.f9679g = abstractC2284a;
        this.f9680h = j2;
        if (!this.f9678f) {
            this.f9674b.mo11861b(this);
            if (j != -9223372036854775807L) {
                this.f9674b.mo11860c(0L, j);
            }
            this.f9678f = true;
            return;
        }
        AbstractC1917j abstractC1917j = this.f9674b;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        abstractC1917j.mo11860c(0L, j);
        for (int i = 0; i < this.f9677e.size(); i++) {
            this.f9677e.valueAt(i).m18240g(abstractC2284a, j2);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2283f
    /* renamed from: d */
    public C1877e mo18232d() {
        AbstractC2060y abstractC2060y = this.f9681i;
        if (abstractC2060y instanceof C1877e) {
            return (C1877e) abstractC2060y;
        }
        return null;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1962l
    /* renamed from: f */
    public AbstractC1867b0 mo11906f(int i, int i2) {
        C2281a c2281a = this.f9677e.get(i);
        if (c2281a == null) {
            C2445f.m17559f(this.f9682j == null);
            c2281a = new C2281a(i, i2, i2 == this.f9675c ? this.f9676d : null);
            c2281a.m18240g(this.f9679g, this.f9680h);
            this.f9677e.put(i, c2281a);
        }
        return c2281a;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1962l
    /* renamed from: i */
    public void mo11902i(AbstractC2060y abstractC2060y) {
        this.f9681i = abstractC2060y;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1962l
    /* renamed from: o */
    public void mo11894o() {
        C2521v0[] c2521v0Arr = new C2521v0[this.f9677e.size()];
        for (int i = 0; i < this.f9677e.size(); i++) {
            c2521v0Arr[i] = (C2521v0) C2445f.m17557h(this.f9677e.valueAt(i).f9687e);
        }
        this.f9682j = c2521v0Arr;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2283f
    public void release() {
        this.f9674b.release();
    }
}
