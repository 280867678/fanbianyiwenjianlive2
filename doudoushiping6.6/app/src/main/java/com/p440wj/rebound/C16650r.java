package com.p440wj.rebound;

/* renamed from: com.wj.rebound.r */
/* loaded from: classes5.dex */
public class C16650r extends AbstractC16646n {

    /* renamed from: b */
    private boolean f52340b;

    /* renamed from: c */
    private long f52341c;

    @Override // com.p440wj.rebound.AbstractC16646n
    /* renamed from: b */
    public void mo22061b() {
        this.f52340b = true;
        this.f52341c = 0L;
    }

    /* renamed from: a */
    public boolean m22064a(long j) {
        if (this.f52339a == null || !this.f52340b) {
            return false;
        }
        long j2 = this.f52341c + j;
        this.f52339a.m22149b(j2);
        this.f52341c = j2;
        return this.f52339a.m22155a();
    }

    @Override // com.p440wj.rebound.AbstractC16646n
    /* renamed from: c */
    public void mo22060c() {
        this.f52340b = false;
    }
}
