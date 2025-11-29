package org.apache.http.impl.conn;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.ClientConnectionOperator;
import org.apache.http.conn.ClientConnectionRequest;
import org.apache.http.conn.ManagedClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.routing.RouteTracker;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

@Deprecated
/* loaded from: classes3.dex */
public class SingleClientConnManager implements ClientConnectionManager {

    /* renamed from: a */
    public final Log f43757a;

    /* renamed from: b */
    public final SchemeRegistry f43758b;

    /* renamed from: c */
    public final ClientConnectionOperator f43759c;

    /* renamed from: d */
    public final boolean f43760d;

    /* renamed from: e */
    public volatile PoolEntry f43761e;

    /* renamed from: f */
    public volatile ConnAdapter f43762f;

    /* renamed from: g */
    public volatile long f43763g;

    /* renamed from: h */
    public volatile long f43764h;

    /* renamed from: i */
    public volatile boolean f43765i;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes3.dex */
    public class ConnAdapter extends AbstractPooledConnAdapter {
        public ConnAdapter(PoolEntry poolEntry, HttpRoute httpRoute) {
            super(SingleClientConnManager.this, poolEntry);
            mo1022y();
            poolEntry.f43630c = httpRoute;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes3.dex */
    public class PoolEntry extends AbstractPoolEntry {
        public PoolEntry() {
            super(SingleClientConnManager.this.f43759c, null);
        }

        /* renamed from: c */
        public void m970c() throws IOException {
            mo953b();
            if (this.f43629b.isOpen()) {
                this.f43629b.close();
            }
        }

        /* renamed from: d */
        public void m969d() throws IOException {
            mo953b();
            if (this.f43629b.isOpen()) {
                this.f43629b.shutdown();
            }
        }
    }

    @Deprecated
    public SingleClientConnManager(HttpParams httpParams, SchemeRegistry schemeRegistry) {
        this(schemeRegistry);
    }

    @Override // org.apache.http.conn.ClientConnectionManager
    /* renamed from: a */
    public SchemeRegistry mo914a() {
        return this.f43758b;
    }

    /* renamed from: b */
    public final void m973b() throws IllegalStateException {
        Asserts.m467a(!this.f43765i, "Manager is shut down");
    }

    /* renamed from: c */
    public void m971c() {
        if (System.currentTimeMillis() >= this.f43764h) {
            m975a(0L, TimeUnit.MILLISECONDS);
        }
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
        this.f43765i = true;
        synchronized (this) {
            try {
                if (this.f43761e != null) {
                    this.f43761e.m969d();
                }
                this.f43761e = null;
            } catch (IOException e) {
                this.f43757a.mo2135b("Problem while shutting down manager.", e);
                this.f43761e = null;
            }
            this.f43762f = null;
        }
    }

    public SingleClientConnManager(SchemeRegistry schemeRegistry) {
        this.f43757a = LogFactory.m2191c(SingleClientConnManager.class);
        Args.m475a(schemeRegistry, "Scheme registry");
        this.f43758b = schemeRegistry;
        this.f43759c = m974a(schemeRegistry);
        this.f43761e = new PoolEntry();
        this.f43762f = null;
        this.f43763g = -1L;
        this.f43760d = false;
        this.f43765i = false;
    }

    /* renamed from: a */
    public ClientConnectionOperator m974a(SchemeRegistry schemeRegistry) {
        return new DefaultClientConnectionOperator(schemeRegistry);
    }

    /* renamed from: b */
    public ManagedClientConnection m972b(HttpRoute httpRoute, Object obj) {
        boolean z;
        ConnAdapter connAdapter;
        Args.m475a(httpRoute, "Route");
        m973b();
        if (this.f43757a.mo2133c()) {
            Log log = this.f43757a;
            log.mo2143a("Get connection for route " + httpRoute);
        }
        synchronized (this) {
            boolean z2 = true;
            boolean z3 = false;
            Asserts.m467a(this.f43762f == null, "Invalid use of SingleClientConnManager: connection still allocated.\nMake sure to release the connection before allocating another one.");
            m971c();
            if (this.f43761e.f43629b.isOpen()) {
                RouteTracker routeTracker = this.f43761e.f43632e;
                z = routeTracker == null || !routeTracker.m1826i().equals(httpRoute);
            } else {
                z = false;
                z3 = true;
            }
            if (z) {
                try {
                    this.f43761e.m969d();
                } catch (IOException e) {
                    this.f43757a.mo2135b("Problem shutting down connection.", e);
                }
            } else {
                z2 = z3;
            }
            if (z2) {
                this.f43761e = new PoolEntry();
            }
            this.f43762f = new ConnAdapter(this.f43761e, httpRoute);
            connAdapter = this.f43762f;
        }
        return connAdapter;
    }

    @Override // org.apache.http.conn.ClientConnectionManager
    /* renamed from: a */
    public final ClientConnectionRequest mo911a(final HttpRoute httpRoute, final Object obj) {
        return new ClientConnectionRequest() { // from class: org.apache.http.impl.conn.SingleClientConnManager.1
            @Override // org.apache.http.conn.ClientConnectionRequest
            /* renamed from: a */
            public ManagedClientConnection mo906a(long j, TimeUnit timeUnit) {
                return SingleClientConnManager.this.m972b(httpRoute, obj);
            }

            @Override // org.apache.http.conn.ClientConnectionRequest
            /* renamed from: a */
            public void mo907a() {
            }
        };
    }

    @Override // org.apache.http.conn.ClientConnectionManager
    /* renamed from: a */
    public void mo912a(ManagedClientConnection managedClientConnection, long j, TimeUnit timeUnit) {
        Args.m473a(managedClientConnection instanceof ConnAdapter, "Connection class mismatch, connection not obtained from this manager");
        m973b();
        if (this.f43757a.mo2133c()) {
            Log log = this.f43757a;
            log.mo2143a("Releasing connection " + managedClientConnection);
        }
        ConnAdapter connAdapter = (ConnAdapter) managedClientConnection;
        synchronized (connAdapter) {
            if (connAdapter.f43633f != null) {
                Asserts.m467a(connAdapter.mo949d() == this, "Connection not obtained from this manager");
                try {
                    if (connAdapter.isOpen() && (this.f43760d || !connAdapter.m1102f())) {
                        if (this.f43757a.mo2133c()) {
                            this.f43757a.mo2143a("Released connection open but not reusable.");
                        }
                        connAdapter.shutdown();
                    }
                    connAdapter.mo950c();
                    synchronized (this) {
                        this.f43762f = null;
                        this.f43763g = System.currentTimeMillis();
                        if (j > 0) {
                            this.f43764h = timeUnit.toMillis(j) + this.f43763g;
                        } else {
                            this.f43764h = Long.MAX_VALUE;
                        }
                    }
                } catch (IOException e) {
                    if (this.f43757a.mo2133c()) {
                        this.f43757a.mo2135b("Exception shutting down released connection.", e);
                    }
                    connAdapter.mo950c();
                    synchronized (this) {
                        this.f43762f = null;
                        this.f43763g = System.currentTimeMillis();
                        if (j > 0) {
                            this.f43764h = timeUnit.toMillis(j) + this.f43763g;
                        } else {
                            this.f43764h = Long.MAX_VALUE;
                        }
                    }
                }
            }
        }
    }

    public SingleClientConnManager() {
        this(SchemeRegistryFactory.m977a());
    }

    /* renamed from: a */
    public void m975a(long j, TimeUnit timeUnit) {
        m973b();
        Args.m475a(timeUnit, "Time unit");
        synchronized (this) {
            if (this.f43762f == null && this.f43761e.f43629b.isOpen()) {
                if (this.f43763g <= System.currentTimeMillis() - timeUnit.toMillis(j)) {
                    try {
                        this.f43761e.m970c();
                    } catch (IOException e) {
                        this.f43757a.mo2135b("Problem closing idle connection.", e);
                    }
                }
            }
        }
    }
}
