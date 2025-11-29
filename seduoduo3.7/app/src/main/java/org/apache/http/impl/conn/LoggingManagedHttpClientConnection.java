package org.apache.http.impl.conn;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import org.apache.commons.logging.Log;
import org.apache.http.Header;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.config.MessageConstraints;
import org.apache.http.entity.ContentLengthStrategy;
import org.apache.http.p396io.HttpMessageParserFactory;
import org.apache.http.p396io.HttpMessageWriterFactory;

/* loaded from: classes3.dex */
public class LoggingManagedHttpClientConnection extends DefaultManagedHttpClientConnection {

    /* renamed from: m */
    public final Log f43709m;

    /* renamed from: n */
    public final Log f43710n;

    /* renamed from: o */
    public final Wire f43711o;

    public LoggingManagedHttpClientConnection(String str, Log log, Log log2, Log log3, int i, int i2, CharsetDecoder charsetDecoder, CharsetEncoder charsetEncoder, MessageConstraints messageConstraints, ContentLengthStrategy contentLengthStrategy, ContentLengthStrategy contentLengthStrategy2, HttpMessageWriterFactory<HttpRequest> httpMessageWriterFactory, HttpMessageParserFactory<HttpResponse> httpMessageParserFactory) {
        super(str, i, i2, charsetDecoder, charsetEncoder, messageConstraints, contentLengthStrategy, contentLengthStrategy2, httpMessageWriterFactory, httpMessageParserFactory);
        this.f43709m = log;
        this.f43710n = log2;
        this.f43711o = new Wire(log3, str);
    }

    @Override // org.apache.http.impl.DefaultBHttpClientConnection
    /* renamed from: a */
    public void mo1046a(HttpRequest httpRequest) {
        Header[] e;
        if (httpRequest != null && this.f43710n.mo2133c()) {
            this.f43710n.mo2143a(m1053g() + " >> " + httpRequest.mo702h().toString());
            for (Header header : httpRequest.mo728e()) {
                this.f43710n.mo2143a(m1053g() + " >> " + header.toString());
            }
        }
    }

    @Override // org.apache.http.impl.BHttpConnectionBase
    /* renamed from: b */
    public InputStream mo1045b(Socket socket) throws IOException {
        InputStream b = super.mo1045b(socket);
        return this.f43711o.m965a() ? new LoggingInputStream(b, this.f43711o) : b;
    }

    @Override // org.apache.http.impl.BHttpConnectionBase
    /* renamed from: c */
    public OutputStream mo1044c(Socket socket) throws IOException {
        OutputStream c = super.mo1044c(socket);
        return this.f43711o.m965a() ? new LoggingOutputStream(c, this.f43711o) : c;
    }

    @Override // org.apache.http.impl.BHttpConnectionBase, org.apache.http.HttpConnection, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (super.isOpen()) {
            if (this.f43709m.mo2133c()) {
                Log log = this.f43709m;
                log.mo2143a(m1053g() + ": Close connection");
            }
            super.close();
        }
    }

    @Override // org.apache.http.impl.DefaultBHttpClientConnection
    /* renamed from: d */
    public void mo1043d(HttpResponse httpResponse) {
        Header[] e;
        if (httpResponse != null && this.f43710n.mo2133c()) {
            this.f43710n.mo2143a(m1053g() + " << " + httpResponse.mo696f().toString());
            for (Header header : httpResponse.mo728e()) {
                this.f43710n.mo2143a(m1053g() + " << " + header.toString());
            }
        }
    }

    @Override // org.apache.http.impl.BHttpConnectionBase, org.apache.http.HttpConnection
    public void setSocketTimeout(int i) {
        if (this.f43709m.mo2133c()) {
            Log log = this.f43709m;
            log.mo2143a(m1053g() + ": set socket timeout to " + i);
        }
        super.setSocketTimeout(i);
    }

    @Override // org.apache.http.impl.conn.DefaultManagedHttpClientConnection, org.apache.http.impl.BHttpConnectionBase, org.apache.http.HttpConnection
    public void shutdown() throws IOException {
        if (this.f43709m.mo2133c()) {
            Log log = this.f43709m;
            log.mo2143a(m1053g() + ": Shutdown connection");
        }
        super.shutdown();
    }
}
