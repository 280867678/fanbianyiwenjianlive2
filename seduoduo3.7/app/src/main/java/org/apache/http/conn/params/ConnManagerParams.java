package org.apache.http.conn.params;

import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public final class ConnManagerParams implements ConnManagerPNames {

    /* renamed from: a */
    public static final ConnPerRoute f42835a = new ConnPerRoute() { // from class: org.apache.http.conn.params.ConnManagerParams.1
        @Override // org.apache.http.conn.params.ConnPerRoute
        /* renamed from: a */
        public int mo915a(HttpRoute httpRoute) {
            return 2;
        }
    };

    @Deprecated
    /* renamed from: a */
    public static void m1854a(HttpParams httpParams, long j) {
        Args.m475a(httpParams, "HTTP parameters");
        httpParams.mo613b("http.conn-manager.timeout", j);
    }

    /* renamed from: b */
    public static int m1852b(HttpParams httpParams) {
        Args.m475a(httpParams, "HTTP parameters");
        return httpParams.mo614b("http.conn-manager.max-total", 20);
    }

    /* renamed from: a */
    public static void m1853a(HttpParams httpParams, ConnPerRoute connPerRoute) {
        Args.m475a(httpParams, "HTTP parameters");
        httpParams.setParameter("http.conn-manager.max-per-route", connPerRoute);
    }

    /* renamed from: a */
    public static ConnPerRoute m1856a(HttpParams httpParams) {
        Args.m475a(httpParams, "HTTP parameters");
        ConnPerRoute connPerRoute = (ConnPerRoute) httpParams.getParameter("http.conn-manager.max-per-route");
        return connPerRoute == null ? f42835a : connPerRoute;
    }

    /* renamed from: a */
    public static void m1855a(HttpParams httpParams, int i) {
        Args.m475a(httpParams, "HTTP parameters");
        httpParams.mo618a("http.conn-manager.max-total", i);
    }
}
