package g.k0.m;

import g.a0;
import g.k0.o.a;
import g.k0.o.b;
import g.z;
import h.c;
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

/* compiled from: Platform.java */
/* loaded from: classes.dex */
public class f {
    public static final int INFO = 4;
    public static final int WARN = 5;

    /* renamed from: a  reason: collision with root package name */
    private static final f f12263a = c();

    /* renamed from: b  reason: collision with root package name */
    private static final Logger f12264b = Logger.getLogger(z.class.getName());

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] b(List<a0> list) {
        c cVar = new c();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            a0 a0Var = list.get(i2);
            if (a0Var != a0.HTTP_1_0) {
                cVar.writeByte(a0Var.toString().length());
                cVar.a(a0Var.toString());
            }
        }
        return cVar.e();
    }

    public static f d() {
        return f12263a;
    }

    public static boolean e() {
        if ("conscrypt".equals(System.getProperty("okhttp.platform"))) {
            return true;
        }
        return "Conscrypt".equals(Security.getProviders()[0].getName());
    }

    public String a() {
        return "OkHttp";
    }

    public void a(Socket socket, InetSocketAddress inetSocketAddress, int i2) throws IOException {
        socket.connect(inetSocketAddress, i2);
    }

    public void a(SSLSocket sSLSocket) {
    }

    public void a(SSLSocket sSLSocket, @Nullable String str, List<a0> list) {
    }

    @Nullable
    public String b(SSLSocket sSLSocket) {
        return null;
    }

    public void b(SSLSocketFactory sSLSocketFactory) {
    }

    public boolean b(String str) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Nullable
    public X509TrustManager c(SSLSocketFactory sSLSocketFactory) {
        try {
            Object a2 = a(sSLSocketFactory, Class.forName("sun.security.ssl.SSLContextImpl"), "context");
            if (a2 == null) {
                return null;
            }
            return (X509TrustManager) a(a2, X509TrustManager.class, "trustManager");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    public void a(int i2, String str, @Nullable Throwable th) {
        f12264b.log(i2 == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    private static f c() {
        b c2;
        f c3 = a.c();
        if (c3 != null) {
            return c3;
        }
        if (e() && (c2 = b.c()) != null) {
            return c2;
        }
        c c4 = c.c();
        if (c4 != null) {
            return c4;
        }
        f c5 = d.c();
        return c5 != null ? c5 : new f();
    }

    public Object a(String str) {
        if (f12264b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public void a(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        a(5, str, (Throwable) obj);
    }

    public static List<String> a(List<a0> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            a0 a0Var = list.get(i2);
            if (a0Var != a0.HTTP_1_0) {
                arrayList.add(a0Var.toString());
            }
        }
        return arrayList;
    }

    public SSLContext b() {
        if ("1.7".equals(System.getProperty("java.specification.version"))) {
            try {
                return SSLContext.getInstance("TLSv1.2");
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalStateException("No TLS provider", e2);
        }
    }

    public g.k0.o.c a(X509TrustManager x509TrustManager) {
        return new a(b(x509TrustManager));
    }

    public g.k0.o.f b(X509TrustManager x509TrustManager) {
        return new b(x509TrustManager.getAcceptedIssuers());
    }

    public g.k0.o.c a(SSLSocketFactory sSLSocketFactory) {
        X509TrustManager c2 = c(sSLSocketFactory);
        if (c2 != null) {
            return a(c2);
        }
        throw new IllegalStateException("Unable to extract the trust manager on " + d() + ", sslSocketFactory is " + sSLSocketFactory.getClass());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public static <T> T a(Object obj, Class<T> cls, String str) {
        Object a2;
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
        if (str.equals("delegate") || (a2 = a(obj, Object.class, "delegate")) == null) {
            return null;
        }
        return (T) a(a2, cls, str);
    }
}
