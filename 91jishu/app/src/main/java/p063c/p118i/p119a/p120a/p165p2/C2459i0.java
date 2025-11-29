package p063c.p118i.p119a.p120a.p165p2;

import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2066j1;

/* renamed from: c.i.a.a.p2.i0 */
/* loaded from: classes.dex */
public final class C2459i0 implements AbstractC2487w {

    /* renamed from: a */
    private final AbstractC2452h f10441a;

    /* renamed from: b */
    private boolean f10442b;

    /* renamed from: c */
    private long f10443c;

    /* renamed from: d */
    private long f10444d;

    /* renamed from: e */
    private C2066j1 f10445e = C2066j1.f9036a;

    public C2459i0(AbstractC2452h abstractC2452h) {
        this.f10441a = abstractC2452h;
    }

    /* renamed from: a */
    public void m17517a(long j) {
        this.f10443c = j;
        if (this.f10442b) {
            this.f10444d = this.f10441a.mo17509c();
        }
    }

    /* renamed from: b */
    public void m17516b() {
        if (!this.f10442b) {
            this.f10444d = this.f10441a.mo17509c();
            this.f10442b = true;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2487w
    /* renamed from: c */
    public C2066j1 mo17290c() {
        return this.f10445e;
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2487w
    /* renamed from: d */
    public void mo17289d(C2066j1 c2066j1) {
        if (this.f10442b) {
            m17517a(mo17288j());
        }
        this.f10445e = c2066j1;
    }

    /* renamed from: e */
    public void m17515e() {
        if (this.f10442b) {
            m17517a(mo17288j());
            this.f10442b = false;
        }
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2487w
    /* renamed from: j */
    public long mo17288j() {
        long j = this.f10443c;
        if (this.f10442b) {
            long mo17509c = this.f10441a.mo17509c() - this.f10444d;
            C2066j1 c2066j1 = this.f10445e;
            return j + (c2066j1.f9037b == 1.0f ? C1856i0.m19599c(mo17509c) : c2066j1.m18880a(mo17509c));
        }
        return j;
    }
}
