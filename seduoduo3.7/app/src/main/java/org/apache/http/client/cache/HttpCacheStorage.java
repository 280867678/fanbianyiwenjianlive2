package org.apache.http.client.cache;

import java.io.IOException;

/* loaded from: classes3.dex */
public interface HttpCacheStorage {
    /* renamed from: a */
    HttpCacheEntry mo1113a(String str) throws IOException;

    /* renamed from: a */
    void mo1112a(String str, HttpCacheEntry httpCacheEntry) throws IOException;

    /* renamed from: a */
    void mo1111a(String str, HttpCacheUpdateCallback httpCacheUpdateCallback) throws IOException, HttpCacheUpdateException;

    /* renamed from: e */
    void mo1107e(String str) throws IOException;
}
