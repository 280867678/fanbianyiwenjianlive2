package com;

import arm.gk;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: ۖۖۖۢۖۖۖۖۢۢۖۢۢۢۖۖۖۖۖۢۢۖۢۢۖۢۖۢۖۢ */
/* renamed from: com.hx */
/* loaded from: classes6.dex */
public class C7631hx {

    /* renamed from: a */
    public static final C7631hx f25459a;

    /* renamed from: b */
    public static final Logger f25460b;

    static {
        C7631hx a = C7632hy.m44269a();
        if (a == null && (a = C7697iq.m44064a()) == null && (a = C7956jf.m43711a()) == null) {
            a = new C7631hx();
        }
        f25459a = a;
        f25460b = Logger.getLogger(C4547eA.class.getName());
    }

    /* renamed from: a */
    public static List<String> m44270a(List<gk> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            EnumC5155fm fmVar = list.get(i);
            if (fmVar != EnumC5155fm.HTTP_1_0) {
                arrayList.add(fmVar.toString());
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public AbstractC7610hu mo44264a(X509TrustManager x509TrustManager) {
        AbstractC8589oW oWVar;
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            oWVar = new C8590oX(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            oWVar = new C8591oY(x509TrustManager.getAcceptedIssuers());
        }
        return new C8052lV(oWVar);
    }

    /* renamed from: a */
    public Object mo44267a(String str) {
        if (f25460b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    /* renamed from: a */
    public void mo44268a(int i, String str, Throwable th) {
        f25460b.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    /* renamed from: a */
    public void mo44266a(String str, Object obj) {
        if (obj == null) {
            str = C7565hQ.m44560a(str, " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        mo44268a(5, str, (Throwable) obj);
    }

    /* renamed from: a */
    public void mo44265a(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        socket.connect(inetSocketAddress, i);
    }

    /* renamed from: a */
    public void mo43710a(SSLSocket sSLSocket) {
    }

    /* renamed from: a */
    public void mo43709a(SSLSocket sSLSocket, String str, List<gk> list) {
    }

    /* renamed from: b */
    public String mo43708b(SSLSocket sSLSocket) {
        return null;
    }

    /* renamed from: b */
    public boolean mo44263b(String str) {
        return true;
    }
}
