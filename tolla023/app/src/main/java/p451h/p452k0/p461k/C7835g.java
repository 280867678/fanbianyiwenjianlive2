package p451h.p452k0.p461k;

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
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.EnumC7641b0;

/* renamed from: h.k0.k.g */
/* loaded from: classes2.dex */
public final class C7835g extends C7837h {

    /* renamed from: d */
    private static final boolean f30839d;

    /* renamed from: e */
    public static final C7836a f30840e;

    /* renamed from: f */
    private final Provider f30841f;

    /* renamed from: h.k0.k.g$a */
    /* loaded from: classes2.dex */
    public static final class C7836a {
        private C7836a() {
        }

        public /* synthetic */ C7836a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final C7835g m1032a() {
            if (m1031b()) {
                return new C7835g(null);
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m1031b() {
            return C7835g.f30839d;
        }
    }

    static {
        C7836a c7836a = new C7836a(null);
        f30840e = c7836a;
        boolean z = false;
        try {
            Class.forName("org.openjsse.net.ssl.OpenJSSE", false, c7836a.getClass().getClassLoader());
            z = true;
        } catch (ClassNotFoundException unused) {
        }
        f30839d = z;
    }

    private C7835g() {
        this.f30841f = new OpenJSSE();
    }

    public /* synthetic */ C7835g(C7598g c7598g) {
        this();
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: e */
    public void mo1026e(SSLSocket sSLSocket, String str, List<EnumC7641b0> list) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        C7603l.m1980e(list, "protocols");
        if (!(sSLSocket instanceof org.openjsse.javax.net.ssl.SSLSocket)) {
            super.mo1026e(sSLSocket, str, list);
            return;
        }
        org.openjsse.javax.net.ssl.SSLSocket sSLSocket2 = (org.openjsse.javax.net.ssl.SSLSocket) sSLSocket;
        SSLParameters sSLParameters = sSLSocket2.getSSLParameters();
        if (!(sSLParameters instanceof SSLParameters)) {
            return;
        }
        Object[] array = C7837h.f30844c.m1013b(list).toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        sSLParameters.setApplicationProtocols((String[]) array);
        sSLSocket2.setSSLParameters(sSLParameters);
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: h */
    public String mo1023h(SSLSocket sSLSocket) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        if (sSLSocket instanceof org.openjsse.javax.net.ssl.SSLSocket) {
            String applicationProtocol = ((org.openjsse.javax.net.ssl.SSLSocket) sSLSocket).getApplicationProtocol();
            if (applicationProtocol == null || (applicationProtocol.hashCode() == 0 && applicationProtocol.equals(""))) {
                return null;
            }
            return applicationProtocol;
        }
        return super.mo1023h(sSLSocket);
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: n */
    public SSLContext mo1017n() {
        SSLContext sSLContext = SSLContext.getInstance("TLSv1.3", this.f30841f);
        C7603l.m1981d(sSLContext, "SSLContext.getInstance(\"TLSv1.3\", provider)");
        return sSLContext;
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: p */
    public X509TrustManager mo1015p() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm(), this.f30841f);
        trustManagerFactory.init((KeyStore) null);
        C7603l.m1981d(trustManagerFactory, "factory");
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        C7603l.m1982c(trustManagers);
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
        C7603l.m1981d(arrays, "java.util.Arrays.toString(this)");
        sb.append(arrays);
        throw new IllegalStateException(sb.toString().toString());
    }
}
