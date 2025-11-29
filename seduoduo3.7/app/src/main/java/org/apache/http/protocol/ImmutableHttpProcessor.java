package org.apache.http.protocol;

import java.io.IOException;
import java.util.List;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;

/* loaded from: classes3.dex */
public final class ImmutableHttpProcessor implements HttpProcessor {

    /* renamed from: a */
    public final HttpRequestInterceptor[] f44191a;

    /* renamed from: b */
    public final HttpResponseInterceptor[] f44192b;

    public ImmutableHttpProcessor(HttpRequestInterceptor[] httpRequestInterceptorArr, HttpResponseInterceptor[] httpResponseInterceptorArr) {
        if (httpRequestInterceptorArr != null) {
            int length = httpRequestInterceptorArr.length;
            this.f44191a = new HttpRequestInterceptor[length];
            System.arraycopy(httpRequestInterceptorArr, 0, this.f44191a, 0, length);
        } else {
            this.f44191a = new HttpRequestInterceptor[0];
        }
        if (httpResponseInterceptorArr != null) {
            int length2 = httpResponseInterceptorArr.length;
            this.f44192b = new HttpResponseInterceptor[length2];
            System.arraycopy(httpResponseInterceptorArr, 0, this.f44192b, 0, length2);
            return;
        }
        this.f44192b = new HttpResponseInterceptor[0];
    }

    @Override // org.apache.http.HttpResponseInterceptor
    /* renamed from: a */
    public void mo490a(HttpResponse httpResponse, HttpContext httpContext) throws IOException, HttpException {
        for (HttpResponseInterceptor httpResponseInterceptor : this.f44192b) {
            httpResponseInterceptor.mo490a(httpResponse, httpContext);
        }
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest httpRequest, HttpContext httpContext) throws IOException, HttpException {
        for (HttpRequestInterceptor httpRequestInterceptor : this.f44191a) {
            httpRequestInterceptor.process(httpRequest, httpContext);
        }
    }

    public ImmutableHttpProcessor(List<HttpRequestInterceptor> list, List<HttpResponseInterceptor> list2) {
        if (list != null) {
            this.f44191a = (HttpRequestInterceptor[]) list.toArray(new HttpRequestInterceptor[list.size()]);
        } else {
            this.f44191a = new HttpRequestInterceptor[0];
        }
        if (list2 != null) {
            this.f44192b = (HttpResponseInterceptor[]) list2.toArray(new HttpResponseInterceptor[list2.size()]);
        } else {
            this.f44192b = new HttpResponseInterceptor[0];
        }
    }

    public ImmutableHttpProcessor(HttpRequestInterceptor... httpRequestInterceptorArr) {
        this(httpRequestInterceptorArr, (HttpResponseInterceptor[]) null);
    }
}
