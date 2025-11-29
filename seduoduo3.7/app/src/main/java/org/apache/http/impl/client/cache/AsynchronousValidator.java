package org.apache.http.impl.client.cache;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.methods.HttpExecutionAware;
import org.apache.http.client.methods.HttpRequestWrapper;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.conn.routing.HttpRoute;

/* loaded from: classes3.dex */
public class AsynchronousValidator implements Closeable {

    /* renamed from: a */
    public final SchedulingStrategy f43418a;

    /* renamed from: e */
    public final Log f43422e = LogFactory.m2191c(AsynchronousValidator.class);

    /* renamed from: b */
    public final Set<String> f43419b = new HashSet();

    /* renamed from: c */
    public final CacheKeyGenerator f43420c = new CacheKeyGenerator();

    /* renamed from: d */
    public final FailureCache f43421d = new DefaultFailureCache();

    public AsynchronousValidator(SchedulingStrategy schedulingStrategy) {
        this.f43418a = schedulingStrategy;
    }

    /* renamed from: a */
    public synchronized void m1411a(CachingExec cachingExec, HttpRoute httpRoute, HttpRequestWrapper httpRequestWrapper, HttpClientContext httpClientContext, HttpExecutionAware httpExecutionAware, HttpCacheEntry httpCacheEntry) {
        String a = this.f43420c.m1357a(httpClientContext.m518c(), httpRequestWrapper, httpCacheEntry);
        if (!this.f43419b.contains(a)) {
            try {
                this.f43418a.mo1149a(new AsynchronousValidationRequest(this, cachingExec, httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware, httpCacheEntry, a, this.f43421d.mo1219b(a)));
                this.f43419b.add(a);
            } catch (RejectedExecutionException e) {
                Log log = this.f43422e;
                log.mo2143a("Revalidation for [" + a + "] not scheduled: " + e);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f43418a.close();
    }

    /* renamed from: e */
    public void m1410e(String str) {
        this.f43421d.mo1220a(str);
    }

    /* renamed from: f */
    public synchronized void m1409f(String str) {
        this.f43419b.remove(str);
    }

    /* renamed from: a */
    public void m1412a(String str) {
        this.f43421d.mo1218c(str);
    }
}
