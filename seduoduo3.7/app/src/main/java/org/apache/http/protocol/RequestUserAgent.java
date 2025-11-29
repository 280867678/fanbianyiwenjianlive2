package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class RequestUserAgent implements HttpRequestInterceptor {

    /* renamed from: a */
    public final String f44196a;

    public RequestUserAgent(String str) {
        this.f44196a = str;
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest httpRequest, HttpContext httpContext) throws HttpException, IOException {
        Args.m475a(httpRequest, "HTTP request");
        if (!httpRequest.mo729d("User-Agent")) {
            String str = null;
            HttpParams params = httpRequest.getParams();
            if (params != null) {
                str = (String) params.getParameter("http.useragent");
            }
            if (str == null) {
                str = this.f44196a;
            }
            if (str != null) {
                httpRequest.mo739a("User-Agent", str);
            }
        }
    }

    public RequestUserAgent() {
        this(null);
    }
}
