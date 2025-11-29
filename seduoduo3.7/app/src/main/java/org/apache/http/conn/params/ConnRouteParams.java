package org.apache.http.conn.params;

import java.net.InetAddress;
import org.apache.http.HttpHost;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public class ConnRouteParams implements ConnRoutePNames {

    /* renamed from: a */
    public static final HttpHost f42838a = new HttpHost("127.0.0.255", 0, "no-host");

    /* renamed from: b */
    public static final HttpRoute f42839b = new HttpRoute(f42838a);

    /* renamed from: a */
    public static HttpHost m1850a(HttpParams httpParams) {
        Args.m475a(httpParams, "Parameters");
        HttpHost httpHost = (HttpHost) httpParams.getParameter("http.route.default-proxy");
        if (httpHost == null || !f42838a.equals(httpHost)) {
            return httpHost;
        }
        return null;
    }

    /* renamed from: b */
    public static HttpRoute m1849b(HttpParams httpParams) {
        Args.m475a(httpParams, "Parameters");
        HttpRoute httpRoute = (HttpRoute) httpParams.getParameter("http.route.forced-route");
        if (httpRoute == null || !f42839b.equals(httpRoute)) {
            return httpRoute;
        }
        return null;
    }

    /* renamed from: c */
    public static InetAddress m1848c(HttpParams httpParams) {
        Args.m475a(httpParams, "Parameters");
        return (InetAddress) httpParams.getParameter("http.route.local-address");
    }
}
