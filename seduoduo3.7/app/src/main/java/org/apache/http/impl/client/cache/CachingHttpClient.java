package org.apache.http.impl.client.cache;

import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.lang.reflect.UndeclaredThrowableException;
import java.net.URI;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpMessage;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolException;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.cache.CacheResponseStatus;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpRequestWrapper;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.cookie.DateParseException;
import org.apache.http.impl.cookie.DateUtils;
import org.apache.http.message.BasicHttpResponse;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;
import org.apache.http.util.VersionInfo;

@Deprecated
/* loaded from: classes3.dex */
public class CachingHttpClient implements HttpClient {

    /* renamed from: a */
    public final AtomicLong f43504a;

    /* renamed from: b */
    public final AtomicLong f43505b;

    /* renamed from: c */
    public final AtomicLong f43506c;

    /* renamed from: d */
    public final Map<ProtocolVersion, String> f43507d;

    /* renamed from: e */
    public final HttpClient f43508e;

    /* renamed from: f */
    public final HttpCache f43509f;

    /* renamed from: g */
    public final CacheValidityPolicy f43510g;

    /* renamed from: h */
    public final ResponseCachingPolicy f43511h;

    /* renamed from: i */
    public final CachedHttpResponseGenerator f43512i;

    /* renamed from: j */
    public final CacheableRequestPolicy f43513j;

    /* renamed from: k */
    public final CachedResponseSuitabilityChecker f43514k;

    /* renamed from: l */
    public final ConditionalRequestBuilder f43515l;

    /* renamed from: m */
    public final long f43516m;

    /* renamed from: n */
    public final boolean f43517n;

    /* renamed from: o */
    public final ResponseProtocolCompliance f43518o;

    /* renamed from: p */
    public final RequestProtocolCompliance f43519p;

    /* renamed from: q */
    public final AsynchronousValidator f43520q;

