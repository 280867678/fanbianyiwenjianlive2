package p063c.p118i.p119a.p120a;

import p063c.p118i.p119a.p120a.p165p2.AbstractC2452h;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2487w;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2459i0;

/* renamed from: c.i.a.a.n0 */
/* loaded from: classes.dex */
final class C2307n0 implements AbstractC2487w {

    /* renamed from: a */
    private final C2459i0 f9786a;

    /* renamed from: b */
    private final AbstractC2308a f9787b;

    /* renamed from: c */
    private AbstractC2497q1 f9788c;

    /* renamed from: d */
    private AbstractC2487w f9789d;

    /* renamed from: e */
    private boolean f9790e = true;

    /* renamed from: f */
    private boolean f9791f;

    /* renamed from: c.i.a.a.n0$a */
    /* loaded from: classes.dex */
    public interface AbstractC2308a {
        void onPlaybackParametersChanged(C2066j1 c2066j1);
    }

    public C2307n0(AbstractC2308a abstractC2308a, AbstractC2452h abstractC2452h) {
        this.f9787b = abstractC2308a;
        this.f9786a = new C2459i0(abstractC2452h);
    }

    /* renamed from: f */
    private boolean m18164f(boolean z) {
        AbstractC2497q1 abstractC2497q1 = this.f9788c;
        return abstractC2497q1 == null || abstractC2497q1.mo10938b() || (!this.f9788c.isReady() && (z || this.f9788c.mo17250f()));
    }

    /* renamed from: k */
    private void m18160k(boolean z) {
        if (m18164f(z)) {
            this.f9790e = true;
            if (!this.f9791f) {
                return;
            }
            this.f9786a.m17516b();
            return;
        }
        AbstractC2487w abstractC2487w = (AbstractC2487w) C2445f.m17560e(this.f9789d);
        long mo17288j = abstractC2487w.mo17288j();
        if (this.f9790e) {
            if (mo17288j < this.f9786a.mo17288j()) {
                this.f9786a.m17515e();
                return;
            }
            this.f9790e = false;
            if (this.f9791f) {
                this.f9786a.m17516b();
            }
        }
        this.f9786a.m17517a(mo17288j);
        C2066j1 mo17290c = abstractC2487w.mo17290c();
        if (mo17290c.equals(this.f9786a.mo17290c())) {
            return;
        }
        this.f9786a.mo17289d(mo17290c);
        this.f9787b.onPlaybackParametersChanged(mo17290c);
    }

    /* renamed from: a */
    public void m18167a(AbstractC2497q1 abstractC2497q1) {
        if (abstractC2497q1 == this.f9788c) {
            this.f9789d = null;
            this.f9788c = null;
            this.f9790e = true;
        }
    }

    /* renamed from: b */
    public void m18166b(AbstractC2497q1 abstractC2497q1) {
        AbstractC2487w abstractC2487w;
        AbstractC2487w mo17239v = abstractC2497q1.mo17239v();
        if (mo17239v == null || mo17239v == (abstractC2487w = this.f9789d)) {
            return;
        }
        if (abstractC2487w != null) {
            throw C2432p0.m17646e(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.f9789d = mo17239v;
        this.f9788c = abstractC2497q1;
        mo17239v.mo17289d(this.f9786a.mo17290c());
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2487w
    /* renamed from: c */
    public C2066j1 mo17290c() {
        AbstractC2487w abstractC2487w = this.f9789d;
        return abstractC2487w != null ? abstractC2487w.mo17290c() : this.f9786a.mo17290c();
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2487w
    /* renamed from: d */
    public void mo17289d(C2066j1 c2066j1) {
        AbstractC2487w abstractC2487w = this.f9789d;
        if (abstractC2487w != null) {
            abstractC2487w.mo17289d(c2066j1);
            c2066j1 = this.f9789d.mo17290c();
        }
        this.f9786a.mo17289d(c2066j1);
    }

    /* renamed from: e */
    public void m18165e(long j) {
        this.f9786a.m17517a(j);
    }

    /* renamed from: g */
    public void m18163g() {
        this.f9791f = true;
        this.f9786a.m17516b();
    }

    /* renamed from: h */
    public void m18162h() {
        this.f9791f = false;
        this.f9786a.m17515e();
    }

    /* renamed from: i */
    public long m18161i(boolean z) {
        m18160k(z);
        return mo17288j();
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2487w
    /* renamed from: j */
    public long mo17288j() {
        return this.f9790e ? this.f9786a.mo17288j() : ((AbstractC2487w) C2445f.m17560e(this.f9789d)).mo17288j();
    }
}
