package org.apache.http.client.protocol;

import java.net.URI;
import java.util.List;
import org.apache.http.auth.AuthSchemeProvider;
import org.apache.http.auth.AuthState;
import org.apache.http.client.AuthCache;
import org.apache.http.client.CookieStore;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.config.Lookup;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.routing.RouteInfo;
import org.apache.http.cookie.CookieOrigin;
import org.apache.http.cookie.CookieSpec;
import org.apache.http.cookie.CookieSpecProvider;
import org.apache.http.impl.client.DefaultRedirectHandler;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;
import org.apache.http.protocol.HttpCoreContext;

/* loaded from: classes3.dex */
public class HttpClientContext extends HttpCoreContext {
    public HttpClientContext(HttpContext httpContext) {
        super(httpContext);
    }

    /* renamed from: a */
    public static HttpClientContext m1981a(HttpContext httpContext) {
        return httpContext instanceof HttpClientContext ? (HttpClientContext) httpContext : new HttpClientContext(httpContext);
    }

    /* renamed from: e */
    public static HttpClientContext m1979e() {
        return new HttpClientContext(new BasicHttpContext());
    }

    /* renamed from: b */
    public final <T> Lookup<T> m1980b(String str, Class<T> cls) {
        return (Lookup) m521a(str, (Class<Object>) Lookup.class);
    }

    /* renamed from: f */
    public AuthCache m1978f() {
        return (AuthCache) m521a("http.auth.auth-cache", (Class<Object>) AuthCache.class);
    }

    /* renamed from: g */
    public Lookup<AuthSchemeProvider> m1977g() {
        return m1980b("http.authscheme-registry", AuthSchemeProvider.class);
    }

    /* renamed from: h */
    public CookieOrigin m1976h() {
        return (CookieOrigin) m521a("http.cookie-origin", (Class<Object>) CookieOrigin.class);
    }

    /* renamed from: i */
    public CookieSpec m1975i() {
        return (CookieSpec) m521a("http.cookie-spec", (Class<Object>) CookieSpec.class);
    }

    /* renamed from: j */
    public Lookup<CookieSpecProvider> m1974j() {
        return m1980b("http.cookiespec-registry", CookieSpecProvider.class);
    }

    /* renamed from: k */
    public CookieStore m1973k() {
        return (CookieStore) m521a("http.cookie-store", (Class<Object>) CookieStore.class);
    }

    /* renamed from: l */
    public CredentialsProvider m1972l() {
        return (CredentialsProvider) m521a("http.auth.credentials-provider", (Class<Object>) CredentialsProvider.class);
    }

    /* renamed from: m */
    public RouteInfo m1971m() {
        return (RouteInfo) m521a("http.route", (Class<Object>) HttpRoute.class);
    }

    /* renamed from: n */
    public AuthState m1970n() {
        return (AuthState) m521a("http.auth.proxy-scope", (Class<Object>) AuthState.class);
    }

    /* renamed from: o */
    public List<URI> m1969o() {
        return (List) m521a(DefaultRedirectHandler.REDIRECT_LOCATIONS, (Class<Object>) List.class);
    }

    /* renamed from: p */
    public RequestConfig m1968p() {
        RequestConfig requestConfig = (RequestConfig) m521a("http.request-config", (Class<Object>) RequestConfig.class);
        return requestConfig != null ? requestConfig : RequestConfig.f42630a;
    }

    /* renamed from: q */
    public AuthState m1967q() {
        return (AuthState) m521a("http.auth.target-scope", (Class<Object>) AuthState.class);
    }

    /* renamed from: r */
    public Object m1966r() {
        return getAttribute("http.user-token");
    }

    public HttpClientContext() {
    }

    /* renamed from: a */
    public void m1983a(CredentialsProvider credentialsProvider) {
        mo488a("http.auth.credentials-provider", credentialsProvider);
    }

    /* renamed from: a */
    public void m1984a(AuthCache authCache) {
        mo488a("http.auth.auth-cache", authCache);
    }

    /* renamed from: a */
    public void m1982a(RequestConfig requestConfig) {
        mo488a("http.request-config", requestConfig);
    }
}
