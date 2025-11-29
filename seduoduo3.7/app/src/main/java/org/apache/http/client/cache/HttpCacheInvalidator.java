package org.apache.http.client.cache;

import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;

/* loaded from: classes3.dex */
public interface HttpCacheInvalidator {
    /* renamed from: a */
    void mo1374a(HttpHost httpHost, HttpRequest httpRequest);

    /* renamed from: a */
    void mo1373a(HttpHost httpHost, HttpRequest httpRequest, HttpResponse httpResponse);
}
