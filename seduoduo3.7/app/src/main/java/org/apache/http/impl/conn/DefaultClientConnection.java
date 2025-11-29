package org.apache.http.impl.conn;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseFactory;
import org.apache.http.conn.ManagedHttpClientConnection;
import org.apache.http.conn.OperatedClientConnection;
import org.apache.http.impl.SocketHttpClientConnection;
import org.apache.http.message.LineParser;
import org.apache.http.p396io.HttpMessageParser;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.p396io.SessionOutputBuffer;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public class DefaultClientConnection extends SocketHttpClientConnection implements OperatedClientConnection, ManagedHttpClientConnection, HttpContext {

    /* renamed from: n */
    public volatile Socket f43667n;

    /* renamed from: o */
    public HttpHost f43668o;

    /* renamed from: p */
    public boolean f43669p;

    /* renamed from: q */
    public volatile boolean f43670q;

    /* renamed from: k */
    public final Log f43664k = LogFactory.m2191c(DefaultClientConnection.class);

    /* renamed from: l */
    public final Log f43665l = LogFactory.m2187d("org.apache.http.headers");

    /* renamed from: m */
    public final Log f43666m = LogFactory.m2187d("org.apache.http.wire");

    /* renamed from: r */
    public final Map<String, Object> f43671r = new HashMap();

    @Override // org.apache.http.conn.OperatedClientConnection
    /* renamed from: A */
    public final boolean mo1071A() {
        return this.f43669p;
    }

    @Override // org.apache.http.conn.OperatedClientConnection, org.apache.http.conn.ManagedHttpClientConnection
    /* renamed from: C */
    public final Socket mo1041C() {
        return this.f43667n;
    }

    @Override // org.apache.http.conn.ManagedHttpClientConnection
    /* renamed from: D */
    public SSLSession mo1040D() {
        if (this.f43667n instanceof SSLSocket) {
            return ((SSLSocket) this.f43667n).getSession();
        }
        return null;
    }

    @Override // org.apache.http.impl.AbstractHttpClientConnection, org.apache.http.HttpClientConnection
    /* renamed from: E */
    public HttpResponse mo1039E() throws HttpException, IOException {
        Header[] e;
        HttpResponse E = super.mo1039E();
        if (this.f43664k.mo2133c()) {
            this.f43664k.mo2143a("Receiving response: " + E.mo696f());
        }
        if (this.f43665l.mo2133c()) {
            this.f43665l.mo2143a("<< " + E.mo696f().toString());
            for (Header header : E.mo728e()) {
                this.f43665l.mo2143a("<< " + header.toString());
            }
        }
        return E;
    }

    @Override // org.apache.http.conn.OperatedClientConnection
    /* renamed from: a */
    public void mo1069a(Socket socket, HttpHost httpHost) throws IOException {
        m1659g();
        this.f43667n = socket;
        this.f43668o = httpHost;
        if (this.f43670q) {
            socket.close();
            throw new InterruptedIOException("Connection already shutdown");
        }
    }

    @Override // org.apache.http.conn.OperatedClientConnection
    /* renamed from: b */
    public void mo1065b(boolean z, HttpParams httpParams) throws IOException {
        Args.m475a(httpParams, "Parameters");
        m1659g();
        this.f43669p = z;
        m1660a(this.f43667n, httpParams);
    }

    @Override // org.apache.http.impl.SocketHttpClientConnection, org.apache.http.HttpConnection, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            super.close();
            if (this.f43664k.mo2133c()) {
                Log log = this.f43664k;
                log.mo2143a("Connection " + this + " closed");
            }
        } catch (IOException e) {
            this.f43664k.mo2135b("I/O error closing connection", e);
        }
    }

    @Override // org.apache.http.protocol.HttpContext
    public Object getAttribute(String str) {
        return this.f43671r.get(str);
    }

    @Override // org.apache.http.impl.AbstractHttpClientConnection, org.apache.http.HttpClientConnection
    public void sendRequestHeader(HttpRequest httpRequest) throws HttpException, IOException {
        Header[] e;
        if (this.f43664k.mo2133c()) {
            this.f43664k.mo2143a("Sending request: " + httpRequest.mo702h());
        }
        super.sendRequestHeader(httpRequest);
        if (this.f43665l.mo2133c()) {
            this.f43665l.mo2143a(">> " + httpRequest.mo702h().toString());
            for (Header header : httpRequest.mo728e()) {
                this.f43665l.mo2143a(">> " + header.toString());
            }
        }
    }

    @Override // org.apache.http.impl.SocketHttpClientConnection, org.apache.http.HttpConnection
    public void shutdown() throws IOException {
        this.f43670q = true;
        try {
            super.shutdown();
            if (this.f43664k.mo2133c()) {
                Log log = this.f43664k;
                log.mo2143a("Connection " + this + " shut down");
            }
            Socket socket = this.f43667n;
            if (socket != null) {
                socket.close();
            }
        } catch (IOException e) {
            this.f43664k.mo2135b("I/O error shutting down connection", e);
        }
    }

    @Override // org.apache.http.impl.SocketHttpClientConnection
    /* renamed from: b */
    public SessionOutputBuffer mo1066b(Socket socket, int i, HttpParams httpParams) throws IOException {
        if (i <= 0) {
            i = 8192;
        }
        SessionOutputBuffer b = super.mo1066b(socket, i, httpParams);
        return this.f43666m.mo2133c() ? new LoggingSessionOutputBuffer(b, new Wire(this.f43666m), HttpProtocolParams.m610a(httpParams)) : b;
    }

    @Override // org.apache.http.impl.SocketHttpClientConnection
    /* renamed from: a */
    public SessionInputBuffer mo1070a(Socket socket, int i, HttpParams httpParams) throws IOException {
        if (i <= 0) {
            i = 8192;
        }
        SessionInputBuffer a = super.mo1070a(socket, i, httpParams);
        return this.f43666m.mo2133c() ? new LoggingSessionInputBuffer(a, new Wire(this.f43666m), HttpProtocolParams.m610a(httpParams)) : a;
    }

    @Override // org.apache.http.impl.AbstractHttpClientConnection
    /* renamed from: a */
    public HttpMessageParser<HttpResponse> mo1067a(SessionInputBuffer sessionInputBuffer, HttpResponseFactory httpResponseFactory, HttpParams httpParams) {
        return new DefaultHttpResponseParser(sessionInputBuffer, (LineParser) null, httpResponseFactory, httpParams);
    }

    @Override // org.apache.http.conn.ManagedHttpClientConnection
    /* renamed from: a */
    public void mo1036a(Socket socket) throws IOException {
        m1660a(socket, new BasicHttpParams());
    }

    @Override // org.apache.http.conn.OperatedClientConnection
    /* renamed from: a */
    public void mo1068a(Socket socket, HttpHost httpHost, boolean z, HttpParams httpParams) throws IOException {
        mo1662a();
        Args.m475a(httpHost, "Target host");
        Args.m475a(httpParams, "Parameters");
        if (socket != null) {
            this.f43667n = socket;
            m1660a(socket, httpParams);
        }
        this.f43668o = httpHost;
        this.f43669p = z;
    }

    @Override // org.apache.http.protocol.HttpContext
    /* renamed from: a */
    public void mo488a(String str, Object obj) {
        this.f43671r.put(str, obj);
    }
}
