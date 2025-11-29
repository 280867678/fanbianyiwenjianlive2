package org.apache.http.impl;

import java.io.IOException;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.HttpServerConnection;
import org.apache.http.impl.entity.DisallowIdentityContentLengthStrategy;
import org.apache.http.impl.entity.EntityDeserializer;
import org.apache.http.impl.entity.EntitySerializer;
import org.apache.http.impl.entity.LaxContentLengthStrategy;
import org.apache.http.impl.entity.StrictContentLengthStrategy;
import org.apache.http.p396io.EofSensor;
import org.apache.http.p396io.HttpMessageParser;
import org.apache.http.p396io.HttpMessageWriter;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.p396io.SessionOutputBuffer;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public abstract class AbstractHttpServerConnection implements HttpServerConnection {

    /* renamed from: c */
    public SessionInputBuffer f43029c = null;

    /* renamed from: d */
    public SessionOutputBuffer f43030d = null;

    /* renamed from: e */
    public EofSensor f43031e = null;

    /* renamed from: f */
    public HttpMessageParser<HttpRequest> f43032f = null;

    /* renamed from: g */
    public HttpMessageWriter<HttpResponse> f43033g = null;

    /* renamed from: h */
    public HttpConnectionMetricsImpl f43034h = null;

    /* renamed from: a */
    public final EntitySerializer f43027a = m1695c();

    /* renamed from: b */
    public final EntityDeserializer f43028b = m1696b();

    @Override // org.apache.http.HttpServerConnection
    /* renamed from: H */
    public HttpRequest mo1679H() throws HttpException, IOException {
        mo1658a();
        HttpRequest a = this.f43032f.mo750a();
        this.f43034h.m1664a();
        return a;
    }

    /* renamed from: a */
    public abstract void mo1658a() throws IllegalStateException;

    @Override // org.apache.http.HttpServerConnection
    /* renamed from: a */
    public void mo1678a(HttpEntityEnclosingRequest httpEntityEnclosingRequest) throws HttpException, IOException {
        Args.m475a(httpEntityEnclosingRequest, "HTTP request");
        mo1658a();
        httpEntityEnclosingRequest.mo704a(this.f43028b.m839a(this.f43029c, httpEntityEnclosingRequest));
    }

    /* renamed from: b */
    public EntityDeserializer m1696b() {
        return new EntityDeserializer(new DisallowIdentityContentLengthStrategy(new LaxContentLengthStrategy(0)));
    }

    /* renamed from: c */
    public EntitySerializer m1695c() {
        return new EntitySerializer(new StrictContentLengthStrategy());
    }

    /* renamed from: d */
    public void m1694d() throws IOException {
        this.f43030d.flush();
    }

    @Override // org.apache.http.HttpServerConnection
    public void flush() throws IOException {
        mo1658a();
        m1694d();
    }

    @Override // org.apache.http.HttpServerConnection
    /* renamed from: b */
    public void mo1676b(HttpResponse httpResponse) throws HttpException, IOException {
        if (httpResponse.mo701a() != null) {
            this.f43027a.m836a(this.f43030d, httpResponse, httpResponse.mo701a());
        }
    }

    @Override // org.apache.http.HttpServerConnection
    /* renamed from: c */
    public void mo1675c(HttpResponse httpResponse) throws HttpException, IOException {
        Args.m475a(httpResponse, "HTTP response");
        mo1658a();
        this.f43033g.mo748a(httpResponse);
        if (httpResponse.mo696f().mo679d() >= 200) {
            this.f43034h.m1663b();
        }
    }
}
