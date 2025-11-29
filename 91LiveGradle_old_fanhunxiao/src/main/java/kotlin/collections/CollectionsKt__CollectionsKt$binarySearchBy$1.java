package kotlin.collections;

import kotlin.comparisons.Comparisons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: Collections.kt */
public final class CollectionsKt__CollectionsKt$binarySearchBy$1 extends Lambda implements Function1<T, Integer> {
    final /* synthetic */ Comparable $key;
    final /* synthetic */ Function1 $selector;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CollectionsKt__CollectionsKt$binarySearchBy$1(Function1 function1, Comparable comparable) {
        super(1);
        this.$selector = function1;
        this.$key = comparable;
    }

    /* Return type fixed from 'int' to match base method */
    @Override // kotlin.jvm.functions.Function1
    public final Integer invoke(T t) {
        return Comparisons.compareValues((Comparable) this.$selector.invoke(t), this.$key);
    }
}
