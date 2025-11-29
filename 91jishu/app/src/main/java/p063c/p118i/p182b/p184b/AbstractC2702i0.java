package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Comparator;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.AbstractC2643e;

/* renamed from: c.i.b.b.i0 */
/* loaded from: classes.dex */
public abstract class AbstractC2702i0<T> implements Comparator<T> {
    /* renamed from: a */
    public static <T> AbstractC2702i0<T> m16280a(Comparator<T> comparator) {
        return comparator instanceof AbstractC2702i0 ? (AbstractC2702i0) comparator : new C2713k(comparator);
    }

    /* renamed from: c */
    public static <C extends Comparable> AbstractC2702i0<C> m16278c() {
        return C2698g0.f12054a;
    }

    /* renamed from: b */
    public <E extends T> AbstractC2734q<E> m16279b(Iterable<E> iterable) {
        return AbstractC2734q.m16195t(this, iterable);
    }

    @Override // java.util.Comparator
    @CanIgnoreReturnValue
    public abstract int compare(@NullableDecl T t, @NullableDecl T t2);

    /* renamed from: d */
    public <T2 extends T> AbstractC2702i0<Map.Entry<T2, ?>> m16277d() {
        return (AbstractC2702i0<Map.Entry<T2, ?>>) m16276e(C2655a0.m16362d());
    }

    /* renamed from: e */
    public <F> AbstractC2702i0<F> m16276e(AbstractC2643e<F, ? extends T> abstractC2643e) {
        return new C2697g(abstractC2643e, this);
    }

    /* renamed from: f */
    public <S extends T> AbstractC2702i0<S> mo16214f() {
        return new C2730o0(this);
    }
}
