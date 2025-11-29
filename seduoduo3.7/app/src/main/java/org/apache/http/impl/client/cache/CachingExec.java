package org.apache.http.impl.client.cache;

import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpMessage;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolException;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.client.cache.CacheResponseStatus;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpExecutionAware;
import org.apache.http.client.methods.HttpRequestWrapper;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.client.utils.DateUtils;
import org.apache.http.client.utils.URIUtils;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.impl.execchain.ClientExecChain;
import org.apache.http.message.BasicHttpResponse;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;
import org.apache.http.util.VersionInfo;

/* loaded from: classes3.dex */
public class CachingExec implements ClientExecChain {

    /* renamed from: e */
    public final CacheConfig f43491e;

    /* renamed from: f */
    public final ClientExecChain f43492f;

    /* renamed from: g */
    public final HttpCache f43493g;

    /* renamed from: h */
    public final CacheValidityPolicy f43494h;

    /* renamed from: i */
    public final CachedHttpResponseGenerator f43495i;

    /* renamed from: j */
    public final CacheableRequestPolicy f43496j;

    /* renamed from: k */
    public final CachedResponseSuitabilityChecker f43497k;

    /* renamed from: l */
    public final ConditionalRequestBuilder f43498l;

    /* renamed from: m */
    public final ResponseProtocolCompliance f43499m;

    /* renamed from: n */
    public final RequestProtocolCompliance f43500n;

    /* renamed from: o */
    public final ResponseCachingPolicy f43501o;

    /* renamed from: p */
    public final AsynchronousValidator f43502p;

    /* renamed from: a */
    public final AtomicLong f43487a = new AtomicLong();

    /* renamed from: b */
    public final AtomicLong f43488b = new AtomicLong();

    /* renamed from: c */
    public final AtomicLong f43489c = new AtomicLong();

    /* renamed from: d */
    public final Map<ProtocolVersion, String> f43490d = new HashMap(4);

    /* renamed from: q */
    public final Log f43503q = LogFactory.m2191c(CachingExec.class);

    public CachingExec(ClientExecChain clientExecChain, HttpCache httpCache, CacheConfig cacheConfig, AsynchronousValidator asynchronousValidator) {
        Args.m475a(clientExecChain, "HTTP backend");
        Args.m475a(httpCache, "HttpCache");
        this.f43491e = cacheConfig == null ? CacheConfig.f43443a : cacheConfig;
        this.f43492f = clientExecChain;
        this.f43493g = httpCache;
        this.f43494h = new CacheValidityPolicy();
        this.f43495i = new CachedHttpResponseGenerator(this.f43494h);
        this.f43496j = new CacheableRequestPolicy();
        this.f43497k = new CachedResponseSuitabilityChecker(this.f43494h, this.f43491e);
        this.f43498l = new ConditionalRequestBuilder();
        this.f43499m = new ResponseProtocolCompliance();
        this.f43500n = new RequestProtocolCompliance(this.f43491e.m1385n());
        this.f43501o = new ResponseCachingPolicy(this.f43491e.m1391h(), this.f43491e.m1386m(), this.f43491e.m1387l(), this.f43491e.m1389j());
        this.f43502p = asynchronousValidator;
    }

    @Override // org.apache.http.impl.execchain.ClientExecChain
    /* renamed from: a */
    public CloseableHttpResponse mo806a(HttpRoute httpRoute, HttpRequestWrapper httpRequestWrapper, HttpClientContext httpClientContext, HttpExecutionAware httpExecutionAware) throws IOException, HttpException {
        HttpHost c = httpClientContext.m518c();
        String a = m1300a((HttpMessage) httpRequestWrapper.m1997k());
        m1285a(httpClientContext, CacheResponseStatus.CACHE_MISS);
        if (m1299a((HttpRequest) httpRequestWrapper)) {
            m1285a(httpClientContext, CacheResponseStatus.CACHE_MODULE_RESPONSE);
            return Proxies.m1189a(new OptionsHttp11Response());
        }
        HttpResponse a2 = m1292a(httpRequestWrapper, httpClientContext);
        if (a2 != null) {
            return Proxies.m1189a(a2);
        }
        this.f43500n.m1185a(httpRequestWrapper);
        httpRequestWrapper.mo739a("Via", a);
        if (!this.f43496j.m1328a(httpRequestWrapper)) {
            this.f43503q.mo2143a("Request is not servable from cache");
            m1304a(httpClientContext.m518c(), httpRequestWrapper);
            return m1281b(httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware);
        }
        HttpCacheEntry e = m1274e(c, httpRequestWrapper);
        if (e != null) {
            return m1288a(httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware, e);
        }
        this.f43503q.mo2143a("Cache miss");
        return m1277c(httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware);
    }

