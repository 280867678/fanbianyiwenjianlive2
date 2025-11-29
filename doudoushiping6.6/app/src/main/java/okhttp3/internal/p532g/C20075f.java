package okhttp3.internal.p532g;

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
import okhttp3.C20164z;
import okhttp3.Protocol;
import okhttp3.internal.p534i.AbstractC20115c;
import okhttp3.internal.p534i.AbstractC20118f;
import okhttp3.internal.p534i.C20113a;
import okhttp3.internal.p534i.C20114b;
import okio.C20173c;

/* renamed from: okhttp3.internal.g.f */
/* loaded from: classes3.dex */
public class C20075f {

    /* renamed from: a */
    private static final C20075f f61864a = m8151a();

    /* renamed from: b */
    private static final Logger f61865b = Logger.getLogger(C20164z.class.getName());

    /* renamed from: c */
    public static final int f61866c = 4;

    /* renamed from: d */
    public static final int f61867d = 5;

    @Nullable
    /* renamed from: a */
    public String mo8144a(SSLSocket sSLSocket) {
        return null;
    }

    /* renamed from: a */
    public void mo8143a(SSLSocket sSLSocket, @Nullable String str, List<Protocol> list) {
    }

    /* renamed from: b */
    public void mo8137b(SSLSocket sSLSocket) {
    }

    /* renamed from: b */
    public void mo8136b(SSLSocketFactory sSLSocketFactory) {
    }

    /* renamed from: b */
    public boolean mo8139b(String str) {
        return true;
    }

    /* renamed from: d */
    public String m8132d() {
        return "OkHttp";
    }

    /* renamed from: c */
    public static C20075f m8134c() {
        return f61864a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    /* renamed from: a */
    public X509TrustManager mo8142a(SSLSocketFactory sSLSocketFactory) {
        try {
            Object a = m8149a(sSLSocketFactory, Class.forName("sun.security.ssl.SSLContextImpl"), "context");
            if (a == null) {
                return null;
            }
            return (X509TrustManager) m8149a(a, X509TrustManager.class, "trustManager");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public void mo8146a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    /* renamed from: a */
    public void mo8150a(int i, String str, @Nullable Throwable th) {
        f61865b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    /* renamed from: a */
    public Object mo8148a(String str) {
        if (f61865b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    /* renamed from: a */
    public void mo8147a(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        mo8150a(5, str, (Throwable) obj);
    }

    /* renamed from: a */
    public static List<String> m8145a(List<Protocol> list) {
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
    public AbstractC20115c mo8141a(X509TrustManager x509TrustManager) {
        return new C20113a(mo8135b(x509TrustManager));
    }

    /* renamed from: c */
    public AbstractC20115c m8133c(SSLSocketFactory sSLSocketFactory) {
        X509TrustManager a = mo8142a(sSLSocketFactory);
        if (a != null) {
            return mo8141a(a);
        }
        throw new IllegalStateException("Unable to extract the trust manager on " + m8134c() + ", sslSocketFactory is " + sSLSocketFactory.getClass());
    }

    /* renamed from: e */
    public static boolean m8131e() {
        if ("conscrypt".equals(System.getProperty("okhttp.platform"))) {
            return true;
        }
        return "Conscrypt".equals(Security.getProviders()[0].getName());
    }

    /* renamed from: a */
    private static C20075f m8151a() {
        C20070b a;
        C20075f a2 = C20066a.m8169a();
        if (a2 != null) {
            return a2;
        }
        if (m8131e() && (a = C20070b.m8162a()) != null) {
            return a;
        }
        C20071c a3 = C20071c.m8160a();
        if (a3 != null) {
            return a3;
        }
        C20075f a4 = C20072d.m8159a();
        return a4 != null ? a4 : new C20075f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static byte[] m8138b(List<Protocol> list) {
        C20173c cVar = new C20173c();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Protocol protocol = list.get(i);
            if (protocol != Protocol.HTTP_1_0) {
                cVar.mo7371m(protocol.toString().length());
                cVar.mo7384b(protocol.toString());
            }
        }
        return cVar.mo7324w();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: a */
    public static <T> T m8149a(Object obj, Class<T> cls, String str) {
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
        if (str.equals("delegate") || (a = m8149a(obj, Object.class, "delegate")) == null) {
            return null;
        }
        return (T) m8149a(a, cls, str);
    }

    /* renamed from: b */
    public SSLContext mo8140b() {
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
    public AbstractC20118f mo8135b(X509TrustManager x509TrustManager) {
        return new C20114b(x509TrustManager.getAcceptedIssuers());
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
