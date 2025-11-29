package org.apache.http.client.fluent;

import java.net.URI;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolVersion;
import org.apache.http.RequestLine;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.Configurable;
import org.apache.http.client.methods.HttpExecutionAware;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.concurrent.Cancellable;
import org.apache.http.message.AbstractHttpMessage;
import org.apache.http.message.BasicRequestLine;

/* loaded from: classes3.dex */
public class InternalHttpRequest extends AbstractHttpMessage implements HttpUriRequest, HttpExecutionAware, Configurable {

    /* renamed from: c */
    public final String f42692c;

    /* renamed from: d */
    public ProtocolVersion f42693d;

    /* renamed from: e */
    public URI f42694e;

    /* renamed from: f */
    public RequestConfig f42695f;

    /* renamed from: g */
    public final AtomicBoolean f42696g;

    /* renamed from: h */
    public final AtomicReference<Cancellable> f42697h;

    @Override // org.apache.http.client.methods.Configurable
    /* renamed from: S */
    public RequestConfig mo1445S() {
        return this.f42695f;
    }

    @Override // org.apache.http.client.methods.HttpExecutionAware
    /* renamed from: a */
    public void mo2005a(Cancellable cancellable) {
        if (!this.f42696g.get()) {
            this.f42697h.set(cancellable);
        }
    }

    @Override // org.apache.http.client.methods.HttpUriRequest
    public void abort() throws UnsupportedOperationException {
        Cancellable andSet;
        if (this.f42696g.compareAndSet(false, true) && (andSet = this.f42697h.getAndSet(null)) != null) {
            andSet.cancel();
        }
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: c */
    public ProtocolVersion mo697c() {
        ProtocolVersion protocolVersion = this.f42693d;
        return protocolVersion != null ? protocolVersion : HttpVersion.f42566f;
    }

    @Override // org.apache.http.client.methods.HttpUriRequest, org.apache.http.client.methods.HttpExecutionAware
    /* renamed from: g */
    public boolean mo1434g() {
        return this.f42696g.get();
    }

    @Override // org.apache.http.client.methods.HttpUriRequest
    public String getMethod() {
        return this.f42692c;
    }

    @Override // org.apache.http.HttpRequest
    /* renamed from: h */
    public RequestLine mo702h() {
        ProtocolVersion c = mo697c();
        URI j = mo1433j();
        String aSCIIString = j != null ? j.toASCIIString() : null;
        if (aSCIIString == null || aSCIIString.isEmpty()) {
            aSCIIString = "/";
        }
        return new BasicRequestLine(getMethod(), aSCIIString, c);
    }

    @Override // org.apache.http.client.methods.HttpUriRequest
    /* renamed from: j */
    public URI mo1433j() {
        return this.f42694e;
    }

    public String toString() {
        return getMethod() + " " + mo1433j() + " " + mo697c();
    }

    /* renamed from: a */
    public void m2012a(RequestConfig requestConfig) {
        this.f42695f = requestConfig;
    }
}
