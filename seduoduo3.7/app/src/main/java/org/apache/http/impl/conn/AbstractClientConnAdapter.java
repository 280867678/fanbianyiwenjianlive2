package org.apache.http.impl.conn;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.ManagedClientConnection;
import org.apache.http.conn.OperatedClientConnection;
import org.apache.http.protocol.HttpContext;

@Deprecated
/* loaded from: classes3.dex */
public abstract class AbstractClientConnAdapter implements ManagedClientConnection, HttpContext {

    /* renamed from: a */
    public final ClientConnectionManager f43623a;

    /* renamed from: b */
    public volatile OperatedClientConnection f43624b;

    /* renamed from: c */
    public volatile boolean f43625c = false;

    /* renamed from: d */
    public volatile boolean f43626d = false;

    /* renamed from: e */
    public volatile long f43627e = Long.MAX_VALUE;

    public AbstractClientConnAdapter(ClientConnectionManager clientConnectionManager, OperatedClientConnection operatedClientConnection) {
        this.f43623a = clientConnectionManager;
        this.f43624b = operatedClientConnection;
    }

    @Override // org.apache.http.conn.ManagedClientConnection
    /* renamed from: B */
    public void mo1042B() {
        this.f43625c = false;
    }

    @Override // org.apache.http.conn.ManagedHttpClientConnection
    /* renamed from: C */
    public Socket mo1041C() {
        OperatedClientConnection e = m1103e();
        m1104a(e);
        if (!isOpen()) {
            return null;
        }
        return e.mo1041C();
    }

    @Override // org.apache.http.conn.ManagedHttpClientConnection
    /* renamed from: D */
    public SSLSession mo1040D() {
        OperatedClientConnection e = m1103e();
        m1104a(e);
        if (!isOpen()) {
            return null;
        }
        Socket C = e.mo1041C();
        if (C instanceof SSLSocket) {
            return ((SSLSocket) C).getSession();
        }
        return null;
    }

    @Override // org.apache.http.HttpClientConnection
    /* renamed from: E */
    public HttpResponse mo1039E() throws HttpException, IOException {
        OperatedClientConnection e = m1103e();
        m1104a(e);
        mo1042B();
        return e.mo1039E();
    }

    /* renamed from: a */
    public final void m1104a(OperatedClientConnection operatedClientConnection) throws ConnectionShutdownException {
        if (m1101g() || operatedClientConnection == null) {
            throw new ConnectionShutdownException();
        }
    }

    @Override // org.apache.http.conn.ConnectionReleaseTrigger
    /* renamed from: b */
    public synchronized void mo831b() {
        if (!this.f43626d) {
            this.f43626d = true;
            this.f43623a.mo912a(this, this.f43627e, TimeUnit.MILLISECONDS);
        }
    }

    /* renamed from: c */
    public synchronized void mo950c() {
        this.f43624b = null;
        this.f43627e = Long.MAX_VALUE;
    }

    /* renamed from: d */
    public ClientConnectionManager mo949d() {
        return this.f43623a;
    }

    /* renamed from: e */
    public OperatedClientConnection m1103e() {
        return this.f43624b;
    }

    /* renamed from: f */
    public boolean m1102f() {
        return this.f43625c;
    }

    @Override // org.apache.http.HttpClientConnection
    public void flush() throws IOException {
        OperatedClientConnection e = m1103e();
        m1104a(e);
        e.flush();
    }

    /* renamed from: g */
    public boolean m1101g() {
        return this.f43626d;
    }

    @Override // org.apache.http.protocol.HttpContext
    public Object getAttribute(String str) {
        OperatedClientConnection e = m1103e();
        m1104a(e);
        if (e instanceof HttpContext) {
            return ((HttpContext) e).getAttribute(str);
        }
        return null;
    }

    @Override // org.apache.http.HttpInetConnection
    public InetAddress getRemoteAddress() {
        OperatedClientConnection e = m1103e();
        m1104a(e);
        return e.getRemoteAddress();
    }

    @Override // org.apache.http.HttpInetConnection
    public int getRemotePort() {
        OperatedClientConnection e = m1103e();
        m1104a(e);
        return e.getRemotePort();
    }

    @Override // org.apache.http.HttpConnection
    public boolean isOpen() {
        OperatedClientConnection e = m1103e();
        if (e == null) {
            return false;
        }
        return e.isOpen();
    }

    @Override // org.apache.http.HttpConnection
    public boolean isStale() {
        OperatedClientConnection e;
        if (!m1101g() && (e = m1103e()) != null) {
            return e.isStale();
        }
        return true;
    }

    @Override // org.apache.http.HttpClientConnection
    public void sendRequestEntity(HttpEntityEnclosingRequest httpEntityEnclosingRequest) throws HttpException, IOException {
        OperatedClientConnection e = m1103e();
        m1104a(e);
        mo1042B();
        e.sendRequestEntity(httpEntityEnclosingRequest);
    }

    @Override // org.apache.http.HttpClientConnection
    public void sendRequestHeader(HttpRequest httpRequest) throws HttpException, IOException {
        OperatedClientConnection e = m1103e();
        m1104a(e);
        mo1042B();
        e.sendRequestHeader(httpRequest);
    }

    @Override // org.apache.http.HttpConnection
    public void setSocketTimeout(int i) {
        OperatedClientConnection e = m1103e();
        m1104a(e);
        e.setSocketTimeout(i);
    }

    @Override // org.apache.http.conn.ManagedClientConnection
    /* renamed from: y */
    public void mo1022y() {
        this.f43625c = true;
    }

    @Override // org.apache.http.HttpClientConnection
    /* renamed from: a */
    public void mo1034a(HttpResponse httpResponse) throws HttpException, IOException {
        OperatedClientConnection e = m1103e();
        m1104a(e);
        mo1042B();
        e.mo1034a(httpResponse);
    }

    @Override // org.apache.http.HttpClientConnection
    /* renamed from: c */
    public boolean mo1029c(int i) throws IOException {
        OperatedClientConnection e = m1103e();
        m1104a(e);
        return e.mo1029c(i);
    }

    @Override // org.apache.http.conn.ManagedHttpClientConnection
    /* renamed from: a */
    public void mo1036a(Socket socket) throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.http.conn.ManagedClientConnection
    /* renamed from: a */
    public void mo1038a(long j, TimeUnit timeUnit) {
        if (j > 0) {
            this.f43627e = timeUnit.toMillis(j);
        } else {
            this.f43627e = -1L;
        }
    }

    @Override // org.apache.http.conn.ConnectionReleaseTrigger
    /* renamed from: a */
    public synchronized void mo834a() {
        if (!this.f43626d) {
            this.f43626d = true;
            mo1042B();
            try {
                shutdown();
            } catch (IOException unused) {
            }
            this.f43623a.mo912a(this, this.f43627e, TimeUnit.MILLISECONDS);
        }
    }

    @Override // org.apache.http.protocol.HttpContext
    /* renamed from: a */
    public void mo488a(String str, Object obj) {
        OperatedClientConnection e = m1103e();
        m1104a(e);
        if (e instanceof HttpContext) {
            ((HttpContext) e).mo488a(str, obj);
        }
    }
}
