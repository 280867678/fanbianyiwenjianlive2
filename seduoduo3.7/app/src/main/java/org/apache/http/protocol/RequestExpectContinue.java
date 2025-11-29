package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolVersion;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class RequestExpectContinue implements HttpRequestInterceptor {

    /* renamed from: a */
    public final boolean f44195a;

    @Deprecated
    public RequestExpectContinue() {
        this(false);
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest httpRequest, HttpContext httpContext) throws HttpException, IOException {
        Args.m475a(httpRequest, "HTTP request");
        if (!httpRequest.mo729d("Expect") && (httpRequest instanceof HttpEntityEnclosingRequest)) {
            ProtocolVersion c = httpRequest.mo702h().mo681c();
            HttpEntity a = ((HttpEntityEnclosingRequest) httpRequest).mo705a();
            if (a != null && a.getContentLength() != 0 && !c.m2104c(HttpVersion.f42565e) && httpRequest.getParams().mo612b("http.protocol.expect-continue", this.f44195a)) {
                httpRequest.mo739a("Expect", "100-continue");
            }
        }
    }

    public RequestExpectContinue(boolean z) {
        this.f44195a = z;
    }
}
