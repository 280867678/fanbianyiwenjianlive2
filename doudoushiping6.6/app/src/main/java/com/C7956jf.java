package com;

import arm.gk;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* compiled from: ۖۢۢۖۖۢۢۖۖۖۢۢۢۖۖۢۖۖۢۖۢۢۖۢۢۖۖۢۖۢ */
/* renamed from: com.jf */
/* loaded from: classes6.dex */
public class C7956jf extends C7631hx {

    /* renamed from: c */
    public final Method f26001c;

    /* renamed from: d */
    public final Method f26002d;

    /* renamed from: e */
    public final Method f26003e;

    /* renamed from: f */
    public final Class<?> f26004f;

    /* renamed from: g */
    public final Class<?> f26005g;

    public C7956jf(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f26001c = method;
        this.f26002d = method2;
        this.f26003e = method3;
        this.f26004f = cls;
        this.f26005g = cls2;
    }

    /* renamed from: a */
    public static C7631hx m43711a() {
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN");
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
            return new C7956jf(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // com.C7631hx
    /* renamed from: a */
    public void mo43710a(SSLSocket sSLSocket) {
        try {
            this.f26003e.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            throw new AssertionError();
        }
    }

    @Override // com.C7631hx
    /* renamed from: a */
    public void mo43709a(SSLSocket sSLSocket, String str, List<gk> list) {
        try {
            this.f26001c.invoke(null, sSLSocket, Proxy.newProxyInstance(C7631hx.class.getClassLoader(), new Class[]{this.f26004f, this.f26005g}, new C7955je(C7631hx.m44270a(list))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.C7631hx
    /* renamed from: b */
    public String mo43708b(SSLSocket sSLSocket) {
        try {
            C7955je jeVar = (C7955je) Proxy.getInvocationHandler(this.f26002d.invoke(null, sSLSocket));
            if (!jeVar.f25999b && jeVar.f26000c == null) {
                C7631hx.f25459a.mo44268a(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", (Throwable) null);
                return null;
            } else if (jeVar.f25999b) {
                return null;
            } else {
                return jeVar.f26000c;
            }
        } catch (IllegalAccessException | InvocationTargetException unused) {
            throw new AssertionError();
        }
    }
}
