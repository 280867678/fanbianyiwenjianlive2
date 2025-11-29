package com.google.common.collect;

import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* loaded from: classes6.dex */
public interface RowSortedTable<R, C, V> extends Table<R, C, V> {
    @Override // com.google.common.collect.Table
    /* renamed from: rowKeySet */
    SortedSet<R> mo1130rowKeySet();

    @Override // com.google.common.collect.Table
    /* renamed from: rowMap */
    SortedMap<R, Map<C, V>> mo1131rowMap();
}
