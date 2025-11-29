package org.apache.http.impl.conn;

import java.io.IOException;
import org.apache.http.HttpHost;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.OperatedClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;

@Deprecated
/* loaded from: classes3.dex */
public abstract class AbstractPooledConnAdapter extends AbstractClientConnAdapter {

    /* renamed from: f */
    public volatile AbstractPoolEntry f43633f;

    public AbstractPooledConnAdapter(ClientConnectionManager clientConnectionManager, AbstractPoolEntry abstractPoolEntry) {
        super(clientConnectionManager, abstractPoolEntry.f43629b);
        this.f43633f = abstractPoolEntry;
    }

    /* renamed from: a */
    public void m1094a(AbstractPoolEntry abstractPoolEntry) {
        if (m1101g() || abstractPoolEntry == null) {
            throw new ConnectionShutdownException();
        }
    }

    @Override // org.apache.http.impl.conn.AbstractClientConnAdapter
    /* renamed from: c */
    public synchronized void mo950c() {
        this.f43633f = null;
        super.mo950c();
    }

    @Override // org.apache.http.HttpConnection, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        AbstractPoolEntry h = mo948h();
        if (h != null) {
            h.mo953b();
        }
        OperatedClientConnection e = m1103e();
        if (e != null) {
            e.close();
        }
    }

    @Deprecated
    /* renamed from: h */
    public AbstractPoolEntry mo948h() {
        return this.f43633f;
    }

    @Override // org.apache.http.HttpConnection
    public void shutdown() throws IOException {
        AbstractPoolEntry h = mo948h();
        if (h != null) {
            h.mo953b();
        }
        OperatedClientConnection e = m1103e();
        if (e != null) {
            e.shutdown();
        }
    }

    @Override // org.apache.http.conn.ManagedClientConnection, org.apache.http.conn.HttpRoutedConnection
    /* renamed from: z */
    public HttpRoute mo1021z() {
        AbstractPoolEntry h = mo948h();
        m1094a(h);
        if (h.f43632e == null) {
            return null;
        }
        return h.f43632e.m1826i();
    }

    @Override // org.apache.http.conn.ManagedClientConnection
    /* renamed from: a */
    public void mo1033a(HttpRoute httpRoute, HttpContext httpContext, HttpParams httpParams) throws IOException {
        AbstractPoolEntry h = mo948h();
        m1094a(h);
        h.m1097a(httpRoute, httpContext, httpParams);
    }

    @Override // org.apache.http.conn.ManagedClientConnection
    /* renamed from: a */
    public void mo1031a(boolean z, HttpParams httpParams) throws IOException {
        AbstractPoolEntry h = mo948h();
        m1094a(h);
        h.m1095a(z, httpParams);
    }

    @Override // org.apache.http.conn.ManagedClientConnection
    /* renamed from: a */
    public void mo1035a(HttpHost httpHost, boolean z, HttpParams httpParams) throws IOException {
        AbstractPoolEntry h = mo948h();
        m1094a(h);
        h.m1098a(httpHost, z, httpParams);
    }

    @Override // org.apache.http.conn.ManagedClientConnection
    /* renamed from: a */
    public void mo1032a(HttpContext httpContext, HttpParams httpParams) throws IOException {
        AbstractPoolEntry h = mo948h();
        m1094a(h);
        h.m1096a(httpContext, httpParams);
    }

    @Override // org.apache.http.conn.ManagedClientConnection
    /* renamed from: a */
    public void mo1037a(Object obj) {
        AbstractPoolEntry h = mo948h();
        m1094a(h);
        h.m1099a(obj);
    }
}
