package org.apache.http.impl.client.cache;

import java.io.IOException;
import java.util.Date;
import java.util.Map;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.methods.CloseableHttpResponse;

/* loaded from: classes3.dex */
public interface HttpCache {
    /* renamed from: a */
    Map<String, Variant> mo1206a(HttpHost httpHost, HttpRequest httpRequest) throws IOException;

    /* renamed from: a */
    HttpResponse mo1204a(HttpHost httpHost, HttpRequest httpRequest, HttpResponse httpResponse, Date date, Date date2) throws IOException;

    /* renamed from: a */
    HttpCacheEntry mo1203a(HttpHost httpHost, HttpRequest httpRequest, HttpCacheEntry httpCacheEntry, HttpResponse httpResponse, Date date, Date date2) throws IOException;

    /* renamed from: a */
    HttpCacheEntry mo1202a(HttpHost httpHost, HttpRequest httpRequest, HttpCacheEntry httpCacheEntry, HttpResponse httpResponse, Date date, Date date2, String str) throws IOException;

    /* renamed from: a */
    CloseableHttpResponse mo1201a(HttpHost httpHost, HttpRequest httpRequest, CloseableHttpResponse closeableHttpResponse, Date date, Date date2) throws IOException;

    /* renamed from: a */
    void mo1205a(HttpHost httpHost, HttpRequest httpRequest, HttpResponse httpResponse);

    /* renamed from: a */
    void mo1200a(HttpHost httpHost, HttpRequest httpRequest, Variant variant) throws IOException;

    /* renamed from: b */
    void mo1199b(HttpHost httpHost, HttpRequest httpRequest) throws IOException;

    /* renamed from: c */
    HttpCacheEntry mo1198c(HttpHost httpHost, HttpRequest httpRequest) throws IOException;

    /* renamed from: d */
    void mo1197d(HttpHost httpHost, HttpRequest httpRequest) throws IOException;
}
