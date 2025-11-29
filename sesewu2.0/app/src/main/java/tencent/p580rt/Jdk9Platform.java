package tencent.p580rt;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import tencent.p332jt.Protocol;

/* renamed from: tencent.rt.e */
/* loaded from: classes.dex */
public final class Jdk9Platform extends C5248f {

    /* renamed from: c */
    public final Method f20088c;

    /* renamed from: d */
    public final Method f20089d;

    public Jdk9Platform(Method method, Method method2) {
        this.f20088c = method;
        this.f20089d = method2;
    }

    @Override // tencent.p580rt.C5248f
    /* renamed from: g */
    public void mo3685g(SSLSocket sSLSocket, String str, List<Protocol> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            ArrayList arrayList = (ArrayList) C5248f.m3690b(list);
            this.f20088c.invoke(sSLParameters, arrayList.toArray(new String[arrayList.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError("failed to set SSL parameters", e);
        }
    }

    @Override // tencent.p580rt.C5248f
    @Nullable
    /* renamed from: j */
    public String mo3682j(SSLSocket sSLSocket) {
        try {
            String str = (String) this.f20089d.invoke(sSLSocket, new Object[0]);
            if (str != null) {
                if (!str.equals("")) {
                    return str;
                }
            }
            return null;
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to get ALPN selected protocol", e);
        } catch (InvocationTargetException e2) {
            if (e2.getCause() instanceof UnsupportedOperationException) {
                return null;
            }
            throw new AssertionError("failed to get ALPN selected protocol", e2);
        }
    }

    @Override // tencent.p580rt.C5248f
    /* renamed from: q */
    public X509TrustManager mo3675q(SSLSocketFactory sSLSocketFactory) {
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on JDK 9+");
    }
}
