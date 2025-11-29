package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.Table;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class AbstractTable<R, C, V> implements Table<R, C, V> {

    /* renamed from: a */
    public transient Set<Table.Cell<R, C, V>> f24810a;

    /* renamed from: b */
    public transient Collection<V> f24811b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class CellSet extends AbstractSet<Table.Cell<R, C, V>> {
        public CellSet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractTable.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Table.Cell)) {
                return false;
            }
            Table.Cell cell = (Table.Cell) obj;
            Map map = (Map) Maps.m18029c(AbstractTable.this.mo17641p(), cell.mo17657b());
            return map != null && Collections2.m18674a(map.entrySet(), Maps.m18065a(cell.mo17656c(), cell.getValue()));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Table.Cell<R, C, V>> iterator() {
            return AbstractTable.this.mo17650b();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Table.Cell)) {
                return false;
            }
            Table.Cell cell = (Table.Cell) obj;
            Map map = (Map) Maps.m18029c(AbstractTable.this.mo17641p(), cell.mo17657b());
            return map != null && Collections2.m18670b(map.entrySet(), Maps.m18065a(cell.mo17656c(), cell.getValue()));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return AbstractTable.this.size();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class Values extends AbstractCollection<V> {
        public Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractTable.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractTable.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return AbstractTable.this.mo18316f();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractTable.this.size();
        }
    }

    /* renamed from: a */
    public boolean mo17705a(Object obj, Object obj2) {
        Map map = (Map) Maps.m18029c(mo17641p(), obj);
        return map != null && Maps.m18037b(map, obj2);
    }

    /* renamed from: b */
    public V mo17701b(Object obj, Object obj2) {
        Map map = (Map) Maps.m18029c(mo17641p(), obj);
        if (map == null) {
            return null;
        }
        return (V) Maps.m18029c(map, obj2);
    }

    /* renamed from: b */
    public abstract Iterator<Table.Cell<R, C, V>> mo17650b();

    /* renamed from: c */
    public Set<Table.Cell<R, C, V>> mo17725c() {
        return new CellSet();
    }

    @Override // com.google.common.collect.Table
    public void clear() {
        Iterators.m18272b(mo17647o().iterator());
    }

    @Override // com.google.common.collect.Table
    public boolean containsValue(Object obj) {
        for (Map<C, V> map : mo17641p().values()) {
            if (map.containsValue(obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public Collection<V> mo17655d() {
        return new Values();
    }

    /* renamed from: e */
    public boolean m18709e() {
        return size() == 0;
    }

    @Override // com.google.common.collect.Table
    public boolean equals(Object obj) {
        return Tables.m17661a(this, obj);
    }

    /* renamed from: f */
    public Iterator<V> mo18316f() {
        return new TransformedIterator<Table.Cell<R, C, V>, V>(mo17647o().iterator()) { // from class: com.google.common.collect.AbstractTable.1
            @Override // com.google.common.collect.TransformedIterator
            /* renamed from: a */
            public /* bridge */ /* synthetic */ Object mo17646a(Object obj) {
                return m18708a((Table.Cell<R, C, Object>) obj);
            }

            /* renamed from: a */
            public V m18708a(Table.Cell<R, C, V> cell) {
                return cell.getValue();
            }
        };
    }

    @Override // com.google.common.collect.Table
    public int hashCode() {
        return mo17647o().hashCode();
    }

    @Override // com.google.common.collect.Table
    /* renamed from: o */
    public Set<Table.Cell<R, C, V>> mo17647o() {
        Set<Table.Cell<R, C, V>> set = this.f24810a;
        if (set != null) {
            return set;
        }
        Set<Table.Cell<R, C, V>> c = mo17725c();
        this.f24810a = c;
        return c;
    }

    public String toString() {
        return mo17641p().toString();
    }

    @Override // com.google.common.collect.Table
    public Collection<V> values() {
        Collection<V> collection = this.f24811b;
        if (collection != null) {
            return collection;
        }
        Collection<V> d = mo17655d();
        this.f24811b = d;
        return d;
    }
}
