package org.apache.http.impl.client;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.ConnectionReuseStrategy;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.NoHttpResponseException;
import org.apache.http.ProtocolException;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthState;
import org.apache.http.client.AuthenticationHandler;
import org.apache.http.client.AuthenticationStrategy;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.NonRepeatableRequestException;
import org.apache.http.client.RedirectException;
import org.apache.http.client.RedirectHandler;
import org.apache.http.client.RedirectStrategy;
import org.apache.http.client.RequestDirector;
import org.apache.http.client.UserTokenHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.params.HttpClientParams;
import org.apache.http.client.utils.URIUtils;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.ConnectionKeepAliveStrategy;
import org.apache.http.conn.ManagedClientConnection;
import org.apache.http.conn.routing.BasicRouteDirector;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.routing.HttpRoutePlanner;
import org.apache.http.entity.BufferedHttpEntity;
import org.apache.http.message.BasicHttpRequest;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;
import org.apache.http.protocol.HttpContext;
import org.apache.http.protocol.HttpProcessor;
import org.apache.http.protocol.HttpRequestExecutor;
import org.apache.http.util.Args;
import org.apache.http.util.EntityUtils;

@Deprecated
/* loaded from: classes3.dex */
public class DefaultRequestDirector implements RequestDirector {

    /* renamed from: a */
    public final Log f43256a;

    /* renamed from: b */
    public final ClientConnectionManager f43257b;

    /* renamed from: c */
    public final HttpRoutePlanner f43258c;

    /* renamed from: d */
    public final ConnectionReuseStrategy f43259d;

    /* renamed from: e */
    public final ConnectionKeepAliveStrategy f43260e;

    /* renamed from: f */
    public final HttpRequestExecutor f43261f;

    /* renamed from: g */
    public final HttpProcessor f43262g;

    /* renamed from: h */
    public final HttpRequestRetryHandler f43263h;

    /* renamed from: i */
    public final RedirectHandler f43264i;

    /* renamed from: j */
    public final RedirectStrategy f43265j;

    /* renamed from: k */
    public final AuthenticationHandler f43266k;

    /* renamed from: l */
    public final AuthenticationStrategy f43267l;

    /* renamed from: m */
    public final AuthenticationHandler f43268m;

    /* renamed from: n */
    public final AuthenticationStrategy f43269n;

    /* renamed from: o */
    public final UserTokenHandler f43270o;

    /* renamed from: p */
    public final HttpParams f43271p;

    /* renamed from: q */
    public ManagedClientConnection f43272q;

    /* renamed from: r */
    public final AuthState f43273r;

    /* renamed from: s */
    public final AuthState f43274s;

    /* renamed from: t */
    public final HttpAuthenticator f43275t;

    /* renamed from: u */
    public int f43276u;

    /* renamed from: v */
    public int f43277v;

    /* renamed from: w */
    public final int f43278w;

    /* renamed from: x */
    public HttpHost f43279x;

    public DefaultRequestDirector(HttpRequestExecutor httpRequestExecutor, ClientConnectionManager clientConnectionManager, ConnectionReuseStrategy connectionReuseStrategy, ConnectionKeepAliveStrategy connectionKeepAliveStrategy, HttpRoutePlanner httpRoutePlanner, HttpProcessor httpProcessor, HttpRequestRetryHandler httpRequestRetryHandler, RedirectHandler redirectHandler, AuthenticationHandler authenticationHandler, AuthenticationHandler authenticationHandler2, UserTokenHandler userTokenHandler, HttpParams httpParams) {
        this(LogFactory.m2191c(DefaultRequestDirector.class), httpRequestExecutor, clientConnectionManager, connectionReuseStrategy, connectionKeepAliveStrategy, httpRoutePlanner, httpProcessor, httpRequestRetryHandler, new DefaultRedirectStrategyAdaptor(redirectHandler), new AuthenticationStrategyAdaptor(authenticationHandler), new AuthenticationStrategyAdaptor(authenticationHandler2), userTokenHandler, httpParams);
    }

    /* renamed from: a */
    public final RequestWrapper m1486a(HttpRequest httpRequest) throws ProtocolException {
        if (httpRequest instanceof HttpEntityEnclosingRequest) {
            return new EntityEnclosingRequestWrapper((HttpEntityEnclosingRequest) httpRequest);
        }
        return new RequestWrapper(httpRequest);
    }

