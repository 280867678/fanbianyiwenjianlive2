package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolVersion;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class ResponseConnControl implements HttpResponseInterceptor {
    @Override // org.apache.http.HttpResponseInterceptor
    /* renamed from: a */
    public void mo490a(HttpResponse httpResponse, HttpContext httpContext) throws HttpException, IOException {
        Args.m475a(httpResponse, "HTTP response");
        HttpCoreContext a = HttpCoreContext.m520a(httpContext);
        int d = httpResponse.mo696f().mo679d();
        if (d == 400 || d == 408 || d == 411 || d == 413 || d == 414 || d == 503 || d == 501) {
            httpResponse.mo734b("Connection", "Close");
            return;
        }
        Header e = httpResponse.mo727e("Connection");
        if (e == null || !"Close".equalsIgnoreCase(e.getValue())) {
            HttpEntity a2 = httpResponse.mo701a();
            if (a2 != null) {
                ProtocolVersion c = httpResponse.mo696f().mo680c();
                if (a2.getContentLength() < 0 && (!a2.mo814d() || c.m2104c(HttpVersion.f42565e))) {
                    httpResponse.mo734b("Connection", "Close");
                    return;
                }
            }
            HttpRequest b = a.m519b();
            if (b != null) {
                Header e2 = b.mo727e("Connection");
                if (e2 != null) {
                    httpResponse.mo734b("Connection", e2.getValue());
                } else if (b.mo697c().m2104c(HttpVersion.f42565e)) {
                    httpResponse.mo734b("Connection", "Close");
                }
            }
        }
    }
}
