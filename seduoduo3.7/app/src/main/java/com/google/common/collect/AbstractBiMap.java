package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class AbstractBiMap<K, V> extends ForwardingMap<K, V> implements BiMap<K, V>, Serializable {

    /* renamed from: a */
    public transient Map<K, V> f24758a;

    /* renamed from: b */
    public transient AbstractBiMap<V, K> f24759b;

    /* renamed from: c */
    public transient Set<K> f24760c;

    /* renamed from: d */
    public transient Set<V> f24761d;

    /* renamed from: e */
    public transient Set<Map.Entry<K, V>> f24762e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class BiMapEntry extends ForwardingMapEntry<K, V> {

        /* renamed from: a */
        public final Map.Entry<K, V> f24765a;

        public BiMapEntry(Map.Entry<K, V> entry) {
            this.f24765a = entry;
        }

        @Override // com.google.common.collect.ForwardingMapEntry, java.util.Map.Entry
        public V setValue(V v) {
            AbstractBiMap.this.mo18529d(v);
            Preconditions.m19018b(AbstractBiMap.this.entrySet().contains(this), "entry no longer in map");
            if (Objects.m19052a(v, getValue())) {
                return v;
            }
            Preconditions.m19026a(!AbstractBiMap.this.containsValue(v), "value already present: %s", v);
            V value = this.f24765a.setValue(v);
            Preconditions.m19018b(Objects.m19052a(v, AbstractBiMap.this.get(getKey())), "entry no longer in map");
            AbstractBiMap.this.m18751a(getKey(), true, value, v);
            return value;
        }

        @Override // com.google.common.collect.ForwardingMapEntry, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Map.Entry<K, V> mo16793q() {
            return this.f24765a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class EntrySet extends ForwardingSet<Map.Entry<K, V>> {

        /* renamed from: a */
        public final Set<Map.Entry<K, V>> f24766a;

        public EntrySet() {
            this.f24766a = AbstractBiMap.this.f24758a.entrySet();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractBiMap.this.clear();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return Maps.m18063a((Collection) mo16793q(), obj);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return m18493b(collection);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return AbstractBiMap.this.m18747s();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!this.f24766a.contains(obj)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            AbstractBiMap.this.f24759b.f24758a.remove(entry.getValue());
            this.f24766a.remove(entry);
            return true;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return m18484d(collection);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            return m18492c(collection);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return m18491r();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) m18494a(tArr);
        }

        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Set<Map.Entry<K, V>> mo16793q() {
            return this.f24766a;
        }
    }

    /* loaded from: classes2.dex */
    static class Inverse<K, V> extends AbstractBiMap<K, V> {
        @Override // com.google.common.collect.AbstractBiMap
        /* renamed from: c */
        public K mo18526c(K k) {
            return this.f24759b.mo18529d(k);
        }

        @Override // com.google.common.collect.AbstractBiMap
        /* renamed from: d */
        public V mo18529d(V v) {
            return this.f24759b.mo18526c(v);
        }

        @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public /* bridge */ /* synthetic */ Object mo16793q() {
            return AbstractBiMap.super.mo16793q();
        }

        @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.ForwardingMap, java.util.Map, com.google.common.collect.BiMap
        public /* bridge */ /* synthetic */ Collection values() {
            return AbstractBiMap.super.values();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ValueSet extends ForwardingSet<V> {

        /* renamed from: a */
        public final Set<V> f24767a;

        public ValueSet() {
            this.f24767a = AbstractBiMap.this.f24759b.keySet();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<V> iterator() {
            return Maps.m18031c(AbstractBiMap.this.entrySet().iterator());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return m18491r();
        }

        @Override // com.google.common.collect.ForwardingObject
        public String toString() {
            return m18490s();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) m18494a(tArr);
        }

        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Set<V> mo16793q() {
            return this.f24767a;
        }
    }

    /* renamed from: c */
    public K mo18526c(K k) {
        return k;
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public void clear() {
        this.f24758a.clear();
        this.f24759b.f24758a.clear();
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public boolean containsValue(Object obj) {
        return this.f24759b.containsKey(obj);
    }

    /* renamed from: d */
    public V mo18529d(V v) {
        return v;
    }

    /* renamed from: e */
    public final V m18749e(Object obj) {
        V remove = this.f24758a.remove(obj);
        m18748f(remove);
        return remove;
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f24762e;
        if (set != null) {
            return set;
        }
        EntrySet entrySet = new EntrySet();
        this.f24762e = entrySet;
        return entrySet;
    }

    /* renamed from: f */
    public final void m18748f(V v) {
        this.f24759b.f24758a.remove(v);
    }

    @Override // com.google.common.collect.BiMap
    /* renamed from: h */
    public BiMap<V, K> mo17668h() {
        return this.f24759b;
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f24760c;
        if (set != null) {
            return set;
        }
        KeySet keySet = new KeySet();
        this.f24760c = keySet;
        return keySet;
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public V put(K k, V v) {
        return m18752a(k, v, false);
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public V remove(Object obj) {
        if (containsKey(obj)) {
            return m18749e(obj);
        }
        return null;
    }

    /* renamed from: s */
    public Iterator<Map.Entry<K, V>> m18747s() {
        final Iterator<Map.Entry<K, V>> it = this.f24758a.entrySet().iterator();
        return new Iterator<Map.Entry<K, V>>() { // from class: com.google.common.collect.AbstractBiMap.1

            /* renamed from: a */
            public Map.Entry<K, V> f24763a;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return it.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                CollectPreconditions.m18681a(this.f24763a != null);
                V value = this.f24763a.getValue();
                it.remove();
                AbstractBiMap.this.m18748f(value);
                this.f24763a = null;
            }

            @Override // java.util.Iterator
            public Map.Entry<K, V> next() {
                this.f24763a = (Map.Entry) it.next();
                return new BiMapEntry(this.f24763a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class KeySet extends ForwardingSet<K> {
        public KeySet() {
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public void clear() {
            AbstractBiMap.this.clear();
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return Maps.m18062a(AbstractBiMap.this.entrySet().iterator());
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!contains(obj)) {
                return false;
            }
            AbstractBiMap.this.m18749e(obj);
            return true;
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return m18484d(collection);
        }

        @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            return m18492c(collection);
        }

        @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
        /* renamed from: q */
        public Set<K> mo16793q() {
            return AbstractBiMap.this.f24758a.keySet();
        }
    }

    @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public Map<K, V> mo16793q() {
        return this.f24758a;
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map, com.google.common.collect.BiMap
    public Set<V> values() {
        Set<V> set = this.f24761d;
        if (set != null) {
            return set;
        }
        ValueSet valueSet = new ValueSet();
        this.f24761d = valueSet;
        return valueSet;
    }

    /* renamed from: a */
    public final V m18752a(K k, V v, boolean z) {
        mo18526c(k);
        mo18529d(v);
        boolean containsKey = containsKey(k);
        if (containsKey && Objects.m19052a(v, get(k))) {
            return v;
        }
        if (z) {
            mo17668h().remove(v);
        } else {
            Preconditions.m19026a(!containsValue(v), "value already present: %s", v);
        }
        V put = this.f24758a.put(k, v);
        m18751a(k, containsKey, put, v);
        return put;
    }

    /* renamed from: a */
    public final void m18751a(K k, boolean z, V v, V v2) {
        if (z) {
            m18748f(v);
        }
        this.f24759b.f24758a.put(v2, k);
    }
}
