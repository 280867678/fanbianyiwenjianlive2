package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.Multiset;
import com.google.common.collect.Serialization;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class ImmutableMultimap<K, V> extends BaseImmutableMultimap<K, V> implements Serializable {

    /* renamed from: e */
    public final transient ImmutableMap<K, ? extends ImmutableCollection<V>> f25029e;

    /* renamed from: f */
    public final transient int f25030f;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class EntryCollection<K, V> extends ImmutableCollection<Map.Entry<K, V>> {

        /* renamed from: b */
        public final ImmutableMultimap<K, V> f25039b;

        public EntryCollection(ImmutableMultimap<K, V> immutableMultimap) {
            this.f25039b = immutableMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f25039b.mo17667a(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: m */
        public boolean mo17728m() {
            return this.f25039b.m18390h();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f25039b.size();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public UnmodifiableIterator<Map.Entry<K, V>> iterator() {
            return this.f25039b.mo17925f();
        }
    }

    @GwtIncompatible
    /* loaded from: classes2.dex */
    static class FieldSettersHolder {

        /* renamed from: a */
        public static final Serialization.FieldSetter<ImmutableMultimap> f25040a = Serialization.m17752a(ImmutableMultimap.class, "map");

        /* renamed from: b */
        public static final Serialization.FieldSetter<ImmutableMultimap> f25041b = Serialization.m17752a(ImmutableMultimap.class, "size");
    }

    /* loaded from: classes2.dex */
    class Keys extends ImmutableMultiset<K> {
        public final /* synthetic */ ImmutableMultimap this$0;

        @Override // com.google.common.collect.Multiset
        /* renamed from: a */
        public int mo17621a(Object obj) {
            ImmutableCollection<V> immutableCollection = this.this$0.f25029e.get(obj);
            if (immutableCollection == null) {
                return 0;
            }
            return immutableCollection.size();
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.this$0.containsKey(obj);
        }

        @Override // com.google.common.collect.ImmutableMultiset
        /* renamed from: d */
        public Multiset.Entry<K> mo17775d(int i) {
            Map.Entry<K, ? extends ImmutableCollection<V>> entry = this.this$0.f25029e.entrySet().mo17766e().get(i);
            return Multisets.m17912a(entry.getKey(), entry.getValue().size());
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: m */
        public boolean mo17728m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.Multiset
        public int size() {
            return this.this$0.size();
        }

        @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.Multiset
        /* renamed from: f */
        public ImmutableSet<K> mo17521f() {
            return this.this$0.keySet();
        }
    }

    @GwtIncompatible
    /* loaded from: classes2.dex */
    private static final class KeysSerializedForm implements Serializable {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class Values<K, V> extends ImmutableCollection<V> {

        /* renamed from: b */
        public final transient ImmutableMultimap<K, V> f25042b;

        public Values(ImmutableMultimap<K, V> immutableMultimap) {
            this.f25042b = immutableMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection
        @GwtIncompatible
        /* renamed from: a */
        public int mo17729a(Object[] objArr, int i) {
            UnmodifiableIterator<? extends ImmutableCollection<V>> it = this.f25042b.f25029e.values().iterator();
            while (it.hasNext()) {
                i = it.next().mo17729a(objArr, i);
            }
            return i;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f25042b.containsValue(obj);
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: m */
        public boolean mo17728m() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return this.f25042b.size();
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public UnmodifiableIterator<V> iterator() {
            return this.f25042b.mo18238g();
        }
    }

    public ImmutableMultimap(ImmutableMap<K, ? extends ImmutableCollection<V>> immutableMap, int i) {
        this.f25029e = immutableMap;
        this.f25030f = i;
    }

    @Override // com.google.common.collect.Multimap
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multimap
    public boolean containsKey(Object obj) {
        return this.f25029e.containsKey(obj);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public boolean containsValue(Object obj) {
        return obj != null && super.containsValue(obj);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: d */
    public Set<K> mo17927d() {
        throw new AssertionError("unreachable");
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public abstract ImmutableCollection<V> get(K k);

    /* renamed from: h */
    public boolean m18390h() {
        return this.f25029e.mo17780g();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    @Deprecated
    public boolean put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    @Deprecated
    public boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.Multimap
    public int size() {
        return this.f25030f;
    }

    @Override // com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    @Deprecated
    /* renamed from: b */
    public ImmutableCollection<V> mo17666b(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: c */
    public ImmutableCollection<Map.Entry<K, V>> mo17928c() {
        return new EntryCollection(this);
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: e */
    public ImmutableCollection<V> mo17926e() {
        return new Values(this);
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public ImmutableCollection<Map.Entry<K, V>> entries() {
        return (ImmutableCollection) super.entries();
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: f */
    public UnmodifiableIterator<Map.Entry<K, V>> mo17925f() {
        return new UnmodifiableIterator<Map.Entry<K, V>>() { // from class: com.google.common.collect.ImmutableMultimap.1

            /* renamed from: a */
            public final Iterator<? extends Map.Entry<K, ? extends ImmutableCollection<V>>> f25031a;

            /* renamed from: b */
            public K f25032b = null;

            /* renamed from: c */
            public Iterator<V> f25033c = Iterators.m18289a();

            {
                this.f25031a = ImmutableMultimap.this.f25029e.entrySet().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f25033c.hasNext() || this.f25031a.hasNext();
            }

            @Override // java.util.Iterator
            public Map.Entry<K, V> next() {
                if (!this.f25033c.hasNext()) {
                    Map.Entry<K, ? extends ImmutableCollection<V>> next = this.f25031a.next();
                    this.f25032b = next.getKey();
                    this.f25033c = next.getValue().iterator();
                }
                return Maps.m18065a(this.f25032b, this.f25033c.next());
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: g */
    public UnmodifiableIterator<V> mo18238g() {
        return new UnmodifiableIterator<V>() { // from class: com.google.common.collect.ImmutableMultimap.2

            /* renamed from: a */
            public Iterator<? extends ImmutableCollection<V>> f25034a;

            /* renamed from: b */
            public Iterator<V> f25035b = Iterators.m18289a();

            {
                this.f25034a = ImmutableMultimap.this.f25029e.values().iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f25035b.hasNext() || this.f25034a.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                if (!this.f25035b.hasNext()) {
                    this.f25035b = this.f25034a.next().iterator();
                }
                return this.f25035b.next();
            }
        };
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    /* renamed from: i */
    public ImmutableMap<K, Collection<V>> mo17630i() {
        return (ImmutableMap<K, ? extends ImmutableCollection<V>>) this.f25029e;
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public ImmutableSet<K> keySet() {
        return this.f25029e.keySet();
    }

    @Override // com.google.common.collect.AbstractMultimap, com.google.common.collect.Multimap
    public ImmutableCollection<V> values() {
        return (ImmutableCollection) super.values();
    }

    @Override // com.google.common.collect.AbstractMultimap
    /* renamed from: b */
    public Map<K, Collection<V>> mo17632b() {
        throw new AssertionError("should never be called");
    }

    /* loaded from: classes2.dex */
    public static class Builder<K, V> {

        /* renamed from: a */
        public Map<K, Collection<V>> f25036a = Platform.m17834b();

        /* renamed from: b */
        public Comparator<? super K> f25037b;

        /* renamed from: c */
        public Comparator<? super V> f25038c;

        /* renamed from: a */
        public Builder<K, V> mo18388a(K k, V v) {
            CollectPreconditions.m18682a(k, v);
            Collection<V> collection = this.f25036a.get(k);
            if (collection == null) {
                Map<K, Collection<V>> map = this.f25036a;
                Collection<V> b = mo18352b();
                map.put(k, b);
                collection = b;
            }
            collection.add(v);
            return this;
        }

        /* renamed from: b */
        public Collection<V> mo18352b() {
            return new ArrayList();
        }

        /* renamed from: a */
        public Builder<K, V> mo18353a(K k, Iterable<? extends V> iterable) {
            if (k != null) {
                Collection<V> collection = this.f25036a.get(k);
                if (collection != null) {
                    for (V v : iterable) {
                        CollectPreconditions.m18682a(k, v);
                        collection.add(v);
                    }
                    return this;
                }
                Iterator<? extends V> it = iterable.iterator();
                if (!it.hasNext()) {
                    return this;
                }
                Collection<V> b = mo18352b();
                while (it.hasNext()) {
                    V next = it.next();
                    CollectPreconditions.m18682a(k, next);
                    b.add(next);
                }
                this.f25036a.put(k, b);
                return this;
            }
            throw new NullPointerException("null key in entry: null=" + Iterables.m18292d(iterable));
        }

        /* renamed from: a */
        public Builder<K, V> mo18387a(K k, V... vArr) {
            return mo18353a((Builder<K, V>) k, (Iterable) Arrays.asList(vArr));
        }

        /* renamed from: a */
        public ImmutableMultimap<K, V> mo18389a() {
            Collection entrySet = this.f25036a.entrySet();
            Comparator<? super K> comparator = this.f25037b;
            if (comparator != null) {
                entrySet = Ordering.m17846a(comparator).m17842e().mo17847a(entrySet);
            }
            return ImmutableListMultimap.m18407a(entrySet, (Comparator) this.f25038c);
        }
    }
}