    /* renamed from: b */
    public final HttpResponse m1478b(RoutedRequest routedRequest, HttpContext httpContext) throws HttpException, IOException {
        RequestWrapper a = routedRequest.m1427a();
        HttpRoute b = routedRequest.m1426b();
        IOException e = null;
        while (true) {
            this.f43276u++;
            a.m1430m();
            if (!a.mo1429n()) {
                this.f43256a.mo2143a("Cannot retry non-repeatable request");
                if (e != null) {
                    throw new NonRepeatableRequestException("Cannot retry request with a non-repeatable request entity.  The cause lists the reason the original request failed.", e);
                }
                throw new NonRepeatableRequestException("Cannot retry request with a non-repeatable request entity.");
            }
            try {
                if (!this.f43272q.isOpen()) {
                    if (!b.mo1833c()) {
                        this.f43256a.mo2143a("Reopening the direct connection.");
                        this.f43272q.mo1033a(b, httpContext, this.f43271p);
                    } else {
                        this.f43256a.mo2143a("Proxied connection. Need to start over.");
                        return null;
                    }
                }
                if (this.f43256a.mo2133c()) {
                    this.f43256a.mo2143a("Attempt " + this.f43276u + " to execute request");
                }
                return this.f43261f.m496c(a, this.f43272q, httpContext);
            } catch (IOException e2) {
                e = e2;
                this.f43256a.mo2143a("Closing the connection.");
                try {
                    this.f43272q.close();
                } catch (IOException unused) {
                }
                if (this.f43263h.retryRequest(e, a.m1432k(), httpContext)) {
                    if (this.f43256a.mo2129d()) {
                        this.f43256a.mo2136b("I/O exception (" + e.getClass().getName() + ") caught when processing request to " + b + ": " + e.getMessage());
                    }
                    if (this.f43256a.mo2133c()) {
                        this.f43256a.mo2135b(e.getMessage(), e);
                    }
                    if (this.f43256a.mo2129d()) {
                        this.f43256a.mo2136b("Retrying request to " + b);
                    }
                } else if (e instanceof NoHttpResponseException) {
                    NoHttpResponseException noHttpResponseException = new NoHttpResponseException(b.mo1830e().m2110g() + " failed to respond");
                    noHttpResponseException.setStackTrace(e.getStackTrace());
                    throw noHttpResponseException;
                } else {
                    throw e;
                }
            }
        }
    }

