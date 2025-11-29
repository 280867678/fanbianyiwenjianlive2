package org.apache.http.protocol;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;

@Deprecated
/* loaded from: classes3.dex */
public final class BasicHttpProcessor implements HttpProcessor, HttpRequestInterceptorList, HttpResponseInterceptorList, Cloneable {

    /* renamed from: a */
    public final List<HttpRequestInterceptor> f44168a = new ArrayList();

    /* renamed from: b */
    public final List<HttpResponseInterceptor> f44169b = new ArrayList();

    /* renamed from: a */
    public void m543a(Class<? extends HttpRequestInterceptor> cls) {
        Iterator<HttpRequestInterceptor> it = this.f44168a.iterator();
        while (it.hasNext()) {
            if (it.next().getClass().equals(cls)) {
                it.remove();
            }
        }
    }

    /* renamed from: b */
    public void m535b(HttpRequestInterceptor httpRequestInterceptor) {
        if (httpRequestInterceptor != null) {
            this.f44168a.add(httpRequestInterceptor);
        }
    }

    /* renamed from: c */
    public void m531c() {
        this.f44169b.clear();
    }

    public Object clone() throws CloneNotSupportedException {
        BasicHttpProcessor basicHttpProcessor = (BasicHttpProcessor) super.clone();
        m538a(basicHttpProcessor);
        return basicHttpProcessor;
    }

    /* renamed from: d */
    public int m530d() {
        return this.f44168a.size();
    }

    /* renamed from: e */
    public int m529e() {
        return this.f44169b.size();
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest httpRequest, HttpContext httpContext) throws IOException, HttpException {
        for (HttpRequestInterceptor httpRequestInterceptor : this.f44168a) {
            httpRequestInterceptor.process(httpRequest, httpContext);
        }
    }

    /* renamed from: b */
    public void m534b(HttpRequestInterceptor httpRequestInterceptor, int i) {
        if (httpRequestInterceptor != null) {
            this.f44168a.add(i, httpRequestInterceptor);
        }
    }

    /* renamed from: b */
    public void m532b(HttpResponseInterceptor httpResponseInterceptor, int i) {
        if (httpResponseInterceptor != null) {
            this.f44169b.add(i, httpResponseInterceptor);
        }
    }

    /* renamed from: b */
    public void m536b(Class<? extends HttpResponseInterceptor> cls) {
        Iterator<HttpResponseInterceptor> it = this.f44169b.iterator();
        while (it.hasNext()) {
            if (it.next().getClass().equals(cls)) {
                it.remove();
            }
        }
    }

    /* renamed from: a */
    public final void m542a(HttpRequestInterceptor httpRequestInterceptor) {
        m535b(httpRequestInterceptor);
    }

    /* renamed from: a */
    public final void m541a(HttpRequestInterceptor httpRequestInterceptor, int i) {
        m534b(httpRequestInterceptor, i);
    }

    /* renamed from: a */
    public HttpRequestInterceptor m544a(int i) {
        if (i < 0 || i >= this.f44168a.size()) {
            return null;
        }
        return this.f44168a.get(i);
    }

    /* renamed from: b */
    public void m533b(HttpResponseInterceptor httpResponseInterceptor) {
        if (httpResponseInterceptor != null) {
            this.f44169b.add(httpResponseInterceptor);
        }
    }

    /* renamed from: a */
    public void m545a() {
        this.f44168a.clear();
    }

    /* renamed from: b */
    public HttpResponseInterceptor m537b(int i) {
        if (i < 0 || i >= this.f44169b.size()) {
            return null;
        }
        return this.f44169b.get(i);
    }

    /* renamed from: a */
    public final void m540a(HttpResponseInterceptor httpResponseInterceptor) {
        m533b(httpResponseInterceptor);
    }

    /* renamed from: a */
    public final void m539a(HttpResponseInterceptor httpResponseInterceptor, int i) {
        m532b(httpResponseInterceptor, i);
    }

    @Override // org.apache.http.HttpResponseInterceptor
    /* renamed from: a */
    public void mo490a(HttpResponse httpResponse, HttpContext httpContext) throws IOException, HttpException {
        for (HttpResponseInterceptor httpResponseInterceptor : this.f44169b) {
            httpResponseInterceptor.mo490a(httpResponse, httpContext);
        }
    }

    /* renamed from: a */
    public void m538a(BasicHttpProcessor basicHttpProcessor) {
        basicHttpProcessor.f44168a.clear();
        basicHttpProcessor.f44168a.addAll(this.f44168a);
        basicHttpProcessor.f44169b.clear();
        basicHttpProcessor.f44169b.addAll(this.f44169b);
    }
}
