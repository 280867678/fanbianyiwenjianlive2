package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Comparator;
import java.util.SortedSet;

@GwtCompatible
/* loaded from: classes2.dex */
public final class SortedIterables {
    /* renamed from: a */
    public static boolean m17724a(Comparator<?> comparator, Iterable<?> iterable) {
        Comparator comparator2;
        Preconditions.m19035a(comparator);
        Preconditions.m19035a(iterable);
        if (iterable instanceof SortedSet) {
            comparator2 = m17723a((SortedSet) iterable);
        } else if (!(iterable instanceof SortedIterable)) {
            return false;
        } else {
            comparator2 = ((SortedIterable) iterable).comparator();
        }
        return comparator.equals(comparator2);
    }

    /* renamed from: a */
    public static <E> Comparator<? super E> m17723a(SortedSet<E> sortedSet) {
        Comparator<? super E> comparator = sortedSet.comparator();
        return comparator == null ? Ordering.m17845b() : comparator;
    }
}
