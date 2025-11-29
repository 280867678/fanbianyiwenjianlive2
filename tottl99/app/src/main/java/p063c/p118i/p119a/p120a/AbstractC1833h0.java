package p063c.p118i.p119a.p120a;

import p063c.p118i.p119a.p120a.p124e2.C1748f;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2469w;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.h0 */
/* loaded from: classes.dex */
public abstract class AbstractC1833h0 implements AbstractC2479q1, AbstractC2495s1 {

    /* renamed from: a */
    private final int f7927a;

    /* renamed from: c */
    private C2498t1 f7929c;

    /* renamed from: d */
    private int f7930d;

    /* renamed from: e */
    private int f7931e;

    /* renamed from: f */
    private AbstractC2231n0 f7932f;

    /* renamed from: g */
    private C2503v0[] f7933g;

    /* renamed from: h */
    private long f7934h;

    /* renamed from: i */
    private long f7935i;

    /* renamed from: k */
    private boolean f7937k;

    /* renamed from: l */
    private boolean f7938l;

    /* renamed from: b */
    private final C2508w0 f7928b = new C2508w0();

    /* renamed from: j */
    private long f7936j = Long.MIN_VALUE;

    public AbstractC1833h0(int i) {
        this.f7927a = i;
    }

    /* renamed from: A */
    protected final int mo7559A() {
        return this.f7930d;
    }

    /* renamed from: B */
    public final C2503v0[] mo7560B() {
        return (C2503v0[]) C2427f.m11766e(this.f7933g);
    }

    /* renamed from: C */
    public final boolean mo7561C() {
        return mo7566f() ? this.f7937k : ((AbstractC2231n0) C2427f.m11766e(this.f7932f)).isReady();
    }

    /* renamed from: D */
    protected abstract void mo7156D();

    /* renamed from: E */
    protected void mo7157E(boolean z, boolean z2) {
    }

    /* renamed from: F */
    protected abstract void mo7158F(long j, boolean z);

    /* renamed from: G */
    protected void mo7159G() {
    }

    /* renamed from: H */
    protected void mo7160H() {
    }

    /* renamed from: I */
    protected void mo7161I() {
    }

    /* renamed from: J */
    protected abstract void mo7562J(C2503v0[] c2503v0Arr, long j, long j2);

    /* renamed from: K */
    public final int mo7563K(C2508w0 c2508w0, C1748f c1748f, boolean z) {
        int mo8372f = ((AbstractC2231n0) C2427f.m11766e(this.f7932f)).mo8372f(c2508w0, c1748f, z);
        if (mo8372f == -4) {
            if (c1748f.mo7382k()) {
                this.f7936j = Long.MIN_VALUE;
                return this.f7937k ? -4 : -3;
            }
            long j = c1748f.f7725e + this.f7934h;
            c1748f.f7725e = j;
            this.f7936j = Math.max(this.f7936j, j);
        } else if (mo8372f == -5) {
            C2503v0 c2503v0 = (C2503v0) C2427f.m11766e(c2508w0.f10716b);
            if (c2503v0.f10666p != Long.MAX_VALUE) {
                c2508w0.f10716b = c2503v0.mo9043l().mo9080i0(c2503v0.f10666p + this.f7934h).mo9050E();
            }
        }
        return mo8372f;
    }

