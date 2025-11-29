package org.apache.http.impl.conn;

import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.io.Closeable;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpClientConnection;
import org.apache.http.HttpHost;
import org.apache.http.config.ConnectionConfig;
import org.apache.http.config.Registry;
import org.apache.http.config.RegistryBuilder;
import org.apache.http.config.SocketConfig;
import org.apache.http.conn.ConnectionPoolTimeoutException;
import org.apache.http.conn.ConnectionRequest;
import org.apache.http.conn.DnsResolver;
import org.apache.http.conn.HttpClientConnectionManager;
import org.apache.http.conn.HttpClientConnectionOperator;
import org.apache.http.conn.HttpConnectionFactory;
import org.apache.http.conn.ManagedHttpClientConnection;
import org.apache.http.conn.SchemePortResolver;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.socket.ConnectionSocketFactory;
import org.apache.http.conn.socket.PlainConnectionSocketFactory;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.pool.ConnFactory;
import org.apache.http.pool.ConnPoolControl;
import org.apache.http.pool.PoolStats;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

/* loaded from: classes3.dex */
public class PoolingHttpClientConnectionManager implements HttpClientConnectionManager, ConnPoolControl<HttpRoute>, Closeable {

    /* renamed from: a */
    public final Log f43741a;

    /* renamed from: b */
    public final ConfigData f43742b;

    /* renamed from: c */
    public final CPool f43743c;

    /* renamed from: d */
    public final HttpClientConnectionOperator f43744d;

    /* renamed from: e */
    public final AtomicBoolean f43745e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class ConfigData {

        /* renamed from: a */
        public final Map<HttpHost, SocketConfig> f43748a = new ConcurrentHashMap();

        /* renamed from: b */
        public final Map<HttpHost, ConnectionConfig> f43749b = new ConcurrentHashMap();

        /* renamed from: c */
        public volatile SocketConfig f43750c;

        /* renamed from: d */
        public volatile ConnectionConfig f43751d;

        /* renamed from: a */
        public void m985a(SocketConfig socketConfig) {
            this.f43750c = socketConfig;
        }

        /* renamed from: b */
        public SocketConfig m984b() {
            return this.f43750c;
        }

        /* renamed from: a */
        public ConnectionConfig m988a() {
            return this.f43751d;
        }

        /* renamed from: b */
        public SocketConfig m983b(HttpHost httpHost) {
            return this.f43748a.get(httpHost);
        }

        /* renamed from: a */
        public void m986a(ConnectionConfig connectionConfig) {
            this.f43751d = connectionConfig;
        }

        /* renamed from: a */
        public ConnectionConfig m987a(HttpHost httpHost) {
            return this.f43749b.get(httpHost);
        }
    }

    /* loaded from: classes3.dex */
    static class InternalConnectionFactory implements ConnFactory<HttpRoute, ManagedHttpClientConnection> {

        /* renamed from: a */
        public final ConfigData f43752a;

        /* renamed from: b */
        public final HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> f43753b;

        public InternalConnectionFactory(ConfigData configData, HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> httpConnectionFactory) {
            this.f43752a = configData == null ? new ConfigData() : configData;
            this.f43753b = httpConnectionFactory == null ? ManagedHttpClientConnectionFactory.f43727b : httpConnectionFactory;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public ManagedHttpClientConnection mo577a(HttpRoute httpRoute) throws IOException {
            ConnectionConfig a = httpRoute.mo1831d() != null ? this.f43752a.m987a(httpRoute.mo1831d()) : null;
            if (a == null) {
                a = this.f43752a.m987a(httpRoute.mo1830e());
            }
            if (a == null) {
                a = this.f43752a.m988a();
            }
            if (a == null) {
                a = ConnectionConfig.f42787a;
            }
            return this.f43753b.mo1020a(httpRoute, a);
        }
    }

    public PoolingHttpClientConnectionManager() {
        this(m995b());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        shutdown();
    }

    /* renamed from: e */
    public void m990e(int i) {
        this.f43743c.m591b(i);
    }

    /* renamed from: f */
    public void m989f(int i) {
        this.f43743c.m586c(i);
    }

    public void finalize() throws Throwable {
        try {
            shutdown();
        } finally {
            super.finalize();
        }
    }

    @Override // org.apache.http.conn.HttpClientConnectionManager
    public void shutdown() {
        if (this.f43745e.compareAndSet(false, true)) {
            this.f43741a.mo2143a("Connection manager is shutting down");
            try {
                this.f43743c.m578f();
            } catch (IOException e) {
                this.f43741a.mo2135b("I/O exception shutting down connection manager", e);
            }
            this.f43741a.mo2143a("Connection manager shut down");
        }
    }

    public PoolingHttpClientConnectionManager(Registry<ConnectionSocketFactory> registry) {
        this(registry, null, null);
    }

