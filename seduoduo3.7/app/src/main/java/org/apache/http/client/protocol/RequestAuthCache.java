package org.apache.http.client.protocol;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.auth.AuthProtocolState;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.AuthState;
import org.apache.http.auth.Credentials;
import org.apache.http.client.AuthCache;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.conn.routing.RouteInfo;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class RequestAuthCache implements HttpRequestInterceptor {

    /* renamed from: a */
    public final Log f42735a = LogFactory.m2191c(RequestAuthCache.class);

    /* renamed from: a */
    public final void m1965a(HttpHost httpHost, AuthScheme authScheme, AuthState authState, CredentialsProvider credentialsProvider) {
        String e = authScheme.mo1530e();
        if (this.f42735a.mo2133c()) {
            Log log = this.f42735a;
            log.mo2143a("Re-using cached '" + e + "' auth scheme for " + httpHost);
        }
        Credentials a = credentialsProvider.mo1420a(new AuthScope(httpHost, AuthScope.f42588b, e));
        if (a != null) {
            authState.m2089a(authScheme, a);
        } else {
            this.f42735a.mo2143a("No credentials for preemptive authentication");
        }
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest httpRequest, HttpContext httpContext) throws HttpException, IOException {
        AuthScheme a;
        AuthScheme a2;
        Args.m475a(httpRequest, "HTTP request");
        Args.m475a(httpContext, "HTTP context");
        HttpClientContext a3 = HttpClientContext.m1981a(httpContext);
        AuthCache f = a3.m1978f();
        if (f == null) {
            this.f42735a.mo2143a("Auth cache not set in the context");
            return;
        }
        CredentialsProvider l = a3.m1972l();
        if (l == null) {
            this.f42735a.mo2143a("Credentials provider not set in the context");
            return;
        }
        RouteInfo m = a3.m1971m();
        if (m == null) {
            this.f42735a.mo2143a("Route info not set in the context");
            return;
        }
        HttpHost c = a3.m518c();
        if (c == null) {
            this.f42735a.mo2143a("Target host not set in the context");
            return;
        }
        if (c.m2112e() < 0) {
            c = new HttpHost(c.m2113d(), m.mo1830e().m2112e(), c.m2111f());
        }
        AuthState q = a3.m1967q();
        if (!(q == null || q.m2086d() != AuthProtocolState.UNCHALLENGED || (a2 = f.mo1510a(c)) == null)) {
            m1965a(c, a2, q, l);
        }
        HttpHost d = m.mo1831d();
        AuthState n = a3.m1970n();
        if (d != null && n != null && n.m2086d() == AuthProtocolState.UNCHALLENGED && (a = f.mo1510a(d)) != null) {
            m1965a(d, a, n, l);
        }
    }
}
