package org.apache.http.impl.conn;

import java.net.InetAddress;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.ProtocolException;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.conn.SchemePortResolver;
import org.apache.http.conn.UnsupportedSchemeException;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.routing.HttpRoutePlanner;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class DefaultRoutePlanner implements HttpRoutePlanner {

    /* renamed from: a */
    public final SchemePortResolver f43694a;

    public DefaultRoutePlanner(SchemePortResolver schemePortResolver) {
        this.f43694a = schemePortResolver == null ? DefaultSchemePortResolver.f43695a : schemePortResolver;
    }

    @Override // org.apache.http.conn.routing.HttpRoutePlanner
    /* renamed from: a */
    public HttpRoute mo979a(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws HttpException {
        Args.m475a(httpRequest, "Request");
        if (httpHost != null) {
            RequestConfig p = HttpClientContext.m1981a(httpContext).m1968p();
            InetAddress f = p.m2054f();
            HttpHost h = p.m2052h();
            if (h == null) {
                h = mo966b(httpHost, httpRequest, httpContext);
            }
            if (httpHost.m2112e() <= 0) {
                try {
                    httpHost = new HttpHost(httpHost.m2113d(), this.f43694a.mo1052a(httpHost), httpHost.m2111f());
                } catch (UnsupportedSchemeException e) {
                    throw new HttpException(e.getMessage());
                }
            }
            boolean equalsIgnoreCase = httpHost.m2111f().equalsIgnoreCase("https");
            return h == null ? new HttpRoute(httpHost, f, equalsIgnoreCase) : new HttpRoute(httpHost, f, h, equalsIgnoreCase);
        }
        throw new ProtocolException("Target host is not specified");
    }

    /* renamed from: b */
    public HttpHost mo966b(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws HttpException {
        return null;
    }
}
