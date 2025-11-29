package p063c.p120j.p121a.p122a;

import p063c.p120j.p121a.p122a.p126e2.C1790f;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2273n0;
import p063c.p120j.p121a.p122a.p167p2.AbstractC2511w;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.h0 */
/* loaded from: classes.dex */
public abstract class AbstractC1875h0 implements AbstractC2521q1, AbstractC2537s1 {

    /* renamed from: a */
    private final int f7961a;

    /* renamed from: c */
    private C2540t1 f7963c;

    /* renamed from: d */
    private int f7964d;

    /* renamed from: e */
    private int f7965e;

    /* renamed from: f */
    private AbstractC2273n0 f7966f;

    /* renamed from: g */
    private C2545v0[] f7967g;

    /* renamed from: h */
    private long f7968h;

    /* renamed from: i */
    private long f7969i;

    /* renamed from: k */
    private boolean f7971k;

    /* renamed from: l */
    private boolean f7972l;

    /* renamed from: b */
    private final C2550w0 f7962b = new C2550w0();

    /* renamed from: j */
    private long f7970j = Long.MIN_VALUE;

    public AbstractC1875h0(int i) {
        this.f7961a = i;
    }

    /* renamed from: A */
    protected final int m20618A() {
        return this.f7964d;
    }

    /* renamed from: B */
    public final C2545v0[] m20617B() {
        return (C2545v0[]) C2469f.m18567e(this.f7967g);
    }

    /* renamed from: C */
    public final boolean m20616C() {
        return mo18257f() ? this.f7971k : ((AbstractC2273n0) C2469f.m18567e(this.f7966f)).isReady();
    }

    /* renamed from: D */
    protected abstract void mo11799D();

    /* renamed from: E */
    protected void mo11797E(boolean z, boolean z2) {
    }

    /* renamed from: F */
    protected abstract void mo11795F(long j, boolean z);

    /* renamed from: G */
    protected void mo11793G() {
    }

    /* renamed from: H */
    protected void mo11791H() {
    }

    /* renamed from: I */
    protected void mo11789I() {
    }

    /* renamed from: J */
    protected abstract void mo11852J(C2545v0[] c2545v0Arr, long j, long j2);

    /* renamed from: K */
    public final int m20615K(C2550w0 c2550w0, C1790f c1790f, boolean z) {
        int mo12850f = ((AbstractC2273n0) C2469f.m18567e(this.f7966f)).mo12850f(c2550w0, c1790f, z);
        if (mo12850f == -4) {
            if (c1790f.m20850k()) {
                this.f7970j = Long.MIN_VALUE;
                return this.f7971k ? -4 : -3;
            }
            long j = c1790f.f7759e + this.f7968h;
            c1790f.f7759e = j;
            this.f7970j = Math.max(this.f7970j, j);
        } else if (mo12850f == -5) {
            C2545v0 c2545v0 = (C2545v0) C2469f.m18567e(c2550w0.f10750b);
            if (c2545v0.f10700p != Long.MAX_VALUE) {
                c2550w0.f10750b = c2545v0.m18052n().m18006i0(c2545v0.f10700p + this.f7968h).m18045E();
            }
        }
        return mo12850f;
    }

    /* renamed from: L */
    public int m20614L(long j) {
        return ((AbstractC2273n0) C2469f.m18567e(this.f7966f)).mo12849i(j - this.f7968h);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: e */
    public final void mo18258e() {
        boolean z = true;
        if (this.f7965e != 1) {
            z = false;
        }
        C2469f.m18566f(z);
        this.f7962b.m17985a();
        this.f7965e = 0;
        this.f7966f = null;
        this.f7967g = null;
        this.f7971k = false;
        mo11799D();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: f */
    public final boolean mo18257f() {
        return this.f7970j == Long.MIN_VALUE;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: g */
    public final void mo18256g(C2545v0[] c2545v0Arr, AbstractC2273n0 abstractC2273n0, long j, long j2) {
        C2469f.m18566f(!this.f7971k);
        this.f7966f = abstractC2273n0;
        this.f7970j = j2;
        this.f7967g = c2545v0Arr;
        this.f7968h = j2;
        mo11852J(c2545v0Arr, j, j2);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    public final int getState() {
        return this.f7965e;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1, p063c.p120j.p121a.p122a.AbstractC2537s1
    public final int getTrackType() {
        return this.f7961a;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: h */
    public final void mo18255h() {
        this.f7971k = true;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: i */
    public final AbstractC2537s1 mo18254i() {
        return this;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: k */
    public /* synthetic */ void mo11756k(float f, float f2) {
        C2457p1.m18651a(this, f, f2);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: l */
    public final void mo18253l(int i) {
        this.f7964d = i;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: m */
    public final void mo18252m(C2540t1 c2540t1, C2545v0[] c2545v0Arr, AbstractC2273n0 abstractC2273n0, long j, boolean z, boolean z2, long j2, long j3) {
        C2469f.m18566f(this.f7965e == 0);
        this.f7963c = c2540t1;
        this.f7965e = 1;
        this.f7969i = j;
        mo11797E(z, z2);
        mo18256g(c2545v0Arr, abstractC2273n0, j2, j3);
        mo11795F(j, z);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2537s1
    /* renamed from: n */
    public int mo18062n() {
        return 0;
    }

    @Override // p063c.p120j.p121a.p122a.C2333n1.AbstractC2335b
    /* renamed from: p */
    public void mo11752p(int i, Object obj) {
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: q */
    public final AbstractC2273n0 mo18251q() {
        return this.f7966f;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: r */
    public final void mo18250r() {
        ((AbstractC2273n0) C2469f.m18567e(this.f7966f)).mo12854a();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    public final void reset() {
        C2469f.m18566f(this.f7965e == 0);
        this.f7962b.m17985a();
        mo11793G();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: s */
    public final long mo18249s() {
        return this.f7970j;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    public final void start() {
        boolean z = true;
        if (this.f7965e != 1) {
            z = false;
        }
        C2469f.m18566f(z);
        this.f7965e = 2;
        mo11791H();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    public final void stop() {
        C2469f.m18566f(this.f7965e == 2);
        this.f7965e = 1;
        mo11789I();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: t */
    public final void mo18248t(long j) {
        this.f7971k = false;
        this.f7969i = j;
        this.f7970j = j;
        mo11795F(j, false);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: u */
    public final boolean mo18247u() {
        return this.f7971k;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: v */
    public AbstractC2511w mo18246v() {
        return null;
    }

    /* renamed from: w */
    public final C2456p0 m20613w(Throwable th, C2545v0 c2545v0) {
        return m20612x(th, c2545v0, false);
    }

    /* renamed from: x */
    public final C2456p0 m20612x(Throwable th, C2545v0 c2545v0, boolean z) {
        int i;
        if (c2545v0 != null && !this.f7972l) {
            this.f7972l = true;
            try {
                int m18192d = C2526r1.m18192d(mo11849a(c2545v0));
                this.f7972l = false;
                i = m18192d;
            } catch (C2456p0 unused) {
                this.f7972l = false;
            } catch (Throwable th2) {
                this.f7972l = false;
                throw th2;
            }
            return C2456p0.m18655c(th, getName(), m20618A(), c2545v0, i, z);
        }
        i = 4;
        return C2456p0.m18655c(th, getName(), m20618A(), c2545v0, i, z);
    }

    /* renamed from: y */
    public final C2540t1 m20611y() {
        return (C2540t1) C2469f.m18567e(this.f7963c);
    }

    /* renamed from: z */
    public final C2550w0 m20610z() {
        this.f7962b.m17985a();
        return this.f7962b;
    }
}
