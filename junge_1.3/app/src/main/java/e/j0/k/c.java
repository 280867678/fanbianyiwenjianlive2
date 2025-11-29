package e.j0.k;

import d.j.b.d;
import e.b0;
import java.security.KeyStore;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import org.bouncycastle.jsse.provider.BouncyCastleJsseProvider;

/* loaded from: classes.dex */
public final class c extends h {

    /* renamed from: e  reason: collision with root package name */
    public static final boolean f3324e;

    /* renamed from: f  reason: collision with root package name */
    public static final a f3325f;

    /* renamed from: d  reason: collision with root package name */
    public final Provider f3326d = new BouncyCastleJsseProvider();

    /* loaded from: classes.dex */
    public static final class a {
        public a(d.j.b.c cVar) {
        }
    }

    static {
        a aVar = new a(null);
        f3325f = aVar;
        boolean z = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, aVar.getClass().getClassLoader());
            z = true;
        } catch (ClassNotFoundException unused) {
        }
        f3324e = z;
    }

    @Override // e.j0.k.h
    public void d(SSLSocket sSLSocket, String str, List<b0> list) {
        d.d(sSLSocket, "sslSocket");
        d.d(list, "protocols");
        if (sSLSocket instanceof BCSSLSocket) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            d.d(list, "protocols");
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
            d.c(parameters, "sslParameters");
            Object[] array = arrayList2.toArray(new String[0]);
            if (array != null) {
                parameters.setApplicationProtocols((String[]) array);
                bCSSLSocket.setParameters(parameters);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        super.d(sSLSocket, str, list);
    }

    @Override // e.j0.k.h
    public String f(SSLSocket sSLSocket) {
        d.d(sSLSocket, "sslSocket");
        if (sSLSocket instanceof BCSSLSocket) {
            String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
            if (applicationProtocol != null && (applicationProtocol.hashCode() != 0 || !applicationProtocol.equals(""))) {
                return applicationProtocol;
            }
        } else {
            super.f(sSLSocket);
        }
        return null;
    }

    @Override // e.j0.k.h
    public SSLContext l() {
        SSLContext instance = SSLContext.getInstance("TLS", this.f3326d);
        d.c(instance, "SSLContext.getInstance(\"TLS\", provider)");
        return instance;
    }

    @Override // e.j0.k.h
    public X509TrustManager n() {
        TrustManagerFactory instance = TrustManagerFactory.getInstance("PKIX", "BCJSSE");
        instance.init((KeyStore) null);
        d.c(instance, "factory");
        TrustManager[] trustManagers = instance.getTrustManagers();
        d.b(trustManagers);
        boolean z = true;
        if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
            z = false;
        }
        if (z) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager != null) {
                return (X509TrustManager) trustManager;
            }
            throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        }
        StringBuilder i = b.a.a.a.a.i("Unexpected default trust managers: ");
        String arrays = Arrays.toString(trustManagers);
        d.c(arrays, "java.util.Arrays.toString(this)");
        i.append(arrays);
        throw new IllegalStateException(i.toString().toString());
    }
}
