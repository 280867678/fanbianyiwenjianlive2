package org.apache.http.impl.conn;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.ClientConnectionOperator;
import org.apache.http.conn.ManagedClientConnection;
import org.apache.http.conn.OperatedClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.routing.RouteTracker;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

@Deprecated
/* loaded from: classes3.dex */
public class ManagedClientConnectionImpl implements ManagedClientConnection {

    /* renamed from: a */
    public final ClientConnectionManager f43721a;

    /* renamed from: b */
    public final ClientConnectionOperator f43722b;

    /* renamed from: c */
    public volatile HttpPoolEntry f43723c;

    /* renamed from: d */
    public volatile boolean f43724d = false;

    /* renamed from: e */
    public volatile long f43725e = Long.MAX_VALUE;

    public ManagedClientConnectionImpl(ClientConnectionManager clientConnectionManager, ClientConnectionOperator clientConnectionOperator, HttpPoolEntry httpPoolEntry) {
        Args.m475a(clientConnectionManager, "Connection manager");
        Args.m475a(clientConnectionOperator, "Connection operator");
        Args.m475a(httpPoolEntry, "HTTP pool entry");
        this.f43721a = clientConnectionManager;
        this.f43722b = clientConnectionOperator;
        this.f43723c = httpPoolEntry;
    }

    @Override // org.apache.http.conn.ManagedClientConnection
    /* renamed from: B */
    public void mo1042B() {
        this.f43724d = false;
    }

    @Override // org.apache.http.conn.ManagedHttpClientConnection
    /* renamed from: C */
    public Socket mo1041C() {
        return m1028d().mo1041C();
    }

    @Override // org.apache.http.conn.ManagedHttpClientConnection
    /* renamed from: D */
    public SSLSession mo1040D() {
        Socket C = m1028d().mo1041C();
        if (C instanceof SSLSocket) {
            return ((SSLSocket) C).getSession();
        }
        return null;
    }

    @Override // org.apache.http.HttpClientConnection
    /* renamed from: E */
    public HttpResponse mo1039E() throws HttpException, IOException {
        return m1028d().mo1039E();
    }

    @Override // org.apache.http.HttpClientConnection
    /* renamed from: a */
    public void mo1034a(HttpResponse httpResponse) throws HttpException, IOException {
        m1028d().mo1034a(httpResponse);
    }

    @Override // org.apache.http.conn.ConnectionReleaseTrigger
    /* renamed from: b */
    public void mo831b() {
        synchronized (this) {
            if (this.f43723c != null) {
                this.f43721a.mo912a(this, this.f43725e, TimeUnit.MILLISECONDS);
                this.f43723c = null;
            }
        }
    }

    /* renamed from: c */
    public HttpPoolEntry m1030c() {
        HttpPoolEntry httpPoolEntry = this.f43723c;
        this.f43723c = null;
        return httpPoolEntry;
    }

