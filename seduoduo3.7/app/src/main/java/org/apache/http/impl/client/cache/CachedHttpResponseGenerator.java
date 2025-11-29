package org.apache.http.impl.client.cache;

import com.tencent.smtt.sdk.TbsListener;
import java.util.Date;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpRequestWrapper;
import org.apache.http.client.utils.DateUtils;
import org.apache.http.message.BasicHeader;
import org.apache.http.message.BasicHttpResponse;

/* loaded from: classes3.dex */
public class CachedHttpResponseGenerator {

    /* renamed from: a */
    public final CacheValidityPolicy f43480a;

    public CachedHttpResponseGenerator(CacheValidityPolicy cacheValidityPolicy) {
        this.f43480a = cacheValidityPolicy;
    }

    /* renamed from: a */
    public CloseableHttpResponse m1324a(HttpRequestWrapper httpRequestWrapper, HttpCacheEntry httpCacheEntry) {
        Date date = new Date();
        BasicHttpResponse basicHttpResponse = new BasicHttpResponse(HttpVersion.f42566f, httpCacheEntry.m2067i(), httpCacheEntry.m2072d());
        basicHttpResponse.mo736a(httpCacheEntry.m2075b());
        if (m1323b(httpRequestWrapper, httpCacheEntry)) {
            CacheEntity cacheEntity = new CacheEntity(httpCacheEntry);
            m1326a(basicHttpResponse, cacheEntity);
            basicHttpResponse.mo699a(cacheEntity);
        }
        long a = this.f43480a.m1348a(httpCacheEntry, date);
        if (a > 0) {
            if (a >= 2147483647L) {
                basicHttpResponse.mo734b("Age", "2147483648");
            } else {
                basicHttpResponse.mo734b("Age", "" + ((int) a));
            }
        }
        return Proxies.m1189a(basicHttpResponse);
    }

    /* renamed from: b */
    public final boolean m1323b(HttpRequestWrapper httpRequestWrapper, HttpCacheEntry httpCacheEntry) {
        return httpRequestWrapper.mo702h().getMethod().equals("GET") && httpCacheEntry.m2069g() != null;
    }

    public CachedHttpResponseGenerator() {
        this(new CacheValidityPolicy());
    }

    /* renamed from: a */
    public CloseableHttpResponse m1325a(HttpCacheEntry httpCacheEntry) {
        BasicHttpResponse basicHttpResponse = new BasicHttpResponse(HttpVersion.f42566f, (int) TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, "Not Modified");
        Header a = httpCacheEntry.m2076a("Date");
        if (a == null) {
            a = new BasicHeader("Date", DateUtils.m1952a(new Date()));
        }
        basicHttpResponse.mo738a(a);
        Header a2 = httpCacheEntry.m2076a("ETag");
        if (a2 != null) {
            basicHttpResponse.mo738a(a2);
        }
        Header a3 = httpCacheEntry.m2076a("Content-Location");
        if (a3 != null) {
            basicHttpResponse.mo738a(a3);
        }
        Header a4 = httpCacheEntry.m2076a("Expires");
        if (a4 != null) {
            basicHttpResponse.mo738a(a4);
        }
        Header a5 = httpCacheEntry.m2076a("Cache-Control");
        if (a5 != null) {
            basicHttpResponse.mo738a(a5);
        }
        Header a6 = httpCacheEntry.m2076a("Vary");
        if (a6 != null) {
            basicHttpResponse.mo738a(a6);
        }
        return Proxies.m1189a(basicHttpResponse);
    }

    /* renamed from: a */
    public final void m1326a(HttpResponse httpResponse, HttpEntity httpEntity) {
        if (!m1327a(httpResponse)) {
            httpResponse.mo731c(new BasicHeader("Content-Length", Long.toString(httpEntity.getContentLength())));
        }
    }

    /* renamed from: a */
    public final boolean m1327a(HttpResponse httpResponse) {
        return httpResponse.mo727e("Transfer-Encoding") != null;
    }
}
