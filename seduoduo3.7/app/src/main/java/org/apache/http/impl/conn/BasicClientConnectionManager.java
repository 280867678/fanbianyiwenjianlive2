package org.apache.http.impl.conn;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpClientConnection;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.ClientConnectionOperator;
import org.apache.http.conn.ClientConnectionRequest;
import org.apache.http.conn.ManagedClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

@Deprecated
/* loaded from: classes3.dex */
public class BasicClientConnectionManager implements ClientConnectionManager {

    /* renamed from: a */
    public static final AtomicLong f43634a = new AtomicLong();

    /* renamed from: b */
    public final Log f43635b;

    /* renamed from: c */
    public final SchemeRegistry f43636c;

    /* renamed from: d */
    public final ClientConnectionOperator f43637d;

    /* renamed from: e */
    public HttpPoolEntry f43638e;

    /* renamed from: f */
    public ManagedClientConnectionImpl f43639f;

    /* renamed from: g */
    public volatile boolean f43640g;

    public BasicClientConnectionManager(SchemeRegistry schemeRegistry) {
        this.f43635b = LogFactory.m2191c(BasicClientConnectionManager.class);
        Args.m475a(schemeRegistry, "Scheme registry");
        this.f43636c = schemeRegistry;
        this.f43637d = m1092a(schemeRegistry);
    }

    @Override // org.apache.http.conn.ClientConnectionManager
    /* renamed from: a */
    public SchemeRegistry mo914a() {
        return this.f43636c;
    }

    /* renamed from: b */
    public final void m1091b() {
        Asserts.m467a(!this.f43640g, "Connection manager has been shut down");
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
        synchronized (this) {
            this.f43640g = true;
            if (this.f43638e != null) {
                this.f43638e.mo574a();
            }
            this.f43638e = null;
            this.f43639f = null;
        }
    }

    /* renamed from: a */
    public ClientConnectionOperator m1092a(SchemeRegistry schemeRegistry) {
        return new DefaultClientConnectionOperator(schemeRegistry);
    }

    /* renamed from: b */
    public ManagedClientConnection m1090b(HttpRoute httpRoute, Object obj) {
        ManagedClientConnectionImpl managedClientConnectionImpl;
        Args.m475a(httpRoute, "Route");
        synchronized (this) {
            m1091b();
            if (this.f43635b.mo2133c()) {
                Log log = this.f43635b;
                log.mo2143a("Get connection for route " + httpRoute);
            }
            Asserts.m467a(this.f43639f == null, "Invalid use of BasicClientConnManager: connection still allocated.\nMake sure to release the connection before allocating another one.");
            if (this.f43638e != null && !this.f43638e.m1048j().equals(httpRoute)) {
                this.f43638e.mo574a();
                this.f43638e = null;
            }
            if (this.f43638e == null) {
                this.f43638e = new HttpPoolEntry(this.f43635b, Long.toString(f43634a.getAndIncrement()), httpRoute, this.f43637d.mo1064a(), 0L, TimeUnit.MILLISECONDS);
            }
            if (this.f43638e.mo573a(System.currentTimeMillis())) {
                this.f43638e.mo574a();
                this.f43638e.m1047k().m1827h();
            }
            this.f43639f = new ManagedClientConnectionImpl(this, this.f43637d, this.f43638e);
            managedClientConnectionImpl = this.f43639f;
        }
        return managedClientConnectionImpl;
    }

    @Override // org.apache.http.conn.ClientConnectionManager
    /* renamed from: a */
    public final ClientConnectionRequest mo911a(final HttpRoute httpRoute, final Object obj) {
        return new ClientConnectionRequest() { // from class: org.apache.http.impl.conn.BasicClientConnectionManager.1
            @Override // org.apache.http.conn.ClientConnectionRequest
            /* renamed from: a */
            public ManagedClientConnection mo906a(long j, TimeUnit timeUnit) {
                return BasicClientConnectionManager.this.m1090b(httpRoute, obj);
            }

            @Override // org.apache.http.conn.ClientConnectionRequest
            /* renamed from: a */
            public void mo907a() {
            }
        };
    }

    /* renamed from: a */
    public final void m1093a(HttpClientConnection httpClientConnection) {
        try {
            httpClientConnection.shutdown();
        } catch (IOException e) {
            if (this.f43635b.mo2133c()) {
                this.f43635b.mo2135b("I/O exception shutting down connection", e);
            }
        }
    }

    public BasicClientConnectionManager() {
        this(SchemeRegistryFactory.m977a());
    }

    /* JADX WARN: Type inference failed for: r5v6, types: [org.apache.http.impl.conn.ManagedClientConnectionImpl, org.apache.http.impl.conn.HttpPoolEntry] */
    @Override // org.apache.http.conn.ClientConnectionManager
    /* renamed from: a */
    public void mo912a(ManagedClientConnection managedClientConnection, long j, TimeUnit timeUnit) {
        String str;
        Args.m473a(managedClientConnection instanceof ManagedClientConnectionImpl, "Connection class mismatch, connection not obtained from this manager");
        ManagedClientConnectionImpl managedClientConnectionImpl = (ManagedClientConnectionImpl) managedClientConnection;
        synchronized (managedClientConnectionImpl) {
            if (this.f43635b.mo2133c()) {
                this.f43635b.mo2143a("Releasing connection " + managedClientConnection);
            }
            if (managedClientConnectionImpl.m1024h() != null) {
                Asserts.m467a(managedClientConnectionImpl.m1025g() == this, "Connection not obtained from this manager");
                synchronized (this) {
                    if (this.f43640g) {
                        m1093a(managedClientConnectionImpl);
                        return;
                    }
                    try {
                        if (managedClientConnectionImpl.isOpen() && !managedClientConnectionImpl.m1023i()) {
                            m1093a(managedClientConnectionImpl);
                        }
                        if (managedClientConnectionImpl.m1023i()) {
                            this.f43638e.m572a(j, timeUnit != null ? timeUnit : TimeUnit.MILLISECONDS);
                            if (this.f43635b.mo2133c()) {
                                if (j > 0) {
                                    str = "for " + j + " " + timeUnit;
                                } else {
                                    str = "indefinitely";
                                }
                                this.f43635b.mo2143a("Connection can be kept alive " + str);
                            }
                        }
                    } finally {
                        managedClientConnectionImpl.m1030c();
                        this.f43639f = null;
                        if (this.f43638e.mo564h()) {
                            this.f43638e = null;
                        }
                    }
                }
            }
        }
    }
}
