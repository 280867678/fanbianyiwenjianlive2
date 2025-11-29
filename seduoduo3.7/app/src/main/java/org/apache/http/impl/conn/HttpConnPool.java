package org.apache.http.impl.conn;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.commons.logging.Log;
import org.apache.http.conn.ClientConnectionOperator;
import org.apache.http.conn.OperatedClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.pool.AbstractConnPool;
import org.apache.http.pool.ConnFactory;

@Deprecated
/* loaded from: classes3.dex */
public class HttpConnPool extends AbstractConnPool<HttpRoute, OperatedClientConnection, HttpPoolEntry> {

    /* renamed from: m */
    public static final AtomicLong f43696m = new AtomicLong();

    /* renamed from: n */
    public final Log f43697n;

    /* renamed from: o */
    public final long f43698o;

    /* renamed from: p */
    public final TimeUnit f43699p;

    /* loaded from: classes3.dex */
    static class InternalConnFactory implements ConnFactory<HttpRoute, OperatedClientConnection> {

        /* renamed from: a */
        public final ClientConnectionOperator f43700a;

        public InternalConnFactory(ClientConnectionOperator clientConnectionOperator) {
            this.f43700a = clientConnectionOperator;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public OperatedClientConnection mo577a(HttpRoute httpRoute) throws IOException {
            return this.f43700a.mo1064a();
        }
    }

    public HttpConnPool(Log log, ClientConnectionOperator clientConnectionOperator, int i, int i2, long j, TimeUnit timeUnit) {
        super(new InternalConnFactory(clientConnectionOperator), i, i2);
        this.f43697n = log;
        this.f43698o = j;
        this.f43699p = timeUnit;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public HttpPoolEntry mo600a(HttpRoute httpRoute, OperatedClientConnection operatedClientConnection) {
        return new HttpPoolEntry(this.f43697n, Long.toString(f43696m.getAndIncrement()), httpRoute, operatedClientConnection, this.f43698o, this.f43699p);
    }
}
