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
import p063c.p118i.p182b.p183a.C2627g;
import p063c.p118i.p182b.p184b.AbstractC2673e;
import p063c.p118i.p182b.p184b.C2637a0;

/* renamed from: c.i.b.b.c */
/* loaded from: classes.dex */
public abstract class AbstractC2648c<K, V> extends AbstractC2673e<K, V> implements Serializable {

    /* renamed from: d */
    private transient Map<K, Collection<V>> f12003d;

    /* renamed from: e */
    private transient int f12004e;

    /* renamed from: c.i.b.b.c$a */
    /* loaded from: classes.dex */
    class C2649a extends AbstractC2648c<K, V>.AbstractC2653c<V> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2649a() {
            super();
            AbstractC2648c.this = r1;
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2648c.AbstractC2653c
        /* renamed from: a */
        V mo9475a(K k, V v) {
            return v;
        }
    }

    /* renamed from: c.i.b.b.c$b */
    /* loaded from: classes.dex */
    public class C2650b extends C2637a0.AbstractC2645f<K, Collection<V>> {

        /* renamed from: c */
        final transient Map<K, Collection<V>> f12006c;

        /* renamed from: c.i.b.b.c$b$a */
        /* loaded from: classes.dex */
        class C2651a extends C2637a0.AbstractC2642c<K, Collection<V>> {
            C2651a() {
                C2650b.this = r1;
            }

            @Override // p063c.p118i.p182b.p184b.C2637a0.AbstractC2642c
            /* renamed from: b */
            Map<K, Collection<V>> mo9436b() {
                return C2650b.this;
            }

            @Override // p063c.p118i.p182b.p184b.C2637a0.AbstractC2642c, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return C2683i.m13197b(C2650b.this.f12006c.entrySet(), obj);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return new C2652b();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                AbstractC2648c.this.m13117t(((Map.Entry) obj).getKey());
                return true;
            }
        }

        /* renamed from: c.i.b.b.c$b$b */
        /* loaded from: classes.dex */
        class C2652b implements Iterator<Map.Entry<K, Collection<V>>> {

            /* renamed from: a */
            final Iterator<Map.Entry<K, Collection<V>>> f12009a;
            @NullableDecl

            /* renamed from: b */
            Collection<V> f12010b;

            C2652b() {
                C2650b.this = r1;
                this.f12009a = r1.f12006c.entrySet().iterator();
            }

            @Override // java.util.Iterator
            /* renamed from: a */
            public Map.Entry<K, Collection<V>> next() {
                Map.Entry<K, Collection<V>> next = this.f12009a.next();
                this.f12010b = next.getValue();
                return C2650b.this.mo9480e(next);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f12009a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                C2681h.m13191c(this.f12010b != null);
                this.f12009a.remove();
                AbstractC2648c.this.f12004e -= this.f12010b.size();
                this.f12010b.clear();
                this.f12010b = null;
            }
        }

        C2650b(Map<K, Collection<V>> map) {
            AbstractC2648c.this = r1;
            this.f12006c = map;
        }

