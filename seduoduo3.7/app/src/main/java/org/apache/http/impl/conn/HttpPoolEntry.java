package org.apache.http.impl.conn;

import java.io.IOException;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import org.apache.commons.logging.Log;
import org.apache.http.conn.OperatedClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.routing.RouteTracker;
import org.apache.http.pool.PoolEntry;

@Deprecated
/* loaded from: classes3.dex */
public class HttpPoolEntry extends PoolEntry<HttpRoute, OperatedClientConnection> {

    /* renamed from: i */
    public final Log f43701i;

    /* renamed from: j */
    public final RouteTracker f43702j;

    public HttpPoolEntry(Log log, String str, HttpRoute httpRoute, OperatedClientConnection operatedClientConnection, long j, TimeUnit timeUnit) {
        super(str, httpRoute, operatedClientConnection, j, timeUnit);
        this.f43701i = log;
        this.f43702j = new RouteTracker(httpRoute);
    }

    @Override // org.apache.http.pool.PoolEntry
    /* renamed from: a */
    public boolean mo573a(long j) {
        boolean a = super.mo573a(j);
        if (a && this.f43701i.mo2133c()) {
            Log log = this.f43701i;
            log.mo2143a("Connection " + this + " expired @ " + new Date(m569c()));
        }
        return a;
    }

    @Override // org.apache.http.pool.PoolEntry
    /* renamed from: h */
    public boolean mo564h() {
        return !m570b().isOpen();
    }

    /* renamed from: i */
    public HttpRoute m1049i() {
        return this.f43702j.m1826i();
    }

    /* renamed from: j */
    public HttpRoute m1048j() {
        return m567e();
    }

    /* renamed from: k */
    public RouteTracker m1047k() {
        return this.f43702j;
    }

    @Override // org.apache.http.pool.PoolEntry
    /* renamed from: a */
    public void mo574a() {
        try {
            m570b().close();
        } catch (IOException e) {
            this.f43701i.mo2135b("I/O error closing connection", e);
        }
    }
}
