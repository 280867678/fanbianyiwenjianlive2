package p446h.p447i0.p456k;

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
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.EnumC7298b0;

/* renamed from: h.i0.k.d */
/* loaded from: classes2.dex */
public final class C7479d extends C7489h {

    /* renamed from: d */
    private static final boolean f30061d;

    /* renamed from: e */
    public static final C7480a f30062e;

    /* renamed from: f */
    private final Provider f30063f;

    /* renamed from: h.i0.k.d$a */
    /* loaded from: classes2.dex */
    public static final class C7480a {
        private C7480a() {
        }

        public /* synthetic */ C7480a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final boolean m942a(int i, int i2, int i3) {
            Conscrypt.Version version = Conscrypt.version();
            return version.major() != i ? version.major() > i : version.minor() != i2 ? version.minor() > i2 : version.patch() >= i3;
        }

        /* renamed from: b */
        public final C7479d m941b() {
            if (m940c()) {
                return new C7479d(null);
            }
            return null;
        }

        /* renamed from: c */
        public final boolean m940c() {
            return C7479d.f30061d;
        }
    }

    /* renamed from: h.i0.k.d$b */
    /* loaded from: classes2.dex */
    public static final class C7481b implements ConscryptHostnameVerifier {

        /* renamed from: a */
        public static final C7481b f30064a = new C7481b();

        private C7481b() {
        }
    }

    static {
        C7480a c7480a = new C7480a(null);
        f30062e = c7480a;
        boolean z = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, c7480a.getClass().getClassLoader());
            if (Conscrypt.isAvailable()) {
                if (c7480a.m942a(2, 1, 0)) {
                    z = true;
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        f30061d = z;
    }

    private C7479d() {
        Provider newProvider = Conscrypt.newProvider();
        C7261l.m1864d(newProvider, "Conscrypt.newProvider()");
        this.f30063f = newProvider;
    }

    public /* synthetic */ C7479d(C7256g c7256g) {
        this();
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: e */
    public void mo926e(SSLSocket sSLSocket, String str, List<EnumC7298b0> list) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        C7261l.m1863e(list, "protocols");
        if (!Conscrypt.isConscrypt(sSLSocket)) {
            super.mo926e(sSLSocket, str, list);
            return;
        }
        Conscrypt.setUseSessionTickets(sSLSocket, true);
        Object[] array = C7489h.f30081c.m913b(list).toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: h */
    public String mo923h(SSLSocket sSLSocket) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket) ? Conscrypt.getApplicationProtocol(sSLSocket) : super.mo923h(sSLSocket);
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: n */
    public SSLContext mo917n() {
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.f30063f);
        C7261l.m1864d(sSLContext, "SSLContext.getInstance(\"TLS\", provider)");
        return sSLContext;
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: o */
    public SSLSocketFactory mo916o(X509TrustManager x509TrustManager) {
        C7261l.m1863e(x509TrustManager, "trustManager");
        SSLContext mo917n = mo917n();
        mo917n.init(null, new TrustManager[]{x509TrustManager}, null);
        SSLSocketFactory socketFactory = mo917n.getSocketFactory();
        C7261l.m1864d(socketFactory, "newSSLContext().apply {\n…null)\n    }.socketFactory");
        return socketFactory;
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: p */
    public X509TrustManager mo915p() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        C7261l.m1864d(trustManagerFactory, "TrustManagerFactory.getI…(null as KeyStore?)\n    }");
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        C7261l.m1865c(trustManagers);
        boolean z = true;
        if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
            z = false;
        }
        if (z) {
            TrustManager trustManager = trustManagers[0];
            Objects.requireNonNull(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
            Conscrypt.setHostnameVerifier(x509TrustManager, C7481b.f30064a);
            return x509TrustManager;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unexpected default trust managers: ");
        String arrays = Arrays.toString(trustManagers);
        C7261l.m1864d(arrays, "java.util.Arrays.toString(this)");
        sb.append(arrays);
        throw new IllegalStateException(sb.toString().toString());
    }
}
