package tencent.p332jt;

import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import tencent.p332jt.AbstractC2791i;
import tencent.p332jt.C2805v;
import tencent.p332jt.EventListener;
import tencent.p363kt.C3002e;
import tencent.p363kt.Internal;
import tencent.p394lt.InternalCache;
import tencent.p425mt.Transmitter;
import tencent.p580rt.C5248f;
import tencent.p583s1.outline;
import tencent.p611st.NullProxySelector;
import tencent.p642tt.CertificateChainCleaner;
import tencent.p642tt.OkHostnameVerifier;

/* renamed from: tencent.jt.a0 */
/* loaded from: classes.dex */
public class OkHttpClient implements Cloneable, AbstractC2791i.AbstractC2792a {

    /* renamed from: C */
    public static final List<Protocol> f12023C = C3002e.m7293o(Protocol.HTTP_2, Protocol.HTTP_1_1);

    /* renamed from: D */
    public static final List<ConnectionSpec> f12024D = C3002e.m7293o(ConnectionSpec.f12239g, ConnectionSpec.f12240h);

    /* renamed from: A */
    public final int f12025A;

    /* renamed from: B */
    public final int f12026B;

    /* renamed from: a */
    public final Dispatcher f12027a;
    @Nullable

    /* renamed from: b */
    public final Proxy f12028b;

    /* renamed from: c */
    public final List<Protocol> f12029c;

    /* renamed from: d */
    public final List<ConnectionSpec> f12030d;

    /* renamed from: e */
    public final List<Interceptor> f12031e;

    /* renamed from: f */
    public final List<Interceptor> f12032f;

    /* renamed from: g */
    public final EventListener.AbstractC2803b f12033g;

    /* renamed from: h */
    public final ProxySelector f12034h;

    /* renamed from: i */
    public final CookieJar f12035i;
    @Nullable

    /* renamed from: j */
    public final C2782g f12036j;
    @Nullable

    /* renamed from: k */
    public final InternalCache f12037k;

    /* renamed from: l */
    public final SocketFactory f12038l;

    /* renamed from: m */
    public final SSLSocketFactory f12039m;

    /* renamed from: n */
    public final CertificateChainCleaner f12040n;

    /* renamed from: o */
    public final HostnameVerifier f12041o;

    /* renamed from: p */
    public final CertificatePinner f12042p;

    /* renamed from: q */
    public final Authenticator f12043q;

    /* renamed from: r */
    public final Authenticator f12044r;

    /* renamed from: s */
    public final ConnectionPool f12045s;

    /* renamed from: t */
    public final Dns f12046t;

    /* renamed from: u */
    public final boolean f12047u;

    /* renamed from: v */
    public final boolean f12048v;

    /* renamed from: w */
    public final boolean f12049w;

    /* renamed from: x */
    public final int f12050x;

    /* renamed from: y */
    public final int f12051y;

    /* renamed from: z */
    public final int f12052z;

    /* compiled from: OkHttpClient.java */
    /* renamed from: tencent.jt.a0$a */
    /* loaded from: classes.dex */
    public class C2774a extends Internal {
        @Override // tencent.p363kt.Internal
        /* renamed from: a */
        public void mo7308a(C2805v.C2806a aVar, String str, String str2) {
            aVar.f12288a.add(str);
            aVar.f12288a.add(str2.trim());
        }
    }

    static {
        Internal.f12973a = new C2774a();
    }

    public OkHttpClient() {
        this(new C2775b());
    }

    @Override // tencent.p332jt.AbstractC2791i.AbstractC2792a
    /* renamed from: a */
    public AbstractC2791i mo7644a(Request d0Var) {
        RealCall c0Var = new RealCall(this, d0Var, false);
        c0Var.f12091b = new Transmitter(this, c0Var);
        return c0Var;
    }

