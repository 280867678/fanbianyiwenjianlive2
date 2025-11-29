package org.apache.http.impl.conn;

import java.io.Closeable;
import java.io.IOException;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpClientConnection;
import org.apache.http.HttpHost;
import org.apache.http.config.ConnectionConfig;
import org.apache.http.config.Lookup;
import org.apache.http.config.Registry;
import org.apache.http.config.RegistryBuilder;
import org.apache.http.config.SocketConfig;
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
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;
import org.apache.http.util.LangUtils;

/* loaded from: classes3.dex */
public class BasicHttpClientConnectionManager implements HttpClientConnectionManager, Closeable {

    /* renamed from: a */
    public final Log f43643a;

    /* renamed from: b */
    public final HttpClientConnectionOperator f43644b;

    /* renamed from: c */
    public final HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> f43645c;

    /* renamed from: d */
    public ManagedHttpClientConnection f43646d;

    /* renamed from: e */
    public HttpRoute f43647e;

    /* renamed from: f */
    public Object f43648f;

    /* renamed from: g */
    public long f43649g;

    /* renamed from: h */
    public long f43650h;

    /* renamed from: i */
    public boolean f43651i;

    /* renamed from: j */
    public SocketConfig f43652j;

    /* renamed from: k */
    public ConnectionConfig f43653k;

    /* renamed from: l */
    public final AtomicBoolean f43654l;

    public BasicHttpClientConnectionManager(Lookup<ConnectionSocketFactory> lookup, HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> httpConnectionFactory, SchemePortResolver schemePortResolver, DnsResolver dnsResolver) {
        this(new DefaultHttpClientConnectionOperator(lookup, schemePortResolver, dnsResolver), httpConnectionFactory);
    }

    /* renamed from: d */
    public static Registry<ConnectionSocketFactory> m1086d() {
        return RegistryBuilder.m1873b().m1874a("http", PlainConnectionSocketFactory.m1815a()).m1874a("https", SSLConnectionSocketFactory.m1792b()).m1875a();
    }

    @Override // org.apache.http.conn.HttpClientConnectionManager
    /* renamed from: a */
    public final ConnectionRequest mo998a(final HttpRoute httpRoute, final Object obj) {
        Args.m475a(httpRoute, "Route");
        return new ConnectionRequest() { // from class: org.apache.http.impl.conn.BasicHttpClientConnectionManager.1
            @Override // org.apache.http.concurrent.Cancellable
            public boolean cancel() {
                return false;
            }

            @Override // org.apache.http.conn.ConnectionRequest
            public HttpClientConnection get(long j, TimeUnit timeUnit) {
                return BasicHttpClientConnectionManager.this.m1088b(httpRoute, obj);
            }
        };
    }

    @Override // org.apache.http.conn.HttpClientConnectionManager
    /* renamed from: a */
    public void mo1004a(HttpClientConnection httpClientConnection, HttpRoute httpRoute, HttpContext httpContext) throws IOException {
    }

    /* renamed from: b */
    public final void m1089b() {
        if (this.f43646d != null && System.currentTimeMillis() >= this.f43650h) {
            if (this.f43643a.mo2133c()) {
                Log log = this.f43643a;
                log.mo2143a("Connection expired @ " + new Date(this.f43650h));
            }
            m1087c();
        }
    }

    /* renamed from: c */
    public final synchronized void m1087c() {
        if (this.f43646d != null) {
            this.f43643a.mo2143a("Closing connection");
            try {
                this.f43646d.close();
            } catch (IOException e) {
                if (this.f43643a.mo2133c()) {
                    this.f43643a.mo2135b("I/O exception closing connection", e);
                }
            }
            this.f43646d = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f43654l.compareAndSet(false, true)) {
            m1087c();
        }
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
        close();
    }

    public BasicHttpClientConnectionManager(HttpClientConnectionOperator httpClientConnectionOperator, HttpConnectionFactory<HttpRoute, ManagedHttpClientConnection> httpConnectionFactory) {
        this.f43643a = LogFactory.m2191c(BasicHttpClientConnectionManager.class);
        Args.m475a(httpClientConnectionOperator, "Connection operator");
        this.f43644b = httpClientConnectionOperator;
        this.f43645c = httpConnectionFactory == null ? ManagedHttpClientConnectionFactory.f43727b : httpConnectionFactory;
        this.f43650h = Long.MAX_VALUE;
        this.f43652j = SocketConfig.f42807a;
        this.f43653k = ConnectionConfig.f42787a;
        this.f43654l = new AtomicBoolean(false);
    }

