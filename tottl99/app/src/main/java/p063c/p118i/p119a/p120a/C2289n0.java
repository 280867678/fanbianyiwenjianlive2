package p063c.p118i.p119a.p120a;

import p063c.p118i.p119a.p120a.p165p2.AbstractC2434h;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2469w;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2441i0;

/* renamed from: c.i.a.a.n0 */
/* loaded from: classes.dex */
final class C2289n0 implements AbstractC2469w {

    /* renamed from: a */
    private final C2441i0 f9780a;

    /* renamed from: b */
    private final AbstractC2290a f9781b;

    /* renamed from: c */
    private AbstractC2479q1 f9782c;

    /* renamed from: d */
    private AbstractC2469w f9783d;

    /* renamed from: e */
    private boolean f9784e = true;

    /* renamed from: f */
    private boolean f9785f;

    /* renamed from: c.i.a.a.n0$a */
    /* loaded from: classes.dex */
    public interface AbstractC2290a {
        void onPlaybackParametersChanged(C2048j1 c2048j1);
    }

    public C2289n0(AbstractC2290a abstractC2290a, AbstractC2434h abstractC2434h) {
        this.f9781b = abstractC2290a;
        this.f9780a = new C2441i0(abstractC2434h);
    }

    /* renamed from: f */
    private boolean m11034f(boolean z) {
        AbstractC2479q1 abstractC2479q1 = this.f9782c;
        return abstractC2479q1 == null || abstractC2479q1.mo7172b() || (!this.f9782c.isReady() && (z || this.f9782c.mo7566f()));
    }

    /* renamed from: k */
    private void m11035k(boolean z) {
        if (m11034f(z)) {
            this.f9784e = true;
            if (!this.f9785f) {
                return;
            }
            this.f9780a.mo8929b();
            return;
        }
        AbstractC2469w abstractC2469w = (AbstractC2469w) C2427f.m11766e(this.f9783d);
        long mo7179j = abstractC2469w.mo7179j();
        if (this.f9784e) {
            if (mo7179j < this.f9780a.mo7179j()) {
                this.f9780a.mo8930e();
                return;
            }
            this.f9784e = false;
            if (this.f9785f) {
                this.f9780a.mo8929b();
            }
        }
        this.f9780a.mo8928a(mo7179j);
        C2048j1 mo7173c = abstractC2469w.mo7173c();
        if (mo7173c.equals(this.f9780a.mo7173c())) {
            return;
        }
        this.f9780a.mo7174d(mo7173c);
        this.f9781b.onPlaybackParametersChanged(mo7173c);
    }

    /* renamed from: a */
    public void mo8547a(AbstractC2479q1 abstractC2479q1) {
        if (abstractC2479q1 == this.f9782c) {
            this.f9783d = null;
            this.f9782c = null;
            this.f9784e = true;
        }
    }

    /* renamed from: b */
    public void mo8548b(AbstractC2479q1 abstractC2479q1) {
        AbstractC2469w abstractC2469w;
        AbstractC2469w mo7186v = abstractC2479q1.mo7186v();
        if (mo7186v == null || mo7186v == (abstractC2469w = this.f9783d)) {
            return;
        }
        if (abstractC2469w != null) {
            throw C2414p0.m11679e(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.f9783d = mo7186v;
        this.f9782c = abstractC2479q1;
        mo7186v.mo7174d(this.f9780a.mo7173c());
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2469w
    /* renamed from: c */
    public C2048j1 mo7173c() {
        AbstractC2469w abstractC2469w = this.f9783d;
        return abstractC2469w != null ? abstractC2469w.mo7173c() : this.f9780a.mo7173c();
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2469w
    /* renamed from: d */
    public void mo7174d(C2048j1 c2048j1) {
        AbstractC2469w abstractC2469w = this.f9783d;
        if (abstractC2469w != null) {
            abstractC2469w.mo7174d(c2048j1);
            c2048j1 = this.f9783d.mo7173c();
        }
        this.f9780a.mo7174d(c2048j1);
    }

    /* renamed from: e */
    public void mo8549e(long j) {
        this.f9780a.mo8928a(j);
    }

    /* renamed from: g */
    public void mo8550g() {
        this.f9785f = true;
        this.f9780a.mo8929b();
    }

    /* renamed from: h */
    public void mo8551h() {
        this.f9785f = false;
        this.f9780a.mo8930e();
    }

    /* renamed from: i */
    public long mo8552i(boolean z) {
        m11035k(z);
        return mo7179j();
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2469w
    /* renamed from: j */
    public long mo7179j() {
        return this.f9784e ? this.f9780a.mo7179j() : ((AbstractC2469w) C2427f.m11766e(this.f9783d)).mo7179j();
    }
}
