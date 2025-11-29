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
public class DefaultBHttpServerConnectionFactory implements HttpConnectionFactory<DefaultBHttpServerConnection> {

    /* renamed from: a */
    public static final DefaultBHttpServerConnectionFactory f43052a = new DefaultBHttpServerConnectionFactory();

    /* renamed from: b */
    public final ConnectionConfig f43053b;

    /* renamed from: c */
    public final ContentLengthStrategy f43054c;

    /* renamed from: d */
    public final ContentLengthStrategy f43055d;

    /* renamed from: e */
    public final HttpMessageParserFactory<HttpRequest> f43056e;

    /* renamed from: f */
    public final HttpMessageWriterFactory<HttpResponse> f43057f;

    public DefaultBHttpServerConnectionFactory(ConnectionConfig connectionConfig, ContentLengthStrategy contentLengthStrategy, ContentLengthStrategy contentLengthStrategy2, HttpMessageParserFactory<HttpRequest> httpMessageParserFactory, HttpMessageWriterFactory<HttpResponse> httpMessageWriterFactory) {
        this.f43053b = connectionConfig == null ? ConnectionConfig.f42787a : connectionConfig;
        this.f43054c = contentLengthStrategy;
        this.f43055d = contentLengthStrategy2;
        this.f43056e = httpMessageParserFactory;
        this.f43057f = httpMessageWriterFactory;
    }

    @Override // org.apache.http.HttpConnectionFactory
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public DefaultBHttpServerConnection mo1673a(Socket socket) throws IOException {
        DefaultBHttpServerConnection defaultBHttpServerConnection = new DefaultBHttpServerConnection(this.f43053b.m1888a(), this.f43053b.m1886d(), ConnSupport.m1681a(this.f43053b), ConnSupport.m1680b(this.f43053b), this.f43053b.m1884f(), this.f43054c, this.f43055d, this.f43056e, this.f43057f);
        defaultBHttpServerConnection.mo1054a(socket);
        return defaultBHttpServerConnection;
    }

    public DefaultBHttpServerConnectionFactory() {
        this(null, null, null, null, null);
    }
}
