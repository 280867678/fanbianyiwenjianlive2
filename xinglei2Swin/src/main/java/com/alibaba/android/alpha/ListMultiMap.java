package com.alibaba.android.alpha;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

public class ListMultiMap<K, V> {
    private HashMap<K, List<V>> mInnerMap = new HashMap();
    private int mSize = 0;

    public void clear() {
        this.mInnerMap.clear();
        this.mSize = 0;
    }

    public boolean containsKey(K k) {
        return this.mInnerMap.containsKey(k);
    }

    public boolean containsValue(V v) {
        for (Entry value : this.mInnerMap.entrySet()) {
            List list = (List) value.getValue();
            if (list != null && list.contains(v)) {
                return true;
            }
        }
        return null;
    }

    public boolean contains(K k, V v) {
        if (!containsKey(k)) {
            return false;
        }
        k = get(k);
        if (k != null) {
            if (!k.isEmpty()) {
                return k.contains(v);
            }
        }
        return false;
    }

    public List<V> get(K k) {
        return (List) this.mInnerMap.get(k);
    }

    public boolean isEmpty() {
        return this.mSize <= 0;
    }

    public void put(K k, V v) {
        if (this.mInnerMap.containsKey(k)) {
            ((List) this.mInnerMap.get(k)).add(v);
        } else {
            List arrayList = new ArrayList();
            arrayList.add(v);
            this.mInnerMap.put(k, arrayList);
        }
        this.mSize++;
    }

    public List<V> remove(K k) {
        List list = (List) this.mInnerMap.remove(k);
        if (!(list == null || list.isEmpty())) {
            this.mSize -= list.size();
        }
        return list;
    }

    public V remove(K k, V v) {
        List list = (List) this.mInnerMap.get(k);
        if (list == null || list.isEmpty() || list.remove(v) == null) {
            return null;
        }
        this.mSize--;
        return v;
    }

    public V removeValue(V v) {
        Object obj = null;
        for (Entry value : this.mInnerMap.entrySet()) {
            List list = (List) value.getValue();
            if (list != null && list.contains(v)) {
                list.remove(v);
                this.mSize--;
                obj = 1;
            }
        }
        return obj != null ? v : null;
    }

    public int size() {
        return this.mSize;
    }

    public String toString() {
        return this.mInnerMap.toString();
    }
}
