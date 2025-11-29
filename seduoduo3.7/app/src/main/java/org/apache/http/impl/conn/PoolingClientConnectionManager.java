package org.apache.http.impl.conn;

import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.ClientConnectionOperator;
import org.apache.http.conn.ClientConnectionRequest;
import org.apache.http.conn.ConnectionPoolTimeoutException;
import org.apache.http.conn.DnsResolver;
import org.apache.http.conn.ManagedClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.pool.ConnPoolControl;
import org.apache.http.pool.PoolStats;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

@Deprecated
/* loaded from: classes3.dex */
public class PoolingClientConnectionManager implements ClientConnectionManager, ConnPoolControl<HttpRoute> {

    /* renamed from: a */
    public final Log f43735a;

    /* renamed from: b */
    public final SchemeRegistry f43736b;

    /* renamed from: c */
    public final HttpConnPool f43737c;

    /* renamed from: d */
    public final ClientConnectionOperator f43738d;

    /* renamed from: e */
    public final DnsResolver f43739e;

    public PoolingClientConnectionManager(SchemeRegistry schemeRegistry) {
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
        this.f43735a.mo2143a("Connection manager is shutting down");
        try {
            this.f43737c.m578f();
        } catch (IOException e) {
            this.f43735a.mo2135b("I/O exception shutting down connection manager", e);
        }
        this.f43735a.mo2143a("Connection manager shut down");
    }

    public PoolingClientConnectionManager() {
        this(SchemeRegistryFactory.m977a());
    }

    /* renamed from: a */
    public ClientConnectionOperator m1014a(SchemeRegistry schemeRegistry) {
        return new DefaultClientConnectionOperator(schemeRegistry, this.f43739e);
    }

    /* renamed from: b */
    public final String m1010b(HttpRoute httpRoute, Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append("[route: ");
        sb.append(httpRoute);
        sb.append("]");
        if (obj != null) {
            sb.append("[state: ");
            sb.append(obj);
            sb.append("]");
        }
        return sb.toString();
    }

    public PoolingClientConnectionManager(SchemeRegistry schemeRegistry, long j, TimeUnit timeUnit) {
        this(schemeRegistry, j, timeUnit, new SystemDefaultDnsResolver());
    }

    @Override // org.apache.http.conn.ClientConnectionManager
    /* renamed from: a */
    public SchemeRegistry mo914a() {
        return this.f43736b;
    }

    public PoolingClientConnectionManager(SchemeRegistry schemeRegistry, long j, TimeUnit timeUnit, DnsResolver dnsResolver) {
        this.f43735a = LogFactory.m2191c(PoolingClientConnectionManager.class);
        Args.m475a(schemeRegistry, "Scheme registry");
        Args.m475a(dnsResolver, "DNS resolver");
        this.f43736b = schemeRegistry;
        this.f43739e = dnsResolver;
        this.f43738d = m1014a(schemeRegistry);
        this.f43737c = new HttpConnPool(this.f43735a, this.f43738d, 2, 20, j, timeUnit);
    }

    /* renamed from: a */
    public final String m1016a(HttpRoute httpRoute) {
        StringBuilder sb = new StringBuilder();
        PoolStats c = this.f43737c.m587c();
        PoolStats d = this.f43737c.m581d((HttpConnPool) httpRoute);
        sb.append("[total kept alive: ");
        sb.append(c.m562b());
        sb.append("; ");
        sb.append("route allocated: ");
        sb.append(d.m561c() + d.m562b());
        sb.append(" of ");
        sb.append(d.m560d());
        sb.append("; ");
        sb.append("total allocated: ");
        sb.append(c.m561c() + c.m562b());
        sb.append(" of ");
        sb.append(c.m560d());
        sb.append("]");
        return sb.toString();
    }

