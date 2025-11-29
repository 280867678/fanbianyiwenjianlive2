package p063c.p120j.p184b.p186b;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p120j.p184b.p185a.AbstractC2667e;
import p063c.p120j.p184b.p185a.C2668f;
import p063c.p120j.p184b.p185a.C2669g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.b.b.g */
/* loaded from: classes.dex */
public final class C2721g<F, T> extends AbstractC2726i0<F> implements Serializable {

    /* renamed from: a */
    final AbstractC2667e<F, ? extends T> f12080a;

    /* renamed from: b */
    final AbstractC2726i0<T> f12081b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2721g(AbstractC2667e<F, ? extends T> abstractC2667e, AbstractC2726i0<T> abstractC2726i0) {
        this.f12080a = (AbstractC2667e) C2669g.m17393i(abstractC2667e);
        this.f12081b = (AbstractC2726i0) C2669g.m17393i(abstractC2726i0);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2726i0, java.util.Comparator
    public int compare(F f, F f2) {
        return this.f12081b.compare(this.f12080a.apply(f), this.f12080a.apply(f2));
    }

    @Override // java.util.Comparator
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2721g)) {
            return false;
        }
        C2721g c2721g = (C2721g) obj;
        return this.f12080a.equals(c2721g.f12080a) && this.f12081b.equals(c2721g.f12081b);
    }

    public int hashCode() {
        return C2668f.m17402b(this.f12080a, this.f12081b);
    }

    public String toString() {
        return this.f12081b + ".onResultOf(" + this.f12080a + ")";
    }
}
