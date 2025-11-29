package p063c.p118i.p182b.p184b;

import java.io.Serializable;
import java.util.Comparator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2627g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.k */
/* loaded from: classes.dex */
public final class C2695k<T> extends AbstractC2684i0<T> implements Serializable {

    /* renamed from: a */
    final Comparator<T> f12073a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2695k(Comparator<T> comparator) {
        this.f12073a = (Comparator) C2627g.m13062i(comparator);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2684i0, java.util.Comparator
    public int compare(T t, T t2) {
        return this.f12073a.compare(t, t2);
    }

    @Override // java.util.Comparator
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2695k)) {
            return false;
        }
        return this.f12073a.equals(((C2695k) obj).f12073a);
    }

    public int hashCode() {
        return this.f12073a.hashCode();
    }

    public String toString() {
        return this.f12073a.toString();
    }
}
