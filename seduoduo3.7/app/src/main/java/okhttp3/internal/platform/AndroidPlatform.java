package okhttp3.internal.platform;

import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;
import okhttp3.internal.Util;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.TrustRootIndex;

/* loaded from: classes3.dex */
public class AndroidPlatform extends Platform {

    /* renamed from: c */
    public final Class<?> f42065c;

    /* renamed from: d */
    public final Class<?> f42066d;

    /* renamed from: e */
    public final Method f42067e;

    /* renamed from: f */
    public final Method f42068f;

    /* renamed from: g */
    public final Method f42069g;

    /* renamed from: h */
    public final Method f42070h;

    /* renamed from: i */
    public final CloseGuard f42071i = CloseGuard.m2640a();

    /* loaded from: classes3.dex */
    static final class AndroidCertificateChainCleaner extends CertificateChainCleaner {

        /* renamed from: a */
        public final Object f42072a;

        /* renamed from: b */
        public final Method f42073b;

        public AndroidCertificateChainCleaner(Object obj, Method method) {
            this.f42072a = obj;
            this.f42073b = method;
        }

        @Override // okhttp3.internal.tls.CertificateChainCleaner
        /* renamed from: a */
        public List<Certificate> mo2602a(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
            try {
                return (List) this.f42073b.invoke(this.f42072a, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
                sSLPeerUnverifiedException.initCause(e2);
                throw sSLPeerUnverifiedException;
            }
        }

        public boolean equals(Object obj) {
            return obj instanceof AndroidCertificateChainCleaner;
        }

        public int hashCode() {
            return 0;
        }
    }

    /* loaded from: classes3.dex */
    static final class CustomTrustRootIndex implements TrustRootIndex {

        /* renamed from: a */
        public final X509TrustManager f42077a;

        /* renamed from: b */
        public final Method f42078b;

        public CustomTrustRootIndex(X509TrustManager x509TrustManager, Method method) {
            this.f42078b = method;
            this.f42077a = x509TrustManager;
        }

        @Override // okhttp3.internal.tls.TrustRootIndex
        /* renamed from: a */
        public X509Certificate mo2594a(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.f42078b.invoke(this.f42077a, x509Certificate);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
                return null;
            } catch (IllegalAccessException e) {
                throw new AssertionError("unable to get issues and signature", e);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CustomTrustRootIndex)) {
                return false;
            }
            CustomTrustRootIndex customTrustRootIndex = (CustomTrustRootIndex) obj;
            return this.f42077a.equals(customTrustRootIndex.f42077a) && this.f42078b.equals(customTrustRootIndex.f42078b);
        }

