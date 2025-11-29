package com.google.common.collect;

import com.google.common.collect.MapDifference;
import java.util.SortedMap;

/* loaded from: classes6.dex */
public interface SortedMapDifference<K, V> extends MapDifference<K, V> {
    @Override // com.google.common.collect.MapDifference
    /* renamed from: entriesDiffering */
    SortedMap<K, MapDifference.ValueDifference<V>> mo958entriesDiffering();

    @Override // com.google.common.collect.MapDifference
    /* renamed from: entriesInCommon */
    SortedMap<K, V> mo959entriesInCommon();

    @Override // com.google.common.collect.MapDifference
    /* renamed from: entriesOnlyOnLeft */
    SortedMap<K, V> mo960entriesOnlyOnLeft();

    @Override // com.google.common.collect.MapDifference
    /* renamed from: entriesOnlyOnRight */
    SortedMap<K, V> mo961entriesOnlyOnRight();
}
