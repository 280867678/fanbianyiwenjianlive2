package p063c.p118i.p182b.p184b;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.AbstractC2625e;
import p063c.p118i.p182b.p183a.C2626f;
import p063c.p118i.p182b.p183a.C2627g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.g */
/* loaded from: classes.dex */
public final class C2679g<F, T> extends AbstractC2684i0<F> implements Serializable {

    /* renamed from: a */
    final AbstractC2625e<F, ? extends T> f12046a;

    /* renamed from: b */
    final AbstractC2684i0<T> f12047b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2679g(AbstractC2625e<F, ? extends T> abstractC2625e, AbstractC2684i0<T> abstractC2684i0) {
        this.f12046a = (AbstractC2625e) C2627g.m13062i(abstractC2625e);
        this.f12047b = (AbstractC2684i0) C2627g.m13062i(abstractC2684i0);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2684i0, java.util.Comparator
    public int compare(F f, F f2) {
        return this.f12047b.compare(this.f12046a.apply(f), this.f12046a.apply(f2));
    }

    @Override // java.util.Comparator
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2679g)) {
            return false;
        }
        C2679g c2679g = (C2679g) obj;
        return this.f12046a.equals(c2679g.f12046a) && this.f12047b.equals(c2679g.f12047b);
    }

    public int hashCode() {
        return C2626f.m13053b(this.f12046a, this.f12047b);
    }

    public String toString() {
        return this.f12047b + ".onResultOf(" + this.f12046a + ")";
    }
}
