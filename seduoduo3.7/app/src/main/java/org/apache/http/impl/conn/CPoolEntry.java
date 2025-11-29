package org.apache.http.impl.conn;

import java.io.IOException;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import org.apache.commons.logging.Log;
import org.apache.http.conn.ManagedHttpClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.pool.PoolEntry;

/* loaded from: classes3.dex */
public class CPoolEntry extends PoolEntry<HttpRoute, ManagedHttpClientConnection> {

    /* renamed from: i */
    public final Log f43661i;

    /* renamed from: j */
    public volatile boolean f43662j;

    public CPoolEntry(Log log, String str, HttpRoute httpRoute, ManagedHttpClientConnection managedHttpClientConnection, long j, TimeUnit timeUnit) {
        super(str, httpRoute, managedHttpClientConnection, j, timeUnit);
        this.f43661i = log;
    }

    @Override // org.apache.http.pool.PoolEntry
    /* renamed from: a */
    public boolean mo573a(long j) {
        boolean a = super.mo573a(j);
        if (a && this.f43661i.mo2133c()) {
            Log log = this.f43661i;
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
    public void m1083i() throws IOException {
        m570b().close();
    }

    /* renamed from: j */
    public boolean m1082j() {
        return this.f43662j;
    }

    /* renamed from: k */
    public void m1081k() {
        this.f43662j = true;
    }

    /* renamed from: l */
    public void m1080l() throws IOException {
        m570b().shutdown();
    }

    @Override // org.apache.http.pool.PoolEntry
    /* renamed from: a */
    public void mo574a() {
        try {
            m1083i();
        } catch (IOException e) {
            this.f43661i.mo2135b("I/O error closing connection", e);
        }
    }
}
