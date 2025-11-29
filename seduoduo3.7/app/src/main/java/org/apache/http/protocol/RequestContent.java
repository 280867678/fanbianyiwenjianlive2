package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolException;
import org.apache.http.ProtocolVersion;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class RequestContent implements HttpRequestInterceptor {

    /* renamed from: a */
    public final boolean f44193a;

    public RequestContent() {
        this(false);
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest httpRequest, HttpContext httpContext) throws HttpException, IOException {
        Args.m475a(httpRequest, "HTTP request");
        if (httpRequest instanceof HttpEntityEnclosingRequest) {
            if (this.f44193a) {
                httpRequest.mo732c("Transfer-Encoding");
                httpRequest.mo732c("Content-Length");
            } else if (httpRequest.mo729d("Transfer-Encoding")) {
                throw new ProtocolException("Transfer-encoding header already present");
            } else if (httpRequest.mo729d("Content-Length")) {
                throw new ProtocolException("Content-Length header already present");
            }
            ProtocolVersion c = httpRequest.mo702h().mo681c();
            HttpEntity a = ((HttpEntityEnclosingRequest) httpRequest).mo705a();
            if (a == null) {
                httpRequest.mo739a("Content-Length", "0");
                return;
            }
            if (!a.mo814d() && a.getContentLength() >= 0) {
                httpRequest.mo739a("Content-Length", Long.toString(a.getContentLength()));
            } else if (!c.m2104c(HttpVersion.f42565e)) {
                httpRequest.mo739a("Transfer-Encoding", "chunked");
            } else {
                throw new ProtocolException("Chunked transfer encoding not allowed for " + c);
            }
            if (a.getContentType() != null && !httpRequest.mo729d("Content-Type")) {
                httpRequest.mo738a(a.getContentType());
            }
            if (a.mo815c() != null && !httpRequest.mo729d("Content-Encoding")) {
                httpRequest.mo738a(a.mo815c());
            }
        }
    }

    public RequestContent(boolean z) {
        this.f44193a = z;
    }
}
