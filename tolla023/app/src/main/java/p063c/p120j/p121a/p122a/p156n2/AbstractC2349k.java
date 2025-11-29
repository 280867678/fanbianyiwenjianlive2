package p063c.p120j.p121a.p122a.p156n2;

import java.util.List;
import p063c.p120j.p121a.p122a.p126e2.AbstractC1793h;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.n2.k */
/* loaded from: classes.dex */
public abstract class AbstractC2349k extends AbstractC1793h implements AbstractC2343f {

    /* renamed from: d */
    private AbstractC2343f f9877d;

    /* renamed from: e */
    private long f9878e;

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: a */
    public int mo18796a(long j) {
        return ((AbstractC2343f) C2469f.m18567e(this.f9877d)).mo18796a(j - this.f9878e);
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: b */
    public long mo18795b(int i) {
        return ((AbstractC2343f) C2469f.m18567e(this.f9877d)).mo18795b(i) + this.f9878e;
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: c */
    public List<C2338c> mo18794c(long j) {
        return ((AbstractC2343f) C2469f.m18567e(this.f9877d)).mo18794c(j - this.f9878e);
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: d */
    public int mo18793d() {
        return ((AbstractC2343f) C2469f.m18567e(this.f9877d)).mo18793d();
    }

    @Override // p063c.p120j.p121a.p122a.p126e2.AbstractC1783a
    /* renamed from: f */
    public void mo19120f() {
        super.mo19120f();
        this.f9877d = null;
    }

    /* renamed from: o */
    public void m19119o(long j, AbstractC2343f abstractC2343f, long j2) {
        this.f7770b = j;
        this.f9877d = abstractC2343f;
        if (j2 != Long.MAX_VALUE) {
            j = j2;
        }
        this.f9878e = j;
    }
}
