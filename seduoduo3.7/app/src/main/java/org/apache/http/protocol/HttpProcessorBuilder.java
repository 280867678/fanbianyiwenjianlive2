package org.apache.http.protocol;

import java.util.LinkedList;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpResponseInterceptor;

/* loaded from: classes3.dex */
public class HttpProcessorBuilder {

    /* renamed from: a */
    public ChainBuilder<HttpRequestInterceptor> f44181a;

    /* renamed from: b */
    public ChainBuilder<HttpResponseInterceptor> f44182b;

    /* renamed from: b */
    public static HttpProcessorBuilder m510b() {
        return new HttpProcessorBuilder();
    }

    /* renamed from: a */
    public HttpProcessorBuilder m513a(HttpRequestInterceptor httpRequestInterceptor) {
        return m505c(httpRequestInterceptor);
    }

    /* renamed from: c */
    public final ChainBuilder<HttpRequestInterceptor> m506c() {
        if (this.f44181a == null) {
            this.f44181a = new ChainBuilder<>();
        }
        return this.f44181a;
    }

    /* renamed from: d */
    public final ChainBuilder<HttpResponseInterceptor> m503d() {
        if (this.f44182b == null) {
            this.f44182b = new ChainBuilder<>();
        }
        return this.f44182b;
    }

    /* renamed from: a */
    public HttpProcessorBuilder m511a(HttpRequestInterceptor... httpRequestInterceptorArr) {
        return m507b(httpRequestInterceptorArr);
    }

    /* renamed from: b */
    public HttpProcessorBuilder m509b(HttpRequestInterceptor httpRequestInterceptor) {
        if (httpRequestInterceptor == null) {
            return this;
        }
        m506c().m527a((ChainBuilder<HttpRequestInterceptor>) httpRequestInterceptor);
        return this;
    }

    /* renamed from: a */
    public HttpProcessorBuilder m512a(HttpResponseInterceptor httpResponseInterceptor) {
        return m504c(httpResponseInterceptor);
    }

    /* renamed from: b */
    public HttpProcessorBuilder m507b(HttpRequestInterceptor... httpRequestInterceptorArr) {
        if (httpRequestInterceptorArr == null) {
            return this;
        }
        m506c().m526a(httpRequestInterceptorArr);
        return this;
    }

    /* renamed from: a */
    public HttpProcessor m514a() {
        ChainBuilder<HttpRequestInterceptor> chainBuilder = this.f44181a;
        LinkedList<HttpResponseInterceptor> linkedList = null;
        LinkedList<HttpRequestInterceptor> a = chainBuilder != null ? chainBuilder.m528a() : null;
        ChainBuilder<HttpResponseInterceptor> chainBuilder2 = this.f44182b;
        if (chainBuilder2 != null) {
            linkedList = chainBuilder2.m528a();
        }
        return new ImmutableHttpProcessor(a, linkedList);
    }

    /* renamed from: b */
    public HttpProcessorBuilder m508b(HttpResponseInterceptor httpResponseInterceptor) {
        if (httpResponseInterceptor == null) {
            return this;
        }
        m503d().m527a((ChainBuilder<HttpResponseInterceptor>) httpResponseInterceptor);
        return this;
    }

    /* renamed from: c */
    public HttpProcessorBuilder m505c(HttpRequestInterceptor httpRequestInterceptor) {
        if (httpRequestInterceptor == null) {
            return this;
        }
        m506c().m525b(httpRequestInterceptor);
        return this;
    }

    /* renamed from: c */
    public HttpProcessorBuilder m504c(HttpResponseInterceptor httpResponseInterceptor) {
        if (httpResponseInterceptor == null) {
            return this;
        }
        m503d().m525b(httpResponseInterceptor);
        return this;
    }
}