    /* renamed from: r */
    public final Log f43521r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class AsynchronousValidationRequest implements Runnable {

        /* renamed from: a */
        public final AsynchronousValidator f43522a;

        /* renamed from: b */
        public final CachingHttpClient f43523b;

        /* renamed from: c */
        public final HttpHost f43524c;

        /* renamed from: d */
        public final HttpRequestWrapper f43525d;

        /* renamed from: e */
        public final HttpContext f43526e;

        /* renamed from: f */
        public final HttpCacheEntry f43527f;

        /* renamed from: g */
        public final String f43528g;

        /* renamed from: h */
        public final Log f43529h = LogFactory.m2191c(AsynchronousValidationRequest.class);

        public AsynchronousValidationRequest(AsynchronousValidator asynchronousValidator, CachingHttpClient cachingHttpClient, HttpHost httpHost, HttpRequestWrapper httpRequestWrapper, HttpContext httpContext, HttpCacheEntry httpCacheEntry, String str) {
            this.f43522a = asynchronousValidator;
            this.f43523b = cachingHttpClient;
            this.f43524c = httpHost;
            this.f43525d = httpRequestWrapper;
            this.f43526e = httpContext;
            this.f43527f = httpCacheEntry;
            this.f43528g = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    this.f43523b.m1240c(this.f43524c, this.f43525d, this.f43526e, this.f43527f);
                } catch (IOException e) {
                    Log log = this.f43529h;
                    log.mo2143a("Asynchronous revalidation failed due to exception: " + e);
                } catch (ProtocolException e2) {
                    Log log2 = this.f43529h;
                    log2.mo2132c("ProtocolException thrown during asynchronous revalidation: " + e2);
                }
            } finally {
                this.f43522a.m1237a(this.f43528g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class AsynchronousValidator {

        /* renamed from: a */
        public final CachingHttpClient f43530a;

        /* renamed from: b */
        public final ExecutorService f43531b;

        /* renamed from: c */
        public final Set<String> f43532c;

        /* renamed from: d */
        public final CacheKeyGenerator f43533d;

        /* renamed from: e */
        public final Log f43534e;

        public AsynchronousValidator(CachingHttpClient cachingHttpClient, CacheConfig cacheConfig) {
            this(cachingHttpClient, new ThreadPoolExecutor(cacheConfig.m1396c(), cacheConfig.m1395d(), cacheConfig.m1397a(), TimeUnit.SECONDS, new ArrayBlockingQueue(cacheConfig.m1390i())));
        }

        /* renamed from: a */
        public synchronized void m1236a(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper, HttpContext httpContext, HttpCacheEntry httpCacheEntry) {
            String a = this.f43533d.m1357a(httpHost, httpRequestWrapper, httpCacheEntry);
            if (!this.f43532c.contains(a)) {
                try {
                    this.f43531b.execute(new AsynchronousValidationRequest(this, this.f43530a, httpHost, httpRequestWrapper, httpContext, httpCacheEntry, a));
                    this.f43532c.add(a);
                } catch (RejectedExecutionException e) {
                    Log log = this.f43534e;
                    log.mo2143a("Revalidation for [" + a + "] not scheduled: " + e);
                }
            }
        }

        public AsynchronousValidator(CachingHttpClient cachingHttpClient, ExecutorService executorService) {
            this.f43534e = LogFactory.m2191c(AsynchronousValidator.class);
            this.f43530a = cachingHttpClient;
            this.f43531b = executorService;
            this.f43532c = new HashSet();
            this.f43533d = new CacheKeyGenerator();
        }

        /* renamed from: a */
        public synchronized void m1237a(String str) {
            this.f43532c.remove(str);
        }
    }

    public CachingHttpClient(HttpClient httpClient, HttpCache httpCache, CacheConfig cacheConfig) {
        this.f43504a = new AtomicLong();
        this.f43505b = new AtomicLong();
        this.f43506c = new AtomicLong();
        this.f43507d = new HashMap(4);
        this.f43521r = LogFactory.m2191c(CachingHttpClient.class);
        Args.m475a(httpClient, "HttpClient");
        Args.m475a(httpCache, "HttpCache");
        Args.m475a(cacheConfig, "CacheConfig");
        this.f43516m = cacheConfig.m1391h();
        this.f43517n = cacheConfig.m1386m();
        this.f43508e = httpClient;
        this.f43509f = httpCache;
        this.f43510g = new CacheValidityPolicy();
        this.f43511h = new ResponseCachingPolicy(this.f43516m, this.f43517n, cacheConfig.m1387l(), cacheConfig.m1389j());
        this.f43512i = new CachedHttpResponseGenerator(this.f43510g);
        this.f43513j = new CacheableRequestPolicy();
        this.f43514k = new CachedResponseSuitabilityChecker(this.f43510g, cacheConfig);
        this.f43515l = new ConditionalRequestBuilder();
        this.f43518o = new ResponseProtocolCompliance();
        this.f43519p = new RequestProtocolCompliance(cacheConfig.m1385n());
        this.f43520q = m1251a(cacheConfig);
    }

    /* renamed from: a */
    public final AsynchronousValidator m1251a(CacheConfig cacheConfig) {
        if (cacheConfig.m1395d() > 0) {
            return new AsynchronousValidator(this, cacheConfig);
        }
        return null;
    }

    /* renamed from: a */
    public final boolean m1272a(int i) {
        return i == 500 || i == 502 || i == 503 || i == 504;
    }

    /* renamed from: b */
    public final HttpResponse m1246b(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper, HttpContext httpContext) throws IOException {
        m1239d(httpHost, httpRequestWrapper);
        if (!m1257a(httpRequestWrapper)) {
            return new BasicHttpResponse(HttpVersion.f42566f, (int) TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED, "Gateway Timeout");
        }
        Map<String, Variant> b = m1247b(httpHost, httpRequestWrapper);
        if (b == null || b.size() <= 0) {
            return m1266a(httpHost, httpRequestWrapper, httpContext);
        }
        return m1265a(httpHost, httpRequestWrapper, httpContext, b);
    }

    /* renamed from: c */
    public final void m1241c(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper) {
        this.f43504a.getAndIncrement();
        if (this.f43521r.mo2127e()) {
            RequestLine h = httpRequestWrapper.mo702h();
            Log log = this.f43521r;
            log.mo2126e("Cache hit [host: " + httpHost + "; uri: " + h.getUri() + "]");
        }
    }

    /* renamed from: d */
    public final void m1239d(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper) {
        this.f43505b.getAndIncrement();
        if (this.f43521r.mo2127e()) {
            RequestLine h = httpRequestWrapper.mo702h();
            Log log = this.f43521r;
            log.mo2126e("Cache miss [host: " + httpHost + "; uri: " + h.getUri() + "]");
        }
    }

    /* renamed from: e */
    public final HttpCacheEntry m1238e(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper) {
        try {
            return this.f43509f.mo1198c(httpHost, httpRequestWrapper);
        } catch (IOException e) {
            this.f43521r.mo2131c("Unable to retrieve entries from cache", e);
            return null;
        }
    }

    @Override // org.apache.http.client.HttpClient
    public HttpResponse execute(HttpHost httpHost, HttpRequest httpRequest) throws IOException {
        return execute(httpHost, httpRequest, (HttpContext) null);
    }

    @Override // org.apache.http.client.HttpClient
    public ClientConnectionManager getConnectionManager() {
        return this.f43508e.getConnectionManager();
    }

    @Override // org.apache.http.client.HttpClient
    public HttpParams getParams() {
        return this.f43508e.getParams();
    }

    @Override // org.apache.http.client.HttpClient
    public <T> T execute(HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler) throws IOException {
        return (T) execute(httpHost, httpRequest, responseHandler, null);
    }

    /* renamed from: a */
    public final <T> T m1258a(ResponseHandler<? extends T> responseHandler, HttpResponse httpResponse) throws Error, IOException {
        try {
            T a = responseHandler.mo1502a(httpResponse);
            IOUtils.m1193a(httpResponse.mo701a());
            return a;
        } catch (Exception e) {
            try {
                IOUtils.m1193a(httpResponse.mo701a());
            } catch (Exception e2) {
                this.f43521r.mo2131c("Error consuming content after an exception.", e2);
            }
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            } else if (e instanceof IOException) {
                throw ((IOException) e);
            } else {
                throw new UndeclaredThrowableException(e);
            }
        }
    }

    @Override // org.apache.http.client.HttpClient
    public <T> T execute(HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) throws IOException {
        return (T) m1258a(responseHandler, execute(httpHost, httpRequest, httpContext));
    }

    /* renamed from: c */
    public HttpResponse m1240c(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper, HttpContext httpContext, HttpCacheEntry httpCacheEntry) throws IOException, ProtocolException {
        Date date;
        HttpResponse httpResponse;
        HttpRequestWrapper a = this.f43515l.m1229a(httpRequestWrapper, httpCacheEntry);
        Date a2 = m1273a();
        HttpResponse execute = this.f43508e.execute(httpHost, a, httpContext);
        Date a3 = m1273a();
        if (m1259a(execute, httpCacheEntry)) {
            IOUtils.m1193a(execute.mo701a());
            HttpRequestWrapper b = this.f43515l.m1228b(httpRequestWrapper, httpCacheEntry);
            Date a4 = m1273a();
            httpResponse = this.f43508e.execute(httpHost, b, httpContext);
            a3 = m1273a();
            date = a4;
        } else {
            date = a2;
            httpResponse = execute;
        }
        Date date2 = a3;
        httpResponse.mo739a("Via", m1262a(httpResponse));
        int d = httpResponse.mo696f().mo679d();
        if (d == 304 || d == 200) {
            m1242b(httpContext);
        }
        if (d == 304) {
            HttpCacheEntry a5 = this.f43509f.mo1203a(httpHost, httpRequestWrapper, httpCacheEntry, httpResponse, date, date2);
            if (!this.f43514k.m1308e(httpRequestWrapper) || !this.f43514k.m1318a(httpRequestWrapper, a5, new Date())) {
                return this.f43512i.m1324a(httpRequestWrapper, a5);
            }
            return this.f43512i.m1325a(a5);
        } else if (!m1272a(d) || m1244b(httpRequestWrapper, httpCacheEntry, m1273a()) || !this.f43510g.m1352a(httpRequestWrapper, httpCacheEntry, date2)) {
            return m1269a(httpHost, a, date, date2, httpResponse);
        } else {
            CloseableHttpResponse a6 = this.f43512i.m1324a(httpRequestWrapper, httpCacheEntry);
            a6.mo739a("Warning", "110 localhost \"Response is stale\"");
            HttpEntity a7 = httpResponse.mo701a();
            if (a7 != null) {
                IOUtils.m1193a(a7);
            }
            return a6;
        }
    }

    @Override // org.apache.http.client.HttpClient
    public HttpResponse execute(HttpUriRequest httpUriRequest) throws IOException {
        return execute(httpUriRequest, (HttpContext) null);
    }

    @Override // org.apache.http.client.HttpClient
    public HttpResponse execute(HttpUriRequest httpUriRequest, HttpContext httpContext) throws IOException {
        URI j = httpUriRequest.mo1433j();
        return execute(new HttpHost(j.getHost(), j.getPort(), j.getScheme()), httpUriRequest, httpContext);
    }

    /* renamed from: b */
    public final Map<String, Variant> m1247b(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper) {
        try {
            return this.f43509f.mo1206a(httpHost, httpRequestWrapper);
        } catch (IOException e) {
            this.f43521r.mo2131c("Unable to retrieve variant entries from cache", e);
            return null;
        }
    }

    @Override // org.apache.http.client.HttpClient
    public <T> T execute(HttpUriRequest httpUriRequest, ResponseHandler<? extends T> responseHandler) throws IOException {
        return (T) execute(httpUriRequest, responseHandler, (HttpContext) null);
    }

    /* renamed from: b */
    public final void m1242b(HttpContext httpContext) {
        this.f43506c.getAndIncrement();
        m1249a(httpContext, CacheResponseStatus.VALIDATED);
    }

    @Override // org.apache.http.client.HttpClient
    public <T> T execute(HttpUriRequest httpUriRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) throws IOException {
        return (T) m1258a(responseHandler, execute(httpUriRequest, httpContext));
    }

    /* renamed from: b */
    public final HttpResponse m1243b(HttpRequestWrapper httpRequestWrapper, HttpContext httpContext, HttpCacheEntry httpCacheEntry, Date date) {
        if (m1244b(httpRequestWrapper, httpCacheEntry, date)) {
            return m1250a(httpContext);
        }
        return m1253a(httpRequestWrapper, httpContext, httpCacheEntry);
    }

    @Override // org.apache.http.client.HttpClient
    public HttpResponse execute(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws IOException {
        HttpRequestWrapper httpRequestWrapper;
        if (httpRequest instanceof HttpRequestWrapper) {
            httpRequestWrapper = (HttpRequestWrapper) httpRequest;
        } else {
            httpRequestWrapper = HttpRequestWrapper.m2000a(httpRequest);
        }
        String a = m1262a((HttpMessage) httpRequest);
        m1249a(httpContext, CacheResponseStatus.CACHE_MISS);
        if (m1261a((HttpRequest) httpRequestWrapper)) {
            m1249a(httpContext, CacheResponseStatus.CACHE_MODULE_RESPONSE);
            return new OptionsHttp11Response();
        }
        HttpResponse a2 = m1254a(httpRequestWrapper, httpContext);
        if (a2 != null) {
            return a2;
        }
        this.f43519p.m1185a(httpRequestWrapper);
        httpRequestWrapper.mo739a("Via", a);
        m1270a(httpHost, httpRequestWrapper);
        if (!this.f43513j.m1328a(httpRequestWrapper)) {
            this.f43521r.mo2143a("Request is not servable from cache");
            return m1266a(httpHost, httpRequestWrapper, httpContext);
        }
        HttpCacheEntry e = m1238e(httpHost, httpRequestWrapper);
        if (e != null) {
            return m1264a(httpHost, httpRequestWrapper, httpContext, e);
        }
        this.f43521r.mo2143a("Cache miss");
        return m1246b(httpHost, httpRequestWrapper, httpContext);
    }

    /* renamed from: a */
    public final HttpResponse m1264a(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper, HttpContext httpContext, HttpCacheEntry httpCacheEntry) throws ClientProtocolException, IOException {
        HttpResponse httpResponse;
        m1241c(httpHost, httpRequestWrapper);
        Date a = m1273a();
        if (this.f43514k.m1322a(httpHost, httpRequestWrapper, httpCacheEntry, a)) {
            this.f43521r.mo2143a("Cache hit");
            httpResponse = m1252a(httpRequestWrapper, httpContext, httpCacheEntry, a);
        } else if (!m1257a(httpRequestWrapper)) {
            this.f43521r.mo2143a("Cache entry not suitable but only-if-cached requested");
            httpResponse = m1250a(httpContext);
        } else {
            this.f43521r.mo2143a("Revalidating cache entry");
            return m1263a(httpHost, httpRequestWrapper, httpContext, httpCacheEntry, a);
        }
        if (httpContext != null) {
            httpContext.mo488a("http.target_host", httpHost);
            httpContext.mo488a("http.request", httpRequestWrapper);
            httpContext.mo488a("http.response", httpResponse);
            httpContext.mo488a("http.request_sent", Boolean.TRUE);
        }
        return httpResponse;
    }

    /* renamed from: b */
    public final boolean m1244b(HttpRequestWrapper httpRequestWrapper, HttpCacheEntry httpCacheEntry, Date date) {
        return this.f43510g.m1330m(httpCacheEntry) || (m1248b() && this.f43510g.m1329n(httpCacheEntry)) || m1255a(httpRequestWrapper, httpCacheEntry, date);
    }

    /* renamed from: b */
    public boolean m1248b() {
        return this.f43517n;
    }

    /* renamed from: b */
    public final HttpResponse m1245b(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper, HttpContext httpContext, HttpCacheEntry httpCacheEntry) throws IOException {
        return m1266a(httpHost, this.f43515l.m1228b(httpRequestWrapper, httpCacheEntry), httpContext);
    }

    public CachingHttpClient() {
        this(new DefaultHttpClient(), new BasicHttpCache(), new CacheConfig());
    }

    /* renamed from: a */
    public final HttpResponse m1263a(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper, HttpContext httpContext, HttpCacheEntry httpCacheEntry, Date date) throws ClientProtocolException {
        try {
            if (this.f43520q == null || m1244b(httpRequestWrapper, httpCacheEntry, date) || !this.f43510g.m1338e(httpCacheEntry, date)) {
                return m1240c(httpHost, httpRequestWrapper, httpContext, httpCacheEntry);
            }
            this.f43521r.mo2126e("Serving stale with asynchronous revalidation");
            HttpResponse a = m1252a(httpRequestWrapper, httpContext, httpCacheEntry, date);
            this.f43520q.m1236a(httpHost, httpRequestWrapper, httpContext, httpCacheEntry);
            return a;
        } catch (IOException unused) {
            return m1243b(httpRequestWrapper, httpContext, httpCacheEntry, date);
        } catch (ProtocolException e) {
            throw new ClientProtocolException(e);
        }
    }

    /* renamed from: a */
    public final HttpResponse m1254a(HttpRequestWrapper httpRequestWrapper, HttpContext httpContext) {
        HttpResponse httpResponse = null;
        for (RequestProtocolError requestProtocolError : this.f43519p.m1178g(httpRequestWrapper)) {
            m1249a(httpContext, CacheResponseStatus.CACHE_MODULE_RESPONSE);
            httpResponse = this.f43519p.m1184a(requestProtocolError);
        }
        return httpResponse;
    }

    /* renamed from: a */
    public final void m1270a(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper) {
        try {
            this.f43509f.mo1197d(httpHost, httpRequestWrapper);
        } catch (IOException e) {
            this.f43521r.mo2131c("Unable to flush invalidated entries from cache", e);
        }
    }

    /* renamed from: a */
    public final HttpResponse m1252a(HttpRequestWrapper httpRequestWrapper, HttpContext httpContext, HttpCacheEntry httpCacheEntry, Date date) {
        CloseableHttpResponse closeableHttpResponse;
        if (httpRequestWrapper.mo729d("If-None-Match") || httpRequestWrapper.mo729d("If-Modified-Since")) {
            closeableHttpResponse = this.f43512i.m1325a(httpCacheEntry);
        } else {
            closeableHttpResponse = this.f43512i.m1324a(httpRequestWrapper, httpCacheEntry);
        }
        m1249a(httpContext, CacheResponseStatus.CACHE_HIT);
        if (this.f43510g.m1342c(httpCacheEntry, date) > 0) {
            closeableHttpResponse.mo739a("Warning", "110 localhost \"Response is stale\"");
        }
        return closeableHttpResponse;
    }

    /* renamed from: a */
    public final HttpResponse m1250a(HttpContext httpContext) {
        m1249a(httpContext, CacheResponseStatus.CACHE_MODULE_RESPONSE);
        return new BasicHttpResponse(HttpVersion.f42566f, (int) TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED, "Gateway Timeout");
    }

    /* renamed from: a */
    public final HttpResponse m1253a(HttpRequestWrapper httpRequestWrapper, HttpContext httpContext, HttpCacheEntry httpCacheEntry) {
        CloseableHttpResponse a = this.f43512i.m1324a(httpRequestWrapper, httpCacheEntry);
        m1249a(httpContext, CacheResponseStatus.CACHE_HIT);
        a.mo739a("Warning", "111 localhost \"Revalidation failed\"");
        return a;
    }

    /* renamed from: a */
    public final boolean m1257a(HttpRequestWrapper httpRequestWrapper) {
        for (Header header : httpRequestWrapper.mo740a("Cache-Control")) {
            for (HeaderElement headerElement : header.mo668c()) {
                if ("only-if-cached".equals(headerElement.getName())) {
                    this.f43521r.mo2126e("Request marked only-if-cached");
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public final boolean m1255a(HttpRequestWrapper httpRequestWrapper, HttpCacheEntry httpCacheEntry, Date date) {
        HeaderElement[] c;
        for (Header header : httpRequestWrapper.mo740a("Cache-Control")) {
            for (HeaderElement headerElement : header.mo668c()) {
                if ("max-stale".equals(headerElement.getName())) {
                    try {
                    } catch (NumberFormatException unused) {
                    }
                    if (this.f43510g.m1348a(httpCacheEntry, date) - this.f43510g.m1335h(httpCacheEntry) > Integer.parseInt(headerElement.getValue())) {
                        return true;
                    }
                } else if ("min-fresh".equals(headerElement.getName()) || "max-age".equals(headerElement.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public final String m1262a(HttpMessage httpMessage) {
        ProtocolVersion c = httpMessage.mo697c();
        String str = this.f43507d.get(c);
        if (str != null) {
            return str;
        }
        VersionInfo a = VersionInfo.m423a("org.apache.http.client", CachingHttpClient.class.getClassLoader());
        String a2 = a != null ? a.m424a() : "UNAVAILABLE";
        String format = "http".equalsIgnoreCase(c.m2102e()) ? String.format("%d.%d localhost (Apache-HttpClient/%s (cache))", Integer.valueOf(c.m2105c()), Integer.valueOf(c.m2103d()), a2) : String.format("%s/%d.%d localhost (Apache-HttpClient/%s (cache))", c.m2102e(), Integer.valueOf(c.m2105c()), Integer.valueOf(c.m2103d()), a2);
        this.f43507d.put(c, format);
        return format;
    }

    /* renamed from: a */
    public final void m1249a(HttpContext httpContext, CacheResponseStatus cacheResponseStatus) {
        if (httpContext != null) {
            httpContext.mo488a("http.cache.response.status", cacheResponseStatus);
        }
    }

    /* renamed from: a */
    public Date m1273a() {
        return new Date();
    }

    /* renamed from: a */
    public boolean m1261a(HttpRequest httpRequest) {
        RequestLine h = httpRequest.mo702h();
        if (!"OPTIONS".equals(h.getMethod()) || !"*".equals(h.getUri())) {
            return false;
        }
        Header e = httpRequest.mo727e("Max-Forwards");
        return "0".equals(e != null ? e.getValue() : null);
    }

    /* renamed from: a */
    public HttpResponse m1266a(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper, HttpContext httpContext) throws IOException {
        Date a = m1273a();
        this.f43521r.mo2126e("Calling the backend");
        HttpResponse execute = this.f43508e.execute(httpHost, httpRequestWrapper, httpContext);
        execute.mo739a("Via", m1262a(execute));
        return m1269a(httpHost, httpRequestWrapper, a, m1273a(), execute);
    }

    /* renamed from: a */
    public final boolean m1259a(HttpResponse httpResponse, HttpCacheEntry httpCacheEntry) {
        Header a = httpCacheEntry.m2076a("Date");
        Header e = httpResponse.mo727e("Date");
        if (a == null || e == null) {
            return false;
        }
        try {
            return DateUtils.m874a(e.getValue()).before(DateUtils.m874a(a.getValue()));
        } catch (DateParseException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public HttpResponse m1265a(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper, HttpContext httpContext, Map<String, Variant> map) throws IOException {
        HttpRequestWrapper a = this.f43515l.m1230a(httpRequestWrapper, map);
        Date a2 = m1273a();
        HttpResponse execute = this.f43508e.execute(httpHost, a, httpContext);
        Date a3 = m1273a();
        execute.mo739a("Via", m1262a(execute));
        if (execute.mo696f().mo679d() != 304) {
            return m1269a(httpHost, httpRequestWrapper, a2, a3, execute);
        }
        Header e = execute.mo727e("ETag");
        if (e == null) {
            this.f43521r.mo2128d("304 response did not contain ETag");
            return m1266a(httpHost, httpRequestWrapper, httpContext);
        }
        Variant variant = map.get(e.getValue());
        if (variant == null) {
            this.f43521r.mo2143a("304 response did not contain ETag matching one sent in If-None-Match");
            return m1266a(httpHost, httpRequestWrapper, httpContext);
        }
        HttpCacheEntry b = variant.m1138b();
        if (m1259a(execute, b)) {
            IOUtils.m1193a(execute.mo701a());
            return m1245b(httpHost, httpRequestWrapper, httpContext, b);
        }
        m1242b(httpContext);
        HttpCacheEntry a4 = m1268a(httpHost, a, a2, a3, execute, variant, b);
        CloseableHttpResponse a5 = this.f43512i.m1324a(httpRequestWrapper, a4);
        m1267a(httpHost, httpRequestWrapper, variant);
        return m1256a(httpRequestWrapper, a4) ? this.f43512i.m1325a(a4) : a5;
    }

    /* renamed from: a */
    public final HttpCacheEntry m1268a(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper, Date date, Date date2, HttpResponse httpResponse, Variant variant, HttpCacheEntry httpCacheEntry) {
        try {
            return this.f43509f.mo1202a(httpHost, httpRequestWrapper, httpCacheEntry, httpResponse, date, date2, variant.m1139a());
        } catch (IOException e) {
            this.f43521r.mo2131c("Could not update cache entry", e);
            return httpCacheEntry;
        }
    }

    /* renamed from: a */
    public final void m1267a(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper, Variant variant) {
        try {
            this.f43509f.mo1200a(httpHost, httpRequestWrapper, variant);
        } catch (IOException e) {
            this.f43521r.mo2131c("Could not update cache entry to reuse variant", e);
        }
    }

    /* renamed from: a */
    public final boolean m1256a(HttpRequestWrapper httpRequestWrapper, HttpCacheEntry httpCacheEntry) {
        return this.f43514k.m1308e(httpRequestWrapper) && this.f43514k.m1318a(httpRequestWrapper, httpCacheEntry, new Date());
    }

    /* renamed from: a */
    public HttpResponse m1269a(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper, Date date, Date date2, HttpResponse httpResponse) throws IOException {
        this.f43521r.mo2126e("Handling Backend response");
        this.f43518o.m1159a(httpRequestWrapper, httpResponse);
        boolean a = this.f43511h.m1166a(httpRequestWrapper, httpResponse);
        this.f43509f.mo1205a(httpHost, httpRequestWrapper, httpResponse);
        if (a && !m1271a(httpHost, httpRequestWrapper, httpResponse)) {
            try {
                m1260a(httpRequestWrapper, httpResponse);
                return this.f43509f.mo1204a(httpHost, httpRequestWrapper, httpResponse, date, date2);
            } catch (IOException e) {
                this.f43521r.mo2131c("Unable to store entries in cache", e);
            }
        }
        if (!a) {
            try {
                this.f43509f.mo1199b(httpHost, httpRequestWrapper);
            } catch (IOException e2) {
                this.f43521r.mo2131c("Unable to flush invalid cache entries", e2);
            }
        }
        return httpResponse;
    }

    /* renamed from: a */
    public final void m1260a(HttpRequest httpRequest, HttpResponse httpResponse) {
        Header e;
        if (httpResponse.mo696f().mo679d() == 304 && (e = httpRequest.mo727e("If-Modified-Since")) != null) {
            httpResponse.mo739a("Last-Modified", e.getValue());
        }
    }

    /* renamed from: a */
    public final boolean m1271a(HttpHost httpHost, HttpRequest httpRequest, HttpResponse httpResponse) {
        HttpCacheEntry httpCacheEntry;
        Header a;
        Header e;
        try {
            httpCacheEntry = this.f43509f.mo1198c(httpHost, httpRequest);
        } catch (IOException unused) {
            httpCacheEntry = null;
        }
        if (httpCacheEntry == null || (a = httpCacheEntry.m2076a("Date")) == null || (e = httpResponse.mo727e("Date")) == null) {
            return false;
        }
        try {
            return DateUtils.m874a(e.getValue()).before(DateUtils.m874a(a.getValue()));
        } catch (DateParseException unused2) {
            return false;
        }
    }
}
