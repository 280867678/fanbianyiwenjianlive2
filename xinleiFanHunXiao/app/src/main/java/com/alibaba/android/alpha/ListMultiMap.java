package com.alibaba.android.alpha;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class ListMultiMap<K, V> {
    private HashMap<K, List<V>> mInnerMap = new HashMap<>();
    private int mSize = 0;

    public void clear() {
        this.mInnerMap.clear();
        this.mSize = 0;
    }

    public boolean containsKey(K k) {
        return this.mInnerMap.containsKey(k);
    }

    public boolean containsValue(V v) {
        for (Map.Entry<K, List<V>> entry : this.mInnerMap.entrySet()) {
            List<V> value = entry.getValue();
            if (value != null && value.contains(v)) {
                return true;
            }
        }
        return false;
    }

    public boolean contains(K k, V v) {
        List<V> list;
        if (containsKey(k) && (list = get(k)) != null && !list.isEmpty()) {
            return list.contains(v);
        }
        return false;
    }

    public List<V> get(K k) {
        return this.mInnerMap.get(k);
    }

    public boolean isEmpty() {
        return this.mSize <= 0;
    }

    public void put(K k, V v) {
        if (this.mInnerMap.containsKey(k)) {
            this.mInnerMap.get(k).add(v);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(v);
            this.mInnerMap.put(k, arrayList);
        }
        this.mSize++;
    }

    public List<V> remove(K k) {
        List<V> remove = this.mInnerMap.remove(k);
        if (remove != null && !remove.isEmpty()) {
            this.mSize -= remove.size();
        }
        return remove;
    }

    public V remove(K k, V v) {
        List<V> list = this.mInnerMap.get(k);
        if (list == null || list.isEmpty() || !list.remove(v)) {
            return null;
        }
        this.mSize--;
        return v;
    }

    public V removeValue(V v) {
        boolean z = false;
        for (Map.Entry<K, List<V>> entry : this.mInnerMap.entrySet()) {
            List<V> value = entry.getValue();
            if (value != null && value.contains(v)) {
                value.remove(v);
                this.mSize--;
                z = true;
            }
        }
        if (z) {
            return v;
        }
        return null;
    }

    public int size() {
        return this.mSize;
    }

    public String toString() {
        return this.mInnerMap.toString();
    }
}
