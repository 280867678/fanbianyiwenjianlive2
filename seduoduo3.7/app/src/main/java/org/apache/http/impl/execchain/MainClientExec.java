package org.apache.http.impl.execchain;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.ConnectionReuseStrategy;
import org.apache.http.HttpClientConnection;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthState;
import org.apache.http.client.AuthenticationStrategy;
import org.apache.http.client.UserTokenHandler;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.conn.ConnectionKeepAliveStrategy;
import org.apache.http.conn.HttpClientConnectionManager;
import org.apache.http.conn.routing.BasicRouteDirector;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.routing.HttpRouteDirector;
import org.apache.http.conn.routing.RouteTracker;
import org.apache.http.impl.auth.HttpAuthenticator;
import org.apache.http.protocol.HttpProcessor;
import org.apache.http.protocol.HttpRequestExecutor;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class MainClientExec implements ClientExecChain {

    /* renamed from: b */
    public final HttpRequestExecutor f43922b;

    /* renamed from: c */
    public final HttpClientConnectionManager f43923c;

    /* renamed from: d */
    public final ConnectionReuseStrategy f43924d;

    /* renamed from: e */
    public final ConnectionKeepAliveStrategy f43925e;

    /* renamed from: f */
    public final HttpProcessor f43926f;

    /* renamed from: g */
    public final AuthenticationStrategy f43927g;

    /* renamed from: h */
    public final AuthenticationStrategy f43928h;

    /* renamed from: j */
    public final UserTokenHandler f43930j;

    /* renamed from: a */
    public final Log f43921a = LogFactory.m2191c(MainClientExec.class);

    /* renamed from: i */
    public final HttpAuthenticator f43929i = new HttpAuthenticator();

    /* renamed from: k */
    public final HttpRouteDirector f43931k = new BasicRouteDirector();

    public MainClientExec(HttpRequestExecutor httpRequestExecutor, HttpClientConnectionManager httpClientConnectionManager, ConnectionReuseStrategy connectionReuseStrategy, ConnectionKeepAliveStrategy connectionKeepAliveStrategy, HttpProcessor httpProcessor, AuthenticationStrategy authenticationStrategy, AuthenticationStrategy authenticationStrategy2, UserTokenHandler userTokenHandler) {
        Args.m475a(httpRequestExecutor, "HTTP request executor");
        Args.m475a(httpClientConnectionManager, "Client connection manager");
        Args.m475a(connectionReuseStrategy, "Connection reuse strategy");
        Args.m475a(connectionKeepAliveStrategy, "Connection keep alive strategy");
        Args.m475a(httpProcessor, "Proxy HTTP processor");
        Args.m475a(authenticationStrategy, "Target authentication strategy");
        Args.m475a(authenticationStrategy2, "Proxy authentication strategy");
        Args.m475a(userTokenHandler, "User token handler");
        this.f43922b = httpRequestExecutor;
        this.f43923c = httpClientConnectionManager;
        this.f43924d = connectionReuseStrategy;
        this.f43925e = connectionKeepAliveStrategy;
        this.f43926f = httpProcessor;
        this.f43927g = authenticationStrategy;
        this.f43928h = authenticationStrategy2;
        this.f43930j = userTokenHandler;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00eb, code lost:
        if (r28.mo1434g() != false) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f3, code lost:
        throw new org.apache.http.impl.execchain.RequestAbortedException(r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03aa  */
    @Override // org.apache.http.impl.execchain.ClientExecChain
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.apache.http.client.methods.CloseableHttpResponse mo806a(org.apache.http.conn.routing.HttpRoute r25, org.apache.http.client.methods.HttpRequestWrapper r26, org.apache.http.client.protocol.HttpClientContext r27, org.apache.http.client.methods.HttpExecutionAware r28) throws java.io.IOException, org.apache.http.HttpException {
        /*
            Method dump skipped, instructions count: 994
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.execchain.MainClientExec.mo806a(org.apache.http.conn.routing.HttpRoute, org.apache.http.client.methods.HttpRequestWrapper, org.apache.http.client.protocol.HttpClientContext, org.apache.http.client.methods.HttpExecutionAware):org.apache.http.client.methods.CloseableHttpResponse");
    }

    /* renamed from: b */
    public void m822b(AuthState authState, HttpClientConnection httpClientConnection, HttpRoute httpRoute, HttpRequest httpRequest, HttpClientContext httpClientContext) throws HttpException, IOException {
        int a;
        int c = httpClientContext.m1968p().m2057c();
        RouteTracker routeTracker = new RouteTracker(httpRoute);
        do {
            HttpRoute i = routeTracker.m1826i();
            a = this.f43931k.mo1841a(httpRoute, i);
            boolean z = true;
            int i2 = 0;
            switch (a) {
                case -1:
                    throw new HttpException("Unable to establish route: planned = " + httpRoute + "; current = " + i);
                case 0:
                    this.f43923c.mo1004a(httpClientConnection, httpRoute, httpClientContext);
                    continue;
                case 1:
                    HttpClientConnectionManager httpClientConnectionManager = this.f43923c;
                    if (c > 0) {
                        i2 = c;
                    }
                    httpClientConnectionManager.mo1005a(httpClientConnection, httpRoute, i2, httpClientContext);
                    routeTracker.m1836a(httpRoute.mo1840A());
                    continue;
                case 2:
                    this.f43923c.mo1005a(httpClientConnection, httpRoute, c > 0 ? c : 0, httpClientContext);
                    HttpHost d = httpRoute.mo1831d();
                    if (!httpRoute.mo1840A() || httpRoute.mo1833c()) {
                        z = false;
                    }
                    routeTracker.m1837a(d, z);
                    continue;
                case 3:
                    boolean a2 = m825a(authState, httpClientConnection, httpRoute, httpRequest, httpClientContext);
                    this.f43921a.mo2143a("Tunnel to target created.");
                    routeTracker.m1832c(a2);
                    continue;
                case 4:
                    m823a(httpRoute, i.mo1839a() - 1, httpClientContext);
                    throw null;
                case 5:
                    this.f43923c.mo993b(httpClientConnection, httpRoute, httpClientContext);
                    routeTracker.m1834b(httpRoute.mo1840A());
                    continue;
                default:
                    throw new IllegalStateException("Unknown step indicator " + a + " from RouteDirector.");
            }
        } while (a > 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x009d, code lost:
        if (r16.f43924d.mo1496a(r7, r21) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009f, code lost:
        r16.f43921a.mo2143a("Connection kept alive");
        org.apache.http.util.EntityUtils.m438a(r7.mo701a());
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00af, code lost:
        r18.close();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m825a(org.apache.http.auth.AuthState r17, org.apache.http.HttpClientConnection r18, org.apache.http.conn.routing.HttpRoute r19, org.apache.http.HttpRequest r20, org.apache.http.client.protocol.HttpClientContext r21) throws org.apache.http.HttpException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.execchain.MainClientExec.m825a(org.apache.http.auth.AuthState, org.apache.http.HttpClientConnection, org.apache.http.conn.routing.HttpRoute, org.apache.http.HttpRequest, org.apache.http.client.protocol.HttpClientContext):boolean");
    }

    /* renamed from: a */
    public final boolean m823a(HttpRoute httpRoute, int i, HttpClientContext httpClientContext) throws HttpException {
        throw new HttpException("Proxy chains are not supported.");
    }

    /* renamed from: a */
    public final boolean m824a(AuthState authState, AuthState authState2, HttpRoute httpRoute, HttpResponse httpResponse, HttpClientContext httpClientContext) {
        if (!httpClientContext.m1968p().m2048l()) {
            return false;
        }
        HttpHost c = httpClientContext.m518c();
        if (c == null) {
            c = httpRoute.mo1830e();
        }
        if (c.m2112e() < 0) {
            c = new HttpHost(c.m2113d(), httpRoute.mo1830e().m2112e(), c.m2111f());
        }
        boolean b = this.f43929i.m1642b(c, httpResponse, this.f43927g, authState, httpClientContext);
        HttpHost d = httpRoute.mo1831d();
        if (d == null) {
            d = httpRoute.mo1830e();
        }
        boolean b2 = this.f43929i.m1642b(d, httpResponse, this.f43928h, authState2, httpClientContext);
        if (b) {
            return this.f43929i.m1646a(c, httpResponse, this.f43927g, authState, httpClientContext);
        } else if (!b2) {
            return false;
        } else {
            return this.f43929i.m1646a(d, httpResponse, this.f43928h, authState2, httpClientContext);
        }
    }
}
