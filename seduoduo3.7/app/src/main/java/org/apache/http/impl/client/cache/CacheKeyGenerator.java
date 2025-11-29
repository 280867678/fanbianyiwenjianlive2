package org.apache.http.impl.client.cache;

import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import org.apache.http.Consts;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.client.utils.URIUtils;
import org.apache.http.client.utils.URLEncodedUtils;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class CacheKeyGenerator {

    /* renamed from: a */
    public static final URI f43477a = URI.create("http://example.com/");

    /* renamed from: a */
    public static URIBuilder m1356a(HttpRequest httpRequest) throws URISyntaxException {
        URI j;
        if (!(httpRequest instanceof HttpUriRequest) || (j = ((HttpUriRequest) httpRequest).mo1433j()) == null) {
            return new URIBuilder(httpRequest.mo702h().getUri());
        }
        return new URIBuilder(j);
    }

    /* renamed from: a */
    public static URI m1355a(HttpRequest httpRequest, HttpHost httpHost) throws URISyntaxException {
        Args.m475a(httpRequest, "HTTP request");
        Args.m475a(httpHost, "Target");
        URIBuilder a = m1356a(httpRequest);
        String d = a.m1933d();
        if (d != null) {
            a.m1931d(URLEncodedUtils.m1913a(d));
        }
        if (!a.m1923i()) {
            a.m1927f(httpHost.m2111f());
            a.m1932d(httpHost.m2113d());
            a.m1948a(httpHost.m2112e());
        }
        return a.m1949a();
    }

    /* renamed from: a */
    public static URI m1359a(URI uri) throws URISyntaxException {
        Args.m475a(uri, "URI");
        if (uri.isAbsolute()) {
            uri = URIUtils.m1919a(f43477a, uri);
        }
        URIBuilder uRIBuilder = new URIBuilder(uri);
        if (uRIBuilder.m1936c() != null) {
            if (uRIBuilder.m1926g() == null) {
                uRIBuilder.m1927f("http");
            }
            if (uRIBuilder.m1928f() <= -1) {
                if ("http".equalsIgnoreCase(uRIBuilder.m1926g())) {
                    uRIBuilder.m1948a(80);
                } else if ("https".equalsIgnoreCase(uRIBuilder.m1926g())) {
                    uRIBuilder.m1948a(443);
                }
            }
        }
        uRIBuilder.m1935c((String) null);
        return uRIBuilder.m1949a();
    }

    /* renamed from: a */
    public String m1358a(HttpHost httpHost, HttpRequest httpRequest) {
        try {
            return m1359a(m1355a(httpRequest, httpHost)).toASCIIString();
        } catch (URISyntaxException unused) {
            return httpRequest.mo702h().getUri();
        }
    }

    /* renamed from: a */
    public String m1360a(String str) {
        try {
            return m1359a(URIUtils.m1920a(f43477a, str)).toASCIIString();
        } catch (URISyntaxException unused) {
            return str;
        }
    }

    /* renamed from: a */
    public String m1353a(Header[] headerArr) {
        if (headerArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder("");
        int length = headerArr.length;
        int i = 0;
        boolean z = true;
        while (i < length) {
            Header header = headerArr[i];
            if (!z) {
                sb.append(", ");
            }
            sb.append(header.getValue().trim());
            i++;
            z = false;
        }
        return sb.toString();
    }

    /* renamed from: a */
    public String m1357a(HttpHost httpHost, HttpRequest httpRequest, HttpCacheEntry httpCacheEntry) {
        if (!httpCacheEntry.m2064m()) {
            return m1358a(httpHost, httpRequest);
        }
        return m1354a(httpRequest, httpCacheEntry) + m1358a(httpHost, httpRequest);
    }

    /* renamed from: a */
    public String m1354a(HttpRequest httpRequest, HttpCacheEntry httpCacheEntry) {
        ArrayList<String> arrayList = new ArrayList();
        for (Header header : httpCacheEntry.m2074b("Vary")) {
            for (HeaderElement headerElement : header.mo668c()) {
                arrayList.add(headerElement.getName());
            }
        }
        Collections.sort(arrayList);
        try {
            StringBuilder sb = new StringBuilder("{");
            boolean z = true;
            for (String str : arrayList) {
                if (!z) {
                    sb.append("&");
                }
                sb.append(URLEncoder.encode(str, Consts.f42554a.name()));
                sb.append("=");
                sb.append(URLEncoder.encode(m1353a(httpRequest.mo740a(str)), Consts.f42554a.name()));
                z = false;
            }
            sb.append("}");
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("couldn't encode to UTF-8", e);
        }
    }
}
