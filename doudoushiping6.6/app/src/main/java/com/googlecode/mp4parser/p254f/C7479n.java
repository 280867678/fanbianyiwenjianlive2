package com.googlecode.mp4parser.p254f;

import java.lang.Comparable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* renamed from: com.googlecode.mp4parser.f.n */
/* loaded from: classes4.dex */
public class C7479n<K extends Comparable, V> implements Map<K, V> {

    /* renamed from: a */
    TreeMap<K, V> f24966a = new TreeMap<>((Comparator<? super K>) new Comparator<K>() { // from class: com.googlecode.mp4parser.f.n.1
        /* renamed from: a */
        public int compare(K k, K k2) {
            return -k.compareTo(k2);
        }
    });

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return false;
    }

    public C7479n() {
    }

    public C7479n(K k, V v) {
        put(k, v);
    }

    @Override // java.util.Map
    public int size() {
        return this.f24966a.size();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f24966a.isEmpty();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f24966a.get(obj) != null;
    }

    @Override // java.util.Map
    public V get(Object obj) {
        if (!(obj instanceof Comparable)) {
            return null;
        }
        Comparable comparable = (Comparable) obj;
        if (isEmpty()) {
            return null;
        }
        Iterator<K> it2 = this.f24966a.keySet().iterator();
        K next = it2.next();
        while (true) {
            K k = next;
            if (!it2.hasNext()) {
                return this.f24966a.get(k);
            }
            if (comparable.compareTo(k) >= 0) {
                return this.f24966a.get(k);
            }
            next = it2.next();
        }
    }

    /* renamed from: a */
    public V put(K k, V v) {
        return this.f24966a.put(k, v);
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        if (!(obj instanceof Comparable)) {
            return null;
        }
        Comparable comparable = (Comparable) obj;
        if (isEmpty()) {
            return null;
        }
        Iterator<K> it2 = this.f24966a.keySet().iterator();
        K next = it2.next();
        while (true) {
            K k = next;
            if (!it2.hasNext()) {
                return this.f24966a.remove(k);
            }
            if (comparable.compareTo(k) >= 0) {
                return this.f24966a.remove(k);
            }
            next = it2.next();
        }
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        this.f24966a.putAll(map);
    }

    @Override // java.util.Map
    public void clear() {
        this.f24966a.clear();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return this.f24966a.keySet();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return this.f24966a.values();
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return this.f24966a.entrySet();
    }
}
