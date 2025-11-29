package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class RequestDate implements HttpRequestInterceptor {

    /* renamed from: a */
    public static final HttpDateGenerator f44194a = new HttpDateGenerator();

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest httpRequest, HttpContext httpContext) throws HttpException, IOException {
        Args.m475a(httpRequest, "HTTP request");
        if ((httpRequest instanceof HttpEntityEnclosingRequest) && !httpRequest.mo729d("Date")) {
            httpRequest.mo734b("Date", f44194a.m516a());
        }
    }
}