    /* renamed from: a */
    public final boolean m1305a(int i) {
        return i == 500 || i == 502 || i == 503 || i == 504;
    }

    /* renamed from: b */
    public final Map<String, Variant> m1284b(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper) {
        try {
            return this.f43493g.mo1206a(httpHost, httpRequestWrapper);
        } catch (IOException e) {
            this.f43503q.mo2131c("Unable to retrieve variant entries from cache", e);
            return null;
        }
    }

    /* renamed from: c */
    public final CloseableHttpResponse m1277c(HttpRoute httpRoute, HttpRequestWrapper httpRequestWrapper, HttpClientContext httpClientContext, HttpExecutionAware httpExecutionAware) throws IOException, HttpException {
        HttpHost c = httpClientContext.m518c();
        m1275d(c, httpRequestWrapper);
        if (!m1296a(httpRequestWrapper)) {
            return Proxies.m1189a(new BasicHttpResponse(HttpVersion.f42566f, (int) TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED, "Gateway Timeout"));
        }
        Map<String, Variant> b = m1284b(c, httpRequestWrapper);
        if (b == null || b.isEmpty()) {
            return m1281b(httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware);
        }
        return m1289a(httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware, b);
    }

    /* renamed from: d */
    public final void m1275d(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper) {
        this.f43488b.getAndIncrement();
        if (this.f43503q.mo2127e()) {
            RequestLine h = httpRequestWrapper.mo702h();
            Log log = this.f43503q;
            log.mo2126e("Cache miss [host: " + httpHost + "; uri: " + h.getUri() + "]");
        }
    }

    /* renamed from: e */
    public final HttpCacheEntry m1274e(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper) {
        try {
            return this.f43493g.mo1198c(httpHost, httpRequestWrapper);
        } catch (IOException e) {
            this.f43503q.mo2131c("Unable to retrieve entries from cache", e);
            return null;
        }
    }

    /* renamed from: b */
    public final void m1279b(HttpContext httpContext) {
        this.f43489c.getAndIncrement();
        m1285a(httpContext, CacheResponseStatus.VALIDATED);
    }

    /* renamed from: b */
    public final CloseableHttpResponse m1282b(HttpRequestWrapper httpRequestWrapper, HttpContext httpContext, HttpCacheEntry httpCacheEntry, Date date) {
        if (m1283b(httpRequestWrapper, httpCacheEntry, date)) {
            return m1286a(httpContext);
        }
        return m1291a(httpRequestWrapper, httpContext, httpCacheEntry);
    }

    /* renamed from: b */
    public final boolean m1283b(HttpRequestWrapper httpRequestWrapper, HttpCacheEntry httpCacheEntry, Date date) {
        return this.f43494h.m1330m(httpCacheEntry) || (this.f43491e.m1386m() && this.f43494h.m1329n(httpCacheEntry)) || m1294a(httpRequestWrapper, httpCacheEntry, date);
    }

    /* renamed from: b */
    public CloseableHttpResponse m1281b(HttpRoute httpRoute, HttpRequestWrapper httpRequestWrapper, HttpClientContext httpClientContext, HttpExecutionAware httpExecutionAware) throws IOException, HttpException {
        Date a = m1306a();
        this.f43503q.mo2126e("Calling the backend");
        CloseableHttpResponse a2 = this.f43492f.mo806a(httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware);
        try {
            a2.mo739a("Via", m1300a(a2));
            return m1293a(httpRequestWrapper, httpClientContext, a, m1306a(), a2);
        } catch (IOException e) {
            a2.close();
            throw e;
        } catch (RuntimeException e2) {
            a2.close();
            throw e2;
        }
    }

