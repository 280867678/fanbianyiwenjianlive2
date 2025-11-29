package org.apache.http.client.protocol;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.conn.routing.RouteInfo;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class RequestClientConnControl implements HttpRequestInterceptor {

    /* renamed from: a */
    public final Log f42738a = LogFactory.m2191c(RequestClientConnControl.class);

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest httpRequest, HttpContext httpContext) throws HttpException, IOException {
        Args.m475a(httpRequest, "HTTP request");
        if (httpRequest.mo702h().getMethod().equalsIgnoreCase("CONNECT")) {
            httpRequest.mo734b("Proxy-Connection", "Keep-Alive");
            return;
        }
        RouteInfo m = HttpClientContext.m1981a(httpContext).m1971m();
        if (m == null) {
            this.f42738a.mo2143a("Connection route not set in the context");
            return;
        }
        if ((m.mo1839a() == 1 || m.mo1833c()) && !httpRequest.mo729d("Connection")) {
            httpRequest.mo739a("Connection", "Keep-Alive");
        }
        if (m.mo1839a() == 2 && !m.mo1833c() && !httpRequest.mo729d("Proxy-Connection")) {
            httpRequest.mo739a("Proxy-Connection", "Keep-Alive");
        }
    }
}