        @Override // p063c.p118i.p182b.p184b.C2637a0.AbstractC2645f
        /* renamed from: a */
        protected Set<Map.Entry<K, Collection<V>>> mo9456a() {
            return new C2651a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: c */
        public Collection<V> get(Object obj) {
            Collection<V> collection = (Collection) C2637a0.m13093g(this.f12006c, obj);
            if (collection == null) {
                return null;
            }
            return AbstractC2648c.this.mo9464v(obj, collection);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            if (this.f12006c == AbstractC2648c.this.f12003d) {
                AbstractC2648c.this.clear();
            } else {
                C2734w.m13410b(new C2652b());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return C2637a0.m13092f(this.f12006c, obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: d */
        public Collection<V> remove(Object obj) {
            Collection<V> remove = this.f12006c.remove(obj);
            if (remove == null) {
                return null;
            }
            Collection<V> mo9470o = AbstractC2648c.this.mo9470o();
            mo9470o.addAll(remove);
            AbstractC2648c.this.f12004e -= remove.size();
            remove.clear();
            return mo9470o;
        }

        /* renamed from: e */
        Map.Entry<K, Collection<V>> mo9480e(Map.Entry<K, Collection<V>> entry) {
            K key = entry.getKey();
            return C2637a0.m13089c(key, AbstractC2648c.this.mo9464v(key, entry.getValue()));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(@NullableDecl Object obj) {
            return this == obj || this.f12006c.equals(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.f12006c.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return AbstractC2648c.this.mo9616f();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f12006c.size();
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return this.f12006c.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.b.c$c */
    /* loaded from: classes.dex */
    public abstract class AbstractC2653c<T> implements Iterator<T> {

        /* renamed from: a */
        final Iterator<Map.Entry<K, Collection<V>>> f12012a;
        @NullableDecl

        /* renamed from: b */
        K f12013b = null;
        @MonotonicNonNullDecl

        /* renamed from: c */
        Collection<V> f12014c = null;

        /* renamed from: d */
        Iterator<V> f12015d = C2734w.m13414f();

        AbstractC2653c() {
            AbstractC2648c.this = r1;
            this.f12012a = (Iterator<Map.Entry<K, V>>) r1.f12003d.entrySet().iterator();
        }

        /* renamed from: a */
        abstract T mo9475a(K k, V v);

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12012a.hasNext() || this.f12015d.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f12015d.hasNext()) {
                Map.Entry<K, Collection<V>> next = this.f12012a.next();
                this.f12013b = next.getKey();
                Collection<V> value = next.getValue();
                this.f12014c = value;
                this.f12015d = value.iterator();
            }
            return mo9475a(this.f12013b, this.f12015d.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f12015d.remove();
            if (this.f12014c.isEmpty()) {
                this.f12012a.remove();
            }
            AbstractC2648c.m13114m(AbstractC2648c.this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.b.b.c$d */
    /* loaded from: classes.dex */
    public class C2654d extends C2637a0.C2643d<K, Collection<V>> {

        /* renamed from: c.i.b.b.c$d$a */
        /* loaded from: classes.dex */
        public class C2655a implements Iterator<K> {
            @NullableDecl

            /* renamed from: a */
            Map.Entry<K, Collection<V>> f12018a;

            /* renamed from: b */
            final /* synthetic */ Iterator f12019b;

            C2655a(Iterator it) {
                C2654d.this = r1;
                this.f12019b = it;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f12019b.hasNext();
            }

            @Override // java.util.Iterator
            public K next() {
                Map.Entry<K, Collection<V>> entry = (Map.Entry) this.f12019b.next();
                this.f12018a = entry;
                return entry.getKey();
            }

            @Override // java.util.Iterator
            public void remove() {
                C2681h.m13191c(this.f12018a != null);
                Collection<V> value = this.f12018a.getValue();
                this.f12019b.remove();
                AbstractC2648c.this.f12004e -= value.size();
                value.clear();
                this.f12018a = null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2654d(Map<K, Collection<V>> map) {
            super(map);
            AbstractC2648c.this = r1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            C2734w.m13410b(iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return mo9443b().keySet().containsAll(collection);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(@NullableDecl Object obj) {
            return this == obj || mo9443b().keySet().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return mo9443b().keySet().hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new C2655a(mo9443b().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int i;
            Collection<V> remove = mo9443b().remove(obj);
            if (remove != null) {
                i = remove.size();
                remove.clear();
                AbstractC2648c.this.f12004e -= i;
            } else {
                i = 0;
            }
            return i > 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.b.b.c$e */
    /* loaded from: classes.dex */
    public class C2656e extends AbstractC2648c<K, V>.C2659h implements NavigableMap<K, Collection<V>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2656e(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
            AbstractC2648c.this = r1;
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> ceilingEntry(K k) {
            Map.Entry<K, Collection<V>> ceilingEntry = mo9515h().ceilingEntry(k);
            if (ceilingEntry == null) {
                return null;
            }
            return mo9480e(ceilingEntry);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K k) {
            return mo9515h().ceilingKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> descendingMap() {
            return new C2656e(mo9515h().descendingMap());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> firstEntry() {
            Map.Entry<K, Collection<V>> firstEntry = mo9515h().firstEntry();
            if (firstEntry == null) {
                return null;
            }
            return mo9480e(firstEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> floorEntry(K k) {
            Map.Entry<K, Collection<V>> floorEntry = mo9515h().floorEntry(k);
            if (floorEntry == null) {
                return null;
            }
            return mo9480e(floorEntry);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K k) {
            return mo9515h().floorKey(k);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> headMap(K k, boolean z) {
            return new C2656e(mo9515h().headMap(k, z));
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> higherEntry(K k) {
            Map.Entry<K, Collection<V>> higherEntry = mo9515h().higherEntry(k);
            if (higherEntry == null) {
                return null;
            }
            return mo9480e(higherEntry);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K k) {
            return mo9515h().higherKey(k);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2648c.C2659h
        /* renamed from: i */
        public NavigableSet<K> mo9510f() {
            return new C2657f(mo9515h());
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2648c.C2659h, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: j */
        public NavigableMap<K, Collection<V>> headMap(K k) {
            return headMap(k, false);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2648c.C2659h, p063c.p118i.p182b.p184b.AbstractC2648c.C2650b, java.util.AbstractMap, java.util.Map
        /* renamed from: k */
        public NavigableSet<K> keySet() {
            return (NavigableSet) super.keySet();
        }

        /* renamed from: l */
        Map.Entry<K, Collection<V>> mo9523l(Iterator<Map.Entry<K, Collection<V>>> it) {
            if (!it.hasNext()) {
                return null;
            }
            Map.Entry<K, Collection<V>> next = it.next();
            Collection<V> mo9470o = AbstractC2648c.this.mo9470o();
            mo9470o.addAll(next.getValue());
            it.remove();
            return C2637a0.m13089c(next.getKey(), AbstractC2648c.this.mo9463u(mo9470o));
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lastEntry() {
            Map.Entry<K, Collection<V>> lastEntry = mo9515h().lastEntry();
            if (lastEntry == null) {
                return null;
            }
            return mo9480e(lastEntry);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> lowerEntry(K k) {
            Map.Entry<K, Collection<V>> lowerEntry = mo9515h().lowerEntry(k);
            if (lowerEntry == null) {
                return null;
            }
            return mo9480e(lowerEntry);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K k) {
            return mo9515h().lowerKey(k);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2648c.C2659h
        /* renamed from: m */
        public NavigableMap<K, Collection<V>> mo9515h() {
            return (NavigableMap) super.mo9515h();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2648c.C2659h, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: n */
        public NavigableMap<K, Collection<V>> subMap(K k, K k2) {
            return subMap(k, true, k2, false);
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            return keySet();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2648c.C2659h, java.util.SortedMap, java.util.NavigableMap
        /* renamed from: o */
        public NavigableMap<K, Collection<V>> tailMap(K k) {
            return tailMap(k, true);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollFirstEntry() {
            return mo9523l(entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, Collection<V>> pollLastEntry() {
            return mo9523l(descendingMap().entrySet().iterator());
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> subMap(K k, boolean z, K k2, boolean z2) {
            return new C2656e(mo9515h().subMap(k, z, k2, z2));
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, Collection<V>> tailMap(K k, boolean z) {
            return new C2656e(mo9515h().tailMap(k, z));
        }
    }

    /* renamed from: c.i.b.b.c$f */
    /* loaded from: classes.dex */
    public class C2657f extends AbstractC2648c<K, V>.C2660i implements NavigableSet<K> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2657f(NavigableMap<K, Collection<V>> navigableMap) {
            super(navigableMap);
            AbstractC2648c.this = r1;
        }

        @Override // java.util.NavigableSet
        public K ceiling(K k) {
            return mo9537c().ceilingKey(k);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2648c.C2660i, java.util.SortedSet, java.util.NavigableSet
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
            return new C2657f(mo9537c().descendingMap());
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2648c.C2660i
        /* renamed from: e */
        public NavigableMap<K, Collection<V>> mo9537c() {
            return (NavigableMap) super.mo9537c();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2648c.C2660i, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: f */
        public NavigableSet<K> subSet(K k, K k2) {
            return subSet(k, true, k2, false);
        }

        @Override // java.util.NavigableSet
        public K floor(K k) {
            return mo9537c().floorKey(k);
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2648c.C2660i, java.util.SortedSet, java.util.NavigableSet
        /* renamed from: g */
        public NavigableSet<K> tailSet(K k) {
            return tailSet(k, true);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K k, boolean z) {
            return new C2657f(mo9537c().headMap(k, z));
        }

        @Override // java.util.NavigableSet
        public K higher(K k) {
            return mo9537c().higherKey(k);
        }

        @Override // java.util.NavigableSet
        public K lower(K k) {
            return mo9537c().lowerKey(k);
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            return (K) C2734w.m13416h(iterator());
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            return (K) C2734w.m13416h(descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K k, boolean z, K k2, boolean z2) {
            return new C2657f(mo9537c().subMap(k, z, k2, z2));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K k, boolean z) {
            return new C2657f(mo9537c().tailMap(k, z));
        }
    }

    /* renamed from: c.i.b.b.c$g */
    /* loaded from: classes.dex */
    public class C2658g extends AbstractC2648c<K, V>.C2663k implements RandomAccess {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2658g(@NullableDecl K k, List<V> list, @NullableDecl AbstractC2648c<K, V>.C2661j c2661j) {
            super(k, list, c2661j);
            AbstractC2648c.this = r1;
        }
    }

    /* renamed from: c.i.b.b.c$h */
    /* loaded from: classes.dex */
    public class C2659h extends AbstractC2648c<K, V>.C2650b implements SortedMap<K, Collection<V>> {
        @MonotonicNonNullDecl

        /* renamed from: e */
        SortedSet<K> f12024e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2659h(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
            AbstractC2648c.this = r1;
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return mo9515h().comparator();
        }

        /* renamed from: f */
        SortedSet<K> mo9510f() {
            return new C2660i(mo9515h());
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return mo9515h().firstKey();
        }

        @Override // p063c.p118i.p182b.p184b.AbstractC2648c.C2650b, java.util.AbstractMap, java.util.Map
        /* renamed from: g */
        public SortedSet<K> keySet() {
            SortedSet<K> sortedSet = this.f12024e;
            if (sortedSet == null) {
                SortedSet<K> mo9510f = mo9510f();
                this.f12024e = mo9510f;
                return mo9510f;
            }
            return sortedSet;
        }

        /* renamed from: h */
        SortedMap<K, Collection<V>> mo9515h() {
            return (SortedMap) this.f12006c;
        }

        public SortedMap<K, Collection<V>> headMap(K k) {
            return new C2659h(mo9515h().headMap(k));
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return mo9515h().lastKey();
        }

        public SortedMap<K, Collection<V>> subMap(K k, K k2) {
            return new C2659h(mo9515h().subMap(k, k2));
        }

        public SortedMap<K, Collection<V>> tailMap(K k) {
            return new C2659h(mo9515h().tailMap(k));
        }
    }

    /* renamed from: c.i.b.b.c$i */
    /* loaded from: classes.dex */
    public class C2660i extends AbstractC2648c<K, V>.C2654d implements SortedSet<K> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2660i(SortedMap<K, Collection<V>> sortedMap) {
            super(sortedMap);
            AbstractC2648c.this = r1;
        }

        /* renamed from: c */
        SortedMap<K, Collection<V>> mo9537c() {
            return (SortedMap) super.mo9443b();
        }

        @Override // java.util.SortedSet
        public Comparator<? super K> comparator() {
            return mo9537c().comparator();
        }

        @Override // java.util.SortedSet
        public K first() {
            return mo9537c().firstKey();
        }

        public SortedSet<K> headSet(K k) {
            return new C2660i(mo9537c().headMap(k));
        }

        @Override // java.util.SortedSet
        public K last() {
            return mo9537c().lastKey();
        }

        public SortedSet<K> subSet(K k, K k2) {
            return new C2660i(mo9537c().subMap(k, k2));
        }

        public SortedSet<K> tailSet(K k) {
            return new C2660i(mo9537c().tailMap(k));
        }
    }

    /* renamed from: c.i.b.b.c$j */
    /* loaded from: classes.dex */
    public class C2661j extends AbstractCollection<V> {
        @NullableDecl

        /* renamed from: a */
        final K f12027a;

        /* renamed from: b */
        Collection<V> f12028b;
        @NullableDecl

        /* renamed from: c */
        final AbstractC2648c<K, V>.C2661j f12029c;
        @NullableDecl

        /* renamed from: d */
        final Collection<V> f12030d;

        /* renamed from: c.i.b.b.c$j$a */
        /* loaded from: classes.dex */
        public class C2662a implements Iterator<V> {

            /* renamed from: a */
            final Iterator<V> f12032a;

            /* renamed from: b */
            final Collection<V> f12033b;

            C2662a() {
                C2661j.this = r1;
                Collection<V> collection = r1.f12028b;
                this.f12033b = collection;
                this.f12032a = AbstractC2648c.m13116s(collection);
            }

            C2662a(Iterator<V> it) {
                C2661j.this = r1;
                this.f12033b = r1.f12028b;
                this.f12032a = it;
            }

            /* renamed from: a */
            Iterator<V> mo9581a() {
                mo9582b();
                return this.f12032a;
            }

            /* renamed from: b */
            void mo9582b() {
                C2661j.this.mo9572f();
                if (C2661j.this.f12028b == this.f12033b) {
                    return;
                }
                throw new ConcurrentModificationException();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                mo9582b();
                return this.f12032a.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                mo9582b();
                return this.f12032a.next();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f12032a.remove();
                AbstractC2648c.m13114m(AbstractC2648c.this);
                C2661j.this.mo9573g();
            }
        }

        C2661j(@NullableDecl K k, Collection<V> collection, @NullableDecl AbstractC2648c<K, V>.C2661j c2661j) {
            AbstractC2648c.this = r1;
            this.f12027a = k;
            this.f12028b = collection;
            this.f12029c = c2661j;
            this.f12030d = c2661j == null ? null : c2661j.mo9569d();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(V v) {
            mo9572f();
            boolean isEmpty = this.f12028b.isEmpty();
            boolean add = this.f12028b.add(v);
            if (add) {
                AbstractC2648c.m13113l(AbstractC2648c.this);
                if (isEmpty) {
                    mo9564b();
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
            boolean addAll = this.f12028b.addAll(collection);
            if (addAll) {
                int size2 = this.f12028b.size();
                AbstractC2648c.this.f12004e += size2 - size;
                if (size == 0) {
                    mo9564b();
                }
            }
            return addAll;
        }

        /* renamed from: b */
        void mo9564b() {
            AbstractC2648c<K, V>.C2661j c2661j = this.f12029c;
            if (c2661j != null) {
                c2661j.mo9564b();
            } else {
                AbstractC2648c.this.f12003d.put(this.f12027a, this.f12028b);
            }
        }

        /* renamed from: c */
        AbstractC2648c<K, V>.C2661j mo9565c() {
            return this.f12029c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            int size = size();
            if (size == 0) {
                return;
            }
            this.f12028b.clear();
            AbstractC2648c.this.f12004e -= size;
            mo9573g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            mo9572f();
            return this.f12028b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            mo9572f();
            return this.f12028b.containsAll(collection);
        }

        /* renamed from: d */
        Collection<V> mo9569d() {
            return this.f12028b;
        }

        /* renamed from: e */
        K mo9570e() {
            return this.f12027a;
        }

        @Override // java.util.Collection
        public boolean equals(@NullableDecl Object obj) {
            if (obj == this) {
                return true;
            }
            mo9572f();
            return this.f12028b.equals(obj);
        }

        /* renamed from: f */
        void mo9572f() {
            Collection<V> collection;
            AbstractC2648c<K, V>.C2661j c2661j = this.f12029c;
            if (c2661j != null) {
                c2661j.mo9572f();
                if (this.f12029c.mo9569d() != this.f12030d) {
                    throw new ConcurrentModificationException();
                }
            } else if (!this.f12028b.isEmpty() || (collection = (Collection) AbstractC2648c.this.f12003d.get(this.f12027a)) == null) {
            } else {
                this.f12028b = collection;
            }
        }

        /* renamed from: g */
        void mo9573g() {
            AbstractC2648c<K, V>.C2661j c2661j = this.f12029c;
            if (c2661j != null) {
                c2661j.mo9573g();
            } else if (!this.f12028b.isEmpty()) {
            } else {
                AbstractC2648c.this.f12003d.remove(this.f12027a);
            }
        }

        @Override // java.util.Collection
        public int hashCode() {
            mo9572f();
            return this.f12028b.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            mo9572f();
            return new C2662a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            mo9572f();
            boolean remove = this.f12028b.remove(obj);
            if (remove) {
                AbstractC2648c.m13114m(AbstractC2648c.this);
                mo9573g();
            }
            return remove;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean removeAll = this.f12028b.removeAll(collection);
            if (removeAll) {
                int size2 = this.f12028b.size();
                AbstractC2648c.this.f12004e += size2 - size;
                mo9573g();
            }
            return removeAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            C2627g.m13062i(collection);
            int size = size();
            boolean retainAll = this.f12028b.retainAll(collection);
            if (retainAll) {
                int size2 = this.f12028b.size();
                AbstractC2648c.this.f12004e += size2 - size;
                mo9573g();
            }
            return retainAll;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            mo9572f();
            return this.f12028b.size();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            mo9572f();
            return this.f12028b.toString();
        }
    }

    /* renamed from: c.i.b.b.c$k */
    /* loaded from: classes.dex */
    public class C2663k extends AbstractC2648c<K, V>.C2661j implements List<V> {

        /* renamed from: c.i.b.b.c$k$a */
        /* loaded from: classes.dex */
        private class C2664a extends AbstractC2648c<K, V>.C2661j.C2662a implements ListIterator<V> {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C2664a() {
                super();
                C2663k.this = r1;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2664a(int i) {
                super(r2.mo9589h().listIterator(i));
                C2663k.this = r2;
            }

            /* renamed from: c */
            private ListIterator<V> m13163c() {
                return (ListIterator) mo9581a();
            }

            @Override // java.util.ListIterator
            public void add(V v) {
                boolean isEmpty = C2663k.this.isEmpty();
                m13163c().add(v);
                AbstractC2648c.m13113l(AbstractC2648c.this);
                if (isEmpty) {
                    C2663k.this.mo9564b();
                }
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return m13163c().hasPrevious();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return m13163c().nextIndex();
            }

            @Override // java.util.ListIterator
            public V previous() {
                return m13163c().previous();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return m13163c().previousIndex();
            }

            @Override // java.util.ListIterator
            public void set(V v) {
                m13163c().set(v);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C2663k(@NullableDecl K k, List<V> list, @NullableDecl AbstractC2648c<K, V>.C2661j c2661j) {
            super(k, list, c2661j);
            AbstractC2648c.this = r1;
        }

        @Override // java.util.List
        public void add(int i, V v) {
            mo9572f();
            boolean isEmpty = mo9569d().isEmpty();
            mo9589h().add(i, v);
            AbstractC2648c.m13113l(AbstractC2648c.this);
            if (isEmpty) {
                mo9564b();
            }
        }

        @Override // java.util.List
        public boolean addAll(int i, Collection<? extends V> collection) {
            if (collection.isEmpty()) {
                return false;
            }
            int size = size();
            boolean addAll = mo9589h().addAll(i, collection);
            if (addAll) {
                int size2 = mo9569d().size();
                AbstractC2648c.this.f12004e += size2 - size;
                if (size == 0) {
                    mo9564b();
                }
            }
            return addAll;
        }

        @Override // java.util.List
        public V get(int i) {
            mo9572f();
            return mo9589h().get(i);
        }

        /* renamed from: h */
        List<V> mo9589h() {
            return (List) mo9569d();
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            mo9572f();
            return mo9589h().indexOf(obj);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            mo9572f();
            return mo9589h().lastIndexOf(obj);
        }

        @Override // java.util.List
        public ListIterator<V> listIterator() {
            mo9572f();
            return new C2664a();
        }

        @Override // java.util.List
        public ListIterator<V> listIterator(int i) {
            mo9572f();
            return new C2664a(i);
        }

        @Override // java.util.List
        public V remove(int i) {
            mo9572f();
            V remove = mo9589h().remove(i);
            AbstractC2648c.m13114m(AbstractC2648c.this);
            mo9573g();
            return remove;
        }

        @Override // java.util.List
        public V set(int i, V v) {
            mo9572f();
            return mo9589h().set(i, v);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public List<V> subList(int i, int i2) {
            mo9572f();
            return AbstractC2648c.this.mo9474w(mo9570e(), mo9589h().subList(i, i2), mo9565c() == null ? this : mo9565c());
        }
    }

    public AbstractC2648c(Map<K, Collection<V>> map) {
        C2627g.m13057d(map.isEmpty());
        this.f12003d = map;
    }

    /* renamed from: l */
    static /* synthetic */ int m13113l(AbstractC2648c abstractC2648c) {
        int i = abstractC2648c.f12004e;
        abstractC2648c.f12004e = i + 1;
        return i;
    }

    /* renamed from: m */
    static /* synthetic */ int m13114m(AbstractC2648c abstractC2648c) {
        int i = abstractC2648c.f12004e;
        abstractC2648c.f12004e = i - 1;
        return i;
    }

    /* renamed from: s */
    public static <E> Iterator<E> m13116s(Collection<E> collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    /* renamed from: t */
    public void m13117t(Object obj) {
        Collection collection = (Collection) C2637a0.m13094h(this.f12003d, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.f12004e -= size;
        }
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2647b0
    public void clear() {
        for (Collection<V> collection : this.f12003d.values()) {
            collection.clear();
        }
        this.f12003d.clear();
        this.f12004e = 0;
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2673e
    /* renamed from: e */
    Collection<V> mo9468e() {
        return new AbstractC2673e.C2674a();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2673e
    /* renamed from: g */
    Iterator<V> mo9469g() {
        return new C2649a();
    }

    /* renamed from: o */
    abstract Collection<V> mo9470o();

    /* renamed from: p */
    Collection<V> mo9471p(@NullableDecl K k) {
        return mo9470o();
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2647b0
    public boolean put(@NullableDecl K k, @NullableDecl V v) {
        Collection<V> collection = this.f12003d.get(k);
        if (collection != null) {
            if (!collection.add(v)) {
                return false;
            }
            this.f12004e++;
            return true;
        }
        Collection<V> mo9471p = mo9471p(k);
        if (!mo9471p.add(v)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f12004e++;
        this.f12003d.put(k, mo9471p);
        return true;
    }

    /* renamed from: q */
    public final Map<K, Collection<V>> mo9472q() {
        Map<K, Collection<V>> map = this.f12003d;
        return map instanceof NavigableMap ? new C2656e((NavigableMap) this.f12003d) : map instanceof SortedMap ? new C2659h((SortedMap) this.f12003d) : new C2650b(this.f12003d);
    }

    /* renamed from: r */
    public final Set<K> mo9473r() {
        Map<K, Collection<V>> map = this.f12003d;
        return map instanceof NavigableMap ? new C2657f((NavigableMap) this.f12003d) : map instanceof SortedMap ? new C2660i((SortedMap) this.f12003d) : new C2654d(this.f12003d);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2647b0
    public int size() {
        return this.f12004e;
    }

    /* renamed from: u */
    abstract <E> Collection<E> mo9463u(Collection<E> collection);

    /* renamed from: v */
    abstract Collection<V> mo9464v(@NullableDecl K k, Collection<V> collection);

    @Override // p063c.p118i.p182b.p184b.AbstractC2673e, p063c.p118i.p182b.p184b.AbstractC2647b0
    public Collection<V> values() {
        return super.values();
    }

    /* renamed from: w */
    public final List<V> mo9474w(@NullableDecl K k, List<V> list, @NullableDecl AbstractC2648c<K, V>.C2661j c2661j) {
        return list instanceof RandomAccess ? new C2658g(k, list, c2661j) : new C2663k(k, list, c2661j);
    }
}
