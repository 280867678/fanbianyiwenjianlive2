package org.apache.http.impl;

import java.io.IOException;
import java.net.Socket;
import org.apache.http.HttpConnectionFactory;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.config.ConnectionConfig;
import org.apache.http.entity.ContentLengthStrategy;
import org.apache.http.p396io.HttpMessageParserFactory;
import org.apache.http.p396io.HttpMessageWriterFactory;

/* loaded from: classes3.dex */
public class DefaultBHttpClientConnectionFactory implements HttpConnectionFactory<DefaultBHttpClientConnection> {

    /* renamed from: a */
    public static final DefaultBHttpClientConnectionFactory f43044a = new DefaultBHttpClientConnectionFactory();

    /* renamed from: b */
    public final ConnectionConfig f43045b;

    /* renamed from: c */
    public final ContentLengthStrategy f43046c;

    /* renamed from: d */
    public final ContentLengthStrategy f43047d;

    /* renamed from: e */
    public final HttpMessageWriterFactory<HttpRequest> f43048e;

    /* renamed from: f */
    public final HttpMessageParserFactory<HttpResponse> f43049f;

    public DefaultBHttpClientConnectionFactory(ConnectionConfig connectionConfig, ContentLengthStrategy contentLengthStrategy, ContentLengthStrategy contentLengthStrategy2, HttpMessageWriterFactory<HttpRequest> httpMessageWriterFactory, HttpMessageParserFactory<HttpResponse> httpMessageParserFactory) {
        this.f43045b = connectionConfig == null ? ConnectionConfig.f42787a : connectionConfig;
        this.f43046c = contentLengthStrategy;
        this.f43047d = contentLengthStrategy2;
        this.f43048e = httpMessageWriterFactory;
        this.f43049f = httpMessageParserFactory;
    }

    @Override // org.apache.http.HttpConnectionFactory
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public DefaultBHttpClientConnection mo1673a(Socket socket) throws IOException {
        DefaultBHttpClientConnection defaultBHttpClientConnection = new DefaultBHttpClientConnection(this.f43045b.m1888a(), this.f43045b.m1886d(), ConnSupport.m1681a(this.f43045b), ConnSupport.m1680b(this.f43045b), this.f43045b.m1884f(), this.f43046c, this.f43047d, this.f43048e, this.f43049f);
        defaultBHttpClientConnection.mo1054a(socket);
        return defaultBHttpClientConnection;
    }

    public DefaultBHttpClientConnectionFactory(ConnectionConfig connectionConfig) {
        this(connectionConfig, null, null, null, null);
    }

    public DefaultBHttpClientConnectionFactory() {
        this(null, null, null, null, null);
    }
}
