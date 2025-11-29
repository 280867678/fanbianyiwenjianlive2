package p451h.p452k0.p461k;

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
import p426f.p430s.C7513m;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.C7635a0;
import p451h.EnumC7641b0;
import p451h.p452k0.p461k.p462i.C7843c;
import p451h.p452k0.p464m.AbstractC7866c;
import p451h.p452k0.p464m.AbstractC7869e;
import p451h.p452k0.p464m.C7863a;
import p451h.p452k0.p464m.C7865b;
import p466i.C7949f;

/* renamed from: h.k0.k.h */
/* loaded from: classes2.dex */
public class C7837h {

    /* renamed from: a */
    private static volatile C7837h f30842a;

    /* renamed from: b */
    private static final Logger f30843b = Logger.getLogger(C7635a0.class.getName());

    /* renamed from: c */
    public static final C7838a f30844c;

    /* renamed from: h.k0.k.h$a */
    /* loaded from: classes2.dex */
    public static final class C7838a {
        private C7838a() {
        }

        public /* synthetic */ C7838a(C7598g c7598g) {
            this();
        }

        /* renamed from: d */
        private final C7837h m1011d() {
            C7843c.f30851c.m999b();
            C7837h m1051a = C7820a.f30813e.m1051a();
            if (m1051a != null) {
                return m1051a;
            }
            C7837h m1048a = C7822b.f30816e.m1048a();
            C7603l.m1982c(m1048a);
            return m1048a;
        }

        /* renamed from: e */
        private final C7837h m1010e() {
            C7835g m1032a;
            C7825c m1045a;
            C7827d m1041b;
            if (!m1005j() || (m1041b = C7827d.f30825e.m1041b()) == null) {
                if (m1006i() && (m1045a = C7825c.f30822e.m1045a()) != null) {
                    return m1045a;
                }
                if (m1004k() && (m1032a = C7835g.f30840e.m1032a()) != null) {
                    return m1032a;
                }
                C7833f m1035a = C7833f.f30838e.m1035a();
                if (m1035a != null) {
                    return m1035a;
                }
                C7837h m1037a = C7830e.f30828d.m1037a();
                return m1037a != null ? m1037a : new C7837h();
            }
            return m1041b;
        }

        /* renamed from: f */
        public final C7837h m1009f() {
            return m1007h() ? m1011d() : m1010e();
        }

        /* renamed from: i */
        private final boolean m1006i() {
            Provider provider = Security.getProviders()[0];
            C7603l.m1981d(provider, "Security.getProviders()[0]");
            return C7603l.m1984a("BC", provider.getName());
        }

        /* renamed from: j */
        private final boolean m1005j() {
            Provider provider = Security.getProviders()[0];
            C7603l.m1981d(provider, "Security.getProviders()[0]");
            return C7603l.m1984a("Conscrypt", provider.getName());
        }

        /* renamed from: k */
        private final boolean m1004k() {
            Provider provider = Security.getProviders()[0];
            C7603l.m1981d(provider, "Security.getProviders()[0]");
            return C7603l.m1984a("OpenJSSE", provider.getName());
        }

        /* renamed from: b */
        public final List<String> m1013b(List<? extends EnumC7641b0> list) {
            int m2090q;
            C7603l.m1980e(list, "protocols");
            ArrayList<EnumC7641b0> arrayList = new ArrayList();
            for (Object obj : list) {
                if (((EnumC7641b0) obj) != EnumC7641b0.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            m2090q = C7513m.m2090q(arrayList, 10);
            ArrayList arrayList2 = new ArrayList(m2090q);
            for (EnumC7641b0 enumC7641b0 : arrayList) {
                arrayList2.add(enumC7641b0.toString());
            }
            return arrayList2;
        }

        /* renamed from: c */
        public final byte[] m1012c(List<? extends EnumC7641b0> list) {
            C7603l.m1980e(list, "protocols");
            C7949f c7949f = new C7949f();
            for (String str : m1013b(list)) {
                c7949f.writeByte(str.length());
                c7949f.mo567o(str);
            }
            return c7949f.mo551h();
        }

        /* renamed from: g */
        public final C7837h m1008g() {
            return C7837h.f30842a;
        }

        /* renamed from: h */
        public final boolean m1007h() {
            return C7603l.m1984a("Dalvik", System.getProperty("java.vm.name"));
        }
    }

    static {
        C7838a c7838a = new C7838a(null);
        f30844c = c7838a;
        f30842a = c7838a.m1009f();
    }

    /* renamed from: l */
    public static /* synthetic */ void m1019l(C7837h c7837h, String str, int i, Throwable th, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = 4;
            }
            if ((i2 & 4) != 0) {
                th = null;
            }
            c7837h.m1020k(str, i, th);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
    }

    /* renamed from: b */
    public void mo1029b(SSLSocket sSLSocket) {
        C7603l.m1980e(sSLSocket, "sslSocket");
    }

    /* renamed from: c */
    public AbstractC7866c mo1028c(X509TrustManager x509TrustManager) {
        C7603l.m1980e(x509TrustManager, "trustManager");
        return new C7863a(mo1027d(x509TrustManager));
    }

    /* renamed from: d */
    public AbstractC7869e mo1027d(X509TrustManager x509TrustManager) {
        C7603l.m1980e(x509TrustManager, "trustManager");
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        C7603l.m1981d(acceptedIssuers, "trustManager.acceptedIssuers");
        return new C7865b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    /* renamed from: e */
    public void mo1026e(SSLSocket sSLSocket, String str, List<EnumC7641b0> list) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        C7603l.m1980e(list, "protocols");
    }

    /* renamed from: f */
    public void mo1025f(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        C7603l.m1980e(socket, "socket");
        C7603l.m1980e(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i);
    }

    /* renamed from: g */
    public final String m1024g() {
        return "OkHttp";
    }

    /* renamed from: h */
    public String mo1023h(SSLSocket sSLSocket) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        return null;
    }

    /* renamed from: i */
    public Object mo1022i(String str) {
        C7603l.m1980e(str, "closer");
        if (f30843b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    /* renamed from: j */
    public boolean mo1021j(String str) {
        C7603l.m1980e(str, "hostname");
        return true;
    }

    /* renamed from: k */
    public void m1020k(String str, int i, Throwable th) {
        C7603l.m1980e(str, "message");
        f30843b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    /* renamed from: m */
    public void mo1018m(String str, Object obj) {
        C7603l.m1980e(str, "message");
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        m1020k(str, 5, (Throwable) obj);
    }

    /* renamed from: n */
    public SSLContext mo1017n() {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        C7603l.m1981d(sSLContext, "SSLContext.getInstance(\"TLS\")");
        return sSLContext;
    }

    /* renamed from: o */
    public SSLSocketFactory mo1016o(X509TrustManager x509TrustManager) {
        C7603l.m1980e(x509TrustManager, "trustManager");
        try {
            SSLContext mo1017n = mo1017n();
            mo1017n.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = mo1017n.getSocketFactory();
            C7603l.m1981d(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS: " + e, e);
        }
    }

    /* renamed from: p */
    public X509TrustManager mo1015p() {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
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

    public String toString() {
        String simpleName = getClass().getSimpleName();
        C7603l.m1981d(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
