package org.apache.http.client.params;

import java.net.InetAddress;
import java.util.Collection;
import org.apache.http.HttpHost;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.params.HttpParams;

@Deprecated
/* loaded from: classes3.dex */
public final class HttpClientParamConfig {
    /* renamed from: a */
    public static RequestConfig m1991a(HttpParams httpParams) {
        return m1990a(httpParams, RequestConfig.f42630a);
    }

    /* renamed from: a */
    public static RequestConfig m1990a(HttpParams httpParams, RequestConfig requestConfig) {
        RequestConfig.Builder h = RequestConfig.m2058a(requestConfig).m2027d(httpParams.mo614b("http.socket.timeout", requestConfig.m2050j())).m2021i(httpParams.mo612b("http.connection.stalecheck", requestConfig.m2040t())).m2038a(httpParams.mo614b("http.connection.timeout", requestConfig.m2057c())).m2025e(httpParams.mo612b("http.protocol.expect-continue", requestConfig.m2044p())).m2033a(httpParams.mo612b("http.protocol.handle-authentication", requestConfig.m2048l())).m2030b(httpParams.mo612b("http.protocol.allow-circular-redirects", requestConfig.m2047m())).m2032b((int) httpParams.mo617a("http.conn-manager.timeout", requestConfig.m2056d())).m2029c(httpParams.mo614b("http.protocol.max-redirects", requestConfig.m2053g())).m2023g(httpParams.mo612b("http.protocol.handle-redirects", requestConfig.m2042r())).m2022h(!httpParams.mo612b("http.protocol.reject-relative-redirect", !requestConfig.m2041s()));
        HttpHost httpHost = (HttpHost) httpParams.getParameter("http.route.default-proxy");
        if (httpHost != null) {
            h.m2034a(httpHost);
        }
        InetAddress inetAddress = (InetAddress) httpParams.getParameter("http.route.local-address");
        if (inetAddress != null) {
            h.m2036a(inetAddress);
        }
        Collection<String> collection = (Collection) httpParams.getParameter("http.auth.target-scheme-pref");
        if (collection != null) {
            h.m2031b(collection);
        }
        Collection<String> collection2 = (Collection) httpParams.getParameter("http.auth.proxy-scheme-pref");
        if (collection2 != null) {
            h.m2035a(collection2);
        }
        String str = (String) httpParams.getParameter("http.protocol.cookie-policy");
        if (str != null) {
            h.m2037a(str);
        }
        return h.m2039a();
    }
}
