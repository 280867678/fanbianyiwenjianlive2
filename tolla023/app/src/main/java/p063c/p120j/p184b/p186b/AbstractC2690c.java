package p063c.p120j.p184b.p186b;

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
import p063c.p120j.p184b.p185a.C2669g;
import p063c.p120j.p184b.p186b.AbstractC2715e;
import p063c.p120j.p184b.p186b.C2679a0;

/* renamed from: c.j.b.b.c */
/* loaded from: classes.dex */
public abstract class AbstractC2690c<K, V> extends AbstractC2715e<K, V> implements Serializable {

    /* renamed from: d */
    private transient Map<K, Collection<V>> f12037d;

    /* renamed from: e */
    private transient int f12038e;

    /* renamed from: c.j.b.b.c$a */
    /* loaded from: classes.dex */
    class C2691a extends AbstractC2690c<K, V>.AbstractC2695c<V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2691a() {
            super();
            AbstractC2690c.this = r1;
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2690c.AbstractC2695c
        /* renamed from: a */
        V mo17336a(K k, V v) {
            return v;
        }
    }

    /* renamed from: c.j.b.b.c$b */
    /* loaded from: classes.dex */
    public class C2692b extends C2679a0.AbstractC2687f<K, Collection<V>> {

        /* renamed from: c */
        final transient Map<K, Collection<V>> f12040c;

        /* renamed from: c.j.b.b.c$b$a */
        /* loaded from: classes.dex */
        class C2693a extends C2679a0.AbstractC2684c<K, Collection<V>> {
            C2693a() {
                C2692b.this = r1;
            }

            @Override // p063c.p120j.p184b.p186b.C2679a0.AbstractC2684c
            /* renamed from: b */
            Map<K, Collection<V>> mo17338b() {
                return C2692b.this;
            }

            @Override // p063c.p120j.p184b.p186b.C2679a0.AbstractC2684c, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return C2725i.m17288b(C2692b.this.f12040c.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return new C2694b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                AbstractC2690c.this.m17346t(((Map.Entry) obj).getKey());
                return true;
            }
        }

        /* renamed from: c.j.b.b.c$b$b */
        /* loaded from: classes.dex */
        class C2694b implements Iterator<Map.Entry<K, Collection<V>>> {

            /* renamed from: a */
            final Iterator<Map.Entry<K, Collection<V>>> f12043a;
            @NullableDecl

            /* renamed from: b */
            Collection<V> f12044b;

            C2694b() {
                C2692b.this = r1;
                this.f12043a = r1.f12040c.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* renamed from: a */
            public Map.Entry<K, Collection<V>> next() {
                Map.Entry<K, Collection<V>> next = this.f12043a.next();
                this.f12044b = next.getValue();
                return C2692b.this.m17339e(next);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f12043a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                C2723h.m17294c(this.f12044b != null);
                this.f12043a.remove();
                AbstractC2690c.this.f12038e -= this.f12044b.size();
                this.f12044b.clear();
                this.f12044b = null;
            }
        }

        C2692b(Map<K, Collection<V>> map) {
            AbstractC2690c.this = r1;
            this.f12040c = map;
        }

