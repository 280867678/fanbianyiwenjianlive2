package p448h.p449i0.p458k;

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
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.EnumC7271b0;

/* renamed from: h.i0.k.g */
/* loaded from: classes2.dex */
public final class C7460g extends C7462h {

    /* renamed from: d */
    private static final boolean f27227d;

    /* renamed from: e */
    public static final C7461a f27228e;

    /* renamed from: f */
    private final Provider f27229f;

    /* renamed from: h.i0.k.g$a */
    /* loaded from: classes2.dex */
    public static final class C7461a {
        private C7461a() {
        }

        public /* synthetic */ C7461a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final C7460g mo25759a() {
            if (mo25760b()) {
                return new C7460g(null);
            }
            return null;
        }

        /* renamed from: b */
        public final boolean mo25760b() {
            return C7460g.f27227d;
        }
    }

    static {
        C7461a c7461a = new C7461a(null);
        f27228e = c7461a;
        boolean z = false;
        try {
            Class.forName("org.openjsse.net.ssl.OpenJSSE", false, c7461a.getClass().getClassLoader());
            z = true;
        } catch (ClassNotFoundException unused) {
        }
        f27227d = z;
    }

    private C7460g() {
        this.f27229f = new OpenJSSE();
    }

    public /* synthetic */ C7460g(C7229g c7229g) {
        this();
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: e */
    public void mo25729e(SSLSocket sSLSocket, String str, List<EnumC7271b0> list) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        C7234l.m30617e(list, "protocols");
        if (!(sSLSocket instanceof org.openjsse.javax.net.ssl.SSLSocket)) {
            super.mo25729e(sSLSocket, str, list);
            return;
        }
        org.openjsse.javax.net.ssl.SSLSocket sSLSocket2 = (org.openjsse.javax.net.ssl.SSLSocket) sSLSocket;
        SSLParameters sSLParameters = sSLSocket2.getSSLParameters();
        if (!(sSLParameters instanceof SSLParameters)) {
            return;
        }
        Object[] array = C7462h.f27232c.mo25764b(list).toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        sSLParameters.setApplicationProtocols((String[]) array);
        sSLSocket2.setSSLParameters(sSLParameters);
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: h */
    public String mo25730h(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        if (sSLSocket instanceof org.openjsse.javax.net.ssl.SSLSocket) {
            String applicationProtocol = ((org.openjsse.javax.net.ssl.SSLSocket) sSLSocket).getApplicationProtocol();
            if (applicationProtocol == null || (applicationProtocol.hashCode() == 0 && applicationProtocol.equals(""))) {
                return null;
            }
            return applicationProtocol;
        }
        return super.mo25730h(sSLSocket);
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: n */
    public SSLContext mo25744n() {
        SSLContext sSLContext = SSLContext.getInstance("TLSv1.3", this.f27229f);
        C7234l.m30616d(sSLContext, "SSLContext.getInstance(\"TLSv1.3\", provider)");
        return sSLContext;
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: p */
    public X509TrustManager mo25745p() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm(), this.f27229f);
        trustManagerFactory.init((KeyStore) null);
        C7234l.m30616d(trustManagerFactory, "factory");
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        C7234l.m30615c(trustManagers);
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
        C7234l.m30616d(arrays, "java.util.Arrays.toString(this)");
        sb.append(arrays);
        throw new IllegalStateException(sb.toString().toString());
    }
}
