package org.apache.http.client.methods;

import java.net.URI;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.message.BasicRequestLine;
import org.apache.http.params.HttpProtocolParams;

/* loaded from: classes3.dex */
public abstract class HttpRequestBase extends AbstractExecutionAwareRequest implements HttpUriRequest, Configurable {

    /* renamed from: d */
    public ProtocolVersion f42713d;

    /* renamed from: e */
    public URI f42714e;

    /* renamed from: f */
    public RequestConfig f42715f;

    @Override // org.apache.http.client.methods.Configurable
    /* renamed from: S */
    public RequestConfig mo1445S() {
        return this.f42715f;
    }

    /* renamed from: a */
    public void m2003a(ProtocolVersion protocolVersion) {
        this.f42713d = protocolVersion;
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: c */
    public ProtocolVersion mo697c() {
        ProtocolVersion protocolVersion = this.f42713d;
        return protocolVersion != null ? protocolVersion : HttpProtocolParams.m606b(getParams());
    }

    public abstract String getMethod();

    @Override // org.apache.http.HttpRequest
    /* renamed from: h */
    public RequestLine mo702h() {
        String method = getMethod();
        ProtocolVersion c = mo697c();
        URI j = mo1433j();
        String aSCIIString = j != null ? j.toASCIIString() : null;
        if (aSCIIString == null || aSCIIString.isEmpty()) {
            aSCIIString = "/";
        }
        return new BasicRequestLine(method, aSCIIString, c);
    }

    @Override // org.apache.http.client.methods.HttpUriRequest
    /* renamed from: j */
    public URI mo1433j() {
        return this.f42714e;
    }

    public String toString() {
        return getMethod() + " " + mo1433j() + " " + mo697c();
    }

    /* renamed from: a */
    public void m2002a(RequestConfig requestConfig) {
        this.f42715f = requestConfig;
    }

    /* renamed from: a */
    public void m2004a(URI uri) {
        this.f42714e = uri;
    }
}
