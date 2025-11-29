package p063c.p118i.p182b.p184b;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2645g;
import p063c.p118i.p182b.p184b.AbstractC2691e;
import p063c.p118i.p182b.p184b.C2655a0;

/* renamed from: c.i.b.b.c */
/* loaded from: classes.dex */
public abstract class AbstractC2666c<K, V> extends AbstractC2691e<K, V> implements Serializable {

    /* renamed from: d */
    private transient Map<K, Collection<V>> f12009d;

    /* renamed from: e */
    private transient int f12010e;

    /* renamed from: c.i.b.b.c$a */
    /* loaded from: classes.dex */
    class C2667a extends AbstractC2666c<K, V>.AbstractC2671c<V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2667a() {
            super();
            AbstractC2666c.this = r1;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2666c.AbstractC2671c
        /* renamed from: a */
        V mo16329a(K k, V v) {
            return v;
        }
    }

    /* renamed from: c.i.b.b.c$b */
    /* loaded from: classes.dex */
    public class C2668b extends C2655a0.AbstractC2663f<K, Collection<V>> {

        /* renamed from: c */
        final transient Map<K, Collection<V>> f12012c;

        /* renamed from: c.i.b.b.c$b$a */
        /* loaded from: classes.dex */
        class C2669a extends C2655a0.AbstractC2660c<K, Collection<V>> {
            C2669a() {
                C2668b.this = r1;
            }

            @Override // p063c.p118i.p182b.p184b.C2655a0.AbstractC2660c
            /* renamed from: b */
            Map<K, Collection<V>> mo16331b() {
                return C2668b.this;
            }

            @Override // p063c.p118i.p182b.p184b.C2655a0.AbstractC2660c, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return C2701i.m16281b(C2668b.this.f12012c.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return new C2670b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                AbstractC2666c.this.m16339t(((Map.Entry) obj).getKey());
                return true;
            }
        }

        /* renamed from: c.i.b.b.c$b$b */
        /* loaded from: classes.dex */
        class C2670b implements Iterator<Map.Entry<K, Collection<V>>> {

            /* renamed from: a */
            final Iterator<Map.Entry<K, Collection<V>>> f12015a;
            @NullableDecl

            /* renamed from: b */
            Collection<V> f12016b;

            C2670b() {
                C2668b.this = r1;
                this.f12015a = r1.f12012c.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* renamed from: a */
            public Map.Entry<K, Collection<V>> next() {
                Map.Entry<K, Collection<V>> next = this.f12015a.next();
                this.f12016b = next.getValue();
                return C2668b.this.m16332e(next);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f12015a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                C2699h.m16287c(this.f12016b != null);
                this.f12015a.remove();
                AbstractC2666c.this.f12010e -= this.f12016b.size();
                this.f12016b.clear();
                this.f12016b = null;
            }
        }

        C2668b(Map<K, Collection<V>> map) {
            AbstractC2666c.this = r1;
            this.f12012c = map;
        }

