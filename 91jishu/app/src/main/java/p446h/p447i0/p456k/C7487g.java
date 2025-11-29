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
import org.openjsse.javax.net.ssl.SSLParameters;
import org.openjsse.net.ssl.OpenJSSE;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.EnumC7298b0;

/* renamed from: h.i0.k.g */
/* loaded from: classes2.dex */
public final class C7487g extends C7489h {

    /* renamed from: d */
    private static final boolean f30076d;

    /* renamed from: e */
    public static final C7488a f30077e;

    /* renamed from: f */
    private final Provider f30078f;

    /* renamed from: h.i0.k.g$a */
    /* loaded from: classes2.dex */
    public static final class C7488a {
        private C7488a() {
        }

        public /* synthetic */ C7488a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final C7487g m932a() {
            if (m931b()) {
                return new C7487g(null);
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m931b() {
            return C7487g.f30076d;
        }
    }

    static {
        C7488a c7488a = new C7488a(null);
        f30077e = c7488a;
        boolean z = false;
        try {
            Class.forName("org.openjsse.net.ssl.OpenJSSE", false, c7488a.getClass().getClassLoader());
            z = true;
        } catch (ClassNotFoundException unused) {
        }
        f30076d = z;
    }

    private C7487g() {
        this.f30078f = new OpenJSSE();
    }

    public /* synthetic */ C7487g(C7256g c7256g) {
        this();
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: e */
    public void mo926e(SSLSocket sSLSocket, String str, List<EnumC7298b0> list) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        C7261l.m1863e(list, "protocols");
        if (!(sSLSocket instanceof org.openjsse.javax.net.ssl.SSLSocket)) {
            super.mo926e(sSLSocket, str, list);
            return;
        }
        org.openjsse.javax.net.ssl.SSLSocket sSLSocket2 = (org.openjsse.javax.net.ssl.SSLSocket) sSLSocket;
        SSLParameters sSLParameters = sSLSocket2.getSSLParameters();
        if (!(sSLParameters instanceof SSLParameters)) {
            return;
        }
        Object[] array = C7489h.f30081c.m913b(list).toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        sSLParameters.setApplicationProtocols((String[]) array);
        sSLSocket2.setSSLParameters(sSLParameters);
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: h */
    public String mo923h(SSLSocket sSLSocket) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        if (sSLSocket instanceof org.openjsse.javax.net.ssl.SSLSocket) {
            String applicationProtocol = ((org.openjsse.javax.net.ssl.SSLSocket) sSLSocket).getApplicationProtocol();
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
        SSLContext sSLContext = SSLContext.getInstance("TLSv1.3", this.f30078f);
        C7261l.m1864d(sSLContext, "SSLContext.getInstance(\"TLSv1.3\", provider)");
        return sSLContext;
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: p */
    public X509TrustManager mo915p() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm(), this.f30078f);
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
