package okhttp3.internal.p325f;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;
import okhttp3.internal.C6448c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okhttp3.internal.f.c */
/* loaded from: classes2.dex */
public final class Jdk9Platform extends Platform {

    /* renamed from: a */
    final Method f33384a;

    /* renamed from: b */
    final Method f33385b;

    Jdk9Platform(Method method, Method method2) {
        this.f33384a = method;
        this.f33385b = method2;
    }

    @Override // okhttp3.internal.p325f.Platform
    /* renamed from: a */
    public void mo1455a(SSLSocket sSLSocket, String str, List<Protocol> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            List<String> a = m1457a(list);
            this.f33384a.invoke(sSLParameters, a.toArray(new String[a.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw C6448c.m1632a("unable to set ssl parameters", (Exception) e);
        }
    }

    @Override // okhttp3.internal.p325f.Platform
    @Nullable
    /* renamed from: a */
    public String mo1456a(SSLSocket sSLSocket) {
        try {
            String str = (String) this.f33385b.invoke(sSLSocket, new Object[0]);
            if (str == null) {
                return null;
            }
            if (str.equals("")) {
                return null;
            }
            return str;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw C6448c.m1632a("unable to get selected protocols", (Exception) e);
        }
    }

    @Override // okhttp3.internal.p325f.Platform
    /* renamed from: a */
    public X509TrustManager mo1454a(SSLSocketFactory sSLSocketFactory) {
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on JDK 9+");
    }

    /* renamed from: a */
    public static Jdk9Platform m1472a() {
        try {
            return new Jdk9Platform(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
