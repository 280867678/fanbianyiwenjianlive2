package p063c.p120j.p184b.p186b;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p120j.p184b.p185a.C2669g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.j.b.b.o0 */
/* loaded from: classes.dex */
public final class C2754o0<T> extends AbstractC2726i0<T> implements Serializable {

    /* renamed from: a */
    final AbstractC2726i0<? super T> f12141a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2754o0(AbstractC2726i0<? super T> abstractC2726i0) {
        this.f12141a = (AbstractC2726i0) C2669g.m17393i(abstractC2726i0);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2726i0, java.util.Comparator
    public int compare(T t, T t2) {
        return this.f12141a.compare(t2, t);
    }

    @Override // java.util.Comparator
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2754o0)) {
            return false;
        }
        return this.f12141a.equals(((C2754o0) obj).f12141a);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2726i0
    /* renamed from: f */
    public <S extends T> AbstractC2726i0<S> mo17221f() {
        return (AbstractC2726i0<? super T>) this.f12141a;
    }

    public int hashCode() {
        return -this.f12141a.hashCode();
    }

    public String toString() {
        return this.f12141a + ".reverse()";
    }
}
