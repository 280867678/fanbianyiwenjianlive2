package e.j0.k;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import d.j.b.c;
import d.j.b.d;
import e.b0;
import e.j0.k.i.f;
import e.j0.k.i.g;
import e.j0.k.i.h;
import e.j0.k.i.i;
import e.j0.k.i.j;
import e.j0.k.i.k;
import e.j0.k.i.l;
import e.j0.m.e;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public final class b extends h {

    /* renamed from: f  reason: collision with root package name */
    public static final boolean f3318f;

    /* renamed from: g  reason: collision with root package name */
    public static final a f3319g = new a(null);

    /* renamed from: d  reason: collision with root package name */
    public final List<k> f3320d;

    /* renamed from: e  reason: collision with root package name */
    public final h f3321e;

    /* loaded from: classes.dex */
    public static final class a {
        public a(c cVar) {
        }
    }

    /* renamed from: e.j0.k.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0069b implements e {

        /* renamed from: a  reason: collision with root package name */
        public final X509TrustManager f3322a;

        /* renamed from: b  reason: collision with root package name */
        public final Method f3323b;

        public C0069b(X509TrustManager x509TrustManager, Method method) {
            d.d(x509TrustManager, "trustManager");
            d.d(method, "findByIssuerAndSignatureMethod");
            this.f3322a = x509TrustManager;
            this.f3323b = method;
        }

        @Override // e.j0.m.e
        public X509Certificate a(X509Certificate x509Certificate) {
            d.d(x509Certificate, "cert");
            try {
                Object invoke = this.f3323b.invoke(this.f3322a, x509Certificate);
                if (invoke != null) {
                    return ((TrustAnchor) invoke).getTrustedCert();
                }
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.TrustAnchor");
            } catch (IllegalAccessException e2) {
                AssertionError assertionError = new AssertionError("unable to get issues and signature");
                assertionError.initCause(e2);
                throw assertionError;
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0069b)) {
                return false;
            }
            C0069b bVar = (C0069b) obj;
            return d.a(this.f3322a, bVar.f3322a) && d.a(this.f3323b, bVar.f3323b);
        }

        public int hashCode() {
            X509TrustManager x509TrustManager = this.f3322a;
            int i = 0;
            int hashCode = (x509TrustManager != null ? x509TrustManager.hashCode() : 0) * 31;
            Method method = this.f3323b;
            if (method != null) {
                i = method.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            StringBuilder i = b.a.a.a.a.i("CustomTrustRootIndex(trustManager=");
            i.append(this.f3322a);
            i.append(", findByIssuerAndSignatureMethod=");
            i.append(this.f3323b);
            i.append(")");
            return i.toString();
        }
    }

    static {
        int i;
        boolean z = true;
        boolean z2 = false;
        if (h.f3345c.c() && (i = Build.VERSION.SDK_INT) < 30) {
            if (i >= 21) {
                z2 = true;
            }
            if (!z2) {
                throw new IllegalStateException(b.a.a.a.a.b("Expected Android API level 21+ but was ", i).toString());
            }
        } else {
            z = false;
        }
        f3318f = z;
    }

    public b() {
        l lVar;
        Method method;
        Method method2;
        k[] kVarArr = new k[4];
        l.a aVar = l.h;
        d.d("com.android.org.conscrypt", "packageName");
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
            Class<?> cls2 = Class.forName("com.android.org.conscrypt.OpenSSLSocketFactoryImpl");
            Class<?> cls3 = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            d.c(cls3, "paramsClass");
            lVar = new l(cls, cls2, cls3);
        } catch (Exception e2) {
            h.f3343a.i("unable to load android socket classes", 5, e2);
            lVar = null;
        }
        kVarArr[0] = lVar;
        f.a aVar2 = f.f3354g;
        kVarArr[1] = new j(f.f3353f);
        kVarArr[2] = new j(i.f3364a);
        kVarArr[3] = new j(g.f3360a);
        List g2 = d.g.e.g(kVarArr);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) g2).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((k) next).c()) {
                arrayList.add(next);
            }
        }
        this.f3320d = arrayList;
        try {
            Class<?> cls4 = Class.forName("dalvik.system.CloseGuard");
            method3 = cls4.getMethod("get", new Class[0]);
            method = cls4.getMethod("open", String.class);
            method2 = cls4.getMethod("warnIfOpen", new Class[0]);
        } catch (Exception unused) {
            method2 = null;
            method = null;
        }
        this.f3321e = new h(method3, method, method2);
    }

    @Override // e.j0.k.h
    public e.j0.m.c b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        d.d(x509TrustManager, "trustManager");
        d.d(x509TrustManager, "trustManager");
        e.j0.k.i.b bVar = null;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        if (x509TrustManagerExtensions != null) {
            bVar = new e.j0.k.i.b(x509TrustManager, x509TrustManagerExtensions);
        }
        return bVar != null ? bVar : super.b(x509TrustManager);
    }

    @Override // e.j0.k.h
    public e c(X509TrustManager x509TrustManager) {
        d.d(x509TrustManager, "trustManager");
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            d.c(declaredMethod, "method");
            declaredMethod.setAccessible(true);
            return new C0069b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
    }

    @Override // e.j0.k.h
    public void d(SSLSocket sSLSocket, String str, List<b0> list) {
        Object obj;
        d.d(sSLSocket, "sslSocket");
        d.d(list, "protocols");
        Iterator<T> it = this.f3320d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((k) obj).a(sSLSocket)) {
                break;
            }
        }
        k kVar = (k) obj;
        if (kVar != null) {
            kVar.d(sSLSocket, str, list);
        }
    }

    @Override // e.j0.k.h
    public void e(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        d.d(socket, "socket");
        d.d(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT == 26) {
                throw new IOException("Exception in connect", e2);
            }
            throw e2;
        }
    }

    @Override // e.j0.k.h
    public String f(SSLSocket sSLSocket) {
        Object obj;
        d.d(sSLSocket, "sslSocket");
        Iterator<T> it = this.f3320d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((k) obj).a(sSLSocket)) {
                break;
            }
        }
        k kVar = (k) obj;
        if (kVar != null) {
            return kVar.b(sSLSocket);
        }
        return null;
    }

    @Override // e.j0.k.h
    public Object g(String str) {
        d.d(str, "closer");
        h hVar = this.f3321e;
        hVar.getClass();
        d.d(str, "closer");
        Method method = hVar.f3361a;
        if (method == null) {
            return null;
        }
        try {
            Object invoke = method.invoke(null, new Object[0]);
            Method method2 = hVar.f3362b;
            d.b(method2);
            method2.invoke(invoke, str);
            return invoke;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // e.j0.k.h
    public boolean h(String str) {
        d.d(str, "hostname");
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
        }
        if (i < 23) {
            return true;
        }
        NetworkSecurityPolicy instance = NetworkSecurityPolicy.getInstance();
        d.c(instance, "NetworkSecurityPolicy.getInstance()");
        return instance.isCleartextTrafficPermitted();
    }

    @Override // e.j0.k.h
    public void k(String str, Object obj) {
        d.d(str, "message");
        h hVar = this.f3321e;
        hVar.getClass();
        boolean z = false;
        if (obj != null) {
            try {
                Method method = hVar.f3363c;
                d.b(method);
                method.invoke(obj, new Object[0]);
                z = true;
            } catch (Exception unused) {
            }
        }
        if (!z) {
            h.j(this, str, 5, null, 4, null);
        }
    }
}