    public OkHttpClient(C2775b bVar) {
        boolean z;
        this.f12027a = bVar.f12055a;
        this.f12028b = bVar.f12056b;
        this.f12029c = bVar.f12057c;
        List<ConnectionSpec> list = bVar.f12058d;
        this.f12030d = list;
        this.f12031e = C3002e.m7294n(bVar.f12059e);
        this.f12032f = C3002e.m7294n(bVar.f12060f);
        this.f12033g = bVar.f12061g;
        this.f12034h = bVar.f12062h;
        this.f12035i = bVar.f12063i;
        this.f12036j = bVar.f12064j;
        this.f12037k = bVar.f12065k;
        this.f12038l = bVar.f12066l;
        loop0: while (true) {
            z = false;
            for (ConnectionSpec nVar : list) {
                z = (z || nVar.f12241a) ? true : z;
            }
        }
        SSLSocketFactory sSLSocketFactory = bVar.f12067m;
        if (sSLSocketFactory != null || !z) {
            this.f12039m = sSLSocketFactory;
            this.f12040n = bVar.f12068n;
        } else {
            try {
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
                    throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
                }
                X509TrustManager x509TrustManager = (X509TrustManager) trustManagers[0];
                try {
                    C5248f fVar = C5248f.f20090a;
                    SSLContext i = fVar.mo3683i();
                    i.init(null, new TrustManager[]{x509TrustManager}, null);
                    this.f12039m = i.getSocketFactory();
                    this.f12040n = fVar.mo3689c(x509TrustManager);
                } catch (GeneralSecurityException e) {
                    throw new AssertionError("No System TLS", e);
                }
            } catch (GeneralSecurityException e2) {
                throw new AssertionError("No System TLS", e2);
            }
        }
        SSLSocketFactory sSLSocketFactory2 = this.f12039m;
        if (sSLSocketFactory2 != null) {
            C5248f.f20090a.mo3686f(sSLSocketFactory2);
        }
        this.f12041o = bVar.f12069o;
        CertificatePinner kVar = bVar.f12070p;
        CertificateChainCleaner cVar = this.f12040n;
        this.f12042p = !Objects.equals(kVar.f12203b, cVar) ? new CertificatePinner(kVar.f12202a, cVar) : kVar;
        this.f12043q = bVar.f12071q;
        this.f12044r = bVar.f12072r;
        this.f12045s = bVar.f12073s;
        this.f12046t = bVar.f12074t;
        this.f12047u = bVar.f12075u;
        this.f12048v = bVar.f12076v;
        this.f12049w = bVar.f12077w;
        this.f12050x = bVar.f12078x;
        this.f12051y = bVar.f12079y;
        this.f12052z = bVar.f12080z;
        this.f12025A = bVar.f12053A;
        this.f12026B = bVar.f12054B;
        if (this.f12031e.contains(null)) {
            StringBuilder T = outline.m3646T("Null interceptor: ");
            T.append(this.f12031e);
            throw new IllegalStateException(T.toString());
        } else if (this.f12032f.contains(null)) {
            StringBuilder T2 = outline.m3646T("Null network interceptor: ");
            T2.append(this.f12032f);
            throw new IllegalStateException(T2.toString());
        }
    }

    /* compiled from: OkHttpClient.java */
    /* renamed from: tencent.jt.a0$b */
    /* loaded from: classes.dex */
    public static final class C2775b {

        /* renamed from: A */
        public int f12053A;

        /* renamed from: B */
        public int f12054B;

        /* renamed from: a */
        public Dispatcher f12055a;
        @Nullable

        /* renamed from: b */
        public Proxy f12056b;

        /* renamed from: c */
        public List<Protocol> f12057c;

        /* renamed from: d */
        public List<ConnectionSpec> f12058d;

        /* renamed from: e */
        public final List<Interceptor> f12059e;

        /* renamed from: f */
        public final List<Interceptor> f12060f;

        /* renamed from: g */
        public EventListener.AbstractC2803b f12061g;

        /* renamed from: h */
        public ProxySelector f12062h;

        /* renamed from: i */
        public CookieJar f12063i;
        @Nullable

        /* renamed from: j */
        public C2782g f12064j;
        @Nullable

        /* renamed from: k */
        public InternalCache f12065k;

        /* renamed from: l */
        public SocketFactory f12066l;
        @Nullable

        /* renamed from: m */
        public SSLSocketFactory f12067m;
        @Nullable

        /* renamed from: n */
        public CertificateChainCleaner f12068n;

        /* renamed from: o */
        public HostnameVerifier f12069o;

        /* renamed from: p */
        public CertificatePinner f12070p;

        /* renamed from: q */
        public Authenticator f12071q;

        /* renamed from: r */
        public Authenticator f12072r;

        /* renamed from: s */
        public ConnectionPool f12073s;

        /* renamed from: t */
        public Dns f12074t;

        /* renamed from: u */
        public boolean f12075u;

        /* renamed from: v */
        public boolean f12076v;

        /* renamed from: w */
        public boolean f12077w;

        /* renamed from: x */
        public int f12078x;

        /* renamed from: y */
        public int f12079y;

        /* renamed from: z */
        public int f12080z;

        public C2775b() {
            this.f12059e = new ArrayList();
            this.f12060f = new ArrayList();
            this.f12055a = new Dispatcher();
            this.f12057c = OkHttpClient.f12023C;
            this.f12058d = OkHttpClient.f12024D;
            this.f12061g = new C2779d(EventListener.f12277a);
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.f12062h = proxySelector;
            if (proxySelector == null) {
                this.f12062h = new NullProxySelector();
            }
            this.f12063i = CookieJar.f12271a;
            this.f12066l = SocketFactory.getDefault();
            this.f12069o = OkHostnameVerifier.f20889a;
            this.f12070p = CertificatePinner.f12201c;
            int i = Authenticator.f12122a;
            C2773a aVar = C2773a.f12022b;
            this.f12071q = aVar;
            this.f12072r = aVar;
            this.f12073s = new ConnectionPool();
            int i2 = Dns.f12276a;
            this.f12074t = C2777c.f12089b;
            this.f12075u = true;
            this.f12076v = true;
            this.f12077w = true;
            this.f12078x = 0;
            this.f12079y = 10000;
            this.f12080z = 10000;
            this.f12053A = 10000;
            this.f12054B = 0;
        }

        /* renamed from: a */
        public C2775b m7675a(Interceptor xVar) {
            if (xVar != null) {
                this.f12059e.add(xVar);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        /* renamed from: b */
        public C2775b m7674b(@Nullable C2782g gVar) {
            this.f12064j = null;
            this.f12065k = null;
            return this;
        }

        /* renamed from: c */
        public C2775b m7673c(long j, TimeUnit timeUnit) {
            this.f12079y = C3002e.m7305c("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: d */
        public C2775b m7672d(long j, TimeUnit timeUnit) {
            this.f12080z = C3002e.m7305c("timeout", j, timeUnit);
            return this;
        }

        /* renamed from: e */
        public C2775b m7671e(SSLSocketFactory sSLSocketFactory) {
            Objects.requireNonNull(sSLSocketFactory, "sslSocketFactory == null");
            this.f12067m = sSLSocketFactory;
            C5248f fVar = C5248f.f20090a;
            X509TrustManager q = fVar.mo3675q(sSLSocketFactory);
            if (q != null) {
                this.f12068n = fVar.mo3689c(q);
                return this;
            }
            throw new IllegalStateException("Unable to extract the trust manager on " + fVar + ", sslSocketFactory is " + sSLSocketFactory.getClass());
        }

        /* renamed from: f */
        public C2775b m7670f(long j, TimeUnit timeUnit) {
            this.f12053A = C3002e.m7305c("timeout", j, timeUnit);
            return this;
        }

        public C2775b(OkHttpClient a0Var) {
            ArrayList arrayList = new ArrayList();
            this.f12059e = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f12060f = arrayList2;
            this.f12055a = a0Var.f12027a;
            this.f12056b = a0Var.f12028b;
            this.f12057c = a0Var.f12029c;
            this.f12058d = a0Var.f12030d;
            arrayList.addAll(a0Var.f12031e);
            arrayList2.addAll(a0Var.f12032f);
            this.f12061g = a0Var.f12033g;
            this.f12062h = a0Var.f12034h;
            this.f12063i = a0Var.f12035i;
            this.f12065k = a0Var.f12037k;
            this.f12064j = a0Var.f12036j;
            this.f12066l = a0Var.f12038l;
            this.f12067m = a0Var.f12039m;
            this.f12068n = a0Var.f12040n;
            this.f12069o = a0Var.f12041o;
            this.f12070p = a0Var.f12042p;
            this.f12071q = a0Var.f12043q;
            this.f12072r = a0Var.f12044r;
            this.f12073s = a0Var.f12045s;
            this.f12074t = a0Var.f12046t;
            this.f12075u = a0Var.f12047u;
            this.f12076v = a0Var.f12048v;
            this.f12077w = a0Var.f12049w;
            this.f12078x = a0Var.f12050x;
            this.f12079y = a0Var.f12051y;
            this.f12080z = a0Var.f12052z;
            this.f12053A = a0Var.f12025A;
            this.f12054B = a0Var.f12026B;
        }
    }
}
