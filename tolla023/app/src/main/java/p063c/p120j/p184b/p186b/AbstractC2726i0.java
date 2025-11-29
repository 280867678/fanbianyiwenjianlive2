package p063c.p120j.p184b.p186b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Comparator;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p120j.p184b.p185a.AbstractC2667e;

/* renamed from: c.j.b.b.i0 */
/* loaded from: classes.dex */
public abstract class AbstractC2726i0<T> implements Comparator<T> {
    /* renamed from: a */
    public static <T> AbstractC2726i0<T> m17287a(Comparator<T> comparator) {
        return comparator instanceof AbstractC2726i0 ? (AbstractC2726i0) comparator : new C2737k(comparator);
    }

    /* renamed from: c */
    public static <C extends Comparable> AbstractC2726i0<C> m17285c() {
        return C2722g0.f12082a;
    }

    /* renamed from: b */
    public <E extends T> AbstractC2758q<E> m17286b(Iterable<E> iterable) {
        return AbstractC2758q.m17202t(this, iterable);
    }

    @Override // java.util.Comparator
    @CanIgnoreReturnValue
    public abstract int compare(@NullableDecl T t, @NullableDecl T t2);

    /* renamed from: d */
    public <T2 extends T> AbstractC2726i0<Map.Entry<T2, ?>> m17284d() {
        return (AbstractC2726i0<Map.Entry<T2, ?>>) m17283e(C2679a0.m17369d());
    }

    /* renamed from: e */
    public <F> AbstractC2726i0<F> m17283e(AbstractC2667e<F, ? extends T> abstractC2667e) {
        return new C2721g(abstractC2667e, this);
    }

    /* renamed from: f */
    public <S extends T> AbstractC2726i0<S> mo17221f() {
        return new C2754o0(this);
    }
}
