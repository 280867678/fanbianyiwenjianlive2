package e.j0.k;

import d.j.b.c;
import d.j.b.d;
import e.b0;
import e.j0.m.b;
import f.e;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a */
    public static volatile h f3343a;

    /* renamed from: b */
    public static final Logger f3344b;

    /* renamed from: c */
    public static final a f3345c;

    /* loaded from: classes.dex */
    public static final class a {
        public a(c cVar) {
        }

        public final List<String> a(List<? extends b0> list) {
            d.d(list, "protocols");
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((b0) obj) != b0.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(b.b.a.a.a.l(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((b0) it.next()).f2973b);
            }
            return arrayList2;
        }

        public final byte[] b(List<? extends b0> list) {
            d.d(list, "protocols");
            e eVar = new e();
            Iterator it = ((ArrayList) a(list)).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                eVar.N(str.length());
                eVar.R(str);
            }
            return eVar.t(eVar.f3436c);
        }

        public final boolean c() {
            return d.a("Dalvik", System.getProperty("java.vm.name"));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ac, code lost:
        if (r0 != null) goto L_0x018e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d2, code lost:
        if (r0 != null) goto L_0x018e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f8, code lost:
        if (r0 != null) goto L_0x018e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0120, code lost:
        if (java.lang.Integer.parseInt(r0) >= 9) goto L_0x0185;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0189  */
    static {
        /*
            Method dump skipped, instructions count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j0.k.h.<clinit>():void");
    }

    public static /* synthetic */ void j(h hVar, String str, int i, Throwable th, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 4;
        }
        int i3 = i2 & 4;
        hVar.i(str, i, null);
    }

    public void a(SSLSocket sSLSocket) {
        d.d(sSLSocket, "sslSocket");
    }

    public e.j0.m.c b(X509TrustManager x509TrustManager) {
        d.d(x509TrustManager, "trustManager");
        return new e.j0.m.a(c(x509TrustManager));
    }

    public e.j0.m.e c(X509TrustManager x509TrustManager) {
        d.d(x509TrustManager, "trustManager");
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        d.c(acceptedIssuers, "trustManager.acceptedIssuers");
        return new b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void d(SSLSocket sSLSocket, String str, List<b0> list) {
        d.d(sSLSocket, "sslSocket");
        d.d(list, "protocols");
    }

    public void e(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        d.d(socket, "socket");
        d.d(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i);
    }

    public String f(SSLSocket sSLSocket) {
        d.d(sSLSocket, "sslSocket");
        return null;
    }

    public Object g(String str) {
        d.d(str, "closer");
        if (f3344b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public boolean h(String str) {
        d.d(str, "hostname");
        return true;
    }

    public void i(String str, int i, Throwable th) {
        d.d(str, "message");
        f3344b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public void k(String str, Object obj) {
        d.d(str, "message");
        if (obj == null) {
            str = b.a.a.a.a.e(str, " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        i(str, 5, (Throwable) obj);
    }

    public SSLContext l() {
        SSLContext instance = SSLContext.getInstance("TLS");
        d.c(instance, "SSLContext.getInstance(\"TLS\")");
        return instance;
    }

    public SSLSocketFactory m(X509TrustManager x509TrustManager) {
        d.d(x509TrustManager, "trustManager");
        try {
            SSLContext l = l();
            l.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = l.getSocketFactory();
            d.c(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e2) {
            AssertionError assertionError = new AssertionError("No System TLS: " + e2);
            assertionError.initCause(e2);
            throw assertionError;
        }
    }

    public X509TrustManager n() {
        TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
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

    public String toString() {
        String simpleName = getClass().getSimpleName();
        d.c(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
