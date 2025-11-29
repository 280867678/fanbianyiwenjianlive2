package e.j0.k;

import d.j.b.c;
import e.b0;
import java.security.KeyStore;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.conscrypt.Conscrypt;
import org.conscrypt.ConscryptHostnameVerifier;

/* loaded from: classes.dex */
public final class d extends h {

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f3327e;

    /* renamed from: f  reason: collision with root package name */
    public static final a f3328f;

    /* renamed from: d  reason: collision with root package name */
    public final Provider f3329d;

    /* loaded from: classes.dex */
    public static final class a {
        public a(c cVar) {
        }

        public final boolean a(int i, int i2, int i3) {
            Conscrypt.Version version = Conscrypt.version();
            if (version != null) {
                return version.major() != i ? version.major() > i : version.minor() != i2 ? version.minor() > i2 : version.patch() >= i3;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements ConscryptHostnameVerifier {

        /* renamed from: a  reason: collision with root package name */
        public static final b f3330a = new b();
    }

    static {
        a aVar = new a(null);
        f3328f = aVar;
        boolean z = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, aVar.getClass().getClassLoader());
            if (Conscrypt.isAvailable()) {
                if (aVar.a(2, 1, 0)) {
                    z = true;
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        f3327e = z;
    }

    public d() {
        Provider newProvider = Conscrypt.newProvider();
        d.j.b.d.c(newProvider, "Conscrypt.newProvider()");
        this.f3329d = newProvider;
    }

    @Override // e.j0.k.h
    public void d(SSLSocket sSLSocket, String str, List<b0> list) {
        d.j.b.d.d(sSLSocket, "sslSocket");
        d.j.b.d.d(list, "protocols");
        if (Conscrypt.isConscrypt(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            d.j.b.d.d(list, "protocols");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (true) {
                boolean z = false;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((b0) next) != b0.HTTP_1_0) {
                    z = true;
                }
                if (z) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(b.b.a.a.a.l(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((b0) it2.next()).f2973b);
            }
            Object[] array = arrayList2.toArray(new String[0]);
            if (array != null) {
                Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        super.d(sSLSocket, str, list);
    }

    @Override // e.j0.k.h
    public String f(SSLSocket sSLSocket) {
        d.j.b.d.d(sSLSocket, "sslSocket");
        if (Conscrypt.isConscrypt(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        super.f(sSLSocket);
        return null;
    }

    @Override // e.j0.k.h
    public SSLContext l() {
        SSLContext instance = SSLContext.getInstance("TLS", this.f3329d);
        d.j.b.d.c(instance, "SSLContext.getInstance(\"TLS\", provider)");
        return instance;
    }

    @Override // e.j0.k.h
    public SSLSocketFactory m(X509TrustManager x509TrustManager) {
        d.j.b.d.d(x509TrustManager, "trustManager");
        SSLContext instance = SSLContext.getInstance("TLS", this.f3329d);
        d.j.b.d.c(instance, "SSLContext.getInstance(\"TLS\", provider)");
        instance.init(null, new TrustManager[]{x509TrustManager}, null);
        SSLSocketFactory socketFactory = instance.getSocketFactory();
        d.j.b.d.c(socketFactory, "newSSLContext().apply {\n…null)\n    }.socketFactory");
        return socketFactory;
    }

    @Override // e.j0.k.h
    public X509TrustManager n() {
        TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        instance.init((KeyStore) null);
        d.j.b.d.c(instance, "TrustManagerFactory.getI…(null as KeyStore?)\n    }");
        TrustManager[] trustManagers = instance.getTrustManagers();
        d.j.b.d.b(trustManagers);
        boolean z = true;
        if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
            z = false;
        }
        if (z) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager != null) {
                X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                Conscrypt.setHostnameVerifier(x509TrustManager, b.f3330a);
                return x509TrustManager;
            }
            throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        }
        StringBuilder i = b.a.a.a.a.i("Unexpected default trust managers: ");
        String arrays = Arrays.toString(trustManagers);
        d.j.b.d.c(arrays, "java.util.Arrays.toString(this)");
        i.append(arrays);
        throw new IllegalStateException(i.toString().toString());
    }
}
