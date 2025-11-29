package p446h.p447i0.p456k;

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
import p421f.p425s.C7170l;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.EnumC7298b0;
import p446h.p447i0.p456k.p457i.AbstractC7511k;
import p446h.p447i0.p456k.p457i.C7493b;
import p446h.p447i0.p456k.p457i.C7498f;
import p446h.p447i0.p456k.p457i.C7501g;
import p446h.p447i0.p456k.p457i.C7504h;
import p446h.p447i0.p456k.p457i.C7506i;
import p446h.p447i0.p456k.p457i.C7509j;
import p446h.p447i0.p456k.p457i.C7512l;
import p446h.p447i0.p459m.AbstractC7518c;
import p446h.p447i0.p459m.AbstractC7521e;

/* renamed from: h.i0.k.b */
/* loaded from: classes2.dex */
public final class C7474b extends C7489h {

    /* renamed from: d */
    private static final boolean f30052d;

    /* renamed from: e */
    public static final C7475a f30053e = new C7475a(null);

    /* renamed from: f */
    private final List<AbstractC7511k> f30054f;

    /* renamed from: g */
    private final C7504h f30055g;

    /* renamed from: h.i0.k.b$a */
    /* loaded from: classes2.dex */
    public static final class C7475a {
        private C7475a() {
        }

        public /* synthetic */ C7475a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final C7489h m948a() {
            if (m947b()) {
                return new C7474b();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m947b() {
            return C7474b.f30052d;
        }
    }

    /* renamed from: h.i0.k.b$b */
    /* loaded from: classes2.dex */
    public static final class C7476b implements AbstractC7521e {

        /* renamed from: a */
        private final X509TrustManager f30056a;

        /* renamed from: b */
        private final Method f30057b;

        public C7476b(X509TrustManager x509TrustManager, Method method) {
            C7261l.m1863e(x509TrustManager, "trustManager");
            C7261l.m1863e(method, "findByIssuerAndSignatureMethod");
            this.f30056a = x509TrustManager;
            this.f30057b = method;
        }

        @Override // p446h.p447i0.p459m.AbstractC7521e
        /* renamed from: a */
        public X509Certificate mo864a(X509Certificate x509Certificate) {
            C7261l.m1863e(x509Certificate, "cert");
            try {
                Object invoke = this.f30057b.invoke(this.f30056a, x509Certificate);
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
                if (!(obj instanceof C7476b)) {
                    return false;
                }
                C7476b c7476b = (C7476b) obj;
                return C7261l.m1867a(this.f30056a, c7476b.f30056a) && C7261l.m1867a(this.f30057b, c7476b.f30057b);
            }
            return true;
        }

        public int hashCode() {
            X509TrustManager x509TrustManager = this.f30056a;
            int i = 0;
            int hashCode = (x509TrustManager != null ? x509TrustManager.hashCode() : 0) * 31;
            Method method = this.f30057b;
            if (method != null) {
                i = method.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f30056a + ", findByIssuerAndSignatureMethod=" + this.f30057b + ")";
        }
    }

    static {
        int i;
        boolean z = true;
        boolean z2 = false;
        if (C7489h.f30081c.m907h() && (i = Build.VERSION.SDK_INT) < 30) {
            if (i >= 21) {
                z2 = true;
            }
            if (!z2) {
                throw new IllegalStateException(("Expected Android API level 21+ but was " + i).toString());
            }
        } else {
            z = false;
        }
        f30052d = z;
    }

    public C7474b() {
        List m1977j;
        m1977j = C7170l.m1977j(C7512l.C7513a.m874b(C7512l.f30108h, null, 1, null), new C7509j(C7498f.f30091b.m890d()), new C7509j(C7506i.f30105b.m883a()), new C7509j(C7501g.f30099b.m888a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : m1977j) {
            if (((AbstractC7511k) obj).mo878b()) {
                arrayList.add(obj);
            }
        }
        this.f30054f = arrayList;
        this.f30055g = C7504h.f30100a.m885a();
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: c */
    public AbstractC7518c mo928c(X509TrustManager x509TrustManager) {
        C7261l.m1863e(x509TrustManager, "trustManager");
        C7493b m901a = C7493b.f30083b.m901a(x509TrustManager);
        return m901a != null ? m901a : super.mo928c(x509TrustManager);
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: d */
    public AbstractC7521e mo927d(X509TrustManager x509TrustManager) {
        C7261l.m1863e(x509TrustManager, "trustManager");
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            C7261l.m1864d(declaredMethod, "method");
            declaredMethod.setAccessible(true);
            return new C7476b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.mo927d(x509TrustManager);
        }
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: e */
    public void mo926e(SSLSocket sSLSocket, String str, List<EnumC7298b0> list) {
        Object obj;
        C7261l.m1863e(sSLSocket, "sslSocket");
        C7261l.m1863e(list, "protocols");
        Iterator<T> it = this.f30054f.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AbstractC7511k) obj).mo879a(sSLSocket)) {
                break;
            }
        }
        AbstractC7511k abstractC7511k = (AbstractC7511k) obj;
        if (abstractC7511k != null) {
            abstractC7511k.mo876d(sSLSocket, str, list);
        }
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: f */
    public void mo925f(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        C7261l.m1863e(socket, "socket");
        C7261l.m1863e(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e;
            }
            throw new IOException("Exception in connect", e);
        }
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: h */
    public String mo923h(SSLSocket sSLSocket) {
        Object obj;
        C7261l.m1863e(sSLSocket, "sslSocket");
        Iterator<T> it = this.f30054f.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AbstractC7511k) obj).mo879a(sSLSocket)) {
                break;
            }
        }
        AbstractC7511k abstractC7511k = (AbstractC7511k) obj;
        if (abstractC7511k != null) {
            return abstractC7511k.mo877c(sSLSocket);
        }
        return null;
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: i */
    public Object mo922i(String str) {
        C7261l.m1863e(str, "closer");
        return this.f30055g.m887a(str);
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: j */
    public boolean mo921j(String str) {
        C7261l.m1863e(str, "hostname");
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
        }
        if (i < 23) {
            return true;
        }
        NetworkSecurityPolicy networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
        C7261l.m1864d(networkSecurityPolicy, "NetworkSecurityPolicy.getInstance()");
        return networkSecurityPolicy.isCleartextTrafficPermitted();
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: m */
    public void mo918m(String str, Object obj) {
        C7261l.m1863e(str, "message");
        if (!this.f30055g.m886b(obj)) {
            C7489h.m919l(this, str, 5, null, 4, null);
        }
    }
}
