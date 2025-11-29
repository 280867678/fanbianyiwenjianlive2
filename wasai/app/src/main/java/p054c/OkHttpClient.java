package p054c;

import com.pili.pldroid.player.AVOptions;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import p054c.EventListener;
import p054c.Headers;
import p054c.Response;
import p054c.p055a.Internal;
import p054c.p055a.Util;
import p054c.p055a.p056a.InternalCache;
import p054c.p055a.p057b.RealConnection;
import p054c.p055a.p057b.RouteDatabase;
import p054c.p055a.p057b.StreamAllocation;
import p054c.p055a.p064i.CertificateChainCleaner;
import p054c.p055a.p064i.OkHostnameVerifier;

/* renamed from: c.x */
/* loaded from: classes.dex */
public class OkHttpClient implements Cloneable {

    /* renamed from: a */
    static final List<Protocol> f5115a = Util.m21466a(Protocol.HTTP_2, Protocol.HTTP_1_1);

    /* renamed from: b */
    static final List<ConnectionSpec> f5116b = Util.m21466a(ConnectionSpec.f5020a, ConnectionSpec.f5022c);

    /* renamed from: A */
    final int f5117A;

    /* renamed from: B */
    final int f5118B;

    /* renamed from: C */
    final int f5119C;

    /* renamed from: c */
    final Dispatcher f5120c;
    @Nullable

    /* renamed from: d */
    final Proxy f5121d;

    /* renamed from: e */
    final List<Protocol> f5122e;

    /* renamed from: f */
    final List<ConnectionSpec> f5123f;

    /* renamed from: g */
    final List<Interceptor> f5124g;

    /* renamed from: h */
    final List<Interceptor> f5125h;

    /* renamed from: i */
    final EventListener.AbstractC0890a f5126i;

    /* renamed from: j */
    final ProxySelector f5127j;

    /* renamed from: k */
    final CookieJar f5128k;
    @Nullable

    /* renamed from: l */
    final C0879c f5129l;
    @Nullable

    /* renamed from: m */
    final InternalCache f5130m;

    /* renamed from: n */
    final SocketFactory f5131n;
    @Nullable

    /* renamed from: o */
    final SSLSocketFactory f5132o;
    @Nullable

    /* renamed from: p */
    final CertificateChainCleaner f5133p;

    /* renamed from: q */
    final HostnameVerifier f5134q;

    /* renamed from: r */
    final CertificatePinner f5135r;

    /* renamed from: s */
    final Authenticator f5136s;

    /* renamed from: t */
    final Authenticator f5137t;

    /* renamed from: u */
    final ConnectionPool f5138u;

    /* renamed from: v */
    final Dns f5139v;

    /* renamed from: w */
    final boolean f5140w;

    /* renamed from: x */
    final boolean f5141x;

    /* renamed from: y */
    final boolean f5142y;

    /* renamed from: z */
    final int f5143z;

    static {
        Internal.f4425a = new Internal() { // from class: c.x.1
            @Override // p054c.p055a.Internal
            /* renamed from: a */
            public void mo20920a(Headers.C0892a aVar, String str) {
                aVar.m21038a(str);
            }

            @Override // p054c.p055a.Internal
            /* renamed from: a */
            public void mo20919a(Headers.C0892a aVar, String str, String str2) {
                aVar.m21035b(str, str2);
            }

            @Override // p054c.p055a.Internal
            /* renamed from: a */
            public boolean mo20924a(ConnectionPool jVar, RealConnection cVar) {
                return jVar.m21096b(cVar);
            }

            @Override // p054c.p055a.Internal
            /* renamed from: a */
            public RealConnection mo20922a(ConnectionPool jVar, Address aVar, StreamAllocation gVar, Route aeVar) {
                return jVar.m21097a(aVar, gVar, aeVar);
            }

            @Override // p054c.p055a.Internal
            /* renamed from: a */
            public boolean mo20927a(Address aVar, Address aVar2) {
                return aVar.m21574a(aVar2);
            }

            @Override // p054c.p055a.Internal
            /* renamed from: a */
            public Socket mo20923a(ConnectionPool jVar, Address aVar, StreamAllocation gVar) {
                return jVar.m21098a(aVar, gVar);
            }

            @Override // p054c.p055a.Internal
            /* renamed from: b */
            public void mo20918b(ConnectionPool jVar, RealConnection cVar) {
                jVar.m21100a(cVar);
            }

            @Override // p054c.p055a.Internal
            /* renamed from: a */
            public RouteDatabase mo20925a(ConnectionPool jVar) {
                return jVar.f5013a;
            }

            @Override // p054c.p055a.Internal
            /* renamed from: a */
            public int mo20926a(Response.C0876a aVar) {
                return aVar.f4839c;
            }

            @Override // p054c.p055a.Internal
            /* renamed from: a */
            public void mo20921a(ConnectionSpec kVar, SSLSocket sSLSocket, boolean z) {
                kVar.m21093a(sSLSocket, z);
            }
        };
    }

