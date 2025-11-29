package okhttp3.internal.platform;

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
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.internal.Util;
import okhttp3.internal.tls.BasicCertificateChainCleaner;
import okhttp3.internal.tls.BasicTrustRootIndex;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.TrustRootIndex;
import okio.Buffer;

/* loaded from: classes3.dex */
public class Platform {

    /* renamed from: a */
    public static final Platform f42089a = m2616c();

    /* renamed from: b */
    public static final Logger f42090b = Logger.getLogger(OkHttpClient.class.getName());

    /* renamed from: b */
    public static Platform m2622b() {
        ConscryptPlatform i;
        if (m2610h() && (i = ConscryptPlatform.m2637i()) != null) {
            return i;
        }
        Jdk9Platform i2 = Jdk9Platform.m2634i();
        if (i2 != null) {
            return i2;
        }
        Platform i3 = Jdk8WithJettyBootPlatform.m2635i();
        return i3 != null ? i3 : new Platform();
    }

    /* renamed from: d */
    public static Platform m2614d() {
        return f42089a;
    }

    /* renamed from: g */
    public static boolean m2611g() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    /* renamed from: h */
    public static boolean m2610h() {
        if ("conscrypt".equals(Util.m3063a("okhttp.platform", (String) null))) {
            return true;
        }
        return "Conscrypt".equals(Security.getProviders()[0].getName());
    }

    /* renamed from: a */
    public void mo2628a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    /* renamed from: a */
    public void mo2626a(SSLSocket sSLSocket) {
    }

    /* renamed from: a */
    public void mo2625a(SSLSocket sSLSocket, String str, List<Protocol> list) throws IOException {
    }

    /* renamed from: b */
    public String mo2619b(SSLSocket sSLSocket) {
        return null;
    }

    /* renamed from: b */
    public void mo2618b(SSLSocketFactory sSLSocketFactory) {
    }

    /* renamed from: b */
    public boolean mo2621b(String str) {
        return true;
    }

    /* renamed from: c */
    public X509TrustManager mo2615c(SSLSocketFactory sSLSocketFactory) {
        try {
            Object a = m2631a(sSLSocketFactory, Class.forName("sun.security.ssl.SSLContextImpl"), "context");
            if (a == null) {
                return null;
            }
            return (X509TrustManager) m2631a(a, X509TrustManager.class, "trustManager");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: e */
    public String m2613e() {
        return "OkHttp";
    }

    /* renamed from: f */
    public SSLContext mo2612f() {
        try {
            return SSLContext.getInstance(org.apache.http.conn.ssl.SSLSocketFactory.TLS);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No TLS provider", e);
        }
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    /* renamed from: a */
    public void mo2632a(int i, String str, Throwable th) {
        f42090b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    /* renamed from: c */
    public static Platform m2616c() {
        if (m2611g()) {
            return m2633a();
        }
        return m2622b();
    }

    /* renamed from: a */
    public Object mo2630a(String str) {
        if (f42090b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    /* renamed from: b */
    public static byte[] m2620b(List<Protocol> list) {
        Buffer buffer = new Buffer();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Protocol protocol = list.get(i);
            if (protocol != Protocol.HTTP_1_0) {
                buffer.writeByte(protocol.toString().length());
                buffer.mo2482b(protocol.toString());
            }
        }
        return buffer.mo2462r();
    }

    /* renamed from: a */
    public void mo2629a(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        mo2632a(5, str, (Throwable) obj);
    }

    /* renamed from: a */
    public static List<String> m2627a(List<Protocol> list) {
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
    public CertificateChainCleaner mo2623a(X509TrustManager x509TrustManager) {
        return new BasicCertificateChainCleaner(mo2617b(x509TrustManager));
    }

    /* renamed from: b */
    public TrustRootIndex mo2617b(X509TrustManager x509TrustManager) {
        return new BasicTrustRootIndex(x509TrustManager.getAcceptedIssuers());
    }

    /* renamed from: a */
    public CertificateChainCleaner m2624a(SSLSocketFactory sSLSocketFactory) {
        X509TrustManager c = mo2615c(sSLSocketFactory);
        if (c != null) {
            return mo2623a(c);
        }
        throw new IllegalStateException("Unable to extract the trust manager on " + m2614d() + ", sslSocketFactory is " + sSLSocketFactory.getClass());
    }

    /* renamed from: a */
    public static Platform m2633a() {
        Platform i = Android10Platform.m2645i();
        if (i != null) {
            return i;
        }
        Platform i2 = AndroidPlatform.m2642i();
        if (i2 != null) {
            return i2;
        }
        throw new NullPointerException("No platform found on Android");
    }

    /* renamed from: a */
    public static <T> T m2631a(Object obj, Class<T> cls, String str) {
        Object a;
        for (Class<?> cls2 = obj.getClass(); cls2 != Object.class; cls2 = cls2.getSuperclass()) {
            try {
                Field declaredField = cls2.getDeclaredField(str);
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(obj);
                if (!cls.isInstance(obj2)) {
                    return null;
                }
                return cls.cast(obj2);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (NoSuchFieldException unused2) {
            }
        }
        if (str.equals("delegate") || (a = m2631a(obj, Object.class, "delegate")) == null) {
            return null;
        }
        return (T) m2631a(a, cls, str);
    }
}
