package org.apache.http.protocol;

import org.apache.http.HttpRequest;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class UriHttpRequestHandlerMapper implements HttpRequestHandlerMapper {

    /* renamed from: a */
    public final UriPatternMatcher<HttpRequestHandler> f44200a;

    public UriHttpRequestHandlerMapper(UriPatternMatcher<HttpRequestHandler> uriPatternMatcher) {
        Args.m475a(uriPatternMatcher, "Pattern matcher");
        this.f44200a = uriPatternMatcher;
    }

    @Override // org.apache.http.protocol.HttpRequestHandlerMapper
    /* renamed from: a */
    public HttpRequestHandler mo487a(HttpRequest httpRequest) {
        Args.m475a(httpRequest, "HTTP request");
        return this.f44200a.m485a(m486b(httpRequest));
    }

    /* renamed from: b */
    public String m486b(HttpRequest httpRequest) {
        String uri = httpRequest.mo702h().getUri();
        int indexOf = uri.indexOf(63);
        if (indexOf != -1) {
            return uri.substring(0, indexOf);
        }
        int indexOf2 = uri.indexOf(35);
        return indexOf2 != -1 ? uri.substring(0, indexOf2) : uri;
    }

    public UriHttpRequestHandlerMapper() {
        this(new UriPatternMatcher());
    }
}
