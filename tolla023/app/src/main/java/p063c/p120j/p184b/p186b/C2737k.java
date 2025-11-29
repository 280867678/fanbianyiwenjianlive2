package p063c.p120j.p184b.p186b;

import java.io.Serializable;
import java.util.Comparator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p120j.p184b.p185a.C2669g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.b.b.k */
/* loaded from: classes.dex */
public final class C2737k<T> extends AbstractC2726i0<T> implements Serializable {

    /* renamed from: a */
    final Comparator<T> f12107a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2737k(Comparator<T> comparator) {
        this.f12107a = (Comparator) C2669g.m17393i(comparator);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2726i0, java.util.Comparator
    public int compare(T t, T t2) {
        return this.f12107a.compare(t, t2);
    }

    @Override // java.util.Comparator
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2737k)) {
            return false;
        }
        return this.f12107a.equals(((C2737k) obj).f12107a);
    }

    public int hashCode() {
        return this.f12107a.hashCode();
    }

    public String toString() {
        return this.f12107a.toString();
    }
}
