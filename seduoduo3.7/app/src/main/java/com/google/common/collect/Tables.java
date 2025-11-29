package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.collect.Table;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;

@GwtCompatible
/* loaded from: classes2.dex */
public final class Tables {

    /* renamed from: a */
    public static final Function<? extends Map<?, ?>, ? extends Map<?, ?>> f25591a = new Function<Map<Object, Object>, Map<Object, Object>>() { // from class: com.google.common.collect.Tables.1
        /* renamed from: a */
        public Map<Object, Object> apply(Map<Object, Object> map) {
            return Collections.unmodifiableMap(map);
        }
    };

    /* loaded from: classes2.dex */
    static abstract class AbstractCell<R, C, V> implements Table.Cell<R, C, V> {
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Table.Cell)) {
                return false;
            }
            Table.Cell cell = (Table.Cell) obj;
            return Objects.m19052a(mo17657b(), cell.mo17657b()) && Objects.m19052a(mo17656c(), cell.mo17656c()) && Objects.m19052a(getValue(), cell.getValue());
        }

        public int hashCode() {
            return Objects.m19051a(mo17657b(), mo17656c(), getValue());
        }

        public String toString() {
            return "(" + mo17657b() + "," + mo17656c() + ")=" + getValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class ImmutableCell<R, C, V> extends AbstractCell<R, C, V> implements Serializable {

        /* renamed from: a */
        public final R f25592a;

        /* renamed from: b */
        public final C f25593b;

        /* renamed from: c */
        public final V f25594c;

        public ImmutableCell(R r, C c, V v) {
            this.f25592a = r;
            this.f25593b = c;
            this.f25594c = v;
        }

        @Override // com.google.common.collect.Table.Cell
        /* renamed from: b */
        public R mo17657b() {
            return this.f25592a;
        }

        @Override // com.google.common.collect.Table.Cell
        /* renamed from: c */
        public C mo17656c() {
            return this.f25593b;
        }

        @Override // com.google.common.collect.Table.Cell
        public V getValue() {
            return this.f25594c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class TransformedTable<R, C, V1, V2> extends AbstractTable<R, C, V2> {

        /* renamed from: c */
        public final Table<R, C, V1> f25595c;

        /* renamed from: d */
        public final Function<? super V1, V2> f25596d;

        @Override // com.google.common.collect.AbstractTable
        /* renamed from: b */
        public Iterator<Table.Cell<R, C, V2>> mo17650b() {
            return Iterators.m18281a((Iterator) this.f25595c.mo17647o().iterator(), (Function) m17654g());
        }

        @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
        public void clear() {
            this.f25595c.clear();
        }

        @Override // com.google.common.collect.AbstractTable
        /* renamed from: d */
        public Collection<V2> mo17655d() {
            return Collections2.m18676a(this.f25595c.values(), this.f25596d);
        }

        /* renamed from: g */
        public Function<Table.Cell<R, C, V1>, Table.Cell<R, C, V2>> m17654g() {
            return new Function<Table.Cell<R, C, V1>, Table.Cell<R, C, V2>>() { // from class: com.google.common.collect.Tables.TransformedTable.1
                /* renamed from: a */
                public Table.Cell<R, C, V2> apply(Table.Cell<R, C, V1> cell) {
                    return Tables.m17660a(cell.mo17657b(), cell.mo17656c(), TransformedTable.this.f25596d.apply(cell.getValue()));
                }
            };
        }

        @Override // com.google.common.collect.Table
        /* renamed from: n */
        public Map<C, Map<R, V2>> mo17648n() {
            return Maps.m18059a((Map) this.f25595c.mo17648n(), (Function) new Function<Map<R, V1>, Map<R, V2>>() { // from class: com.google.common.collect.Tables.TransformedTable.3
                /* renamed from: a */
                public Map<R, V2> apply(Map<R, V1> map) {
                    return Maps.m18059a((Map) map, (Function) TransformedTable.this.f25596d);
                }
            });
        }

        @Override // com.google.common.collect.Table
        /* renamed from: p */
        public Map<R, Map<C, V2>> mo17641p() {
            return Maps.m18059a((Map) this.f25595c.mo17641p(), (Function) new Function<Map<C, V1>, Map<C, V2>>() { // from class: com.google.common.collect.Tables.TransformedTable.2
                /* renamed from: a */
                public Map<C, V2> apply(Map<C, V1> map) {
                    return Maps.m18059a((Map) map, (Function) TransformedTable.this.f25596d);
                }
            });
        }

        @Override // com.google.common.collect.Table
        public int size() {
            return this.f25595c.size();
        }
    }

    /* loaded from: classes2.dex */
    private static class TransposeTable<C, R, V> extends AbstractTable<C, R, V> {

        /* renamed from: c */
        public static final Function<Table.Cell<?, ?, ?>, Table.Cell<?, ?, ?>> f25597c = new Function<Table.Cell<?, ?, ?>, Table.Cell<?, ?, ?>>() { // from class: com.google.common.collect.Tables.TransposeTable.1
            /* renamed from: a */
            public Table.Cell<?, ?, ?> apply(Table.Cell<?, ?, ?> cell) {
                return Tables.m17660a(cell.mo17656c(), cell.mo17657b(), cell.getValue());
            }
        };

        /* renamed from: d */
        public final Table<R, C, V> f25598d;

        @Override // com.google.common.collect.AbstractTable
        /* renamed from: b */
        public Iterator<Table.Cell<C, R, V>> mo17650b() {
            return Iterators.m18281a((Iterator) this.f25598d.mo17647o().iterator(), (Function) f25597c);
        }

        @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
        public void clear() {
            this.f25598d.clear();
        }

        @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
        public boolean containsValue(Object obj) {
            return this.f25598d.containsValue(obj);
        }

        @Override // com.google.common.collect.Table
        /* renamed from: n */
        public Map<R, Map<C, V>> mo17648n() {
            return this.f25598d.mo17641p();
        }

        @Override // com.google.common.collect.Table
        /* renamed from: p */
        public Map<C, Map<R, V>> mo17641p() {
            return this.f25598d.mo17648n();
        }

        @Override // com.google.common.collect.Table
        public int size() {
            return this.f25598d.size();
        }

        @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
        public Collection<V> values() {
            return this.f25598d.values();
        }
    }

    /* loaded from: classes2.dex */
    static final class UnmodifiableRowSortedMap<R, C, V> extends UnmodifiableTable<R, C, V> implements RowSortedTable<R, C, V> {
        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        /* renamed from: p */
        public SortedMap<R, Map<C, V>> mo17641p() {
            return Collections.unmodifiableSortedMap(Maps.m18048a((SortedMap) mo16793q().mo17641p(), Tables.m17659b()));
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.ForwardingTable, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public RowSortedTable<R, C, V> mo16793q() {
            return (RowSortedTable) super.mo16793q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class UnmodifiableTable<R, C, V> extends ForwardingTable<R, C, V> implements Serializable {

        /* renamed from: a */
        public final Table<? extends R, ? extends C, ? extends V> f25599a;

        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        /* renamed from: n */
        public Map<C, Map<R, V>> mo17648n() {
            return Collections.unmodifiableMap(Maps.m18059a((Map) super.mo17648n(), Tables.m17659b()));
        }

        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        /* renamed from: o */
        public Set<Table.Cell<R, C, V>> mo17647o() {
            return Collections.unmodifiableSet(super.mo17647o());
        }

        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        /* renamed from: p */
        public Map<R, Map<C, V>> mo17641p() {
            return Collections.unmodifiableMap(Maps.m18059a((Map) super.mo17641p(), Tables.m17659b()));
        }

        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.Table
        public Collection<V> values() {
            return Collections.unmodifiableCollection(super.values());
        }

        @Override // com.google.common.collect.ForwardingTable, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Table<R, C, V> mo16793q() {
            return (Table<? extends R, ? extends C, ? extends V>) this.f25599a;
        }
    }

    /* renamed from: b */
    public static <K, V> Function<Map<K, V>, Map<K, V>> m17659b() {
        return (Function<Map<K, V>, Map<K, V>>) f25591a;
    }

    /* renamed from: a */
    public static <R, C, V> Table.Cell<R, C, V> m17660a(R r, C c, V v) {
        return new ImmutableCell(r, c, v);
    }

    /* renamed from: a */
    public static boolean m17661a(Table<?, ?, ?> table, Object obj) {
        if (obj == table) {
            return true;
        }
        if (obj instanceof Table) {
            return table.mo17647o().equals(((Table) obj).mo17647o());
        }
        return false;
    }
}
