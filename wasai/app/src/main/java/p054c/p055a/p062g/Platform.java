package p054c.p055a.p062g;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import p054c.OkHttpClient;
import p054c.Protocol;
import p054c.p055a.p064i.BasicCertificateChainCleaner;
import p054c.p055a.p064i.CertificateChainCleaner;
import p054c.p055a.p064i.TrustRootIndex;
import p462d.Buffer;

/* renamed from: c.a.g.e */
/* loaded from: classes.dex */
public class Platform {

    /* renamed from: a */
    private static final Platform f4783a = m21234a();

    /* renamed from: b */
    private static final Logger f4784b = Logger.getLogger(OkHttpClient.class.getName());

    /* renamed from: a */
    public String mo21228a(SSLSocket sSLSocket) {
        return null;
    }

    /* renamed from: a */
    public void mo21227a(SSLSocket sSLSocket, String str, List<Protocol> list) {
    }

    /* renamed from: b */
    public void mo21222b(SSLSocket sSLSocket) {
    }

    /* renamed from: b */
    public boolean mo21224b(String str) {
        return true;
    }

    /* renamed from: b */
    public static Platform m21225b() {
        return f4783a;
    }

    /* renamed from: a */
    public void mo21230a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    /* renamed from: a */
    public void mo21233a(int i, String str, Throwable th) {
        f4784b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    /* renamed from: a */
    public Object mo21232a(String str) {
        if (f4784b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    /* renamed from: a */
    public void mo21231a(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        mo21233a(5, str, (Throwable) obj);
    }

    /* renamed from: a */
    public static List<String> m21229a(List<Protocol> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Protocol yVar = list.get(i);
            if (yVar != Protocol.HTTP_1_0) {
                arrayList.add(yVar.toString());
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public CertificateChainCleaner mo21226a(X509TrustManager x509TrustManager) {
        return new BasicCertificateChainCleaner(TrustRootIndex.m21199a(x509TrustManager));
    }

    /* renamed from: a */
    private static Platform m21234a() {
        Platform a = AndroidPlatform.m21247a();
        if (a != null) {
            return a;
        }
        Jdk9Platform a2 = Jdk9Platform.m21243a();
        if (a2 != null) {
            return a2;
        }
        Platform a3 = JdkWithJettyBootPlatform.m21242a();
        return a3 != null ? a3 : new Platform();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static byte[] m21223b(List<Protocol> list) {
        Buffer cVar = new Buffer();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Protocol yVar = list.get(i);
            if (yVar != Protocol.HTTP_1_0) {
                cVar.mo237k(yVar.toString().length());
                cVar.mo243b(yVar.toString());
            }
        }
        return cVar.mo207s();
    }
}
