package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.collect.Maps;
import java.util.Comparator;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

@GwtCompatible
/* loaded from: classes2.dex */
public class StandardRowSortedTable<R, C, V> extends StandardTable<R, C, V> implements RowSortedTable<R, C, V> {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class RowSortedMap extends StandardTable<R, C, V>.RowMap implements SortedMap<R, Map<C, V>> {
        public RowSortedMap() {
            super();
        }

        @Override // java.util.SortedMap
        public Comparator<? super R> comparator() {
            return StandardRowSortedTable.this.m17709j().comparator();
        }

        @Override // java.util.SortedMap
        public R firstKey() {
            return (R) StandardRowSortedTable.this.m17709j().firstKey();
        }

        @Override // java.util.SortedMap
        public SortedMap<R, Map<C, V>> headMap(R r) {
            Preconditions.m19035a(r);
            return new StandardRowSortedTable(StandardRowSortedTable.this.m17709j().headMap(r), StandardRowSortedTable.this.f25553d).mo17641p();
        }

        @Override // java.util.SortedMap
        public R lastKey() {
            return (R) StandardRowSortedTable.this.m17709j().lastKey();
        }

        @Override // java.util.SortedMap
        public SortedMap<R, Map<C, V>> subMap(R r, R r2) {
            Preconditions.m19035a(r);
            Preconditions.m19035a(r2);
            return new StandardRowSortedTable(StandardRowSortedTable.this.m17709j().subMap(r, r2), StandardRowSortedTable.this.f25553d).mo17641p();
        }

        @Override // java.util.SortedMap
        public SortedMap<R, Map<C, V>> tailMap(R r) {
            Preconditions.m19035a(r);
            return new StandardRowSortedTable(StandardRowSortedTable.this.m17709j().tailMap(r), StandardRowSortedTable.this.f25553d).mo17641p();
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: b */
        public SortedSet<R> mo17691b() {
            return new Maps.SortedKeySet(this);
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public SortedSet<R> keySet() {
            return (SortedSet) super.keySet();
        }
    }

    public StandardRowSortedTable(SortedMap<R, Map<C, V>> sortedMap, Supplier<? extends Map<C, V>> supplier) {
        super(sortedMap, supplier);
    }

    /* renamed from: j */
    public final SortedMap<R, Map<C, V>> m17709j() {
        return (SortedMap) this.f25552c;
    }

    @Override // com.google.common.collect.StandardTable
    /* renamed from: i */
    public SortedMap<R, Map<C, V>> mo17693i() {
        return new RowSortedMap();
    }

    @Override // com.google.common.collect.StandardTable, com.google.common.collect.Table
    /* renamed from: p */
    public SortedMap<R, Map<C, V>> mo17641p() {
        return (SortedMap) super.mo17641p();
    }
}
