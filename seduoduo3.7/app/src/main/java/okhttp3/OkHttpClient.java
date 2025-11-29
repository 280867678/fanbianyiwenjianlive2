package okhttp3;

import de.robv.android.xposed.callbacks.XCallback;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.cache.InternalCache;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealConnectionPool;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.proxy.NullProxySelector;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;

/* loaded from: classes3.dex */
public class OkHttpClient implements Cloneable, Call.Factory, WebSocket.Factory {

    /* renamed from: a */
    public static final List<Protocol> f41553a = Util.m3047a(Protocol.HTTP_2, Protocol.HTTP_1_1);

    /* renamed from: b */
    public static final List<ConnectionSpec> f41554b = Util.m3047a(ConnectionSpec.f41463d, ConnectionSpec.f41465f);

    /* renamed from: A */
    public final int f41555A;

    /* renamed from: B */
    public final int f41556B;

    /* renamed from: C */
    public final int f41557C;

    /* renamed from: D */
    public final int f41558D;

    /* renamed from: c */
    public final Dispatcher f41559c;

    /* renamed from: d */
    public final Proxy f41560d;

    /* renamed from: e */
    public final List<Protocol> f41561e;

    /* renamed from: f */
    public final List<ConnectionSpec> f41562f;

    /* renamed from: g */
    public final List<Interceptor> f41563g;

    /* renamed from: h */
    public final List<Interceptor> f41564h;

    /* renamed from: i */
    public final EventListener.Factory f41565i;

    /* renamed from: j */
    public final ProxySelector f41566j;

    /* renamed from: k */
    public final CookieJar f41567k;

    /* renamed from: l */
    public final Cache f41568l;

    /* renamed from: m */
    public final InternalCache f41569m;

    /* renamed from: n */
    public final SocketFactory f41570n;

    /* renamed from: o */
    public final SSLSocketFactory f41571o;

    /* renamed from: p */
    public final CertificateChainCleaner f41572p;

    /* renamed from: q */
    public final HostnameVerifier f41573q;

    /* renamed from: r */
    public final CertificatePinner f41574r;

    /* renamed from: s */
    public final Authenticator f41575s;

    /* renamed from: t */
    public final Authenticator f41576t;

    /* renamed from: u */
    public final ConnectionPool f41577u;

    /* renamed from: v */
    public final Dns f41578v;

    /* renamed from: w */
    public final boolean f41579w;

    /* renamed from: x */
    public final boolean f41580x;

    /* renamed from: y */
    public final boolean f41581y;

    /* renamed from: z */
    public final int f41582z;

    /* loaded from: classes3.dex */
    public static final class Builder {

        /* renamed from: A */
        public int f41583A;

        /* renamed from: B */
        public int f41584B;

        /* renamed from: a */
        public Dispatcher f41585a;

        /* renamed from: b */
        public Proxy f41586b;

        /* renamed from: c */
        public List<Protocol> f41587c;

        /* renamed from: d */
        public List<ConnectionSpec> f41588d;

        /* renamed from: e */
        public final List<Interceptor> f41589e;

        /* renamed from: f */
        public final List<Interceptor> f41590f;

        /* renamed from: g */
        public EventListener.Factory f41591g;

        /* renamed from: h */
        public ProxySelector f41592h;

        /* renamed from: i */
        public CookieJar f41593i;

        /* renamed from: j */
        public Cache f41594j;

        /* renamed from: k */
        public InternalCache f41595k;

        /* renamed from: l */
        public SocketFactory f41596l;

        /* renamed from: m */
        public SSLSocketFactory f41597m;

        /* renamed from: n */
        public CertificateChainCleaner f41598n;

        /* renamed from: o */
        public HostnameVerifier f41599o;

        /* renamed from: p */
        public CertificatePinner f41600p;

        /* renamed from: q */
        public Authenticator f41601q;

        /* renamed from: r */
        public Authenticator f41602r;

        /* renamed from: s */
        public ConnectionPool f41603s;

        /* renamed from: t */
        public Dns f41604t;

        /* renamed from: u */
        public boolean f41605u;

        /* renamed from: v */
        public boolean f41606v;

        /* renamed from: w */
        public boolean f41607w;

        /* renamed from: x */
        public int f41608x;

        /* renamed from: y */
        public int f41609y;

        /* renamed from: z */
        public int f41610z;