    /* renamed from: b */
    public void m1012b(int i) {
        this.f43737c.m591b(i);
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    public int mo575b(HttpRoute httpRoute) {
        return this.f43737c.mo575b((HttpConnPool) httpRoute);
    }

    /* renamed from: a */
    public final String m1013a(HttpPoolEntry httpPoolEntry) {
        StringBuilder sb = new StringBuilder();
        sb.append("[id: ");
        sb.append(httpPoolEntry.m568d());
        sb.append("]");
        sb.append("[route: ");
        sb.append(httpPoolEntry.m567e());
        sb.append("]");
        Object f = httpPoolEntry.m566f();
        if (f != null) {
            sb.append("[state: ");
            sb.append(f);
            sb.append("]");
        }
        return sb.toString();
    }

    @Override // org.apache.http.conn.ClientConnectionManager
    /* renamed from: a */
    public ClientConnectionRequest mo911a(HttpRoute httpRoute, Object obj) {
        Args.m475a(httpRoute, "HTTP route");
        if (this.f43735a.mo2133c()) {
            Log log = this.f43735a;
            log.mo2143a("Connection request: " + m1010b(httpRoute, obj) + m1016a(httpRoute));
        }
        final Future<HttpPoolEntry> b = this.f43737c.m590b(httpRoute, obj);
        return new ClientConnectionRequest() { // from class: org.apache.http.impl.conn.PoolingClientConnectionManager.1
            @Override // org.apache.http.conn.ClientConnectionRequest
            /* renamed from: a */
            public void mo907a() {
                b.cancel(true);
            }

            @Override // org.apache.http.conn.ClientConnectionRequest
            /* renamed from: a */
            public ManagedClientConnection mo906a(long j, TimeUnit timeUnit) throws InterruptedException, ConnectionPoolTimeoutException {
                return PoolingClientConnectionManager.this.m1017a(b, j, timeUnit);
            }
        };
    }

    /* renamed from: a */
    public ManagedClientConnection m1017a(Future<HttpPoolEntry> future, long j, TimeUnit timeUnit) throws InterruptedException, ConnectionPoolTimeoutException {
        try {
            HttpPoolEntry httpPoolEntry = future.get(j, timeUnit);
            if (httpPoolEntry == null || future.isCancelled()) {
                throw new InterruptedException();
            }
            Asserts.m467a(httpPoolEntry.m570b() != null, "Pool entry with no connection");
            if (this.f43735a.mo2133c()) {
                Log log = this.f43735a;
                log.mo2143a("Connection leased: " + m1013a(httpPoolEntry) + m1016a(httpPoolEntry.m567e()));
            }
            return new ManagedClientConnectionImpl(this, this.f43738d, httpPoolEntry);
        } catch (ExecutionException e) {
            e = e;
            Throwable cause = e.getCause();
            if (cause != null) {
                e = cause;
            }
            this.f43735a.mo2142a("Unexpected exception leasing connection from pool", e);
            throw new InterruptedException();
        } catch (TimeoutException unused) {
            throw new ConnectionPoolTimeoutException("Timeout waiting for connection from pool");
        }
    }

    @Override // org.apache.http.conn.ClientConnectionManager
    /* renamed from: a */
    public void mo912a(ManagedClientConnection managedClientConnection, long j, TimeUnit timeUnit) {
        String str;
        Args.m473a(managedClientConnection instanceof ManagedClientConnectionImpl, "Connection class mismatch, connection not obtained from this manager");
        ManagedClientConnectionImpl managedClientConnectionImpl = (ManagedClientConnectionImpl) managedClientConnection;
        Asserts.m467a(managedClientConnectionImpl.m1025g() == this, "Connection not obtained from this manager");
        synchronized (managedClientConnectionImpl) {
            HttpPoolEntry c = managedClientConnectionImpl.m1030c();
            if (c != null) {
                if (managedClientConnectionImpl.isOpen() && !managedClientConnectionImpl.m1023i()) {
                    try {
                        managedClientConnectionImpl.shutdown();
                    } catch (IOException e) {
                        if (this.f43735a.mo2133c()) {
                            this.f43735a.mo2135b("I/O exception shutting down released connection", e);
                        }
                    }
                }
                if (managedClientConnectionImpl.m1023i()) {
                    c.m572a(j, timeUnit != null ? timeUnit : TimeUnit.MILLISECONDS);
                    if (this.f43735a.mo2133c()) {
                        if (j > 0) {
                            str = "for " + j + " " + timeUnit;
                        } else {
                            str = "indefinitely";
                        }
                        this.f43735a.mo2143a("Connection " + m1013a(c) + " can be kept alive " + str);
                    }
                }
                this.f43737c.m594a((HttpConnPool) c, managedClientConnectionImpl.m1023i());
                if (this.f43735a.mo2133c()) {
                    this.f43735a.mo2143a("Connection released: " + m1013a(c) + m1016a(c.m567e()));
                }
            }
        }
    }

    /* renamed from: a */
    public void m1018a(int i) {
        this.f43737c.m603a(i);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo576a(HttpRoute httpRoute, int i) {
        this.f43737c.mo576a((HttpConnPool) httpRoute, i);
    }
}
