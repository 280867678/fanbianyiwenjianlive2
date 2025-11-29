package okhttp3.internal.p352f;

import android.os.Build;
import android.util.Log;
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
import okhttp3.Protocol;
import okhttp3.internal.C7516c;
import okhttp3.internal.p354h.CertificateChainCleaner;
import okhttp3.internal.p354h.TrustRootIndex;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okhttp3.internal.f.a */
/* loaded from: classes2.dex */
public class AndroidPlatform extends Platform {

    /* renamed from: a */
    private static final int f36888a = 4000;

    /* renamed from: b */
    private final Class<?> f36889b;

    /* renamed from: e */
    private final OptionalMethod<Socket> f36890e;

    /* renamed from: f */
    private final OptionalMethod<Socket> f36891f;

    /* renamed from: g */
    private final OptionalMethod<Socket> f36892g;

    /* renamed from: h */
    private final OptionalMethod<Socket> f36893h;

    /* renamed from: i */
    private final C7535c f36894i = C7535c.m1477a();

    AndroidPlatform(Class<?> cls, OptionalMethod<Socket> eVar, OptionalMethod<Socket> eVar2, OptionalMethod<Socket> eVar3, OptionalMethod<Socket> eVar4) {
        this.f36889b = cls;
        this.f36890e = eVar;
        this.f36891f = eVar2;
        this.f36892g = eVar3;
        this.f36893h = eVar4;
    }

