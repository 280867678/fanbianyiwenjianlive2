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
import okhttp3.AbstractC7499e;
import okhttp3.C7483ad;
import okhttp3.C7580u;
import okhttp3.EventListener;
import okhttp3.WebSocket;
import okhttp3.internal.C7516c;
import okhttp3.internal.Internal;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.p347a.InternalCache;
import okhttp3.internal.p352f.Platform;
import okhttp3.internal.p353g.NullProxySelector;
import okhttp3.internal.p354h.CertificateChainCleaner;
import okhttp3.internal.p354h.OkHostnameVerifier;
import okhttp3.internal.p355i.RealWebSocket;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* renamed from: okhttp3.z */
/* loaded from: classes2.dex */
public class OkHttpClient implements Cloneable, WebSocket.AbstractC7487a, AbstractC7499e.AbstractC7500a {

    /* renamed from: a */
    static final List<Protocol> f37365a = C7516c.m1618a(Protocol.HTTP_2, Protocol.HTTP_1_1);

    /* renamed from: b */
    static final List<ConnectionSpec> f37366b = C7516c.m1618a(ConnectionSpec.f37250b, ConnectionSpec.f37252d);

    /* renamed from: A */
    final int f37367A;

    /* renamed from: B */
    final int f37368B;

    /* renamed from: C */
    final int f37369C;

    /* renamed from: D */
    final int f37370D;

    /* renamed from: c */
    final Dispatcher f37371c;
    @Nullable

    /* renamed from: d */
    final Proxy f37372d;

    /* renamed from: e */
    final List<Protocol> f37373e;

    /* renamed from: f */
    final List<ConnectionSpec> f37374f;

    /* renamed from: g */
    final List<Interceptor> f37375g;

    /* renamed from: h */
    final List<Interceptor> f37376h;

    /* renamed from: i */
    final EventListener.AbstractC7578a f37377i;

    /* renamed from: j */
    final ProxySelector f37378j;

    /* renamed from: k */
    final CookieJar f37379k;
    @Nullable

    /* renamed from: l */
    final C7490c f37380l;
    @Nullable

    /* renamed from: m */
    final InternalCache f37381m;

    /* renamed from: n */
    final SocketFactory f37382n;

    /* renamed from: o */
    final SSLSocketFactory f37383o;

    /* renamed from: p */
    final CertificateChainCleaner f37384p;

    /* renamed from: q */
    final HostnameVerifier f37385q;

    /* renamed from: r */
    final CertificatePinner f37386r;

    /* renamed from: s */
    final Authenticator f37387s;

    /* renamed from: t */
    final Authenticator f37388t;

    /* renamed from: u */
    final ConnectionPool f37389u;

    /* renamed from: v */
    final Dns f37390v;

    /* renamed from: w */
    final boolean f37391w;

    /* renamed from: x */
    final boolean f37392x;

    /* renamed from: y */
    final boolean f37393y;

    /* renamed from: z */
    final int f37394z;

