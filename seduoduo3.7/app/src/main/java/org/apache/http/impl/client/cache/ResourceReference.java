package org.apache.http.impl.client.cache;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.cache.Resource;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class ResourceReference extends PhantomReference<HttpCacheEntry> {

    /* renamed from: a */
    public final Resource f43580a;

    public ResourceReference(HttpCacheEntry httpCacheEntry, ReferenceQueue<HttpCacheEntry> referenceQueue) {
        super(httpCacheEntry, referenceQueue);
        Args.m475a(httpCacheEntry.m2069g(), "Resource");
        this.f43580a = httpCacheEntry.m2069g();
    }

    /* renamed from: a */
    public Resource m1171a() {
        return this.f43580a;
    }

    public boolean equals(Object obj) {
        return this.f43580a.equals(obj);
    }

    public int hashCode() {
        return this.f43580a.hashCode();
    }
}
