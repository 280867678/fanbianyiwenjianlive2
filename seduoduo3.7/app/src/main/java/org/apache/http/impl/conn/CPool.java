package org.apache.http.impl.conn;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.conn.ManagedHttpClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.pool.AbstractConnPool;
import org.apache.http.pool.ConnFactory;
import org.apache.http.pool.PoolEntryCallback;

/* loaded from: classes3.dex */
public class CPool extends AbstractConnPool<HttpRoute, ManagedHttpClientConnection, CPoolEntry> {

    /* renamed from: m */
    public static final AtomicLong f43657m = new AtomicLong();

    /* renamed from: n */
    public final Log f43658n = LogFactory.m2191c(CPool.class);

    /* renamed from: o */
    public final long f43659o;

    /* renamed from: p */
    public final TimeUnit f43660p;

    public CPool(ConnFactory<HttpRoute, ManagedHttpClientConnection> connFactory, int i, int i2, long j, TimeUnit timeUnit) {
        super(connFactory, i, i2);
        this.f43659o = j;
        this.f43660p = timeUnit;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public CPoolEntry mo600a(HttpRoute httpRoute, ManagedHttpClientConnection managedHttpClientConnection) {
        return new CPoolEntry(this.f43658n, Long.toString(f43657m.getAndIncrement()), httpRoute, managedHttpClientConnection, this.f43659o, this.f43660p);
    }

    /* renamed from: a */
    public boolean mo580d(CPoolEntry cPoolEntry) {
        return !cPoolEntry.m570b().isStale();
    }

    @Override // org.apache.http.pool.AbstractConnPool
    /* renamed from: a */
    public void mo593a(PoolEntryCallback<HttpRoute, ManagedHttpClientConnection> poolEntryCallback) {
        super.mo593a((PoolEntryCallback) poolEntryCallback);
    }
}
