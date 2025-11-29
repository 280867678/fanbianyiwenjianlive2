package p063c.p118i.p119a.p120a.p154n2;

import java.util.List;
import p063c.p118i.p119a.p120a.p124e2.AbstractC1769h;
import p063c.p118i.p119a.p120a.p165p2.C2445f;

/* renamed from: c.i.a.a.n2.k */
/* loaded from: classes.dex */
public abstract class AbstractC2325k extends AbstractC1769h implements AbstractC2319f {

    /* renamed from: d */
    private AbstractC2319f f9849d;

    /* renamed from: e */
    private long f9850e;

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: a */
    public int mo17789a(long j) {
        return ((AbstractC2319f) C2445f.m17560e(this.f9849d)).mo17789a(j - this.f9850e);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: b */
    public long mo17788b(int i) {
        return ((AbstractC2319f) C2445f.m17560e(this.f9849d)).mo17788b(i) + this.f9850e;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: c */
    public List<C2314c> mo17787c(long j) {
        return ((AbstractC2319f) C2445f.m17560e(this.f9849d)).mo17787c(j - this.f9850e);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2319f
    /* renamed from: d */
    public int mo17786d() {
        return ((AbstractC2319f) C2445f.m17560e(this.f9849d)).mo17786d();
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1759a
    /* renamed from: f */
    public void mo18113f() {
        super.mo18113f();
        this.f9849d = null;
    }

    /* renamed from: o */
    public void m18112o(long j, AbstractC2319f abstractC2319f, long j2) {
        this.f7742b = j;
        this.f9849d = abstractC2319f;
        if (j2 != Long.MAX_VALUE) {
            j = j2;
        }
        this.f9850e = j;
    }
}