        @Override // p063c.p118i.p182b.p184b.C2655a0.AbstractC2663f
        /* renamed from: a */
        protected Set<Map.Entry<K, Collection<V>>> mo16335a() {
            return new C2669a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: c */
        public Collection<V> get(Object obj) {
            Collection<V> collection = (Collection) C2655a0.m16359g(this.f12012c, obj);
            if (collection == null) {
                return null;
            }
            return AbstractC2666c.this.mo16337v(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f12012c == AbstractC2666c.this.f12009d) {
                AbstractC2666c.this.clear();
            } else {
                C2752w.m16130b(new C2670b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return C2655a0.m16360f(this.f12012c, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: d */
        public Collection<V> remove(Object obj) {
            Collection<V> remove = this.f12012c.remove(obj);
            if (remove == null) {
                return null;
            }
            Collection<V> mo16293o = AbstractC2666c.this.mo16293o();
            mo16293o.addAll(remove);
            AbstractC2666c.this.f12010e -= remove.size();
            remove.clear();
            return mo16293o;
        }

        /* renamed from: e */
        Map.Entry<K, Collection<V>> m16332e(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return C2655a0.m16363c(key, AbstractC2666c.this.mo16337v(key, entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(@NullableDecl Object obj) {
            return this == obj || this.f12012c.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f12012c.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return AbstractC2666c.this.m16296f();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f12012c.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f12012c.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.b.c$c */
    /* loaded from: classes.dex */
    public abstract class AbstractC2671c<T> implements Iterator<T> {

        /* renamed from: a */
        final Iterator<Map.Entry<K, Collection<V>>> f12018a;
        @NullableDecl

        /* renamed from: b */
        K f12019b = null;
        @MonotonicNonNullDecl

        /* renamed from: c */
        Collection<V> f12020c = null;

        /* renamed from: d */
        Iterator<V> f12021d = C2752w.m16126f();

        AbstractC2671c() {
            AbstractC2666c.this = r1;
            this.f12018a = (Iterator<Map.Entry<K, V>>) r1.f12009d.entrySet().iterator();
        }

        /* renamed from: a */
        abstract T mo16329a(K k, V v);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12018a.hasNext() || this.f12021d.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f12021d.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f12018a.next();
                this.f12019b = next.getKey();
                Collection<V> value = next.getValue();
                this.f12020c = value;
                this.f12021d = value.iterator();
            }
            return mo16329a(this.f12019b, this.f12021d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f12021d.remove();
            if (this.f12020c.isEmpty()) {
                this.f12018a.remove();
            }
            AbstractC2666c.m16345m(AbstractC2666c.this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.b.c$d */
    /* loaded from: classes.dex */
    public class C2672d extends C2655a0.C2661d<K, Collection<V>> {

        /* renamed from: c.i.b.b.c$d$a */
        /* loaded from: classes.dex */
        public class C2673a implements Iterator<K> {
            @NullableDecl

            /* renamed from: a */
            Map.Entry<K, Collection<V>> f12024a;

            /* renamed from: b */
            final /* synthetic */ Iterator f12025b;

            C2673a(Iterator it) {
                C2672d.this = r1;
                this.f12025b = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f12025b.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.f12025b.next();
                this.f12024a = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                C2699h.m16287c(this.f12024a != null);
                Collection<V> value = this.f12024a.getValue();
                this.f12025b.remove();
                AbstractC2666c.this.f12010e -= value.size();
                value.clear();
                this.f12024a = null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2672d(Map<K, Collection<V>> map) {
            super(map);
            AbstractC2666c.this = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2752w.m16130b(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return m16353b().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(@NullableDecl Object obj) {
            return this == obj || m16353b().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return m16353b().keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new C2673a(m16353b().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int i;
            Collection<V> remove = m16353b().remove(obj);
            if (remove != null) {
                i = remove.size();
                remove.clear();
                AbstractC2666c.this.f12010e -= i;
            } else {
                i = 0;
            }
            return i > 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.b.b.c$e */
    /* loaded from: classes.dex */
    public class C2674e extends AbstractC2666c<K, V>.C2677h implements NavigableMap<K, Collection<V>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2674e(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
            AbstractC2666c.this = r1;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> ceilingEntry(K k) {
            Map.Entry<K, Collection<V>> ceilingEntry = mo16315h().ceilingEntry(k);
            if (ceilingEntry == null) {
                return null;
            }
            return m16332e(ceilingEntry);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k) {
            return mo16315h().ceilingKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new C2674e(mo16315h().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> firstEntry = mo16315h().firstEntry();
            if (firstEntry == null) {
                return null;
            }
            return m16332e(firstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> floorEntry(K k) {
            Map.Entry<K, Collection<V>> floorEntry = mo16315h().floorEntry(k);
            if (floorEntry == null) {
                return null;
            }
            return m16332e(floorEntry);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k) {
            return mo16315h().floorKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k, boolean z) {
            return new C2674e(mo16315h().headMap(k, z));
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> higherEntry(K k) {
            Map.Entry<K, Collection<V>> higherEntry = mo16315h().higherEntry(k);
            if (higherEntry == null) {
                return null;
            }
            return m16332e(higherEntry);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k) {
            return mo16315h().higherKey(k);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2666c.C2677h
        /* renamed from: i */
        public NavigableSet<K> mo16317f() {
            return new C2675f(mo16315h());
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2666c.C2677h, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: j */
        public NavigableMap<K, Collection<V>> headMap(K k) {
            return headMap(k, false);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2666c.C2677h, p063c.p118i.p182b.p184b.AbstractC2666c.C2668b, java.util.AbstractMap, java.util.Map
        /* renamed from: k */
        public NavigableSet<K> keySet() {
            return (NavigableSet) super.keySet();
        }

        /* renamed from: l */
        Map.Entry<K, Collection<V>> m16325l(Iterator<Map.Entry<K, Collection<V>>> it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = it.next();
            Collection<V> mo16293o = AbstractC2666c.this.mo16293o();
            mo16293o.addAll(next.getValue());
            it.remove();
            return C2655a0.m16363c(next.getKey(), AbstractC2666c.this.mo16338u(mo16293o));
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> lastEntry = mo16315h().lastEntry();
            if (lastEntry == null) {
                return null;
            }
            return m16332e(lastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lowerEntry(K k) {
            Map.Entry<K, Collection<V>> lowerEntry = mo16315h().lowerEntry(k);
            if (lowerEntry == null) {
                return null;
            }
            return m16332e(lowerEntry);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k) {
            return mo16315h().lowerKey(k);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2666c.C2677h
        /* renamed from: m */
        public NavigableMap<K, Collection<V>> mo16315h() {
            return (NavigableMap) super.mo16315h();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2666c.C2677h, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: n */
        public NavigableMap<K, Collection<V>> subMap(K k, K k2) {
            return subMap(k, true, k2, false);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return keySet();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2666c.C2677h, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: o */
        public NavigableMap<K, Collection<V>> tailMap(K k) {
            return tailMap(k, true);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return m16325l(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return m16325l(descendingMap().entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K k, boolean z, K k2, boolean z2) {
            return new C2674e(mo16315h().subMap(k, z, k2, z2));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K k, boolean z) {
            return new C2674e(mo16315h().tailMap(k, z));
        }
    }

    /* renamed from: c.i.b.b.c$f */
    /* loaded from: classes.dex */
    public class C2675f extends AbstractC2666c<K, V>.C2678i implements NavigableSet<K> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2675f(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
            AbstractC2666c.this = r1;
        }

        @Override // java.util.NavigableSet
        public K ceiling(K k) {
            return mo16314c().ceilingKey(k);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2666c.C2678i, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: d */
        public NavigableSet<K> headSet(K k) {
            return headSet(k, false);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return new C2675f(mo16314c().descendingMap());
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2666c.C2678i
        /* renamed from: e */
        public NavigableMap<K, Collection<V>> mo16314c() {
            return (NavigableMap) super.mo16314c();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2666c.C2678i, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: f */
        public NavigableSet<K> subSet(K k, K k2) {
            return subSet(k, true, k2, false);
        }

        @Override // java.util.NavigableSet
        public K floor(K k) {
            return mo16314c().floorKey(k);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2666c.C2678i, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: g */
        public NavigableSet<K> tailSet(K k) {
            return tailSet(k, true);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K k, boolean z) {
            return new C2675f(mo16314c().headMap(k, z));
        }

        @Override // java.util.NavigableSet
        public K higher(K k) {
            return mo16314c().higherKey(k);
        }

        @Override // java.util.NavigableSet
        public K lower(K k) {
            return mo16314c().lowerKey(k);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            return (K) C2752w.m16124h(iterator());
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            return (K) C2752w.m16124h(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K k, boolean z, K k2, boolean z2) {
            return new C2675f(mo16314c().subMap(k, z, k2, z2));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K k, boolean z) {
            return new C2675f(mo16314c().tailMap(k, z));
        }
    }

    /* renamed from: c.i.b.b.c$g */
    /* loaded from: classes.dex */
    public class C2676g extends AbstractC2666c<K, V>.C2681k implements RandomAccess {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2676g(@NullableDecl K k, List<V> list, @NullableDecl AbstractC2666c<K, V>.C2679j c2679j) {
            super(k, list, c2679j);
            AbstractC2666c.this = r1;
        }
    }

    /* renamed from: c.i.b.b.c$h */
    /* loaded from: classes.dex */
    public class C2677h extends AbstractC2666c<K, V>.C2668b implements SortedMap<K, Collection<V>> {
        @MonotonicNonNullDecl

        /* renamed from: e */
        SortedSet<K> f12030e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2677h(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
            AbstractC2666c.this = r1;
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return mo16315h().comparator();
        }

        /* renamed from: f */
        SortedSet<K> mo16317f() {
            return new C2678i(mo16315h());
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return mo16315h().firstKey();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2666c.C2668b, java.util.AbstractMap, java.util.Map
        /* renamed from: g */
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.f12030e;
            if (sortedSet == null) {
                SortedSet<K> mo16317f = mo16317f();
                this.f12030e = mo16317f;
                return mo16317f;
            }
            return sortedSet;
        }

        /* renamed from: h */
        SortedMap<K, Collection<V>> mo16315h() {
            return (SortedMap) this.f12012c;
        }

        public SortedMap<K, Collection<V>> headMap(K k) {
            return new C2677h(mo16315h().headMap(k));
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return mo16315h().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k, K k2) {
            return new C2677h(mo16315h().subMap(k, k2));
        }

        public SortedMap<K, Collection<V>> tailMap(K k) {
            return new C2677h(mo16315h().tailMap(k));
        }
    }

    /* renamed from: c.i.b.b.c$i */
    /* loaded from: classes.dex */
    public class C2678i extends AbstractC2666c<K, V>.C2672d implements SortedSet<K> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2678i(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
            AbstractC2666c.this = r1;
        }

        /* renamed from: c */
        SortedMap<K, Collection<V>> mo16314c() {
            return (SortedMap) super.m16353b();
        }

        @Override // java.util.SortedSet
        public Comparator<? super K> comparator() {
            return mo16314c().comparator();
        }

        @Override // java.util.SortedSet
        public K first() {
            return mo16314c().firstKey();
        }

        public SortedSet<K> headSet(K k) {
            return new C2678i(mo16314c().headMap(k));
        }

        @Override // java.util.SortedSet
        public K last() {
            return mo16314c().lastKey();
        }

        public SortedSet<K> subSet(K k, K k2) {
            return new C2678i(mo16314c().subMap(k, k2));
        }

        public SortedSet<K> tailSet(K k) {
            return new C2678i(mo16314c().tailMap(k));
        }
    }

    /* renamed from: c.i.b.b.c$j */
    /* loaded from: classes.dex */
    public class C2679j extends AbstractCollection<V> {
        @NullableDecl

        /* renamed from: a */
        final K f12033a;

        /* renamed from: b */
        Collection<V> f12034b;
        @NullableDecl

        /* renamed from: c */
        final AbstractC2666c<K, V>.C2679j f12035c;
        @NullableDecl

        /* renamed from: d */
        final Collection<V> f12036d;

        /* renamed from: c.i.b.b.c$j$a */
        /* loaded from: classes.dex */
        public class C2680a implements Iterator<V> {

            /* renamed from: a */
            final Iterator<V> f12038a;

            /* renamed from: b */
            final Collection<V> f12039b;

            C2680a() {
                C2679j.this = r1;
                Collection<V> collection = r1.f12034b;
                this.f12039b = collection;
                this.f12038a = AbstractC2666c.m16340s(collection);
            }

            C2680a(Iterator<V> it) {
                C2679j.this = r1;
                this.f12039b = r1.f12034b;
                this.f12038a = it;
            }

            /* renamed from: a */
            Iterator<V> m16307a() {
                m16306b();
                return this.f12038a;
            }

            /* renamed from: b */
            void m16306b() {
                C2679j.this.m16309f();
                if (C2679j.this.f12034b == this.f12039b) {
                    return;
                }
                throw new ConcurrentModificationException();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                m16306b();
                return this.f12038a.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                m16306b();
                return this.f12038a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f12038a.remove();
                AbstractC2666c.m16345m(AbstractC2666c.this);
                C2679j.this.m16308g();
            }
        }

        C2679j(@NullableDecl K k, Collection<V> collection, @NullableDecl AbstractC2666c<K, V>.C2679j c2679j) {
            AbstractC2666c.this = r1;
            this.f12033a = k;
            this.f12034b = collection;
            this.f12035c = c2679j;
            this.f12036d = c2679j == null ? null : c2679j.m16311d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(V v) {
            m16309f();
            boolean isEmpty = this.f12034b.isEmpty();
            boolean add = this.f12034b.add(v);
            if (add) {
                AbstractC2666c.m16346l(AbstractC2666c.this);
                if (isEmpty) {
                    m16313b();
                }
            }
            return add;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean addAll = this.f12034b.addAll(collection);
            if (addAll) {
                int size2 = this.f12034b.size();
                AbstractC2666c.this.f12010e += size2 - size;
                if (size == 0) {
                    m16313b();
                }
            }
            return addAll;
        }

        /* renamed from: b */
        void m16313b() {
            AbstractC2666c<K, V>.C2679j c2679j = this.f12035c;
            if (c2679j != null) {
                c2679j.m16313b();
            } else {
                AbstractC2666c.this.f12009d.put(this.f12033a, this.f12034b);
            }
        }

        /* renamed from: c */
        AbstractC2666c<K, V>.C2679j m16312c() {
            return this.f12035c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f12034b.clear();
            AbstractC2666c.this.f12010e -= size;
            m16308g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            m16309f();
            return this.f12034b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            m16309f();
            return this.f12034b.containsAll(collection);
        }

        /* renamed from: d */
        Collection<V> m16311d() {
            return this.f12034b;
        }

        /* renamed from: e */
        K m16310e() {
            return this.f12033a;
        }

        @Override // java.util.Collection
        public boolean equals(@NullableDecl Object obj) {
            if (obj == this) {
                return true;
            }
            m16309f();
            return this.f12034b.equals(obj);
        }

        /* renamed from: f */
        void m16309f() {
            Collection<V> collection;
            AbstractC2666c<K, V>.C2679j c2679j = this.f12035c;
            if (c2679j != null) {
                c2679j.m16309f();
                if (this.f12035c.m16311d() != this.f12036d) {
                    throw new ConcurrentModificationException();
                }
            } else if (!this.f12034b.isEmpty() || (collection = (Collection) AbstractC2666c.this.f12009d.get(this.f12033a)) == null) {
            } else {
                this.f12034b = collection;
            }
        }

        /* renamed from: g */
        void m16308g() {
            AbstractC2666c<K, V>.C2679j c2679j = this.f12035c;
            if (c2679j != null) {
                c2679j.m16308g();
            } else if (!this.f12034b.isEmpty()) {
            } else {
                AbstractC2666c.this.f12009d.remove(this.f12033a);
            }
        }

        @Override // java.util.Collection
        public int hashCode() {
            m16309f();
            return this.f12034b.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            m16309f();
            return new C2680a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            m16309f();
            boolean remove = this.f12034b.remove(obj);
            if (remove) {
                AbstractC2666c.m16345m(AbstractC2666c.this);
                m16308g();
            }
            return remove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean removeAll = this.f12034b.removeAll(collection);
            if (removeAll) {
                int size2 = this.f12034b.size();
                AbstractC2666c.this.f12010e += size2 - size;
                m16308g();
            }
            return removeAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            C2645g.m16386i(collection);
            int size = size();
            boolean retainAll = this.f12034b.retainAll(collection);
            if (retainAll) {
                int size2 = this.f12034b.size();
                AbstractC2666c.this.f12010e += size2 - size;
                m16308g();
            }
            return retainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            m16309f();
            return this.f12034b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            m16309f();
            return this.f12034b.toString();
        }
    }

    /* renamed from: c.i.b.b.c$k */
    /* loaded from: classes.dex */
    public class C2681k extends AbstractC2666c<K, V>.C2679j implements List<V> {

        /* renamed from: c.i.b.b.c$k$a */
        /* loaded from: classes.dex */
        private class C2682a extends AbstractC2666c<K, V>.C2679j.C2680a implements ListIterator<V> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C2682a() {
                super();
                C2681k.this = r1;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2682a(int i) {
                super(r2.m16305h().listIterator(i));
                C2681k.this = r2;
            }

            /* renamed from: c */
            private ListIterator<V> m16304c() {
                return (ListIterator) m16307a();
            }

            @Override // java.util.ListIterator
            public void add(V v) {
                boolean isEmpty = C2681k.this.isEmpty();
                m16304c().add(v);
                AbstractC2666c.m16346l(AbstractC2666c.this);
                if (isEmpty) {
                    C2681k.this.m16313b();
                }
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return m16304c().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return m16304c().nextIndex();
            }

            @Override // java.util.ListIterator
            public V previous() {
                return m16304c().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return m16304c().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(V v) {
                m16304c().set(v);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2681k(@NullableDecl K k, List<V> list, @NullableDecl AbstractC2666c<K, V>.C2679j c2679j) {
            super(k, list, c2679j);
            AbstractC2666c.this = r1;
        }

        @Override // java.util.List
        public void add(int i, V v) {
            m16309f();
            boolean isEmpty = m16311d().isEmpty();
            m16305h().add(i, v);
            AbstractC2666c.m16346l(AbstractC2666c.this);
            if (isEmpty) {
                m16313b();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean addAll = m16305h().addAll(i, collection);
            if (addAll) {
                int size2 = m16311d().size();
                AbstractC2666c.this.f12010e += size2 - size;
                if (size == 0) {
                    m16313b();
                }
            }
            return addAll;
        }

        @Override // java.util.List
        public V get(int i) {
            m16309f();
            return m16305h().get(i);
        }

        /* renamed from: h */
        List<V> m16305h() {
            return (List) m16311d();
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            m16309f();
            return m16305h().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            m16309f();
            return m16305h().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            m16309f();
            return new C2682a();
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int i) {
            m16309f();
            return new C2682a(i);
        }

        @Override // java.util.List
        public V remove(int i) {
            m16309f();
            V remove = m16305h().remove(i);
            AbstractC2666c.m16345m(AbstractC2666c.this);
            m16308g();
            return remove;
        }

        @Override // java.util.List
        public V set(int i, V v) {
            m16309f();
            return m16305h().set(i, v);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public List<V> subList(int i, int i2) {
            m16309f();
            return AbstractC2666c.this.m16336w(m16310e(), m16305h().subList(i, i2), m16312c() == null ? this : m16312c());
        }
    }

    public AbstractC2666c(Map<K, Collection<V>> map) {
        C2645g.m16391d(map.isEmpty());
        this.f12009d = map;
    }

    /* renamed from: l */
    static /* synthetic */ int m16346l(AbstractC2666c abstractC2666c) {
        int i = abstractC2666c.f12010e;
        abstractC2666c.f12010e = i + 1;
        return i;
    }

    /* renamed from: m */
    static /* synthetic */ int m16345m(AbstractC2666c abstractC2666c) {
        int i = abstractC2666c.f12010e;
        abstractC2666c.f12010e = i - 1;
        return i;
    }

    /* renamed from: s */
    public static <E> Iterator<E> m16340s(Collection<E> collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* renamed from: t */
    public void m16339t(Object obj) {
        Collection collection = (Collection) C2655a0.m16358h(this.f12009d, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f12010e -= size;
        }
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2665b0
    public void clear() {
        for (Collection<V> collection : this.f12009d.values()) {
            collection.clear();
        }
        this.f12009d.clear();
        this.f12010e = 0;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2691e
    /* renamed from: e */
    Collection<V> mo16157e() {
        return new AbstractC2691e.C2692a();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2691e
    /* renamed from: g */
    Iterator<V> mo16156g() {
        return new C2667a();
    }

    /* renamed from: o */
    abstract Collection<V> mo16293o();

    /* renamed from: p */
    Collection<V> m16343p(@NullableDecl K k) {
        return mo16293o();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2665b0
    public boolean put(@NullableDecl K k, @NullableDecl V v) {
        Collection<V> collection = this.f12009d.get(k);
        if (collection != null) {
            if (!collection.add(v)) {
                return false;
            }
            this.f12010e++;
            return true;
        }
        Collection<V> m16343p = m16343p(k);
        if (!m16343p.add(v)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f12010e++;
        this.f12009d.put(k, m16343p);
        return true;
    }

    /* renamed from: q */
    public final Map<K, Collection<V>> m16342q() {
        Map<K, Collection<V>> map = this.f12009d;
        return map instanceof NavigableMap ? new C2674e((NavigableMap) this.f12009d) : map instanceof SortedMap ? new C2677h((SortedMap) this.f12009d) : new C2668b(this.f12009d);
    }

    /* renamed from: r */
    public final Set<K> m16341r() {
        Map<K, Collection<V>> map = this.f12009d;
        return map instanceof NavigableMap ? new C2675f((NavigableMap) this.f12009d) : map instanceof SortedMap ? new C2678i((SortedMap) this.f12009d) : new C2672d(this.f12009d);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2665b0
    public int size() {
        return this.f12010e;
    }

    /* renamed from: u */
    abstract <E> Collection<E> mo16338u(Collection<E> collection);

    /* renamed from: v */
    abstract Collection<V> mo16337v(@NullableDecl K k, Collection<V> collection);

    @Override // p063c.p118i.p182b.p184b.AbstractC2691e, p063c.p118i.p182b.p184b.AbstractC2665b0
    public Collection<V> values() {
        return super.values();
    }

    /* renamed from: w */
    public final List<V> m16336w(@NullableDecl K k, List<V> list, @NullableDecl AbstractC2666c<K, V>.C2679j c2679j) {
        return list instanceof RandomAccess ? new C2676g(k, list, c2679j) : new C2681k(k, list, c2679j);
    }
}
