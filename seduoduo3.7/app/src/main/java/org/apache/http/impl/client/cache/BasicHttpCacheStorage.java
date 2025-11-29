package org.apache.http.impl.client.cache;

import java.io.IOException;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.cache.HttpCacheStorage;
import org.apache.http.client.cache.HttpCacheUpdateCallback;

/* loaded from: classes3.dex */
public class BasicHttpCacheStorage implements HttpCacheStorage {

    /* renamed from: a */
    public final CacheMap f43439a;

    public BasicHttpCacheStorage(CacheConfig cacheConfig) {
        this.f43439a = new CacheMap(cacheConfig.m1392g());
    }

    @Override // org.apache.http.client.cache.HttpCacheStorage
    /* renamed from: a */
    public synchronized void mo1112a(String str, HttpCacheEntry httpCacheEntry) throws IOException {
        this.f43439a.put(str, httpCacheEntry);
    }

    @Override // org.apache.http.client.cache.HttpCacheStorage
    /* renamed from: e */
    public synchronized void mo1107e(String str) throws IOException {
        this.f43439a.remove(str);
    }

    @Override // org.apache.http.client.cache.HttpCacheStorage
    /* renamed from: a */
    public synchronized HttpCacheEntry mo1113a(String str) throws IOException {
        return this.f43439a.get(str);
    }

    @Override // org.apache.http.client.cache.HttpCacheStorage
    /* renamed from: a */
    public synchronized void mo1111a(String str, HttpCacheUpdateCallback httpCacheUpdateCallback) throws IOException {
        this.f43439a.put(str, httpCacheUpdateCallback.mo1399a(this.f43439a.get(str)));
    }
}
