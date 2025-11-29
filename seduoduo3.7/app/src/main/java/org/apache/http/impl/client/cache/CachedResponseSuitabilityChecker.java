package org.apache.http.impl.client.cache;

import java.util.Date;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.utils.DateUtils;

/* loaded from: classes3.dex */
public class CachedResponseSuitabilityChecker {

    /* renamed from: a */
    public final Log f43481a = LogFactory.m2191c(CachedResponseSuitabilityChecker.class);

    /* renamed from: b */
    public final boolean f43482b;

    /* renamed from: c */
    public final boolean f43483c;

    /* renamed from: d */
    public final float f43484d;

    /* renamed from: e */
    public final long f43485e;

    /* renamed from: f */
    public final CacheValidityPolicy f43486f;

    public CachedResponseSuitabilityChecker(CacheValidityPolicy cacheValidityPolicy, CacheConfig cacheConfig) {
        this.f43486f = cacheValidityPolicy;
        this.f43482b = cacheConfig.m1386m();
        this.f43483c = cacheConfig.m1388k();
        this.f43484d = cacheConfig.m1394e();
        this.f43485e = cacheConfig.m1393f();
    }

    /* renamed from: a */
    public final boolean m1316a(HttpCacheEntry httpCacheEntry, HttpRequest httpRequest, Date date) {
        if (this.f43486f.m1340d(httpCacheEntry, date)) {
            return true;
        }
        if (this.f43483c && this.f43486f.m1347a(httpCacheEntry, date, this.f43484d, this.f43485e)) {
            return true;
        }
        if (m1310c(httpCacheEntry)) {
            return false;
        }
        long a = m1321a(httpRequest);
        return a != -1 && a > this.f43486f.m1342c(httpCacheEntry, date);
    }

    /* renamed from: b */
    public final boolean m1312b(HttpCacheEntry httpCacheEntry) {
        return httpCacheEntry.m2067i() != 204;
    }

    /* renamed from: c */
    public final boolean m1310c(HttpCacheEntry httpCacheEntry) {
        if (this.f43486f.m1330m(httpCacheEntry)) {
            return true;
        }
        if (!this.f43482b) {
            return false;
        }
        return this.f43486f.m1329n(httpCacheEntry) || this.f43486f.m1349a(httpCacheEntry, "s-maxage");
    }

    /* renamed from: d */
    public final boolean m1309d(HttpRequest httpRequest) {
        return (httpRequest.mo727e("If-Range") == null && httpRequest.mo727e("If-Match") == null && !m1320a(httpRequest, "If-Unmodified-Since")) ? false : true;
    }

    /* renamed from: e */
    public boolean m1308e(HttpRequest httpRequest) {
        return m1315b(httpRequest) || m1311c(httpRequest);
    }

    /* renamed from: f */
    public final boolean m1307f(HttpRequest httpRequest) {
        return httpRequest.mo702h().getMethod().equals("GET");
    }

    /* renamed from: b */
    public final boolean m1314b(HttpRequest httpRequest, HttpCacheEntry httpCacheEntry) {
        return m1307f(httpRequest) && m1317a(httpCacheEntry) && m1312b(httpCacheEntry);
    }

    /* renamed from: b */
    public final boolean m1315b(HttpRequest httpRequest) {
        return httpRequest.mo729d("If-None-Match");
    }

