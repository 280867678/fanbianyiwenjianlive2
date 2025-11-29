package okhttp3.internal.p532g;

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
import okhttp3.internal.C20026c;
import okhttp3.internal.p534i.AbstractC20115c;
import okhttp3.internal.p534i.AbstractC20118f;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okhttp3.internal.g.a */
/* loaded from: classes3.dex */
public class C20066a extends C20075f {

    /* renamed from: a */
    private static final int f61837a = 4000;

    /* renamed from: b */
    private final Class<?> f61838b;

    /* renamed from: e */
    private final C20074e<Socket> f61839e;

    /* renamed from: f */
    private final C20074e<Socket> f61840f;

    /* renamed from: g */
    private final C20074e<Socket> f61841g;

    /* renamed from: h */
    private final C20074e<Socket> f61842h;

    /* renamed from: i */
    private final C20069c f61843i = C20069c.m8165a();

    C20066a(Class<?> cls, C20074e<Socket> eVar, C20074e<Socket> eVar2, C20074e<Socket> eVar3, C20074e<Socket> eVar4) {
        this.f61838b = cls;
        this.f61839e = eVar;
        this.f61840f = eVar2;
        this.f61841g = eVar3;
        this.f61842h = eVar4;
    }

    @Override // okhttp3.internal.p532g.C20075f
    /* renamed from: a */
    public void mo8146a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (AssertionError e) {
            if (C20026c.m8335a(e)) {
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
    @Override // okhttp3.internal.p532g.C20075f
    @Nullable
    /* renamed from: a */
    public X509TrustManager mo8142a(SSLSocketFactory sSLSocketFactory) {
        Object a = m8149a(sSLSocketFactory, this.f61838b, "sslParameters");
        if (a == null) {
            try {
                a = m8149a(sSLSocketFactory, Class.forName("com.google.android.gms.org.conscrypt.SSLParametersImpl", false, sSLSocketFactory.getClass().getClassLoader()), "sslParameters");
            } catch (ClassNotFoundException unused) {
                return super.mo8142a(sSLSocketFactory);
            }
        }
        X509TrustManager x509TrustManager = (X509TrustManager) m8149a(a, X509TrustManager.class, "x509TrustManager");
        return x509TrustManager != null ? x509TrustManager : (X509TrustManager) m8149a(a, X509TrustManager.class, "trustManager");
    }

    @Override // okhttp3.internal.p532g.C20075f
    /* renamed from: a */
    public void mo8143a(SSLSocket sSLSocket, String str, List<Protocol> list) {
        if (str != null) {
            this.f61839e.m8154b(sSLSocket, true);
            this.f61840f.m8154b(sSLSocket, str);
        }
        C20074e<Socket> eVar = this.f61842h;
        if (eVar != null && eVar.m8156a((C20074e<Socket>) sSLSocket)) {
            this.f61842h.m8152d(sSLSocket, m8138b(list));
        }
    }

    @Override // okhttp3.internal.p532g.C20075f
    @Nullable
    /* renamed from: a */
    public String mo8144a(SSLSocket sSLSocket) {
        byte[] bArr;
        C20074e<Socket> eVar = this.f61841g;
        if (eVar == null || !eVar.m8156a((C20074e<Socket>) sSLSocket) || (bArr = (byte[]) this.f61841g.m8152d(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, C20026c.f61678e);
    }

    @Override // okhttp3.internal.p532g.C20075f
    /* renamed from: a */
    public void mo8150a(int i, String str, @Nullable Throwable th) {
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

    @Override // okhttp3.internal.p532g.C20075f
    /* renamed from: a */
    public Object mo8148a(String str) {
        return this.f61843i.m8163a(str);
    }

    @Override // okhttp3.internal.p532g.C20075f
    /* renamed from: a */
    public void mo8147a(String str, Object obj) {
        if (!this.f61843i.m8164a(obj)) {
            mo8150a(5, str, (Throwable) null);
        }
    }

    @Override // okhttp3.internal.p532g.C20075f
    /* renamed from: b */
    public boolean mo8139b(String str) {
        Exception e;
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return m8168a(str, cls, cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.mo8139b(str);
        } catch (IllegalAccessException e2) {
            e = e2;
            throw C20026c.m8327a("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e3) {
            e = e3;
            throw C20026c.m8327a("unable to determine cleartext support", e);
        } catch (InvocationTargetException e4) {
            e = e4;
            throw C20026c.m8327a("unable to determine cleartext support", e);
        }
    }

    /* renamed from: a */
    private boolean m8168a(String str, Class<?> cls, Object obj) throws InvocationTargetException, IllegalAccessException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
        } catch (NoSuchMethodException unused) {
            return m8167b(str, cls, obj);
        }
    }

    /* renamed from: b */
    private boolean m8167b(String str, Class<?> cls, Object obj) throws InvocationTargetException, IllegalAccessException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
        } catch (NoSuchMethodException unused) {
            return super.mo8139b(str);
        }
    }

    /* renamed from: f */
    private static boolean m8166f() {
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

    @Override // okhttp3.internal.p532g.C20075f
    /* renamed from: a */
    public AbstractC20115c mo8141a(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new C20067a(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.mo8141a(x509TrustManager);
        }
    }

    /* renamed from: a */
    public static C20075f m8169a() {
        Class<?> cls;
        C20074e eVar;
        C20074e eVar2;
        try {
            try {
                cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            } catch (ClassNotFoundException unused) {
                cls = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            }
            Class<?> cls2 = cls;
            C20074e eVar3 = new C20074e(null, "setUseSessionTickets", Boolean.TYPE);
            C20074e eVar4 = new C20074e(null, "setHostname", String.class);
            if (m8166f()) {
                C20074e eVar5 = new C20074e(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                eVar = new C20074e(null, "setAlpnProtocols", byte[].class);
                eVar2 = eVar5;
            } else {
                eVar2 = null;
                eVar = null;
            }
            return new C20066a(cls2, eVar3, eVar4, eVar2, eVar);
        } catch (ClassNotFoundException unused2) {
            return null;
        }
    }

    @Override // okhttp3.internal.p532g.C20075f
    /* renamed from: b */
    public AbstractC20118f mo8135b(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new C20068b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.mo8135b(x509TrustManager);
        }
    }

    /* renamed from: okhttp3.internal.g.a$a */
    /* loaded from: classes3.dex */
    static final class C20067a extends AbstractC20115c {

        /* renamed from: a */
        private final Object f61844a;

        /* renamed from: b */
        private final Method f61845b;

        public int hashCode() {
            return 0;
        }

        C20067a(Object obj, Method method) {
            this.f61844a = obj;
            this.f61845b = method;
        }

        @Override // okhttp3.internal.p534i.AbstractC20115c
        /* renamed from: a */
        public List<Certificate> mo7944a(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
            try {
                return (List) this.f61845b.invoke(this.f61844a, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
                sSLPeerUnverifiedException.initCause(e2);
                throw sSLPeerUnverifiedException;
            }
        }

        public boolean equals(Object obj) {
            return obj instanceof C20067a;
        }
    }

    /* renamed from: okhttp3.internal.g.a$c */
    /* loaded from: classes3.dex */
    static final class C20069c {

        /* renamed from: a */
        private final Method f61848a;

        /* renamed from: b */
        private final Method f61849b;

        /* renamed from: c */
        private final Method f61850c;

        C20069c(Method method, Method method2, Method method3) {
            this.f61848a = method;
            this.f61849b = method2;
            this.f61850c = method3;
        }

        /* renamed from: a */
        Object m8163a(String str) {
            Method method = this.f61848a;
            if (method != null) {
                try {
                    Object invoke = method.invoke(null, new Object[0]);
                    this.f61849b.invoke(invoke, str);
                    return invoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        /* renamed from: a */
        boolean m8164a(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                this.f61850c.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        /* renamed from: a */
        static C20069c m8165a() {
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
            return new C20069c(method3, method, method2);
        }
    }

    /* renamed from: okhttp3.internal.g.a$b */
    /* loaded from: classes3.dex */
    static final class C20068b implements AbstractC20118f {

        /* renamed from: a */
        private final X509TrustManager f61846a;

        /* renamed from: b */
        private final Method f61847b;

        C20068b(X509TrustManager x509TrustManager, Method method) {
            this.f61847b = method;
            this.f61846a = x509TrustManager;
        }

        @Override // okhttp3.internal.p534i.AbstractC20118f
        /* renamed from: a */
        public X509Certificate mo7927a(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.f61847b.invoke(this.f61846a, x509Certificate);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
                return null;
            } catch (IllegalAccessException e) {
                throw C20026c.m8327a("unable to get issues and signature", (Exception) e);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C20068b)) {
                return false;
            }
            C20068b bVar = (C20068b) obj;
            return this.f61846a.equals(bVar.f61846a) && this.f61847b.equals(bVar.f61847b);
        }

        public int hashCode() {
            return this.f61846a.hashCode() + (this.f61847b.hashCode() * 31);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000b, code lost:
        if (android.os.Build.VERSION.SDK_INT < 22) goto L9;
     */
    @Override // okhttp3.internal.p532g.C20075f
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public javax.net.ssl.SSLContext mo8140b() {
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
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.p532g.C20066a.mo8140b():javax.net.ssl.SSLContext");
    }
}
