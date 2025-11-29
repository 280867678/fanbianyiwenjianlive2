package p063c.p120j.p121a.p122a;

import p063c.p120j.p121a.p122a.p167p2.AbstractC2476h;
import p063c.p120j.p121a.p122a.p167p2.AbstractC2511w;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2483i0;

/* renamed from: c.j.a.a.n0 */
/* loaded from: classes.dex */
final class C2331n0 implements AbstractC2511w {

    /* renamed from: a */
    private final C2483i0 f9814a;

    /* renamed from: b */
    private final AbstractC2332a f9815b;

    /* renamed from: c */
    private AbstractC2521q1 f9816c;

    /* renamed from: d */
    private AbstractC2511w f9817d;

    /* renamed from: e */
    private boolean f9818e = true;

    /* renamed from: f */
    private boolean f9819f;

    /* renamed from: c.j.a.a.n0$a */
    /* loaded from: classes.dex */
    public interface AbstractC2332a {
        void onPlaybackParametersChanged(C2090j1 c2090j1);
    }

    public C2331n0(AbstractC2332a abstractC2332a, AbstractC2476h abstractC2476h) {
        this.f9815b = abstractC2332a;
        this.f9814a = new C2483i0(abstractC2476h);
    }

    /* renamed from: f */
    private boolean m19171f(boolean z) {
        AbstractC2521q1 abstractC2521q1 = this.f9816c;
        return abstractC2521q1 == null || abstractC2521q1.mo11848b() || (!this.f9816c.isReady() && (z || this.f9816c.mo18257f()));
    }

    /* renamed from: k */
    private void m19167k(boolean z) {
        if (m19171f(z)) {
            this.f9818e = true;
            if (!this.f9819f) {
                return;
            }
            this.f9814a.m18523b();
            return;
        }
        AbstractC2511w abstractC2511w = (AbstractC2511w) C2469f.m18567e(this.f9817d);
        long mo18295j = abstractC2511w.mo18295j();
        if (this.f9818e) {
            if (mo18295j < this.f9814a.mo18295j()) {
                this.f9814a.m18522e();
                return;
            }
            this.f9818e = false;
            if (this.f9819f) {
                this.f9814a.m18523b();
            }
        }
        this.f9814a.m18524a(mo18295j);
        C2090j1 mo18297c = abstractC2511w.mo18297c();
        if (mo18297c.equals(this.f9814a.mo18297c())) {
            return;
        }
        this.f9814a.mo18296d(mo18297c);
        this.f9815b.onPlaybackParametersChanged(mo18297c);
    }

    /* renamed from: a */
    public void m19174a(AbstractC2521q1 abstractC2521q1) {
        if (abstractC2521q1 == this.f9816c) {
            this.f9817d = null;
            this.f9816c = null;
            this.f9818e = true;
        }
    }

    /* renamed from: b */
    public void m19173b(AbstractC2521q1 abstractC2521q1) {
        AbstractC2511w abstractC2511w;
        AbstractC2511w mo18246v = abstractC2521q1.mo18246v();
        if (mo18246v == null || mo18246v == (abstractC2511w = this.f9817d)) {
            return;
        }
        if (abstractC2511w != null) {
            throw C2456p0.m18653e(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
        this.f9817d = mo18246v;
        this.f9816c = abstractC2521q1;
        mo18246v.mo18296d(this.f9814a.mo18297c());
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2511w
    /* renamed from: c */
    public C2090j1 mo18297c() {
        AbstractC2511w abstractC2511w = this.f9817d;
        return abstractC2511w != null ? abstractC2511w.mo18297c() : this.f9814a.mo18297c();
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2511w
    /* renamed from: d */
    public void mo18296d(C2090j1 c2090j1) {
        AbstractC2511w abstractC2511w = this.f9817d;
        if (abstractC2511w != null) {
            abstractC2511w.mo18296d(c2090j1);
            c2090j1 = this.f9817d.mo18297c();
        }
        this.f9814a.mo18296d(c2090j1);
    }

    /* renamed from: e */
    public void m19172e(long j) {
        this.f9814a.m18524a(j);
    }

    /* renamed from: g */
    public void m19170g() {
        this.f9819f = true;
        this.f9814a.m18523b();
    }

    /* renamed from: h */
    public void m19169h() {
        this.f9819f = false;
        this.f9814a.m18522e();
    }

    /* renamed from: i */
    public long m19168i(boolean z) {
        m19167k(z);
        return mo18295j();
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2511w
    /* renamed from: j */
    public long mo18295j() {
        return this.f9818e ? this.f9814a.mo18295j() : ((AbstractC2511w) C2469f.m18567e(this.f9817d)).mo18295j();
    }
}
