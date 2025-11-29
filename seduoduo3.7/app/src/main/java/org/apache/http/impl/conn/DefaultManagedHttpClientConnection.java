package org.apache.http.impl.conn;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.config.MessageConstraints;
import org.apache.http.conn.ManagedHttpClientConnection;
import org.apache.http.entity.ContentLengthStrategy;
import org.apache.http.impl.DefaultBHttpClientConnection;
import org.apache.http.p396io.HttpMessageParserFactory;
import org.apache.http.p396io.HttpMessageWriterFactory;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public class DefaultManagedHttpClientConnection extends DefaultBHttpClientConnection implements ManagedHttpClientConnection, HttpContext {

    /* renamed from: j */
    public final String f43686j;

    /* renamed from: k */
    public final Map<String, Object> f43687k = new ConcurrentHashMap();

    /* renamed from: l */
    public volatile boolean f43688l;

    public DefaultManagedHttpClientConnection(String str, int i, int i2, CharsetDecoder charsetDecoder, CharsetEncoder charsetEncoder, MessageConstraints messageConstraints, ContentLengthStrategy contentLengthStrategy, ContentLengthStrategy contentLengthStrategy2, HttpMessageWriterFactory<HttpRequest> httpMessageWriterFactory, HttpMessageParserFactory<HttpResponse> httpMessageParserFactory) {
        super(i, i2, charsetDecoder, charsetEncoder, messageConstraints, contentLengthStrategy, contentLengthStrategy2, httpMessageWriterFactory, httpMessageParserFactory);
        this.f43686j = str;
    }

    @Override // org.apache.http.impl.BHttpConnectionBase, org.apache.http.conn.ManagedHttpClientConnection
    /* renamed from: C */
    public Socket mo1041C() {
        return super.mo1041C();
    }

    @Override // org.apache.http.conn.ManagedHttpClientConnection
    /* renamed from: D */
    public SSLSession mo1040D() {
        Socket C = super.mo1041C();
        if (C instanceof SSLSocket) {
            return ((SSLSocket) C).getSession();
        }
        return null;
    }

    @Override // org.apache.http.protocol.HttpContext
    /* renamed from: a */
    public void mo488a(String str, Object obj) {
        this.f43687k.put(str, obj);
    }

    /* renamed from: g */
    public String m1053g() {
        return this.f43686j;
    }

    @Override // org.apache.http.protocol.HttpContext
    public Object getAttribute(String str) {
        return this.f43687k.get(str);
    }

    @Override // org.apache.http.impl.BHttpConnectionBase, org.apache.http.HttpConnection
    public void shutdown() throws IOException {
        this.f43688l = true;
        super.shutdown();
    }

    @Override // org.apache.http.impl.DefaultBHttpClientConnection, org.apache.http.impl.BHttpConnectionBase
    /* renamed from: a */
    public void mo1054a(Socket socket) throws IOException {
        if (!this.f43688l) {
            super.mo1054a(socket);
        } else {
            socket.close();
            throw new InterruptedIOException("Connection already shutdown");
        }
    }
}
