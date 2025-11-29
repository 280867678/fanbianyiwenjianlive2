package org.apache.http.impl.client;

import java.net.URI;
import java.net.URISyntaxException;
import org.apache.http.HttpRequest;
import org.apache.http.ProtocolException;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.message.AbstractHttpMessage;
import org.apache.http.message.BasicRequestLine;
import org.apache.http.params.HttpProtocolParams;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public class RequestWrapper extends AbstractHttpMessage implements HttpUriRequest {

    /* renamed from: c */
    public final HttpRequest f43396c;

    /* renamed from: d */
    public URI f43397d;

    /* renamed from: e */
    public String f43398e;

    /* renamed from: f */
    public ProtocolVersion f43399f;

    /* renamed from: g */
    public int f43400g;

    public RequestWrapper(HttpRequest httpRequest) throws ProtocolException {
        Args.m475a(httpRequest, "HTTP request");
        this.f43396c = httpRequest;
        mo737a(httpRequest.getParams());
        mo736a(httpRequest.mo728e());
        if (httpRequest instanceof HttpUriRequest) {
            HttpUriRequest httpUriRequest = (HttpUriRequest) httpRequest;
            this.f43397d = httpUriRequest.mo1433j();
            this.f43398e = httpUriRequest.getMethod();
            this.f43399f = null;
        } else {
            RequestLine h = httpRequest.mo702h();
            try {
                this.f43397d = new URI(h.getUri());
                this.f43398e = h.getMethod();
                this.f43399f = httpRequest.mo697c();
            } catch (URISyntaxException e) {
                throw new ProtocolException("Invalid request URI: " + h.getUri(), e);
            }
        }
        this.f43400g = 0;
    }

    /* renamed from: a */
    public void m1435a(URI uri) {
        this.f43397d = uri;
    }

    @Override // org.apache.http.client.methods.HttpUriRequest
    public void abort() throws UnsupportedOperationException {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: c */
    public ProtocolVersion mo697c() {
        if (this.f43399f == null) {
            this.f43399f = HttpProtocolParams.m606b(getParams());
        }
        return this.f43399f;
    }

    @Override // org.apache.http.client.methods.HttpUriRequest, org.apache.http.client.methods.HttpExecutionAware
    /* renamed from: g */
    public boolean mo1434g() {
        return false;
    }

    @Override // org.apache.http.client.methods.HttpUriRequest
    public String getMethod() {
        return this.f43398e;
    }

    @Override // org.apache.http.HttpRequest
    /* renamed from: h */
    public RequestLine mo702h() {
        ProtocolVersion c = mo697c();
        URI uri = this.f43397d;
        String aSCIIString = uri != null ? uri.toASCIIString() : null;
        if (aSCIIString == null || aSCIIString.isEmpty()) {
            aSCIIString = "/";
        }
        return new BasicRequestLine(getMethod(), aSCIIString, c);
    }

    @Override // org.apache.http.client.methods.HttpUriRequest
    /* renamed from: j */
    public URI mo1433j() {
        return this.f43397d;
    }

    /* renamed from: k */
    public int m1432k() {
        return this.f43400g;
    }

    /* renamed from: l */
    public HttpRequest m1431l() {
        return this.f43396c;
    }

    /* renamed from: m */
    public void m1430m() {
        this.f43400g++;
    }

    /* renamed from: n */
    public boolean mo1429n() {
        return true;
    }

    /* renamed from: o */
    public void m1428o() {
        this.f44062a.m660c();
        mo736a(this.f43396c.mo728e());
    }
}
