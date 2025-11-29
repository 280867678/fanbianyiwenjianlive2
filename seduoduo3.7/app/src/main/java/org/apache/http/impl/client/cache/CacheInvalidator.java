package org.apache.http.impl.client.cache;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Date;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.cache.HttpCacheInvalidator;
import org.apache.http.client.cache.HttpCacheStorage;
import org.apache.http.client.utils.DateUtils;

/* loaded from: classes3.dex */
public class CacheInvalidator implements HttpCacheInvalidator {

    /* renamed from: a */
    public final HttpCacheStorage f43474a;

    /* renamed from: b */
    public final CacheKeyGenerator f43475b;

    /* renamed from: c */
    public final Log f43476c = LogFactory.m2191c(CacheInvalidator.class);

    public CacheInvalidator(CacheKeyGenerator cacheKeyGenerator, HttpCacheStorage httpCacheStorage) {
        this.f43475b = cacheKeyGenerator;
        this.f43474a = httpCacheStorage;
    }

    @Override // org.apache.http.client.cache.HttpCacheInvalidator
    /* renamed from: a */
    public void mo1374a(HttpHost httpHost, HttpRequest httpRequest) {
        String a = this.f43475b.m1358a(httpHost, httpRequest);
        HttpCacheEntry c = m1363c(a);
        if (m1365b(httpRequest) || m1371a(httpRequest, c)) {
            Log log = this.f43476c;
            log.mo2143a("Invalidating parent cache entry: " + c);
            if (c != null) {
                for (String str : c.m2065l().values()) {
                    m1379a(str);
                }
                m1379a(a);
            }
            URL b = m1368b(a);
            if (b == null) {
                this.f43476c.mo2132c("Couldn't transform request into valid URL");
                return;
            }
            Header e = httpRequest.mo727e("Content-Location");
            if (e != null) {
                String value = e.getValue();
                if (!m1378a(b, value)) {
                    m1367b(b, value);
                }
            }
            Header e2 = httpRequest.mo727e("Location");
            if (e2 != null) {
                m1378a(b, e2.getValue());
            }
        }
    }

    /* renamed from: b */
    public void m1367b(URL url, String str) {
        URL c = m1362c(url, str);
        if (c != null) {
            m1377a(url, c);
        }
    }

    /* renamed from: c */
    public final HttpCacheEntry m1363c(String str) {
        try {
            return this.f43474a.mo1113a(str);
        } catch (IOException e) {
            this.f43476c.mo2131c("could not retrieve entry from storage", e);
            return null;
        }
    }

    /* renamed from: d */
    public final boolean m1361d(String str) {
        return !"GET".equals(str) && !"HEAD".equals(str);
    }

    /* renamed from: b */
    public final URL m1368b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    /* renamed from: c */
    public final URL m1362c(URL url, String str) {
        try {
            return new URL(url, str);
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public boolean m1365b(HttpRequest httpRequest) {
        return m1361d(httpRequest.mo702h().getMethod());
    }

    /* renamed from: b */
    public final URL m1366b(URL url, HttpResponse httpResponse) {
        Header e = httpResponse.mo727e("Location");
        if (e == null) {
            return null;
        }
        String value = e.getValue();
        URL b = m1368b(value);
        return b != null ? b : m1362c(url, value);
    }

    /* renamed from: b */
    public final boolean m1364b(HttpResponse httpResponse, HttpCacheEntry httpCacheEntry) {
        Header a = httpCacheEntry.m2076a("Date");
        Header e = httpResponse.mo727e("Date");
        if (!(a == null || e == null)) {
            Date a2 = DateUtils.m1955a(a.getValue());
            Date a3 = DateUtils.m1955a(e.getValue());
            if (!(a2 == null || a3 == null)) {
                return a3.before(a2);
            }
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m1371a(HttpRequest httpRequest, HttpCacheEntry httpCacheEntry) {
        return m1372a(httpRequest) && m1369a(httpCacheEntry);
    }

    /* renamed from: a */
    public final boolean m1372a(HttpRequest httpRequest) {
        return httpRequest.mo702h().getMethod().equals("GET");
    }

    /* renamed from: a */
    public final boolean m1369a(HttpCacheEntry httpCacheEntry) {
        return httpCacheEntry != null && httpCacheEntry.m2070f().equals("HEAD");
    }

    /* renamed from: a */
    public final void m1379a(String str) {
        try {
            this.f43474a.mo1107e(str);
        } catch (IOException e) {
            this.f43476c.mo2131c("unable to flush cache entry", e);
        }
    }

    /* renamed from: a */
    public void m1377a(URL url, URL url2) {
        URL b = m1368b(this.f43475b.m1360a(url2.toString()));
        if (b != null && b.getAuthority().equalsIgnoreCase(url.getAuthority())) {
            m1379a(b.toString());
        }
    }

    /* renamed from: a */
    public boolean m1378a(URL url, String str) {
        URL b = m1368b(str);
        if (b == null) {
            return false;
        }
        m1377a(url, b);
        return true;
    }

    @Override // org.apache.http.client.cache.HttpCacheInvalidator
    /* renamed from: a */
    public void mo1373a(HttpHost httpHost, HttpRequest httpRequest, HttpResponse httpResponse) {
        URL b;
        int d = httpResponse.mo696f().mo679d();
        if (d >= 200 && d <= 299 && (b = m1368b(this.f43475b.m1358a(httpHost, httpRequest))) != null) {
            URL a = m1376a(b, httpResponse);
            if (a != null) {
                m1375a(b, httpResponse, a);
            }
            URL b2 = m1366b(b, httpResponse);
            if (b2 != null) {
                m1375a(b, httpResponse, b2);
            }
        }
    }

    /* renamed from: a */
    public final void m1375a(URL url, HttpResponse httpResponse, URL url2) {
        HttpCacheEntry c = m1363c(this.f43475b.m1360a(url2.toString()));
        if (c != null && !m1364b(httpResponse, c) && m1370a(httpResponse, c)) {
            m1377a(url, url2);
        }
    }

    /* renamed from: a */
    public final URL m1376a(URL url, HttpResponse httpResponse) {
        Header e = httpResponse.mo727e("Content-Location");
        if (e == null) {
            return null;
        }
        String value = e.getValue();
        URL b = m1368b(value);
        return b != null ? b : m1362c(url, value);
    }

    /* renamed from: a */
    public final boolean m1370a(HttpResponse httpResponse, HttpCacheEntry httpCacheEntry) {
        Header a = httpCacheEntry.m2076a("ETag");
        Header e = httpResponse.mo727e("ETag");
        if (a == null || e == null) {
            return false;
        }
        return !a.getValue().equals(e.getValue());
    }
}
