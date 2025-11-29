package g.k0.m;

import android.os.Build;
import android.util.Log;
import g.a0;
import g.k0.o.f;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AndroidPlatform.java */
/* loaded from: classes.dex */
public class a extends f {

    /* renamed from: i  reason: collision with root package name */
    private static final int f12236i = 4000;

    /* renamed from: c  reason: collision with root package name */
    private final Class<?> f12237c;

    /* renamed from: d  reason: collision with root package name */
    private final e<Socket> f12238d;

    /* renamed from: e  reason: collision with root package name */
    private final e<Socket> f12239e;

    /* renamed from: f  reason: collision with root package name */
    private final e<Socket> f12240f;

    /* renamed from: g  reason: collision with root package name */
    private final e<Socket> f12241g;

    /* renamed from: h  reason: collision with root package name */
    private final c f12242h = c.a();

    /* compiled from: AndroidPlatform.java */
    /* renamed from: g.k0.m.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static final class C0337a extends g.k0.o.c {

        /* renamed from: a  reason: collision with root package name */
        private final Object f12243a;

        /* renamed from: b  reason: collision with root package name */
        private final Method f12244b;

        C0337a(Object obj, Method method) {
            this.f12243a = obj;
            this.f12244b = method;
        }

        @Override // g.k0.o.c
        public List<Certificate> a(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
            try {
                return (List) this.f12244b.invoke(this.f12243a, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            } catch (InvocationTargetException e3) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e3.getMessage());
                sSLPeerUnverifiedException.initCause(e3);
                throw sSLPeerUnverifiedException;
            }
        }

        public boolean equals(Object obj) {
            return obj instanceof C0337a;
        }

        public int hashCode() {
            return 0;
        }
    }

    /* compiled from: AndroidPlatform.java */
    /* loaded from: classes.dex */
    static final class b implements f {

        /* renamed from: a  reason: collision with root package name */
        private final X509TrustManager f12245a;

        /* renamed from: b  reason: collision with root package name */
        private final Method f12246b;

        b(X509TrustManager x509TrustManager, Method method) {
            this.f12246b = method;
            this.f12245a = x509TrustManager;
        }

        @Override // g.k0.o.f
        public X509Certificate a(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.f12246b.invoke(this.f12245a, x509Certificate);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
                return null;
            } catch (IllegalAccessException e2) {
                throw g.k0.c.a("unable to get issues and signature", (Exception) e2);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f12245a.equals(bVar.f12245a) && this.f12246b.equals(bVar.f12246b);
        }

        public int hashCode() {
            return this.f12245a.hashCode() + (this.f12246b.hashCode() * 31);
        }
    }

    a(Class<?> cls, e<Socket> eVar, e<Socket> eVar2, e<Socket> eVar3, e<Socket> eVar4) {
        this.f12237c = cls;
        this.f12238d = eVar;
        this.f12239e = eVar2;
        this.f12240f = eVar3;
        this.f12241g = eVar4;
    }

    private static boolean f() {
        if (Security.getProvider("GMSCore_OpenSSL") != null) {
            return true;
        }
        try {
            Class.forName("android.net.Network");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // g.k0.m.f
    public void a(Socket socket, InetSocketAddress inetSocketAddress, int i2) throws IOException {
        try {
            socket.connect(inetSocketAddress, i2);
        } catch (AssertionError e2) {
            if (g.k0.c.a(e2)) {
                throw new IOException(e2);
            }
            throw e2;
        } catch (ClassCastException e3) {
            if (Build.VERSION.SDK_INT == 26) {
                IOException iOException = new IOException("Exception in connect");
                iOException.initCause(e3);
                throw iOException;
            }
            throw e3;
        } catch (SecurityException e4) {
            IOException iOException2 = new IOException("Exception in connect");
            iOException2.initCause(e4);
            throw iOException2;
        }
    }

    @Override // g.k0.m.f
    @Nullable
    public String b(SSLSocket sSLSocket) {
        byte[] bArr;
        e<Socket> eVar = this.f12240f;
        if (eVar == null || !eVar.a((e<Socket>) sSLSocket) || (bArr = (byte[]) this.f12240f.d(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, g.k0.c.UTF_8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // g.k0.m.f
    @Nullable
    public X509TrustManager c(SSLSocketFactory sSLSocketFactory) {
        Object a2 = f.a(sSLSocketFactory, this.f12237c, "sslParameters");
        if (a2 == null) {
            try {
                a2 = f.a(sSLSocketFactory, Class.forName("com.google.android.gms.org.conscrypt.SSLParametersImpl", false, sSLSocketFactory.getClass().getClassLoader()), "sslParameters");
            } catch (ClassNotFoundException unused) {
                return super.c(sSLSocketFactory);
            }
        }
        X509TrustManager x509TrustManager = (X509TrustManager) f.a(a2, X509TrustManager.class, "x509TrustManager");
        return x509TrustManager != null ? x509TrustManager : (X509TrustManager) f.a(a2, X509TrustManager.class, "trustManager");
    }

    /* compiled from: AndroidPlatform.java */
    /* loaded from: classes.dex */
    static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final Method f12247a;

        /* renamed from: b  reason: collision with root package name */
        private final Method f12248b;

        /* renamed from: c  reason: collision with root package name */
        private final Method f12249c;

        c(Method method, Method method2, Method method3) {
            this.f12247a = method;
            this.f12248b = method2;
            this.f12249c = method3;
        }

        Object a(String str) {
            Method method = this.f12247a;
            if (method != null) {
                try {
                    Object invoke = method.invoke(null, new Object[0]);
                    this.f12248b.invoke(invoke, str);
                    return invoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        boolean a(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                this.f12249c.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        static c a() {
            Method method;
            Method method2;
            Method method3 = null;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                Method method4 = cls.getMethod("get", new Class[0]);
                method = cls.getMethod("open", String.class);
                method2 = cls.getMethod("warnIfOpen", new Class[0]);
                method3 = method4;
            } catch (Exception unused) {
                method2 = null;
                method = null;
            }
            return new c(method3, method, method2);
        }
    }

    @Override // g.k0.m.f
    public boolean b(String str) {
        Exception e2;
        if (Build.VERSION.SDK_INT < 23) {
            return super.b(str);
        }
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return b(str, cls, cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.b(str);
        } catch (IllegalAccessException e3) {
            e2 = e3;
            throw g.k0.c.a("unable to determine cleartext support", e2);
        } catch (IllegalArgumentException e4) {
            e2 = e4;
            throw g.k0.c.a("unable to determine cleartext support", e2);
        } catch (InvocationTargetException e5) {
            e2 = e5;
            throw g.k0.c.a("unable to determine cleartext support", e2);
        }
    }

    public static f c() {
        Class<?> cls;
        e eVar;
        e eVar2;
        try {
            try {
                cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            } catch (ClassNotFoundException unused) {
                cls = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            }
            e eVar3 = new e(null, "setUseSessionTickets", Boolean.TYPE);
            e eVar4 = new e(null, "setHostname", String.class);
            if (f()) {
                e eVar5 = new e(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                eVar = new e(null, "setAlpnProtocols", byte[].class);
                eVar2 = eVar5;
            } else {
                eVar2 = null;
                eVar = null;
            }
            return new a(cls, eVar3, eVar4, eVar2, eVar);
        } catch (ClassNotFoundException unused2) {
            return null;
        }
    }

    @Override // g.k0.m.f
    public void a(SSLSocket sSLSocket, String str, List<a0> list) {
        if (str != null) {
            this.f12238d.c(sSLSocket, true);
            this.f12239e.c(sSLSocket, str);
        }
        e<Socket> eVar = this.f12241g;
        if (eVar != null && eVar.a((e<Socket>) sSLSocket)) {
            this.f12241g.d(sSLSocket, f.b(list));
        }
    }

    private boolean b(String str, Class<?> cls, Object obj) throws InvocationTargetException, IllegalAccessException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
        } catch (NoSuchMethodException unused) {
            return a(str, cls, obj);
        }
    }

    @Override // g.k0.m.f
    public void a(int i2, String str, @Nullable Throwable th) {
        int min;
        int i3 = 5;
        if (i2 != 5) {
            i3 = 3;
        }
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        int i4 = 0;
        int length = str.length();
        while (i4 < length) {
            int indexOf = str.indexOf(10, i4);
            if (indexOf == -1) {
                indexOf = length;
            }
            while (true) {
                min = Math.min(indexOf, i4 + f12236i);
                Log.println(i3, "OkHttp", str.substring(i4, min));
                if (min >= indexOf) {
                    break;
                }
                i4 = min;
            }
            i4 = min + 1;
        }
    }

    @Override // g.k0.m.f
    public f b(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.b(x509TrustManager);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000b, code lost:
        if (android.os.Build.VERSION.SDK_INT < 22) goto L_0x0011;
     */
    @Override // g.k0.m.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public javax.net.ssl.SSLContext b() {
        /*
            r3 = this;
            r0 = 1
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: NoClassDefFoundError -> 0x0010
            r2 = 16
            if (r1 < r2) goto L_0x000e
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: NoClassDefFoundError -> 0x0010
            r2 = 22
            if (r1 >= r2) goto L_0x000e
            goto L_0x0011
        L_0x000e:
            r0 = 0
            goto L_0x0011
        L_0x0010:
        L_0x0011:
            if (r0 == 0) goto L_0x001a
            java.lang.String r0 = "TLSv1.2"
            javax.net.ssl.SSLContext r0 = javax.net.ssl.SSLContext.getInstance(r0)     // Catch: NoSuchAlgorithmException -> 0x001a
            return r0
        L_0x001a:
            java.lang.String r0 = "TLS"
            javax.net.ssl.SSLContext r0 = javax.net.ssl.SSLContext.getInstance(r0)     // Catch: NoSuchAlgorithmException -> 0x0021
            return r0
        L_0x0021:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "No TLS provider"
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: g.k0.m.a.b():javax.net.ssl.SSLContext");
    }

    @Override // g.k0.m.f
    public Object a(String str) {
        return this.f12242h.a(str);
    }

    @Override // g.k0.m.f
    public void a(String str, Object obj) {
        if (!this.f12242h.a(obj)) {
            a(5, str, (Throwable) null);
        }
    }

    private boolean a(String str, Class<?> cls, Object obj) throws InvocationTargetException, IllegalAccessException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
        } catch (NoSuchMethodException unused) {
            return super.b(str);
        }
    }

    @Override // g.k0.m.f
    public g.k0.o.c a(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new C0337a(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.a(x509TrustManager);
        }
    }
}
