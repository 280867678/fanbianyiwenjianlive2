package p063c.p118i.p182b.p184b;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.AbstractC2643e;
import p063c.p118i.p182b.p183a.C2644f;
import p063c.p118i.p182b.p183a.C2645g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.g */
/* loaded from: classes.dex */
public final class C2697g<F, T> extends AbstractC2702i0<F> implements Serializable {

    /* renamed from: a */
    final AbstractC2643e<F, ? extends T> f12052a;

    /* renamed from: b */
    final AbstractC2702i0<T> f12053b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2697g(AbstractC2643e<F, ? extends T> abstractC2643e, AbstractC2702i0<T> abstractC2702i0) {
        this.f12052a = (AbstractC2643e) C2645g.m16386i(abstractC2643e);
        this.f12053b = (AbstractC2702i0) C2645g.m16386i(abstractC2702i0);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2702i0, java.util.Comparator
    public int compare(F f, F f2) {
        return this.f12053b.compare(this.f12052a.apply(f), this.f12052a.apply(f2));
    }

    @Override // java.util.Comparator
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2697g)) {
            return false;
        }
        C2697g c2697g = (C2697g) obj;
        return this.f12052a.equals(c2697g.f12052a) && this.f12053b.equals(c2697g.f12053b);
    }

    public int hashCode() {
        return C2644f.m16395b(this.f12052a, this.f12053b);
    }

    public String toString() {
        return this.f12053b + ".onResultOf(" + this.f12052a + ")";
    }
}
