package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.MoreObjects;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimaps;
import com.google.common.collect.Multiset;
import com.google.common.collect.Multisets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

@GwtCompatible
/* loaded from: classes2.dex */
public class FilteredEntryMultimap<K, V> extends AbstractMultimap<K, V> implements FilteredMultimap<K, V> {

    /* renamed from: e */
    public final Multimap<K, V> f24942e;

    /* renamed from: f */
    public final Predicate<? super Map.Entry<K, V>> f24943f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class AsMap extends Maps.ViewCachingAbstractMap<K, Collection<V>> {
        public AsMap() {
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: a */
        public Set<Map.Entry<K, Collection<V>>> mo17688a() {
            return new Maps.EntrySet<K, Collection<V>>() { // from class: com.google.common.collect.FilteredEntryMultimap.AsMap.1EntrySetImpl
                @Override // com.google.common.collect.Maps.EntrySet
                /* renamed from: a */
                public Map<K, Collection<V>> mo17548a() {
                    return AsMap.this;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                    return new AbstractIterator<Map.Entry<K, Collection<V>>>() { // from class: com.google.common.collect.FilteredEntryMultimap.AsMap.1EntrySetImpl.1

                        /* renamed from: c */
                        public final Iterator<Map.Entry<K, Collection<V>>> f24944c;

                        {
                            this.f24944c = FilteredEntryMultimap.this.f24942e.mo17630i().entrySet().iterator();
                        }

                        @Override // com.google.common.collect.AbstractIterator
                        /* renamed from: a */
                        public Map.Entry<K, Collection<V>> mo17275a() {
                            while (this.f24944c.hasNext()) {
                                Map.Entry<K, Collection<V>> next = this.f24944c.next();
                                K key = next.getKey();
                                Collection a = FilteredEntryMultimap.m18512a((Collection) next.getValue(), (Predicate) new ValuePredicate(key));
                                if (!a.isEmpty()) {
                                    return Maps.m18065a(key, a);
                                }
                            }
                            return m18746c();
                        }
                    };
                }

                @Override // com.google.common.collect.Maps.EntrySet, com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean removeAll(Collection<?> collection) {
                    return FilteredEntryMultimap.this.m18514a(Predicates.m19005a((Collection) collection));
                }

                @Override // com.google.common.collect.Maps.EntrySet, com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(Collection<?> collection) {
                    return FilteredEntryMultimap.this.m18514a(Predicates.m19011a(Predicates.m19005a((Collection) collection)));
                }

                @Override // com.google.common.collect.Maps.EntrySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return Iterators.m18253h(iterator());
                }
            };
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: b */
        public Set<K> mo17691b() {
            return new Maps.KeySet<K, Collection<V>>() { // from class: com.google.common.collect.FilteredEntryMultimap.AsMap.1KeySetImpl
                @Override // com.google.common.collect.Maps.KeySet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean remove(Object obj) {
                    return AsMap.this.remove(obj) != null;
                }

                @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean removeAll(Collection<?> collection) {
                    return FilteredEntryMultimap.this.m18514a(Maps.m18071a(Predicates.m19005a((Collection) collection)));
                }

                @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(Collection<?> collection) {
                    return FilteredEntryMultimap.this.m18514a(Maps.m18071a(Predicates.m19011a(Predicates.m19005a((Collection) collection))));
                }
            };
        }

        @Override // com.google.common.collect.Maps.ViewCachingAbstractMap
        /* renamed from: c */
        public Collection<Collection<V>> mo17690c() {
            return new Maps.Values<K, Collection<V>>() { // from class: com.google.common.collect.FilteredEntryMultimap.AsMap.1ValuesImpl
                @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                public boolean remove(Object obj) {
                    if (!(obj instanceof Collection)) {
                        return false;
                    }
                    Collection collection = (Collection) obj;
                    Iterator<Map.Entry<K, Collection<V>>> it = FilteredEntryMultimap.this.f24942e.mo17630i().entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<K, Collection<V>> next = it.next();
                        Collection a = FilteredEntryMultimap.m18512a((Collection) next.getValue(), (Predicate) new ValuePredicate(next.getKey()));
                        if (!a.isEmpty() && collection.equals(a)) {
                            if (a.size() == next.getValue().size()) {
                                it.remove();
                                return true;
                            }
                            a.clear();
                            return true;
                        }
                    }
                    return false;
                }

                @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                public boolean removeAll(Collection<?> collection) {
                    return FilteredEntryMultimap.this.m18514a(Maps.m18042b(Predicates.m19005a((Collection) collection)));
                }

                @Override // com.google.common.collect.Maps.Values, java.util.AbstractCollection, java.util.Collection
                public boolean retainAll(Collection<?> collection) {
                    return FilteredEntryMultimap.this.m18514a(Maps.m18042b(Predicates.m19011a(Predicates.m19005a((Collection) collection))));
                }
            };
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            FilteredEntryMultimap.this.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return get(obj) != null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> get(Object obj) {
            Collection<V> collection = FilteredEntryMultimap.this.f24942e.mo17630i().get(obj);
            if (collection == null) {
                return null;
            }
            Collection<V> a = FilteredEntryMultimap.m18512a((Collection) collection, (Predicate) new ValuePredicate(obj));
            if (a.isEmpty()) {
                return null;
            }
            return a;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> remove(Object obj) {
            Collection<V> collection = FilteredEntryMultimap.this.f24942e.mo17630i().get(obj);
            if (collection == null) {
                return null;
            }
            ArrayList a = Lists.m18202a();
            Iterator<V> it = collection.iterator();
            while (it.hasNext()) {
                V next = it.next();
                if (FilteredEntryMultimap.this.m18511b(obj, next)) {
                    it.remove();
                    a.add(next);
                }
            }
            if (a.isEmpty()) {
                return null;
            }
            if (FilteredEntryMultimap.this.f24942e instanceof SetMultimap) {
                return Collections.unmodifiableSet(Sets.m17749a(a));
            }
            return Collections.unmodifiableList(a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class Keys extends Multimaps.Keys<K, V> {
        public final /* synthetic */ FilteredEntryMultimap this$0;

        @Override // com.google.common.collect.Multimaps.Keys, com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        /* renamed from: b */
        public int mo17613b(Object obj, int i) {
            CollectPreconditions.m18684a(i, "occurrences");
            if (i == 0) {
                return mo17621a(obj);
            }
            Collection<V> collection = this.this$0.f24942e.mo17630i().get(obj);
            int i2 = 0;
            if (collection == null) {
                return 0;
            }
            Iterator<V> it = collection.iterator();
            while (it.hasNext()) {
                if (this.this$0.m18511b(obj, it.next()) && (i2 = i2 + 1) <= i) {
                    it.remove();
                }
            }
            return i2;
        }

        @Override // com.google.common.collect.AbstractMultiset, com.google.common.collect.Multiset
        public Set<Multiset.Entry<K>> entrySet() {
            return new Multisets.EntrySet<K>() { // from class: com.google.common.collect.FilteredEntryMultimap.Keys.1
                @Override // com.google.common.collect.Multisets.EntrySet
                /* renamed from: a */
                public Multiset<K> mo17904a() {
                    return Keys.this;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator<Multiset.Entry<K>> iterator() {
                    return Keys.this.mo17607m();
                }

                @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean removeAll(Collection<?> collection) {
                    return m18509a(Predicates.m19005a((Collection) collection));
                }

                @Override // com.google.common.collect.Sets.ImprovedAbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean retainAll(Collection<?> collection) {
                    return m18509a(Predicates.m19011a(Predicates.m19005a((Collection) collection)));
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return Keys.this.this$0.keySet().size();
                }

                /* renamed from: a */
                public final boolean m18509a(final Predicate<? super Multiset.Entry<K>> predicate) {
                    return Keys.this.this$0.m18514a(new Predicate<Map.Entry<K, Collection<V>>>() { // from class: com.google.common.collect.FilteredEntryMultimap.Keys.1.1
                        /* renamed from: a */
                        public boolean apply(Map.Entry<K, Collection<V>> entry) {
                            return predicate.apply(Multisets.m17912a(entry.getKey(), entry.getValue().size()));
                        }
                    });
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public final class ValuePredicate implements Predicate<V> {

        /* renamed from: a */
        public final K f24946a;

        public ValuePredicate(K k) {
            this.f24946a = k;
        }

        @Override // com.google.common.base.Predicate
        public boolean apply(V v) {
            return FilteredEntryMultimap.this.m18511b(this.f24946a, v);
        }
    }

    /* renamed from: b */
    public final boolean m18511b(K k, V v) {
        return this.f24943f.apply(Maps.m18065a(k, v));
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: c */
    public Collection<Map.Entry<K, V>> mo17928c() {
        return m18512a((Collection) this.f24942e.entries(), (Predicate) this.f24943f);
    }

    @Override // com.google.common.collect.Multimap
    public void clear() {
        entries().clear();
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object obj) {
        return mo17630i().get(obj) != null;
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: d */
    public Set<K> mo17927d() {
        return mo17630i().keySet();
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: e */
    public Collection<V> mo17926e() {
        return new FilteredMultimapValues(this);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: f */
    public Iterator<Map.Entry<K, V>> mo17925f() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public Collection<V> get(K k) {
        return m18512a((Collection) this.f24942e.get(k), (Predicate) new ValuePredicate(k));
    }

    /* renamed from: h */
    public Collection<V> m18510h() {
        if (this.f24942e instanceof SetMultimap) {
            return Collections.emptySet();
        }
        return Collections.emptyList();
    }

    @Override // com.google.common.collect.FilteredMultimap
    /* renamed from: j */
    public Predicate<? super Map.Entry<K, V>> mo18506j() {
        return this.f24943f;
    }

    @Override // com.google.common.collect.FilteredMultimap
    /* renamed from: m */
    public Multimap<K, V> mo18505m() {
        return this.f24942e;
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        return entries().size();
    }

    /* renamed from: a */
    public static <E> Collection<E> m18512a(Collection<E> collection, Predicate<? super E> predicate) {
        if (collection instanceof Set) {
            return Sets.m17745a((Set) collection, (Predicate) predicate);
        }
        return Collections2.m18675a(collection, predicate);
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    /* renamed from: b */
    public Collection<V> mo17666b(Object obj) {
        return (Collection) MoreObjects.m19061a(mo17630i().remove(obj), m18510h());
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: b */
    public Map<K, Collection<V>> mo17632b() {
        return new AsMap();
    }

    /* renamed from: a */
    public boolean m18514a(Predicate<? super Map.Entry<K, Collection<V>>> predicate) {
        Iterator<Map.Entry<K, Collection<V>>> it = this.f24942e.mo17630i().entrySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            Map.Entry<K, Collection<V>> next = it.next();
            K key = next.getKey();
            Collection a = m18512a((Collection) next.getValue(), (Predicate) new ValuePredicate(key));
            if (!a.isEmpty() && predicate.apply(Maps.m18065a(key, a))) {
                if (a.size() == next.getValue().size()) {
                    it.remove();
                } else {
                    a.clear();
                }
                z = true;
            }
        }
        return z;
    }
}
