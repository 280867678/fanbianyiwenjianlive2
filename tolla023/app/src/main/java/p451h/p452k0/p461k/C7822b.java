package p451h.p452k0.p461k;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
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
import p426f.p430s.C7512l;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.EnumC7641b0;
import p451h.p452k0.p461k.p462i.AbstractC7859k;
import p451h.p452k0.p461k.p462i.C7841b;
import p451h.p452k0.p461k.p462i.C7846f;
import p451h.p452k0.p461k.p462i.C7849g;
import p451h.p452k0.p461k.p462i.C7852h;
import p451h.p452k0.p461k.p462i.C7854i;
import p451h.p452k0.p461k.p462i.C7857j;
import p451h.p452k0.p461k.p462i.C7860l;
import p451h.p452k0.p464m.AbstractC7866c;
import p451h.p452k0.p464m.AbstractC7869e;

/* renamed from: h.k0.k.b */
/* loaded from: classes2.dex */
public final class C7822b extends C7837h {

    /* renamed from: d */
    private static final boolean f30815d;

    /* renamed from: e */
    public static final C7823a f30816e = new C7823a(null);

    /* renamed from: f */
    private final List<AbstractC7859k> f30817f;

    /* renamed from: g */
    private final C7852h f30818g;

    /* renamed from: h.k0.k.b$a */
    /* loaded from: classes2.dex */
    public static final class C7823a {
        private C7823a() {
        }

        public /* synthetic */ C7823a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final C7837h m1048a() {
            if (m1047b()) {
                return new C7822b();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m1047b() {
            return C7822b.f30815d;
        }
    }

    /* renamed from: h.k0.k.b$b */
    /* loaded from: classes2.dex */
    public static final class C7824b implements AbstractC7869e {

        /* renamed from: a */
        private final X509TrustManager f30819a;

        /* renamed from: b */
        private final Method f30820b;

        public C7824b(X509TrustManager x509TrustManager, Method method) {
            C7603l.m1980e(x509TrustManager, "trustManager");
            C7603l.m1980e(method, "findByIssuerAndSignatureMethod");
            this.f30819a = x509TrustManager;
            this.f30820b = method;
        }

        @Override // p451h.p452k0.p464m.AbstractC7869e
        /* renamed from: a */
        public X509Certificate mo964a(X509Certificate x509Certificate) {
            C7603l.m1980e(x509Certificate, "cert");
            try {
                Object invoke = this.f30820b.invoke(this.f30819a, x509Certificate);
                if (invoke == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.TrustAnchor");
                }
                return ((TrustAnchor) invoke).getTrustedCert();
            } catch (IllegalAccessException e) {
                throw new AssertionError("unable to get issues and signature", e);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                if (!(obj instanceof C7824b)) {
                    return false;
                }
                C7824b c7824b = (C7824b) obj;
                return C7603l.m1984a(this.f30819a, c7824b.f30819a) && C7603l.m1984a(this.f30820b, c7824b.f30820b);
            }
            return true;
        }

        public int hashCode() {
            X509TrustManager x509TrustManager = this.f30819a;
            int i = 0;
            int hashCode = (x509TrustManager != null ? x509TrustManager.hashCode() : 0) * 31;
            Method method = this.f30820b;
            if (method != null) {
                i = method.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f30819a + ", findByIssuerAndSignatureMethod=" + this.f30820b + ")";
        }
    }

    static {
        int i;
        boolean z = true;
        boolean z2 = false;
        if (C7837h.f30844c.m1007h() && (i = Build.VERSION.SDK_INT) < 30) {
            if (i >= 21) {
                z2 = true;
            }
            if (!z2) {
                throw new IllegalStateException(("Expected Android API level 21+ but was " + i).toString());
            }
        } else {
            z = false;
        }
        f30815d = z;
    }

    public C7822b() {
        List m2096k;
        m2096k = C7512l.m2096k(C7860l.C7861a.m974b(C7860l.f30871h, null, 1, null), new C7857j(C7846f.f30854b.m990d()), new C7857j(C7854i.f30868b.m983a()), new C7857j(C7849g.f30862b.m988a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : m2096k) {
            if (((AbstractC7859k) obj).mo978b()) {
                arrayList.add(obj);
            }
        }
        this.f30817f = arrayList;
        this.f30818g = C7852h.f30863a.m985a();
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: c */
    public AbstractC7866c mo1028c(X509TrustManager x509TrustManager) {
        C7603l.m1980e(x509TrustManager, "trustManager");
        C7841b m1001a = C7841b.f30846b.m1001a(x509TrustManager);
        return m1001a != null ? m1001a : super.mo1028c(x509TrustManager);
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: d */
    public AbstractC7869e mo1027d(X509TrustManager x509TrustManager) {
        C7603l.m1980e(x509TrustManager, "trustManager");
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            C7603l.m1981d(declaredMethod, "method");
            declaredMethod.setAccessible(true);
            return new C7824b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.mo1027d(x509TrustManager);
        }
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: e */
    public void mo1026e(SSLSocket sSLSocket, String str, List<EnumC7641b0> list) {
        Object obj;
        C7603l.m1980e(sSLSocket, "sslSocket");
        C7603l.m1980e(list, "protocols");
        Iterator<T> it = this.f30817f.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AbstractC7859k) obj).mo979a(sSLSocket)) {
                break;
            }
        }
        AbstractC7859k abstractC7859k = (AbstractC7859k) obj;
        if (abstractC7859k != null) {
            abstractC7859k.mo976d(sSLSocket, str, list);
        }
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: f */
    public void mo1025f(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        C7603l.m1980e(socket, "socket");
        C7603l.m1980e(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e;
            }
            throw new IOException("Exception in connect", e);
        }
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: h */
    public String mo1023h(SSLSocket sSLSocket) {
        Object obj;
        C7603l.m1980e(sSLSocket, "sslSocket");
        Iterator<T> it = this.f30817f.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AbstractC7859k) obj).mo979a(sSLSocket)) {
                break;
            }
        }
        AbstractC7859k abstractC7859k = (AbstractC7859k) obj;
        if (abstractC7859k != null) {
            return abstractC7859k.mo977c(sSLSocket);
        }
        return null;
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: i */
    public Object mo1022i(String str) {
        C7603l.m1980e(str, "closer");
        return this.f30818g.m987a(str);
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: j */
    public boolean mo1021j(String str) {
        C7603l.m1980e(str, "hostname");
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
        }
        if (i < 23) {
            return true;
        }
        NetworkSecurityPolicy networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
        C7603l.m1981d(networkSecurityPolicy, "NetworkSecurityPolicy.getInstance()");
        return networkSecurityPolicy.isCleartextTrafficPermitted();
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: m */
    public void mo1018m(String str, Object obj) {
        C7603l.m1980e(str, "message");
        if (!this.f30818g.m986b(obj)) {
            C7837h.m1019l(this, str, 5, null, 4, null);
        }
    }
}
