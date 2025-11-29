package com.googlecode.mp4parser.util;

import java.lang.Comparable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class RangeStartMap<K extends Comparable, V> implements Map<K, V> {
    TreeMap<K, V> base = new TreeMap<>(new Comparator<K>() {
        /* class com.googlecode.mp4parser.util.RangeStartMap.AnonymousClass1 */

        public int compare(K k, K k2) {
            return -k.compareTo(k2);
        }
    });

    public boolean containsValue(Object obj) {
        return false;
    }

    public RangeStartMap() {
    }

    public RangeStartMap(K k, V v) {
        put((Comparable) k, (Object) v);
    }

    public int size() {
        return this.base.size();
    }

    public boolean isEmpty() {
        return this.base.isEmpty();
    }

    public boolean containsKey(Object obj) {
        return this.base.get(obj) != null;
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
        Iterator<K> it2 = this.base.keySet().iterator();
        K next = it2.next();
        while (true) {
            K k = next;
            if (!it2.hasNext()) {
                return this.base.get(k);
            }
            if (comparable.compareTo(k) >= 0) {
                return this.base.get(k);
            }
            next = it2.next();
        }
    }

    public V put(K k, V v) {
        return this.base.put(k, v);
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
        Iterator<K> it2 = this.base.keySet().iterator();
        K next = it2.next();
        while (true) {
            K k = next;
            if (!it2.hasNext()) {
                return this.base.remove(k);
            }
            if (comparable.compareTo(k) >= 0) {
                return this.base.remove(k);
            }
            next = it2.next();
        }
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        this.base.putAll(map);
    }

    public void clear() {
        this.base.clear();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return this.base.keySet();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return this.base.values();
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return this.base.entrySet();
    }
}
