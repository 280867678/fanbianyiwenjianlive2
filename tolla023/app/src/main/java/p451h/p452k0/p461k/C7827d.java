package p451h.p452k0.p461k;

import java.security.KeyStore;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.conscrypt.Conscrypt;
import org.conscrypt.ConscryptHostnameVerifier;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.EnumC7641b0;

/* renamed from: h.k0.k.d */
/* loaded from: classes2.dex */
public final class C7827d extends C7837h {

    /* renamed from: d */
    private static final boolean f30824d;

    /* renamed from: e */
    public static final C7828a f30825e;

    /* renamed from: f */
    private final Provider f30826f;

    /* renamed from: h.k0.k.d$a */
    /* loaded from: classes2.dex */
    public static final class C7828a {
        private C7828a() {
        }

        public /* synthetic */ C7828a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final boolean m1042a(int i, int i2, int i3) {
            Conscrypt.Version version = Conscrypt.version();
            return version.major() != i ? version.major() > i : version.minor() != i2 ? version.minor() > i2 : version.patch() >= i3;
        }

        /* renamed from: b */
        public final C7827d m1041b() {
            if (m1040c()) {
                return new C7827d(null);
            }
            return null;
        }

        /* renamed from: c */
        public final boolean m1040c() {
            return C7827d.f30824d;
        }
    }

    /* renamed from: h.k0.k.d$b */
    /* loaded from: classes2.dex */
    public static final class C7829b implements ConscryptHostnameVerifier {

        /* renamed from: a */
        public static final C7829b f30827a = new C7829b();

        private C7829b() {
        }
    }

    static {
        C7828a c7828a = new C7828a(null);
        f30825e = c7828a;
        boolean z = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, c7828a.getClass().getClassLoader());
            if (Conscrypt.isAvailable()) {
                if (c7828a.m1042a(2, 1, 0)) {
                    z = true;
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        f30824d = z;
    }

    private C7827d() {
        Provider newProvider = Conscrypt.newProvider();
        C7603l.m1981d(newProvider, "Conscrypt.newProvider()");
        this.f30826f = newProvider;
    }

    public /* synthetic */ C7827d(C7598g c7598g) {
        this();
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: e */
    public void mo1026e(SSLSocket sSLSocket, String str, List<EnumC7641b0> list) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        C7603l.m1980e(list, "protocols");
        if (!Conscrypt.isConscrypt(sSLSocket)) {
            super.mo1026e(sSLSocket, str, list);
            return;
        }
        Conscrypt.setUseSessionTickets(sSLSocket, true);
        Object[] array = C7837h.f30844c.m1013b(list).toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: h */
    public String mo1023h(SSLSocket sSLSocket) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket) ? Conscrypt.getApplicationProtocol(sSLSocket) : super.mo1023h(sSLSocket);
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: n */
    public SSLContext mo1017n() {
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.f30826f);
        C7603l.m1981d(sSLContext, "SSLContext.getInstance(\"TLS\", provider)");
        return sSLContext;
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: o */
    public SSLSocketFactory mo1016o(X509TrustManager x509TrustManager) {
        C7603l.m1980e(x509TrustManager, "trustManager");
        SSLContext mo1017n = mo1017n();
        mo1017n.init(null, new TrustManager[]{x509TrustManager}, null);
        SSLSocketFactory socketFactory = mo1017n.getSocketFactory();
        C7603l.m1981d(socketFactory, "newSSLContext().apply {\n…null)\n    }.socketFactory");
        return socketFactory;
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: p */
    public X509TrustManager mo1015p() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        C7603l.m1981d(trustManagerFactory, "TrustManagerFactory.getI…(null as KeyStore?)\n    }");
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        C7603l.m1982c(trustManagers);
        boolean z = true;
        if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
            z = false;
        }
        if (z) {
            TrustManager trustManager = trustManagers[0];
            Objects.requireNonNull(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
            Conscrypt.setHostnameVerifier(x509TrustManager, C7829b.f30827a);
            return x509TrustManager;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unexpected default trust managers: ");
        String arrays = Arrays.toString(trustManagers);
        C7603l.m1981d(arrays, "java.util.Arrays.toString(this)");
        sb.append(arrays);
        throw new IllegalStateException(sb.toString().toString());
    }
}
