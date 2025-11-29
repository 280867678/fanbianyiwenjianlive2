package org.apache.http.impl.client.cache;

import java.util.Map;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.ProtocolException;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.methods.HttpRequestWrapper;

/* loaded from: classes3.dex */
public class ConditionalRequestBuilder {
    /* renamed from: a */
    public HttpRequestWrapper m1229a(HttpRequestWrapper httpRequestWrapper, HttpCacheEntry httpCacheEntry) throws ProtocolException {
        HeaderElement[] c;
        HttpRequestWrapper a = HttpRequestWrapper.m2000a(httpRequestWrapper.m1997k());
        a.mo736a(httpRequestWrapper.mo728e());
        Header a2 = httpCacheEntry.m2076a("ETag");
        if (a2 != null) {
            a.mo734b("If-None-Match", a2.getValue());
        }
        Header a3 = httpCacheEntry.m2076a("Last-Modified");
        if (a3 != null) {
            a.mo734b("If-Modified-Since", a3.getValue());
        }
        boolean z = false;
        for (Header header : httpCacheEntry.m2074b("Cache-Control")) {
            for (HeaderElement headerElement : header.mo668c()) {
                if ("must-revalidate".equalsIgnoreCase(headerElement.getName()) || "proxy-revalidate".equalsIgnoreCase(headerElement.getName())) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            a.mo739a("Cache-Control", "max-age=0");
        }
        return a;
    }

    /* renamed from: b */
    public HttpRequestWrapper m1228b(HttpRequestWrapper httpRequestWrapper, HttpCacheEntry httpCacheEntry) {
        HttpRequestWrapper a = HttpRequestWrapper.m2000a(httpRequestWrapper.m1997k());
        a.mo736a(httpRequestWrapper.mo728e());
        a.mo739a("Cache-Control", "no-cache");
        a.mo739a("Pragma", "no-cache");
        a.mo732c("If-Range");
        a.mo732c("If-Match");
        a.mo732c("If-None-Match");
        a.mo732c("If-Unmodified-Since");
        a.mo732c("If-Modified-Since");
        return a;
    }

    /* renamed from: a */
    public HttpRequestWrapper m1230a(HttpRequestWrapper httpRequestWrapper, Map<String, Variant> map) {
        HttpRequestWrapper a = HttpRequestWrapper.m2000a(httpRequestWrapper.m1997k());
        a.mo736a(httpRequestWrapper.mo728e());
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str : map.keySet()) {
            if (!z) {
                sb.append(",");
            }
            z = false;
            sb.append(str);
        }
        a.mo734b("If-None-Match", sb.toString());
        return a;
    }
}
