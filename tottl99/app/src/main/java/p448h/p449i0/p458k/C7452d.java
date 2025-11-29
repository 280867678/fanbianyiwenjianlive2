package p448h.p449i0.p458k;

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
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.EnumC7271b0;

/* renamed from: h.i0.k.d */
/* loaded from: classes2.dex */
public final class C7452d extends C7462h {

    /* renamed from: d */
    private static final boolean f27212d;

    /* renamed from: e */
    public static final C7453a f27213e;

    /* renamed from: f */
    private final Provider f27214f;

    /* renamed from: h.i0.k.d$a */
    /* loaded from: classes2.dex */
    public static final class C7453a {
        private C7453a() {
        }

        public /* synthetic */ C7453a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final boolean mo25749a(int i, int i2, int i3) {
            Conscrypt.Version version = Conscrypt.version();
            return version.major() != i ? version.major() > i : version.minor() != i2 ? version.minor() > i2 : version.patch() >= i3;
        }

        /* renamed from: b */
        public final C7452d mo25750b() {
            if (mo25751c()) {
                return new C7452d(null);
            }
            return null;
        }

        /* renamed from: c */
        public final boolean mo25751c() {
            return C7452d.f27212d;
        }
    }

    /* renamed from: h.i0.k.d$b */
    /* loaded from: classes2.dex */
    public static final class C7454b implements ConscryptHostnameVerifier {

        /* renamed from: a */
        public static final C7454b f27215a = new C7454b();

        private C7454b() {
        }
    }

    static {
        C7453a c7453a = new C7453a(null);
        f27213e = c7453a;
        boolean z = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, c7453a.getClass().getClassLoader());
            if (Conscrypt.isAvailable()) {
                if (c7453a.mo25749a(2, 1, 0)) {
                    z = true;
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        f27212d = z;
    }

    private C7452d() {
        Provider newProvider = Conscrypt.newProvider();
        C7234l.m30616d(newProvider, "Conscrypt.newProvider()");
        this.f27214f = newProvider;
    }

    public /* synthetic */ C7452d(C7229g c7229g) {
        this();
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: e */
    public void mo25729e(SSLSocket sSLSocket, String str, List<EnumC7271b0> list) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        C7234l.m30617e(list, "protocols");
        if (!Conscrypt.isConscrypt(sSLSocket)) {
            super.mo25729e(sSLSocket, str, list);
            return;
        }
        Conscrypt.setUseSessionTickets(sSLSocket, true);
        Object[] array = C7462h.f27232c.mo25764b(list).toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: h */
    public String mo25730h(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket) ? Conscrypt.getApplicationProtocol(sSLSocket) : super.mo25730h(sSLSocket);
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: n */
    public SSLContext mo25744n() {
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.f27214f);
        C7234l.m30616d(sSLContext, "SSLContext.getInstance(\"TLS\", provider)");
        return sSLContext;
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: o */
    public SSLSocketFactory mo25748o(X509TrustManager x509TrustManager) {
        C7234l.m30617e(x509TrustManager, "trustManager");
        SSLContext mo25744n = mo25744n();
        mo25744n.init(null, new TrustManager[]{x509TrustManager}, null);
        SSLSocketFactory socketFactory = mo25744n.getSocketFactory();
        C7234l.m30616d(socketFactory, "newSSLContext().apply {\n…null)\n    }.socketFactory");
        return socketFactory;
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: p */
    public X509TrustManager mo25745p() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        C7234l.m30616d(trustManagerFactory, "TrustManagerFactory.getI…(null as KeyStore?)\n    }");
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        C7234l.m30615c(trustManagers);
        boolean z = true;
        if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
            z = false;
        }
        if (z) {
            TrustManager trustManager = trustManagers[0];
            Objects.requireNonNull(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
            Conscrypt.setHostnameVerifier(x509TrustManager, C7454b.f27215a);
            return x509TrustManager;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unexpected default trust managers: ");
        String arrays = Arrays.toString(trustManagers);
        C7234l.m30616d(arrays, "java.util.Arrays.toString(this)");
        sb.append(arrays);
        throw new IllegalStateException(sb.toString().toString());
    }
}
