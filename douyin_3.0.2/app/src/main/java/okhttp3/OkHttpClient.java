package okhttp3;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.AbstractC6431e;
import okhttp3.C6415ad;
import okhttp3.C6512u;
import okhttp3.EventListener;
import okhttp3.WebSocket;
import okhttp3.internal.C6448c;
import okhttp3.internal.Internal;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.p320a.InternalCache;
import okhttp3.internal.p325f.Platform;
import okhttp3.internal.p326g.NullProxySelector;
import okhttp3.internal.p327h.CertificateChainCleaner;
import okhttp3.internal.p327h.OkHostnameVerifier;
import okhttp3.internal.p328i.RealWebSocket;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* renamed from: okhttp3.z */
/* loaded from: classes2.dex */
public class OkHttpClient implements Cloneable, WebSocket.AbstractC6419a, AbstractC6431e.AbstractC6432a {

    /* renamed from: a */
    static final List<Protocol> f33847a = C6448c.m1618a(Protocol.HTTP_2, Protocol.HTTP_1_1);

    /* renamed from: b */
    static final List<ConnectionSpec> f33848b = C6448c.m1618a(ConnectionSpec.f33732b, ConnectionSpec.f33734d);

    /* renamed from: A */
    final int f33849A;

    /* renamed from: B */
    final int f33850B;

    /* renamed from: C */
    final int f33851C;

    /* renamed from: D */
    final int f33852D;

    /* renamed from: c */
    final Dispatcher f33853c;
    @Nullable

    /* renamed from: d */
    final Proxy f33854d;

    /* renamed from: e */
    final List<Protocol> f33855e;

    /* renamed from: f */
    final List<ConnectionSpec> f33856f;

    /* renamed from: g */
    final List<Interceptor> f33857g;

    /* renamed from: h */
    final List<Interceptor> f33858h;

    /* renamed from: i */
    final EventListener.AbstractC6510a f33859i;

    /* renamed from: j */
    final ProxySelector f33860j;

    /* renamed from: k */
    final CookieJar f33861k;
    @Nullable

    /* renamed from: l */
    final C6422c f33862l;
    @Nullable

    /* renamed from: m */
    final InternalCache f33863m;

    /* renamed from: n */
    final SocketFactory f33864n;

    /* renamed from: o */
    final SSLSocketFactory f33865o;

    /* renamed from: p */
    final CertificateChainCleaner f33866p;

    /* renamed from: q */
    final HostnameVerifier f33867q;

    /* renamed from: r */
    final CertificatePinner f33868r;

    /* renamed from: s */
    final Authenticator f33869s;

    /* renamed from: t */
    final Authenticator f33870t;

    /* renamed from: u */
    final ConnectionPool f33871u;

    /* renamed from: v */
    final Dns f33872v;

    /* renamed from: w */
    final boolean f33873w;

    /* renamed from: x */
    final boolean f33874x;

    /* renamed from: y */
    final boolean f33875y;

    /* renamed from: z */
    final int f33876z;

