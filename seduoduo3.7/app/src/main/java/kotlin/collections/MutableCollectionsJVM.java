package kotlin.collections;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.collections.CollectionsKt__MutableCollectionsJVMKt */
/* loaded from: classes.dex */
public class MutableCollectionsJVM extends CollectionsKt__IteratorsKt {
    /* renamed from: a */
    public static final <T> void m4201a(@NotNull List<T> sortWith, @NotNull Comparator<? super T> comparator) {
        Intrinsics.m3923c(sortWith, "$this$sortWith");
        Intrinsics.m3923c(comparator, "comparator");
        if (sortWith.size() > 1) {
            Collections.sort(sortWith, comparator);
        }
    }

    /* renamed from: c */
    public static final <T extends Comparable<? super T>> void m4200c(@NotNull List<T> sort) {
        Intrinsics.m3923c(sort, "$this$sort");
        if (sort.size() > 1) {
            Collections.sort(sort);
        }
    }
}
