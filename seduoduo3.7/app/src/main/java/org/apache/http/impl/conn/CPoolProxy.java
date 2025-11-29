package org.apache.http.impl.conn;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSession;
import org.apache.http.HttpClientConnection;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.conn.ManagedHttpClientConnection;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public class CPoolProxy implements ManagedHttpClientConnection, HttpContext {

    /* renamed from: a */
    public volatile CPoolEntry f43663a;

    public CPoolProxy(CPoolEntry cPoolEntry) {
        this.f43663a = cPoolEntry;
    }

    @Override // org.apache.http.conn.ManagedHttpClientConnection
    /* renamed from: C */
    public Socket mo1041C() {
        return m1072d().mo1041C();
    }

    @Override // org.apache.http.conn.ManagedHttpClientConnection
    /* renamed from: D */
    public SSLSession mo1040D() {
        return m1072d().mo1040D();
    }

    @Override // org.apache.http.HttpClientConnection
    /* renamed from: E */
    public HttpResponse mo1039E() throws HttpException, IOException {
        return m1072d().mo1039E();
    }

    /* renamed from: a */
    public CPoolEntry m1079a() {
        CPoolEntry cPoolEntry = this.f43663a;
        this.f43663a = null;
        return cPoolEntry;
    }

    /* renamed from: b */
    public ManagedHttpClientConnection m1076b() {
        CPoolEntry cPoolEntry = this.f43663a;
        if (cPoolEntry == null) {
            return null;
        }
        return cPoolEntry.m570b();
    }

    /* renamed from: c */
    public CPoolEntry m1074c() {
        return this.f43663a;
    }

    @Override // org.apache.http.HttpConnection, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        CPoolEntry cPoolEntry = this.f43663a;
        if (cPoolEntry != null) {
            cPoolEntry.m1083i();
        }
    }

    /* renamed from: d */
    public ManagedHttpClientConnection m1072d() {
        ManagedHttpClientConnection b = m1076b();
        if (b != null) {
            return b;
        }
        throw new ConnectionShutdownException();
    }

    @Override // org.apache.http.HttpClientConnection
    public void flush() throws IOException {
        m1072d().flush();
    }

    @Override // org.apache.http.protocol.HttpContext
    public Object getAttribute(String str) {
        ManagedHttpClientConnection d = m1072d();
        if (d instanceof HttpContext) {
            return ((HttpContext) d).getAttribute(str);
        }
        return null;
    }

    @Override // org.apache.http.HttpInetConnection
    public InetAddress getRemoteAddress() {
        return m1072d().getRemoteAddress();
    }

    @Override // org.apache.http.HttpInetConnection
    public int getRemotePort() {
        return m1072d().getRemotePort();
    }

    @Override // org.apache.http.HttpConnection
    public boolean isOpen() {
        CPoolEntry cPoolEntry = this.f43663a;
        return cPoolEntry != null && !cPoolEntry.mo564h();
    }

    @Override // org.apache.http.HttpConnection
    public boolean isStale() {
        ManagedHttpClientConnection b = m1076b();
        if (b != null) {
            return b.isStale();
        }
        return true;
    }

    @Override // org.apache.http.HttpClientConnection
    public void sendRequestEntity(HttpEntityEnclosingRequest httpEntityEnclosingRequest) throws HttpException, IOException {
        m1072d().sendRequestEntity(httpEntityEnclosingRequest);
    }

    @Override // org.apache.http.HttpClientConnection
    public void sendRequestHeader(HttpRequest httpRequest) throws HttpException, IOException {
        m1072d().sendRequestHeader(httpRequest);
    }

    @Override // org.apache.http.HttpConnection
    public void setSocketTimeout(int i) {
        m1072d().setSocketTimeout(i);
    }

    @Override // org.apache.http.HttpConnection
    public void shutdown() throws IOException {
        CPoolEntry cPoolEntry = this.f43663a;
        if (cPoolEntry != null) {
            cPoolEntry.m1080l();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CPoolProxy{");
        ManagedHttpClientConnection b = m1076b();
        if (b != null) {
            sb.append(b);
        } else {
            sb.append("detached");
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // org.apache.http.HttpClientConnection
    /* renamed from: c */
    public boolean mo1029c(int i) throws IOException {
        return m1072d().mo1029c(i);
    }

    /* renamed from: b */
    public static CPoolEntry m1075b(HttpClientConnection httpClientConnection) {
        CPoolEntry c = m1073c(httpClientConnection).m1074c();
        if (c != null) {
            return c;
        }
        throw new ConnectionShutdownException();
    }

    /* renamed from: c */
    public static CPoolProxy m1073c(HttpClientConnection httpClientConnection) {
        if (CPoolProxy.class.isInstance(httpClientConnection)) {
            return (CPoolProxy) CPoolProxy.class.cast(httpClientConnection);
        }
        throw new IllegalStateException("Unexpected connection proxy class: " + httpClientConnection.getClass());
    }

    @Override // org.apache.http.conn.ManagedHttpClientConnection
    /* renamed from: a */
    public void mo1036a(Socket socket) throws IOException {
        m1072d().mo1036a(socket);
    }

    @Override // org.apache.http.HttpClientConnection
    /* renamed from: a */
    public void mo1034a(HttpResponse httpResponse) throws HttpException, IOException {
        m1072d().mo1034a(httpResponse);
    }

    @Override // org.apache.http.protocol.HttpContext
    /* renamed from: a */
    public void mo488a(String str, Object obj) {
        ManagedHttpClientConnection d = m1072d();
        if (d instanceof HttpContext) {
            ((HttpContext) d).mo488a(str, obj);
        }
    }

    /* renamed from: a */
    public static HttpClientConnection m1077a(CPoolEntry cPoolEntry) {
        return new CPoolProxy(cPoolEntry);
    }

    /* renamed from: a */
    public static CPoolEntry m1078a(HttpClientConnection httpClientConnection) {
        return m1073c(httpClientConnection).m1079a();
    }
}