    /* renamed from: c */
    public final void m1278c(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper) {
        this.f43487a.getAndIncrement();
        if (this.f43503q.mo2127e()) {
            RequestLine h = httpRequestWrapper.mo702h();
            Log log = this.f43503q;
            log.mo2126e("Cache hit [host: " + httpHost + "; uri: " + h.getUri() + "]");
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: c */
    public CloseableHttpResponse m1276c(HttpRoute httpRoute, HttpRequestWrapper httpRequestWrapper, HttpClientContext httpClientContext, HttpExecutionAware httpExecutionAware, HttpCacheEntry httpCacheEntry) throws IOException, HttpException {
        Date date;
        Date date2;
        CloseableHttpResponse closeableHttpResponse;
        HttpRequestWrapper a = this.f43498l.m1229a(httpRequestWrapper, httpCacheEntry);
        URI j = a.mo1433j();
        if (j != null) {
            try {
                a.m2001a(URIUtils.m1917a(j, httpRoute, httpClientContext.m1968p().m2043q()));
            } catch (URISyntaxException e) {
                throw new ProtocolException("Invalid URI: " + j, e);
            }
        }
        Date a2 = m1306a();
        CloseableHttpResponse a3 = this.f43492f.mo806a(httpRoute, a, httpClientContext, httpExecutionAware);
        Date a4 = m1306a();
        if (m1297a(a3, httpCacheEntry)) {
            a3.close();
            HttpRequestWrapper b = this.f43498l.m1228b(httpRequestWrapper, httpCacheEntry);
            Date a5 = m1306a();
            closeableHttpResponse = this.f43492f.mo806a(httpRoute, b, httpClientContext, httpExecutionAware);
            date = m1306a();
            date2 = a5;
        } else {
            date2 = a2;
            closeableHttpResponse = a3;
            date = a4;
        }
        closeableHttpResponse.mo739a("Via", m1300a(closeableHttpResponse));
        int d = closeableHttpResponse.mo696f().mo679d();
        if (d == 304 || d == 200) {
            m1279b(httpClientContext);
        }
        if (d == 304) {
            HttpCacheEntry a6 = this.f43493g.mo1203a(httpClientContext.m518c(), httpRequestWrapper, httpCacheEntry, closeableHttpResponse, date2, date);
            if (!this.f43497k.m1308e(httpRequestWrapper) || !this.f43497k.m1318a(httpRequestWrapper, a6, new Date())) {
                return this.f43495i.m1324a(httpRequestWrapper, a6);
            }
            return this.f43495i.m1325a(a6);
        } else if (!m1305a(d) || m1283b(httpRequestWrapper, httpCacheEntry, m1306a()) || !this.f43494h.m1352a(httpRequestWrapper, httpCacheEntry, date)) {
            return m1293a(a, httpClientContext, date2, date, closeableHttpResponse);
        } else {
            try {
                CloseableHttpResponse a7 = this.f43495i.m1324a(httpRequestWrapper, httpCacheEntry);
                a7.mo739a("Warning", "110 localhost \"Response is stale\"");
                closeableHttpResponse.close();
                return a7;
            } catch (Throwable th) {
                closeableHttpResponse.close();
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final CloseableHttpResponse m1280b(HttpRoute httpRoute, HttpRequestWrapper httpRequestWrapper, HttpClientContext httpClientContext, HttpExecutionAware httpExecutionAware, HttpCacheEntry httpCacheEntry) throws IOException, HttpException {
        return m1281b(httpRoute, this.f43498l.m1228b(httpRequestWrapper, httpCacheEntry), httpClientContext, httpExecutionAware);
    }

    /* renamed from: a */
    public final CloseableHttpResponse m1288a(HttpRoute httpRoute, HttpRequestWrapper httpRequestWrapper, HttpClientContext httpClientContext, HttpExecutionAware httpExecutionAware, HttpCacheEntry httpCacheEntry) throws IOException, HttpException {
        CloseableHttpResponse closeableHttpResponse;
        HttpHost c = httpClientContext.m518c();
        m1278c(c, httpRequestWrapper);
        Date a = m1306a();
        if (this.f43497k.m1322a(c, httpRequestWrapper, httpCacheEntry, a)) {
            this.f43503q.mo2143a("Cache hit");
            closeableHttpResponse = m1290a(httpRequestWrapper, httpClientContext, httpCacheEntry, a);
        } else if (!m1296a(httpRequestWrapper)) {
            this.f43503q.mo2143a("Cache entry not suitable but only-if-cached requested");
            closeableHttpResponse = m1286a(httpClientContext);
        } else if (httpCacheEntry.m2067i() != 304 || this.f43497k.m1308e(httpRequestWrapper)) {
            this.f43503q.mo2143a("Revalidating cache entry");
            return m1287a(httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware, httpCacheEntry, a);
        } else {
            this.f43503q.mo2143a("Cache entry not usable; calling backend");
            return m1281b(httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware);
        }
        httpClientContext.mo488a("http.route", httpRoute);
        httpClientContext.mo488a("http.target_host", c);
        httpClientContext.mo488a("http.request", httpRequestWrapper);
        httpClientContext.mo488a("http.response", closeableHttpResponse);
        httpClientContext.mo488a("http.request_sent", Boolean.TRUE);
        return closeableHttpResponse;
    }

    /* renamed from: a */
    public final CloseableHttpResponse m1287a(HttpRoute httpRoute, HttpRequestWrapper httpRequestWrapper, HttpClientContext httpClientContext, HttpExecutionAware httpExecutionAware, HttpCacheEntry httpCacheEntry, Date date) throws HttpException {
        try {
            if (this.f43502p == null || m1283b(httpRequestWrapper, httpCacheEntry, date) || !this.f43494h.m1338e(httpCacheEntry, date)) {
                return m1276c(httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware, httpCacheEntry);
            }
            this.f43503q.mo2126e("Serving stale with asynchronous revalidation");
            CloseableHttpResponse a = m1290a(httpRequestWrapper, httpClientContext, httpCacheEntry, date);
            this.f43502p.m1411a(this, httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware, httpCacheEntry);
            return a;
        } catch (IOException unused) {
            return m1282b(httpRequestWrapper, httpClientContext, httpCacheEntry, date);
        }
    }

    /* renamed from: a */
    public final HttpResponse m1292a(HttpRequestWrapper httpRequestWrapper, HttpContext httpContext) {
        HttpResponse httpResponse = null;
        for (RequestProtocolError requestProtocolError : this.f43500n.m1178g(httpRequestWrapper)) {
            m1285a(httpContext, CacheResponseStatus.CACHE_MODULE_RESPONSE);
            httpResponse = this.f43500n.m1184a(requestProtocolError);
        }
        return httpResponse;
    }

    /* renamed from: a */
    public final void m1304a(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper) {
        try {
            this.f43493g.mo1197d(httpHost, httpRequestWrapper);
        } catch (IOException e) {
            this.f43503q.mo2131c("Unable to flush invalidated entries from cache", e);
        }
    }

    /* renamed from: a */
    public final CloseableHttpResponse m1290a(HttpRequestWrapper httpRequestWrapper, HttpContext httpContext, HttpCacheEntry httpCacheEntry, Date date) {
        CloseableHttpResponse closeableHttpResponse;
        if (httpRequestWrapper.mo729d("If-None-Match") || httpRequestWrapper.mo729d("If-Modified-Since")) {
            closeableHttpResponse = this.f43495i.m1325a(httpCacheEntry);
        } else {
            closeableHttpResponse = this.f43495i.m1324a(httpRequestWrapper, httpCacheEntry);
        }
        m1285a(httpContext, CacheResponseStatus.CACHE_HIT);
        if (this.f43494h.m1342c(httpCacheEntry, date) > 0) {
            closeableHttpResponse.mo739a("Warning", "110 localhost \"Response is stale\"");
        }
        return closeableHttpResponse;
    }

    /* renamed from: a */
    public final CloseableHttpResponse m1286a(HttpContext httpContext) {
        m1285a(httpContext, CacheResponseStatus.CACHE_MODULE_RESPONSE);
        return Proxies.m1189a(new BasicHttpResponse(HttpVersion.f42566f, (int) TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED, "Gateway Timeout"));
    }

    /* renamed from: a */
    public final CloseableHttpResponse m1291a(HttpRequestWrapper httpRequestWrapper, HttpContext httpContext, HttpCacheEntry httpCacheEntry) {
        CloseableHttpResponse a = this.f43495i.m1324a(httpRequestWrapper, httpCacheEntry);
        m1285a(httpContext, CacheResponseStatus.CACHE_HIT);
        a.mo739a("Warning", "111 localhost \"Revalidation failed\"");
        return a;
    }

    /* renamed from: a */
    public final boolean m1296a(HttpRequestWrapper httpRequestWrapper) {
        for (Header header : httpRequestWrapper.mo740a("Cache-Control")) {
            for (HeaderElement headerElement : header.mo668c()) {
                if ("only-if-cached".equals(headerElement.getName())) {
                    this.f43503q.mo2126e("Request marked only-if-cached");
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public final boolean m1294a(HttpRequestWrapper httpRequestWrapper, HttpCacheEntry httpCacheEntry, Date date) {
        HeaderElement[] c;
        for (Header header : httpRequestWrapper.mo740a("Cache-Control")) {
            for (HeaderElement headerElement : header.mo668c()) {
                if ("max-stale".equals(headerElement.getName())) {
                    try {
                    } catch (NumberFormatException unused) {
                    }
                    if (this.f43494h.m1348a(httpCacheEntry, date) - this.f43494h.m1335h(httpCacheEntry) > Integer.parseInt(headerElement.getValue())) {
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
    public final String m1300a(HttpMessage httpMessage) {
        ProtocolVersion c = httpMessage.mo697c();
        String str = this.f43490d.get(c);
        if (str != null) {
            return str;
        }
        VersionInfo a = VersionInfo.m423a("org.apache.http.client", CachingExec.class.getClassLoader());
        String a2 = a != null ? a.m424a() : "UNAVAILABLE";
        int c2 = c.m2105c();
        int d = c.m2103d();
        String format = "http".equalsIgnoreCase(c.m2102e()) ? String.format("%d.%d localhost (Apache-HttpClient/%s (cache))", Integer.valueOf(c2), Integer.valueOf(d), a2) : String.format("%s/%d.%d localhost (Apache-HttpClient/%s (cache))", c.m2102e(), Integer.valueOf(c2), Integer.valueOf(d), a2);
        this.f43490d.put(c, format);
        return format;
    }

    /* renamed from: a */
    public final void m1285a(HttpContext httpContext, CacheResponseStatus cacheResponseStatus) {
        if (httpContext != null) {
            httpContext.mo488a("http.cache.response.status", cacheResponseStatus);
        }
    }

    /* renamed from: a */
    public Date m1306a() {
        return new Date();
    }

    /* renamed from: a */
    public boolean m1299a(HttpRequest httpRequest) {
        RequestLine h = httpRequest.mo702h();
        return "OPTIONS".equals(h.getMethod()) && "*".equals(h.getUri()) && "0".equals(httpRequest.mo727e("Max-Forwards").getValue());
    }

    /* renamed from: a */
    public final boolean m1297a(HttpResponse httpResponse, HttpCacheEntry httpCacheEntry) {
        Header a = httpCacheEntry.m2076a("Date");
        Header e = httpResponse.mo727e("Date");
        if (!(a == null || e == null)) {
            Date a2 = DateUtils.m1955a(a.getValue());
            Date a3 = DateUtils.m1955a(e.getValue());
            if (a2 != null && a3 != null && a3.before(a2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public CloseableHttpResponse m1289a(HttpRoute httpRoute, HttpRequestWrapper httpRequestWrapper, HttpClientContext httpClientContext, HttpExecutionAware httpExecutionAware, Map<String, Variant> map) throws IOException, HttpException {
        HttpRequestWrapper a = this.f43498l.m1230a(httpRequestWrapper, map);
        Date a2 = m1306a();
        CloseableHttpResponse a3 = this.f43492f.mo806a(httpRoute, a, httpClientContext, httpExecutionAware);
        try {
            Date a4 = m1306a();
            a3.mo739a("Via", m1300a(a3));
            if (a3.mo696f().mo679d() != 304) {
                return m1293a(httpRequestWrapper, httpClientContext, a2, a4, a3);
            }
            Header e = a3.mo727e("ETag");
            if (e == null) {
                this.f43503q.mo2128d("304 response did not contain ETag");
                IOUtils.m1193a(a3.mo701a());
                a3.close();
                return m1281b(httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware);
            }
            Variant variant = map.get(e.getValue());
            if (variant == null) {
                this.f43503q.mo2143a("304 response did not contain ETag matching one sent in If-None-Match");
                IOUtils.m1193a(a3.mo701a());
                a3.close();
                return m1281b(httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware);
            }
            HttpCacheEntry b = variant.m1138b();
            if (m1297a(a3, b)) {
                IOUtils.m1193a(a3.mo701a());
                a3.close();
                return m1280b(httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware, b);
            }
            m1279b(httpClientContext);
            HttpCacheEntry a5 = m1303a(httpClientContext.m518c(), a, a2, a4, a3, variant, b);
            a3.close();
            CloseableHttpResponse a6 = this.f43495i.m1324a(httpRequestWrapper, a5);
            m1301a(httpClientContext.m518c(), httpRequestWrapper, variant);
            return m1295a(httpRequestWrapper, a5) ? this.f43495i.m1325a(a5) : a6;
        } catch (IOException e2) {
            a3.close();
            throw e2;
        } catch (RuntimeException e3) {
            a3.close();
            throw e3;
        }
    }

    /* renamed from: a */
    public final HttpCacheEntry m1303a(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper, Date date, Date date2, CloseableHttpResponse closeableHttpResponse, Variant variant, HttpCacheEntry httpCacheEntry) throws IOException {
        try {
            try {
                httpCacheEntry = this.f43493g.mo1202a(httpHost, httpRequestWrapper, httpCacheEntry, closeableHttpResponse, date, date2, variant.m1139a());
            } catch (IOException e) {
                this.f43503q.mo2131c("Could not update cache entry", e);
            }
            return httpCacheEntry;
        } finally {
            closeableHttpResponse.close();
        }
    }

    /* renamed from: a */
    public final void m1301a(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper, Variant variant) {
        try {
            this.f43493g.mo1200a(httpHost, httpRequestWrapper, variant);
        } catch (IOException e) {
            this.f43503q.mo2131c("Could not update cache entry to reuse variant", e);
        }
    }

    /* renamed from: a */
    public final boolean m1295a(HttpRequestWrapper httpRequestWrapper, HttpCacheEntry httpCacheEntry) {
        return this.f43497k.m1308e(httpRequestWrapper) && this.f43497k.m1318a(httpRequestWrapper, httpCacheEntry, new Date());
    }

    /* renamed from: a */
    public CloseableHttpResponse m1293a(HttpRequestWrapper httpRequestWrapper, HttpClientContext httpClientContext, Date date, Date date2, CloseableHttpResponse closeableHttpResponse) throws IOException {
        this.f43503q.mo2126e("Handling Backend response");
        this.f43499m.m1159a(httpRequestWrapper, (HttpResponse) closeableHttpResponse);
        HttpHost c = httpClientContext.m518c();
        boolean a = this.f43501o.m1166a(httpRequestWrapper, closeableHttpResponse);
        this.f43493g.mo1205a(c, httpRequestWrapper, closeableHttpResponse);
        if (!a || m1302a(c, httpRequestWrapper, closeableHttpResponse)) {
            if (!a) {
                try {
                    this.f43493g.mo1199b(c, httpRequestWrapper);
                } catch (IOException e) {
                    this.f43503q.mo2131c("Unable to flush invalid cache entries", e);
                }
            }
            return closeableHttpResponse;
        }
        m1298a(httpRequestWrapper, closeableHttpResponse);
        return this.f43493g.mo1201a(c, (HttpRequest) httpRequestWrapper, closeableHttpResponse, date, date2);
    }

    /* renamed from: a */
    public final void m1298a(HttpRequest httpRequest, HttpResponse httpResponse) {
        Header e;
        if (httpResponse.mo696f().mo679d() == 304 && (e = httpRequest.mo727e("If-Modified-Since")) != null) {
            httpResponse.mo739a("Last-Modified", e.getValue());
        }
    }

    /* renamed from: a */
    public final boolean m1302a(HttpHost httpHost, HttpRequestWrapper httpRequestWrapper, HttpResponse httpResponse) {
        HttpCacheEntry httpCacheEntry;
        Header a;
        Header e;
        try {
            httpCacheEntry = this.f43493g.mo1198c(httpHost, httpRequestWrapper);
        } catch (IOException unused) {
            httpCacheEntry = null;
        }
        if (httpCacheEntry == null || (a = httpCacheEntry.m2076a("Date")) == null || (e = httpResponse.mo727e("Date")) == null) {
            return false;
        }
        Date a2 = DateUtils.m1955a(a.getValue());
        Date a3 = DateUtils.m1955a(e.getValue());
        if (a2 == null || a3 == null) {
            return false;
        }
        return a3.before(a2);
    }
}
