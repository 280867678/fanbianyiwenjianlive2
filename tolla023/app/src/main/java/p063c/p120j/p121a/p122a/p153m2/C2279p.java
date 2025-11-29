package p063c.p120j.p121a.p122a.p153m2;

/* renamed from: c.j.a.a.m2.p */
/* loaded from: classes.dex */
public class C2279p implements AbstractC2277o0 {

    /* renamed from: a */
    protected final AbstractC2277o0[] f9637a;

    public C2279p(AbstractC2277o0[] abstractC2277o0Arr) {
        this.f9637a = abstractC2277o0Arr;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: b */
    public final long mo12634b() {
        long j = Long.MAX_VALUE;
        for (AbstractC2277o0 abstractC2277o0 : this.f9637a) {
            long mo12634b = abstractC2277o0.mo12634b();
            if (mo12634b != Long.MIN_VALUE) {
                j = Math.min(j, mo12634b);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: c */
    public boolean mo12633c(long j) {
        AbstractC2277o0[] abstractC2277o0Arr;
        boolean z;
        boolean z2 = false;
        do {
            long mo12634b = mo12634b();
            if (mo12634b == Long.MIN_VALUE) {
                break;
            }
            z = false;
            for (AbstractC2277o0 abstractC2277o0 : this.f9637a) {
                long mo12634b2 = abstractC2277o0.mo12634b();
                boolean z3 = mo12634b2 != Long.MIN_VALUE && mo12634b2 <= j;
                if (mo12634b2 == mo12634b || z3) {
                    z |= abstractC2277o0.mo12633c(j);
                }
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: d */
    public boolean mo12632d() {
        for (AbstractC2277o0 abstractC2277o0 : this.f9637a) {
            if (abstractC2277o0.mo12632d()) {
                return true;
            }
        }
        return false;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: g */
    public final long mo12629g() {
        long j = Long.MAX_VALUE;
        for (AbstractC2277o0 abstractC2277o0 : this.f9637a) {
            long mo12629g = abstractC2277o0.mo12629g();
            if (mo12629g != Long.MIN_VALUE) {
                j = Math.min(j, mo12629g);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // p063c.p120j.p121a.p122a.p153m2.AbstractC2277o0
    /* renamed from: h */
    public final void mo12628h(long j) {
        for (AbstractC2277o0 abstractC2277o0 : this.f9637a) {
            abstractC2277o0.mo12628h(j);
        }
    }
}
