package p063c.p118i.p119a.p120a;

import p063c.p118i.p119a.p120a.p124e2.C1766f;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2249n0;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2487w;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.h0 */
/* loaded from: classes.dex */
public abstract class AbstractC1851h0 implements AbstractC2497q1, AbstractC2513s1 {

    /* renamed from: a */
    private final int f7933a;

    /* renamed from: c */
    private C2516t1 f7935c;

    /* renamed from: d */
    private int f7936d;

    /* renamed from: e */
    private int f7937e;

    /* renamed from: f */
    private AbstractC2249n0 f7938f;

    /* renamed from: g */
    private C2521v0[] f7939g;

    /* renamed from: h */
    private long f7940h;

    /* renamed from: i */
    private long f7941i;

    /* renamed from: k */
    private boolean f7943k;

    /* renamed from: l */
    private boolean f7944l;

    /* renamed from: b */
    private final C2526w0 f7934b = new C2526w0();

    /* renamed from: j */
    private long f7942j = Long.MIN_VALUE;

    public AbstractC1851h0(int i) {
        this.f7933a = i;
    }

    /* renamed from: A */
    protected final int m19611A() {
        return this.f7936d;
    }

    /* renamed from: B */
    public final C2521v0[] m19610B() {
        return (C2521v0[]) C2445f.m17560e(this.f7939g);
    }

    /* renamed from: C */
    public final boolean m19609C() {
        return mo17250f() ? this.f7943k : ((AbstractC2249n0) C2445f.m17560e(this.f7938f)).isReady();
    }

    /* renamed from: D */
    protected abstract void mo10889D();

    /* renamed from: E */
    protected void mo10887E(boolean z, boolean z2) {
    }

    /* renamed from: F */
    protected abstract void mo10885F(long j, boolean z);

    /* renamed from: G */
    protected void mo10883G() {
    }

    /* renamed from: H */
    protected void mo10881H() {
    }

    /* renamed from: I */
    protected void mo10879I() {
    }

    /* renamed from: J */
    protected abstract void mo10942J(C2521v0[] c2521v0Arr, long j, long j2);

    /* renamed from: K */
    public final int m19608K(C2526w0 c2526w0, C1766f c1766f, boolean z) {
        int mo11940f = ((AbstractC2249n0) C2445f.m17560e(this.f7938f)).mo11940f(c2526w0, c1766f, z);
        if (mo11940f == -4) {
            if (c1766f.m19843k()) {
                this.f7942j = Long.MIN_VALUE;
                return this.f7943k ? -4 : -3;
            }
            long j = c1766f.f7731e + this.f7940h;
            c1766f.f7731e = j;
            this.f7942j = Math.max(this.f7942j, j);
        } else if (mo11940f == -5) {
            C2521v0 c2521v0 = (C2521v0) C2445f.m17560e(c2526w0.f10722b);
            if (c2521v0.f10672p != Long.MAX_VALUE) {
                c2526w0.f10722b = c2521v0.m17045l().m16999i0(c2521v0.f10672p + this.f7940h).m17038E();
            }
        }
        return mo11940f;
    }

    /* renamed from: L */
    public int m19607L(long j) {
        return ((AbstractC2249n0) C2445f.m17560e(this.f7938f)).mo11939i(j - this.f7940h);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: e */
    public final void mo17251e() {
        boolean z = true;
        if (this.f7937e != 1) {
            z = false;
        }
        C2445f.m17559f(z);
        this.f7934b.m16978a();
        this.f7937e = 0;
        this.f7938f = null;
        this.f7939g = null;
        this.f7943k = false;
        mo10889D();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: f */
    public final boolean mo17250f() {
        return this.f7942j == Long.MIN_VALUE;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: g */
    public final void mo17249g(C2521v0[] c2521v0Arr, AbstractC2249n0 abstractC2249n0, long j, long j2) {
        C2445f.m17559f(!this.f7943k);
        this.f7938f = abstractC2249n0;
        this.f7942j = j2;
        this.f7939g = c2521v0Arr;
        this.f7940h = j2;
        mo10942J(c2521v0Arr, j, j2);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    public final int getState() {
        return this.f7937e;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1, p063c.p118i.p119a.p120a.AbstractC2513s1
    public final int getTrackType() {
        return this.f7933a;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: h */
    public final void mo17248h() {
        this.f7943k = true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: i */
    public final AbstractC2513s1 mo17247i() {
        return this;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: k */
    public /* synthetic */ void mo10846k(float f, float f2) {
        C2433p1.m17644a(this, f, f2);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: l */
    public final void mo17246l(int i) {
        this.f7936d = i;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: m */
    public final void mo17245m(C2516t1 c2516t1, C2521v0[] c2521v0Arr, AbstractC2249n0 abstractC2249n0, long j, boolean z, boolean z2, long j2, long j3) {
        C2445f.m17559f(this.f7937e == 0);
        this.f7935c = c2516t1;
        this.f7937e = 1;
        this.f7941i = j;
        mo10887E(z, z2);
        mo17249g(c2521v0Arr, abstractC2249n0, j2, j3);
        mo10885F(j, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2513s1
    /* renamed from: n */
    public int mo17055n() {
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.C2309n1.AbstractC2311b
    /* renamed from: p */
    public void mo10842p(int i, Object obj) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: q */
    public final AbstractC2249n0 mo17244q() {
        return this.f7938f;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: r */
    public final void mo17243r() {
        ((AbstractC2249n0) C2445f.m17560e(this.f7938f)).mo11944a();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    public final void reset() {
        C2445f.m17559f(this.f7937e == 0);
        this.f7934b.m16978a();
        mo10883G();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: s */
    public final long mo17242s() {
        return this.f7942j;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    public final void start() {
        boolean z = true;
        if (this.f7937e != 1) {
            z = false;
        }
        C2445f.m17559f(z);
        this.f7937e = 2;
        mo10881H();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    public final void stop() {
        C2445f.m17559f(this.f7937e == 2);
        this.f7937e = 1;
        mo10879I();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: t */
    public final void mo17241t(long j) {
        this.f7943k = false;
        this.f7941i = j;
        this.f7942j = j;
        mo10885F(j, false);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: u */
    public final boolean mo17240u() {
        return this.f7943k;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: v */
    public AbstractC2487w mo17239v() {
        return null;
    }

    /* renamed from: w */
    public final C2432p0 m19606w(Throwable th, C2521v0 c2521v0) {
        return m19605x(th, c2521v0, false);
    }

    /* renamed from: x */
    public final C2432p0 m19605x(Throwable th, C2521v0 c2521v0, boolean z) {
        int i;
        if (c2521v0 != null && !this.f7944l) {
            this.f7944l = true;
            try {
                int m17185d = C2502r1.m17185d(mo10939a(c2521v0));
                this.f7944l = false;
                i = m17185d;
            } catch (C2432p0 unused) {
                this.f7944l = false;
            } catch (Throwable th2) {
                this.f7944l = false;
                throw th2;
            }
            return C2432p0.m17648c(th, getName(), m19611A(), c2521v0, i, z);
        }
        i = 4;
        return C2432p0.m17648c(th, getName(), m19611A(), c2521v0, i, z);
    }

    /* renamed from: y */
    public final C2516t1 m19604y() {
        return (C2516t1) C2445f.m17560e(this.f7935c);
    }

    /* renamed from: z */
    public final C2526w0 m19603z() {
        this.f7934b.m16978a();
        return this.f7934b;
    }
}
