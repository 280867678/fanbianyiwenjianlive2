package org.apache.http.params;

import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public final class HttpConnectionParams implements CoreConnectionPNames {
    /* renamed from: a */
    public static int m631a(HttpParams httpParams) {
        Args.m475a(httpParams, "HTTP parameters");
        return httpParams.mo614b("http.connection.timeout", 0);
    }

    /* renamed from: b */
    public static void m627b(HttpParams httpParams, int i) {
        Args.m475a(httpParams, "HTTP parameters");
        httpParams.mo618a("http.socket.timeout", i);
    }

    /* renamed from: c */
    public static boolean m625c(HttpParams httpParams) {
        Args.m475a(httpParams, "HTTP parameters");
        return httpParams.mo612b("http.socket.reuseaddr", false);
    }

    /* renamed from: d */
    public static int m623d(HttpParams httpParams) {
        Args.m475a(httpParams, "HTTP parameters");
        return httpParams.mo614b("http.socket.timeout", 0);
    }

    /* renamed from: e */
    public static boolean m622e(HttpParams httpParams) {
        Args.m475a(httpParams, "HTTP parameters");
        return httpParams.mo612b("http.tcp.nodelay", true);
    }

    /* renamed from: f */
    public static boolean m621f(HttpParams httpParams) {
        Args.m475a(httpParams, "HTTP parameters");
        return httpParams.mo612b("http.connection.stalecheck", true);
    }

    /* renamed from: a */
    public static void m630a(HttpParams httpParams, int i) {
        Args.m475a(httpParams, "HTTP parameters");
        httpParams.mo618a("http.connection.timeout", i);
    }

    /* renamed from: b */
    public static void m626b(HttpParams httpParams, boolean z) {
        Args.m475a(httpParams, "HTTP parameters");
        httpParams.mo616a("http.tcp.nodelay", z);
    }

    /* renamed from: c */
    public static void m624c(HttpParams httpParams, int i) {
        Args.m475a(httpParams, "HTTP parameters");
        httpParams.mo618a("http.socket.buffer-size", i);
    }

    /* renamed from: a */
    public static void m629a(HttpParams httpParams, boolean z) {
        Args.m475a(httpParams, "HTTP parameters");
        httpParams.mo616a("http.connection.stalecheck", z);
    }

    /* renamed from: b */
    public static int m628b(HttpParams httpParams) {
        Args.m475a(httpParams, "HTTP parameters");
        return httpParams.mo614b("http.socket.linger", -1);
    }
}
