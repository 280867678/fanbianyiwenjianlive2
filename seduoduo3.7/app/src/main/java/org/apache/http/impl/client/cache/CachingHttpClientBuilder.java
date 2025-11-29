package org.apache.http.impl.client.cache;

import java.io.File;
import org.apache.http.client.cache.HttpCacheInvalidator;
import org.apache.http.client.cache.HttpCacheStorage;
import org.apache.http.client.cache.ResourceFactory;
import org.apache.http.impl.client.HttpClientBuilder;

/* loaded from: classes3.dex */
public class CachingHttpClientBuilder extends HttpClientBuilder {

    /* renamed from: ba */
    public ResourceFactory f43535ba;

    /* renamed from: ca */
    public HttpCacheStorage f43536ca;

    /* renamed from: da */
    public File f43537da;

    /* renamed from: ea */
    public CacheConfig f43538ea;

    /* renamed from: fa */
    public SchedulingStrategy f43539fa;

    /* renamed from: ga */
    public HttpCacheInvalidator f43540ga;

    /* renamed from: ha */
    public boolean f43541ha = true;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    @Override // org.apache.http.impl.client.HttpClientBuilder
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.apache.http.impl.execchain.ClientExecChain mo1234a(org.apache.http.impl.execchain.ClientExecChain r11) {
        /*
            r10 = this;
            org.apache.http.impl.client.cache.CacheConfig r0 = r10.f43538ea
            if (r0 == 0) goto L5
            goto L7
        L5:
            org.apache.http.impl.client.cache.CacheConfig r0 = org.apache.http.impl.client.cache.CacheConfig.f43443a
        L7:
            org.apache.http.client.cache.ResourceFactory r1 = r10.f43535ba
            if (r1 != 0) goto L1b
            java.io.File r1 = r10.f43537da
            if (r1 != 0) goto L15
            org.apache.http.impl.client.cache.HeapResourceFactory r1 = new org.apache.http.impl.client.cache.HeapResourceFactory
            r1.<init>()
            goto L1b
        L15:
            org.apache.http.impl.client.cache.FileResourceFactory r2 = new org.apache.http.impl.client.cache.FileResourceFactory
            r2.<init>(r1)
            goto L1c
        L1b:
            r2 = r1
        L1c:
            org.apache.http.client.cache.HttpCacheStorage r1 = r10.f43536ca
            if (r1 != 0) goto L3f
            java.io.File r1 = r10.f43537da
            if (r1 != 0) goto L2a
            org.apache.http.impl.client.cache.BasicHttpCacheStorage r1 = new org.apache.http.impl.client.cache.BasicHttpCacheStorage
            r1.<init>(r0)
            goto L3f
        L2a:
            org.apache.http.impl.client.cache.ManagedHttpCacheStorage r1 = new org.apache.http.impl.client.cache.ManagedHttpCacheStorage
            r1.<init>(r0)
            boolean r3 = r10.f43541ha
            if (r3 == 0) goto L3c
            org.apache.http.impl.client.cache.CachingHttpClientBuilder$1 r3 = new org.apache.http.impl.client.cache.CachingHttpClientBuilder$1
            r3.<init>()
            r10.m1458a(r3)
            goto L3f
        L3c:
            r10.m1458a(r1)
        L3f:
            r3 = r1
            org.apache.http.impl.client.cache.AsynchronousValidator r7 = r10.m1235a(r0)
            org.apache.http.impl.client.cache.CacheKeyGenerator r5 = new org.apache.http.impl.client.cache.CacheKeyGenerator
            r5.<init>()
            org.apache.http.client.cache.HttpCacheInvalidator r1 = r10.f43540ga
            if (r1 != 0) goto L52
            org.apache.http.impl.client.cache.CacheInvalidator r1 = new org.apache.http.impl.client.cache.CacheInvalidator
            r1.<init>(r5, r3)
        L52:
            r6 = r1
            org.apache.http.impl.client.cache.CachingExec r8 = new org.apache.http.impl.client.cache.CachingExec
            org.apache.http.impl.client.cache.BasicHttpCache r9 = new org.apache.http.impl.client.cache.BasicHttpCache
            r1 = r9
            r4 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            r8.<init>(r11, r9, r0, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.client.cache.CachingHttpClientBuilder.mo1234a(org.apache.http.impl.execchain.ClientExecChain):org.apache.http.impl.execchain.ClientExecChain");
    }

    /* renamed from: b */
    public final SchedulingStrategy m1233b(CacheConfig cacheConfig) {
        SchedulingStrategy schedulingStrategy = this.f43539fa;
        return schedulingStrategy != null ? schedulingStrategy : new ImmediateSchedulingStrategy(cacheConfig);
    }

    /* renamed from: a */
    public final AsynchronousValidator m1235a(CacheConfig cacheConfig) {
        if (cacheConfig.m1395d() <= 0) {
            return null;
        }
        AsynchronousValidator asynchronousValidator = new AsynchronousValidator(m1233b(cacheConfig));
        m1458a(asynchronousValidator);
        return asynchronousValidator;
    }
}
