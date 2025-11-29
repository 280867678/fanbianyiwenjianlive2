package org.apache.http.impl;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import org.apache.http.HttpClientConnection;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.config.MessageConstraints;
import org.apache.http.entity.ContentLengthStrategy;
import org.apache.http.impl.p395io.DefaultHttpRequestWriterFactory;
import org.apache.http.impl.p395io.DefaultHttpResponseParserFactory;
import org.apache.http.p396io.HttpMessageParser;
import org.apache.http.p396io.HttpMessageParserFactory;
import org.apache.http.p396io.HttpMessageWriter;
import org.apache.http.p396io.HttpMessageWriterFactory;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class DefaultBHttpClientConnection extends BHttpConnectionBase implements HttpClientConnection {

    /* renamed from: h */
    public final HttpMessageParser<HttpResponse> f43042h;

    /* renamed from: i */
    public final HttpMessageWriter<HttpRequest> f43043i;

    public DefaultBHttpClientConnection(int i, int i2, CharsetDecoder charsetDecoder, CharsetEncoder charsetEncoder, MessageConstraints messageConstraints, ContentLengthStrategy contentLengthStrategy, ContentLengthStrategy contentLengthStrategy2, HttpMessageWriterFactory<HttpRequest> httpMessageWriterFactory, HttpMessageParserFactory<HttpResponse> httpMessageParserFactory) {
        super(i, i2, charsetDecoder, charsetEncoder, messageConstraints, contentLengthStrategy, contentLengthStrategy2);
        this.f43043i = (httpMessageWriterFactory == null ? DefaultHttpRequestWriterFactory.f44016a : httpMessageWriterFactory).mo747a(m1684d());
        this.f43042h = (httpMessageParserFactory == null ? DefaultHttpResponseParserFactory.f44020a : httpMessageParserFactory).mo749a(m1685c(), messageConstraints);
    }

    @Override // org.apache.http.HttpClientConnection
    /* renamed from: E */
    public HttpResponse mo1039E() throws HttpException, IOException {
        m1688b();
        HttpResponse a = this.f43042h.mo750a();
        mo1043d(a);
        if (a.mo696f().mo679d() >= 200) {
            m1682f();
        }
        return a;
    }

    @Override // org.apache.http.impl.BHttpConnectionBase
    /* renamed from: a */
    public void mo1054a(Socket socket) throws IOException {
        super.mo1054a(socket);
    }

    /* renamed from: a */
    public void mo1046a(HttpRequest httpRequest) {
    }

    @Override // org.apache.http.HttpClientConnection
    /* renamed from: c */
    public boolean mo1029c(int i) throws IOException {
        m1688b();
        try {
            return m1692a(i);
        } catch (SocketTimeoutException unused) {
            return false;
        }
    }

    /* renamed from: d */
    public void mo1043d(HttpResponse httpResponse) {
    }

    @Override // org.apache.http.HttpClientConnection
    public void flush() throws IOException {
        m1688b();
        m1693a();
    }

    @Override // org.apache.http.HttpClientConnection
    public void sendRequestEntity(HttpEntityEnclosingRequest httpEntityEnclosingRequest) throws HttpException, IOException {
        Args.m475a(httpEntityEnclosingRequest, "HTTP request");
        m1688b();
        HttpEntity a = httpEntityEnclosingRequest.mo705a();
        if (a != null) {
            OutputStream b = m1686b(httpEntityEnclosingRequest);
            a.writeTo(b);
            b.close();
        }
    }

    @Override // org.apache.http.HttpClientConnection
    public void sendRequestHeader(HttpRequest httpRequest) throws HttpException, IOException {
        Args.m475a(httpRequest, "HTTP request");
        m1688b();
        this.f43043i.mo748a(httpRequest);
        mo1046a(httpRequest);
        m1683e();
    }

    @Override // org.apache.http.HttpClientConnection
    /* renamed from: a */
    public void mo1034a(HttpResponse httpResponse) throws HttpException, IOException {
        Args.m475a(httpResponse, "HTTP response");
        m1688b();
        httpResponse.mo699a(m1689a((HttpMessage) httpResponse));
    }
}
