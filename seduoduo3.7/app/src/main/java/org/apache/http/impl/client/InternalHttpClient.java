package org.apache.http.impl.client;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.auth.AuthSchemeProvider;
import org.apache.http.auth.AuthState;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.CookieStore;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.Configurable;
import org.apache.http.client.methods.HttpExecutionAware;
import org.apache.http.client.methods.HttpRequestWrapper;
import org.apache.http.client.params.HttpClientParamConfig;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.config.Lookup;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.ClientConnectionRequest;
import org.apache.http.conn.HttpClientConnectionManager;
import org.apache.http.conn.ManagedClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.routing.HttpRoutePlanner;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.cookie.CookieSpecProvider;
import org.apache.http.impl.execchain.ClientExecChain;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpParamsNames;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class InternalHttpClient extends CloseableHttpClient implements Configurable {

    /* renamed from: a */
    public final ClientExecChain f43369a;

    /* renamed from: b */
    public final HttpClientConnectionManager f43370b;

    /* renamed from: c */
    public final HttpRoutePlanner f43371c;

    /* renamed from: d */
    public final Lookup<CookieSpecProvider> f43372d;

    /* renamed from: e */
    public final Lookup<AuthSchemeProvider> f43373e;

    /* renamed from: f */
    public final CookieStore f43374f;

    /* renamed from: g */
    public final CredentialsProvider f43375g;

    /* renamed from: h */
    public final RequestConfig f43376h;

    /* renamed from: i */
    public final List<Closeable> f43377i;
    public final Log log = LogFactory.m2191c(InternalHttpClient.class);

    public InternalHttpClient(ClientExecChain clientExecChain, HttpClientConnectionManager httpClientConnectionManager, HttpRoutePlanner httpRoutePlanner, Lookup<CookieSpecProvider> lookup, Lookup<AuthSchemeProvider> lookup2, CookieStore cookieStore, CredentialsProvider credentialsProvider, RequestConfig requestConfig, List<Closeable> list) {
        Args.m475a(clientExecChain, "HTTP client exec chain");
        Args.m475a(httpClientConnectionManager, "HTTP connection manager");
        Args.m475a(httpRoutePlanner, "HTTP route planner");
        this.f43369a = clientExecChain;
        this.f43370b = httpClientConnectionManager;
        this.f43371c = httpRoutePlanner;
        this.f43372d = lookup;
        this.f43373e = lookup2;
        this.f43374f = cookieStore;
        this.f43375g = credentialsProvider;
        this.f43376h = requestConfig;
        this.f43377i = list;
    }

    @Override // org.apache.http.client.methods.Configurable
    /* renamed from: S */
    public RequestConfig mo1445S() {
        return this.f43376h;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        List<Closeable> list = this.f43377i;
        if (list != null) {
            for (Closeable closeable : list) {
                try {
                    closeable.close();
                } catch (IOException e) {
                    this.log.mo2142a(e.getMessage(), e);
                }
            }
        }
    }

    @Override // org.apache.http.impl.client.CloseableHttpClient
    public CloseableHttpResponse doExecute(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws IOException, ClientProtocolException {
        Args.m475a(httpRequest, "HTTP request");
        RequestConfig requestConfig = null;
        HttpExecutionAware httpExecutionAware = httpRequest instanceof HttpExecutionAware ? (HttpExecutionAware) httpRequest : null;
        try {
            HttpRequestWrapper a = HttpRequestWrapper.m1999a(httpRequest, httpHost);
            if (httpContext == null) {
                httpContext = new BasicHttpContext();
            }
            HttpClientContext a2 = HttpClientContext.m1981a(httpContext);
            if (httpRequest instanceof Configurable) {
                requestConfig = ((Configurable) httpRequest).mo1445S();
            }
            if (requestConfig == null) {
                HttpParams params = httpRequest.getParams();
                if (!(params instanceof HttpParamsNames)) {
                    requestConfig = HttpClientParamConfig.m1990a(params, this.f43376h);
                } else if (!((HttpParamsNames) params).getNames().isEmpty()) {
                    requestConfig = HttpClientParamConfig.m1990a(params, this.f43376h);
                }
            }
            if (requestConfig != null) {
                a2.m1982a(requestConfig);
            }
            m1443a(a2);
            return this.f43369a.mo806a(m1444a(httpHost, a, a2), a, a2, httpExecutionAware);
        } catch (HttpException e) {
            throw new ClientProtocolException(e);
        }
    }

    @Override // org.apache.http.client.HttpClient
    public ClientConnectionManager getConnectionManager() {
        return new ClientConnectionManager() { // from class: org.apache.http.impl.client.InternalHttpClient.1
            @Override // org.apache.http.conn.ClientConnectionManager
            /* renamed from: a */
            public ClientConnectionRequest mo911a(HttpRoute httpRoute, Object obj) {
                throw new UnsupportedOperationException();
            }

            @Override // org.apache.http.conn.ClientConnectionManager
            public void shutdown() {
                InternalHttpClient.this.f43370b.shutdown();
            }

            @Override // org.apache.http.conn.ClientConnectionManager
            /* renamed from: a */
            public void mo912a(ManagedClientConnection managedClientConnection, long j, TimeUnit timeUnit) {
                throw new UnsupportedOperationException();
            }

            @Override // org.apache.http.conn.ClientConnectionManager
            /* renamed from: a */
            public SchemeRegistry mo914a() {
                throw new UnsupportedOperationException();
            }
        };
    }

    @Override // org.apache.http.client.HttpClient
    public HttpParams getParams() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public final HttpRoute m1444a(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws HttpException {
        if (httpHost == null) {
            httpHost = (HttpHost) httpRequest.getParams().getParameter("http.default-host");
        }
        return this.f43371c.mo979a(httpHost, httpRequest, httpContext);
    }

    /* renamed from: a */
    public final void m1443a(HttpClientContext httpClientContext) {
        if (httpClientContext.getAttribute("http.auth.target-scope") == null) {
            httpClientContext.mo488a("http.auth.target-scope", new AuthState());
        }
        if (httpClientContext.getAttribute("http.auth.proxy-scope") == null) {
            httpClientContext.mo488a("http.auth.proxy-scope", new AuthState());
        }
        if (httpClientContext.getAttribute("http.authscheme-registry") == null) {
            httpClientContext.mo488a("http.authscheme-registry", this.f43373e);
        }
        if (httpClientContext.getAttribute("http.cookiespec-registry") == null) {
            httpClientContext.mo488a("http.cookiespec-registry", this.f43372d);
        }
        if (httpClientContext.getAttribute("http.cookie-store") == null) {
            httpClientContext.mo488a("http.cookie-store", this.f43374f);
        }
        if (httpClientContext.getAttribute("http.auth.credentials-provider") == null) {
            httpClientContext.mo488a("http.auth.credentials-provider", this.f43375g);
        }
        if (httpClientContext.getAttribute("http.request-config") == null) {
            httpClientContext.mo488a("http.request-config", this.f43376h);
        }
    }
}