    static {
        Internal.f36645a = new Internal() { // from class: okhttp3.z.1
            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public void mo871a(C7580u.C7581a aVar, String str) {
                aVar.m1049a(str);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public void mo870a(C7580u.C7581a aVar, String str, String str2) {
                aVar.m1041c(str, str2);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public void mo869a(C7587a aVar, InternalCache fVar) {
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
                return kVar.f37242a;
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public int mo879a(C7483ad.C7484a aVar) {
                return aVar.f36425c;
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
            public StreamAllocation mo878a(AbstractC7499e eVar) {
                return ((RealCall) eVar).m1901i();
            }

            @Override // okhttp3.internal.Internal
            @Nullable
            /* renamed from: a */
            public IOException mo877a(AbstractC7499e eVar, @Nullable IOException iOException) {
                return ((RealCall) eVar).m1905a(iOException);
            }

            @Override // okhttp3.internal.Internal
            /* renamed from: a */
            public AbstractC7499e mo868a(OkHttpClient zVar, C7478ab abVar) {
                return RealCall.m1903a(zVar, abVar, true);
            }
        };
    }

    public OkHttpClient() {
        this(new C7587a());
    }

    OkHttpClient(C7587a aVar) {
        this.f37371c = aVar.f37397a;
        this.f37372d = aVar.f37398b;
        this.f37373e = aVar.f37399c;
        this.f37374f = aVar.f37400d;
        this.f37375g = C7516c.m1624a(aVar.f37401e);
        this.f37376h = C7516c.m1624a(aVar.f37402f);
        this.f37377i = aVar.f37403g;
        this.f37378j = aVar.f37404h;
        this.f37379k = aVar.f37405i;
        this.f37380l = aVar.f37406j;
        this.f37381m = aVar.f37407k;
        this.f37382n = aVar.f37408l;
        boolean z = false;
        for (ConnectionSpec lVar : this.f37374f) {
            z = z || lVar.m1172a();
        }
        if (aVar.f37409m != null || !z) {
            this.f37383o = aVar.f37409m;
            this.f37384p = aVar.f37410n;
        } else {
            X509TrustManager a = C7516c.m1644a();
            this.f37383o = m909a(a);
            this.f37384p = CertificateChainCleaner.m1440a(a);
        }
        if (this.f37383o != null) {
            Platform.m1446c().mo1448b(this.f37383o);
        }
        this.f37385q = aVar.f37411o;
        this.f37386r = aVar.f37412p.m1733a(this.f37384p);
        this.f37387s = aVar.f37413q;
        this.f37388t = aVar.f37414r;
        this.f37389u = aVar.f37415s;
        this.f37390v = aVar.f37416t;
        this.f37391w = aVar.f37417u;
        this.f37392x = aVar.f37418v;
        this.f37393y = aVar.f37419w;
        this.f37394z = aVar.f37420x;
        this.f37367A = aVar.f37421y;
        this.f37368B = aVar.f37422z;
        this.f37369C = aVar.f37395A;
        this.f37370D = aVar.f37396B;
        if (this.f37375g.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.f37375g);
        } else if (this.f37376h.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f37376h);
        }
    }

    /* renamed from: a */
    private static SSLSocketFactory m909a(X509TrustManager x509TrustManager) {
        try {
            SSLContext b = Platform.m1446c().mo1452b();
            b.init(null, new TrustManager[]{x509TrustManager}, null);
            return b.getSocketFactory();
        } catch (GeneralSecurityException e) {
            throw C7516c.m1632a("No System TLS", (Exception) e);
        }
    }

    /* renamed from: a */
    public int m910a() {
        return this.f37394z;
    }

    /* renamed from: b */
    public int m906b() {
        return this.f37367A;
    }

    /* renamed from: c */
    public int m905c() {
        return this.f37368B;
    }

    /* renamed from: d */
    public int m904d() {
        return this.f37369C;
    }

    /* renamed from: e */
    public int m903e() {
        return this.f37370D;
    }

    @Nullable
    /* renamed from: f */
    public Proxy m902f() {
        return this.f37372d;
    }

    /* renamed from: g */
    public ProxySelector m901g() {
        return this.f37378j;
    }

    /* renamed from: h */
    public CookieJar m900h() {
        return this.f37379k;
    }

    @Nullable
    /* renamed from: i */
    public C7490c m899i() {
        return this.f37380l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public InternalCache m898j() {
        C7490c cVar = this.f37380l;
        return cVar != null ? cVar.f36451a : this.f37381m;
    }

    /* renamed from: k */
    public Dns m897k() {
        return this.f37390v;
    }

    /* renamed from: l */
    public SocketFactory m896l() {
        return this.f37382n;
    }

    /* renamed from: m */
    public SSLSocketFactory m895m() {
        return this.f37383o;
    }

    /* renamed from: n */
    public HostnameVerifier m894n() {
        return this.f37385q;
    }

    /* renamed from: o */
    public CertificatePinner m893o() {
        return this.f37386r;
    }

    /* renamed from: p */
    public Authenticator m892p() {
        return this.f37388t;
    }

    /* renamed from: q */
    public Authenticator m891q() {
        return this.f37387s;
    }

    /* renamed from: r */
    public ConnectionPool m890r() {
        return this.f37389u;
    }

    /* renamed from: s */
    public boolean m889s() {
        return this.f37391w;
    }

    /* renamed from: t */
    public boolean m888t() {
        return this.f37392x;
    }

    /* renamed from: u */
    public boolean m887u() {
        return this.f37393y;
    }

    /* renamed from: v */
    public Dispatcher m886v() {
        return this.f37371c;
    }

    /* renamed from: w */
    public List<Protocol> m885w() {
        return this.f37373e;
    }

    /* renamed from: x */
    public List<ConnectionSpec> m884x() {
        return this.f37374f;
    }

    /* renamed from: y */
    public List<Interceptor> m883y() {
        return this.f37375g;
    }

    /* renamed from: z */
    public List<Interceptor> m882z() {
        return this.f37376h;
    }

    /* renamed from: A */
    public EventListener.AbstractC7578a m912A() {
        return this.f37377i;
    }

    @Override // okhttp3.AbstractC7499e.AbstractC7500a
    /* renamed from: a */
    public AbstractC7499e mo908a(C7478ab abVar) {
        return RealCall.m1903a(this, abVar, false);
    }

    @Override // okhttp3.WebSocket.AbstractC7487a
    /* renamed from: a */
    public WebSocket mo907a(C7478ab abVar, WebSocketListener ahVar) {
        RealWebSocket aVar = new RealWebSocket(abVar, ahVar, new Random(), this.f37370D);
        aVar.m1230a(this);
        return aVar;
    }

    /* renamed from: B */
    public C7587a m911B() {
        return new C7587a(this);
    }

    /* compiled from: OkHttpClient.java */
    /* renamed from: okhttp3.z$a */
    /* loaded from: classes2.dex */
    public static final class C7587a {

        /* renamed from: A */
        int f37395A;

        /* renamed from: B */
        int f37396B;

        /* renamed from: a */
        Dispatcher f37397a;
        @Nullable

        /* renamed from: b */
        Proxy f37398b;

        /* renamed from: c */
        List<Protocol> f37399c;

        /* renamed from: d */
        List<ConnectionSpec> f37400d;

        /* renamed from: e */
        final List<Interceptor> f37401e;

        /* renamed from: f */
        final List<Interceptor> f37402f;

        /* renamed from: g */
        EventListener.AbstractC7578a f37403g;

        /* renamed from: h */
        ProxySelector f37404h;

        /* renamed from: i */
        CookieJar f37405i;
        @Nullable

        /* renamed from: j */
        C7490c f37406j;
        @Nullable

        /* renamed from: k */
        InternalCache f37407k;

        /* renamed from: l */
        SocketFactory f37408l;
        @Nullable

        /* renamed from: m */
        SSLSocketFactory f37409m;
        @Nullable

        /* renamed from: n */
        CertificateChainCleaner f37410n;

        /* renamed from: o */
        HostnameVerifier f37411o;

        /* renamed from: p */
        CertificatePinner f37412p;

        /* renamed from: q */
        Authenticator f37413q;

        /* renamed from: r */
        Authenticator f37414r;

        /* renamed from: s */
        ConnectionPool f37415s;

        /* renamed from: t */
        Dns f37416t;

        /* renamed from: u */
        boolean f37417u;

        /* renamed from: v */
        boolean f37418v;

        /* renamed from: w */
        boolean f37419w;

        /* renamed from: x */
        int f37420x;

        /* renamed from: y */
        int f37421y;

        /* renamed from: z */
        int f37422z;

        public C7587a() {
            this.f37401e = new ArrayList();
            this.f37402f = new ArrayList();
            this.f37397a = new Dispatcher();
            this.f37399c = OkHttpClient.f37365a;
            this.f37400d = OkHttpClient.f37366b;
            this.f37403g = EventListener.m1092a(EventListener.f37295a);
            this.f37404h = ProxySelector.getDefault();
            if (this.f37404h == null) {
                this.f37404h = new NullProxySelector();
            }
            this.f37405i = CookieJar.f37285a;
            this.f37408l = SocketFactory.getDefault();
            this.f37411o = OkHostnameVerifier.f36929a;
            this.f37412p = CertificatePinner.f36512a;
            this.f37413q = Authenticator.f36446a;
            this.f37414r = Authenticator.f36446a;
            this.f37415s = new ConnectionPool();
            this.f37416t = Dns.f37294a;
            this.f37417u = true;
            this.f37418v = true;
            this.f37419w = true;
            this.f37420x = 0;
            this.f37421y = 10000;
            this.f37422z = 10000;
            this.f37395A = 10000;
            this.f37396B = 0;
        }

        C7587a(OkHttpClient zVar) {
            this.f37401e = new ArrayList();
            this.f37402f = new ArrayList();
            this.f37397a = zVar.f37371c;
            this.f37398b = zVar.f37372d;
            this.f37399c = zVar.f37373e;
            this.f37400d = zVar.f37374f;
            this.f37401e.addAll(zVar.f37375g);
            this.f37402f.addAll(zVar.f37376h);
            this.f37403g = zVar.f37377i;
            this.f37404h = zVar.f37378j;
            this.f37405i = zVar.f37379k;
            this.f37407k = zVar.f37381m;
            this.f37406j = zVar.f37380l;
            this.f37408l = zVar.f37382n;
            this.f37409m = zVar.f37383o;
            this.f37410n = zVar.f37384p;
            this.f37411o = zVar.f37385q;
            this.f37412p = zVar.f37386r;
            this.f37413q = zVar.f37387s;
            this.f37414r = zVar.f37388t;
            this.f37415s = zVar.f37389u;
            this.f37416t = zVar.f37390v;
            this.f37417u = zVar.f37391w;
            this.f37418v = zVar.f37392x;
            this.f37419w = zVar.f37393y;
            this.f37420x = zVar.f37394z;
            this.f37421y = zVar.f37367A;
            this.f37422z = zVar.f37368B;
            this.f37395A = zVar.f37369C;
            this.f37396B = zVar.f37370D;
        }

        /* renamed from: a */
        public C7587a m865a(long j, TimeUnit timeUnit) {
            this.f37420x = C7516c.m1633a("timeout", j, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        /* renamed from: a */
        public C7587a m862a(Duration duration) {
            this.f37420x = C7516c.m1633a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* renamed from: b */
        public C7587a m843b(long j, TimeUnit timeUnit) {
            this.f37421y = C7516c.m1633a("timeout", j, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        /* renamed from: b */
        public C7587a m842b(Duration duration) {
            this.f37421y = C7516c.m1633a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* renamed from: c */
        public C7587a m836c(long j, TimeUnit timeUnit) {
            this.f37422z = C7516c.m1633a("timeout", j, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        /* renamed from: c */
        public C7587a m835c(Duration duration) {
            this.f37422z = C7516c.m1633a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* renamed from: d */
        public C7587a m833d(long j, TimeUnit timeUnit) {
            this.f37395A = C7516c.m1633a("timeout", j, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        /* renamed from: d */
        public C7587a m832d(Duration duration) {
            this.f37395A = C7516c.m1633a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* renamed from: e */
        public C7587a m831e(long j, TimeUnit timeUnit) {
            this.f37396B = C7516c.m1633a("interval", j, timeUnit);
            return this;
        }

        @IgnoreJRERequirement
        /* renamed from: e */
        public C7587a m830e(Duration duration) {
            this.f37396B = C7516c.m1633a("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        /* renamed from: a */
        public C7587a m864a(@Nullable Proxy proxy) {
            this.f37398b = proxy;
            return this;
        }

        /* renamed from: a */
        public C7587a m863a(ProxySelector proxySelector) {
            if (proxySelector != null) {
                this.f37404h = proxySelector;
                return this;
            }
            throw new NullPointerException("proxySelector == null");
        }

        /* renamed from: a */
        public C7587a m851a(CookieJar nVar) {
            if (nVar != null) {
                this.f37405i = nVar;
                return this;
            }
            throw new NullPointerException("cookieJar == null");
        }

        /* renamed from: a */
        void m853a(@Nullable InternalCache fVar) {
            this.f37407k = fVar;
            this.f37406j = null;
        }

        /* renamed from: a */
        public C7587a m855a(@Nullable C7490c cVar) {
            this.f37406j = cVar;
            this.f37407k = null;
            return this;
        }

        /* renamed from: a */
        public C7587a m849a(Dns qVar) {
            if (qVar != null) {
                this.f37416t = qVar;
                return this;
            }
            throw new NullPointerException("dns == null");
        }

        /* renamed from: a */
        public C7587a m860a(SocketFactory socketFactory) {
            if (socketFactory != null) {
                this.f37408l = socketFactory;
                return this;
            }
            throw new NullPointerException("socketFactory == null");
        }

        /* renamed from: a */
        public C7587a m858a(SSLSocketFactory sSLSocketFactory) {
            if (sSLSocketFactory != null) {
                this.f37409m = sSLSocketFactory;
                this.f37410n = Platform.m1446c().m1445c(sSLSocketFactory);
                return this;
            }
            throw new NullPointerException("sslSocketFactory == null");
        }

        /* renamed from: a */
        public C7587a m857a(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            if (sSLSocketFactory == null) {
                throw new NullPointerException("sslSocketFactory == null");
            } else if (x509TrustManager != null) {
                this.f37409m = sSLSocketFactory;
                this.f37410n = CertificateChainCleaner.m1440a(x509TrustManager);
                return this;
            } else {
                throw new NullPointerException("trustManager == null");
            }
        }

        /* renamed from: a */
        public C7587a m859a(HostnameVerifier hostnameVerifier) {
            if (hostnameVerifier != null) {
                this.f37411o = hostnameVerifier;
                return this;
            }
            throw new NullPointerException("hostnameVerifier == null");
        }

        /* renamed from: a */
        public C7587a m854a(CertificatePinner gVar) {
            if (gVar != null) {
                this.f37412p = gVar;
                return this;
            }
            throw new NullPointerException("certificatePinner == null");
        }

        /* renamed from: a */
        public C7587a m856a(Authenticator bVar) {
            if (bVar != null) {
                this.f37414r = bVar;
                return this;
            }
            throw new NullPointerException("authenticator == null");
        }

        /* renamed from: b */
        public C7587a m840b(Authenticator bVar) {
            if (bVar != null) {
                this.f37413q = bVar;
                return this;
            }
            throw new NullPointerException("proxyAuthenticator == null");
        }

        /* renamed from: a */
        public C7587a m852a(ConnectionPool kVar) {
            if (kVar != null) {
                this.f37415s = kVar;
                return this;
            }
            throw new NullPointerException("connectionPool == null");
        }

        /* renamed from: a */
        public C7587a m845a(boolean z) {
            this.f37417u = z;
            return this;
        }

        /* renamed from: b */
        public C7587a m838b(boolean z) {
            this.f37418v = z;
            return this;
        }

        /* renamed from: c */
        public C7587a m834c(boolean z) {
            this.f37419w = z;
            return this;
        }

        /* renamed from: a */
        public C7587a m850a(Dispatcher pVar) {
            if (pVar != null) {
                this.f37397a = pVar;
                return this;
            }
            throw new IllegalArgumentException("dispatcher == null");
        }

        /* renamed from: a */
        public C7587a m861a(List<Protocol> list) {
            ArrayList arrayList = new ArrayList(list);
            if (!arrayList.contains(Protocol.H2_PRIOR_KNOWLEDGE) && !arrayList.contains(Protocol.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList);
            } else if (arrayList.contains(Protocol.H2_PRIOR_KNOWLEDGE) && arrayList.size() > 1) {
                throw new IllegalArgumentException("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList);
            } else if (arrayList.contains(Protocol.HTTP_1_0)) {
                throw new IllegalArgumentException("protocols must not contain http/1.0: " + arrayList);
            } else if (!arrayList.contains(null)) {
                arrayList.remove(Protocol.SPDY_3);
                this.f37399c = Collections.unmodifiableList(arrayList);
                return this;
            } else {
                throw new IllegalArgumentException("protocols must not contain null");
            }
        }

        /* renamed from: b */
        public C7587a m841b(List<ConnectionSpec> list) {
            this.f37400d = C7516c.m1624a(list);
            return this;
        }

        /* renamed from: a */
        public List<Interceptor> m866a() {
            return this.f37401e;
        }

        /* renamed from: a */
        public C7587a m846a(Interceptor wVar) {
            if (wVar != null) {
                this.f37401e.add(wVar);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        /* renamed from: b */
        public List<Interceptor> m844b() {
            return this.f37402f;
        }

        /* renamed from: b */
        public C7587a m839b(Interceptor wVar) {
            if (wVar != null) {
                this.f37402f.add(wVar);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        /* renamed from: a */
        public C7587a m847a(EventListener rVar) {
            if (rVar != null) {
                this.f37403g = EventListener.m1092a(rVar);
                return this;
            }
            throw new NullPointerException("eventListener == null");
        }

        /* renamed from: a */
        public C7587a m848a(EventListener.AbstractC7578a aVar) {
            if (aVar != null) {
                this.f37403g = aVar;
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
