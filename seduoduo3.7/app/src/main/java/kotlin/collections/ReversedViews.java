package kotlin.collections;

import java.util.List;
import kotlin.ranges.IntRange;

/* renamed from: kotlin.collections.CollectionsKt__ReversedViewsKt */
/* loaded from: classes.dex */
public class ReversedViews extends MutableCollections {
    /* renamed from: c */
    public static final int m4196c(List<?> list, int i) {
        int a = CollectionsKt__CollectionsKt.m4211a((List) list);
        if (i >= 0 && a >= i) {
            return CollectionsKt__CollectionsKt.m4211a((List) list) - i;
        }
        throw new IndexOutOfBoundsException("Element index " + i + " must be in range [" + new IntRange(0, CollectionsKt__CollectionsKt.m4211a((List) list)) + "].");
    }

    /* renamed from: d */
    public static final int m4195d(List<?> list, int i) {
        int size = list.size();
        if (i >= 0 && size >= i) {
            return list.size() - i;
        }
        throw new IndexOutOfBoundsException("Position index " + i + " must be in range [" + new IntRange(0, list.size()) + "].");
    }
}