        @Override // p063c.p120j.p184b.p186b.C2679a0.AbstractC2687f
        /* renamed from: a */
        protected Set<Map.Entry<K, Collection<V>>> mo17342a() {
            return new C2693a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: c */
        public Collection<V> get(Object obj) {
            Collection<V> collection = (Collection) C2679a0.m17366g(this.f12040c, obj);
            if (collection == null) {
                return null;
            }
            return AbstractC2690c.this.mo17344v(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f12040c == AbstractC2690c.this.f12037d) {
                AbstractC2690c.this.clear();
            } else {
                C2776w.m17137b(new C2694b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return C2679a0.m17367f(this.f12040c, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: d */
        public Collection<V> remove(Object obj) {
            Collection<V> remove = this.f12040c.remove(obj);
            if (remove == null) {
                return null;
            }
            Collection<V> mo17300o = AbstractC2690c.this.mo17300o();
            mo17300o.addAll(remove);
            AbstractC2690c.this.f12038e -= remove.size();
            remove.clear();
            return mo17300o;
        }

        /* renamed from: e */
        Map.Entry<K, Collection<V>> m17339e(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return C2679a0.m17370c(key, AbstractC2690c.this.mo17344v(key, entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(@NullableDecl Object obj) {
            return this == obj || this.f12040c.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f12040c.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return AbstractC2690c.this.m17303f();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f12040c.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f12040c.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.b.b.c$c */
    /* loaded from: classes.dex */
    public abstract class AbstractC2695c<T> implements Iterator<T> {

        /* renamed from: a */
        final Iterator<Map.Entry<K, Collection<V>>> f12046a;
        @NullableDecl

        /* renamed from: b */
        K f12047b = null;
        @MonotonicNonNullDecl

        /* renamed from: c */
        Collection<V> f12048c = null;

        /* renamed from: d */
        Iterator<V> f12049d = C2776w.m17133f();

        AbstractC2695c() {
            AbstractC2690c.this = r1;
            this.f12046a = (Iterator<Map.Entry<K, V>>) r1.f12037d.entrySet().iterator();
        }

        /* renamed from: a */
        abstract T mo17336a(K k, V v);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12046a.hasNext() || this.f12049d.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f12049d.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f12046a.next();
                this.f12047b = next.getKey();
                Collection<V> value = next.getValue();
                this.f12048c = value;
                this.f12049d = value.iterator();
            }
            return mo17336a(this.f12047b, this.f12049d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f12049d.remove();
            if (this.f12048c.isEmpty()) {
                this.f12046a.remove();
            }
            AbstractC2690c.m17352m(AbstractC2690c.this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.b.b.c$d */
    /* loaded from: classes.dex */
    public class C2696d extends C2679a0.C2685d<K, Collection<V>> {

        /* renamed from: c.j.b.b.c$d$a */
        /* loaded from: classes.dex */
        public class C2697a implements Iterator<K> {
            @NullableDecl

            /* renamed from: a */
            Map.Entry<K, Collection<V>> f12052a;

            /* renamed from: b */
            final /* synthetic */ Iterator f12053b;

            C2697a(Iterator it) {
                C2696d.this = r1;
                this.f12053b = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f12053b.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.f12053b.next();
                this.f12052a = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                C2723h.m17294c(this.f12052a != null);
                Collection<V> value = this.f12052a.getValue();
                this.f12053b.remove();
                AbstractC2690c.this.f12038e -= value.size();
                value.clear();
                this.f12052a = null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2696d(Map<K, Collection<V>> map) {
            super(map);
            AbstractC2690c.this = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2776w.m17137b(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return m17360b().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(@NullableDecl Object obj) {
            return this == obj || m17360b().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return m17360b().keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new C2697a(m17360b().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int i;
            Collection<V> remove = m17360b().remove(obj);
            if (remove != null) {
                i = remove.size();
                remove.clear();
                AbstractC2690c.this.f12038e -= i;
            } else {
                i = 0;
            }
            return i > 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.b.b.c$e */
    /* loaded from: classes.dex */
    public class C2698e extends AbstractC2690c<K, V>.C2701h implements NavigableMap<K, Collection<V>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2698e(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
            AbstractC2690c.this = r1;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> ceilingEntry(K k) {
            Map.Entry<K, Collection<V>> ceilingEntry = mo17322h().ceilingEntry(k);
            if (ceilingEntry == null) {
                return null;
            }
            return m17339e(ceilingEntry);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k) {
            return mo17322h().ceilingKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new C2698e(mo17322h().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> firstEntry = mo17322h().firstEntry();
            if (firstEntry == null) {
                return null;
            }
            return m17339e(firstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> floorEntry(K k) {
            Map.Entry<K, Collection<V>> floorEntry = mo17322h().floorEntry(k);
            if (floorEntry == null) {
                return null;
            }
            return m17339e(floorEntry);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k) {
            return mo17322h().floorKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k, boolean z) {
            return new C2698e(mo17322h().headMap(k, z));
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> higherEntry(K k) {
            Map.Entry<K, Collection<V>> higherEntry = mo17322h().higherEntry(k);
            if (higherEntry == null) {
                return null;
            }
            return m17339e(higherEntry);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k) {
            return mo17322h().higherKey(k);
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2690c.C2701h
        /* renamed from: i */
        public NavigableSet<K> mo17324f() {
            return new C2699f(mo17322h());
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2690c.C2701h, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: j */
        public NavigableMap<K, Collection<V>> headMap(K k) {
            return headMap(k, false);
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2690c.C2701h, p063c.p120j.p184b.p186b.AbstractC2690c.C2692b, java.util.AbstractMap, java.util.Map
        /* renamed from: k */
        public NavigableSet<K> keySet() {
            return (NavigableSet) super.keySet();
        }

        /* renamed from: l */
        Map.Entry<K, Collection<V>> m17332l(Iterator<Map.Entry<K, Collection<V>>> it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = it.next();
            Collection<V> mo17300o = AbstractC2690c.this.mo17300o();
            mo17300o.addAll(next.getValue());
            it.remove();
            return C2679a0.m17370c(next.getKey(), AbstractC2690c.this.mo17345u(mo17300o));
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> lastEntry = mo17322h().lastEntry();
            if (lastEntry == null) {
                return null;
            }
            return m17339e(lastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lowerEntry(K k) {
            Map.Entry<K, Collection<V>> lowerEntry = mo17322h().lowerEntry(k);
            if (lowerEntry == null) {
                return null;
            }
            return m17339e(lowerEntry);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k) {
            return mo17322h().lowerKey(k);
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2690c.C2701h
        /* renamed from: m */
        public NavigableMap<K, Collection<V>> mo17322h() {
            return (NavigableMap) super.mo17322h();
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2690c.C2701h, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: n */
        public NavigableMap<K, Collection<V>> subMap(K k, K k2) {
            return subMap(k, true, k2, false);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return keySet();
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2690c.C2701h, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: o */
        public NavigableMap<K, Collection<V>> tailMap(K k) {
            return tailMap(k, true);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return m17332l(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return m17332l(descendingMap().entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K k, boolean z, K k2, boolean z2) {
            return new C2698e(mo17322h().subMap(k, z, k2, z2));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K k, boolean z) {
            return new C2698e(mo17322h().tailMap(k, z));
        }
    }

    /* renamed from: c.j.b.b.c$f */
    /* loaded from: classes.dex */
    public class C2699f extends AbstractC2690c<K, V>.C2702i implements NavigableSet<K> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2699f(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
            AbstractC2690c.this = r1;
        }

        @Override // java.util.NavigableSet
        public K ceiling(K k) {
            return mo17321c().ceilingKey(k);
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2690c.C2702i, java.util.SortedSet, java.util.NavigableSet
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
            return new C2699f(mo17321c().descendingMap());
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2690c.C2702i
        /* renamed from: e */
        public NavigableMap<K, Collection<V>> mo17321c() {
            return (NavigableMap) super.mo17321c();
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2690c.C2702i, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: f */
        public NavigableSet<K> subSet(K k, K k2) {
            return subSet(k, true, k2, false);
        }

        @Override // java.util.NavigableSet
        public K floor(K k) {
            return mo17321c().floorKey(k);
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2690c.C2702i, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: g */
        public NavigableSet<K> tailSet(K k) {
            return tailSet(k, true);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K k, boolean z) {
            return new C2699f(mo17321c().headMap(k, z));
        }

        @Override // java.util.NavigableSet
        public K higher(K k) {
            return mo17321c().higherKey(k);
        }

        @Override // java.util.NavigableSet
        public K lower(K k) {
            return mo17321c().lowerKey(k);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            return (K) C2776w.m17131h(iterator());
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            return (K) C2776w.m17131h(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K k, boolean z, K k2, boolean z2) {
            return new C2699f(mo17321c().subMap(k, z, k2, z2));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K k, boolean z) {
            return new C2699f(mo17321c().tailMap(k, z));
        }
    }

    /* renamed from: c.j.b.b.c$g */
    /* loaded from: classes.dex */
    public class C2700g extends AbstractC2690c<K, V>.C2705k implements RandomAccess {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2700g(@NullableDecl K k, List<V> list, @NullableDecl AbstractC2690c<K, V>.C2703j c2703j) {
            super(k, list, c2703j);
            AbstractC2690c.this = r1;
        }
    }

    /* renamed from: c.j.b.b.c$h */
    /* loaded from: classes.dex */
    public class C2701h extends AbstractC2690c<K, V>.C2692b implements SortedMap<K, Collection<V>> {
        @MonotonicNonNullDecl

        /* renamed from: e */
        SortedSet<K> f12058e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2701h(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
            AbstractC2690c.this = r1;
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return mo17322h().comparator();
        }

        /* renamed from: f */
        SortedSet<K> mo17324f() {
            return new C2702i(mo17322h());
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return mo17322h().firstKey();
        }

        @Override // p063c.p120j.p184b.p186b.AbstractC2690c.C2692b, java.util.AbstractMap, java.util.Map
        /* renamed from: g */
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.f12058e;
            if (sortedSet == null) {
                SortedSet<K> mo17324f = mo17324f();
                this.f12058e = mo17324f;
                return mo17324f;
            }
            return sortedSet;
        }

        /* renamed from: h */
        SortedMap<K, Collection<V>> mo17322h() {
            return (SortedMap) this.f12040c;
        }

        public SortedMap<K, Collection<V>> headMap(K k) {
            return new C2701h(mo17322h().headMap(k));
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return mo17322h().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k, K k2) {
            return new C2701h(mo17322h().subMap(k, k2));
        }

        public SortedMap<K, Collection<V>> tailMap(K k) {
            return new C2701h(mo17322h().tailMap(k));
        }
    }

    /* renamed from: c.j.b.b.c$i */
    /* loaded from: classes.dex */
    public class C2702i extends AbstractC2690c<K, V>.C2696d implements SortedSet<K> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2702i(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
            AbstractC2690c.this = r1;
        }

        /* renamed from: c */
        SortedMap<K, Collection<V>> mo17321c() {
            return (SortedMap) super.m17360b();
        }

        @Override // java.util.SortedSet
        public Comparator<? super K> comparator() {
            return mo17321c().comparator();
        }

        @Override // java.util.SortedSet
        public K first() {
            return mo17321c().firstKey();
        }

        public SortedSet<K> headSet(K k) {
            return new C2702i(mo17321c().headMap(k));
        }

        @Override // java.util.SortedSet
        public K last() {
            return mo17321c().lastKey();
        }

        public SortedSet<K> subSet(K k, K k2) {
            return new C2702i(mo17321c().subMap(k, k2));
        }

        public SortedSet<K> tailSet(K k) {
            return new C2702i(mo17321c().tailMap(k));
        }
    }

    /* renamed from: c.j.b.b.c$j */
    /* loaded from: classes.dex */
    public class C2703j extends AbstractCollection<V> {
        @NullableDecl

        /* renamed from: a */
        final K f12061a;

        /* renamed from: b */
        Collection<V> f12062b;
        @NullableDecl

        /* renamed from: c */
        final AbstractC2690c<K, V>.C2703j f12063c;
        @NullableDecl

        /* renamed from: d */
        final Collection<V> f12064d;

        /* renamed from: c.j.b.b.c$j$a */
        /* loaded from: classes.dex */
        public class C2704a implements Iterator<V> {

            /* renamed from: a */
            final Iterator<V> f12066a;

            /* renamed from: b */
            final Collection<V> f12067b;

            C2704a() {
                C2703j.this = r1;
                Collection<V> collection = r1.f12062b;
                this.f12067b = collection;
                this.f12066a = AbstractC2690c.m17347s(collection);
            }

            C2704a(Iterator<V> it) {
                C2703j.this = r1;
                this.f12067b = r1.f12062b;
                this.f12066a = it;
            }

            /* renamed from: a */
            Iterator<V> m17314a() {
                m17313b();
                return this.f12066a;
            }

            /* renamed from: b */
            void m17313b() {
                C2703j.this.m17316f();
                if (C2703j.this.f12062b == this.f12067b) {
                    return;
                }
                throw new ConcurrentModificationException();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                m17313b();
                return this.f12066a.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                m17313b();
                return this.f12066a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f12066a.remove();
                AbstractC2690c.m17352m(AbstractC2690c.this);
                C2703j.this.m17315g();
            }
        }

        C2703j(@NullableDecl K k, Collection<V> collection, @NullableDecl AbstractC2690c<K, V>.C2703j c2703j) {
            AbstractC2690c.this = r1;
            this.f12061a = k;
            this.f12062b = collection;
            this.f12063c = c2703j;
            this.f12064d = c2703j == null ? null : c2703j.m17318d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(V v) {
            m17316f();
            boolean isEmpty = this.f12062b.isEmpty();
            boolean add = this.f12062b.add(v);
            if (add) {
                AbstractC2690c.m17353l(AbstractC2690c.this);
                if (isEmpty) {
                    m17320b();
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
            boolean addAll = this.f12062b.addAll(collection);
            if (addAll) {
                int size2 = this.f12062b.size();
                AbstractC2690c.this.f12038e += size2 - size;
                if (size == 0) {
                    m17320b();
                }
            }
            return addAll;
        }

        /* renamed from: b */
        void m17320b() {
            AbstractC2690c<K, V>.C2703j c2703j = this.f12063c;
            if (c2703j != null) {
                c2703j.m17320b();
            } else {
                AbstractC2690c.this.f12037d.put(this.f12061a, this.f12062b);
            }
        }

        /* renamed from: c */
        AbstractC2690c<K, V>.C2703j m17319c() {
            return this.f12063c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f12062b.clear();
            AbstractC2690c.this.f12038e -= size;
            m17315g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            m17316f();
            return this.f12062b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            m17316f();
            return this.f12062b.containsAll(collection);
        }

        /* renamed from: d */
        Collection<V> m17318d() {
            return this.f12062b;
        }

        /* renamed from: e */
        K m17317e() {
            return this.f12061a;
        }

        @Override // java.util.Collection
        public boolean equals(@NullableDecl Object obj) {
            if (obj == this) {
                return true;
            }
            m17316f();
            return this.f12062b.equals(obj);
        }

        /* renamed from: f */
        void m17316f() {
            Collection<V> collection;
            AbstractC2690c<K, V>.C2703j c2703j = this.f12063c;
            if (c2703j != null) {
                c2703j.m17316f();
                if (this.f12063c.m17318d() != this.f12064d) {
                    throw new ConcurrentModificationException();
                }
            } else if (!this.f12062b.isEmpty() || (collection = (Collection) AbstractC2690c.this.f12037d.get(this.f12061a)) == null) {
            } else {
                this.f12062b = collection;
            }
        }

        /* renamed from: g */
        void m17315g() {
            AbstractC2690c<K, V>.C2703j c2703j = this.f12063c;
            if (c2703j != null) {
                c2703j.m17315g();
            } else if (!this.f12062b.isEmpty()) {
            } else {
                AbstractC2690c.this.f12037d.remove(this.f12061a);
            }
        }

        @Override // java.util.Collection
        public int hashCode() {
            m17316f();
            return this.f12062b.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            m17316f();
            return new C2704a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            m17316f();
            boolean remove = this.f12062b.remove(obj);
            if (remove) {
                AbstractC2690c.m17352m(AbstractC2690c.this);
                m17315g();
            }
            return remove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean removeAll = this.f12062b.removeAll(collection);
            if (removeAll) {
                int size2 = this.f12062b.size();
                AbstractC2690c.this.f12038e += size2 - size;
                m17315g();
            }
            return removeAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            C2669g.m17393i(collection);
            int size = size();
            boolean retainAll = this.f12062b.retainAll(collection);
            if (retainAll) {
                int size2 = this.f12062b.size();
                AbstractC2690c.this.f12038e += size2 - size;
                m17315g();
            }
            return retainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            m17316f();
            return this.f12062b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            m17316f();
            return this.f12062b.toString();
        }
    }

    /* renamed from: c.j.b.b.c$k */
    /* loaded from: classes.dex */
    public class C2705k extends AbstractC2690c<K, V>.C2703j implements List<V> {

        /* renamed from: c.j.b.b.c$k$a */
        /* loaded from: classes.dex */
        private class C2706a extends AbstractC2690c<K, V>.C2703j.C2704a implements ListIterator<V> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C2706a() {
                super();
                C2705k.this = r1;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2706a(int i) {
                super(r2.m17312h().listIterator(i));
                C2705k.this = r2;
            }

            /* renamed from: c */
            private ListIterator<V> m17311c() {
                return (ListIterator) m17314a();
            }

            @Override // java.util.ListIterator
            public void add(V v) {
                boolean isEmpty = C2705k.this.isEmpty();
                m17311c().add(v);
                AbstractC2690c.m17353l(AbstractC2690c.this);
                if (isEmpty) {
                    C2705k.this.m17320b();
                }
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return m17311c().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return m17311c().nextIndex();
            }

            @Override // java.util.ListIterator
            public V previous() {
                return m17311c().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return m17311c().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(V v) {
                m17311c().set(v);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2705k(@NullableDecl K k, List<V> list, @NullableDecl AbstractC2690c<K, V>.C2703j c2703j) {
            super(k, list, c2703j);
            AbstractC2690c.this = r1;
        }

        @Override // java.util.List
        public void add(int i, V v) {
            m17316f();
            boolean isEmpty = m17318d().isEmpty();
            m17312h().add(i, v);
            AbstractC2690c.m17353l(AbstractC2690c.this);
            if (isEmpty) {
                m17320b();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean addAll = m17312h().addAll(i, collection);
            if (addAll) {
                int size2 = m17318d().size();
                AbstractC2690c.this.f12038e += size2 - size;
                if (size == 0) {
                    m17320b();
                }
            }
            return addAll;
        }

        @Override // java.util.List
        public V get(int i) {
            m17316f();
            return m17312h().get(i);
        }

        /* renamed from: h */
        List<V> m17312h() {
            return (List) m17318d();
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            m17316f();
            return m17312h().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            m17316f();
            return m17312h().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            m17316f();
            return new C2706a();
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int i) {
            m17316f();
            return new C2706a(i);
        }

        @Override // java.util.List
        public V remove(int i) {
            m17316f();
            V remove = m17312h().remove(i);
            AbstractC2690c.m17352m(AbstractC2690c.this);
            m17315g();
            return remove;
        }

        @Override // java.util.List
        public V set(int i, V v) {
            m17316f();
            return m17312h().set(i, v);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public List<V> subList(int i, int i2) {
            m17316f();
            return AbstractC2690c.this.m17343w(m17317e(), m17312h().subList(i, i2), m17319c() == null ? this : m17319c());
        }
    }

    public AbstractC2690c(Map<K, Collection<V>> map) {
        C2669g.m17398d(map.isEmpty());
        this.f12037d = map;
    }

    /* renamed from: l */
    static /* synthetic */ int m17353l(AbstractC2690c abstractC2690c) {
        int i = abstractC2690c.f12038e;
        abstractC2690c.f12038e = i + 1;
        return i;
    }

    /* renamed from: m */
    static /* synthetic */ int m17352m(AbstractC2690c abstractC2690c) {
        int i = abstractC2690c.f12038e;
        abstractC2690c.f12038e = i - 1;
        return i;
    }

    /* renamed from: s */
    public static <E> Iterator<E> m17347s(Collection<E> collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* renamed from: t */
    public void m17346t(Object obj) {
        Collection collection = (Collection) C2679a0.m17365h(this.f12037d, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f12038e -= size;
        }
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2689b0
    public void clear() {
        for (Collection<V> collection : this.f12037d.values()) {
            collection.clear();
        }
        this.f12037d.clear();
        this.f12038e = 0;
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2715e
    /* renamed from: e */
    Collection<V> mo17164e() {
        return new AbstractC2715e.C2716a();
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2715e
    /* renamed from: g */
    Iterator<V> mo17163g() {
        return new C2691a();
    }

    /* renamed from: o */
    abstract Collection<V> mo17300o();

    /* renamed from: p */
    Collection<V> m17350p(@NullableDecl K k) {
        return mo17300o();
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2689b0
    public boolean put(@NullableDecl K k, @NullableDecl V v) {
        Collection<V> collection = this.f12037d.get(k);
        if (collection != null) {
            if (!collection.add(v)) {
                return false;
            }
            this.f12038e++;
            return true;
        }
        Collection<V> m17350p = m17350p(k);
        if (!m17350p.add(v)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f12038e++;
        this.f12037d.put(k, m17350p);
        return true;
    }

    /* renamed from: q */
    public final Map<K, Collection<V>> m17349q() {
        Map<K, Collection<V>> map = this.f12037d;
        return map instanceof NavigableMap ? new C2698e((NavigableMap) this.f12037d) : map instanceof SortedMap ? new C2701h((SortedMap) this.f12037d) : new C2692b(this.f12037d);
    }

    /* renamed from: r */
    public final Set<K> m17348r() {
        Map<K, Collection<V>> map = this.f12037d;
        return map instanceof NavigableMap ? new C2699f((NavigableMap) this.f12037d) : map instanceof SortedMap ? new C2702i((SortedMap) this.f12037d) : new C2696d(this.f12037d);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2689b0
    public int size() {
        return this.f12038e;
    }

    /* renamed from: u */
    abstract <E> Collection<E> mo17345u(Collection<E> collection);

    /* renamed from: v */
    abstract Collection<V> mo17344v(@NullableDecl K k, Collection<V> collection);

    @Override // p063c.p120j.p184b.p186b.AbstractC2715e, p063c.p120j.p184b.p186b.AbstractC2689b0
    public Collection<V> values() {
        return super.values();
    }

    /* renamed from: w */
    public final List<V> m17343w(@NullableDecl K k, List<V> list, @NullableDecl AbstractC2690c<K, V>.C2703j c2703j) {
        return list instanceof RandomAccess ? new C2700g(k, list, c2703j) : new C2705k(k, list, c2703j);
    }
}
