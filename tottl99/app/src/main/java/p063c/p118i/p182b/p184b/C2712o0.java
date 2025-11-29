package p063c.p118i.p182b.p184b;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2627g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.o0 */
/* loaded from: classes.dex */
public final class C2712o0<T> extends AbstractC2684i0<T> implements Serializable {

    /* renamed from: a */
    final AbstractC2684i0<? super T> f12107a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2712o0(AbstractC2684i0<? super T> abstractC2684i0) {
        this.f12107a = (AbstractC2684i0) C2627g.m13062i(abstractC2684i0);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2684i0, java.util.Comparator
    public int compare(T t, T t2) {
        return this.f12107a.compare(t2, t);
    }

    @Override // java.util.Comparator
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2712o0)) {
            return false;
        }
        return this.f12107a.equals(((C2712o0) obj).f12107a);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2684i0
    /* renamed from: f */
    public <S extends T> AbstractC2684i0<S> mo9629f() {
        return (AbstractC2684i0<? super T>) this.f12107a;
    }

    public int hashCode() {
        return -this.f12107a.hashCode();
    }

    public String toString() {
        return this.f12107a + ".reverse()";
    }
}
