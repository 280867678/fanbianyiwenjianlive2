package org.apache.http.protocol;

@Deprecated
/* loaded from: classes3.dex */
public class HttpRequestHandlerRegistry implements HttpRequestHandlerResolver {

    /* renamed from: a */
    public final UriPatternMatcher<HttpRequestHandler> f44184a = new UriPatternMatcher<>();

    @Override // org.apache.http.protocol.HttpRequestHandlerResolver
    public HttpRequestHandler lookup(String str) {
        return this.f44184a.m485a(str);
    }
}
