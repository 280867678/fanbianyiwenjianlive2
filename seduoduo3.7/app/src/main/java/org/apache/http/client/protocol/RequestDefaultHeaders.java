package org.apache.http.client.protocol;

import java.io.IOException;
import java.util.Collection;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class RequestDefaultHeaders implements HttpRequestInterceptor {

    /* renamed from: a */
    public final Collection<? extends Header> f42739a;

    public RequestDefaultHeaders(Collection<? extends Header> collection) {
        this.f42739a = collection;
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest httpRequest, HttpContext httpContext) throws HttpException, IOException {
        Args.m475a(httpRequest, "HTTP request");
        if (!httpRequest.mo702h().getMethod().equalsIgnoreCase("CONNECT")) {
            Collection<? extends Header> collection = (Collection) httpRequest.getParams().getParameter("http.default-headers");
            if (collection == null) {
                collection = this.f42739a;
            }
            if (collection != null) {
                for (Header header : collection) {
                    httpRequest.mo738a(header);
                }
            }
        }
    }

    public RequestDefaultHeaders() {
        this(null);
    }
}
