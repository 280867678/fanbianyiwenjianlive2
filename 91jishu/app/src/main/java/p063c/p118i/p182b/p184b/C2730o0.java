package p063c.p118i.p182b.p184b;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2645g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.b.b.o0 */
/* loaded from: classes.dex */
public final class C2730o0<T> extends AbstractC2702i0<T> implements Serializable {

    /* renamed from: a */
    final AbstractC2702i0<? super T> f12113a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2730o0(AbstractC2702i0<? super T> abstractC2702i0) {
        this.f12113a = (AbstractC2702i0) C2645g.m16386i(abstractC2702i0);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2702i0, java.util.Comparator
    public int compare(T t, T t2) {
        return this.f12113a.compare(t2, t);
    }

    @Override // java.util.Comparator
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2730o0)) {
            return false;
        }
        return this.f12113a.equals(((C2730o0) obj).f12113a);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2702i0
    /* renamed from: f */
    public <S extends T> AbstractC2702i0<S> mo16214f() {
        return (AbstractC2702i0<? super T>) this.f12113a;
    }

    public int hashCode() {
        return -this.f12113a.hashCode();
    }

    public String toString() {
        return this.f12113a + ".reverse()";
    }
}
