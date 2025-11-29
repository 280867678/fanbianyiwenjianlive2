package org.apache.http.impl.client.cache;

import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.cache.HttpCacheInvalidator;
import org.apache.http.client.cache.HttpCacheStorage;
import org.apache.http.client.cache.HttpCacheUpdateCallback;
import org.apache.http.client.cache.HttpCacheUpdateException;
import org.apache.http.client.cache.Resource;
import org.apache.http.client.cache.ResourceFactory;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpRequestWrapper;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.message.BasicHttpResponse;

/* loaded from: classes3.dex */
public class BasicHttpCache implements HttpCache {

    /* renamed from: a */
    public static final Set<String> f43423a = new HashSet(Arrays.asList("HEAD", "GET", "OPTIONS", "TRACE"));

    /* renamed from: b */
    public final CacheKeyGenerator f43424b;

    /* renamed from: c */
    public final ResourceFactory f43425c;

    /* renamed from: d */
    public final long f43426d;

    /* renamed from: e */
    public final CacheEntryUpdater f43427e;

    /* renamed from: f */
    public final CachedHttpResponseGenerator f43428f;

    /* renamed from: g */
    public final HttpCacheInvalidator f43429g;

    /* renamed from: h */
    public final HttpCacheStorage f43430h;

    /* renamed from: i */
    public final Log f43431i;

    public BasicHttpCache(ResourceFactory resourceFactory, HttpCacheStorage httpCacheStorage, CacheConfig cacheConfig, CacheKeyGenerator cacheKeyGenerator, HttpCacheInvalidator httpCacheInvalidator) {
        this.f43431i = LogFactory.m2191c(BasicHttpCache.class);
        this.f43425c = resourceFactory;
        this.f43424b = cacheKeyGenerator;
        this.f43427e = new CacheEntryUpdater(resourceFactory);
        this.f43426d = cacheConfig.m1391h();
        this.f43428f = new CachedHttpResponseGenerator();
        this.f43430h = httpCacheStorage;
        this.f43429g = httpCacheInvalidator;
    }

    @Override // org.apache.http.impl.client.cache.HttpCache
    /* renamed from: b */
    public void mo1199b(HttpHost httpHost, HttpRequest httpRequest) throws IOException {
        if (!f43423a.contains(httpRequest.mo702h().getMethod())) {
            this.f43430h.mo1107e(this.f43424b.m1358a(httpHost, httpRequest));
        }
    }

    /* renamed from: c */
    public void m1400c(HttpHost httpHost, final HttpRequest httpRequest, final HttpCacheEntry httpCacheEntry) throws IOException {
        String a = this.f43424b.m1358a(httpHost, httpRequest);
        final String a2 = this.f43424b.m1357a(httpHost, httpRequest, httpCacheEntry);
        this.f43430h.mo1112a(a2, httpCacheEntry);
        try {
            this.f43430h.mo1111a(a, new HttpCacheUpdateCallback() { // from class: org.apache.http.impl.client.cache.BasicHttpCache.1
                @Override // org.apache.http.client.cache.HttpCacheUpdateCallback
                /* renamed from: a */
                public HttpCacheEntry mo1399a(HttpCacheEntry httpCacheEntry2) throws IOException {
                    return BasicHttpCache.this.m1407a(httpRequest.mo702h().getUri(), httpCacheEntry2, httpCacheEntry, BasicHttpCache.this.f43424b.m1354a(httpRequest, httpCacheEntry), a2);
                }
            });
        } catch (HttpCacheUpdateException e) {
            Log log = this.f43431i;
            log.mo2131c("Could not update key [" + a + "]", e);
        }
    }

    @Override // org.apache.http.impl.client.cache.HttpCache
    /* renamed from: d */
    public void mo1197d(HttpHost httpHost, HttpRequest httpRequest) throws IOException {
        this.f43429g.mo1374a(httpHost, httpRequest);
    }

    @Override // org.apache.http.impl.client.cache.HttpCache
    /* renamed from: a */
    public void mo1205a(HttpHost httpHost, HttpRequest httpRequest, HttpResponse httpResponse) {
        if (!f43423a.contains(httpRequest.mo702h().getMethod())) {
            this.f43429g.mo1373a(httpHost, httpRequest, httpResponse);
        }
    }

    /* renamed from: a */
    public void m1406a(HttpHost httpHost, HttpRequest httpRequest, HttpCacheEntry httpCacheEntry) throws IOException {
        if (httpCacheEntry.m2064m()) {
            m1400c(httpHost, httpRequest, httpCacheEntry);
        } else {
            m1402b(httpHost, httpRequest, httpCacheEntry);
        }
    }

