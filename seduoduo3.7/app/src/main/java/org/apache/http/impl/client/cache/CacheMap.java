package org.apache.http.impl.client.cache;

import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.http.client.cache.HttpCacheEntry;

/* loaded from: classes3.dex */
public final class CacheMap extends LinkedHashMap<String, HttpCacheEntry> {

    /* renamed from: a */
    public final int f43478a;

    public CacheMap(int i) {
        super(20, 0.75f, true);
        this.f43478a = i;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, HttpCacheEntry> entry) {
        return size() > this.f43478a;
    }
}