    static {
        Internal.f33127a = new Internal() { // from class: okhttp3.z.1
            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public void mo871a(C6512u.C6513a aVar, String str) {
                aVar.m1049a(str);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public void mo870a(C6512u.C6513a aVar, String str, String str2) {
                aVar.m1041c(str, str2);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public void mo869a(C6519a aVar, InternalCache fVar) {
                aVar.m853a(fVar);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public boolean mo873a(ConnectionPool kVar, RealConnection cVar) {
                return kVar.m1174b(cVar);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public RealConnection mo874a(ConnectionPool kVar, Address aVar, StreamAllocation fVar, Route afVar) {
                return kVar.m1178a(aVar, fVar, afVar);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public boolean mo880a(Address aVar, Address aVar2) {
                return aVar.m1916a(aVar2);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public Socket mo875a(ConnectionPool kVar, Address aVar, StreamAllocation fVar) {
                return kVar.m1179a(aVar, fVar);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: b */
            public void mo867b(ConnectionPool kVar, RealConnection cVar) {
                kVar.m1177a(cVar);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public RouteDatabase mo876a(ConnectionPool kVar) {
                return kVar.f33724a;
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public int mo879a(C6415ad.C6416a aVar) {
                return aVar.f32907c;
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public void mo872a(ConnectionSpec lVar, SSLSocket sSLSocket, boolean z) {
                lVar.m1170a(sSLSocket, z);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public boolean mo881a(IllegalArgumentException illegalArgumentException) {
                return illegalArgumentException.getMessage().startsWith("Invalid URL host");
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public StreamAllocation mo878a(AbstractC6431e eVar) {
                return ((RealCall) eVar).m1901i();
            }

            @Override // okhttp3.internal.Internal
            @Nullable
            /* renamed from: a */
            public IOException mo877a(AbstractC6431e eVar, @Nullable IOException iOException) {
                return ((RealCall) eVar).m1905a(iOException);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public AbstractC6431e mo868a(OkHttpClient zVar, C6410ab abVar) {
                return RealCall.m1903a(zVar, abVar, true);
            }
        };
    }

    public OkHttpClient() {
        this(new C6519a());
    }

    OkHttpClient(C6519a aVar) {
        this.f33853c = aVar.f33879a;
        this.f33854d = aVar.f33880b;
        this.f33855e = aVar.f33881c;
        this.f33856f = aVar.f33882d;
        this.f33857g = C6448c.m1624a(aVar.f33883e);
        this.f33858h = C6448c.m1624a(aVar.f33884f);
        this.f33859i = aVar.f33885g;
        this.f33860j = aVar.f33886h;
        this.f33861k = aVar.f33887i;
        this.f33862l = aVar.f33888j;
        this.f33863m = aVar.f33889k;
        this.f33864n = aVar.f33890l;
        boolean z = false;
        for (ConnectionSpec lVar : this.f33856f) {
            z = z || lVar.m1172a();
        }
        if (aVar.f33891m != null || !z) {
            this.f33865o = aVar.f33891m;
            this.f33866p = aVar.f33892n;
        } else {
            X509TrustManager a = C6448c.m1644a();
            this.f33865o = m909a(a);
            this.f33866p = CertificateChainCleaner.m1440a(a);
        }
        if (this.f33865o != null) {
            Platform.m1446c().mo1448b(this.f33865o);
        }
        this.f33867q = aVar.f33893o;
        this.f33868r = aVar.f33894p.m1733a(this.f33866p);
        this.f33869s = aVar.f33895q;
        this.f33870t = aVar.f33896r;
        this.f33871u = aVar.f33897s;
        this.f33872v = aVar.f33898t;
        this.f33873w = aVar.f33899u;
        this.f33874x = aVar.f33900v;
        this.f33875y = aVar.f33901w;
        this.f33876z = aVar.f33902x;
        this.f33849A = aVar.f33903y;
        this.f33850B = aVar.f33904z;
        this.f33851C = aVar.f33877A;
        this.f33852D = aVar.f33878B;
        if (this.f33857g.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.f33857g);
        } else if (this.f33858h.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f33858h);
        }
    }

    /* renamed from: a */
    private static SSLSocketFactory m909a(X509TrustManager x509TrustManager) {
        try {
            SSLContext b = Platform.m1446c().mo1452b();
            b.init(null, new TrustManager[]{x509TrustManager}, null);
            return b.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw C6448c.m1632a("No System TLS", (Exception) e);
        }
    }

    /* renamed from: a */
    public int m910a() {
        return this.f33876z;
    }

    /* renamed from: b */
    public int m906b() {
        return this.f33849A;
    }

    /* renamed from: c */
    public int m905c() {
        return this.f33850B;
    }

    /* renamed from: d */
    public int m904d() {
        return this.f33851C;
    }

    /* renamed from: e */
    public int m903e() {
        return this.f33852D;
    }

    @Nullable
    /* renamed from: f */
    public Proxy m902f() {
        return this.f33854d;
    }

    /* renamed from: g */
    public ProxySelector m901g() {
        return this.f33860j;
    }

    /* renamed from: h */
    public CookieJar m900h() {
        return this.f33861k;
    }

    @Nullable
    /* renamed from: i */
    public C6422c m899i() {
        return this.f33862l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public InternalCache m898j() {
        C6422c cVar = this.f33862l;
        return cVar != null ? cVar.f32933a : this.f33863m;
    }

    /* renamed from: k */
    public Dns m897k() {
        return this.f33872v;
    }

    /* renamed from: l */
    public SocketFactory m896l() {
        return this.f33864n;
    }

    /* renamed from: m */
    public SSLSocketFactory m895m() {
        return this.f33865o;
    }

    /* renamed from: n */
    public HostnameVerifier m894n() {
        return this.f33867q;
    }

    /* renamed from: o */
    public CertificatePinner m893o() {
        return this.f33868r;
    }

    /* renamed from: p */
    public Authenticator m892p() {
        return this.f33870t;
    }

    /* renamed from: q */
    public Authenticator m891q() {
        return this.f33869s;
    }

    /* renamed from: r */
    public ConnectionPool m890r() {
        return this.f33871u;
    }

    /* renamed from: s */
    public boolean m889s() {
        return this.f33873w;
    }

    /* renamed from: t */
    public boolean m888t() {
        return this.f33874x;
    }

    /* renamed from: u */
    public boolean m887u() {
        return this.f33875y;
    }

    /* renamed from: v */
    public Dispatcher m886v() {
        return this.f33853c;
    }

    /* renamed from: w */
    public List<Protocol> m885w() {
        return this.f33855e;
    }

    /* renamed from: x */
    public List<ConnectionSpec> m884x() {
        return this.f33856f;
    }

    /* renamed from: y */
    public List<Interceptor> m883y() {
        return this.f33857g;
    }

    /* renamed from: z */
    public List<Interceptor> m882z() {
        return this.f33858h;
    }

    /* renamed from: A */
    public EventListener.AbstractC6510a m912A() {
        return this.f33859i;
    }

    @Override // okhttp3.AbstractC6431e.AbstractC6432a
    /* renamed from: a */
    public AbstractC6431e mo908a(C6410ab abVar) {
        return RealCall.m1903a(this, abVar, false);
    }

    @Override // okhttp3.WebSocket.AbstractC6419a
    /* renamed from: a */
    public WebSocket mo907a(C6410ab abVar, WebSocketListener ahVar) {
        RealWebSocket aVar = new RealWebSocket(abVar, ahVar, new Random(), this.f33852D);
        aVar.m1230a(this);
        return aVar;
    }

    /* renamed from: B */
    public C6519a m911B() {
        return new C6519a(this);
    }

    /* compiled from: OkHttpClient.java */
    /* renamed from: okhttp3.z$a */
    /* loaded from: classes2.dex */
    public static final class C6519a {

        /* renamed from: A */
        int f33877A;

        /* renamed from: B */
        int f33878B;

        /* renamed from: a */
        Dispatcher f33879a;
        @Nullable

        /* renamed from: b */
        Proxy f33880b;

        /* renamed from: c */
        List<Protocol> f33881c;

        /* renamed from: d */
        List<ConnectionSpec> f33882d;

        /* renamed from: e */
        final List<Interceptor> f33883e;

        /* renamed from: f */
        final List<Interceptor> f33884f;

        /* renamed from: g */
        EventListener.AbstractC6510a f33885g;

        /* renamed from: h */
        ProxySelector f33886h;

        /* renamed from: i */
        CookieJar f33887i;
        @Nullable

        /* renamed from: j */
        C6422c f33888j;
        @Nullable

        /* renamed from: k */
        InternalCache f33889k;

        /* renamed from: l */
        SocketFactory f33890l;
        @Nullable

        /* renamed from: m */
        SSLSocketFactory f33891m;
        @Nullable

        /* renamed from: n */
        CertificateChainCleaner f33892n;

        /* renamed from: o */
        HostnameVerifier f33893o;

        /* renamed from: p */
        CertificatePinner f33894p;

        /* renamed from: q */
        Authenticator f33895q;

        /* renamed from: r */
        Authenticator f33896r;

        /* renamed from: s */
        ConnectionPool f33897s;

        /* renamed from: t */
        Dns f33898t;

        /* renamed from: u */
        boolean f33899u;

        /* renamed from: v */
        boolean f33900v;

        /* renamed from: w */
        boolean f33901w;

        /* renamed from: x */
        int f33902x;

        /* renamed from: y */
        int f33903y;

        /* renamed from: z */
        int f33904z;

        public C6519a() {
            this.f33883e = new ArrayList();
            this.f33884f = new ArrayList();
            this.f33879a = new Dispatcher();
            this.f33881c = OkHttpClient.f33847a;
            this.f33882d = OkHttpClient.f33848b;
            this.f33885g = EventListener.m1092a(EventListener.f33777a);
            this.f33886h = ProxySelector.getDefault();
            if (this.f33886h == null) {
                this.f33886h = new NullProxySelector();
            }
            this.f33887i = CookieJar.f33767a;
            this.f33890l = SocketFactory.getDefault();
            this.f33893o = OkHostnameVerifier.f33411a;
            this.f33894p = CertificatePinner.f32994a;
            this.f33895q = Authenticator.f32928a;
            this.f33896r = Authenticator.f32928a;
            this.f33897s = new ConnectionPool();
            this.f33898t = Dns.f33776a;
            this.f33899u = true;
            this.f33900v = true;
            this.f33901w = true;
            this.f33902x = 0;
            this.f33903y = 10000;
            this.f33904z = 10000;
            this.f33877A = 10000;
            this.f33878B = 0;
        }

        C6519a(OkHttpClient zVar) {
            this.f33883e = new ArrayList();
            this.f33884f = new ArrayList();
            this.f33879a = zVar.f33853c;
            this.f33880b = zVar.f33854d;
            this.f33881c = zVar.f33855e;
            this.f33882d = zVar.f33856f;
            this.f33883e.addAll(zVar.f33857g);
            this.f33884f.addAll(zVar.f33858h);
            this.f33885g = zVar.f33859i;
            this.f33886h = zVar.f33860j;
            this.f33887i = zVar.f33861k;
            this.f33889k = zVar.f33863m;
            this.f33888j = zVar.f33862l;
            this.f33890l = zVar.f33864n;
            this.f33891m = zVar.f33865o;
            this.f33892n = zVar.f33866p;
            this.f33893o = zVar.f33867q;
            this.f33894p = zVar.f33868r;
            this.f33895q = zVar.f33869s;
            this.f33896r = zVar.f33870t;
            this.f33897s = zVar.f33871u;
            this.f33898t = zVar.f33872v;
            this.f33899u = zVar.f33873w;
            this.f33900v = zVar.f33874x;
            this.f33901w = zVar.f33875y;
            this.f33902x = zVar.f33876z;
            this.f33903y = zVar.f33849A;
            this.f33904z = zVar.f33850B;
            this.f33877A = zVar.f33851C;
            this.f33878B = zVar.f33852D;
        }

        /* renamed from: a */
        public C6519a m865a(long j, TimeUnit timeUnit) {
            this.f33902x = C6448c.m1633a("timeout", j, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        /* renamed from: a */
        public C6519a m862a(Duration duration) {
            this.f33902x = C6448c.m1633a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* renamed from: b */
        public C6519a m843b(long j, TimeUnit timeUnit) {
            this.f33903y = C6448c.m1633a("timeout", j, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        /* renamed from: b */
        public C6519a m842b(Duration duration) {
            this.f33903y = C6448c.m1633a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* renamed from: c */
        public C6519a m836c(long j, TimeUnit timeUnit) {
            this.f33904z = C6448c.m1633a("timeout", j, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        /* renamed from: c */
        public C6519a m835c(Duration duration) {
            this.f33904z = C6448c.m1633a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* renamed from: d */
        public C6519a m833d(long j, TimeUnit timeUnit) {
            this.f33877A = C6448c.m1633a("timeout", j, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        /* renamed from: d */
        public C6519a m832d(Duration duration) {
            this.f33877A = C6448c.m1633a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* renamed from: e */
        public C6519a m831e(long j, TimeUnit timeUnit) {
            this.f33878B = C6448c.m1633a("interval", j, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        /* renamed from: e */
        public C6519a m830e(Duration duration) {
            this.f33878B = C6448c.m1633a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* renamed from: a */
        public C6519a m864a(@Nullable Proxy proxy) {
            this.f33880b = proxy;
            return this;
        }

        /* renamed from: a */
        public C6519a m863a(ProxySelector proxySelector) {
            if (proxySelector != null) {
                this.f33886h = proxySelector;
                return this;
            }
            throw new NullPointerException("proxySelector == null");
        }

        /* renamed from: a */
        public C6519a m851a(CookieJar nVar) {
            if (nVar != null) {
                this.f33887i = nVar;
                return this;
            }
            throw new NullPointerException("cookieJar == null");
        }

        /* renamed from: a */
        void m853a(@Nullable InternalCache fVar) {
            this.f33889k = fVar;
            this.f33888j = null;
        }

        /* renamed from: a */
        public C6519a m855a(@Nullable C6422c cVar) {
            this.f33888j = cVar;
            this.f33889k = null;
            return this;
        }

        /* renamed from: a */
        public C6519a m849a(Dns qVar) {
            if (qVar != null) {
                this.f33898t = qVar;
                return this;
            }
            throw new NullPointerException("dns == null");
        }

        /* renamed from: a */
        public C6519a m860a(SocketFactory socketFactory) {
            if (socketFactory != null) {
                this.f33890l = socketFactory;
                return this;
            }
            throw new NullPointerException("socketFactory == null");
        }

        /* renamed from: a */
        public C6519a m858a(SSLSocketFactory sSLSocketFactory) {
            if (sSLSocketFactory != null) {
                this.f33891m = sSLSocketFactory;
                this.f33892n = Platform.m1446c().m1445c(sSLSocketFactory);
                return this;
            }
            throw new NullPointerException("sslSocketFactory == null");
        }

        /* renamed from: a */
        public C6519a m857a(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            if (sSLSocketFactory == null) {
                throw new NullPointerException("sslSocketFactory == null");
            } else if (x509TrustManager != null) {
                this.f33891m = sSLSocketFactory;
                this.f33892n = CertificateChainCleaner.m1440a(x509TrustManager);
                return this;
            } else {
                throw new NullPointerException("trustManager == null");
            }
        }

        /* renamed from: a */
        public C6519a m859a(HostnameVerifier hostnameVerifier) {
            if (hostnameVerifier != null) {
                this.f33893o = hostnameVerifier;
                return this;
            }
            throw new NullPointerException("hostnameVerifier == null");
        }

        /* renamed from: a */
        public C6519a m854a(CertificatePinner gVar) {
            if (gVar != null) {
                this.f33894p = gVar;
                return this;
            }
            throw new NullPointerException("certificatePinner == null");
        }

        /* renamed from: a */
        public C6519a m856a(Authenticator bVar) {
            if (bVar != null) {
                this.f33896r = bVar;
                return this;
            }
            throw new NullPointerException("authenticator == null");
        }

        /* renamed from: b */
        public C6519a m840b(Authenticator bVar) {
            if (bVar != null) {
                this.f33895q = bVar;
                return this;
            }
            throw new NullPointerException("proxyAuthenticator == null");
        }

        /* renamed from: a */
        public C6519a m852a(ConnectionPool kVar) {
            if (kVar != null) {
                this.f33897s = kVar;
                return this;
            }
            throw new NullPointerException("connectionPool == null");
        }

        /* renamed from: a */
        public C6519a m845a(boolean z) {
            this.f33899u = z;
            return this;
        }

        /* renamed from: b */
        public C6519a m838b(boolean z) {
            this.f33900v = z;
            return this;
        }

        /* renamed from: c */
        public C6519a m834c(boolean z) {
            this.f33901w = z;
            return this;
        }

        /* renamed from: a */
        public C6519a m850a(Dispatcher pVar) {
            if (pVar != null) {
                this.f33879a = pVar;
                return this;
            }
            throw new IllegalArgumentException("dispatcher == null");
        }

        /* renamed from: a */
        public C6519a m861a(List<Protocol> list) {
            ArrayList arrayList = new ArrayList(list);
            if (!arrayList.contains(Protocol.H2_PRIOR_KNOWLEDGE) && !arrayList.contains(Protocol.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList);
            } else if (arrayList.contains(Protocol.H2_PRIOR_KNOWLEDGE) && arrayList.size() > 1) {
                throw new IllegalArgumentException("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList);
            } else if (arrayList.contains(Protocol.HTTP_1_0)) {
                throw new IllegalArgumentException("protocols must not contain http/1.0: " + arrayList);
            } else if (!arrayList.contains(null)) {
                arrayList.remove(Protocol.SPDY_3);
                this.f33881c = Collections.unmodifiableList(arrayList);
                return this;
            } else {
                throw new IllegalArgumentException("protocols must not contain null");
            }
        }

        /* renamed from: b */
        public C6519a m841b(List<ConnectionSpec> list) {
            this.f33882d = C6448c.m1624a(list);
            return this;
        }

        /* renamed from: a */
        public List<Interceptor> m866a() {
            return this.f33883e;
        }

        /* renamed from: a */
        public C6519a m846a(Interceptor wVar) {
            if (wVar != null) {
                this.f33883e.add(wVar);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        /* renamed from: b */
        public List<Interceptor> m844b() {
            return this.f33884f;
        }

        /* renamed from: b */
        public C6519a m839b(Interceptor wVar) {
            if (wVar != null) {
                this.f33884f.add(wVar);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        /* renamed from: a */
        public C6519a m847a(EventListener rVar) {
            if (rVar != null) {
                this.f33885g = EventListener.m1092a(rVar);
                return this;
            }
            throw new NullPointerException("eventListener == null");
        }

        /* renamed from: a */
        public C6519a m848a(EventListener.AbstractC6510a aVar) {
            if (aVar != null) {
                this.f33885g = aVar;
                return this;
            }
            throw new NullPointerException("eventListenerFactory == null");
        }

        /* renamed from: c */
        public OkHttpClient m837c() {
            return new OkHttpClient(this);
        }
    }
}
