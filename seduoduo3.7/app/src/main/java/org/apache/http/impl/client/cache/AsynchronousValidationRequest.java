package org.apache.http.impl.client.cache;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.HttpResponse;
import org.apache.http.client.cache.HttpCacheEntry;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpExecutionAware;
import org.apache.http.client.methods.HttpRequestWrapper;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.conn.routing.HttpRoute;

/* loaded from: classes3.dex */
public class AsynchronousValidationRequest implements Runnable {

    /* renamed from: a */
    public final AsynchronousValidator f43408a;

    /* renamed from: b */
    public final CachingExec f43409b;

    /* renamed from: c */
    public final HttpRoute f43410c;

    /* renamed from: d */
    public final HttpRequestWrapper f43411d;

    /* renamed from: e */
    public final HttpClientContext f43412e;

    /* renamed from: f */
    public final HttpExecutionAware f43413f;

    /* renamed from: g */
    public final HttpCacheEntry f43414g;

    /* renamed from: h */
    public final String f43415h;

    /* renamed from: i */
    public final int f43416i;

    /* renamed from: j */
    public final Log f43417j = LogFactory.m2191c(AsynchronousValidationRequest.class);

    public AsynchronousValidationRequest(AsynchronousValidator asynchronousValidator, CachingExec cachingExec, HttpRoute httpRoute, HttpRequestWrapper httpRequestWrapper, HttpClientContext httpClientContext, HttpExecutionAware httpExecutionAware, HttpCacheEntry httpCacheEntry, String str, int i) {
        this.f43408a = asynchronousValidator;
        this.f43409b = cachingExec;
        this.f43410c = httpRoute;
        this.f43411d = httpRequestWrapper;
        this.f43412e = httpClientContext;
        this.f43413f = httpExecutionAware;
        this.f43414g = httpCacheEntry;
        this.f43415h = str;
        this.f43416i = i;
    }

    /* renamed from: a */
    public final boolean m1415a(int i) {
        return i < 500;
    }

    /* renamed from: a */
    public final boolean m1414a(HttpResponse httpResponse) {
        Header[] a = httpResponse.mo740a("Warning");
        if (a == null) {
            return true;
        }
        for (Header header : a) {
            String value = header.getValue();
            if (value.startsWith("110") || value.startsWith("111")) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public final boolean m1413b() {
        boolean z;
        try {
            CloseableHttpResponse c = this.f43409b.m1276c(this.f43410c, this.f43411d, this.f43412e, this.f43413f, this.f43414g);
            try {
                if (m1415a(c.mo696f().mo679d())) {
                    if (m1414a(c)) {
                        z = true;
                        return z;
                    }
                }
                z = false;
                return z;
            } finally {
                c.close();
            }
        } catch (IOException e) {
            this.f43417j.mo2135b("Asynchronous revalidation failed due to I/O error", e);
            return false;
        } catch (RuntimeException e2) {
            Log log = this.f43417j;
            log.mo2132c("RuntimeException thrown during asynchronous revalidation: " + e2);
            return false;
        } catch (HttpException e3) {
            this.f43417j.mo2142a("HTTP protocol exception during asynchronous revalidation", e3);
            return false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (m1413b()) {
                this.f43408a.m1410e(this.f43415h);
            } else {
                this.f43408a.m1412a(this.f43415h);
            }
        } finally {
            this.f43408a.m1409f(this.f43415h);
        }
    }

    /* renamed from: a */
    public int m1416a() {
        return this.f43416i;
    }
}
