package kotlin.reflect.jvm.internal.impl.types;

import java.util.Comparator;

public final class IntersectionTypeConstructor$makeDebugNameForIntersectionType$$inlined$sortedBy$1<T> implements Comparator<T> {
    public final int compare(T t, T t2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((KotlinType) t).toString(), ((KotlinType) t2).toString());
    }
}