    public OkHttpClient() {
        this(new C0899a());
    }

    OkHttpClient(C0899a aVar) {
        this.f5120c = aVar.f5145a;
        this.f5121d = aVar.f5146b;
        this.f5122e = aVar.f5147c;
        this.f5123f = aVar.f5148d;
        this.f5124g = Util.m21467a(aVar.f5149e);
        this.f5125h = Util.m21467a(aVar.f5150f);
        this.f5126i = aVar.f5151g;
        this.f5127j = aVar.f5152h;
        this.f5128k = aVar.f5153i;
        this.f5129l = aVar.f5154j;
        this.f5130m = aVar.f5155k;
        this.f5131n = aVar.f5156l;
        boolean z = false;
        for (ConnectionSpec kVar : this.f5123f) {
            z = z || kVar.m21095a();
        }
        if (aVar.f5157m != null || !z) {
            this.f5132o = aVar.f5157m;
            this.f5133p = aVar.f5158n;
        } else {
            X509TrustManager z2 = m20928z();
            this.f5132o = m20953a(z2);
            this.f5133p = CertificateChainCleaner.m21214a(z2);
        }
        this.f5134q = aVar.f5159o;
        this.f5135r = aVar.f5160p.m21115a(this.f5133p);
        this.f5136s = aVar.f5161q;
        this.f5137t = aVar.f5162r;
        this.f5138u = aVar.f5163s;
        this.f5139v = aVar.f5164t;
        this.f5140w = aVar.f5165u;
        this.f5141x = aVar.f5166v;
        this.f5142y = aVar.f5167w;
        this.f5143z = aVar.f5168x;
        this.f5117A = aVar.f5169y;
        this.f5118B = aVar.f5170z;
        this.f5119C = aVar.f5144A;
    }