        public Builder() {
            this.f41589e = new ArrayList();
            this.f41590f = new ArrayList();
            this.f41585a = new Dispatcher();
            this.f41587c = OkHttpClient.f41553a;
            this.f41588d = OkHttpClient.f41554b;
            this.f41591g = EventListener.m3333a(EventListener.f41498a);
            this.f41592h = ProxySelector.getDefault();
            if (this.f41592h == null) {
                this.f41592h = new NullProxySelector();
            }
            this.f41593i = CookieJar.f41489a;
            this.f41596l = SocketFactory.getDefault();
            this.f41599o = OkHostnameVerifier.f42101a;
            this.f41600p = CertificatePinner.f41327a;
            Authenticator authenticator = Authenticator.f41271a;
            this.f41601q = authenticator;
            this.f41602r = authenticator;
            this.f41603s = new ConnectionPool();
            this.f41604t = Dns.f41497a;
            this.f41605u = true;
            this.f41606v = true;
            this.f41607w = true;
            this.f41608x = 0;
            this.f41609y = XCallback.PRIORITY_HIGHEST;
            this.f41610z = XCallback.PRIORITY_HIGHEST;
            this.f41583A = XCallback.PRIORITY_HIGHEST;
            this.f41584B = 0;
        }

        /* renamed from: a */
        public Builder m3187a(long j, TimeUnit timeUnit) {
            this.f41608x = Util.m3064a("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: b */
        public Builder m3182b(long j, TimeUnit timeUnit) {
            this.f41609y = Util.m3064a("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: c */
        public Builder m3181c(long j, TimeUnit timeUnit) {
            this.f41610z = Util.m3064a("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: d */
        public Builder m3180d(long j, TimeUnit timeUnit) {
            this.f41583A = Util.m3064a("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: a */
        public Builder m3185a(Cache cache) {
            this.f41594j = cache;
            this.f41595k = null;
            return this;
        }

        /* renamed from: a */
        public Builder m3186a(SSLSocketFactory sSLSocketFactory) {
            if (sSLSocketFactory != null) {
                this.f41597m = sSLSocketFactory;
                this.f41598n = Platform.m2614d().m2624a(sSLSocketFactory);
                return this;
            }
            throw new NullPointerException("sslSocketFactory == null");
        }

        /* renamed from: a */
        public Builder m3183a(boolean z) {
            this.f41607w = z;
            return this;
        }

        /* renamed from: a */
        public Builder m3184a(Interceptor interceptor) {
            if (interceptor != null) {
                this.f41589e.add(interceptor);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        /* renamed from: a */
        public OkHttpClient m3188a() {
            return new OkHttpClient(this);
        }

        public Builder(OkHttpClient okHttpClient) {
            this.f41589e = new ArrayList();
            this.f41590f = new ArrayList();
            this.f41585a = okHttpClient.f41559c;
            this.f41586b = okHttpClient.f41560d;
            this.f41587c = okHttpClient.f41561e;
            this.f41588d = okHttpClient.f41562f;
            this.f41589e.addAll(okHttpClient.f41563g);
            this.f41590f.addAll(okHttpClient.f41564h);
            this.f41591g = okHttpClient.f41565i;
            this.f41592h = okHttpClient.f41566j;
            this.f41593i = okHttpClient.f41567k;
            this.f41595k = okHttpClient.f41569m;
            this.f41594j = okHttpClient.f41568l;
            this.f41596l = okHttpClient.f41570n;
            this.f41597m = okHttpClient.f41571o;
            this.f41598n = okHttpClient.f41572p;
            this.f41599o = okHttpClient.f41573q;
            this.f41600p = okHttpClient.f41574r;
            this.f41601q = okHttpClient.f41575s;
            this.f41602r = okHttpClient.f41576t;
            this.f41603s = okHttpClient.f41577u;
            this.f41604t = okHttpClient.f41578v;
            this.f41605u = okHttpClient.f41579w;
            this.f41606v = okHttpClient.f41580x;
            this.f41607w = okHttpClient.f41581y;
            this.f41608x = okHttpClient.f41582z;
            this.f41609y = okHttpClient.f41555A;
            this.f41610z = okHttpClient.f41556B;
            this.f41583A = okHttpClient.f41557C;
            this.f41584B = okHttpClient.f41558D;
        }
    }

    static {
        Internal.f41690a = new Internal() { // from class: okhttp3.OkHttpClient.1
            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public void mo3079a(Headers.Builder builder, String str) {
                builder.m3295a(str);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public void mo3078a(Headers.Builder builder, String str, String str2) {
                builder.m3291b(str, str2);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public RealConnectionPool mo3081a(ConnectionPool connectionPool) {
                return connectionPool.f41459a;
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public boolean mo3082a(Address address, Address address2) {
                return address.m3436a(address2);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public int mo3077a(Response.Builder builder) {
                return builder.f41661c;
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public void mo3080a(ConnectionSpec connectionSpec, SSLSocket sSLSocket, boolean z) {
                connectionSpec.m3378a(sSLSocket, z);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public void mo3076a(Response.Builder builder, Exchange exchange) {
                builder.m3110a(exchange);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public Exchange mo3075a(Response response) {
                return response.f41657m;
            }
        };
    }

    public OkHttpClient() {
        this(new Builder());
    }

    /* renamed from: a */
    public static SSLSocketFactory m3212a(X509TrustManager x509TrustManager) {
        try {
            SSLContext f = Platform.m2614d().mo2612f();
            f.init(null, new TrustManager[]{x509TrustManager}, null);
            return f.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS", e);
        }
    }

    /* renamed from: A */
    public boolean m3217A() {
        return this.f41581y;
    }

    /* renamed from: D */
    public SocketFactory m3216D() {
        return this.f41570n;
    }

    /* renamed from: E */
    public SSLSocketFactory m3215E() {
        return this.f41571o;
    }

    /* renamed from: F */
    public int m3214F() {
        return this.f41557C;
    }

    /* renamed from: c */
    public int m3210c() {
        return this.f41582z;
    }

    /* renamed from: d */
    public CertificatePinner m3209d() {
        return this.f41574r;
    }

    /* renamed from: e */
    public int m3208e() {
        return this.f41555A;
    }

    /* renamed from: f */
    public ConnectionPool m3207f() {
        return this.f41577u;
    }

    /* renamed from: g */
    public List<ConnectionSpec> m3206g() {
        return this.f41562f;
    }

    /* renamed from: h */
    public CookieJar m3205h() {
        return this.f41567k;
    }

    /* renamed from: i */
    public Dispatcher m3204i() {
        return this.f41559c;
    }

    /* renamed from: j */
    public Dns m3203j() {
        return this.f41578v;
    }

    /* renamed from: k */
    public EventListener.Factory m3202k() {
        return this.f41565i;
    }

    /* renamed from: l */
    public boolean m3201l() {
        return this.f41580x;
    }

    /* renamed from: m */
    public boolean m3200m() {
        return this.f41579w;
    }

    /* renamed from: n */
    public HostnameVerifier m3199n() {
        return this.f41573q;
    }

    /* renamed from: o */
    public List<Interceptor> m3198o() {
        return this.f41563g;
    }

    /* renamed from: p */
    public InternalCache m3197p() {
        Cache cache = this.f41568l;
        return cache != null ? cache.f41272a : this.f41569m;
    }

    /* renamed from: q */
    public List<Interceptor> m3196q() {
        return this.f41564h;
    }

    /* renamed from: r */
    public Builder m3195r() {
        return new Builder(this);
    }

    /* renamed from: s */
    public int m3194s() {
        return this.f41558D;
    }

    /* renamed from: t */
    public List<Protocol> m3193t() {
        return this.f41561e;
    }

    /* renamed from: u */
    public Proxy m3192u() {
        return this.f41560d;
    }

    /* renamed from: v */
    public Authenticator m3191v() {
        return this.f41575s;
    }

    /* renamed from: w */
    public ProxySelector m3190w() {
        return this.f41566j;
    }

    /* renamed from: x */
    public int m3189x() {
        return this.f41556B;
    }

    public OkHttpClient(Builder builder) {
        boolean z;
        this.f41559c = builder.f41585a;
        this.f41560d = builder.f41586b;
        this.f41561e = builder.f41587c;
        this.f41562f = builder.f41588d;
        this.f41563g = Util.m3055a(builder.f41589e);
        this.f41564h = Util.m3055a(builder.f41590f);
        this.f41565i = builder.f41591g;
        this.f41566j = builder.f41592h;
        this.f41567k = builder.f41593i;
        this.f41568l = builder.f41594j;
        this.f41569m = builder.f41595k;
        this.f41570n = builder.f41596l;
        loop0: while (true) {
            z = false;
            for (ConnectionSpec connectionSpec : this.f41562f) {
                z = (z || connectionSpec.m3377b()) ? true : z;
            }
        }
        if (builder.f41597m != null || !z) {
            this.f41571o = builder.f41597m;
            this.f41572p = builder.f41598n;
        } else {
            X509TrustManager a = Util.m3074a();
            this.f41571o = m3212a(a);
            this.f41572p = CertificateChainCleaner.m2601a(a);
        }
        if (this.f41571o != null) {
            Platform.m2614d().mo2618b(this.f41571o);
        }
        this.f41573q = builder.f41599o;
        this.f41574r = builder.f41600p.m3390a(this.f41572p);
        this.f41575s = builder.f41601q;
        this.f41576t = builder.f41602r;
        this.f41577u = builder.f41603s;
        this.f41578v = builder.f41604t;
        this.f41579w = builder.f41605u;
        this.f41580x = builder.f41606v;
        this.f41581y = builder.f41607w;
        this.f41582z = builder.f41608x;
        this.f41555A = builder.f41609y;
        this.f41556B = builder.f41610z;
        this.f41557C = builder.f41583A;
        this.f41558D = builder.f41584B;
        if (this.f41563g.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.f41563g);
        } else if (this.f41564h.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f41564h);
        }
    }

    /* renamed from: a */
    public Authenticator m3213a() {
        return this.f41576t;
    }

    @Override // okhttp3.Call.Factory
    /* renamed from: a */
    public Call mo3211a(Request request) {
        return RealCall.m3175a(this, request, false);
    }
}
