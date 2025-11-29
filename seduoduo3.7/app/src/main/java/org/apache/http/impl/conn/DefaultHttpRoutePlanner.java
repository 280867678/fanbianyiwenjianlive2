package org.apache.http.impl.conn;

import java.net.InetAddress;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.conn.params.ConnRouteParams;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.routing.HttpRoutePlanner;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

@Deprecated
/* loaded from: classes3.dex */
public class DefaultHttpRoutePlanner implements HttpRoutePlanner {

    /* renamed from: a */
    public final SchemeRegistry f43685a;

    public DefaultHttpRoutePlanner(SchemeRegistry schemeRegistry) {
        Args.m475a(schemeRegistry, "Scheme registry");
        this.f43685a = schemeRegistry;
    }

    @Override // org.apache.http.conn.routing.HttpRoutePlanner
    /* renamed from: a */
    public HttpRoute mo979a(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws HttpException {
        Args.m475a(httpRequest, "HTTP request");
        HttpRoute b = ConnRouteParams.m1849b(httpRequest.getParams());
        if (b != null) {
            return b;
        }
        Asserts.m468a(httpHost, "Target host");
        InetAddress c = ConnRouteParams.m1848c(httpRequest.getParams());
        HttpHost a = ConnRouteParams.m1850a(httpRequest.getParams());
        try {
            boolean d = this.f43685a.m1816b(httpHost.m2111f()).m1820d();
            if (a == null) {
                return new HttpRoute(httpHost, c, d);
            }
            return new HttpRoute(httpHost, c, a, d);
        } catch (IllegalStateException e) {
            throw new HttpException(e.getMessage());
        }
    }
}
