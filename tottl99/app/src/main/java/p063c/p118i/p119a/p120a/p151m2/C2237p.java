package p063c.p118i.p119a.p120a.p151m2;

/* renamed from: c.i.a.a.m2.p */
/* loaded from: classes.dex */
public class C2237p implements AbstractC2235o0 {

    /* renamed from: a */
    protected final AbstractC2235o0[] f9603a;

    public C2237p(AbstractC2235o0[] abstractC2235o0Arr) {
        this.f9603a = abstractC2235o0Arr;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: b */
    public final long mo8279b() {
        long j = Long.MAX_VALUE;
        for (AbstractC2235o0 abstractC2235o0 : this.f9603a) {
            long mo8279b = abstractC2235o0.mo8279b();
            if (mo8279b != Long.MIN_VALUE) {
                j = Math.min(j, mo8279b);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: c */
    public boolean mo8280c(long j) {
        AbstractC2235o0[] abstractC2235o0Arr;
        boolean z;
        boolean z2 = false;
        do {
            long mo8279b = mo8279b();
            if (mo8279b == Long.MIN_VALUE) {
                break;
            }
            z = false;
            for (AbstractC2235o0 abstractC2235o0 : this.f9603a) {
                long mo8279b2 = abstractC2235o0.mo8279b();
                boolean z3 = mo8279b2 != Long.MIN_VALUE && mo8279b2 <= j;
                if (mo8279b2 == mo8279b || z3) {
                    z |= abstractC2235o0.mo8280c(j);
                }
            }
            z2 |= z;
        } while (z);
        return z2;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: d */
    public boolean mo8281d() {
        for (AbstractC2235o0 abstractC2235o0 : this.f9603a) {
            if (abstractC2235o0.mo8281d()) {
                return true;
            }
        }
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: g */
    public final long mo8283g() {
        long j = Long.MAX_VALUE;
        for (AbstractC2235o0 abstractC2235o0 : this.f9603a) {
            long mo8283g = abstractC2235o0.mo8283g();
            if (mo8283g != Long.MIN_VALUE) {
                j = Math.min(j, mo8283g);
            }
        }
        if (j == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2235o0
    /* renamed from: h */
    public final void mo8284h(long j) {
        for (AbstractC2235o0 abstractC2235o0 : this.f9603a) {
            abstractC2235o0.mo8284h(j);
        }
    }
}
