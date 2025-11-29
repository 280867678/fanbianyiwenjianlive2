package p063c.p118i.p119a.p120a.p151m2;

/* renamed from: c.i.a.a.m2.p */
/* loaded from: classes.dex */
public class C2255p implements AbstractC2253o0 {

    /* renamed from: a */
    protected final AbstractC2253o0[] f9609a;

    public C2255p(AbstractC2253o0[] abstractC2253o0Arr) {
        this.f9609a = abstractC2253o0Arr;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: b */
    public final long mo11724b() {
        long j = Long.MAX_VALUE;
        for (AbstractC2253o0 abstractC2253o0 : this.f9609a) {
            long mo11724b = abstractC2253o0.mo11724b();
            if (mo11724b != Long.MIN_VALUE) {
                j = Math.min(j, mo11724b);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: c */
    public boolean mo11723c(long j) {
        AbstractC2253o0[] abstractC2253o0Arr;
        boolean z;
        boolean z2 = false;
        do {
            long mo11724b = mo11724b();
            if (mo11724b == Long.MIN_VALUE) {
                break;
            }
            z = false;
            for (AbstractC2253o0 abstractC2253o0 : this.f9609a) {
                long mo11724b2 = abstractC2253o0.mo11724b();
                boolean z3 = mo11724b2 != Long.MIN_VALUE && mo11724b2 <= j;
                if (mo11724b2 == mo11724b || z3) {
                    z |= abstractC2253o0.mo11723c(j);
                }
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: d */
    public boolean mo11722d() {
        for (AbstractC2253o0 abstractC2253o0 : this.f9609a) {
            if (abstractC2253o0.mo11722d()) {
                return true;
            }
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: g */
    public final long mo11719g() {
        long j = Long.MAX_VALUE;
        for (AbstractC2253o0 abstractC2253o0 : this.f9609a) {
            long mo11719g = abstractC2253o0.mo11719g();
            if (mo11719g != Long.MIN_VALUE) {
                j = Math.min(j, mo11719g);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2253o0
    /* renamed from: h */
    public final void mo11718h(long j) {
        for (AbstractC2253o0 abstractC2253o0 : this.f9609a) {
            abstractC2253o0.mo11718h(j);
        }
    }
}
