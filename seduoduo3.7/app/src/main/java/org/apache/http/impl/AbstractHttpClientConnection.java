package org.apache.http.impl;

import java.io.IOException;
import java.net.SocketTimeoutException;
import org.apache.http.HttpClientConnection;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseFactory;
import org.apache.http.impl.entity.EntityDeserializer;
import org.apache.http.impl.entity.EntitySerializer;
import org.apache.http.impl.entity.LaxContentLengthStrategy;
import org.apache.http.impl.entity.StrictContentLengthStrategy;
import org.apache.http.impl.p395io.DefaultHttpResponseParser;
import org.apache.http.impl.p395io.HttpRequestWriter;
import org.apache.http.message.LineParser;
import org.apache.http.p396io.EofSensor;
import org.apache.http.p396io.HttpMessageParser;
import org.apache.http.p396io.HttpMessageWriter;
import org.apache.http.p396io.HttpTransportMetrics;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.p396io.SessionOutputBuffer;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public abstract class AbstractHttpClientConnection implements HttpClientConnection {

    /* renamed from: c */
    public SessionInputBuffer f43021c = null;

    /* renamed from: d */
    public SessionOutputBuffer f43022d = null;

    /* renamed from: e */
    public EofSensor f43023e = null;

    /* renamed from: f */
    public HttpMessageParser<HttpResponse> f43024f = null;

    /* renamed from: g */
    public HttpMessageWriter<HttpRequest> f43025g = null;

    /* renamed from: h */
    public HttpConnectionMetricsImpl f43026h = null;

    /* renamed from: a */
    public final EntitySerializer f43019a = m1700c();

    /* renamed from: b */
    public final EntityDeserializer f43020b = m1701b();

    @Override // org.apache.http.HttpClientConnection
    /* renamed from: E */
    public HttpResponse mo1039E() throws HttpException, IOException {
        mo1662a();
        HttpResponse a = this.f43024f.mo750a();
        if (a.mo696f().mo679d() >= 200) {
            this.f43026h.m1663b();
        }
        return a;
    }

    /* renamed from: a */
    public HttpMessageParser<HttpResponse> mo1067a(SessionInputBuffer sessionInputBuffer, HttpResponseFactory httpResponseFactory, HttpParams httpParams) {
        return new DefaultHttpResponseParser(sessionInputBuffer, (LineParser) null, httpResponseFactory, httpParams);
    }

    /* renamed from: a */
    public abstract void mo1662a() throws IllegalStateException;

    /* renamed from: b */
    public EntityDeserializer m1701b() {
        return new EntityDeserializer(new LaxContentLengthStrategy());
    }

    /* renamed from: c */
    public EntitySerializer m1700c() {
        return new EntitySerializer(new StrictContentLengthStrategy());
    }

    /* renamed from: d */
    public HttpResponseFactory m1699d() {
        return DefaultHttpResponseFactory.f43064a;
    }

    /* renamed from: e */
    public void m1698e() throws IOException {
        this.f43022d.flush();
    }

    /* renamed from: f */
    public boolean m1697f() {
        EofSensor eofSensor = this.f43023e;
        return eofSensor != null && eofSensor.mo751b();
    }

    @Override // org.apache.http.HttpClientConnection
    public void flush() throws IOException {
        mo1662a();
        m1698e();
    }

    @Override // org.apache.http.HttpConnection
    public boolean isStale() {
        if (!isOpen() || m1697f()) {
            return true;
        }
        try {
            this.f43021c.mo745a(1);
            return m1697f();
        } catch (SocketTimeoutException unused) {
            return false;
        } catch (IOException unused2) {
            return true;
        }
    }

    @Override // org.apache.http.HttpClientConnection
    public void sendRequestEntity(HttpEntityEnclosingRequest httpEntityEnclosingRequest) throws HttpException, IOException {
        Args.m475a(httpEntityEnclosingRequest, "HTTP request");
        mo1662a();
        if (httpEntityEnclosingRequest.mo705a() != null) {
            this.f43019a.m836a(this.f43022d, httpEntityEnclosingRequest, httpEntityEnclosingRequest.mo705a());
        }
    }

    @Override // org.apache.http.HttpClientConnection
    public void sendRequestHeader(HttpRequest httpRequest) throws HttpException, IOException {
        Args.m475a(httpRequest, "HTTP request");
        mo1662a();
        this.f43025g.mo748a(httpRequest);
        this.f43026h.m1664a();
    }

    /* renamed from: a */
    public HttpMessageWriter<HttpRequest> m1702a(SessionOutputBuffer sessionOutputBuffer, HttpParams httpParams) {
        return new HttpRequestWriter(sessionOutputBuffer, null, httpParams);
    }

    @Override // org.apache.http.HttpClientConnection
    /* renamed from: c */
    public boolean mo1029c(int i) throws IOException {
        mo1662a();
        try {
            return this.f43021c.mo745a(i);
        } catch (SocketTimeoutException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public HttpConnectionMetricsImpl m1704a(HttpTransportMetrics httpTransportMetrics, HttpTransportMetrics httpTransportMetrics2) {
        return new HttpConnectionMetricsImpl(httpTransportMetrics, httpTransportMetrics2);
    }

    /* renamed from: a */
    public void m1703a(SessionInputBuffer sessionInputBuffer, SessionOutputBuffer sessionOutputBuffer, HttpParams httpParams) {
        Args.m475a(sessionInputBuffer, "Input session buffer");
        this.f43021c = sessionInputBuffer;
        Args.m475a(sessionOutputBuffer, "Output session buffer");
        this.f43022d = sessionOutputBuffer;
        if (sessionInputBuffer instanceof EofSensor) {
            this.f43023e = (EofSensor) sessionInputBuffer;
        }
        this.f43024f = mo1067a(sessionInputBuffer, m1699d(), httpParams);
        this.f43025g = m1702a(sessionOutputBuffer, httpParams);
        this.f43026h = m1704a(sessionInputBuffer.mo746a(), sessionOutputBuffer.mo743a());
    }

    @Override // org.apache.http.HttpClientConnection
    /* renamed from: a */
    public void mo1034a(HttpResponse httpResponse) throws HttpException, IOException {
        Args.m475a(httpResponse, "HTTP response");
        mo1662a();
        httpResponse.mo699a(this.f43020b.m839a(this.f43021c, httpResponse));
    }
}
