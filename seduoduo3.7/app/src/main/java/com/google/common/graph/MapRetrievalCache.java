package com.google.common.graph;

/* loaded from: classes2.dex */
public class MapRetrievalCache<K, V> extends MapIteratorCache<K, V> {

    /* renamed from: c */
    public transient CacheEntry<K, V> f25792c;

    /* renamed from: d */
    public transient CacheEntry<K, V> f25793d;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class CacheEntry<K, V> {

        /* renamed from: a */
        public final K f25794a;

        /* renamed from: b */
        public final V f25795b;

        public CacheEntry(K k, V v) {
            this.f25794a = k;
            this.f25795b = v;
        }
    }

    /* renamed from: a */
    public final void m17437a(K k, V v) {
        m17438a((CacheEntry) new CacheEntry<>(k, v));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.graph.MapIteratorCache
    /* renamed from: b */
    public V mo17436b(Object obj) {
        V c = mo17435c(obj);
        if (c != null) {
            return c;
        }
        V d = m17439d(obj);
        if (d != null) {
            m17437a((MapRetrievalCache<K, V>) obj, d);
        }
        return d;
    }

    @Override // com.google.common.graph.MapIteratorCache
    /* renamed from: c */
    public V mo17435c(Object obj) {
        V v = (V) super.mo17435c(obj);
        if (v != null) {
            return v;
        }
        CacheEntry<K, V> cacheEntry = this.f25792c;
        if (cacheEntry != null && cacheEntry.f25794a == obj) {
            return cacheEntry.f25795b;
        }
        CacheEntry<K, V> cacheEntry2 = this.f25793d;
        if (cacheEntry2 == null || cacheEntry2.f25794a != obj) {
            return null;
        }
        m17438a((CacheEntry) cacheEntry2);
        return cacheEntry2.f25795b;
    }

    /* renamed from: a */
    public final void m17438a(CacheEntry<K, V> cacheEntry) {
        this.f25793d = this.f25792c;
        this.f25792c = cacheEntry;
    }
}
