package p063c.p120j.p121a.p122a.p167p2;

import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2090j1;

/* renamed from: c.j.a.a.p2.i0 */
/* loaded from: classes.dex */
public final class C2483i0 implements AbstractC2511w {

    /* renamed from: a */
    private final AbstractC2476h f10469a;

    /* renamed from: b */
    private boolean f10470b;

    /* renamed from: c */
    private long f10471c;

    /* renamed from: d */
    private long f10472d;

    /* renamed from: e */
    private C2090j1 f10473e = C2090j1.f9064a;

    public C2483i0(AbstractC2476h abstractC2476h) {
        this.f10469a = abstractC2476h;
    }

    /* renamed from: a */
    public void m18524a(long j) {
        this.f10471c = j;
        if (this.f10470b) {
            this.f10472d = this.f10469a.mo18516c();
        }
    }

    /* renamed from: b */
    public void m18523b() {
        if (!this.f10470b) {
            this.f10472d = this.f10469a.mo18516c();
            this.f10470b = true;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2511w
    /* renamed from: c */
    public C2090j1 mo18297c() {
        return this.f10473e;
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2511w
    /* renamed from: d */
    public void mo18296d(C2090j1 c2090j1) {
        if (this.f10470b) {
            m18524a(mo18295j());
        }
        this.f10473e = c2090j1;
    }

    /* renamed from: e */
    public void m18522e() {
        if (this.f10470b) {
            m18524a(mo18295j());
            this.f10470b = false;
        }
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2511w
    /* renamed from: j */
    public long mo18295j() {
        long j = this.f10471c;
        if (this.f10470b) {
            long mo18516c = this.f10469a.mo18516c() - this.f10472d;
            C2090j1 c2090j1 = this.f10473e;
            return j + (c2090j1.f9065b == 1.0f ? C1880i0.m20606c(mo18516c) : c2090j1.m19887a(mo18516c));
        }
        return j;
    }
}
