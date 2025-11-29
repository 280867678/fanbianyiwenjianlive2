package org.apache.http.impl.client.cache.memcached;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import org.apache.http.client.cache.HttpCacheEntry;

/* loaded from: classes3.dex */
public class MemcachedCacheEntryImpl implements MemcachedCacheEntry {

    /* renamed from: a */
    public String f43613a;

    /* renamed from: b */
    public HttpCacheEntry f43614b;

    public MemcachedCacheEntryImpl(String str, HttpCacheEntry httpCacheEntry) {
        this.f43613a = str;
        this.f43614b = httpCacheEntry;
    }

    @Override // org.apache.http.impl.client.cache.memcached.MemcachedCacheEntry
    /* renamed from: a */
    public synchronized String mo1118a() {
        return this.f43613a;
    }

    @Override // org.apache.http.impl.client.cache.memcached.MemcachedCacheEntry
    /* renamed from: b */
    public synchronized byte[] mo1116b() {
        ByteArrayOutputStream byteArrayOutputStream;
        byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(this.f43613a);
            objectOutputStream.writeObject(this.f43614b);
            objectOutputStream.close();
        } catch (IOException e) {
            throw new MemcachedSerializationException(e);
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // org.apache.http.impl.client.cache.memcached.MemcachedCacheEntry
    /* renamed from: c */
    public synchronized HttpCacheEntry mo1115c() {
        return this.f43614b;
    }

    @Override // org.apache.http.impl.client.cache.memcached.MemcachedCacheEntry
    /* renamed from: a */
    public synchronized void mo1117a(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            String str = (String) objectInputStream.readObject();
            HttpCacheEntry httpCacheEntry = (HttpCacheEntry) objectInputStream.readObject();
            objectInputStream.close();
            byteArrayInputStream.close();
            this.f43613a = str;
            this.f43614b = httpCacheEntry;
        } catch (IOException e) {
            throw new MemcachedSerializationException(e);
        } catch (ClassNotFoundException e2) {
            throw new MemcachedSerializationException(e2);
        }
    }

    public MemcachedCacheEntryImpl() {
    }
}
