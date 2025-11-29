package tencent.p092c9;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Comparator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: tencent.c9.k0 */
/* loaded from: classes.dex */
public abstract class Ordering<T> implements Comparator<T> {
    /* renamed from: a */
    public static <T> Ordering<T> m9451a(Comparator<T> comparator) {
        return comparator instanceof Ordering ? (Ordering) comparator : new ComparatorOrdering(comparator);
    }

    /* renamed from: b */
    public <S extends T> Ordering<S> mo9431b() {
        return new ReverseOrdering(this);
    }

    @Override // java.util.Comparator
    @CanIgnoreReturnValue
    public abstract int compare(@NullableDecl T t, @NullableDecl T t2);
}
