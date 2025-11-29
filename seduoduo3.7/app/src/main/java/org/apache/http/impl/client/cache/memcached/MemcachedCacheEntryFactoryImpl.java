package org.apache.http.impl.client.cache.memcached;

import org.apache.http.client.cache.HttpCacheEntry;

/* loaded from: classes3.dex */
public class MemcachedCacheEntryFactoryImpl implements MemcachedCacheEntryFactory {
    @Override // org.apache.http.impl.client.cache.memcached.MemcachedCacheEntryFactory
    /* renamed from: a */
    public MemcachedCacheEntry mo1119a(String str, HttpCacheEntry httpCacheEntry) {
        return new MemcachedCacheEntryImpl(str, httpCacheEntry);
    }

    @Override // org.apache.http.impl.client.cache.memcached.MemcachedCacheEntryFactory
    /* renamed from: a */
    public MemcachedCacheEntry mo1120a() {
        return new MemcachedCacheEntryImpl(null, null);
    }
}