        public int hashCode() {
            return this.f42077a.hashCode() + (this.f42078b.hashCode() * 31);
        }
    }

    public AndroidPlatform(Class<?> cls, Class<?> cls2, Method method, Method method2, Method method3, Method method4) {
        this.f42065c = cls;
        this.f42066d = cls2;
        this.f42067e = method;
        this.f42068f = method2;
        this.f42069g = method3;
        this.f42070h = method4;
    }

    /* renamed from: i */
    public static Platform m2642i() {
        if (!Platform.m2611g()) {
            return null;
        }
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            Class<?> cls2 = Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
            if (Build.VERSION.SDK_INT >= 21) {
                try {
                    return new AndroidPlatform(cls, cls2, cls2.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE), cls2.getMethod("setHostname", String.class), cls2.getMethod("getAlpnSelectedProtocol", new Class[0]), cls2.getMethod("setAlpnProtocols", byte[].class));
                } catch (NoSuchMethodException unused) {
                }
            }
            throw new IllegalStateException("Expected Android API level 21+ but was " + Build.VERSION.SDK_INT);
        } catch (ClassNotFoundException unused2) {
            return null;
        }
    }

    /* renamed from: j */
    public static int m2641j() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (NoClassDefFoundError unused) {
            return 0;
        }
    }

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: a */
    public void mo2628a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (AssertionError e) {
            if (Util.m3070a(e)) {
                throw new IOException(e);
            }
            throw e;
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT == 26) {
                throw new IOException("Exception in connect", e2);
            }
            throw e2;
        }
    }

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: b */
    public String mo2619b(SSLSocket sSLSocket) {
        if (!this.f42066d.isInstance(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f42069g.invoke(sSLSocket, new Object[0]);
            if (bArr != null) {
                return new String(bArr, StandardCharsets.UTF_8);
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError(e);
        }
    }

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: c */
    public X509TrustManager mo2615c(SSLSocketFactory sSLSocketFactory) {
        Object a = Platform.m2631a(sSLSocketFactory, this.f42065c, "sslParameters");
        if (a == null) {
            try {
                a = Platform.m2631a(sSLSocketFactory, Class.forName("com.google.android.gms.org.conscrypt.SSLParametersImpl", false, sSLSocketFactory.getClass().getClassLoader()), "sslParameters");
            } catch (ClassNotFoundException unused) {
                return super.mo2615c(sSLSocketFactory);
            }
        }
        X509TrustManager x509TrustManager = (X509TrustManager) Platform.m2631a(a, X509TrustManager.class, "x509TrustManager");
        return x509TrustManager != null ? x509TrustManager : (X509TrustManager) Platform.m2631a(a, X509TrustManager.class, "trustManager");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000b, code lost:
        if (android.os.Build.VERSION.SDK_INT < 22) goto L9;
     */
    @Override // okhttp3.internal.platform.Platform
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public javax.net.ssl.SSLContext mo2612f() {
        /*
            r3 = this;
            r0 = 1
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.NoClassDefFoundError -> Lf
            r2 = 16
            if (r1 < r2) goto Le
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.NoClassDefFoundError -> Lf
            r2 = 22
            if (r1 >= r2) goto Le
            goto Lf
        Le:
            r0 = 0
        Lf:
            if (r0 == 0) goto L18
            java.lang.String r0 = "TLSv1.2"
            javax.net.ssl.SSLContext r0 = javax.net.ssl.SSLContext.getInstance(r0)     // Catch: java.security.NoSuchAlgorithmException -> L18
            return r0
        L18:
            java.lang.String r0 = "TLS"
            javax.net.ssl.SSLContext r0 = javax.net.ssl.SSLContext.getInstance(r0)     // Catch: java.security.NoSuchAlgorithmException -> L1f
            return r0
        L1f:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "No TLS provider"
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.mo2612f():javax.net.ssl.SSLContext");
    }

    /* loaded from: classes3.dex */
    static final class CloseGuard {

        /* renamed from: a */
        public final Method f42074a;

        /* renamed from: b */
        public final Method f42075b;

        /* renamed from: c */
        public final Method f42076c;

        public CloseGuard(Method method, Method method2, Method method3) {
            this.f42074a = method;
            this.f42075b = method2;
            this.f42076c = method3;
        }

        /* renamed from: a */
        public Object m2638a(String str) {
            Method method = this.f42074a;
            if (method != null) {
                try {
                    Object invoke = method.invoke(null, new Object[0]);
                    this.f42075b.invoke(invoke, str);
                    return invoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        /* renamed from: a */
        public boolean m2639a(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                this.f42076c.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        /* renamed from: a */
        public static CloseGuard m2640a() {
            Method method;
            Method method2;
            Method method3 = null;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                method3 = cls.getMethod("get", new Class[0]);
                method = cls.getMethod("open", String.class);
                method2 = cls.getMethod("warnIfOpen", new Class[0]);
            } catch (Exception unused) {
                method2 = null;
                method = null;
            }
            return new CloseGuard(method3, method, method2);
        }
    }

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: b */
    public boolean mo2621b(String str) {
        Throwable e;
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return m2643b(str, cls, cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.mo2621b(str);
        } catch (IllegalAccessException e2) {
            e = e2;
            throw new AssertionError("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e3) {
            e = e3;
            throw new AssertionError("unable to determine cleartext support", e);
        } catch (InvocationTargetException e4) {
            e = e4;
            throw new AssertionError("unable to determine cleartext support", e);
        }
    }

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: a */
    public void mo2625a(SSLSocket sSLSocket, String str, List<Protocol> list) throws IOException {
        if (this.f42066d.isInstance(sSLSocket)) {
            if (str != null) {
                try {
                    this.f42067e.invoke(sSLSocket, true);
                    this.f42068f.invoke(sSLSocket, str);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    throw new AssertionError(e);
                }
            }
            this.f42070h.invoke(sSLSocket, Platform.m2620b(list));
        }
    }

    /* renamed from: b */
    public final boolean m2643b(String str, Class<?> cls, Object obj) throws InvocationTargetException, IllegalAccessException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
        } catch (NoSuchMethodException unused) {
            return m2644a(str, cls, obj);
        }
    }

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: a */
    public void mo2632a(int i, String str, Throwable th) {
        int min;
        int i2 = 5;
        if (i != 5) {
            i2 = 3;
        }
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        int i3 = 0;
        int length = str.length();
        while (i3 < length) {
            int indexOf = str.indexOf(10, i3);
            if (indexOf == -1) {
                indexOf = length;
            }
            while (true) {
                min = Math.min(indexOf, i3 + 4000);
                Log.println(i2, "OkHttp", str.substring(i3, min));
                if (min >= indexOf) {
                    break;
                }
                i3 = min;
            }
            i3 = min + 1;
        }
    }

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: b */
    public TrustRootIndex mo2617b(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new CustomTrustRootIndex(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.mo2617b(x509TrustManager);
        }
    }

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: a */
    public Object mo2630a(String str) {
        return this.f42071i.m2638a(str);
    }

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: a */
    public void mo2629a(String str, Object obj) {
        if (!this.f42071i.m2639a(obj)) {
            mo2632a(5, str, (Throwable) null);
        }
    }

    /* renamed from: a */
    public final boolean m2644a(String str, Class<?> cls, Object obj) throws InvocationTargetException, IllegalAccessException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
        } catch (NoSuchMethodException unused) {
            return super.mo2621b(str);
        }
    }

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: a */
    public CertificateChainCleaner mo2623a(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new AndroidCertificateChainCleaner(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.mo2623a(x509TrustManager);
        }
    }
}
