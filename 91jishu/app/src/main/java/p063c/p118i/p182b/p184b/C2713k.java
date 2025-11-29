package p063c.p118i.p182b.p184b;

import java.io.Serializable;
import java.util.Comparator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2645g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.k */
/* loaded from: classes.dex */
public final class C2713k<T> extends AbstractC2702i0<T> implements Serializable {

    /* renamed from: a */
    final Comparator<T> f12079a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2713k(Comparator<T> comparator) {
        this.f12079a = (Comparator) C2645g.m16386i(comparator);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2702i0, java.util.Comparator
    public int compare(T t, T t2) {
        return this.f12079a.compare(t, t2);
    }

    @Override // java.util.Comparator
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2713k)) {
            return false;
        }
        return this.f12079a.equals(((C2713k) obj).f12079a);
    }

    public int hashCode() {
        return this.f12079a.hashCode();
    }

    public String toString() {
        return this.f12079a.toString();
    }
}
