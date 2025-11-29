package org.apache.http.impl.conn;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.config.ConnectionConfig;
import org.apache.http.conn.HttpConnectionFactory;
import org.apache.http.conn.ManagedHttpClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.entity.ContentLengthStrategy;
import org.apache.http.impl.entity.LaxContentLengthStrategy;
import org.apache.http.impl.entity.StrictContentLengthStrategy;
import org.apache.http.impl.p395io.DefaultHttpRequestWriterFactory;
import org.apache.http.p396io.HttpMessageParserFactory;
import org.apache.http.p396io.HttpMessageWriterFactory;

/* loaded from: classes3.dex */
public class ManagedHttpClientConnectionFactory implements HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> {

    /* renamed from: a */
    public static final AtomicLong f43726a = new AtomicLong();

    /* renamed from: b */
    public static final ManagedHttpClientConnectionFactory f43727b = new ManagedHttpClientConnectionFactory();

    /* renamed from: c */
    public final Log f43728c;

    /* renamed from: d */
    public final Log f43729d;

    /* renamed from: e */
    public final Log f43730e;

    /* renamed from: f */
    public final HttpMessageWriterFactory<HttpRequest> f43731f;

    /* renamed from: g */
    public final HttpMessageParserFactory<HttpResponse> f43732g;

    /* renamed from: h */
    public final ContentLengthStrategy f43733h;

    /* renamed from: i */
    public final ContentLengthStrategy f43734i;

    public ManagedHttpClientConnectionFactory(HttpMessageWriterFactory<HttpRequest> httpMessageWriterFactory, HttpMessageParserFactory<HttpResponse> httpMessageParserFactory, ContentLengthStrategy contentLengthStrategy, ContentLengthStrategy contentLengthStrategy2) {
        this.f43728c = LogFactory.m2191c(DefaultManagedHttpClientConnection.class);
        this.f43729d = LogFactory.m2187d("org.apache.http.headers");
        this.f43730e = LogFactory.m2187d("org.apache.http.wire");
        this.f43731f = httpMessageWriterFactory == null ? DefaultHttpRequestWriterFactory.f44016a : httpMessageWriterFactory;
        this.f43732g = httpMessageParserFactory == null ? DefaultHttpResponseParserFactory.f43682a : httpMessageParserFactory;
        this.f43733h = contentLengthStrategy == null ? LaxContentLengthStrategy.f43904a : contentLengthStrategy;
        this.f43734i = contentLengthStrategy2 == null ? StrictContentLengthStrategy.f43906a : contentLengthStrategy2;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public ManagedHttpClientConnection mo1020a(HttpRoute httpRoute, ConnectionConfig connectionConfig) {
        CharsetEncoder charsetEncoder;
        ConnectionConfig connectionConfig2 = connectionConfig != null ? connectionConfig : ConnectionConfig.f42787a;
        Charset c = connectionConfig2.m1887c();
        CodingErrorAction e = connectionConfig2.m1885e() != null ? connectionConfig2.m1885e() : CodingErrorAction.REPORT;
        CodingErrorAction g = connectionConfig2.m1883g() != null ? connectionConfig2.m1883g() : CodingErrorAction.REPORT;
        CharsetDecoder charsetDecoder = null;
        if (c != null) {
            CharsetDecoder newDecoder = c.newDecoder();
            newDecoder.onMalformedInput(e);
            newDecoder.onUnmappableCharacter(g);
            CharsetEncoder newEncoder = c.newEncoder();
            newEncoder.onMalformedInput(e);
            newEncoder.onUnmappableCharacter(g);
            charsetEncoder = newEncoder;
            charsetDecoder = newDecoder;
        } else {
            charsetEncoder = null;
        }
        return new LoggingManagedHttpClientConnection("http-outgoing-" + Long.toString(f43726a.getAndIncrement()), this.f43728c, this.f43729d, this.f43730e, connectionConfig2.m1888a(), connectionConfig2.m1886d(), charsetDecoder, charsetEncoder, connectionConfig2.m1884f(), this.f43733h, this.f43734i, this.f43731f, this.f43732g);
    }

    public ManagedHttpClientConnectionFactory(HttpMessageWriterFactory<HttpRequest> httpMessageWriterFactory, HttpMessageParserFactory<HttpResponse> httpMessageParserFactory) {
        this(httpMessageWriterFactory, httpMessageParserFactory, null, null);
    }

    public ManagedHttpClientConnectionFactory() {
        this(null, null);
    }
}
