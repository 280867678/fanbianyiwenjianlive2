package p448h.p449i0.p458k;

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
import p423f.p427s.C7143l;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.EnumC7271b0;
import p448h.p449i0.p458k.p459i.AbstractC7484k;
import p448h.p449i0.p458k.p459i.C7466b;
import p448h.p449i0.p458k.p459i.C7471f;
import p448h.p449i0.p458k.p459i.C7474g;
import p448h.p449i0.p458k.p459i.C7477h;
import p448h.p449i0.p458k.p459i.C7479i;
import p448h.p449i0.p458k.p459i.C7482j;
import p448h.p449i0.p458k.p459i.C7485l;
import p448h.p449i0.p461m.AbstractC7491c;
import p448h.p449i0.p461m.AbstractC7494e;

/* renamed from: h.i0.k.b */
/* loaded from: classes2.dex */
public final class C7447b extends C7462h {

    /* renamed from: d */
    private static final boolean f27203d;

    /* renamed from: e */
    public static final C7448a f27204e = new C7448a(null);

    /* renamed from: f */
    private final List<AbstractC7484k> f27205f;

    /* renamed from: g */
    private final C7477h f27206g;

    /* renamed from: h.i0.k.b$a */
    /* loaded from: classes2.dex */
    public static final class C7448a {
        private C7448a() {
        }

        public /* synthetic */ C7448a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final C7462h mo25738a() {
            if (mo25739b()) {
                return new C7447b();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean mo25739b() {
            return C7447b.f27203d;
        }
    }

    /* renamed from: h.i0.k.b$b */
    /* loaded from: classes2.dex */
    public static final class C7449b implements AbstractC7494e {

        /* renamed from: a */
        private final X509TrustManager f27207a;

        /* renamed from: b */
        private final Method f27208b;

        public C7449b(X509TrustManager x509TrustManager, Method method) {
            C7234l.m30617e(x509TrustManager, "trustManager");
            C7234l.m30617e(method, "findByIssuerAndSignatureMethod");
            this.f27207a = x509TrustManager;
            this.f27208b = method;
        }

        @Override // p448h.p449i0.p461m.AbstractC7494e
        /* renamed from: a */
        public X509Certificate mo25740a(X509Certificate x509Certificate) {
            C7234l.m30617e(x509Certificate, "cert");
            try {
                Object invoke = this.f27208b.invoke(this.f27207a, x509Certificate);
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
                if (!(obj instanceof C7449b)) {
                    return false;
                }
                C7449b c7449b = (C7449b) obj;
                return C7234l.m30613a(this.f27207a, c7449b.f27207a) && C7234l.m30613a(this.f27208b, c7449b.f27208b);
            }
            return true;
        }

        public int hashCode() {
            X509TrustManager x509TrustManager = this.f27207a;
            int i = 0;
            int hashCode = (x509TrustManager != null ? x509TrustManager.hashCode() : 0) * 31;
            Method method = this.f27208b;
            if (method != null) {
                i = method.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f27207a + ", findByIssuerAndSignatureMethod=" + this.f27208b + ")";
        }
    }

    static {
        int i;
        boolean z = true;
        boolean z2 = false;
        if (C7462h.f27232c.mo25767h() && (i = Build.VERSION.SDK_INT) < 30) {
            if (i >= 21) {
                z2 = true;
            }
            if (!z2) {
                throw new IllegalStateException(("Expected Android API level 21+ but was " + i).toString());
            }
        } else {
            z = false;
        }
        f27203d = z;
    }

    public C7447b() {
        List m30489j;
        m30489j = C7143l.m30489j(C7485l.C7486a.m31788b(C7485l.f27259h, null, 1, null), new C7482j(C7471f.f27242b.mo25784d()), new C7482j(C7479i.f27256b.mo25791a()), new C7482j(C7474g.f27250b.mo25787a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : m30489j) {
            if (((AbstractC7484k) obj).mo25769b()) {
                arrayList.add(obj);
            }
        }
        this.f27205f = arrayList;
        this.f27206g = C7477h.f27251a.mo25790a();
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: c */
    public AbstractC7491c mo25728c(X509TrustManager x509TrustManager) {
        C7234l.m30617e(x509TrustManager, "trustManager");
        C7466b mo25777a = C7466b.f27234b.mo25777a(x509TrustManager);
        return mo25777a != null ? mo25777a : super.mo25728c(x509TrustManager);
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: d */
    public AbstractC7494e mo25734d(X509TrustManager x509TrustManager) {
        C7234l.m30617e(x509TrustManager, "trustManager");
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            C7234l.m30616d(declaredMethod, "method");
            declaredMethod.setAccessible(true);
            return new C7449b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.mo25734d(x509TrustManager);
        }
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: e */
    public void mo25729e(SSLSocket sSLSocket, String str, List<EnumC7271b0> list) {
        Object obj;
        C7234l.m30617e(sSLSocket, "sslSocket");
        C7234l.m30617e(list, "protocols");
        Iterator<T> it = this.f27205f.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AbstractC7484k) obj).mo25768a(sSLSocket)) {
                break;
            }
        }
        AbstractC7484k abstractC7484k = (AbstractC7484k) obj;
        if (abstractC7484k != null) {
            abstractC7484k.mo25771d(sSLSocket, str, list);
        }
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: f */
    public void mo25735f(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        C7234l.m30617e(socket, "socket");
        C7234l.m30617e(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e;
            }
            throw new IOException("Exception in connect", e);
        }
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: h */
    public String mo25730h(SSLSocket sSLSocket) {
        Object obj;
        C7234l.m30617e(sSLSocket, "sslSocket");
        Iterator<T> it = this.f27205f.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AbstractC7484k) obj).mo25768a(sSLSocket)) {
                break;
            }
        }
        AbstractC7484k abstractC7484k = (AbstractC7484k) obj;
        if (abstractC7484k != null) {
            return abstractC7484k.mo25770c(sSLSocket);
        }
        return null;
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: i */
    public Object mo25736i(String str) {
        C7234l.m30617e(str, "closer");
        return this.f27206g.mo25788a(str);
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: j */
    public boolean mo25731j(String str) {
        C7234l.m30617e(str, "hostname");
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
        }
        if (i < 23) {
            return true;
        }
        NetworkSecurityPolicy networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
        C7234l.m30616d(networkSecurityPolicy, "NetworkSecurityPolicy.getInstance()");
        return networkSecurityPolicy.isCleartextTrafficPermitted();
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: m */
    public void mo25737m(String str, Object obj) {
        C7234l.m30617e(str, "message");
        if (!this.f27206g.mo25789b(obj)) {
            C7462h.m31707l(this, str, 5, null, 4, null);
        }
    }
}
