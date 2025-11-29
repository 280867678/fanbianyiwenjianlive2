package org.apache.http.impl.client.cache.memcached;

import java.io.IOException;
import net.spy.memcached.CASResponse;
import net.spy.memcached.CASValue;
import net.spy.memcached.MemcachedClientIF;
import net.spy.memcached.OperationTimeoutException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.cache.HttpCacheStorage;
import org.apache.http.client.cache.HttpCacheUpdateCallback;
import org.apache.http.client.cache.HttpCacheUpdateException;

/* loaded from: classes3.dex */
public class MemcachedHttpCacheStorage implements HttpCacheStorage {

    /* renamed from: a */
    public static final Log f43615a = LogFactory.m2191c(MemcachedHttpCacheStorage.class);

    /* renamed from: b */
    public final MemcachedClientIF f43616b;

    /* renamed from: c */
    public final KeyHashingScheme f43617c;

    /* renamed from: d */
    public final MemcachedCacheEntryFactory f43618d;

    /* renamed from: e */
    public final int f43619e;

    @Override // org.apache.http.client.cache.HttpCacheStorage
    /* renamed from: a */
    public void mo1112a(String str, HttpCacheEntry httpCacheEntry) throws IOException {
        byte[] b = m1108b(str, httpCacheEntry);
        String b2 = m1109b(str);
        if (b2 != null) {
            try {
                this.f43616b.set(b2, 0, b);
            } catch (OperationTimeoutException e) {
                throw new MemcachedOperationTimeoutException(e);
            }
        }
    }

    /* renamed from: b */
    public final String m1109b(String str) {
        try {
            return this.f43617c.mo1105a(str);
        } catch (MemcachedKeyHashingException unused) {
            return null;
        }
    }

    @Override // org.apache.http.client.cache.HttpCacheStorage
    /* renamed from: e */
    public void mo1107e(String str) throws IOException {
        String b = m1109b(str);
        if (b != null) {
            try {
                this.f43616b.delete(b);
            } catch (OperationTimeoutException e) {
                throw new MemcachedOperationTimeoutException(e);
            }
        }
    }

    /* renamed from: b */
    public final byte[] m1108b(String str, HttpCacheEntry httpCacheEntry) throws IOException {
        try {
            return this.f43618d.mo1119a(str, httpCacheEntry).mo1116b();
        } catch (MemcachedSerializationException e) {
            IOException iOException = new IOException();
            iOException.initCause(e);
            throw iOException;
        }
    }

    /* renamed from: a */
    public final byte[] m1114a(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        Log log = f43615a;
        log.mo2128d("got a non-bytearray back from memcached: " + obj);
        return null;
    }

    /* renamed from: b */
    public final MemcachedCacheEntry m1110b(Object obj) {
        byte[] a = m1114a(obj);
        if (a == null) {
            return null;
        }
        MemcachedCacheEntry a2 = this.f43618d.mo1120a();
        try {
            a2.mo1117a(a);
            return a2;
        } catch (MemcachedSerializationException unused) {
            return null;
        }
    }

    @Override // org.apache.http.client.cache.HttpCacheStorage
    /* renamed from: a */
    public HttpCacheEntry mo1113a(String str) throws IOException {
        String b = m1109b(str);
        if (b == null) {
            return null;
        }
        try {
            MemcachedCacheEntry b2 = m1110b(this.f43616b.get(b));
            if (b2 != null && str.equals(b2.mo1118a())) {
                return b2.mo1115c();
            }
            return null;
        } catch (OperationTimeoutException e) {
            throw new MemcachedOperationTimeoutException(e);
        }
    }

    @Override // org.apache.http.client.cache.HttpCacheStorage
    /* renamed from: a */
    public void mo1111a(String str, HttpCacheUpdateCallback httpCacheUpdateCallback) throws HttpCacheUpdateException, IOException {
        String b = m1109b(str);
        if (b != null) {
            int i = 0;
            do {
                try {
                    CASValue sVar = this.f43616b.gets(b);
                    HttpCacheEntry httpCacheEntry = null;
                    MemcachedCacheEntry b2 = sVar == null ? null : m1110b(sVar.getValue());
                    if (b2 != null && !str.equals(b2.mo1118a())) {
                        b2 = null;
                    }
                    if (b2 != null) {
                        httpCacheEntry = b2.mo1115c();
                    }
                    HttpCacheEntry a = httpCacheUpdateCallback.mo1399a(httpCacheEntry);
                    if (httpCacheEntry == null) {
                        mo1112a(str, a);
                        return;
                    }
                    if (this.f43616b.cas(b, sVar.getCas(), m1108b(str, a)) != CASResponse.OK) {
                        i++;
                    } else {
                        return;
                    }
                } catch (OperationTimeoutException e) {
                    throw new MemcachedOperationTimeoutException(e);
                }
            } while (i <= this.f43619e);
            throw new HttpCacheUpdateException("Failed to update");
        }
        throw new HttpCacheUpdateException("couldn't generate cache key");
    }
}