    /* renamed from: b */
    public static Registry<ConnectionSocketFactory> m995b() {
        return RegistryBuilder.m1873b().m1874a("http", PlainConnectionSocketFactory.m1815a()).m1874a("https", SSLConnectionSocketFactory.m1792b()).m1875a();
    }

    public PoolingHttpClientConnectionManager(Registry<ConnectionSocketFactory> registry, HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> httpConnectionFactory, DnsResolver dnsResolver) {
        this(registry, httpConnectionFactory, null, dnsResolver, -1L, TimeUnit.MILLISECONDS);
    }

    /* renamed from: a */
    public final String m1000a(HttpRoute httpRoute) {
        StringBuilder sb = new StringBuilder();
        PoolStats c = this.f43743c.m587c();
        PoolStats d = this.f43743c.m581d((CPool) httpRoute);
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
    public final String m991b(HttpRoute httpRoute, Object obj) {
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

    public PoolingHttpClientConnectionManager(Registry<ConnectionSocketFactory> registry, HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> httpConnectionFactory, SchemePortResolver schemePortResolver, DnsResolver dnsResolver, long j, TimeUnit timeUnit) {
        this(new DefaultHttpClientConnectionOperator(registry, schemePortResolver, dnsResolver), httpConnectionFactory, j, timeUnit);
    }

    public PoolingHttpClientConnectionManager(HttpClientConnectionOperator httpClientConnectionOperator, HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> httpConnectionFactory, long j, TimeUnit timeUnit) {
        this.f43741a = LogFactory.m2191c(PoolingHttpClientConnectionManager.class);
        this.f43742b = new ConfigData();
        this.f43743c = new CPool(new InternalConnectionFactory(this.f43742b, httpConnectionFactory), 2, 20, j, timeUnit);
        this.f43743c.m586c(GSYVideoView.CHANGE_DELAY_TIME);
        Args.m475a(httpClientConnectionOperator, "HttpClientConnectionOperator");
        this.f43744d = httpClientConnectionOperator;
        this.f43745e = new AtomicBoolean(false);
    }

    @Override // org.apache.http.conn.HttpClientConnectionManager
    /* renamed from: b */
    public void mo993b(HttpClientConnection httpClientConnection, HttpRoute httpRoute, HttpContext httpContext) throws IOException {
        ManagedHttpClientConnection b;
        Args.m475a(httpClientConnection, "Managed Connection");
        Args.m475a(httpRoute, "HTTP route");
        synchronized (httpClientConnection) {
            b = CPoolProxy.m1075b(httpClientConnection).m570b();
        }
        this.f43744d.mo1057a(b, httpRoute.mo1830e(), httpContext);
    }

    /* renamed from: a */
    public final String m997a(CPoolEntry cPoolEntry) {
        StringBuilder sb = new StringBuilder();
        sb.append("[id: ");
        sb.append(cPoolEntry.m568d());
        sb.append("]");
        sb.append("[route: ");
        sb.append(cPoolEntry.m567e());
        sb.append("]");
        Object f = cPoolEntry.m566f();
        if (f != null) {
            sb.append("[state: ");
            sb.append(f);
            sb.append("]");
        }
        return sb.toString();
    }

    @Override // org.apache.http.conn.HttpClientConnectionManager
    /* renamed from: b */
    public void mo994b(long j, TimeUnit timeUnit) {
        if (this.f43741a.mo2133c()) {
            Log log = this.f43741a;
            log.mo2143a("Closing connections idle longer than " + j + " " + timeUnit);
        }
        this.f43743c.m602a(j, timeUnit);
    }

    /* renamed from: a */
    public final SocketConfig m1003a(HttpHost httpHost) {
        SocketConfig b = this.f43742b.m983b(httpHost);
        if (b == null) {
            b = this.f43742b.m984b();
        }
        return b == null ? SocketConfig.f42807a : b;
    }

    /* renamed from: b  reason: avoid collision after fix types in other method */
    public int mo575b(HttpRoute httpRoute) {
        return this.f43743c.mo575b((CPool) httpRoute);
    }

    @Override // org.apache.http.conn.HttpClientConnectionManager
    /* renamed from: a */
    public ConnectionRequest mo998a(final HttpRoute httpRoute, Object obj) {
        Args.m475a(httpRoute, "HTTP route");
        if (this.f43741a.mo2133c()) {
            Log log = this.f43741a;
            log.mo2143a("Connection request: " + m991b(httpRoute, obj) + m1000a(httpRoute));
        }
        final Future<CPoolEntry> a = this.f43743c.m598a(httpRoute, obj, null);
        return new ConnectionRequest() { // from class: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.1
            @Override // org.apache.http.concurrent.Cancellable
            public boolean cancel() {
                return a.cancel(true);
            }

            @Override // org.apache.http.conn.ConnectionRequest
            public HttpClientConnection get(long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, ConnectionPoolTimeoutException {
                HttpHost httpHost;
                HttpClientConnection a2 = PoolingHttpClientConnectionManager.this.m1007a(a, j, timeUnit);
                if (a2.isOpen()) {
                    if (httpRoute.mo1831d() != null) {
                        httpHost = httpRoute.mo1831d();
                    } else {
                        httpHost = httpRoute.mo1830e();
                    }
                    a2.setSocketTimeout(PoolingHttpClientConnectionManager.this.m1003a(httpHost).m1869e());
                }
                return a2;
            }
        };
    }

    /* renamed from: a */
    public HttpClientConnection m1007a(Future<CPoolEntry> future, long j, TimeUnit timeUnit) throws InterruptedException, ExecutionException, ConnectionPoolTimeoutException {
        try {
            CPoolEntry cPoolEntry = future.get(j, timeUnit);
            if (cPoolEntry == null || future.isCancelled()) {
                throw new ExecutionException(new CancellationException("Operation cancelled"));
            }
            Asserts.m467a(cPoolEntry.m570b() != null, "Pool entry with no connection");
            if (this.f43741a.mo2133c()) {
                Log log = this.f43741a;
                log.mo2143a("Connection leased: " + m997a(cPoolEntry) + m1000a(cPoolEntry.m567e()));
            }
            return CPoolProxy.m1077a(cPoolEntry);
        } catch (TimeoutException unused) {
            throw new ConnectionPoolTimeoutException("Timeout waiting for connection from pool");
        }
    }

    @Override // org.apache.http.conn.HttpClientConnectionManager
    /* renamed from: a */
    public void mo1006a(HttpClientConnection httpClientConnection, Object obj, long j, TimeUnit timeUnit) {
        String str;
        Args.m475a(httpClientConnection, "Managed connection");
        synchronized (httpClientConnection) {
            CPoolEntry a = CPoolProxy.m1078a(httpClientConnection);
            if (a != null) {
                ManagedHttpClientConnection b = a.m570b();
                boolean z = true;
                if (b.isOpen()) {
                    if (timeUnit == null) {
                        timeUnit = TimeUnit.MILLISECONDS;
                    }
                    a.m571a(obj);
                    a.m572a(j, timeUnit);
                    if (this.f43741a.mo2133c()) {
                        if (j > 0) {
                            str = "for " + (timeUnit.toMillis(j) / 1000.0d) + " seconds";
                        } else {
                            str = "indefinitely";
                        }
                        this.f43741a.mo2143a("Connection " + m997a(a) + " can be kept alive " + str);
                    }
                    b.setSocketTimeout(0);
                }
                CPool cPool = this.f43743c;
                if (!b.isOpen() || !a.m1082j()) {
                    z = false;
                }
                cPool.m594a((CPool) a, z);
                if (this.f43741a.mo2133c()) {
                    this.f43741a.mo2143a("Connection released: " + m997a(a) + m1000a(a.m567e()));
                }
            }
        }
    }

    @Override // org.apache.http.conn.HttpClientConnectionManager
    /* renamed from: a */
    public void mo1005a(HttpClientConnection httpClientConnection, HttpRoute httpRoute, int i, HttpContext httpContext) throws IOException {
        ManagedHttpClientConnection b;
        HttpHost httpHost;
        Args.m475a(httpClientConnection, "Managed Connection");
        Args.m475a(httpRoute, "HTTP route");
        synchronized (httpClientConnection) {
            b = CPoolProxy.m1075b(httpClientConnection).m570b();
        }
        if (httpRoute.mo1831d() != null) {
            httpHost = httpRoute.mo1831d();
        } else {
            httpHost = httpRoute.mo1830e();
        }
        HttpHost httpHost2 = httpHost;
        this.f43744d.mo1058a(b, httpHost2, httpRoute.m1842g(), i, m1003a(httpHost2), httpContext);
    }

    @Override // org.apache.http.conn.HttpClientConnectionManager
    /* renamed from: a */
    public void mo1004a(HttpClientConnection httpClientConnection, HttpRoute httpRoute, HttpContext httpContext) throws IOException {
        Args.m475a(httpClientConnection, "Managed Connection");
        Args.m475a(httpRoute, "HTTP route");
        synchronized (httpClientConnection) {
            CPoolProxy.m1075b(httpClientConnection).m1081k();
        }
    }

    @Override // org.apache.http.conn.HttpClientConnectionManager
    /* renamed from: a */
    public void mo1009a() {
        this.f43741a.mo2143a("Closing expired connections");
        this.f43743c.m592b();
    }

    /* renamed from: a */
    public void m1008a(int i) {
        this.f43743c.m603a(i);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo576a(HttpRoute httpRoute, int i) {
        this.f43743c.mo576a((CPool) httpRoute, i);
    }

    /* renamed from: a */
    public void m1001a(SocketConfig socketConfig) {
        this.f43742b.m985a(socketConfig);
    }

    /* renamed from: a */
    public void m1002a(ConnectionConfig connectionConfig) {
        this.f43742b.m986a(connectionConfig);
    }
}
