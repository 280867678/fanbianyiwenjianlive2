package p054c.p055a.p062g;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import p054c.Protocol;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.a.g.b */
/* loaded from: classes.dex */
public final class Jdk9Platform extends Platform {

    /* renamed from: a */
    final Method f4770a;

    /* renamed from: b */
    final Method f4771b;

    Jdk9Platform(Method method, Method method2) {
        this.f4770a = method;
        this.f4771b = method2;
    }

    @Override // p054c.p055a.p062g.Platform
    /* renamed from: a */
    public void mo21227a(SSLSocket sSLSocket, String str, List<Protocol> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            List<String> a = m21229a(list);
            this.f4770a.invoke(sSLParameters, a.toArray(new String[a.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            throw new AssertionError();
        }
    }

    @Override // p054c.p055a.p062g.Platform
    /* renamed from: a */
    public String mo21228a(SSLSocket sSLSocket) {
        try {
            String str = (String) this.f4771b.invoke(sSLSocket, new Object[0]);
            if (str == null) {
                return null;
            }
            if (str.equals("")) {
                return null;
            }
            return str;
        } catch (IllegalAccessException | InvocationTargetException unused) {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    public static Jdk9Platform m21243a() {
        try {
            return new Jdk9Platform(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
