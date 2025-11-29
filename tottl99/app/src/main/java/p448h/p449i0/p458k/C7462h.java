package p448h.p449i0.p458k;

import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.Provider;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import p423f.p427s.C7144m;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.C7265a0;
import p448h.EnumC7271b0;
import p448h.p449i0.p458k.p459i.C7468c;
import p448h.p449i0.p461m.AbstractC7491c;
import p448h.p449i0.p461m.AbstractC7494e;
import p448h.p449i0.p461m.C7488a;
import p448h.p449i0.p461m.C7490b;
import p462i.C7557f;

/* renamed from: h.i0.k.h */
/* loaded from: classes2.dex */
public class C7462h {

    /* renamed from: a */
    private static volatile C7462h f27230a;

    /* renamed from: b */
    private static final Logger f27231b = Logger.getLogger(C7265a0.class.getName());

    /* renamed from: c */
    public static final C7463a f27232c;

    /* renamed from: h.i0.k.h$a */
    /* loaded from: classes2.dex */
    public static final class C7463a {
        private C7463a() {
        }

        public /* synthetic */ C7463a(C7229g c7229g) {
            this();
        }

        /* renamed from: d */
        private final C7462h m31723d() {
            C7468c.f27239c.mo25779b();
            C7462h mo25732a = C7445a.f27201e.mo25732a();
            if (mo25732a != null) {
                return mo25732a;
            }
            C7462h mo25738a = C7447b.f27204e.mo25738a();
            C7234l.m30615c(mo25738a);
            return mo25738a;
        }

        /* renamed from: e */
        private final C7462h m31724e() {
            C7460g mo25759a;
            C7450c mo25746a;
            C7452d mo25750b;
            if (!m31727j() || (mo25750b = C7452d.f27213e.mo25750b()) == null) {
                if (m31726i() && (mo25746a = C7450c.f27210e.mo25746a()) != null) {
                    return mo25746a;
                }
                if (m31728k() && (mo25759a = C7460g.f27228e.mo25759a()) != null) {
                    return mo25759a;
                }
                C7458f mo25757a = C7458f.f27226e.mo25757a();
                if (mo25757a != null) {
                    return mo25757a;
                }
                C7462h mo25756a = C7455e.f27216d.mo25756a();
                return mo25756a != null ? mo25756a : new C7462h();
            }
            return mo25750b;
        }

        /* renamed from: f */
        public final C7462h m31725f() {
            return mo25767h() ? m31723d() : m31724e();
        }

        /* renamed from: i */
        private final boolean m31726i() {
            Provider provider = Security.getProviders()[0];
            C7234l.m30616d(provider, "Security.getProviders()[0]");
            return C7234l.m30613a("BC", provider.getName());
        }

        /* renamed from: j */
        private final boolean m31727j() {
            Provider provider = Security.getProviders()[0];
            C7234l.m30616d(provider, "Security.getProviders()[0]");
            return C7234l.m30613a("Conscrypt", provider.getName());
        }

        /* renamed from: k */
        private final boolean m31728k() {
            Provider provider = Security.getProviders()[0];
            C7234l.m30616d(provider, "Security.getProviders()[0]");
            return C7234l.m30613a("OpenJSSE", provider.getName());
        }

        /* renamed from: b */
        public final List<String> mo25764b(List<? extends EnumC7271b0> list) {
            int m30495p;
            C7234l.m30617e(list, "protocols");
            ArrayList<EnumC7271b0> arrayList = new ArrayList();
            for (Object obj : list) {
                if (((EnumC7271b0) obj) != EnumC7271b0.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            m30495p = C7144m.m30495p(arrayList, 10);
            ArrayList arrayList2 = new ArrayList(m30495p);
            for (EnumC7271b0 enumC7271b0 : arrayList) {
                arrayList2.add(enumC7271b0.toString());
            }
            return arrayList2;
        }

        /* renamed from: c */
        public final byte[] mo25765c(List<? extends EnumC7271b0> list) {
            C7234l.m30617e(list, "protocols");
            C7557f c7557f = new C7557f();
            for (String str : mo25764b(list)) {
                c7557f.writeByte(str.length());
                c7557f.mo26015m(str);
            }
            return c7557f.mo26002g();
        }

        /* renamed from: g */
        public final C7462h mo25766g() {
            return C7462h.f27230a;
        }

        /* renamed from: h */
        public final boolean mo25767h() {
            return C7234l.m30613a("Dalvik", System.getProperty("java.vm.name"));
        }
    }

    static {
        C7463a c7463a = new C7463a(null);
        f27232c = c7463a;
        f27230a = c7463a.m31725f();
    }

    /* renamed from: l */
    public static /* synthetic */ void m31707l(C7462h c7462h, String str, int i, Throwable th, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = 4;
            }
            if ((i2 & 4) != 0) {
                th = null;
            }
            c7462h.mo25762k(str, i, th);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
    }

    /* renamed from: b */
    public void mo25752b(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
    }

    /* renamed from: c */
    public AbstractC7491c mo25728c(X509TrustManager x509TrustManager) {
        C7234l.m30617e(x509TrustManager, "trustManager");
        return new C7488a(mo25734d(x509TrustManager));
    }

    /* renamed from: d */
    public AbstractC7494e mo25734d(X509TrustManager x509TrustManager) {
        C7234l.m30617e(x509TrustManager, "trustManager");
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        C7234l.m30616d(acceptedIssuers, "trustManager.acceptedIssuers");
        return new C7490b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    /* renamed from: e */
    public void mo25729e(SSLSocket sSLSocket, String str, List<EnumC7271b0> list) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        C7234l.m30617e(list, "protocols");
    }

    /* renamed from: f */
    public void mo25735f(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        C7234l.m30617e(socket, "socket");
        C7234l.m30617e(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i);
    }

    /* renamed from: g */
    public final String mo25761g() {
        return "OkHttp";
    }

    /* renamed from: h */
    public String mo25730h(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        return null;
    }

    /* renamed from: i */
    public Object mo25736i(String str) {
        C7234l.m30617e(str, "closer");
        if (f27231b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    /* renamed from: j */
    public boolean mo25731j(String str) {
        C7234l.m30617e(str, "hostname");
        return true;
    }

    /* renamed from: k */
    public void mo25762k(String str, int i, Throwable th) {
        C7234l.m30617e(str, "message");
        f27231b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    /* renamed from: m */
    public void mo25737m(String str, Object obj) {
        C7234l.m30617e(str, "message");
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        mo25762k(str, 5, (Throwable) obj);
    }

    /* renamed from: n */
    public SSLContext mo25744n() {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        C7234l.m30616d(sSLContext, "SSLContext.getInstance(\"TLS\")");
        return sSLContext;
    }

    /* renamed from: o */
    public SSLSocketFactory mo25748o(X509TrustManager x509TrustManager) {
        C7234l.m30617e(x509TrustManager, "trustManager");
        try {
            SSLContext mo25744n = mo25744n();
            mo25744n.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = mo25744n.getSocketFactory();
            C7234l.m30616d(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS: " + e, e);
        }
    }

    /* renamed from: p */
    public X509TrustManager mo25745p() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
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

    public String toString() {
        String simpleName = getClass().getSimpleName();
        C7234l.m30616d(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
