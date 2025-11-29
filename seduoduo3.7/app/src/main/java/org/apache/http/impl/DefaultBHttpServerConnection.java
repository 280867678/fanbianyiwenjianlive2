package org.apache.http.impl;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.HttpServerConnection;
import org.apache.http.config.MessageConstraints;
import org.apache.http.entity.ContentLengthStrategy;
import org.apache.http.impl.entity.DisallowIdentityContentLengthStrategy;
import org.apache.http.impl.p395io.DefaultHttpRequestParserFactory;
import org.apache.http.impl.p395io.DefaultHttpResponseWriterFactory;
import org.apache.http.p396io.HttpMessageParser;
import org.apache.http.p396io.HttpMessageParserFactory;
import org.apache.http.p396io.HttpMessageWriter;
import org.apache.http.p396io.HttpMessageWriterFactory;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class DefaultBHttpServerConnection extends BHttpConnectionBase implements HttpServerConnection {

    /* renamed from: h */
    public final HttpMessageParser<HttpRequest> f43050h;

    /* renamed from: i */
    public final HttpMessageWriter<HttpResponse> f43051i;

    public DefaultBHttpServerConnection(int i, int i2, CharsetDecoder charsetDecoder, CharsetEncoder charsetEncoder, MessageConstraints messageConstraints, ContentLengthStrategy contentLengthStrategy, ContentLengthStrategy contentLengthStrategy2, HttpMessageParserFactory<HttpRequest> httpMessageParserFactory, HttpMessageWriterFactory<HttpResponse> httpMessageWriterFactory) {
        super(i, i2, charsetDecoder, charsetEncoder, messageConstraints, contentLengthStrategy != null ? contentLengthStrategy : DisallowIdentityContentLengthStrategy.f43900a, contentLengthStrategy2);
        this.f43050h = (httpMessageParserFactory != null ? httpMessageParserFactory : DefaultHttpRequestParserFactory.f44013a).mo749a(m1685c(), messageConstraints);
        this.f43051i = (httpMessageWriterFactory != null ? httpMessageWriterFactory : DefaultHttpResponseWriterFactory.f44023a).mo747a(m1684d());
    }

    @Override // org.apache.http.HttpServerConnection
    /* renamed from: H */
    public HttpRequest mo1679H() throws HttpException, IOException {
        m1688b();
        HttpRequest a = this.f43050h.mo750a();
        m1677a(a);
        m1683e();
        return a;
    }

    @Override // org.apache.http.impl.BHttpConnectionBase
    /* renamed from: a */
    public void mo1054a(Socket socket) throws IOException {
        super.mo1054a(socket);
    }

    /* renamed from: a */
    public void m1677a(HttpRequest httpRequest) {
    }

    @Override // org.apache.http.HttpServerConnection
    /* renamed from: b */
    public void mo1676b(HttpResponse httpResponse) throws HttpException, IOException {
        Args.m475a(httpResponse, "HTTP response");
        m1688b();
        HttpEntity a = httpResponse.mo701a();
        if (a != null) {
            OutputStream b = m1686b((HttpMessage) httpResponse);
            a.writeTo(b);
            b.close();
        }
    }

    @Override // org.apache.http.HttpServerConnection
    /* renamed from: c */
    public void mo1675c(HttpResponse httpResponse) throws HttpException, IOException {
        Args.m475a(httpResponse, "HTTP response");
        m1688b();
        this.f43051i.mo748a(httpResponse);
        m1674d(httpResponse);
        if (httpResponse.mo696f().mo679d() >= 200) {
            m1682f();
        }
    }

    /* renamed from: d */
    public void m1674d(HttpResponse httpResponse) {
    }

    @Override // org.apache.http.HttpServerConnection
    public void flush() throws IOException {
        m1688b();
        m1693a();
    }

    @Override // org.apache.http.HttpServerConnection
    /* renamed from: a */
    public void mo1678a(HttpEntityEnclosingRequest httpEntityEnclosingRequest) throws HttpException, IOException {
        Args.m475a(httpEntityEnclosingRequest, "HTTP request");
        m1688b();
        httpEntityEnclosingRequest.mo704a(m1689a((HttpMessage) httpEntityEnclosingRequest));
    }
}
