package org.apache.http.impl.client.cache;

import java.io.Closeable;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.cache.HttpCacheStorage;
import org.apache.http.client.cache.HttpCacheUpdateCallback;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class ManagedHttpCacheStorage implements HttpCacheStorage, Closeable {

    /* renamed from: a */
    public final CacheMap f43565a;

    /* renamed from: b */
    public final ReferenceQueue<HttpCacheEntry> f43566b = new ReferenceQueue<>();

    /* renamed from: c */
    public final Set<ResourceReference> f43567c = new HashSet();

    /* renamed from: d */
    public final AtomicBoolean f43568d = new AtomicBoolean(true);

    public ManagedHttpCacheStorage(CacheConfig cacheConfig) {
        this.f43565a = new CacheMap(cacheConfig.m1392g());
    }

    /* renamed from: a */
    public final void m1191a() throws IllegalStateException {
        if (!this.f43568d.get()) {
            throw new IllegalStateException("Cache has been shut down");
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f43568d.compareAndSet(true, false)) {
            synchronized (this) {
                while (true) {
                    ResourceReference resourceReference = (ResourceReference) this.f43566b.poll();
                    if (resourceReference != null) {
                        this.f43567c.remove(resourceReference);
                        resourceReference.m1171a().mo1212a();
                    }
                }
            }
        }
    }

    @Override // org.apache.http.client.cache.HttpCacheStorage
    /* renamed from: e */
    public void mo1107e(String str) throws IOException {
        Args.m475a(str, "URL");
        m1191a();
        synchronized (this) {
            this.f43565a.remove(str);
        }
    }

    public void shutdown() {
        if (this.f43568d.compareAndSet(true, false)) {
            synchronized (this) {
                this.f43565a.clear();
                for (ResourceReference resourceReference : this.f43567c) {
                    resourceReference.m1171a().mo1212a();
                }
                this.f43567c.clear();
                while (this.f43566b.poll() != null) {
                }
            }
        }
    }

    /* renamed from: a */
    public final void m1190a(HttpCacheEntry httpCacheEntry) {
        if (httpCacheEntry.m2069g() != null) {
            this.f43567c.add(new ResourceReference(httpCacheEntry, this.f43566b));
        }
    }

    @Override // org.apache.http.client.cache.HttpCacheStorage
    /* renamed from: a */
    public void mo1112a(String str, HttpCacheEntry httpCacheEntry) throws IOException {
        Args.m475a(str, "URL");
        Args.m475a(httpCacheEntry, "Cache entry");
        m1191a();
        synchronized (this) {
            this.f43565a.put(str, httpCacheEntry);
            m1190a(httpCacheEntry);
        }
    }

    @Override // org.apache.http.client.cache.HttpCacheStorage
    /* renamed from: a */
    public HttpCacheEntry mo1113a(String str) throws IOException {
        HttpCacheEntry httpCacheEntry;
        Args.m475a(str, "URL");
        m1191a();
        synchronized (this) {
            httpCacheEntry = this.f43565a.get(str);
        }
        return httpCacheEntry;
    }

    @Override // org.apache.http.client.cache.HttpCacheStorage
    /* renamed from: a */
    public void mo1111a(String str, HttpCacheUpdateCallback httpCacheUpdateCallback) throws IOException {
        Args.m475a(str, "URL");
        Args.m475a(httpCacheUpdateCallback, "Callback");
        m1191a();
        synchronized (this) {
            HttpCacheEntry httpCacheEntry = this.f43565a.get(str);
            HttpCacheEntry a = httpCacheUpdateCallback.mo1399a(httpCacheEntry);
            this.f43565a.put(str, a);
            if (httpCacheEntry != a) {
                m1190a(a);
            }
        }
    }
}
