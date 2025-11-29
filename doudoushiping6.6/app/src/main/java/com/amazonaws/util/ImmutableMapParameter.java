package com.amazonaws.util;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class ImmutableMapParameter<K, V> implements Map<K, V> {

    /* renamed from: a */
    private static final String f9180a = "This is an immutable map.";

    /* renamed from: b */
    private static final String f9181b = "Duplicate keys are provided.";

    /* renamed from: c */
    private final Map<K, V> f9182c;

    private ImmutableMapParameter(Map<K, V> map) {
        this.f9182c = map;
    }

    /* renamed from: a */
    public static <K, V> Builder<K, V> m61935a() {
        return new Builder<>();
    }

    /* renamed from: a */
    public static <K, V> ImmutableMapParameter<K, V> m61934a(K k, V v) {
        return new ImmutableMapParameter<>(Collections.singletonMap(k, v));
    }

    /* renamed from: a */
    public static <K, V> ImmutableMapParameter<K, V> m61933a(K k, V v, K k2, V v2) {
        HashMap hashMap = new HashMap();
        m61928b(hashMap, k, v);
        m61928b(hashMap, k2, v2);
        return new ImmutableMapParameter<>(hashMap);
    }

    /* renamed from: a */
    public static <K, V> ImmutableMapParameter<K, V> m61932a(K k, V v, K k2, V v2, K k3, V v3) {
        HashMap hashMap = new HashMap();
        m61928b(hashMap, k, v);
        m61928b(hashMap, k2, v2);
        m61928b(hashMap, k3, v3);
        return new ImmutableMapParameter<>(hashMap);
    }

    /* renamed from: a */
    public static <K, V> ImmutableMapParameter<K, V> m61931a(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        HashMap hashMap = new HashMap();
        m61928b(hashMap, k, v);
        m61928b(hashMap, k2, v2);
        m61928b(hashMap, k3, v3);
        m61928b(hashMap, k4, v4);
        return new ImmutableMapParameter<>(hashMap);
    }

    /* renamed from: a */
    public static <K, V> ImmutableMapParameter<K, V> m61930a(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        HashMap hashMap = new HashMap();
        m61928b(hashMap, k, v);
        m61928b(hashMap, k2, v2);
        m61928b(hashMap, k3, v3);
        m61928b(hashMap, k4, v4);
        m61928b(hashMap, k5, v5);
        return new ImmutableMapParameter<>(hashMap);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f9182c.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.f9182c.containsValue(obj);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return this.f9182c.entrySet();
    }

    @Override // java.util.Map
    public V get(Object obj) {
        return this.f9182c.get(obj);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f9182c.isEmpty();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return this.f9182c.keySet();
    }

    @Override // java.util.Map
    public int size() {
        return this.f9182c.size();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return this.f9182c.values();
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException(f9180a);
    }

    @Override // java.util.Map
    public V put(K k, V v) {
        throw new UnsupportedOperationException(f9180a);
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException(f9180a);
    }

    @Override // java.util.Map
    public V remove(Object obj) {
        throw new UnsupportedOperationException(f9180a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static <K, V> void m61928b(Map<K, V> map, K k, V v) {
        if (!map.containsKey(k)) {
            map.put(k, v);
            return;
        }
        throw new IllegalArgumentException(f9181b);
    }

    /* loaded from: classes2.dex */
    public static class Builder<K, V> {

        /* renamed from: a */
        private final Map<K, V> f9183a = new HashMap();

        /* renamed from: a */
        public Builder<K, V> m61926a(K k, V v) {
            ImmutableMapParameter.m61928b(this.f9183a, k, v);
            return this;
        }

        /* renamed from: a */
        public ImmutableMapParameter<K, V> m61927a() {
            HashMap hashMap = new HashMap();
            hashMap.putAll(this.f9183a);
            return new ImmutableMapParameter<>(hashMap);
        }
    }
}
