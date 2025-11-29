package com.google.common.collect;

import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes6.dex */
public interface MapDifference<K, V> {

    /* loaded from: classes6.dex */
    public interface ValueDifference<V> {
        boolean equals(@NullableDecl Object obj);

        int hashCode();

        V leftValue();

        V rightValue();
    }

    boolean areEqual();

    /* renamed from: entriesDiffering */
    Map<K, ValueDifference<V>> mo958entriesDiffering();

    /* renamed from: entriesInCommon */
    Map<K, V> mo959entriesInCommon();

    /* renamed from: entriesOnlyOnLeft */
    Map<K, V> mo960entriesOnlyOnLeft();

    /* renamed from: entriesOnlyOnRight */
    Map<K, V> mo961entriesOnlyOnRight();

    boolean equals(@NullableDecl Object obj);

    int hashCode();
}
