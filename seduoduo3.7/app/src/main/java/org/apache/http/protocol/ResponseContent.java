package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpException;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolException;
import org.apache.http.ProtocolVersion;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class ResponseContent implements HttpResponseInterceptor {

    /* renamed from: a */
    public final boolean f44197a;

    public ResponseContent() {
        this(false);
    }

    @Override // org.apache.http.HttpResponseInterceptor
    /* renamed from: a */
    public void mo490a(HttpResponse httpResponse, HttpContext httpContext) throws HttpException, IOException {
        Args.m475a(httpResponse, "HTTP response");
        if (this.f44197a) {
            httpResponse.mo732c("Transfer-Encoding");
            httpResponse.mo732c("Content-Length");
        } else if (httpResponse.mo729d("Transfer-Encoding")) {
            throw new ProtocolException("Transfer-encoding header already present");
        } else if (httpResponse.mo729d("Content-Length")) {
            throw new ProtocolException("Content-Length header already present");
        }
        ProtocolVersion c = httpResponse.mo696f().mo680c();
        HttpEntity a = httpResponse.mo701a();
        if (a != null) {
            long contentLength = a.getContentLength();
            if (a.mo814d() && !c.m2104c(HttpVersion.f42565e)) {
                httpResponse.mo739a("Transfer-Encoding", "chunked");
            } else if (contentLength >= 0) {
                httpResponse.mo739a("Content-Length", Long.toString(a.getContentLength()));
            }
            if (a.getContentType() != null && !httpResponse.mo729d("Content-Type")) {
                httpResponse.mo738a(a.getContentType());
            }
            if (a.mo815c() != null && !httpResponse.mo729d("Content-Encoding")) {
                httpResponse.mo738a(a.mo815c());
                return;
            }
            return;
        }
        int d = httpResponse.mo696f().mo679d();
        if (d != 204 && d != 304 && d != 205) {
            httpResponse.mo739a("Content-Length", "0");
        }
    }

    public ResponseContent(boolean z) {
        this.f44197a = z;
    }
}
