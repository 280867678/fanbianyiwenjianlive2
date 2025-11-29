package com.gg.ssp.net.x.d;

import com.liulishuo.okdownload.core.Util;
import com.microsoft.appcenter.http.DefaultHttpClient;

/* compiled from: HttpMethod */
public enum g {
    GET(DefaultHttpClient.METHOD_GET),
    POST(DefaultHttpClient.METHOD_POST),
    PUT("PUT"),
    PATCH("PATCH"),
    HEAD(Util.METHOD_HEAD),
    MOVE("MOVE"),
    COPY("COPY"),
    DELETE("DELETE"),
    OPTIONS("OPTIONS"),
    TRACE("TRACE"),
    CONNECT("CONNECT");
    
    private final String l;

    private g(String str) {
        this.l = str;
    }

    public String toString() {
        return this.l;
    }

    public static boolean a(g gVar) {
        return gVar == GET;
    }

    public static boolean b(g gVar) {
        return gVar == GET || gVar == POST;
    }

    public static boolean c(g gVar) {
        return gVar == null || gVar == POST || gVar == PUT || gVar == PATCH || gVar == DELETE;
    }
}
