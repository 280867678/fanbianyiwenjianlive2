package org.apache.http.impl.execchain;

import java.io.IOException;
import org.apache.http.Header;
import org.apache.http.HeaderIterator;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.ProtocolVersion;
import org.apache.http.StatusLine;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.params.HttpParams;

/* loaded from: classes3.dex */
public class HttpResponseProxy implements CloseableHttpResponse {

    /* renamed from: a */
    public final HttpResponse f43919a;

    /* renamed from: b */
    public final ConnectionHolder f43920b;

    public HttpResponseProxy(HttpResponse httpResponse, ConnectionHolder connectionHolder) {
        this.f43919a = httpResponse;
        this.f43920b = connectionHolder;
        ResponseEntityProxy.m811a(httpResponse, connectionHolder);
    }

    @Override // org.apache.http.HttpResponse
    /* renamed from: a */
    public void mo700a(int i) throws IllegalStateException {
        this.f43919a.mo700a(i);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: b */
    public void mo734b(String str, String str2) {
        this.f43919a.mo734b(str, str2);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: c */
    public ProtocolVersion mo697c() {
        return this.f43919a.mo697c();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        ConnectionHolder connectionHolder = this.f43920b;
        if (connectionHolder != null) {
            connectionHolder.close();
        }
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: d */
    public boolean mo729d(String str) {
        return this.f43919a.mo729d(str);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: e */
    public Header mo727e(String str) {
        return this.f43919a.mo727e(str);
    }

    @Override // org.apache.http.HttpResponse
    /* renamed from: f */
    public StatusLine mo696f() {
        return this.f43919a.mo696f();
    }

    @Override // org.apache.http.HttpMessage
    public HttpParams getParams() {
        return this.f43919a.getParams();
    }

    public String toString() {
        return "HttpResponseProxy{" + this.f43919a + '}';
    }

    @Override // org.apache.http.HttpResponse
    /* renamed from: a */
    public HttpEntity mo701a() {
        return this.f43919a.mo701a();
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: b */
    public HeaderIterator mo735b(String str) {
        return this.f43919a.mo735b(str);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: c */
    public void mo731c(Header header) {
        this.f43919a.mo731c(header);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: d */
    public HeaderIterator mo730d() {
        return this.f43919a.mo730d();
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: e */
    public Header[] mo728e() {
        return this.f43919a.mo728e();
    }

    @Override // org.apache.http.HttpResponse
    /* renamed from: a */
    public void mo699a(HttpEntity httpEntity) {
        this.f43919a.mo699a(httpEntity);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: c */
    public void mo732c(String str) {
        this.f43919a.mo732c(str);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: a */
    public Header[] mo740a(String str) {
        return this.f43919a.mo740a(str);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: a */
    public void mo738a(Header header) {
        this.f43919a.mo738a(header);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: a */
    public void mo739a(String str, String str2) {
        this.f43919a.mo739a(str, str2);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: a */
    public void mo736a(Header[] headerArr) {
        this.f43919a.mo736a(headerArr);
    }

    @Override // org.apache.http.HttpMessage
    /* renamed from: a */
    public void mo737a(HttpParams httpParams) {
        this.f43919a.mo737a(httpParams);
    }
}
