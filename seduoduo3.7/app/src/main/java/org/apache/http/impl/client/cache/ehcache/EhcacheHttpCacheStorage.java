package org.apache.http.impl.client.cache.ehcache;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import net.sf.ehcache.Ehcache;
import net.sf.ehcache.Element;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.cache.HttpCacheEntrySerializer;
import org.apache.http.client.cache.HttpCacheStorage;
import org.apache.http.client.cache.HttpCacheUpdateCallback;
import org.apache.http.client.cache.HttpCacheUpdateException;

/* loaded from: classes3.dex */
public class EhcacheHttpCacheStorage implements HttpCacheStorage {

    /* renamed from: a */
    public final Ehcache f43610a;

    /* renamed from: b */
    public final HttpCacheEntrySerializer f43611b;

    /* renamed from: c */
    public final int f43612c;

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[], java.io.Serializable] */
    @Override // org.apache.http.client.cache.HttpCacheStorage
    /* renamed from: a */
    public synchronized void mo1112a(String str, HttpCacheEntry httpCacheEntry) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f43611b.mo1223a(httpCacheEntry, byteArrayOutputStream);
        this.f43610a.put(new Element(str, (Serializable) byteArrayOutputStream.toByteArray()));
    }

    @Override // org.apache.http.client.cache.HttpCacheStorage
    /* renamed from: e */
    public synchronized void mo1107e(String str) {
        this.f43610a.remove(str);
    }

    @Override // org.apache.http.client.cache.HttpCacheStorage
    /* renamed from: a */
    public synchronized HttpCacheEntry mo1113a(String str) throws IOException {
        Element element = this.f43610a.get(str);
        if (element == null) {
            return null;
        }
        return this.f43611b.mo1224a(new ByteArrayInputStream((byte[]) element.getValue()));
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [byte[], java.io.Serializable] */
    @Override // org.apache.http.client.cache.HttpCacheStorage
    /* renamed from: a */
    public synchronized void mo1111a(String str, HttpCacheUpdateCallback httpCacheUpdateCallback) throws IOException, HttpCacheUpdateException {
        int i = 0;
        while (true) {
            Element element = this.f43610a.get(str);
            HttpCacheEntry httpCacheEntry = null;
            if (element != null) {
                httpCacheEntry = this.f43611b.mo1224a(new ByteArrayInputStream((byte[]) element.getValue()));
            }
            HttpCacheEntry a = httpCacheUpdateCallback.mo1399a(httpCacheEntry);
            if (httpCacheEntry == null) {
                mo1112a(str, a);
                return;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.f43611b.mo1223a(a, byteArrayOutputStream);
            if (!this.f43610a.replace(element, new Element(str, (Serializable) byteArrayOutputStream.toByteArray()))) {
                i++;
                if (i > this.f43612c) {
                    throw new HttpCacheUpdateException("Failed to update");
                }
            } else {
                return;
            }
        }
    }
}
