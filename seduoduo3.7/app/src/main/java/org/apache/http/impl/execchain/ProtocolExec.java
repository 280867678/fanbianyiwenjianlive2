package org.apache.http.impl.execchain;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.ProtocolException;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpExecutionAware;
import org.apache.http.client.methods.HttpRequestWrapper;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.client.utils.URIUtils;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.protocol.HttpProcessor;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class ProtocolExec implements ClientExecChain {

    /* renamed from: a */
    public final Log f43938a = LogFactory.m2191c(ProtocolExec.class);

    /* renamed from: b */
    public final ClientExecChain f43939b;

    /* renamed from: c */
    public final HttpProcessor f43940c;

    public ProtocolExec(ClientExecChain clientExecChain, HttpProcessor httpProcessor) {
        Args.m475a(clientExecChain, "HTTP client request executor");
        Args.m475a(httpProcessor, "HTTP protocol processor");
        this.f43939b = clientExecChain;
        this.f43940c = httpProcessor;
    }

    /* renamed from: a */
    public void m820a(HttpRequestWrapper httpRequestWrapper, HttpRoute httpRoute, boolean z) throws ProtocolException {
        URI j = httpRequestWrapper.mo1433j();
        if (j != null) {
            try {
                httpRequestWrapper.m2001a(URIUtils.m1917a(j, httpRoute, z));
            } catch (URISyntaxException e) {
                throw new ProtocolException("Invalid URI: " + j, e);
            }
        }
    }

    @Override // org.apache.http.impl.execchain.ClientExecChain
    /* renamed from: a */
    public CloseableHttpResponse mo806a(HttpRoute httpRoute, HttpRequestWrapper httpRequestWrapper, HttpClientContext httpClientContext, HttpExecutionAware httpExecutionAware) throws IOException, HttpException {
        URI uri;
        String userInfo;
        Args.m475a(httpRoute, "HTTP route");
        Args.m475a(httpRequestWrapper, "HTTP request");
        Args.m475a(httpClientContext, "HTTP context");
        HttpRequest k = httpRequestWrapper.m1997k();
        HttpHost httpHost = null;
        if (k instanceof HttpUriRequest) {
            uri = ((HttpUriRequest) k).mo1433j();
        } else {
            String uri2 = k.mo702h().getUri();
            try {
                uri = URI.create(uri2);
            } catch (IllegalArgumentException e) {
                if (this.f43938a.mo2133c()) {
                    this.f43938a.mo2135b("Unable to parse '" + uri2 + "' as a valid URI; request URI and Host header may be inconsistent", e);
                }
                uri = null;
            }
        }
        httpRequestWrapper.m2001a(uri);
        m820a(httpRequestWrapper, httpRoute, httpClientContext.m1968p().m2043q());
        HttpHost httpHost2 = (HttpHost) httpRequestWrapper.getParams().getParameter("http.virtual-host");
        if (httpHost2 != null && httpHost2.m2112e() == -1) {
            int e2 = httpRoute.mo1830e().m2112e();
            if (e2 != -1) {
                httpHost2 = new HttpHost(httpHost2.m2113d(), e2, httpHost2.m2111f());
            }
            if (this.f43938a.mo2133c()) {
                this.f43938a.mo2143a("Using virtual host" + httpHost2);
            }
        }
        if (httpHost2 != null) {
            httpHost = httpHost2;
        } else if (!(uri == null || !uri.isAbsolute() || uri.getHost() == null)) {
            httpHost = new HttpHost(uri.getHost(), uri.getPort(), uri.getScheme());
        }
        if (httpHost == null) {
            httpHost = httpRequestWrapper.m1996l();
        }
        if (httpHost == null) {
            httpHost = httpRoute.mo1830e();
        }
        if (!(uri == null || (userInfo = uri.getUserInfo()) == null)) {
            CredentialsProvider l = httpClientContext.m1972l();
            if (l == null) {
                l = new BasicCredentialsProvider();
                httpClientContext.m1983a(l);
            }
            l.mo1419a(new AuthScope(httpHost), new UsernamePasswordCredentials(userInfo));
        }
        httpClientContext.mo488a("http.target_host", httpHost);
        httpClientContext.mo488a("http.route", httpRoute);
        httpClientContext.mo488a("http.request", httpRequestWrapper);
        this.f43940c.process(httpRequestWrapper, httpClientContext);
        CloseableHttpResponse a = this.f43939b.mo806a(httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware);
        try {
            httpClientContext.mo488a("http.response", a);
            this.f43940c.mo490a(a, httpClientContext);
            return a;
        } catch (IOException e3) {
            a.close();
            throw e3;
        } catch (RuntimeException e4) {
            a.close();
            throw e4;
        } catch (HttpException e5) {
            a.close();
            throw e5;
        }
    }
}
