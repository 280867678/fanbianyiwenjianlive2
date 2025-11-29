package g.k0.m;

import g.a0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Jdk9Platform.java */
/* loaded from: classes.dex */
public final class c extends f {

    /* renamed from: c  reason: collision with root package name */
    final Method f12250c;

    /* renamed from: d  reason: collision with root package name */
    final Method f12251d;

    c(Method method, Method method2) {
        this.f12250c = method;
        this.f12251d = method2;
    }

    @Override // g.k0.m.f
    public void a(SSLSocket sSLSocket, String str, List<a0> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            List<String> a2 = f.a(list);
            this.f12250c.invoke(sSLParameters, a2.toArray(new String[a2.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw g.k0.c.a("unable to set ssl parameters", (Exception) e2);
        }
    }

    @Override // g.k0.m.f
    @Nullable
    public String b(SSLSocket sSLSocket) {
        try {
            String str = (String) this.f12251d.invoke(sSLSocket, new Object[0]);
            if (str == null) {
                return null;
            }
            if (str.equals("")) {
                return null;
            }
            return str;
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw g.k0.c.a("unable to get selected protocols", (Exception) e2);
        }
    }

    @Override // g.k0.m.f
    public X509TrustManager c(SSLSocketFactory sSLSocketFactory) {
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on JDK 9+");
    }

    public static c c() {
        try {
            return new c(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