    /* renamed from: c */
    public void m1477c(HttpRoute httpRoute, HttpContext httpContext) throws HttpException, IOException {
        int a;
        BasicRouteDirector basicRouteDirector = new BasicRouteDirector();
        do {
            HttpRoute z = this.f43272q.mo1021z();
            a = basicRouteDirector.mo1841a(httpRoute, z);
            switch (a) {
                case -1:
                    throw new HttpException("Unable to establish route: planned = " + httpRoute + "; current = " + z);
                case 0:
                    break;
                case 1:
                case 2:
                    this.f43272q.mo1033a(httpRoute, httpContext, this.f43271p);
                    continue;
                case 3:
                    boolean b = m1479b(httpRoute, httpContext);
                    this.f43256a.mo2143a("Tunnel to target created.");
                    this.f43272q.mo1031a(b, this.f43271p);
                    continue;
                case 4:
                    int a2 = z.mo1839a() - 1;
                    boolean a3 = m1485a(httpRoute, a2, httpContext);
                    this.f43256a.mo2143a("Tunnel to proxy created.");
                    this.f43272q.mo1035a(httpRoute.mo1838a(a2), a3, this.f43271p);
                    continue;
                case 5:
                    this.f43272q.mo1032a(httpContext, this.f43271p);
                    continue;
                default:
                    throw new IllegalStateException("Unknown step indicator " + a + " from RouteDirector.");
            }
        } while (a > 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x027b, code lost:
        r12.f43272q.mo1022y();
     */
    @Override // org.apache.http.client.RequestDirector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.apache.http.HttpResponse execute(org.apache.http.HttpHost r13, org.apache.http.HttpRequest r14, org.apache.http.protocol.HttpContext r15) throws org.apache.http.HttpException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 667
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.client.DefaultRequestDirector.execute(org.apache.http.HttpHost, org.apache.http.HttpRequest, org.apache.http.protocol.HttpContext):org.apache.http.HttpResponse");
    }

    public DefaultRequestDirector(Log log, HttpRequestExecutor httpRequestExecutor, ClientConnectionManager clientConnectionManager, ConnectionReuseStrategy connectionReuseStrategy, ConnectionKeepAliveStrategy connectionKeepAliveStrategy, HttpRoutePlanner httpRoutePlanner, HttpProcessor httpProcessor, HttpRequestRetryHandler httpRequestRetryHandler, RedirectStrategy redirectStrategy, AuthenticationHandler authenticationHandler, AuthenticationHandler authenticationHandler2, UserTokenHandler userTokenHandler, HttpParams httpParams) {
        this(LogFactory.m2191c(DefaultRequestDirector.class), httpRequestExecutor, clientConnectionManager, connectionReuseStrategy, connectionKeepAliveStrategy, httpRoutePlanner, httpProcessor, httpRequestRetryHandler, redirectStrategy, new AuthenticationStrategyAdaptor(authenticationHandler), new AuthenticationStrategyAdaptor(authenticationHandler2), userTokenHandler, httpParams);
    }

    public DefaultRequestDirector(Log log, HttpRequestExecutor httpRequestExecutor, ClientConnectionManager clientConnectionManager, ConnectionReuseStrategy connectionReuseStrategy, ConnectionKeepAliveStrategy connectionKeepAliveStrategy, HttpRoutePlanner httpRoutePlanner, HttpProcessor httpProcessor, HttpRequestRetryHandler httpRequestRetryHandler, RedirectStrategy redirectStrategy, AuthenticationStrategy authenticationStrategy, AuthenticationStrategy authenticationStrategy2, UserTokenHandler userTokenHandler, HttpParams httpParams) {
        Args.m475a(log, "Log");
        Args.m475a(httpRequestExecutor, "Request executor");
        Args.m475a(clientConnectionManager, "Client connection manager");
        Args.m475a(connectionReuseStrategy, "Connection reuse strategy");
        Args.m475a(connectionKeepAliveStrategy, "Connection keep alive strategy");
        Args.m475a(httpRoutePlanner, "Route planner");
        Args.m475a(httpProcessor, "HTTP protocol processor");
        Args.m475a(httpRequestRetryHandler, "HTTP request retry handler");
        Args.m475a(redirectStrategy, "Redirect strategy");
        Args.m475a(authenticationStrategy, "Target authentication strategy");
        Args.m475a(authenticationStrategy2, "Proxy authentication strategy");
        Args.m475a(userTokenHandler, "User token handler");
        Args.m475a(httpParams, "HTTP parameters");
        this.f43256a = log;
        this.f43275t = new HttpAuthenticator(log);
        this.f43261f = httpRequestExecutor;
        this.f43257b = clientConnectionManager;
        this.f43259d = connectionReuseStrategy;
        this.f43260e = connectionKeepAliveStrategy;
        this.f43258c = httpRoutePlanner;
        this.f43262g = httpProcessor;
        this.f43263h = httpRequestRetryHandler;
        this.f43265j = redirectStrategy;
        this.f43267l = authenticationStrategy;
        this.f43269n = authenticationStrategy2;
        this.f43270o = userTokenHandler;
        this.f43271p = httpParams;
        if (redirectStrategy instanceof DefaultRedirectStrategyAdaptor) {
            this.f43264i = ((DefaultRedirectStrategyAdaptor) redirectStrategy).m1491a();
        } else {
            this.f43264i = null;
        }
        if (authenticationStrategy instanceof AuthenticationStrategyAdaptor) {
            this.f43266k = ((AuthenticationStrategyAdaptor) authenticationStrategy).m1518a();
        } else {
            this.f43266k = null;
        }
        if (authenticationStrategy2 instanceof AuthenticationStrategyAdaptor) {
            this.f43268m = ((AuthenticationStrategyAdaptor) authenticationStrategy2).m1518a();
        } else {
            this.f43268m = null;
        }
        this.f43272q = null;
        this.f43276u = 0;
        this.f43277v = 0;
        this.f43273r = new AuthState();
        this.f43274s = new AuthState();
        this.f43278w = this.f43271p.mo614b("http.protocol.max-redirects", 100);
    }

    /* renamed from: a */
    public void m1483a(RequestWrapper requestWrapper, HttpRoute httpRoute) throws ProtocolException {
        URI uri;
        try {
            URI j = requestWrapper.mo1433j();
            if (httpRoute.mo1831d() == null || httpRoute.mo1833c()) {
                if (j.isAbsolute()) {
                    uri = URIUtils.m1918a(j, (HttpHost) null, URIUtils.f42769d);
                } else {
                    uri = URIUtils.m1915c(j);
                }
            } else if (!j.isAbsolute()) {
                uri = URIUtils.m1918a(j, httpRoute.mo1830e(), URIUtils.f42769d);
            } else {
                uri = URIUtils.m1915c(j);
            }
            requestWrapper.m1435a(uri);
        } catch (URISyntaxException e) {
            throw new ProtocolException("Invalid URI: " + requestWrapper.mo702h().getUri(), e);
        }
    }

    /* renamed from: a */
    public final void m1481a(RoutedRequest routedRequest, HttpContext httpContext) throws HttpException, IOException {
        HttpRoute b = routedRequest.m1426b();
        RequestWrapper a = routedRequest.m1427a();
        int i = 0;
        while (true) {
            httpContext.mo488a("http.request", a);
            i++;
            try {
                if (!this.f43272q.isOpen()) {
                    this.f43272q.mo1033a(b, httpContext, this.f43271p);
                } else {
                    this.f43272q.setSocketTimeout(HttpConnectionParams.m623d(this.f43271p));
                }
                m1477c(b, httpContext);
                return;
            } catch (IOException e) {
                try {
                    this.f43272q.close();
                } catch (IOException unused) {
                }
                if (!this.f43263h.retryRequest(e, i, httpContext)) {
                    throw e;
                } else if (this.f43256a.mo2129d()) {
                    Log log = this.f43256a;
                    log.mo2136b("I/O exception (" + e.getClass().getName() + ") caught when connecting to " + b + ": " + e.getMessage());
                    if (this.f43256a.mo2133c()) {
                        this.f43256a.mo2135b(e.getMessage(), e);
                    }
                    Log log2 = this.f43256a;
                    log2.mo2136b("Retrying connect to " + b);
                }
            }
        }
    }

    /* renamed from: a */
    public HttpRoute m1487a(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws HttpException {
        HttpRoutePlanner httpRoutePlanner = this.f43258c;
        if (httpHost == null) {
            httpHost = (HttpHost) httpRequest.getParams().getParameter("http.default-host");
        }
        return httpRoutePlanner.mo979a(httpHost, httpRequest, httpContext);
    }

    /* renamed from: a */
    public boolean m1485a(HttpRoute httpRoute, int i, HttpContext httpContext) throws HttpException, IOException {
        throw new HttpException("Proxy chains are not supported.");
    }

    /* renamed from: b */
    public void m1480b() {
        try {
            this.f43272q.mo831b();
        } catch (IOException e) {
            this.f43256a.mo2135b("IOException releasing connection", e);
        }
        this.f43272q = null;
    }

    /* renamed from: a */
    public HttpRequest m1484a(HttpRoute httpRoute, HttpContext httpContext) {
        HttpHost e = httpRoute.mo1830e();
        String d = e.m2113d();
        int e2 = e.m2112e();
        if (e2 < 0) {
            e2 = this.f43257b.mo914a().m1816b(e.m2111f()).m1824a();
        }
        StringBuilder sb = new StringBuilder(d.length() + 6);
        sb.append(d);
        sb.append(':');
        sb.append(Integer.toString(e2));
        return new BasicHttpRequest("CONNECT", sb.toString(), HttpProtocolParams.m606b(this.f43271p));
    }

    /* renamed from: b */
    public boolean m1479b(HttpRoute httpRoute, HttpContext httpContext) throws HttpException, IOException {
        HttpResponse c;
        HttpHost d = httpRoute.mo1831d();
        HttpHost e = httpRoute.mo1830e();
        while (true) {
            if (!this.f43272q.isOpen()) {
                this.f43272q.mo1033a(httpRoute, httpContext, this.f43271p);
            }
            HttpRequest a = m1484a(httpRoute, httpContext);
            a.mo737a(this.f43271p);
            httpContext.mo488a("http.target_host", e);
            httpContext.mo488a("http.route", httpRoute);
            httpContext.mo488a("http.proxy_host", d);
            httpContext.mo488a("http.connection", this.f43272q);
            httpContext.mo488a("http.request", a);
            this.f43261f.m499a(a, this.f43262g, httpContext);
            c = this.f43261f.m496c(a, this.f43272q, httpContext);
            c.mo737a(this.f43271p);
            this.f43261f.m498a(c, this.f43262g, httpContext);
            if (c.mo696f().mo679d() < 200) {
                throw new HttpException("Unexpected response to CONNECT request: " + c.mo696f());
            } else if (HttpClientParams.m1987b(this.f43271p)) {
                if (!this.f43275t.m1642b(d, c, this.f43269n, this.f43274s, httpContext) || !this.f43275t.m1460c(d, c, this.f43269n, this.f43274s, httpContext)) {
                    break;
                } else if (this.f43259d.mo1496a(c, httpContext)) {
                    this.f43256a.mo2143a("Connection kept alive");
                    EntityUtils.m438a(c.mo701a());
                } else {
                    this.f43272q.close();
                }
            }
        }
        if (c.mo696f().mo679d() > 299) {
            HttpEntity a2 = c.mo701a();
            if (a2 != null) {
                c.mo699a(new BufferedHttpEntity(a2));
            }
            this.f43272q.close();
            throw new TunnelRefusedException("CONNECT refused by proxy: " + c.mo696f(), c);
        }
        this.f43272q.mo1022y();
        return false;
    }

    /* renamed from: a */
    public RoutedRequest m1482a(RoutedRequest routedRequest, HttpResponse httpResponse, HttpContext httpContext) throws HttpException, IOException {
        HttpHost httpHost;
        HttpRoute b = routedRequest.m1426b();
        RequestWrapper a = routedRequest.m1427a();
        HttpParams params = a.getParams();
        if (HttpClientParams.m1987b(params)) {
            HttpHost httpHost2 = (HttpHost) httpContext.getAttribute("http.target_host");
            if (httpHost2 == null) {
                httpHost2 = b.mo1830e();
            }
            if (httpHost2.m2112e() < 0) {
                httpHost = new HttpHost(httpHost2.m2113d(), this.f43257b.mo914a().m1818a(httpHost2).m1824a(), httpHost2.m2111f());
            } else {
                httpHost = httpHost2;
            }
            boolean b2 = this.f43275t.m1642b(httpHost, httpResponse, this.f43267l, this.f43273r, httpContext);
            HttpHost d = b.mo1831d();
            if (d == null) {
                d = b.mo1830e();
            }
            HttpHost httpHost3 = d;
            boolean b3 = this.f43275t.m1642b(httpHost3, httpResponse, this.f43269n, this.f43274s, httpContext);
            if (b2) {
                if (this.f43275t.m1460c(httpHost, httpResponse, this.f43267l, this.f43273r, httpContext)) {
                    return routedRequest;
                }
            }
            if (b3 && this.f43275t.m1460c(httpHost3, httpResponse, this.f43269n, this.f43274s, httpContext)) {
                return routedRequest;
            }
        }
        if (!HttpClientParams.m1985c(params) || !this.f43265j.mo1489b(a, httpResponse, httpContext)) {
            return null;
        }
        int i = this.f43277v;
        if (i < this.f43278w) {
            this.f43277v = i + 1;
            this.f43279x = null;
            HttpUriRequest a2 = this.f43265j.mo1490a(a, httpResponse, httpContext);
            a2.mo736a(a.m1431l().mo728e());
            URI j = a2.mo1433j();
            HttpHost a3 = URIUtils.m1921a(j);
            if (a3 != null) {
                if (!b.mo1830e().equals(a3)) {
                    this.f43256a.mo2143a("Resetting target auth state");
                    this.f43273r.m2084f();
                    AuthScheme b4 = this.f43274s.m2088b();
                    if (b4 != null && b4.mo1532c()) {
                        this.f43256a.mo2143a("Resetting proxy auth state");
                        this.f43274s.m2084f();
                    }
                }
                RequestWrapper a4 = m1486a(a2);
                a4.mo737a(params);
                HttpRoute a5 = m1487a(a3, a4, httpContext);
                RoutedRequest routedRequest2 = new RoutedRequest(a4, a5);
                if (this.f43256a.mo2133c()) {
                    Log log = this.f43256a;
                    log.mo2143a("Redirecting to '" + j + "' via " + a5);
                }
                return routedRequest2;
            }
            throw new ProtocolException("Redirect URI does not specify a valid host name: " + j);
        }
        throw new RedirectException("Maximum redirects (" + this.f43278w + ") exceeded");
    }

    /* renamed from: a */
    public final void m1488a() {
        ManagedClientConnection managedClientConnection = this.f43272q;
        if (managedClientConnection != null) {
            this.f43272q = null;
            try {
                managedClientConnection.mo834a();
            } catch (IOException e) {
                if (this.f43256a.mo2133c()) {
                    this.f43256a.mo2135b(e.getMessage(), e);
                }
            }
            try {
                managedClientConnection.mo831b();
            } catch (IOException e2) {
                this.f43256a.mo2135b("Error releasing connection", e2);
            }
        }
    }
}
