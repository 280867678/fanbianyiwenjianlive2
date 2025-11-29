package tencent.p092c9;

import java.io.Serializable;
import java.util.Objects;

/* renamed from: tencent.c9.o0 */
/* loaded from: classes.dex */
public final class ReverseNaturalOrdering extends Ordering<Comparable> implements Serializable {

    /* renamed from: a */
    public static final ReverseNaturalOrdering f6738a = new ReverseNaturalOrdering();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f6738a;
    }

    @Override // tencent.p092c9.Ordering
    /* renamed from: b */
    public <S extends Comparable> Ordering<S> mo9431b() {
        return NaturalOrdering.f6693a;
    }

    @Override // tencent.p092c9.Ordering, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        Objects.requireNonNull(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