    /* renamed from: b */
    public void m1402b(HttpHost httpHost, HttpRequest httpRequest, HttpCacheEntry httpCacheEntry) throws IOException {
        this.f43430h.mo1112a(this.f43424b.m1358a(httpHost, httpRequest), httpCacheEntry);
    }

    /* renamed from: b */
    public boolean m1401b(HttpResponse httpResponse, Resource resource) {
        Header e;
        int d = httpResponse.mo696f().mo679d();
        if ((d != 200 && d != 206) || (e = httpResponse.mo727e("Content-Length")) == null) {
            return false;
        }
        try {
            return resource != null && resource.length() < ((long) Integer.parseInt(e.getValue()));
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    @Override // org.apache.http.impl.client.cache.HttpCache
    /* renamed from: a */
    public void mo1200a(HttpHost httpHost, final HttpRequest httpRequest, Variant variant) throws IOException {
        String a = this.f43424b.m1358a(httpHost, httpRequest);
        final HttpCacheEntry b = variant.m1138b();
        final String a2 = this.f43424b.m1354a(httpRequest, b);
        final String a3 = variant.m1139a();
        try {
            this.f43430h.mo1111a(a, new HttpCacheUpdateCallback() { // from class: org.apache.http.impl.client.cache.BasicHttpCache.2
                @Override // org.apache.http.client.cache.HttpCacheUpdateCallback
                /* renamed from: a */
                public HttpCacheEntry mo1399a(HttpCacheEntry httpCacheEntry) throws IOException {
                    return BasicHttpCache.this.m1407a(httpRequest.mo702h().getUri(), httpCacheEntry, b, a2, a3);
                }
            });
        } catch (HttpCacheUpdateException e) {
            Log log = this.f43431i;
            log.mo2131c("Could not update key [" + a + "]", e);
        }
    }

    @Override // org.apache.http.impl.client.cache.HttpCache
    /* renamed from: c */
    public HttpCacheEntry mo1198c(HttpHost httpHost, HttpRequest httpRequest) throws IOException {
        HttpCacheEntry a = this.f43430h.mo1113a(this.f43424b.m1358a(httpHost, httpRequest));
        if (a == null) {
            return null;
        }
        if (!a.m2064m()) {
            return a;
        }
        String str = a.m2065l().get(this.f43424b.m1354a(httpRequest, a));
        if (str == null) {
            return null;
        }
        return this.f43430h.mo1113a(str);
    }

    public BasicHttpCache(ResourceFactory resourceFactory, HttpCacheStorage httpCacheStorage, CacheConfig cacheConfig, CacheKeyGenerator cacheKeyGenerator) {
        this(resourceFactory, httpCacheStorage, cacheConfig, cacheKeyGenerator, new CacheInvalidator(cacheKeyGenerator, httpCacheStorage));
    }

    public BasicHttpCache(ResourceFactory resourceFactory, HttpCacheStorage httpCacheStorage, CacheConfig cacheConfig) {
        this(resourceFactory, httpCacheStorage, cacheConfig, new CacheKeyGenerator());
    }

    public BasicHttpCache(CacheConfig cacheConfig) {
        this(new HeapResourceFactory(), new BasicHttpCacheStorage(cacheConfig), cacheConfig);
    }

    public BasicHttpCache() {
        this(CacheConfig.f43443a);
    }

    /* renamed from: a */
    public CloseableHttpResponse m1404a(HttpResponse httpResponse, Resource resource) {
        Integer valueOf = Integer.valueOf(httpResponse.mo727e("Content-Length").getValue());
        BasicHttpResponse basicHttpResponse = new BasicHttpResponse(HttpVersion.f42566f, (int) TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_ISNOTX5CORE, "Bad Gateway");
        basicHttpResponse.mo734b("Content-Type", "text/plain;charset=UTF-8");
        byte[] bytes = String.format("Received incomplete response with Content-Length %d but actual body length %d", valueOf, Long.valueOf(resource.length())).getBytes();
        basicHttpResponse.mo734b("Content-Length", Integer.toString(bytes.length));
        basicHttpResponse.mo699a(new ByteArrayEntity(bytes));
        return Proxies.m1189a(basicHttpResponse);
    }

    /* renamed from: a */
    public HttpCacheEntry m1407a(String str, HttpCacheEntry httpCacheEntry, HttpCacheEntry httpCacheEntry2, String str2, String str3) throws IOException {
        if (httpCacheEntry == null) {
            httpCacheEntry = httpCacheEntry2;
        }
        Resource resource = null;
        if (httpCacheEntry.m2069g() != null) {
            resource = this.f43425c.mo1208a(str, httpCacheEntry.m2069g());
        }
        HashMap hashMap = new HashMap(httpCacheEntry.m2065l());
        hashMap.put(str2, str3);
        return new HttpCacheEntry(httpCacheEntry.m2071e(), httpCacheEntry.m2068h(), httpCacheEntry.m2066j(), httpCacheEntry.m2075b(), resource, hashMap, httpCacheEntry.m2070f());
    }

    @Override // org.apache.http.impl.client.cache.HttpCache
    /* renamed from: a */
    public HttpCacheEntry mo1203a(HttpHost httpHost, HttpRequest httpRequest, HttpCacheEntry httpCacheEntry, HttpResponse httpResponse, Date date, Date date2) throws IOException {
        HttpCacheEntry a = this.f43427e.m1383a(httpRequest.mo702h().getUri(), httpCacheEntry, date, date2, httpResponse);
        m1406a(httpHost, httpRequest, a);
        return a;
    }

    @Override // org.apache.http.impl.client.cache.HttpCache
    /* renamed from: a */
    public HttpCacheEntry mo1202a(HttpHost httpHost, HttpRequest httpRequest, HttpCacheEntry httpCacheEntry, HttpResponse httpResponse, Date date, Date date2, String str) throws IOException {
        HttpCacheEntry a = this.f43427e.m1383a(httpRequest.mo702h().getUri(), httpCacheEntry, date, date2, httpResponse);
        this.f43430h.mo1112a(str, a);
        return a;
    }

    @Override // org.apache.http.impl.client.cache.HttpCache
    /* renamed from: a */
    public HttpResponse mo1204a(HttpHost httpHost, HttpRequest httpRequest, HttpResponse httpResponse, Date date, Date date2) throws IOException {
        return mo1201a(httpHost, httpRequest, Proxies.m1189a(httpResponse), date, date2);
    }

    @Override // org.apache.http.impl.client.cache.HttpCache
    /* renamed from: a */
    public CloseableHttpResponse mo1201a(HttpHost httpHost, HttpRequest httpRequest, CloseableHttpResponse closeableHttpResponse, Date date, Date date2) throws IOException {
        SizeLimitedResponseReader a = m1405a(httpRequest, closeableHttpResponse);
        try {
            a.m1141g();
            if (a.m1142f()) {
                return a.m1144d();
            }
            Resource e = a.m1143e();
            if (m1401b(closeableHttpResponse, e)) {
                CloseableHttpResponse a2 = m1404a(closeableHttpResponse, e);
                closeableHttpResponse.close();
                return a2;
            }
            HttpCacheEntry httpCacheEntry = new HttpCacheEntry(date, date2, closeableHttpResponse.mo696f(), closeableHttpResponse.mo728e(), e, httpRequest.mo702h().getMethod());
            m1406a(httpHost, httpRequest, httpCacheEntry);
            CloseableHttpResponse a3 = this.f43428f.m1324a(HttpRequestWrapper.m1999a(httpRequest, httpHost), httpCacheEntry);
            closeableHttpResponse.close();
            return a3;
        } catch (Throwable th) {
            if (1 != 0) {
                closeableHttpResponse.close();
            }
            throw th;
        }
    }

    /* renamed from: a */
    public SizeLimitedResponseReader m1405a(HttpRequest httpRequest, CloseableHttpResponse closeableHttpResponse) {
        return new SizeLimitedResponseReader(this.f43425c, this.f43426d, httpRequest, closeableHttpResponse);
    }

    @Override // org.apache.http.impl.client.cache.HttpCache
    /* renamed from: a */
    public Map<String, Variant> mo1206a(HttpHost httpHost, HttpRequest httpRequest) throws IOException {
        HashMap hashMap = new HashMap();
        HttpCacheEntry a = this.f43430h.mo1113a(this.f43424b.m1358a(httpHost, httpRequest));
        if (a != null && a.m2064m()) {
            for (Map.Entry<String, String> entry : a.m2065l().entrySet()) {
                m1408a(entry.getKey(), entry.getValue(), hashMap);
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public final void m1408a(String str, String str2, Map<String, Variant> map) throws IOException {
        Header a;
        HttpCacheEntry a2 = this.f43430h.mo1113a(str2);
        if (a2 != null && (a = a2.m2076a("ETag")) != null) {
            map.put(a.getValue(), new Variant(str, str2, a2));
        }
    }
}