    @Override // org.apache.http.HttpConnection, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        HttpPoolEntry httpPoolEntry = this.f43723c;
        if (httpPoolEntry != null) {
            httpPoolEntry.m1047k().m1827h();
            httpPoolEntry.m570b().close();
        }
    }

    /* renamed from: d */
    public final OperatedClientConnection m1028d() {
        HttpPoolEntry httpPoolEntry = this.f43723c;
        if (httpPoolEntry != null) {
            return httpPoolEntry.m570b();
        }
        throw new ConnectionShutdownException();
    }

    /* renamed from: e */
    public final HttpPoolEntry m1027e() {
        HttpPoolEntry httpPoolEntry = this.f43723c;
        if (httpPoolEntry != null) {
            return httpPoolEntry;
        }
        throw new ConnectionShutdownException();
    }

    /* renamed from: f */
    public final OperatedClientConnection m1026f() {
        HttpPoolEntry httpPoolEntry = this.f43723c;
        if (httpPoolEntry == null) {
            return null;
        }
        return httpPoolEntry.m570b();
    }

    @Override // org.apache.http.HttpClientConnection
    public void flush() throws IOException {
        m1028d().flush();
    }

    /* renamed from: g */
    public ClientConnectionManager m1025g() {
        return this.f43721a;
    }

    @Override // org.apache.http.HttpInetConnection
    public InetAddress getRemoteAddress() {
        return m1028d().getRemoteAddress();
    }

    @Override // org.apache.http.HttpInetConnection
    public int getRemotePort() {
        return m1028d().getRemotePort();
    }

    /* renamed from: h */
    public HttpPoolEntry m1024h() {
        return this.f43723c;
    }

    /* renamed from: i */
    public boolean m1023i() {
        return this.f43724d;
    }

    @Override // org.apache.http.HttpConnection
    public boolean isOpen() {
        OperatedClientConnection f = m1026f();
        if (f != null) {
            return f.isOpen();
        }
        return false;
    }

    @Override // org.apache.http.HttpConnection
    public boolean isStale() {
        OperatedClientConnection f = m1026f();
        if (f != null) {
            return f.isStale();
        }
        return true;
    }

    @Override // org.apache.http.HttpClientConnection
    public void sendRequestEntity(HttpEntityEnclosingRequest httpEntityEnclosingRequest) throws HttpException, IOException {
        m1028d().sendRequestEntity(httpEntityEnclosingRequest);
    }

    @Override // org.apache.http.HttpClientConnection
    public void sendRequestHeader(HttpRequest httpRequest) throws HttpException, IOException {
        m1028d().sendRequestHeader(httpRequest);
    }

    @Override // org.apache.http.HttpConnection
    public void setSocketTimeout(int i) {
        m1028d().setSocketTimeout(i);
    }

    @Override // org.apache.http.HttpConnection
    public void shutdown() throws IOException {
        HttpPoolEntry httpPoolEntry = this.f43723c;
        if (httpPoolEntry != null) {
            httpPoolEntry.m1047k().m1827h();
            httpPoolEntry.m570b().shutdown();
        }
    }

    @Override // org.apache.http.conn.ManagedClientConnection
    /* renamed from: y */
    public void mo1022y() {
        this.f43724d = true;
    }

    @Override // org.apache.http.conn.ManagedClientConnection, org.apache.http.conn.HttpRoutedConnection
    /* renamed from: z */
    public HttpRoute mo1021z() {
        return m1027e().m1049i();
    }

    @Override // org.apache.http.conn.ManagedHttpClientConnection
    /* renamed from: a */
    public void mo1036a(Socket socket) throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.http.HttpClientConnection
    /* renamed from: c */
    public boolean mo1029c(int i) throws IOException {
        return m1028d().mo1029c(i);
    }

    @Override // org.apache.http.conn.ManagedClientConnection
    /* renamed from: a */
    public void mo1033a(HttpRoute httpRoute, HttpContext httpContext, HttpParams httpParams) throws IOException {
        OperatedClientConnection b;
        Args.m475a(httpRoute, "Route");
        Args.m475a(httpParams, "HTTP parameters");
        synchronized (this) {
            if (this.f43723c != null) {
                RouteTracker k = this.f43723c.m1047k();
                Asserts.m468a(k, "Route tracker");
                Asserts.m467a(!k.m1828g(), "Connection already open");
                b = this.f43723c.m570b();
            } else {
                throw new ConnectionShutdownException();
            }
        }
        HttpHost d = httpRoute.mo1831d();
        this.f43722b.mo1061a(b, d != null ? d : httpRoute.mo1830e(), httpRoute.getLocalAddress(), httpContext, httpParams);
        synchronized (this) {
            if (this.f43723c != null) {
                RouteTracker k2 = this.f43723c.m1047k();
                if (d == null) {
                    k2.m1836a(b.mo1071A());
                } else {
                    k2.m1837a(d, b.mo1071A());
                }
            } else {
                throw new InterruptedIOException();
            }
        }
    }

    @Override // org.apache.http.conn.ManagedClientConnection
    /* renamed from: a */
    public void mo1031a(boolean z, HttpParams httpParams) throws IOException {
        HttpHost e;
        OperatedClientConnection b;
        Args.m475a(httpParams, "HTTP parameters");
        synchronized (this) {
            if (this.f43723c != null) {
                RouteTracker k = this.f43723c.m1047k();
                Asserts.m468a(k, "Route tracker");
                Asserts.m467a(k.m1828g(), "Connection not open");
                Asserts.m467a(!k.mo1833c(), "Connection is already tunnelled");
                e = k.mo1830e();
                b = this.f43723c.m570b();
            } else {
                throw new ConnectionShutdownException();
            }
        }
        b.mo1068a(null, e, z, httpParams);
        synchronized (this) {
            if (this.f43723c != null) {
                this.f43723c.m1047k().m1832c(z);
            } else {
                throw new InterruptedIOException();
            }
        }
    }

    @Override // org.apache.http.conn.ManagedClientConnection
    /* renamed from: a */
    public void mo1035a(HttpHost httpHost, boolean z, HttpParams httpParams) throws IOException {
        OperatedClientConnection b;
        Args.m475a(httpHost, "Next proxy");
        Args.m475a(httpParams, "HTTP parameters");
        synchronized (this) {
            if (this.f43723c != null) {
                RouteTracker k = this.f43723c.m1047k();
                Asserts.m468a(k, "Route tracker");
                Asserts.m467a(k.m1828g(), "Connection not open");
                b = this.f43723c.m570b();
            } else {
                throw new ConnectionShutdownException();
            }
        }
        b.mo1068a(null, httpHost, z, httpParams);
        synchronized (this) {
            if (this.f43723c != null) {
                this.f43723c.m1047k().m1835b(httpHost, z);
            } else {
                throw new InterruptedIOException();
            }
        }
    }

    @Override // org.apache.http.conn.ManagedClientConnection
    /* renamed from: a */
    public void mo1032a(HttpContext httpContext, HttpParams httpParams) throws IOException {
        HttpHost e;
        OperatedClientConnection b;
        Args.m475a(httpParams, "HTTP parameters");
        synchronized (this) {
            if (this.f43723c != null) {
                RouteTracker k = this.f43723c.m1047k();
                Asserts.m468a(k, "Route tracker");
                Asserts.m467a(k.m1828g(), "Connection not open");
                Asserts.m467a(k.mo1833c(), "Protocol layering without a tunnel not supported");
                Asserts.m467a(!k.mo1829f(), "Multiple protocol layering not supported");
                e = k.mo1830e();
                b = this.f43723c.m570b();
            } else {
                throw new ConnectionShutdownException();
            }
        }
        this.f43722b.mo1060a(b, e, httpContext, httpParams);
        synchronized (this) {
            if (this.f43723c != null) {
                this.f43723c.m1047k().m1834b(b.mo1071A());
            } else {
                throw new InterruptedIOException();
            }
        }
    }

    @Override // org.apache.http.conn.ManagedClientConnection
    /* renamed from: a */
    public void mo1037a(Object obj) {
        m1027e().m571a(obj);
    }

    @Override // org.apache.http.conn.ManagedClientConnection
    /* renamed from: a */
    public void mo1038a(long j, TimeUnit timeUnit) {
        if (j > 0) {
            this.f43725e = timeUnit.toMillis(j);
        } else {
            this.f43725e = -1L;
        }
    }

    @Override // org.apache.http.conn.ConnectionReleaseTrigger
    /* renamed from: a */
    public void mo834a() {
        synchronized (this) {
            if (this.f43723c != null) {
                this.f43724d = false;
                try {
                    this.f43723c.m570b().shutdown();
                } catch (IOException unused) {
                }
                this.f43721a.mo912a(this, this.f43725e, TimeUnit.MILLISECONDS);
                this.f43723c = null;
            }
        }
    }
}
