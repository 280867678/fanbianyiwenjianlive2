package org.apache.http.impl.client.cache;

import java.io.IOException;
import java.util.Date;
import org.apache.http.Header;
import org.apache.http.HeaderIterator;
import org.apache.http.HttpResponse;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.cache.Resource;
import org.apache.http.client.cache.ResourceFactory;
import org.apache.http.client.utils.DateUtils;
import org.apache.http.message.HeaderGroup;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class CacheEntryUpdater {

    /* renamed from: a */
    public final ResourceFactory f43473a;

    public CacheEntryUpdater() {
        this(new HeapResourceFactory());
    }

    /* renamed from: a */
    public HttpCacheEntry m1383a(String str, HttpCacheEntry httpCacheEntry, Date date, Date date2, HttpResponse httpResponse) throws IOException {
        Args.m473a(httpResponse.mo696f().mo679d() == 304, "Response must have 304 status code");
        Header[] c = m1380c(httpCacheEntry, httpResponse);
        Resource resource = null;
        if (httpCacheEntry.m2069g() != null) {
            resource = this.f43473a.mo1208a(str, httpCacheEntry.m2069g());
        }
        return new HttpCacheEntry(date, date2, httpCacheEntry.m2066j(), c, resource, httpCacheEntry.m2070f());
    }

    /* renamed from: b */
    public final boolean m1381b(HttpCacheEntry httpCacheEntry, HttpResponse httpResponse) {
        Date a = DateUtils.m1955a(httpCacheEntry.m2076a("Date").getValue());
        Date a2 = DateUtils.m1955a(httpResponse.mo727e("Date").getValue());
        return (a == null || a2 == null || !a.after(a2)) ? false : true;
    }

    /* renamed from: c */
    public Header[] m1380c(HttpCacheEntry httpCacheEntry, HttpResponse httpResponse) {
        String value;
        if (m1382a(httpCacheEntry, httpResponse) && m1381b(httpCacheEntry, httpResponse)) {
            return httpCacheEntry.m2075b();
        }
        HeaderGroup headerGroup = new HeaderGroup();
        headerGroup.m663a(httpCacheEntry.m2075b());
        HeaderIterator d = httpResponse.mo730d();
        while (d.hasNext()) {
            Header e = d.mo682e();
            if (!"Content-Encoding".equals(e.getName())) {
                for (Header header : headerGroup.m659c(e.getName())) {
                    headerGroup.m661b(header);
                }
            }
        }
        HeaderIterator e2 = headerGroup.m655e();
        while (e2.hasNext()) {
            Header e3 = e2.mo682e();
            if ("Warning".equalsIgnoreCase(e3.getName()) && (value = e3.getValue()) != null && value.startsWith("1")) {
                e2.remove();
            }
        }
        HeaderIterator d2 = httpResponse.mo730d();
        while (d2.hasNext()) {
            Header e4 = d2.mo682e();
            if (!"Content-Encoding".equals(e4.getName())) {
                headerGroup.m664a(e4);
            }
        }
        return headerGroup.m657d();
    }

    public CacheEntryUpdater(ResourceFactory resourceFactory) {
        this.f43473a = resourceFactory;
    }

    /* renamed from: a */
    public final boolean m1382a(HttpCacheEntry httpCacheEntry, HttpResponse httpResponse) {
        return (httpCacheEntry.m2076a("Date") == null || httpResponse.mo727e("Date") == null) ? false : true;
    }
}
