package com.eclipsesource.p057v8.utils;

import com.eclipsesource.p057v8.Releasable;
import com.eclipsesource.p057v8.V8Value;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.eclipsesource.v8.utils.V8Map */
public class V8Map<V> implements Map<V8Value, V>, Releasable {
    private Map<V8Value, V> map = new HashMap();
    private Map<V8Value, V8Value> twinMap = new HashMap();

    @Override // java.io.Closeable, java.lang.AutoCloseable, com.eclipsesource.p057v8.Releasable
    public void close() {
        clear();
    }

    @Override // com.eclipsesource.p057v8.Releasable
    @Deprecated
    public void release() {
        close();
    }

    public int size() {
        return this.map.size();
    }

    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    public boolean containsKey(Object obj) {
        return this.map.containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return this.map.containsValue(obj);
    }

    @Override // java.util.Map
    public V get(Object obj) {
        return this.map.get(obj);
    }

    public V put(V8Value v8Value, V v) {
        remove(v8Value);
        V8Value twin = v8Value.twin();
        this.twinMap.put(twin, twin);
        return this.map.put(twin, v);
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        V remove = this.map.remove(obj);
        V8Value remove2 = this.twinMap.remove(obj);
        if (remove2 != null) {
            remove2.close();
        }
        return remove;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.eclipsesource.v8.utils.V8Map<V> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public void putAll(Map<? extends V8Value, ? extends V> map2) {
        for (Map.Entry<? extends V8Value, ? extends V> entry : map2.entrySet()) {
            put((V8Value) entry.getKey(), entry.getValue());
        }
    }

    public void clear() {
        this.map.clear();
        for (V8Value v8Value : this.twinMap.keySet()) {
            v8Value.close();
        }
        this.twinMap.clear();
    }

    @Override // java.util.Map
    public Set<V8Value> keySet() {
        return this.map.keySet();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return this.map.values();
    }

    @Override // java.util.Map
    public Set<Map.Entry<V8Value, V>> entrySet() {
        return this.map.entrySet();
    }
}
