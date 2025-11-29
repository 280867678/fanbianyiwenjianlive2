package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import com.google.common.collect.Table;
import com.google.common.collect.Tables;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

@Beta
/* loaded from: classes2.dex */
public final class ArrayTable<R, C, V> extends AbstractTable<R, C, V> implements Serializable {

    /* renamed from: c */
    public final ImmutableList<R> f24814c;

    /* renamed from: d */
    public final ImmutableList<C> f24815d;

    /* renamed from: e */
    public final ImmutableMap<R, Integer> f24816e;

    /* renamed from: f */
    public final ImmutableMap<C, Integer> f24817f;

    /* renamed from: g */
    public final V[][] f24818g;

    /* renamed from: h */
    public transient ArrayTable<R, C, V>.ColumnMap f24819h;

    /* renamed from: i */
    public transient ArrayTable<R, C, V>.RowMap f24820i;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static abstract class ArrayMap<K, V> extends Maps.IteratorBasedAbstractMap<K, V> {

        /* renamed from: a */
        public final ImmutableMap<K, Integer> f24824a;

        /* renamed from: a */
        public abstract V mo18693a(int i, V v);

        /* renamed from: a */
        public Map.Entry<K, V> m18697a(final int i) {
            Preconditions.m19038a(i, size());
            return new AbstractMapEntry<K, V>() { // from class: com.google.common.collect.ArrayTable.ArrayMap.1
                @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                public K getKey() {
                    return (K) ArrayMap.this.m18696b(i);
                }

                @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                public V getValue() {
                    return (V) ArrayMap.this.mo18689c(i);
                }

                @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                public V setValue(V v) {
                    return (V) ArrayMap.this.mo18693a(i, v);
                }
            };
        }

        /* renamed from: b */
        public K m18696b(int i) {
            return this.f24824a.keySet().mo17766e().get(i);
        }

        /* renamed from: b */
        public abstract String mo18690b();

        /* renamed from: c */
        public abstract V mo18689c(int i);

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap, java.util.AbstractMap, java.util.Map
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f24824a.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            Integer num = this.f24824a.get(obj);
            if (num == null) {
                return null;
            }
            return mo18689c(num.intValue());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f24824a.isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return this.f24824a.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V put(K k, V v) {
            Integer num = this.f24824a.get(k);
            if (num != null) {
                return mo18693a(num.intValue(), v);
            }
            throw new IllegalArgumentException(mo18690b() + " " + k + " not in " + this.f24824a.keySet());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f24824a.size();
        }

        public ArrayMap(ImmutableMap<K, Integer> immutableMap) {
            this.f24824a = immutableMap;
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* renamed from: a */
        public Iterator<Map.Entry<K, V>> mo17535a() {
            return new AbstractIndexedListIterator<Map.Entry<K, V>>(size()) { // from class: com.google.common.collect.ArrayTable.ArrayMap.2
                @Override // com.google.common.collect.AbstractIndexedListIterator
                /* renamed from: a */
                public Map.Entry<K, V> mo17732a(int i) {
                    return ArrayMap.this.m18697a(i);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class Column extends ArrayMap<R, V> {

        /* renamed from: b */
        public final int f24826b;

        public Column(int i) {
            super(ArrayTable.this.f24816e);
            this.f24826b = i;
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* renamed from: a */
        public V mo18693a(int i, V v) {
            return (V) ArrayTable.this.m18705a(i, this.f24826b, v);
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* renamed from: b */
        public String mo18690b() {
            return "Row";
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* renamed from: c */
        public V mo18689c(int i) {
            return (V) ArrayTable.this.m18706a(i, this.f24826b);
        }
    }

    /* loaded from: classes2.dex */
    private class ColumnMap extends ArrayMap<C, Map<R, V>> {
        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Object mo18693a(int i, Object obj) {
            return m18695a(i, (Map) ((Map) obj));
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* renamed from: b */
        public String mo18690b() {
            return "Column";
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return m18694a((ColumnMap) obj, (Map) ((Map) obj2));
        }

        public ColumnMap() {
            super(ArrayTable.this.f24817f);
        }

        /* renamed from: a */
        public Map<R, V> m18695a(int i, Map<R, V> map) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* renamed from: c */
        public Map<R, V> mo18689c(int i) {
            return new Column(i);
        }

        /* renamed from: a */
        public Map<R, V> m18694a(C c, Map<R, V> map) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class Row extends ArrayMap<C, V> {

        /* renamed from: b */
        public final int f24827b;

        public Row(int i) {
            super(ArrayTable.this.f24817f);
            this.f24827b = i;
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* renamed from: a */
        public V mo18693a(int i, V v) {
            return (V) ArrayTable.this.m18705a(this.f24827b, i, v);
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* renamed from: b */
        public String mo18690b() {
            return "Column";
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* renamed from: c */
        public V mo18689c(int i) {
            return (V) ArrayTable.this.m18706a(this.f24827b, i);
        }
    }

    /* loaded from: classes2.dex */
    private class RowMap extends ArrayMap<R, Map<C, V>> {
        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* renamed from: a */
        public /* bridge */ /* synthetic */ Object mo18693a(int i, Object obj) {
            return m18692a(i, (Map) ((Map) obj));
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* renamed from: b */
        public String mo18690b() {
            return "Row";
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return m18691a((RowMap) obj, (Map) ((Map) obj2));
        }

        public RowMap() {
            super(ArrayTable.this.f24816e);
        }

        /* renamed from: a */
        public Map<C, V> m18692a(int i, Map<C, V> map) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ArrayTable.ArrayMap
        /* renamed from: c */
        public Map<C, V> mo18689c(int i) {
            return new Row(i);
        }

        /* renamed from: a */
        public Map<C, V> m18691a(R r, Map<C, V> map) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public boolean containsValue(Object obj) {
        V[][] vArr;
        for (V[] vArr2 : this.f24818g) {
            for (V v : vArr2) {
                if (Objects.m19052a(obj, v)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.common.collect.AbstractTable
    /* renamed from: f */
    public Iterator<V> mo18316f() {
        return new AbstractIndexedListIterator<V>(size()) { // from class: com.google.common.collect.ArrayTable.3
            @Override // com.google.common.collect.AbstractIndexedListIterator
            /* renamed from: a */
            public V mo17732a(int i) {
                return (V) ArrayTable.this.m18702b(i);
            }
        };
    }

    @Override // com.google.common.collect.Table
    /* renamed from: n */
    public Map<C, Map<R, V>> mo17648n() {
        ArrayTable<R, C, V>.ColumnMap columnMap = this.f24819h;
        if (columnMap != null) {
            return columnMap;
        }
        ArrayTable<R, C, V>.ColumnMap columnMap2 = new ColumnMap();
        this.f24819h = columnMap2;
        return columnMap2;
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    /* renamed from: o */
    public Set<Table.Cell<R, C, V>> mo17647o() {
        return super.mo17647o();
    }

    @Override // com.google.common.collect.Table
    /* renamed from: p */
    public Map<R, Map<C, V>> mo17641p() {
        ArrayTable<R, C, V>.RowMap rowMap = this.f24820i;
        if (rowMap != null) {
            return rowMap;
        }
        ArrayTable<R, C, V>.RowMap rowMap2 = new RowMap();
        this.f24820i = rowMap2;
        return rowMap2;
    }

    @Override // com.google.common.collect.Table
    public int size() {
        return this.f24814c.size() * this.f24815d.size();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public Collection<V> values() {
        return super.values();
    }

    /* renamed from: a */
    public V m18706a(int i, int i2) {
        Preconditions.m19038a(i, this.f24814c.size());
        Preconditions.m19038a(i2, this.f24815d.size());
        return this.f24818g[i][i2];
    }

    @Override // com.google.common.collect.AbstractTable
    /* renamed from: b */
    public Iterator<Table.Cell<R, C, V>> mo17650b() {
        return new AbstractIndexedListIterator<Table.Cell<R, C, V>>(size()) { // from class: com.google.common.collect.ArrayTable.1
            @Override // com.google.common.collect.AbstractIndexedListIterator
            /* renamed from: a */
            public Table.Cell<R, C, V> mo17732a(int i) {
                return ArrayTable.this.m18707a(i);
            }
        };
    }

    /* renamed from: b */
    public final V m18702b(int i) {
        return m18706a(i / this.f24815d.size(), i % this.f24815d.size());
    }

    /* renamed from: a */
    public V m18705a(int i, int i2, V v) {
        Preconditions.m19038a(i, this.f24814c.size());
        Preconditions.m19038a(i2, this.f24815d.size());
        V[][] vArr = this.f24818g;
        V v2 = vArr[i][i2];
        vArr[i][i2] = v;
        return v2;
    }

    /* renamed from: a */
    public final Table.Cell<R, C, V> m18707a(final int i) {
        return new Tables.AbstractCell<R, C, V>() { // from class: com.google.common.collect.ArrayTable.2

            /* renamed from: a */
            public final int f24821a;

            /* renamed from: b */
            public final int f24822b;

            {
                this.f24821a = i / ArrayTable.this.f24815d.size();
                this.f24822b = i % ArrayTable.this.f24815d.size();
            }

            @Override // com.google.common.collect.Table.Cell
            /* renamed from: b */
            public R mo17657b() {
                return (R) ArrayTable.this.f24814c.get(this.f24821a);
            }

            @Override // com.google.common.collect.Table.Cell
            /* renamed from: c */
            public C mo17656c() {
                return (C) ArrayTable.this.f24815d.get(this.f24822b);
            }

            @Override // com.google.common.collect.Table.Cell
            public V getValue() {
                return (V) ArrayTable.this.m18706a(this.f24821a, this.f24822b);
            }
        };
    }
}
