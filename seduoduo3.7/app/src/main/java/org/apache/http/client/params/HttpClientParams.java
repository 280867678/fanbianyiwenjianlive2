package org.apache.http.client.params;

import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public class HttpClientParams {
    /* renamed from: a */
    public static void m1988a(HttpParams httpParams, boolean z) {
        Args.m475a(httpParams, "HTTP parameters");
        httpParams.mo616a("http.protocol.handle-authentication", z);
    }

    /* renamed from: b */
    public static void m1986b(HttpParams httpParams, boolean z) {
        Args.m475a(httpParams, "HTTP parameters");
        httpParams.mo616a("http.protocol.handle-redirects", z);
    }

    /* renamed from: c */
    public static boolean m1985c(HttpParams httpParams) {
        Args.m475a(httpParams, "HTTP parameters");
        return httpParams.mo612b("http.protocol.handle-redirects", true);
    }

    /* renamed from: a */
    public static long m1989a(HttpParams httpParams) {
        Args.m475a(httpParams, "HTTP parameters");
        Long l = (Long) httpParams.getParameter("http.conn-manager.timeout");
        if (l != null) {
            return l.longValue();
        }
        return HttpConnectionParams.m631a(httpParams);
    }

    /* renamed from: b */
    public static boolean m1987b(HttpParams httpParams) {
        Args.m475a(httpParams, "HTTP parameters");
        return httpParams.mo612b("http.protocol.handle-authentication", true);
    }
}
