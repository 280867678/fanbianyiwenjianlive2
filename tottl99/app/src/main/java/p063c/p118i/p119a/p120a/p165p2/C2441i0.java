package p063c.p118i.p119a.p120a.p165p2;

import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.C2048j1;

/* renamed from: c.i.a.a.p2.i0 */
/* loaded from: classes.dex */
public final class C2441i0 implements AbstractC2469w {

    /* renamed from: a */
    private final AbstractC2434h f10435a;

    /* renamed from: b */
    private boolean f10436b;

    /* renamed from: c */
    private long f10437c;

    /* renamed from: d */
    private long f10438d;

    /* renamed from: e */
    private C2048j1 f10439e = C2048j1.f9030a;

    public C2441i0(AbstractC2434h abstractC2434h) {
        this.f10435a = abstractC2434h;
    }

    /* renamed from: a */
    public void mo8928a(long j) {
        this.f10437c = j;
        if (this.f10436b) {
            this.f10438d = this.f10435a.mo8925c();
        }
    }

    /* renamed from: b */
    public void mo8929b() {
        if (!this.f10436b) {
            this.f10438d = this.f10435a.mo8925c();
            this.f10436b = true;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2469w
    /* renamed from: c */
    public C2048j1 mo7173c() {
        return this.f10439e;
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2469w
    /* renamed from: d */
    public void mo7174d(C2048j1 c2048j1) {
        if (this.f10436b) {
            mo8928a(mo7179j());
        }
        this.f10439e = c2048j1;
    }

    /* renamed from: e */
    public void mo8930e() {
        if (this.f10436b) {
            mo8928a(mo7179j());
            this.f10436b = false;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2469w
    /* renamed from: j */
    public long mo7179j() {
        long j = this.f10437c;
        if (this.f10436b) {
            long mo8925c = this.f10435a.mo8925c() - this.f10438d;
            C2048j1 c2048j1 = this.f10439e;
            return j + (c2048j1.f9031b == 1.0f ? C1838i0.m8817c(mo8925c) : c2048j1.mo7858a(mo8925c));
        }
        return j;
    }
}
