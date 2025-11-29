package okhttp3.internal.p532g;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;
import okhttp3.internal.C20026c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okhttp3.internal.g.c */
/* loaded from: classes3.dex */
public final class C20071c extends C20075f {

    /* renamed from: a */
    final Method f61851a;

    /* renamed from: b */
    final Method f61852b;

    C20071c(Method method, Method method2) {
        this.f61851a = method;
        this.f61852b = method2;
    }

    @Override // okhttp3.internal.p532g.C20075f
    /* renamed from: a */
    public void mo8143a(SSLSocket sSLSocket, String str, List<Protocol> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            List<String> a = m8145a(list);
            this.f61851a.invoke(sSLParameters, a.toArray(new String[a.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw C20026c.m8327a("unable to set ssl parameters", (Exception) e);
        }
    }

    @Override // okhttp3.internal.p532g.C20075f
    @Nullable
    /* renamed from: a */
    public String mo8144a(SSLSocket sSLSocket) {
        try {
            String str = (String) this.f61852b.invoke(sSLSocket, new Object[0]);
            if (str == null) {
                return null;
            }
            if (str.equals("")) {
                return null;
            }
            return str;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw C20026c.m8327a("unable to get selected protocols", (Exception) e);
        }
    }

    @Override // okhttp3.internal.p532g.C20075f
    /* renamed from: a */
    public X509TrustManager mo8142a(SSLSocketFactory sSLSocketFactory) {
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on JDK 9+");
    }

    /* renamed from: a */
    public static C20071c m8160a() {
        try {
            return new C20071c(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
