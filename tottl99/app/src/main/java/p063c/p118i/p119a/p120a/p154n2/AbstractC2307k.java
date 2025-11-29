package p063c.p118i.p119a.p120a.p154n2;

import java.util.List;
import p063c.p118i.p119a.p120a.p124e2.AbstractC1751h;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.n2.k */
/* loaded from: classes.dex */
public abstract class AbstractC2307k extends AbstractC1751h implements AbstractC2301f {

    /* renamed from: d */
    private AbstractC2301f f9843d;

    /* renamed from: e */
    private long f9844e;

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: a */
    public int mo8593a(long j) {
        return ((AbstractC2301f) C2427f.m11766e(this.f9843d)).mo8593a(j - this.f9844e);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: b */
    public long mo8594b(int i) {
        return ((AbstractC2301f) C2427f.m11766e(this.f9843d)).mo8594b(i) + this.f9844e;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: c */
    public List<C2296c> mo8595c(long j) {
        return ((AbstractC2301f) C2427f.m11766e(this.f9843d)).mo8595c(j - this.f9844e);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2301f
    /* renamed from: d */
    public int mo8596d() {
        return ((AbstractC2301f) C2427f.m11766e(this.f9843d)).mo8596d();
    }

    @Override // p063c.p118i.p119a.p120a.p124e2.AbstractC1741a
    /* renamed from: f */
    public void mo7377f() {
        super.mo7377f();
        this.f9843d = null;
    }

    /* renamed from: o */
    public void mo8599o(long j, AbstractC2301f abstractC2301f, long j2) {
        this.f7736b = j;
        this.f9843d = abstractC2301f;
        if (j2 != Long.MAX_VALUE) {
            j = j2;
        }
        this.f9844e = j;
    }
}
