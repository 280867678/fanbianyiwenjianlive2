package org.apache.http.client.protocol;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;
import org.apache.http.auth.AuthProtocolState;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthState;
import org.apache.http.client.AuthCache;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.impl.client.BasicAuthCache;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public class ResponseAuthCache implements HttpResponseInterceptor {

    /* renamed from: a */
    public final Log f42740a = LogFactory.m2191c(ResponseAuthCache.class);

    /* renamed from: org.apache.http.client.protocol.ResponseAuthCache$1 */
    /* loaded from: classes3.dex */
    static /* synthetic */ class C53071 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f42741a = new int[AuthProtocolState.values().length];

        static {
            try {
                f42741a[AuthProtocolState.CHALLENGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42741a[AuthProtocolState.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // org.apache.http.HttpResponseInterceptor
    /* renamed from: a */
    public void mo490a(HttpResponse httpResponse, HttpContext httpContext) throws HttpException, IOException {
        Args.m475a(httpResponse, "HTTP request");
        Args.m475a(httpContext, "HTTP context");
        AuthCache authCache = (AuthCache) httpContext.getAttribute("http.auth.auth-cache");
        HttpHost httpHost = (HttpHost) httpContext.getAttribute("http.target_host");
        AuthState authState = (AuthState) httpContext.getAttribute("http.auth.target-scope");
        if (!(httpHost == null || authState == null)) {
            if (this.f42740a.mo2133c()) {
                Log log = this.f42740a;
                log.mo2143a("Target auth state: " + authState.m2086d());
            }
            if (m1961a(authState)) {
                SchemeRegistry schemeRegistry = (SchemeRegistry) httpContext.getAttribute("http.scheme-registry");
                if (httpHost.m2112e() < 0) {
                    httpHost = new HttpHost(httpHost.m2113d(), schemeRegistry.m1818a(httpHost).m1823a(httpHost.m2112e()), httpHost.m2111f());
                }
                if (authCache == null) {
                    authCache = new BasicAuthCache();
                    httpContext.mo488a("http.auth.auth-cache", authCache);
                }
                int i = C53071.f42741a[authState.m2086d().ordinal()];
                if (i == 1) {
                    m1960a(authCache, httpHost, authState.m2088b());
                } else if (i == 2) {
                    m1959b(authCache, httpHost, authState.m2088b());
                }
            }
        }
        HttpHost httpHost2 = (HttpHost) httpContext.getAttribute("http.proxy_host");
        AuthState authState2 = (AuthState) httpContext.getAttribute("http.auth.proxy-scope");
        if (httpHost2 != null && authState2 != null) {
            if (this.f42740a.mo2133c()) {
                Log log2 = this.f42740a;
                log2.mo2143a("Proxy auth state: " + authState2.m2086d());
            }
            if (m1961a(authState2)) {
                if (authCache == null) {
                    authCache = new BasicAuthCache();
                    httpContext.mo488a("http.auth.auth-cache", authCache);
                }
                int i2 = C53071.f42741a[authState2.m2086d().ordinal()];
                if (i2 == 1) {
                    m1960a(authCache, httpHost2, authState2.m2088b());
                } else if (i2 == 2) {
                    m1959b(authCache, httpHost2, authState2.m2088b());
                }
            }
        }
    }

    /* renamed from: b */
    public final void m1959b(AuthCache authCache, HttpHost httpHost, AuthScheme authScheme) {
        if (this.f42740a.mo2133c()) {
            Log log = this.f42740a;
            log.mo2143a("Removing from cache '" + authScheme.mo1530e() + "' auth scheme for " + httpHost);
        }
        authCache.mo1508b(httpHost);
    }

    /* renamed from: a */
    public final boolean m1961a(AuthState authState) {
        AuthScheme b = authState.m2088b();
        if (b == null || !b.mo1542b()) {
            return false;
        }
        String e = b.mo1530e();
        return e.equalsIgnoreCase("Basic") || e.equalsIgnoreCase("Digest");
    }

    /* renamed from: a */
    public final void m1960a(AuthCache authCache, HttpHost httpHost, AuthScheme authScheme) {
        if (this.f42740a.mo2133c()) {
            Log log = this.f42740a;
            log.mo2143a("Caching '" + authScheme.mo1530e() + "' auth scheme for " + httpHost);
        }
        authCache.mo1509a(httpHost, authScheme);
    }
}