    /* renamed from: L */
    public int mo7564L(long j) {
        return ((AbstractC2231n0) C2427f.m11766e(this.f7932f)).mo8373i(j - this.f7934h);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: e */
    public final void mo7565e() {
        boolean z = true;
        if (this.f7931e != 1) {
            z = false;
        }
        C2427f.m11767f(z);
        this.f7928b.mo9085a();
        this.f7931e = 0;
        this.f7932f = null;
        this.f7933g = null;
        this.f7937k = false;
        mo7156D();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: f */
    public final boolean mo7566f() {
        return this.f7936j == Long.MIN_VALUE;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: g */
    public final void mo7567g(C2503v0[] c2503v0Arr, AbstractC2231n0 abstractC2231n0, long j, long j2) {
        C2427f.m11767f(!this.f7937k);
        this.f7932f = abstractC2231n0;
        this.f7936j = j2;
        this.f7933g = c2503v0Arr;
        this.f7934h = j2;
        mo7562J(c2503v0Arr, j, j2);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    public final int getState() {
        return this.f7931e;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1, p063c.p118i.p119a.p120a.AbstractC2495s1
    public final int getTrackType() {
        return this.f7927a;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: h */
    public final void mo7570h() {
        this.f7937k = true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: i */
    public final AbstractC2495s1 mo7571i() {
        return this;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: k */
    public /* synthetic */ void mo7572k(float f, float f2) {
        C2415p1.m11682a(this, f, f2);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: l */
    public final void mo7573l(int i) {
        this.f7930d = i;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: m */
    public final void mo7574m(C2498t1 c2498t1, C2503v0[] c2503v0Arr, AbstractC2231n0 abstractC2231n0, long j, boolean z, boolean z2, long j2, long j3) {
        C2427f.m11767f(this.f7931e == 0);
        this.f7929c = c2498t1;
        this.f7931e = 1;
        this.f7935i = j;
        mo7157E(z, z2);
        mo7567g(c2503v0Arr, abstractC2231n0, j2, j3);
        mo7158F(j, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2495s1
    /* renamed from: n */
    public int mo7575n() {
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.C2291n1.AbstractC2293b
    /* renamed from: p */
    public void mo7180p(int i, Object obj) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: q */
    public final AbstractC2231n0 mo7576q() {
        return this.f7932f;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: r */
    public final void mo7577r() {
        ((AbstractC2231n0) C2427f.m11766e(this.f7932f)).mo8371a();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    public final void reset() {
        C2427f.m11767f(this.f7931e == 0);
        this.f7928b.mo9085a();
        mo7159G();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: s */
    public final long mo7579s() {
        return this.f7936j;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    public final void start() {
        boolean z = true;
        if (this.f7931e != 1) {
            z = false;
        }
        C2427f.m11767f(z);
        this.f7931e = 2;
        mo7160H();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    public final void stop() {
        C2427f.m11767f(this.f7931e == 2);
        this.f7931e = 1;
        mo7161I();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: t */
    public final void mo7582t(long j) {
        this.f7937k = false;
        this.f7935i = j;
        this.f7936j = j;
        mo7158F(j, false);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: u */
    public final boolean mo7583u() {
        return this.f7937k;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: v */
    public AbstractC2469w mo7186v() {
        return null;
    }

    /* renamed from: w */
    public final C2414p0 mo7584w(Throwable th, C2503v0 c2503v0) {
        return mo7585x(th, c2503v0, false);
    }

    /* renamed from: x */
    public final C2414p0 mo7585x(Throwable th, C2503v0 c2503v0, boolean z) {
        int i;
        if (c2503v0 != null && !this.f7938l) {
            this.f7938l = true;
            try {
                int m12207d = C2484r1.m12207d(mo7937a(c2503v0));
                this.f7938l = false;
                i = m12207d;
            } catch (C2414p0 unused) {
                this.f7938l = false;
            } catch (Throwable th2) {
                this.f7938l = false;
                throw th2;
            }
            return C2414p0.m11677c(th, getName(), mo7559A(), c2503v0, i, z);
        }
        i = 4;
        return C2414p0.m11677c(th, getName(), mo7559A(), c2503v0, i, z);
    }

    /* renamed from: y */
    public final C2498t1 mo7586y() {
        return (C2498t1) C2427f.m11766e(this.f7929c);
    }

    /* renamed from: z */
    public final C2508w0 mo7587z() {
        this.f7928b.mo9085a();
        return this.f7928b;
    }
}
