package okhttp3.internal.p325f;

import java.io.IOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.internal.p327h.BasicCertificateChainCleaner;
import okhttp3.internal.p327h.BasicTrustRootIndex;
import okhttp3.internal.p327h.CertificateChainCleaner;
import okhttp3.internal.p327h.TrustRootIndex;
import okio.C6525c;

/* renamed from: okhttp3.internal.f.f */
/* loaded from: classes2.dex */
public class Platform {

    /* renamed from: a */
    private static final Platform f33397a = m1463a();

    /* renamed from: b */
    private static final Logger f33398b = Logger.getLogger(OkHttpClient.class.getName());

    /* renamed from: c */
    public static final int f33399c = 4;

    /* renamed from: d */
    public static final int f33400d = 5;

    @Nullable
    /* renamed from: a */
    public String mo1456a(SSLSocket sSLSocket) {
        return null;
    }

    /* renamed from: a */
    public void mo1455a(SSLSocket sSLSocket, @Nullable String str, List<Protocol> list) {
    }

    /* renamed from: b */
    public void mo1449b(SSLSocket sSLSocket) {
    }

    /* renamed from: b */
    public void mo1448b(SSLSocketFactory sSLSocketFactory) {
    }

    /* renamed from: b */
    public boolean mo1451b(String str) {
        return true;
    }

    /* renamed from: d */
    public String m1444d() {
        return "OkHttp";
    }

    /* renamed from: c */
    public static Platform m1446c() {
        return f33397a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a */
    public X509TrustManager mo1454a(SSLSocketFactory sSLSocketFactory) {
        try {
            Object a = m1461a(sSLSocketFactory, Class.forName("sun.security.ssl.SSLContextImpl"), "context");
            if (a == null) {
                return null;
            }
            return (X509TrustManager) m1461a(a, X509TrustManager.class, "trustManager");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void mo1458a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    /* renamed from: a */
    public void mo1462a(int i, String str, @Nullable Throwable th) {
        f33398b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    /* renamed from: a */
    public Object mo1460a(String str) {
        if (f33398b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    /* renamed from: a */
    public void mo1459a(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        mo1462a(5, str, (Throwable) obj);
    }

    /* renamed from: a */
    public static List<String> m1457a(List<Protocol> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Protocol protocol = list.get(i);
            if (protocol != Protocol.HTTP_1_0) {
                arrayList.add(protocol.toString());
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public CertificateChainCleaner mo1453a(X509TrustManager x509TrustManager) {
        return new BasicCertificateChainCleaner(mo1447b(x509TrustManager));
    }

    /* renamed from: c */
    public CertificateChainCleaner m1445c(SSLSocketFactory sSLSocketFactory) {
        X509TrustManager a = mo1454a(sSLSocketFactory);
        if (a != null) {
            return mo1453a(a);
        }
        throw new IllegalStateException("Unable to extract the trust manager on " + m1446c() + ", sslSocketFactory is " + sSLSocketFactory.getClass());
    }

    /* renamed from: e */
    public static boolean m1443e() {
        if ("conscrypt".equals(System.getProperty("okhttp.platform"))) {
            return true;
        }
        return "Conscrypt".equals(Security.getProviders()[0].getName());
    }

    /* renamed from: a */
    private static Platform m1463a() {
        ConscryptPlatform a;
        Platform a2 = AndroidPlatform.m1481a();
        if (a2 != null) {
            return a2;
        }
        if (m1443e() && (a = ConscryptPlatform.m1474a()) != null) {
            return a;
        }
        Jdk9Platform a3 = Jdk9Platform.m1472a();
        if (a3 != null) {
            return a3;
        }
        Platform a4 = JdkWithJettyBootPlatform.m1471a();
        return a4 != null ? a4 : new Platform();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static byte[] m1450b(List<Protocol> list) {
        C6525c cVar = new C6525c();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Protocol protocol = list.get(i);
            if (protocol != Protocol.HTTP_1_0) {
                cVar.mo677m(protocol.toString().length());
                cVar.mo690b(protocol.toString());
            }
        }
        return cVar.mo630x();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public static <T> T m1461a(Object obj, Class<T> cls, String str) {
        Object a;
        for (Class<?> cls2 = obj.getClass(); cls2 != Object.class; cls2 = cls2.getSuperclass()) {
            try {
                Field declaredField = cls2.getDeclaredField(str);
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(obj);
                if (obj2 != null && cls.isInstance(obj2)) {
                    return cls.cast(obj2);
                }
                return null;
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (NoSuchFieldException unused2) {
            }
        }
        if (str.equals("delegate") || (a = m1461a(obj, Object.class, "delegate")) == null) {
            return null;
        }
        return (T) m1461a(a, cls, str);
    }

    /* renamed from: b */
    public SSLContext mo1452b() {
        if ("1.7".equals(System.getProperty("java.specification.version"))) {
            try {
                return SSLContext.getInstance("TLSv1.2");
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No TLS provider", e);
        }
    }

    /* renamed from: b */
    public TrustRootIndex mo1447b(X509TrustManager x509TrustManager) {
        return new BasicTrustRootIndex(x509TrustManager.getAcceptedIssuers());
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
