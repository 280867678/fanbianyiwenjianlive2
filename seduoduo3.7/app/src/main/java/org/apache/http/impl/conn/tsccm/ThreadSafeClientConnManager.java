package org.apache.http.impl.conn.tsccm;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.ClientConnectionOperator;
import org.apache.http.conn.ClientConnectionRequest;
import org.apache.http.conn.ConnectionPoolTimeoutException;
import org.apache.http.conn.ManagedClientConnection;
import org.apache.http.conn.params.ConnPerRouteBean;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.impl.conn.DefaultClientConnectionOperator;
import org.apache.http.impl.conn.SchemeRegistryFactory;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

@Deprecated
/* loaded from: classes3.dex */
public class ThreadSafeClientConnManager implements ClientConnectionManager {

    /* renamed from: a */
    public final Log f43804a;

    /* renamed from: b */
    public final SchemeRegistry f43805b;

    /* renamed from: c */
    public final AbstractConnPool f43806c;

    /* renamed from: d */
    public final ConnPoolByRoute f43807d;

    /* renamed from: e */
    public final ClientConnectionOperator f43808e;

    /* renamed from: f */
    public final ConnPerRouteBean f43809f;

    public ThreadSafeClientConnManager(SchemeRegistry schemeRegistry) {
        this(schemeRegistry, -1L, TimeUnit.MILLISECONDS);
    }

    public void finalize() throws Throwable {
        try {
            shutdown();
        } finally {
            super.finalize();
        }
    }

    @Override // org.apache.http.conn.ClientConnectionManager
    public void shutdown() {
        this.f43804a.mo2143a("Shutting down");
        this.f43807d.m931e();
    }

    public ThreadSafeClientConnManager() {
        this(SchemeRegistryFactory.m977a());
    }

    @Deprecated
    /* renamed from: a */
    public AbstractConnPool m908a(HttpParams httpParams) {
        return new ConnPoolByRoute(this.f43808e, httpParams);
    }

    public ThreadSafeClientConnManager(SchemeRegistry schemeRegistry, long j, TimeUnit timeUnit) {
        this(schemeRegistry, j, timeUnit, new ConnPerRouteBean());
    }

    /* renamed from: a */
    public ConnPoolByRoute m913a(long j, TimeUnit timeUnit) {
        return new ConnPoolByRoute(this.f43808e, this.f43809f, 20, j, timeUnit);
    }

    public ThreadSafeClientConnManager(SchemeRegistry schemeRegistry, long j, TimeUnit timeUnit, ConnPerRouteBean connPerRouteBean) {
        Args.m475a(schemeRegistry, "Scheme registry");
        this.f43804a = LogFactory.m2191c(ThreadSafeClientConnManager.class);
        this.f43805b = schemeRegistry;
        this.f43809f = connPerRouteBean;
        this.f43808e = m910a(schemeRegistry);
        this.f43807d = m913a(j, timeUnit);
        this.f43806c = this.f43807d;
    }

    /* renamed from: a */
    public ClientConnectionOperator m910a(SchemeRegistry schemeRegistry) {
        return new DefaultClientConnectionOperator(schemeRegistry);
    }

    @Override // org.apache.http.conn.ClientConnectionManager
    /* renamed from: a */
    public SchemeRegistry mo914a() {
        return this.f43805b;
    }

    @Override // org.apache.http.conn.ClientConnectionManager
    /* renamed from: a */
    public ClientConnectionRequest mo911a(final HttpRoute httpRoute, Object obj) {
        final PoolEntryRequest a = this.f43807d.m944a(httpRoute, obj);
        return new ClientConnectionRequest() { // from class: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.1
            @Override // org.apache.http.conn.ClientConnectionRequest
            /* renamed from: a */
            public void mo907a() {
                a.mo930a();
            }

            @Override // org.apache.http.conn.ClientConnectionRequest
            /* renamed from: a */
            public ManagedClientConnection mo906a(long j, TimeUnit timeUnit) throws InterruptedException, ConnectionPoolTimeoutException {
                Args.m475a(httpRoute, "Route");
                if (ThreadSafeClientConnManager.this.f43804a.mo2133c()) {
                    Log log = ThreadSafeClientConnManager.this.f43804a;
                    log.mo2143a("Get connection: " + httpRoute + ", timeout = " + j);
                }
                return new BasicPooledConnAdapter(ThreadSafeClientConnManager.this, a.mo929a(j, timeUnit));
            }
        };
    }

    @Override // org.apache.http.conn.ClientConnectionManager
    /* renamed from: a */
    public void mo912a(ManagedClientConnection managedClientConnection, long j, TimeUnit timeUnit) {
        boolean f;
        ConnPoolByRoute connPoolByRoute;
        Args.m473a(managedClientConnection instanceof BasicPooledConnAdapter, "Connection class mismatch, connection not obtained from this manager");
        BasicPooledConnAdapter basicPooledConnAdapter = (BasicPooledConnAdapter) managedClientConnection;
        if (basicPooledConnAdapter.mo948h() != null) {
            Asserts.m467a(basicPooledConnAdapter.mo949d() == this, "Connection not obtained from this manager");
        }
        synchronized (basicPooledConnAdapter) {
            BasicPoolEntry basicPoolEntry = (BasicPoolEntry) basicPooledConnAdapter.mo948h();
            if (basicPoolEntry != null) {
                try {
                    if (basicPooledConnAdapter.isOpen() && !basicPooledConnAdapter.m1102f()) {
                        basicPooledConnAdapter.shutdown();
                    }
                    f = basicPooledConnAdapter.m1102f();
                    if (this.f43804a.mo2133c()) {
                        if (f) {
                            this.f43804a.mo2143a("Released connection is reusable.");
                        } else {
                            this.f43804a.mo2143a("Released connection is not reusable.");
                        }
                    }
                    basicPooledConnAdapter.mo950c();
                    connPoolByRoute = this.f43807d;
                } catch (IOException e) {
                    if (this.f43804a.mo2133c()) {
                        this.f43804a.mo2135b("Exception shutting down released connection.", e);
                    }
                    f = basicPooledConnAdapter.m1102f();
                    if (this.f43804a.mo2133c()) {
                        if (f) {
                            this.f43804a.mo2143a("Released connection is reusable.");
                        } else {
                            this.f43804a.mo2143a("Released connection is not reusable.");
                        }
                    }
                    basicPooledConnAdapter.mo950c();
                    connPoolByRoute = this.f43807d;
                }
                connPoolByRoute.m940a(basicPoolEntry, f, j, timeUnit);
            }
        }
    }

    @Deprecated
    public ThreadSafeClientConnManager(HttpParams httpParams, SchemeRegistry schemeRegistry) {
        Args.m475a(schemeRegistry, "Scheme registry");
        this.f43804a = LogFactory.m2191c(ThreadSafeClientConnManager.class);
        this.f43805b = schemeRegistry;
        this.f43809f = new ConnPerRouteBean();
        this.f43808e = m910a(schemeRegistry);
        this.f43807d = (ConnPoolByRoute) m908a(httpParams);
        this.f43806c = this.f43807d;
    }
}
