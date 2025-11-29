package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Comparator;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.AbstractC2625e;

/* renamed from: c.i.b.b.i0 */
/* loaded from: classes.dex */
public abstract class AbstractC2684i0<T> implements Comparator<T> {
    /* renamed from: a */
    public static <T> AbstractC2684i0<T> m13198a(Comparator<T> comparator) {
        return comparator instanceof AbstractC2684i0 ? (AbstractC2684i0) comparator : new C2695k(comparator);
    }

    /* renamed from: c */
    public static <C extends Comparable> AbstractC2684i0<C> m13199c() {
        return C2680g0.f12048a;
    }

    /* renamed from: b */
    public <E extends T> AbstractC2716q<E> mo9632b(Iterable<E> iterable) {
        return AbstractC2716q.m13332t(this, iterable);
    }

    @Override // java.util.Comparator
    @CanIgnoreReturnValue
    public abstract int compare(@NullableDecl T t, @NullableDecl T t2);

    /* renamed from: d */
    public <T2 extends T> AbstractC2684i0<Map.Entry<T2, ?>> mo9633d() {
        return (AbstractC2684i0<Map.Entry<T2, ?>>) mo9634e(C2637a0.m13090d());
    }

    /* renamed from: e */
    public <F> AbstractC2684i0<F> mo9634e(AbstractC2625e<F, ? extends T> abstractC2625e) {
        return new C2679g(abstractC2625e, this);
    }

    /* renamed from: f */
    public <S extends T> AbstractC2684i0<S> mo9629f() {
        return new C2712o0(this);
    }
}
