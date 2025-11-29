package org.apache.http.client.cache;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public interface HttpCacheEntrySerializer {
    /* renamed from: a */
    HttpCacheEntry mo1224a(InputStream inputStream) throws IOException;

    /* renamed from: a */
    void mo1223a(HttpCacheEntry httpCacheEntry, OutputStream outputStream) throws IOException;
}
