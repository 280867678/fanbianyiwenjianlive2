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
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import org.bouncycastle.jsse.provider.BouncyCastleJsseProvider;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.EnumC7271b0;

/* renamed from: h.i0.k.c */
/* loaded from: classes2.dex */
public final class C7450c extends C7462h {

    /* renamed from: d */
    private static final boolean f27209d;

    /* renamed from: e */
    public static final C7451a f27210e;

    /* renamed from: f */
    private final Provider f27211f;

    /* renamed from: h.i0.k.c$a */
    /* loaded from: classes2.dex */
    public static final class C7451a {
        private C7451a() {
        }

        public /* synthetic */ C7451a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final C7450c mo25746a() {
            if (mo25747b()) {
                return new C7450c(null);
            }
            return null;
        }

        /* renamed from: b */
        public final boolean mo25747b() {
            return C7450c.f27209d;
        }
    }

    static {
        C7451a c7451a = new C7451a(null);
        f27210e = c7451a;
        boolean z = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, c7451a.getClass().getClassLoader());
            z = true;
        } catch (ClassNotFoundException unused) {
        }
        f27209d = z;
    }

    private C7450c() {
        this.f27211f = new BouncyCastleJsseProvider();
    }

    public /* synthetic */ C7450c(C7229g c7229g) {
        this();
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: e */
    public void mo25729e(SSLSocket sSLSocket, String str, List<EnumC7271b0> list) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        C7234l.m30617e(list, "protocols");
        if (!(sSLSocket instanceof BCSSLSocket)) {
            super.mo25729e(sSLSocket, str, list);
            return;
        }
        BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
        BCSSLParameters parameters = bCSSLSocket.getParameters();
        List<String> mo25764b = C7462h.f27232c.mo25764b(list);
        C7234l.m30616d(parameters, "sslParameters");
        Object[] array = mo25764b.toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        parameters.setApplicationProtocols((String[]) array);
        bCSSLSocket.setParameters(parameters);
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: h */
    public String mo25730h(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        if (sSLSocket instanceof BCSSLSocket) {
            String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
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
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.f27211f);
        C7234l.m30616d(sSLContext, "SSLContext.getInstance(\"TLS\", provider)");
        return sSLContext;
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: p */
    public X509TrustManager mo25745p() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("PKIX", "BCJSSE");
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
