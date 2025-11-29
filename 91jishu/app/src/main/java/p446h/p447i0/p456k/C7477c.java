package p446h.p447i0.p456k;

import java.security.KeyStore;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import org.bouncycastle.jsse.provider.BouncyCastleJsseProvider;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.EnumC7298b0;

/* renamed from: h.i0.k.c */
/* loaded from: classes2.dex */
public final class C7477c extends C7489h {

    /* renamed from: d */
    private static final boolean f30058d;

    /* renamed from: e */
    public static final C7478a f30059e;

    /* renamed from: f */
    private final Provider f30060f;

    /* renamed from: h.i0.k.c$a */
    /* loaded from: classes2.dex */
    public static final class C7478a {
        private C7478a() {
        }

        public /* synthetic */ C7478a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final C7477c m945a() {
            if (m944b()) {
                return new C7477c(null);
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m944b() {
            return C7477c.f30058d;
        }
    }

    static {
        C7478a c7478a = new C7478a(null);
        f30059e = c7478a;
        boolean z = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, c7478a.getClass().getClassLoader());
            z = true;
        } catch (ClassNotFoundException unused) {
        }
        f30058d = z;
    }

    private C7477c() {
        this.f30060f = new BouncyCastleJsseProvider();
    }

    public /* synthetic */ C7477c(C7256g c7256g) {
        this();
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: e */
    public void mo926e(SSLSocket sSLSocket, String str, List<EnumC7298b0> list) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        C7261l.m1863e(list, "protocols");
        if (!(sSLSocket instanceof BCSSLSocket)) {
            super.mo926e(sSLSocket, str, list);
            return;
        }
        BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
        BCSSLParameters parameters = bCSSLSocket.getParameters();
        List<String> m913b = C7489h.f30081c.m913b(list);
        C7261l.m1864d(parameters, "sslParameters");
        Object[] array = m913b.toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        parameters.setApplicationProtocols((String[]) array);
        bCSSLSocket.setParameters(parameters);
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: h */
    public String mo923h(SSLSocket sSLSocket) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        if (sSLSocket instanceof BCSSLSocket) {
            String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
            if (applicationProtocol == null || (applicationProtocol.hashCode() == 0 && applicationProtocol.equals(""))) {
                return null;
            }
            return applicationProtocol;
        }
        return super.mo923h(sSLSocket);
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: n */
    public SSLContext mo917n() {
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.f30060f);
        C7261l.m1864d(sSLContext, "SSLContext.getInstance(\"TLS\", provider)");
        return sSLContext;
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: p */
    public X509TrustManager mo915p() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("PKIX", "BCJSSE");
        trustManagerFactory.init((KeyStore) null);
        C7261l.m1864d(trustManagerFactory, "factory");
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        C7261l.m1865c(trustManagers);
        boolean z = true;
        if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
            z = false;
        }
        if (z) {
            TrustManager trustManager = trustManagers[0];
            Objects.requireNonNull(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            return (X509TrustManager) trustManager;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unexpected default trust managers: ");
        String arrays = Arrays.toString(trustManagers);
        C7261l.m1864d(arrays, "java.util.Arrays.toString(this)");
        sb.append(arrays);
        throw new IllegalStateException(sb.toString().toString());
    }
}
