package p446h.p447i0.p456k;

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
import p421f.p425s.C7171m;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.C7292a0;
import p446h.EnumC7298b0;
import p446h.p447i0.p456k.p457i.C7495c;
import p446h.p447i0.p459m.AbstractC7518c;
import p446h.p447i0.p459m.AbstractC7521e;
import p446h.p447i0.p459m.C7515a;
import p446h.p447i0.p459m.C7517b;
import p460i.C7584f;

/* renamed from: h.i0.k.h */
/* loaded from: classes2.dex */
public class C7489h {

    /* renamed from: a */
    private static volatile C7489h f30079a;

    /* renamed from: b */
    private static final Logger f30080b = Logger.getLogger(C7292a0.class.getName());

    /* renamed from: c */
    public static final C7490a f30081c;

    /* renamed from: h.i0.k.h$a */
    /* loaded from: classes2.dex */
    public static final class C7490a {
        private C7490a() {
        }

        public /* synthetic */ C7490a(C7256g c7256g) {
            this();
        }

        /* renamed from: d */
        private final C7489h m911d() {
            C7495c.f30088c.m899b();
            C7489h m951a = C7472a.f30050e.m951a();
            if (m951a != null) {
                return m951a;
            }
            C7489h m948a = C7474b.f30053e.m948a();
            C7261l.m1865c(m948a);
            return m948a;
        }

        /* renamed from: e */
        private final C7489h m910e() {
            C7487g m932a;
            C7477c m945a;
            C7479d m941b;
            if (!m905j() || (m941b = C7479d.f30062e.m941b()) == null) {
                if (m906i() && (m945a = C7477c.f30059e.m945a()) != null) {
                    return m945a;
                }
                if (m904k() && (m932a = C7487g.f30077e.m932a()) != null) {
                    return m932a;
                }
                C7485f m935a = C7485f.f30075e.m935a();
                if (m935a != null) {
                    return m935a;
                }
                C7489h m937a = C7482e.f30065d.m937a();
                return m937a != null ? m937a : new C7489h();
            }
            return m941b;
        }

        /* renamed from: f */
        public final C7489h m909f() {
            return m907h() ? m911d() : m910e();
        }

        /* renamed from: i */
        private final boolean m906i() {
            Provider provider = Security.getProviders()[0];
            C7261l.m1864d(provider, "Security.getProviders()[0]");
            return C7261l.m1867a("BC", provider.getName());
        }

        /* renamed from: j */
        private final boolean m905j() {
            Provider provider = Security.getProviders()[0];
            C7261l.m1864d(provider, "Security.getProviders()[0]");
            return C7261l.m1867a("Conscrypt", provider.getName());
        }

        /* renamed from: k */
        private final boolean m904k() {
            Provider provider = Security.getProviders()[0];
            C7261l.m1864d(provider, "Security.getProviders()[0]");
            return C7261l.m1867a("OpenJSSE", provider.getName());
        }

        /* renamed from: b */
        public final List<String> m913b(List<? extends EnumC7298b0> list) {
            int m1971p;
            C7261l.m1863e(list, "protocols");
            ArrayList<EnumC7298b0> arrayList = new ArrayList();
            for (Object obj : list) {
                if (((EnumC7298b0) obj) != EnumC7298b0.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            m1971p = C7171m.m1971p(arrayList, 10);
            ArrayList arrayList2 = new ArrayList(m1971p);
            for (EnumC7298b0 enumC7298b0 : arrayList) {
                arrayList2.add(enumC7298b0.toString());
            }
            return arrayList2;
        }

        /* renamed from: c */
        public final byte[] m912c(List<? extends EnumC7298b0> list) {
            C7261l.m1863e(list, "protocols");
            C7584f c7584f = new C7584f();
            for (String str : m913b(list)) {
                c7584f.writeByte(str.length());
                c7584f.mo534m(str);
            }
            return c7584f.mo521g();
        }

        /* renamed from: g */
        public final C7489h m908g() {
            return C7489h.f30079a;
        }

        /* renamed from: h */
        public final boolean m907h() {
            return C7261l.m1867a("Dalvik", System.getProperty("java.vm.name"));
        }
    }

    static {
        C7490a c7490a = new C7490a(null);
        f30081c = c7490a;
        f30079a = c7490a.m909f();
    }

    /* renamed from: l */
    public static /* synthetic */ void m919l(C7489h c7489h, String str, int i, Throwable th, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = 4;
            }
            if ((i2 & 4) != 0) {
                th = null;
            }
            c7489h.m920k(str, i, th);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
    }

    /* renamed from: b */
    public void mo929b(SSLSocket sSLSocket) {
        C7261l.m1863e(sSLSocket, "sslSocket");
    }

    /* renamed from: c */
    public AbstractC7518c mo928c(X509TrustManager x509TrustManager) {
        C7261l.m1863e(x509TrustManager, "trustManager");
        return new C7515a(mo927d(x509TrustManager));
    }

    /* renamed from: d */
    public AbstractC7521e mo927d(X509TrustManager x509TrustManager) {
        C7261l.m1863e(x509TrustManager, "trustManager");
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        C7261l.m1864d(acceptedIssuers, "trustManager.acceptedIssuers");
        return new C7517b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    /* renamed from: e */
    public void mo926e(SSLSocket sSLSocket, String str, List<EnumC7298b0> list) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        C7261l.m1863e(list, "protocols");
    }

    /* renamed from: f */
    public void mo925f(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        C7261l.m1863e(socket, "socket");
        C7261l.m1863e(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i);
    }

    /* renamed from: g */
    public final String m924g() {
        return "OkHttp";
    }

    /* renamed from: h */
    public String mo923h(SSLSocket sSLSocket) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        return null;
    }

    /* renamed from: i */
    public Object mo922i(String str) {
        C7261l.m1863e(str, "closer");
        if (f30080b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    /* renamed from: j */
    public boolean mo921j(String str) {
        C7261l.m1863e(str, "hostname");
        return true;
    }

    /* renamed from: k */
    public void m920k(String str, int i, Throwable th) {
        C7261l.m1863e(str, "message");
        f30080b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    /* renamed from: m */
    public void mo918m(String str, Object obj) {
        C7261l.m1863e(str, "message");
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        m920k(str, 5, (Throwable) obj);
    }

    /* renamed from: n */
    public SSLContext mo917n() {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        C7261l.m1864d(sSLContext, "SSLContext.getInstance(\"TLS\")");
        return sSLContext;
    }

    /* renamed from: o */
    public SSLSocketFactory mo916o(X509TrustManager x509TrustManager) {
        C7261l.m1863e(x509TrustManager, "trustManager");
        try {
            SSLContext mo917n = mo917n();
            mo917n.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = mo917n.getSocketFactory();
            C7261l.m1864d(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS: " + e, e);
        }
    }

    /* renamed from: p */
    public X509TrustManager mo915p() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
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

    public String toString() {
        String simpleName = getClass().getSimpleName();
        C7261l.m1864d(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