    /* renamed from: z */
    private X509TrustManager m20928z() {
        try {
            TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            instance.init((KeyStore) null);
            TrustManager[] trustManagers = instance.getTrustManagers();
            if (trustManagers.length == 1 && (trustManagers[0] instanceof X509TrustManager)) {
                return (X509TrustManager) trustManagers[0];
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (GeneralSecurityException unused) {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    private SSLSocketFactory m20953a(X509TrustManager x509TrustManager) {
        try {
            SSLContext instance = SSLContext.getInstance("TLS");
            instance.init(null, new TrustManager[]{x509TrustManager}, null);
            return instance.getSocketFactory();
        } catch (GeneralSecurityException unused) {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    public int m20955a() {
        return this.f5143z;
    }

    /* renamed from: b */
    public int m20952b() {
        return this.f5117A;
    }

    /* renamed from: c */
    public int m20951c() {
        return this.f5118B;
    }

    /* renamed from: d */
    public Proxy m20950d() {
        return this.f5121d;
    }

    /* renamed from: e */
    public ProxySelector m20949e() {
        return this.f5127j;
    }

    /* renamed from: f */
    public CookieJar m20948f() {
        return this.f5128k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public InternalCache m20947g() {
        C0879c cVar = this.f5129l;
        return cVar != null ? cVar.f4863a : this.f5130m;
    }

    /* renamed from: h */
    public Dns m20946h() {
        return this.f5139v;
    }

    /* renamed from: i */
    public SocketFactory m20945i() {
        return this.f5131n;
    }

    /* renamed from: j */
    public SSLSocketFactory m20944j() {
        return this.f5132o;
    }

    /* renamed from: k */
    public HostnameVerifier m20943k() {
        return this.f5134q;
    }

    /* renamed from: l */
    public CertificatePinner m20942l() {
        return this.f5135r;
    }

    /* renamed from: m */
    public Authenticator m20941m() {
        return this.f5137t;
    }

    /* renamed from: n */
    public Authenticator m20940n() {
        return this.f5136s;
    }

    /* renamed from: o */
    public ConnectionPool m20939o() {
        return this.f5138u;
    }

    /* renamed from: p */
    public boolean m20938p() {
        return this.f5140w;
    }

    /* renamed from: q */
    public boolean m20937q() {
        return this.f5141x;
    }

    /* renamed from: r */
    public boolean m20936r() {
        return this.f5142y;
    }

    /* renamed from: s */
    public Dispatcher m20935s() {
        return this.f5120c;
    }

    /* renamed from: t */
    public List<Protocol> m20934t() {
        return this.f5122e;
    }

    /* renamed from: u */
    public List<ConnectionSpec> m20933u() {
        return this.f5123f;
    }

    /* renamed from: v */
    public List<Interceptor> m20932v() {
        return this.f5124g;
    }

    /* renamed from: w */
    public List<Interceptor> m20931w() {
        return this.f5125h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: x */
    public EventListener.AbstractC0890a m20930x() {
        return this.f5126i;
    }

    /* renamed from: a */
    public Call m20954a(Request aaVar) {
        return new RealCall(this, aaVar, false);
    }

    /* renamed from: y */
    public C0899a m20929y() {
        return new C0899a(this);
    }

    /* compiled from: OkHttpClient.java */
    /* renamed from: c.x$a */
    /* loaded from: classes.dex */
    public static final class C0899a {

        /* renamed from: A */
        int f5144A;

        /* renamed from: a */
        Dispatcher f5145a;
        @Nullable

        /* renamed from: b */
        Proxy f5146b;

        /* renamed from: c */
        List<Protocol> f5147c;

        /* renamed from: d */
        List<ConnectionSpec> f5148d;

        /* renamed from: e */
        final List<Interceptor> f5149e;

        /* renamed from: f */
        final List<Interceptor> f5150f;

        /* renamed from: g */
        EventListener.AbstractC0890a f5151g;

        /* renamed from: h */
        ProxySelector f5152h;

        /* renamed from: i */
        CookieJar f5153i;
        @Nullable

        /* renamed from: j */
        C0879c f5154j;
        @Nullable

        /* renamed from: k */
        InternalCache f5155k;

        /* renamed from: l */
        SocketFactory f5156l;
        @Nullable

        /* renamed from: m */
        SSLSocketFactory f5157m;
        @Nullable

        /* renamed from: n */
        CertificateChainCleaner f5158n;

        /* renamed from: o */
        HostnameVerifier f5159o;

        /* renamed from: p */
        CertificatePinner f5160p;

        /* renamed from: q */
        Authenticator f5161q;

        /* renamed from: r */
        Authenticator f5162r;

        /* renamed from: s */
        ConnectionPool f5163s;

        /* renamed from: t */
        Dns f5164t;

        /* renamed from: u */
        boolean f5165u;

        /* renamed from: v */
        boolean f5166v;

        /* renamed from: w */
        boolean f5167w;

        /* renamed from: x */
        int f5168x;

        /* renamed from: y */
        int f5169y;

        /* renamed from: z */
        int f5170z;

        public C0899a() {
            this.f5149e = new ArrayList();
            this.f5150f = new ArrayList();
            this.f5145a = new Dispatcher();
            this.f5147c = OkHttpClient.f5115a;
            this.f5148d = OkHttpClient.f5116b;
            this.f5151g = EventListener.m21056a(EventListener.f5054a);
            this.f5152h = ProxySelector.getDefault();
            this.f5153i = CookieJar.f5045a;
            this.f5156l = SocketFactory.getDefault();
            this.f5159o = OkHostnameVerifier.f4801a;
            this.f5160p = CertificatePinner.f4888a;
            this.f5161q = Authenticator.f4862a;
            this.f5162r = Authenticator.f4862a;
            this.f5163s = new ConnectionPool();
            this.f5164t = Dns.f5053a;
            this.f5165u = true;
            this.f5166v = true;
            this.f5167w = true;
            this.f5168x = 10000;
            this.f5169y = 10000;
            this.f5170z = 10000;
            this.f5144A = 0;
        }

        C0899a(OkHttpClient xVar) {
            this.f5149e = new ArrayList();
            this.f5150f = new ArrayList();
            this.f5145a = xVar.f5120c;
            this.f5146b = xVar.f5121d;
            this.f5147c = xVar.f5122e;
            this.f5148d = xVar.f5123f;
            this.f5149e.addAll(xVar.f5124g);
            this.f5150f.addAll(xVar.f5125h);
            this.f5151g = xVar.f5126i;
            this.f5152h = xVar.f5127j;
            this.f5153i = xVar.f5128k;
            this.f5155k = xVar.f5130m;
            this.f5154j = xVar.f5129l;
            this.f5156l = xVar.f5131n;
            this.f5157m = xVar.f5132o;
            this.f5158n = xVar.f5133p;
            this.f5159o = xVar.f5134q;
            this.f5160p = xVar.f5135r;
            this.f5161q = xVar.f5136s;
            this.f5162r = xVar.f5137t;
            this.f5163s = xVar.f5138u;
            this.f5164t = xVar.f5139v;
            this.f5165u = xVar.f5140w;
            this.f5166v = xVar.f5141x;
            this.f5167w = xVar.f5142y;
            this.f5168x = xVar.f5143z;
            this.f5169y = xVar.f5117A;
            this.f5170z = xVar.f5118B;
            this.f5144A = xVar.f5119C;
        }

        /* renamed from: a */
        public C0899a m20916a(long j, TimeUnit timeUnit) {
            this.f5168x = m20914a(AVOptions.KEY_PREPARE_TIMEOUT, j, timeUnit);
            return this;
        }

        /* renamed from: b */
        public C0899a m20910b(long j, TimeUnit timeUnit) {
            this.f5169y = m20914a(AVOptions.KEY_PREPARE_TIMEOUT, j, timeUnit);
            return this;
        }

        /* renamed from: c */
        public C0899a m20908c(long j, TimeUnit timeUnit) {
            this.f5170z = m20914a(AVOptions.KEY_PREPARE_TIMEOUT, j, timeUnit);
            return this;
        }

        /* renamed from: a */
        private static int m20914a(String str, long j, TimeUnit timeUnit) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i < 0) {
                throw new IllegalArgumentException(str + " < 0");
            } else if (timeUnit != null) {
                long millis = timeUnit.toMillis(j);
                if (millis > 2147483647L) {
                    throw new IllegalArgumentException(str + " too large.");
                } else if (millis != 0 || i <= 0) {
                    return (int) millis;
                } else {
                    throw new IllegalArgumentException(str + " too small.");
                }
            } else {
                throw new NullPointerException("unit == null");
            }
        }

        /* renamed from: a */
        public C0899a m20912a(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            if (sSLSocketFactory == null) {
                throw new NullPointerException("sslSocketFactory == null");
            } else if (x509TrustManager != null) {
                this.f5157m = sSLSocketFactory;
                this.f5158n = CertificateChainCleaner.m21214a(x509TrustManager);
                return this;
            } else {
                throw new NullPointerException("trustManager == null");
            }
        }

        /* renamed from: a */
        public C0899a m20913a(HostnameVerifier hostnameVerifier) {
            if (hostnameVerifier != null) {
                this.f5159o = hostnameVerifier;
                return this;
            }
            throw new NullPointerException("hostnameVerifier == null");
        }

        /* renamed from: a */
        public C0899a m20911a(boolean z) {
            this.f5165u = z;
            return this;
        }

        /* renamed from: b */
        public C0899a m20909b(boolean z) {
            this.f5166v = z;
            return this;
        }

        /* renamed from: a */
        public C0899a m20915a(Interceptor uVar) {
            this.f5149e.add(uVar);
            return this;
        }

        /* renamed from: a */
        public OkHttpClient m20917a() {
            return new OkHttpClient(this);
        }
    }
}
