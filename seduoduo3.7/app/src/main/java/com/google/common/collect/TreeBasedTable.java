package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.collect.Maps;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;

/* loaded from: classes2.dex */
public class TreeBasedTable<R, C, V> extends StandardRowSortedTable<R, C, V> {

    /* renamed from: h */
    public final Comparator<? super C> f25601h;

    /* loaded from: classes2.dex */
    private static class Factory<C, V> implements Supplier<TreeMap<C, V>>, Serializable {

        /* renamed from: a */
        public final Comparator<? super C> f25605a;

        @Override // com.google.common.base.Supplier
        public TreeMap<C, V> get() {
            return new TreeMap<>(this.f25605a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class TreeRow extends StandardTable<R, C, V>.Row implements SortedMap<C, V> {

        /* renamed from: c */
        public final C f25606c;

        /* renamed from: d */
        public final C f25607d;

        /* renamed from: e */
        public transient SortedMap<C, V> f25608e;

        public TreeRow(TreeBasedTable treeBasedTable, R r) {
            this(r, null, null);
        }

        /* renamed from: a */
        public int m17638a(Object obj, Object obj2) {
            return comparator().compare(obj, obj2);
        }

        @Override // java.util.SortedMap
        public Comparator<? super C> comparator() {
            return TreeBasedTable.this.m17642l();
        }

        @Override // com.google.common.collect.StandardTable.Row, java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return m17639a(obj) && super.containsKey(obj);
        }

        @Override // com.google.common.collect.StandardTable.Row
        /* renamed from: d */
        public void mo17635d() {
            if (m17634e() != null && this.f25608e.isEmpty()) {
                TreeBasedTable.this.f25552c.remove(this.f25566a);
                this.f25608e = null;
                this.f25567b = null;
            }
        }

        /* renamed from: e */
        public SortedMap<C, V> m17634e() {
            SortedMap<C, V> sortedMap = this.f25608e;
            if (sortedMap == null || (sortedMap.isEmpty() && TreeBasedTable.this.f25552c.containsKey(this.f25566a))) {
                this.f25608e = (SortedMap) TreeBasedTable.this.f25552c.get(this.f25566a);
            }
            return this.f25608e;
        }

        @Override // java.util.SortedMap
        public C firstKey() {
            if (mo17637b() != null) {
                return mo17637b().firstKey();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.SortedMap
        public SortedMap<C, V> headMap(C c) {
            Preconditions.m19035a(c);
            Preconditions.m19032a(m17639a(c));
            return new TreeRow(this.f25566a, this.f25606c, c);
        }

        @Override // java.util.SortedMap
        public C lastKey() {
            if (mo17637b() != null) {
                return mo17637b().lastKey();
            }
            throw new NoSuchElementException();
        }

        @Override // com.google.common.collect.StandardTable.Row, java.util.AbstractMap, java.util.Map
        public V put(C c, V v) {
            Preconditions.m19035a(c);
            Preconditions.m19032a(m17639a(c));
            return (V) super.put(c, v);
        }

        @Override // java.util.SortedMap
        public SortedMap<C, V> subMap(C c, C c2) {
            boolean z;
            Preconditions.m19035a(c);
            if (m17639a(c)) {
                Preconditions.m19035a(c2);
                if (m17639a(c2)) {
                    z = true;
                    Preconditions.m19032a(z);
                    return new TreeRow(this.f25566a, c, c2);
                }
            }
            z = false;
            Preconditions.m19032a(z);
            return new TreeRow(this.f25566a, c, c2);
        }

        @Override // java.util.SortedMap
        public SortedMap<C, V> tailMap(C c) {
            Preconditions.m19035a(c);
            Preconditions.m19032a(m17639a(c));
            return new TreeRow(this.f25566a, c, this.f25607d);
        }

        public TreeRow(R r, C c, C c2) {
            super(r);
            this.f25606c = c;
            this.f25607d = c2;
            Preconditions.m19032a(c == null || c2 == null || m17638a(c, c2) <= 0);
        }

        @Override // com.google.common.collect.StandardTable.Row
        /* renamed from: b */
        public SortedMap<C, V> mo17637b() {
            return (SortedMap) super.mo17637b();
        }

        @Override // com.google.common.collect.StandardTable.Row
        /* renamed from: c */
        public SortedMap<C, V> mo17636c() {
            SortedMap<C, V> e = m17634e();
            if (e == null) {
                return null;
            }
            C c = this.f25606c;
            if (c != null) {
                e = e.tailMap(c);
            }
            C c2 = this.f25607d;
            return c2 != null ? e.headMap(c2) : e;
        }

        @Override // java.util.AbstractMap, java.util.Map, java.util.SortedMap
        public SortedSet<C> keySet() {
            return new Maps.SortedKeySet(this);
        }

        /* renamed from: a */
        public boolean m17639a(Object obj) {
            C c;
            C c2;
            return obj != null && ((c = this.f25606c) == null || m17638a(c, obj) <= 0) && ((c2 = this.f25607d) == null || m17638a(c2, obj) > 0);
        }
    }

    @Override // com.google.common.collect.StandardTable
    /* renamed from: h */
    public Iterator<C> mo17643h() {
        final Comparator<? super C> l = m17642l();
        final UnmodifiableIterator a = Iterators.m18287a(Iterables.m18309a((Iterable) this.f25552c.values(), (Function) new Function<Map<C, V>, Iterator<C>>() { // from class: com.google.common.collect.TreeBasedTable.1
            /* renamed from: a */
            public Iterator<C> apply(Map<C, V> map) {
                return map.keySet().iterator();
            }
        }), l);
        return new AbstractIterator<C>() { // from class: com.google.common.collect.TreeBasedTable.2

            /* renamed from: c */
            public C f25602c;

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: a */
            public C mo17275a() {
                boolean z;
                while (a.hasNext()) {
                    C c = (C) a.next();
                    C c2 = this.f25602c;
                    if (c2 == null || l.compare(c, c2) != 0) {
                        z = false;
                        continue;
                    } else {
                        z = true;
                        continue;
                    }
                    if (!z) {
                        this.f25602c = c;
                        return this.f25602c;
                    }
                }
                this.f25602c = null;
                return m18746c();
            }
        };
    }

    @Deprecated
    /* renamed from: l */
    public Comparator<? super C> m17642l() {
        return this.f25601h;
    }

    @Override // com.google.common.collect.StandardTable
    /* renamed from: f */
    public SortedMap<C, V> mo17644f(R r) {
        return new TreeRow(this, r);
    }

    @Override // com.google.common.collect.StandardRowSortedTable, com.google.common.collect.StandardTable, com.google.common.collect.Table
    /* renamed from: p */
    public SortedMap<R, Map<C, V>> mo17641p() {
        return super.mo17641p();
    }
}