    @Override // okhttp3.internal.p352f.Platform
    /* renamed from: a */
    public void mo1458a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (AssertionError e) {
            if (C7516c.m1640a(e)) {
                throw new IOException(e);
            }
            throw e;
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT == 26) {
                IOException iOException = new IOException("Exception in connect");
                iOException.initCause(e2);
                throw iOException;
            }
            throw e2;
        } catch (SecurityException e3) {
            IOException iOException2 = new IOException("Exception in connect");
            iOException2.initCause(e3);
            throw iOException2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // okhttp3.internal.p352f.Platform
    @Nullable
    /* renamed from: a */
    public X509TrustManager mo1454a(SSLSocketFactory sSLSocketFactory) {
        Object a = m1461a(sSLSocketFactory, this.f36889b, "sslParameters");
        if (a == null) {
            try {
                a = m1461a(sSLSocketFactory, Class.forName("com.google.android.gms.org.conscrypt.SSLParametersImpl", false, sSLSocketFactory.getClass().getClassLoader()), "sslParameters");
            } catch (ClassNotFoundException unused) {
                return super.mo1454a(sSLSocketFactory);
            }
        }
        X509TrustManager x509TrustManager = (X509TrustManager) m1461a(a, X509TrustManager.class, "x509TrustManager");
        return x509TrustManager != null ? x509TrustManager : (X509TrustManager) m1461a(a, X509TrustManager.class, "trustManager");
    }

    @Override // okhttp3.internal.p352f.Platform
    /* renamed from: a */
    public void mo1455a(SSLSocket sSLSocket, String str, List<Protocol> list) {
        if (str != null) {
            this.f36890e.m1466b(sSLSocket, true);
            this.f36891f.m1466b(sSLSocket, str);
        }
        OptionalMethod<Socket> eVar = this.f36893h;
        if (eVar != null && eVar.m1468a((OptionalMethod<Socket>) sSLSocket)) {
            this.f36893h.m1464d(sSLSocket, m1450b(list));
        }
    }

    @Override // okhttp3.internal.p352f.Platform
    @Nullable
    /* renamed from: a */
    public String mo1456a(SSLSocket sSLSocket) {
        byte[] bArr;
        OptionalMethod<Socket> eVar = this.f36892g;
        if (eVar == null || !eVar.m1468a((OptionalMethod<Socket>) sSLSocket) || (bArr = (byte[]) this.f36892g.m1464d(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, C7516c.f36749e);
    }

    @Override // okhttp3.internal.p352f.Platform
    /* renamed from: a */
    public void mo1462a(int i, String str, @Nullable Throwable th) {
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

    @Override // okhttp3.internal.p352f.Platform
    /* renamed from: a */
    public Object mo1460a(String str) {
        return this.f36894i.m1475a(str);
    }

    @Override // okhttp3.internal.p352f.Platform
    /* renamed from: a */
    public void mo1459a(String str, Object obj) {
        if (!this.f36894i.m1476a(obj)) {
            mo1462a(5, str, (Throwable) null);
        }
    }

    @Override // okhttp3.internal.p352f.Platform
    /* renamed from: b */
    public boolean mo1451b(String str) {
        Exception e;
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return m1480a(str, cls, cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.mo1451b(str);
        } catch (IllegalAccessException e2) {
            e = e2;
            throw C7516c.m1632a("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e3) {
            e = e3;
            throw C7516c.m1632a("unable to determine cleartext support", e);
        } catch (InvocationTargetException e4) {
            e = e4;
            throw C7516c.m1632a("unable to determine cleartext support", e);
        }
    }

    /* renamed from: a */
    private boolean m1480a(String str, Class<?> cls, Object obj) throws InvocationTargetException, IllegalAccessException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
        } catch (NoSuchMethodException unused) {
            return m1479b(str, cls, obj);
        }
    }

    /* renamed from: b */
    private boolean m1479b(String str, Class<?> cls, Object obj) throws InvocationTargetException, IllegalAccessException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
        } catch (NoSuchMethodException unused) {
            return super.mo1451b(str);
        }
    }

    /* renamed from: f */
    private static boolean m1478f() {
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

    @Override // okhttp3.internal.p352f.Platform
    /* renamed from: a */
    public CertificateChainCleaner mo1453a(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new C7533a(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.mo1453a(x509TrustManager);
        }
    }

    /* renamed from: a */
    public static Platform m1481a() {
        Class<?> cls;
        OptionalMethod eVar;
        OptionalMethod eVar2;
        try {
            try {
                cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            } catch (ClassNotFoundException unused) {
                cls = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            }
            OptionalMethod eVar3 = new OptionalMethod(null, "setUseSessionTickets", Boolean.TYPE);
            OptionalMethod eVar4 = new OptionalMethod(null, "setHostname", String.class);
            if (m1478f()) {
                OptionalMethod eVar5 = new OptionalMethod(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                eVar = new OptionalMethod(null, "setAlpnProtocols", byte[].class);
                eVar2 = eVar5;
            } else {
                eVar2 = null;
                eVar = null;
            }
            return new AndroidPlatform(cls, eVar3, eVar4, eVar2, eVar);
        } catch (ClassNotFoundException unused2) {
            return null;
        }
    }

    @Override // okhttp3.internal.p352f.Platform
    /* renamed from: b */
    public TrustRootIndex mo1447b(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new C7534b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.mo1447b(x509TrustManager);
        }
    }

    /* compiled from: AndroidPlatform.java */
    /* renamed from: okhttp3.internal.f.a$a */
    /* loaded from: classes2.dex */
    static final class C7533a extends CertificateChainCleaner {

        /* renamed from: a */
        private final Object f36895a;

        /* renamed from: b */
        private final Method f36896b;

        public int hashCode() {
            return 0;
        }

        C7533a(Object obj, Method method) {
            this.f36895a = obj;
            this.f36896b = method;
        }

        @Override // okhttp3.internal.p354h.CertificateChainCleaner
        /* renamed from: a */
        public List<Certificate> mo1441a(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
            try {
                return (List) this.f36896b.invoke(this.f36895a, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
                sSLPeerUnverifiedException.initCause(e2);
                throw sSLPeerUnverifiedException;
            }
        }

        public boolean equals(Object obj) {
            return obj instanceof C7533a;
        }
    }

    /* compiled from: AndroidPlatform.java */
    /* renamed from: okhttp3.internal.f.a$c */
    /* loaded from: classes2.dex */
    static final class C7535c {

        /* renamed from: a */
        private final Method f36899a;

        /* renamed from: b */
        private final Method f36900b;

        /* renamed from: c */
        private final Method f36901c;

        C7535c(Method method, Method method2, Method method3) {
            this.f36899a = method;
            this.f36900b = method2;
            this.f36901c = method3;
        }

        /* renamed from: a */
        Object m1475a(String str) {
            Method method = this.f36899a;
            if (method != null) {
                try {
                    Object invoke = method.invoke(null, new Object[0]);
                    this.f36900b.invoke(invoke, str);
                    return invoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        /* renamed from: a */
        boolean m1476a(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                this.f36901c.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        /* renamed from: a */
        static C7535c m1477a() {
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
            return new C7535c(method3, method, method2);
        }
    }

    /* compiled from: AndroidPlatform.java */
    /* renamed from: okhttp3.internal.f.a$b */
    /* loaded from: classes2.dex */
    static final class C7534b implements TrustRootIndex {

        /* renamed from: a */
        private final X509TrustManager f36897a;

        /* renamed from: b */
        private final Method f36898b;

        C7534b(X509TrustManager x509TrustManager, Method method) {
            this.f36898b = method;
            this.f36897a = x509TrustManager;
        }

        @Override // okhttp3.internal.p354h.TrustRootIndex
        /* renamed from: a */
        public X509Certificate mo1424a(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.f36898b.invoke(this.f36897a, x509Certificate);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
                return null;
            } catch (IllegalAccessException e) {
                throw C7516c.m1632a("unable to get issues and signature", (Exception) e);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C7534b)) {
                return false;
            }
            C7534b bVar = (C7534b) obj;
            return this.f36897a.equals(bVar.f36897a) && this.f36898b.equals(bVar.f36898b);
        }

        public int hashCode() {
            return this.f36897a.hashCode() + (this.f36898b.hashCode() * 31);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000b, code lost:
        if (android.os.Build.VERSION.SDK_INT < 22) goto L_0x000f;
     */
    @Override // okhttp3.internal.p352f.Platform
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public javax.net.ssl.SSLContext mo1452b() {
        /*
            r3 = this;
            r0 = 1
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: NoClassDefFoundError -> 0x000f
            r2 = 16
            if (r1 < r2) goto L_0x000e
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: NoClassDefFoundError -> 0x000f
            r2 = 22
            if (r1 >= r2) goto L_0x000e
            goto L_0x000f
        L_0x000e:
            r0 = 0
        L_0x000f:
            if (r0 == 0) goto L_0x0018
            java.lang.String r0 = "TLSv1.2"
            javax.net.ssl.SSLContext r0 = javax.net.ssl.SSLContext.getInstance(r0)     // Catch: NoSuchAlgorithmException -> 0x0018
            return r0
        L_0x0018:
            java.lang.String r0 = "TLS"
            javax.net.ssl.SSLContext r0 = javax.net.ssl.SSLContext.getInstance(r0)     // Catch: NoSuchAlgorithmException -> 0x001f
            return r0
        L_0x001f:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "No TLS provider"
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.p352f.AndroidPlatform.mo1452b():javax.net.ssl.SSLContext");
    }
}