    /* renamed from: b */
    public final boolean m1313b(HttpRequest httpRequest, HttpCacheEntry httpCacheEntry, Date date) {
        Header a = httpCacheEntry.m2076a("Last-Modified");
        Date a2 = a != null ? DateUtils.m1955a(a.getValue()) : null;
        if (a2 == null) {
            return false;
        }
        for (Header header : httpRequest.mo740a("If-Modified-Since")) {
            Date a3 = DateUtils.m1955a(header.getValue());
            if (a3 != null && (a3.after(date) || a2.after(a3))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public final boolean m1311c(HttpRequest httpRequest) {
        return m1320a(httpRequest, "If-Modified-Since");
    }

    /* renamed from: a */
    public final long m1321a(HttpRequest httpRequest) {
        HeaderElement[] c;
        Header[] a = httpRequest.mo740a("Cache-Control");
        int length = a.length;
        long j = -1;
        int i = 0;
        while (i < length) {
            long j2 = j;
            for (HeaderElement headerElement : a[i].mo668c()) {
                if ("max-stale".equals(headerElement.getName())) {
                    if ((headerElement.getValue() == null || "".equals(headerElement.getValue().trim())) && j2 == -1) {
                        j2 = Long.MAX_VALUE;
                    } else {
                        try {
                            long parseLong = Long.parseLong(headerElement.getValue());
                            if (parseLong < 0) {
                                parseLong = 0;
                            }
                            if (j2 == -1 || parseLong < j2) {
                                j2 = parseLong;
                            }
                        } catch (NumberFormatException unused) {
                            j2 = 0;
                        }
                    }
                }
            }
            i++;
            j = j2;
        }
        return j;
    }

    /* renamed from: a */
    public boolean m1322a(HttpHost httpHost, HttpRequest httpRequest, HttpCacheEntry httpCacheEntry, Date date) {
        int i;
        boolean z = false;
        if (!m1316a(httpCacheEntry, httpRequest, date)) {
            this.f43481a.mo2126e("Cache entry was not fresh enough");
            return false;
        } else if (m1307f(httpRequest) && !this.f43486f.m1351a(httpCacheEntry)) {
            this.f43481a.mo2143a("Cache entry Content-Length and header information do not match");
            return false;
        } else if (m1309d(httpRequest)) {
            this.f43481a.mo2143a("Request contained conditional headers we don't handle");
            return false;
        } else if (!m1308e(httpRequest) && httpCacheEntry.m2067i() == 304) {
            return false;
        } else {
            if (m1308e(httpRequest) && !m1318a(httpRequest, httpCacheEntry, date)) {
                return false;
            }
            if (m1314b(httpRequest, httpCacheEntry)) {
                this.f43481a.mo2143a("HEAD response caching enabled but the cache entry does not contain a request method, entity or a 204 response");
                return false;
            }
            Header[] a = httpRequest.mo740a("Cache-Control");
            int length = a.length;
            int i2 = 0;
            while (i2 < length) {
                HeaderElement[] c = a[i2].mo668c();
                int length2 = c.length;
                int i3 = 0;
                while (i3 < length2) {
                    HeaderElement headerElement = c[i3];
                    if ("no-cache".equals(headerElement.getName())) {
                        this.f43481a.mo2126e("Response contained NO CACHE directive, cache was not suitable");
                        return z;
                    } else if ("no-store".equals(headerElement.getName())) {
                        this.f43481a.mo2126e("Response contained NO STORE directive, cache was not suitable");
                        return z;
                    } else {
                        if ("max-age".equals(headerElement.getName())) {
                            try {
                                if (this.f43486f.m1348a(httpCacheEntry, date) > Integer.parseInt(headerElement.getValue())) {
                                    this.f43481a.mo2126e("Response from cache was NOT suitable due to max age");
                                    return z;
                                }
                            } catch (NumberFormatException e) {
                                Log log = this.f43481a;
                                log.mo2143a("Response from cache was malformed" + e.getMessage());
                                return z;
                            }
                        }
                        if ("max-stale".equals(headerElement.getName())) {
                            try {
                                i = i2;
                                if (this.f43486f.m1335h(httpCacheEntry) > Integer.parseInt(headerElement.getValue())) {
                                    this.f43481a.mo2126e("Response from cache was not suitable due to Max stale freshness");
                                    return false;
                                }
                            } catch (NumberFormatException e2) {
                                Log log2 = this.f43481a;
                                log2.mo2143a("Response from cache was malformed: " + e2.getMessage());
                                return false;
                            }
                        } else {
                            i = i2;
                        }
                        if ("min-fresh".equals(headerElement.getName())) {
                            try {
                                long parseLong = Long.parseLong(headerElement.getValue());
                                if (parseLong < 0) {
                                    return false;
                                }
                                if (this.f43486f.m1335h(httpCacheEntry) - this.f43486f.m1348a(httpCacheEntry, date) < parseLong) {
                                    this.f43481a.mo2126e("Response from cache was not suitable due to min fresh freshness requirement");
                                    return false;
                                }
                            } catch (NumberFormatException e3) {
                                Log log3 = this.f43481a;
                                log3.mo2143a("Response from cache was malformed: " + e3.getMessage());
                                return false;
                            }
                        }
                        z = false;
                        i3++;
                        i2 = i;
                    }
                }
                i2++;
            }
            this.f43481a.mo2126e("Response from cache was suitable");
            return true;
        }
    }

    /* renamed from: a */
    public final boolean m1317a(HttpCacheEntry httpCacheEntry) {
        return httpCacheEntry.m2070f() == null && httpCacheEntry.m2069g() == null;
    }

    /* renamed from: a */
    public boolean m1318a(HttpRequest httpRequest, HttpCacheEntry httpCacheEntry, Date date) {
        boolean b = m1315b(httpRequest);
        boolean c = m1311c(httpRequest);
        boolean z = b && m1319a(httpRequest, httpCacheEntry);
        boolean z2 = c && m1313b(httpRequest, httpCacheEntry, date);
        if (b && c && (!z || !z2)) {
            return false;
        }
        if (!b || z) {
            return !c || z2;
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m1319a(HttpRequest httpRequest, HttpCacheEntry httpCacheEntry) {
        Header a = httpCacheEntry.m2076a("ETag");
        String value = a != null ? a.getValue() : null;
        Header[] a2 = httpRequest.mo740a("If-None-Match");
        if (a2 != null) {
            for (Header header : a2) {
                for (HeaderElement headerElement : header.mo668c()) {
                    String obj = headerElement.toString();
                    if (("*".equals(obj) && value != null) || obj.equals(value)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m1320a(HttpRequest httpRequest, String str) {
        Header[] a = httpRequest.mo740a(str);
        return a.length > 0 && DateUtils.m1955a(a[0].getValue()) != null;
    }
}
