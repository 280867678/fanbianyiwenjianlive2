package org.apache.http.client.methods;

import java.net.URI;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.message.AbstractHttpMessage;
import org.apache.http.message.BasicRequestLine;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class HttpRequestWrapper extends AbstractHttpMessage implements HttpUriRequest {

    /* renamed from: c */
    public final HttpRequest f42716c;

    /* renamed from: d */
    public final HttpHost f42717d;

    /* renamed from: e */
    public final String f42718e;

    /* renamed from: f */
    public RequestLine f42719f;

    /* renamed from: g */
    public ProtocolVersion f42720g;

    /* renamed from: h */
    public URI f42721h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class HttpEntityEnclosingRequestWrapper extends HttpRequestWrapper implements HttpEntityEnclosingRequest {

        /* renamed from: i */
        public HttpEntity f42722i;

        public HttpEntityEnclosingRequestWrapper(HttpEntityEnclosingRequest httpEntityEnclosingRequest, HttpHost httpHost) {
            super(httpEntityEnclosingRequest, httpHost);
            this.f42722i = httpEntityEnclosingRequest.mo705a();
        }

        @Override // org.apache.http.HttpEntityEnclosingRequest
        /* renamed from: a */
        public HttpEntity mo705a() {
            return this.f42722i;
        }

        @Override // org.apache.http.HttpEntityEnclosingRequest
        /* renamed from: i */
        public boolean mo703i() {
            Header e = mo727e("Expect");
            return e != null && "100-continue".equalsIgnoreCase(e.getValue());
        }

        @Override // org.apache.http.HttpEntityEnclosingRequest
        /* renamed from: a */
        public void mo704a(HttpEntity httpEntity) {
            this.f42722i = httpEntity;
        }
    }

    /* renamed from: a */
    public void m1998a(ProtocolVersion protocolVersion) {
        this.f42720g = protocolVersion;
        this.f42719f = null;
    }

    @Override // org.apache.http.client.methods.HttpUriRequest
    public void abort() throws UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: c */
    public ProtocolVersion mo697c() {
        ProtocolVersion protocolVersion = this.f42720g;
        return protocolVersion != null ? protocolVersion : this.f42716c.mo697c();
    }

    @Override // org.apache.http.client.methods.HttpUriRequest, org.apache.http.client.methods.HttpExecutionAware
    /* renamed from: g */
    public boolean mo1434g() {
        return false;
    }

    @Override // org.apache.http.client.methods.HttpUriRequest
    public String getMethod() {
        return this.f42718e;
    }

    @Override // org.apache.http.message.AbstractHttpMessage, org.apache.http.HttpMessage
    @Deprecated
    public HttpParams getParams() {
        if (this.f44063b == null) {
            this.f44063b = this.f42716c.getParams().mo611c();
        }
        return this.f44063b;
    }

    @Override // org.apache.http.HttpRequest
    /* renamed from: h */
    public RequestLine mo702h() {
        String str;
        if (this.f42719f == null) {
            URI uri = this.f42721h;
            if (uri != null) {
                str = uri.toASCIIString();
            } else {
                str = this.f42716c.mo702h().getUri();
            }
            if (str == null || str.isEmpty()) {
                str = "/";
            }
            this.f42719f = new BasicRequestLine(this.f42718e, str, mo697c());
        }
        return this.f42719f;
    }

    @Override // org.apache.http.client.methods.HttpUriRequest
    /* renamed from: j */
    public URI mo1433j() {
        return this.f42721h;
    }

    /* renamed from: k */
    public HttpRequest m1997k() {
        return this.f42716c;
    }

    /* renamed from: l */
    public HttpHost m1996l() {
        return this.f42717d;
    }

    public String toString() {
        return mo702h() + " " + this.f44062a;
    }

    public HttpRequestWrapper(HttpRequest httpRequest, HttpHost httpHost) {
        Args.m475a(httpRequest, "HTTP request");
        this.f42716c = httpRequest;
        this.f42717d = httpHost;
        this.f42720g = this.f42716c.mo702h().mo681c();
        this.f42718e = this.f42716c.mo702h().getMethod();
        if (httpRequest instanceof HttpUriRequest) {
            this.f42721h = ((HttpUriRequest) httpRequest).mo1433j();
        } else {
            this.f42721h = null;
        }
        mo736a(httpRequest.mo728e());
    }

    /* renamed from: a */
    public void m2001a(URI uri) {
        this.f42721h = uri;
        this.f42719f = null;
    }

    /* renamed from: a */
    public static HttpRequestWrapper m2000a(HttpRequest httpRequest) {
        return m1999a(httpRequest, (HttpHost) null);
    }

    /* renamed from: a */
    public static HttpRequestWrapper m1999a(HttpRequest httpRequest, HttpHost httpHost) {
        Args.m475a(httpRequest, "HTTP request");
        return httpRequest instanceof HttpEntityEnclosingRequest ? new HttpEntityEnclosingRequestWrapper((HttpEntityEnclosingRequest) httpRequest, httpHost) : new HttpRequestWrapper(httpRequest, httpHost);
    }
}
