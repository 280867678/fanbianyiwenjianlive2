package org.apache.http.impl.client.cache;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpRequest;
import org.apache.http.HttpVersion;

/* loaded from: classes3.dex */
public class CacheableRequestPolicy {

    /* renamed from: a */
    public final Log f43479a = LogFactory.m2191c(CacheableRequestPolicy.class);

    /* renamed from: a */
    public boolean m1328a(HttpRequest httpRequest) {
        HeaderElement[] c;
        String method = httpRequest.mo702h().getMethod();
        if (HttpVersion.f42566f.m2107a(httpRequest.mo702h().mo681c()) != 0) {
            this.f43479a.mo2126e("non-HTTP/1.1 request was not serveable from cache");
            return false;
        } else if (!method.equals("GET") && !method.equals("HEAD")) {
            this.f43479a.mo2126e("non-GET or non-HEAD request was not serveable from cache");
            return false;
        } else if (httpRequest.mo740a("Pragma").length > 0) {
            this.f43479a.mo2126e("request with Pragma header was not serveable from cache");
            return false;
        } else {
            for (Header header : httpRequest.mo740a("Cache-Control")) {
                for (HeaderElement headerElement : header.mo668c()) {
                    if ("no-store".equalsIgnoreCase(headerElement.getName())) {
                        this.f43479a.mo2126e("Request with no-store was not serveable from cache");
                        return false;
                    } else if ("no-cache".equalsIgnoreCase(headerElement.getName())) {
                        this.f43479a.mo2126e("Request with no-cache was not serveable from cache");
                        return false;
                    }
                }
            }
            this.f43479a.mo2126e("Request was serveable from cache");
            return true;
        }
    }
}
