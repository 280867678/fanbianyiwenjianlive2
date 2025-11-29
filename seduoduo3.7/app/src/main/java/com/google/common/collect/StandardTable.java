package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.base.Supplier;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.collect.Table;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

@GwtCompatible
/* loaded from: classes2.dex */
public class StandardTable<R, C, V> extends AbstractTable<R, C, V> implements Serializable {
    @GwtTransient

    /* renamed from: c */
    public final Map<R, Map<C, V>> f25552c;
    @GwtTransient

    /* renamed from: d */
    public final Supplier<? extends Map<C, V>> f25553d;

    /* renamed from: e */
    public transient Set<C> f25554e;

    /* renamed from: f */
    public transient Map<R, Map<C, V>> f25555f;

    /* renamed from: g */
    public transient StandardTable<R, C, V>.ColumnMap f25556g;

    /* loaded from: classes2.dex */
    private class CellIterator implements Iterator<Table.Cell<R, C, V>> {

        /* renamed from: a */
        public final Iterator<Map.Entry<R, Map<C, V>>> f25557a;

        /* renamed from: b */
        public Map.Entry<R, Map<C, V>> f25558b;

        /* renamed from: c */
        public Iterator<Map.Entry<C, V>> f25559c;

        public CellIterator() {
            this.f25557a = StandardTable.this.f25552c.entrySet().iterator();
            this.f25559c = Iterators.m18265c();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f25557a.hasNext() || this.f25559c.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f25559c.remove();
            if (this.f25558b.getValue().isEmpty()) {
                this.f25557a.remove();
                this.f25558b = null;
            }
        }

