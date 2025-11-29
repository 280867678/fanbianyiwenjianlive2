package com.jess.arms.integration.cache;

import androidx.annotation.Nullable;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Set;

public class LruCache<K, V> implements Cache<K, V> {
    private final LinkedHashMap<K, V> cache = new LinkedHashMap(100, 0.75f, true);
    private int currentSize = 0;
    private final int initialMaxSize;
    private int maxSize;

    protected int getItemSize(V v) {
        return 1;
    }

    protected void onItemEvicted(K k, V v) {
    }

    public LruCache(int i) {
        this.initialMaxSize = i;
        this.maxSize = i;
    }

    public synchronized void setSizeMultiplier(float f) {
        if (f >= 0.0f) {
            this.maxSize = Math.round(((float) this.initialMaxSize) * f);
            evict();
        } else {
            throw new IllegalArgumentException("Multiplier must be >= 0");
        }
    }

    public synchronized int getMaxSize() {
        return this.maxSize;
    }

    public synchronized int size() {
        return this.currentSize;
    }

    public synchronized boolean containsKey(K k) {
        return this.cache.containsKey(k);
    }

    public synchronized Set<K> keySet() {
        return this.cache.keySet();
    }

    @Nullable
    public synchronized V get(K k) {
        return this.cache.get(k);
    }

    @Nullable
    public synchronized V put(K k, V v) {
        if (getItemSize(v) >= this.maxSize) {
            onItemEvicted(k, v);
            return null;
        }
        k = this.cache.put(k, v);
        if (v != null) {
            this.currentSize += getItemSize(v);
        }
        if (k != null) {
            this.currentSize -= getItemSize(k);
        }
        evict();
        return k;
    }

    @Nullable
    public synchronized V remove(K k) {
        k = this.cache.remove(k);
        if (k != null) {
            this.currentSize -= getItemSize(k);
        }
        return k;
    }

    public void clear() {
        trimToSize(0);
    }

    protected synchronized void trimToSize(int i) {
        while (this.currentSize > i) {
            Entry entry = (Entry) this.cache.entrySet().iterator().next();
            Object value = entry.getValue();
            this.currentSize -= getItemSize(value);
            Object key = entry.getKey();
            this.cache.remove(key);
            onItemEvicted(key, value);
        }
    }

    private void evict() {
        trimToSize(this.maxSize);
    }
}
