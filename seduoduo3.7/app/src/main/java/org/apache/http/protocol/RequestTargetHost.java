package org.apache.http.protocol;

import java.io.IOException;
import java.net.InetAddress;
import org.apache.http.HttpConnection;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpInetConnection;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolException;
import org.apache.http.ProtocolVersion;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class RequestTargetHost implements HttpRequestInterceptor {
    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest httpRequest, HttpContext httpContext) throws HttpException, IOException {
        Args.m475a(httpRequest, "HTTP request");
        HttpCoreContext a = HttpCoreContext.m520a(httpContext);
        ProtocolVersion c = httpRequest.mo702h().mo681c();
        if ((!httpRequest.mo702h().getMethod().equalsIgnoreCase("CONNECT") || !c.m2104c(HttpVersion.f42565e)) && !httpRequest.mo729d("Host")) {
            HttpHost c2 = a.m518c();
            if (c2 == null) {
                HttpConnection a2 = a.m522a();
                if (a2 instanceof HttpInetConnection) {
                    HttpInetConnection httpInetConnection = (HttpInetConnection) a2;
                    InetAddress remoteAddress = httpInetConnection.getRemoteAddress();
                    int remotePort = httpInetConnection.getRemotePort();
                    if (remoteAddress != null) {
                        c2 = new HttpHost(remoteAddress.getHostName(), remotePort);
                    }
                }
                if (c2 == null) {
                    if (!c.m2104c(HttpVersion.f42565e)) {
                        throw new ProtocolException("Target host missing");
                    }
                    return;
                }
            }
            httpRequest.mo739a("Host", c2.m2110g());
        }
    }
}