        @Override // java.util.Iterator
        public Table.Cell<R, C, V> next() {
            if (!this.f25559c.hasNext()) {
                this.f25558b = this.f25557a.next();
                this.f25559c = this.f25558b.getValue().entrySet().iterator();
            }
            Map.Entry<C, V> next = this.f25559c.next();
            return Tables.m17660a(this.f25558b.getKey(), next.getKey(), next.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ColumnKeyIterator extends AbstractIterator<C> {

        /* renamed from: c */
        public final Map<C, V> f25563c;

        /* renamed from: d */
        public final Iterator<Map<C, V>> f25564d;

        /* renamed from: e */
        public Iterator<Map.Entry<C, V>> f25565e;

        public ColumnKeyIterator() {
            this.f25563c = StandardTable.this.f25553d.get();
            this.f25564d = StandardTable.this.f25552c.values().iterator();
            this.f25565e = Iterators.m18289a();
        }

        @Override // com.google.common.collect.AbstractIterator
        /* renamed from: a */
        public C mo17275a() {
            while (true) {
                if (this.f25565e.hasNext()) {
                    Map.Entry<C, V> next = this.f25565e.next();
                    if (!this.f25563c.containsKey(next.getKey())) {
                        this.f25563c.put(next.getKey(), next.getValue());
                        return next.getKey();
                    }
                } else if (!this.f25564d.hasNext()) {
                    return m18746c();
                } else {
                    this.f25565e = this.f25564d.next().entrySet().iterator();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ColumnKeySet extends StandardTable<R, C, V>.TableSet<C> {
        public ColumnKeySet() {
            super();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return StandardTable.this.mo17702b(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<C> iterator() {
            return StandardTable.this.mo17643h();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            boolean z = false;
            if (obj == null) {
                return false;
            }
            Iterator<Map<C, V>> it = StandardTable.this.f25552c.values().iterator();
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (next.keySet().remove(obj)) {
                    z = true;
                    if (next.isEmpty()) {
                        it.remove();
                    }
                }
            }
            return z;
        }

        @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            Preconditions.m19035a(collection);
            Iterator<Map<C, V>> it = StandardTable.this.f25552c.values().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (Iterators.m18277a((Iterator<?>) next.keySet().iterator(), collection)) {
                    z = true;
                    if (next.isEmpty()) {
                        it.remove();
                    }
                }
            }
            return z;
        }

        @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            Preconditions.m19035a(collection);
            Iterator<Map<C, V>> it = StandardTable.this.f25552c.values().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map<C, V> next = it.next();
                if (next.keySet().retainAll(collection)) {
                    z = true;
                    if (next.isEmpty()) {
                        it.remove();
                    }
                }
            }
            return z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Iterators.m18253h(iterator());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ColumnMap extends Maps.ViewCachingAbstractMap<C, Map<R, V>> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class ColumnMapEntrySet extends StandardTable<R, C, V>.TableSet<Map.Entry<C, Map<R, V>>> {
            public ColumnMapEntrySet() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!StandardTable.this.mo17702b(entry.getKey())) {
                    return false;
                }
                return ColumnMap.this.get(entry.getKey()).equals(entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<C, Map<R, V>>> iterator() {
                return Maps.m18034b((Set) StandardTable.this.m17694g(), (Function) new Function<C, Map<R, V>>() { // from class: com.google.common.collect.StandardTable.ColumnMap.ColumnMapEntrySet.1
                    @Override // com.google.common.base.Function
                    public Map<R, V> apply(C c) {
                        return StandardTable.this.m17706a(c);
                    }
                });
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                StandardTable.this.m17695e(((Map.Entry) obj).getKey());
                return true;
            }

            @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean removeAll(Collection<?> collection) {
                Preconditions.m19035a(collection);
                return Sets.m17742a((Set<?>) this, collection.iterator());
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                Preconditions.m19035a(collection);
                Iterator it = Lists.m18198a(StandardTable.this.m17694g().iterator()).iterator();
                boolean z = false;
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!collection.contains(Maps.m18065a(next, StandardTable.this.m17706a(next)))) {
                        StandardTable.this.m17695e(next);
                        z = true;
                    }
                }
                return z;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return StandardTable.this.m17694g().size();
            }
        }

        /* loaded from: classes2.dex */
        private class ColumnMapValues extends Maps.Values<C, Map<R, V>> {
            public ColumnMapValues() {
                super(ColumnMap.this);
            }

            @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
            public boolean remove(Object obj) {
                for (Map.Entry<C, Map<R, V>> entry : ColumnMap.this.entrySet()) {
                    if (entry.getValue().equals(obj)) {
                        StandardTable.this.m17695e(entry.getKey());
                        return true;
                    }
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection<?> collection) {
                Preconditions.m19035a(collection);
                Iterator it = Lists.m18198a(StandardTable.this.m17694g().iterator()).iterator();
                boolean z = false;
                while (it.hasNext()) {
                    Object next = it.next();
                    if (collection.contains(StandardTable.this.m17706a(next))) {
                        StandardTable.this.m17695e(next);
                        z = true;
                    }
                }
                return z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection<?> collection) {
                Preconditions.m19035a(collection);
                Iterator it = Lists.m18198a(StandardTable.this.m17694g().iterator()).iterator();
                boolean z = false;
                while (it.hasNext()) {
                    Object next = it.next();
                    if (!collection.contains(StandardTable.this.m17706a(next))) {
                        StandardTable.this.m17695e(next);
                        z = true;
                    }
                }
                return z;
            }
        }

        public ColumnMap() {
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: a */
        public Set<Map.Entry<C, Map<R, V>>> mo17688a() {
            return new ColumnMapEntrySet();
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: c */
        public Collection<Map<R, V>> mo17690c() {
            return new ColumnMapValues();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return StandardTable.this.mo17702b(obj);
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap, java.util.AbstractMap, java.util.Map
        public Set<C> keySet() {
            return StandardTable.this.m17694g();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Map<R, V> get(Object obj) {
            if (StandardTable.this.mo17702b(obj)) {
                return StandardTable.this.m17706a(obj);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Map<R, V> remove(Object obj) {
            if (StandardTable.this.mo17702b(obj)) {
                return StandardTable.this.m17695e(obj);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class RowMap extends Maps.ViewCachingAbstractMap<R, Map<C, V>> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public class EntrySet extends StandardTable<R, C, V>.TableSet<Map.Entry<R, Map<C, V>>> {
            public EntrySet() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() != null && (entry.getValue() instanceof Map) && Collections2.m18674a(StandardTable.this.f25552c.entrySet(), entry);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<R, Map<C, V>>> iterator() {
                return Maps.m18034b((Set) StandardTable.this.f25552c.keySet(), (Function) new Function<R, Map<C, V>>() { // from class: com.google.common.collect.StandardTable.RowMap.EntrySet.1
                    @Override // com.google.common.base.Function
                    public Map<C, V> apply(R r) {
                        return StandardTable.this.mo17644f(r);
                    }
                });
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() != null && (entry.getValue() instanceof Map) && StandardTable.this.f25552c.entrySet().remove(entry);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return StandardTable.this.f25552c.size();
            }
        }

        public RowMap() {
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: a */
        public Set<Map.Entry<R, Map<C, V>>> mo17688a() {
            return new EntrySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return StandardTable.this.mo17699c(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Map<C, V> get(Object obj) {
            if (StandardTable.this.mo17699c(obj)) {
                return StandardTable.this.mo17644f(obj);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Map<C, V> remove(Object obj) {
            if (obj == null) {
                return null;
            }
            return StandardTable.this.f25552c.remove(obj);
        }
    }

    /* loaded from: classes2.dex */
    private abstract class TableSet<T> extends Sets.ImprovedAbstractSet<T> {
        public TableSet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            StandardTable.this.f25552c.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return StandardTable.this.f25552c.isEmpty();
        }
    }

    public StandardTable(Map<R, Map<C, V>> map, Supplier<? extends Map<C, V>> supplier) {
        this.f25552c = map;
        this.f25553d = supplier;
    }

    /* renamed from: c */
    public boolean mo17699c(Object obj) {
        return obj != null && Maps.m18037b((Map<?, ?>) this.f25552c, obj);
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public void clear() {
        this.f25552c.clear();
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public boolean containsValue(Object obj) {
        return obj != null && super.containsValue(obj);
    }

    /* renamed from: d */
    public final Map<C, V> m17696d(R r) {
        Map<C, V> map = this.f25552c.get(r);
        if (map != null) {
            return map;
        }
        Map<C, V> map2 = this.f25553d.get();
        this.f25552c.put(r, map2);
        return map2;
    }

    /* renamed from: e */
    public final Map<R, V> m17695e(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<R, Map<C, V>>> it = this.f25552c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<R, Map<C, V>> next = it.next();
            V remove = next.getValue().remove(obj);
            if (remove != null) {
                linkedHashMap.put(next.getKey(), remove);
                if (next.getValue().isEmpty()) {
                    it.remove();
                }
            }
        }
        return linkedHashMap;
    }

    /* renamed from: f */
    public Map<C, V> mo17644f(R r) {
        return new Row(r);
    }

    /* renamed from: g */
    public Set<C> m17694g() {
        Set<C> set = this.f25554e;
        if (set != null) {
            return set;
        }
        ColumnKeySet columnKeySet = new ColumnKeySet();
        this.f25554e = columnKeySet;
        return columnKeySet;
    }

    /* renamed from: h */
    public Iterator<C> mo17643h() {
        return new ColumnKeyIterator();
    }

    /* renamed from: i */
    public Map<R, Map<C, V>> mo17693i() {
        return new RowMap();
    }

    @Override // com.google.common.collect.Table
    /* renamed from: n */
    public Map<C, Map<R, V>> mo17648n() {
        StandardTable<R, C, V>.ColumnMap columnMap = this.f25556g;
        if (columnMap != null) {
            return columnMap;
        }
        StandardTable<R, C, V>.ColumnMap columnMap2 = new ColumnMap();
        this.f25556g = columnMap2;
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
        Map<R, Map<C, V>> map = this.f25555f;
        if (map != null) {
            return map;
        }
        Map<R, Map<C, V>> i = mo17693i();
        this.f25555f = i;
        return i;
    }

    @Override // com.google.common.collect.Table
    public int size() {
        int i = 0;
        for (Map<C, V> map : this.f25552c.values()) {
            i += map.size();
        }
        return i;
    }

    @Override // com.google.common.collect.AbstractTable, com.google.common.collect.Table
    public Collection<V> values() {
        return super.values();
    }

    /* renamed from: b */
    public boolean mo17702b(Object obj) {
        if (obj == null) {
            return false;
        }
        for (Map<C, V> map : this.f25552c.values()) {
            if (Maps.m18037b((Map<?, ?>) map, obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public V mo17698c(Object obj, Object obj2) {
        Map map;
        if (obj == null || obj2 == null || (map = (Map) Maps.m18029c(this.f25552c, obj)) == null) {
            return null;
        }
        V v = (V) map.remove(obj2);
        if (map.isEmpty()) {
            this.f25552c.remove(obj);
        }
        return v;
    }

    @Override // com.google.common.collect.AbstractTable
    /* renamed from: a */
    public boolean mo17705a(Object obj, Object obj2) {
        return (obj == null || obj2 == null || !super.mo17705a(obj, obj2)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class Row extends Maps.IteratorBasedAbstractMap<C, V> {

        /* renamed from: a */
        public final R f25566a;

        /* renamed from: b */
        public Map<C, V> f25567b;

        public Row(R r) {
            Preconditions.m19035a(r);
            this.f25566a = r;
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap
        /* renamed from: a */
        public Iterator<Map.Entry<C, V>> mo17535a() {
            Map<C, V> b = mo17637b();
            if (b == null) {
                return Iterators.m18265c();
            }
            final Iterator<Map.Entry<C, V>> it = b.entrySet().iterator();
            return new Iterator<Map.Entry<C, V>>() { // from class: com.google.common.collect.StandardTable.Row.1
                @Override // java.util.Iterator
                public boolean hasNext() {
                    return it.hasNext();
                }

                @Override // java.util.Iterator
                public void remove() {
                    it.remove();
                    Row.this.mo17635d();
                }

                @Override // java.util.Iterator
                public Map.Entry<C, V> next() {
                    return Row.this.m17689a((Map.Entry) it.next());
                }
            };
        }

        /* renamed from: b */
        public Map<C, V> mo17637b() {
            Map<C, V> map = this.f25567b;
            if (map != null && (!map.isEmpty() || !StandardTable.this.f25552c.containsKey(this.f25566a))) {
                return this.f25567b;
            }
            Map<C, V> c = mo17636c();
            this.f25567b = c;
            return c;
        }

        /* renamed from: c */
        public Map<C, V> mo17636c() {
            return StandardTable.this.f25552c.get(this.f25566a);
        }

        @Override // com.google.common.collect.Maps.IteratorBasedAbstractMap, java.util.AbstractMap, java.util.Map
        public void clear() {
            Map<C, V> b = mo17637b();
            if (b != null) {
                b.clear();
            }
            mo17635d();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            Map<C, V> b = mo17637b();
            return (obj == null || b == null || !Maps.m18037b((Map<?, ?>) b, obj)) ? false : true;
        }

        /* renamed from: d */
        public void mo17635d() {
            if (mo17637b() != null && this.f25567b.isEmpty()) {
                StandardTable.this.f25552c.remove(this.f25566a);
                this.f25567b = null;
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            Map<C, V> b = mo17637b();
            if (obj == null || b == null) {
                return null;
            }
            return (V) Maps.m18029c(b, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V put(C c, V v) {
            Preconditions.m19035a(c);
            Preconditions.m19035a(v);
            Map<C, V> map = this.f25567b;
            if (map == null || map.isEmpty()) {
                return (V) StandardTable.this.m17700b(this.f25566a, c, v);
            }
            return this.f25567b.put(c, v);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object obj) {
            Map<C, V> b = mo17637b();
            if (b == null) {
                return null;
            }
            V v = (V) Maps.m18025d(b, obj);
            mo17635d();
            return v;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            Map<C, V> b = mo17637b();
            if (b == null) {
                return 0;
            }
            return b.size();
        }

        /* renamed from: a */
        public Map.Entry<C, V> m17689a(final Map.Entry<C, V> entry) {
            return new ForwardingMapEntry<C, V>() { // from class: com.google.common.collect.StandardTable.Row.2
                @Override // com.google.common.collect.ForwardingMapEntry, java.util.Map.Entry
                public boolean equals(Object obj) {
                    return m18488c(obj);
                }

                @Override // com.google.common.collect.ForwardingMapEntry, java.util.Map.Entry
                public V setValue(V v) {
                    Preconditions.m19035a(v);
                    return (V) super.setValue(v);
                }

                @Override // com.google.common.collect.ForwardingMapEntry, com.google.common.collect.ForwardingObject
                /* renamed from: q */
                public Map.Entry<C, V> mo16793q() {
                    return entry;
                }
            };
        }
    }

    /* renamed from: a */
    public final boolean m17704a(Object obj, Object obj2, Object obj3) {
        return obj3 != null && obj3.equals(mo17701b(obj, obj2));
    }

    @Override // com.google.common.collect.AbstractTable
    /* renamed from: b */
    public V mo17701b(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return null;
        }
        return (V) super.mo17701b(obj, obj2);
    }

    /* renamed from: a */
    public Map<R, V> m17706a(C c) {
        return new Column(c);
    }

    /* renamed from: b */
    public V m17700b(R r, C c, V v) {
        Preconditions.m19035a(r);
        Preconditions.m19035a(c);
        Preconditions.m19035a(v);
        return m17696d(r).put(c, v);
    }

    /* renamed from: c */
    public final boolean m17697c(Object obj, Object obj2, Object obj3) {
        if (!m17704a(obj, obj2, obj3)) {
            return false;
        }
        mo17698c(obj, obj2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class Column extends Maps.ViewCachingAbstractMap<R, V> {

        /* renamed from: d */
        public final C f25560d;

        /* loaded from: classes2.dex */
        private class EntrySet extends Sets.ImprovedAbstractSet<Map.Entry<R, V>> {
            public EntrySet() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                Column.this.m17692a(Predicates.m19012a());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return StandardTable.this.m17704a(entry.getKey(), Column.this.f25560d, entry.getValue());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                Column column = Column.this;
                return !StandardTable.this.mo17702b(column.f25560d);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<R, V>> iterator() {
                return new EntrySetIterator();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return StandardTable.this.m17697c(entry.getKey(), Column.this.f25560d, entry.getValue());
            }

            @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                return Column.this.m17692a(Predicates.m19011a(Predicates.m19005a((Collection) collection)));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                int i = 0;
                for (Map<C, V> map : StandardTable.this.f25552c.values()) {
                    if (map.containsKey(Column.this.f25560d)) {
                        i++;
                    }
                }
                return i;
            }
        }

        /* loaded from: classes2.dex */
        private class EntrySetIterator extends AbstractIterator<Map.Entry<R, V>> {

            /* renamed from: c */
            public final Iterator<Map.Entry<R, Map<C, V>>> f25561c;

            public EntrySetIterator() {
                this.f25561c = StandardTable.this.f25552c.entrySet().iterator();
            }

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: a */
            public Map.Entry<R, V> mo17275a() {
                while (this.f25561c.hasNext()) {
                    final Map.Entry<R, Map<C, V>> next = this.f25561c.next();
                    if (next.getValue().containsKey(Column.this.f25560d)) {
                        return new AbstractMapEntry<R, V>() { // from class: com.google.common.collect.StandardTable.Column.EntrySetIterator.1EntryImpl
                            @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                            public R getKey() {
                                return (R) next.getKey();
                            }

                            @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                            public V getValue() {
                                return (V) ((Map) next.getValue()).get(Column.this.f25560d);
                            }

                            @Override // com.google.common.collect.AbstractMapEntry, java.util.Map.Entry
                            public V setValue(V v) {
                                C c = Column.this.f25560d;
                                Preconditions.m19035a(v);
                                return (V) ((Map) next.getValue()).put(c, v);
                            }
                        };
                    }
                }
                return m18746c();
            }
        }

        /* loaded from: classes2.dex */
        private class KeySet extends Maps.KeySet<R, V> {
            public KeySet() {
                super(Column.this);
            }

            @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                Column column = Column.this;
                return StandardTable.this.mo17705a(obj, column.f25560d);
            }

            @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                Column column = Column.this;
                return StandardTable.this.mo17698c(obj, column.f25560d) != null;
            }

            @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean retainAll(Collection<?> collection) {
                return Column.this.m17692a(Maps.m18071a(Predicates.m19011a(Predicates.m19005a((Collection) collection))));
            }
        }

        /* loaded from: classes2.dex */
        private class Values extends Maps.Values<R, V> {
            public Values() {
                super(Column.this);
            }

            @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
            public boolean remove(Object obj) {
                return obj != null && Column.this.m17692a(Maps.m18042b(Predicates.m19007a(obj)));
            }

            @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
            public boolean removeAll(Collection<?> collection) {
                return Column.this.m17692a(Maps.m18042b(Predicates.m19005a((Collection) collection)));
            }

            @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
            public boolean retainAll(Collection<?> collection) {
                return Column.this.m17692a(Maps.m18042b(Predicates.m19011a(Predicates.m19005a((Collection) collection))));
            }
        }

        public Column(C c) {
            Preconditions.m19035a(c);
            this.f25560d = c;
        }

        /* renamed from: a */
        public boolean m17692a(Predicate<? super Map.Entry<R, V>> predicate) {
            Iterator<Map.Entry<R, Map<C, V>>> it = StandardTable.this.f25552c.entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                Map.Entry<R, Map<C, V>> next = it.next();
                Map<C, V> value = next.getValue();
                V v = value.get(this.f25560d);
                if (v != null && predicate.apply(Maps.m18065a(next.getKey(), v))) {
                    value.remove(this.f25560d);
                    z = true;
                    if (value.isEmpty()) {
                        it.remove();
                    }
                }
            }
            return z;
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: b */
        public Set<R> mo17691b() {
            return new KeySet();
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: c */
        public Collection<V> mo17690c() {
            return new Values();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return StandardTable.this.mo17705a(obj, this.f25560d);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            return (V) StandardTable.this.mo17701b(obj, this.f25560d);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V put(R r, V v) {
            return (V) StandardTable.this.m17700b(r, this.f25560d, v);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object obj) {
            return (V) StandardTable.this.mo17698c(obj, this.f25560d);
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: a */
        public Set<Map.Entry<R, V>> mo17688a() {
            return new EntrySet();
        }
    }

    @Override // com.google.common.collect.AbstractTable
    /* renamed from: b */
    public Iterator<Table.Cell<R, C, V>> mo17650b() {
        return new CellIterator();
    }
}
