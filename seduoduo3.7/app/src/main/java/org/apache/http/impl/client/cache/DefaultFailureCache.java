package org.apache.http.impl.client.cache;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes3.dex */
public class DefaultFailureCache implements FailureCache {

    /* renamed from: a */
    public final int f43545a;

    /* renamed from: b */
    public final ConcurrentMap<String, FailureCacheValue> f43546b;

    public DefaultFailureCache() {
        this(1000);
    }

    @Override // org.apache.http.impl.client.cache.FailureCache
    /* renamed from: a */
    public void mo1220a(String str) {
        if (str != null) {
            this.f43546b.remove(str);
            return;
        }
        throw new IllegalArgumentException("identifier may not be null");
    }

    @Override // org.apache.http.impl.client.cache.FailureCache
    /* renamed from: b */
    public int mo1219b(String str) {
        if (str != null) {
            FailureCacheValue failureCacheValue = this.f43546b.get(str);
            if (failureCacheValue != null) {
                return failureCacheValue.m1216b();
            }
            return 0;
        }
        throw new IllegalArgumentException("identifier may not be null");
    }

    @Override // org.apache.http.impl.client.cache.FailureCache
    /* renamed from: c */
    public void mo1218c(String str) {
        if (str != null) {
            m1225d(str);
            m1226b();
            return;
        }
        throw new IllegalArgumentException("identifier may not be null");
    }

    /* renamed from: d */
    public final void m1225d(String str) {
        for (int i = 0; i < 10; i++) {
            FailureCacheValue failureCacheValue = this.f43546b.get(str);
            if (failureCacheValue == null) {
                if (this.f43546b.putIfAbsent(str, new FailureCacheValue(str, 1)) == null) {
                    return;
                }
            } else {
                int b = failureCacheValue.m1216b();
                if (b != Integer.MAX_VALUE) {
                    if (this.f43546b.replace(str, failureCacheValue, new FailureCacheValue(str, b + 1))) {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public DefaultFailureCache(int i) {
        this.f43545a = i;
        this.f43546b = new ConcurrentHashMap();
    }

    /* renamed from: a */
    public final FailureCacheValue m1227a() {
        long j = Long.MAX_VALUE;
        FailureCacheValue failureCacheValue = null;
        for (Map.Entry<String, FailureCacheValue> entry : this.f43546b.entrySet()) {
            long a = entry.getValue().m1217a();
            if (a < j) {
                failureCacheValue = entry.getValue();
                j = a;
            }
        }
        return failureCacheValue;
    }

    /* renamed from: b */
    public final void m1226b() {
        FailureCacheValue a;
        if (this.f43546b.size() > this.f43545a && (a = m1227a()) != null) {
            this.f43546b.remove(a.m1215c(), a);
        }
    }
}