    @Override // org.apache.http.conn.HttpClientConnectionManager
    /* renamed from: a */
    public synchronized void mo1006a(HttpClientConnection httpClientConnection, Object obj, long j, TimeUnit timeUnit) {
        String str;
        Args.m475a(httpClientConnection, "Connection");
        Asserts.m467a(httpClientConnection == this.f43646d, "Connection not obtained from this manager");
        if (this.f43643a.mo2133c()) {
            this.f43643a.mo2143a("Releasing connection " + httpClientConnection);
        }
        if (!this.f43654l.get()) {
            this.f43649g = System.currentTimeMillis();
            if (!this.f43646d.isOpen()) {
                this.f43646d = null;
                this.f43647e = null;
                this.f43646d = null;
                this.f43650h = Long.MAX_VALUE;
            } else {
                this.f43648f = obj;
                this.f43646d.setSocketTimeout(0);
                if (this.f43643a.mo2133c()) {
                    if (j > 0) {
                        str = "for " + j + " " + timeUnit;
                    } else {
                        str = "indefinitely";
                    }
                    this.f43643a.mo2143a("Connection can be kept alive " + str);
                }
                if (j > 0) {
                    this.f43650h = this.f43649g + timeUnit.toMillis(j);
                } else {
                    this.f43650h = Long.MAX_VALUE;
                }
            }
            this.f43651i = false;
        }
    }

    /* renamed from: b */
    public synchronized HttpClientConnection m1088b(HttpRoute httpRoute, Object obj) {
        boolean z = false;
        Asserts.m467a(!this.f43654l.get(), "Connection manager has been shut down");
        if (this.f43643a.mo2133c()) {
            Log log = this.f43643a;
            log.mo2143a("Get connection for route " + httpRoute);
        }
        if (!this.f43651i) {
            z = true;
        }
        Asserts.m467a(z, "Connection is still allocated");
        if (!LangUtils.m430a(this.f43647e, httpRoute) || !LangUtils.m430a(this.f43648f, obj)) {
            m1087c();
        }
        this.f43647e = httpRoute;
        this.f43648f = obj;
        m1089b();
        if (this.f43646d == null) {
            this.f43646d = this.f43645c.mo1020a(httpRoute, this.f43653k);
        }
        this.f43646d.setSocketTimeout(this.f43652j.m1869e());
        this.f43651i = true;
        return this.f43646d;
    }

    public BasicHttpClientConnectionManager() {
        this(m1086d(), null, null, null);
    }

    @Override // org.apache.http.conn.HttpClientConnectionManager
    /* renamed from: b */
    public void mo993b(HttpClientConnection httpClientConnection, HttpRoute httpRoute, HttpContext httpContext) throws IOException {
        Args.m475a(httpClientConnection, "Connection");
        Args.m475a(httpRoute, "HTTP route");
        Asserts.m467a(httpClientConnection == this.f43646d, "Connection not obtained from this manager");
        this.f43644b.mo1057a(this.f43646d, httpRoute.mo1830e(), httpContext);
    }

    @Override // org.apache.http.conn.HttpClientConnectionManager
    /* renamed from: b */
    public synchronized void mo994b(long j, TimeUnit timeUnit) {
        Args.m475a(timeUnit, "Time unit");
        if (!this.f43654l.get()) {
            if (!this.f43651i) {
                long millis = timeUnit.toMillis(j);
                if (millis < 0) {
                    millis = 0;
                }
                if (this.f43649g <= System.currentTimeMillis() - millis) {
                    m1087c();
                }
            }
        }
    }

    @Override // org.apache.http.conn.HttpClientConnectionManager
    /* renamed from: a */
    public void mo1005a(HttpClientConnection httpClientConnection, HttpRoute httpRoute, int i, HttpContext httpContext) throws IOException {
        HttpHost httpHost;
        Args.m475a(httpClientConnection, "Connection");
        Args.m475a(httpRoute, "HTTP route");
        Asserts.m467a(httpClientConnection == this.f43646d, "Connection not obtained from this manager");
        if (httpRoute.mo1831d() != null) {
            httpHost = httpRoute.mo1831d();
        } else {
            httpHost = httpRoute.mo1830e();
        }
        this.f43644b.mo1058a(this.f43646d, httpHost, httpRoute.m1842g(), i, this.f43652j, httpContext);
    }

    @Override // org.apache.http.conn.HttpClientConnectionManager
    /* renamed from: a */
    public synchronized void mo1009a() {
        if (!this.f43654l.get()) {
            if (!this.f43651i) {
                m1089b();
            }
        }
    }
}
