package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.Multimaps;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class AbstractMultimap<K, V> implements Multimap<K, V> {

    /* renamed from: a */
    public transient Collection<Map.Entry<K, V>> f24801a;

    /* renamed from: b */
    public transient Set<K> f24802b;

    /* renamed from: c */
    public transient Collection<V> f24803c;

    /* renamed from: d */
    public transient Map<K, Collection<V>> f24804d;

    /* loaded from: classes2.dex */
    class Entries extends Multimaps.Entries<K, V> {
        public Entries() {
        }

        @Override // com.google.common.collect.Multimaps.Entries
        /* renamed from: a */
        public Multimap<K, V> mo17931a() {
            return AbstractMultimap.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return AbstractMultimap.this.mo17925f();
        }
    }

    /* loaded from: classes2.dex */
    class EntrySet extends AbstractMultimap<K, V>.Entries implements Set<Map.Entry<K, V>> {
        public EntrySet() {
            super();
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return Sets.m17744a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.m17746a((Set<?>) this);
        }
    }

    /* loaded from: classes2.dex */
    class Values extends AbstractCollection<V> {
        public Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            AbstractMultimap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return AbstractMultimap.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return AbstractMultimap.this.mo18238g();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return AbstractMultimap.this.size();
        }
    }

    @Override // com.google.common.collect.Multimap
    /* renamed from: a */
    public boolean mo17667a(Object obj, Object obj2) {
        Collection<V> collection = mo17630i().get(obj);
        return collection != null && collection.contains(obj2);
    }

    /* renamed from: b */
    public abstract Map<K, Collection<V>> mo17632b();

    /* renamed from: c */
    public abstract Collection<Map.Entry<K, V>> mo17928c();

    @Override // com.google.common.collect.Multimap
    public boolean containsValue(Object obj) {
        for (Collection<V> collection : mo17630i().values()) {
            if (collection.contains(obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    public abstract Set<K> mo17927d();

    /* renamed from: e */
    public abstract Collection<V> mo17926e();

    @Override // com.google.common.collect.Multimap
    public Collection<Map.Entry<K, V>> entries() {
        Collection<Map.Entry<K, V>> collection = this.f24801a;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<K, V>> c = mo17928c();
        this.f24801a = c;
        return c;
    }

    @Override // com.google.common.collect.Multimap
    public boolean equals(Object obj) {
        return Multimaps.m17943a(this, obj);
    }

    /* renamed from: f */
    public abstract Iterator<Map.Entry<K, V>> mo17925f();

    /* renamed from: g */
    public Iterator<V> mo18238g() {
        return Maps.m18031c(entries().iterator());
    }

    @Override // com.google.common.collect.Multimap
    public int hashCode() {
        return mo17630i().hashCode();
    }

    @Override // com.google.common.collect.Multimap
    /* renamed from: i */
    public Map<K, Collection<V>> mo17630i() {
        Map<K, Collection<V>> map = this.f24804d;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> b = mo17632b();
        this.f24804d = b;
        return b;
    }

    @Override // com.google.common.collect.Multimap
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.google.common.collect.Multimap
    public Set<K> keySet() {
        Set<K> set = this.f24802b;
        if (set != null) {
            return set;
        }
        Set<K> d = mo17927d();
        this.f24802b = d;
        return d;
    }

    @Override // com.google.common.collect.Multimap
    public boolean put(K k, V v) {
        return get(k).add(v);
    }

    @Override // com.google.common.collect.Multimap
    public boolean remove(Object obj, Object obj2) {
        Collection<V> collection = mo17630i().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return mo17630i().toString();
    }

    @Override // com.google.common.collect.Multimap
    public Collection<V> values() {
        Collection<V> collection = this.f24803c;
        if (collection != null) {
            return collection;
        }
        Collection<V> e = mo17926e();
        this.f24803c = e;
        return e;
    }
}
