package p054c.p055a.p062g;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;
import p054c.Protocol;
import p054c.p055a.Util;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.a.g.c */
/* loaded from: classes.dex */
public class JdkWithJettyBootPlatform extends Platform {

    /* renamed from: a */
    private final Method f4772a;

    /* renamed from: b */
    private final Method f4773b;

    /* renamed from: c */
    private final Method f4774c;

    /* renamed from: d */
    private final Class<?> f4775d;

    /* renamed from: e */
    private final Class<?> f4776e;

    JdkWithJettyBootPlatform(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f4772a = method;
        this.f4773b = method2;
        this.f4774c = method3;
        this.f4775d = cls;
        this.f4776e = cls2;
    }

    @Override // p054c.p055a.p062g.Platform
    /* renamed from: a */
    public void mo21227a(SSLSocket sSLSocket, String str, List<Protocol> list) {
        try {
            this.f4772a.invoke(null, sSLSocket, Proxy.newProxyInstance(Platform.class.getClassLoader(), new Class[]{this.f4775d, this.f4776e}, new C0869a(m21229a(list))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError(e);
        }
    }

    @Override // p054c.p055a.p062g.Platform
    /* renamed from: b */
    public void mo21222b(SSLSocket sSLSocket) {
        try {
            this.f4774c.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            throw new AssertionError();
        }
    }

    @Override // p054c.p055a.p062g.Platform
    /* renamed from: a */
    public String mo21228a(SSLSocket sSLSocket) {
        try {
            C0869a aVar = (C0869a) Proxy.getInvocationHandler(this.f4773b.invoke(null, sSLSocket));
            if (!aVar.f4777a && aVar.f4778b == null) {
                Platform.m21225b().mo21233a(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", (Throwable) null);
                return null;
            } else if (aVar.f4777a) {
                return null;
            } else {
                return aVar.f4778b;
            }
        } catch (IllegalAccessException | InvocationTargetException unused) {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    public static Platform m21242a() {
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN");
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider");
            return new JdkWithJettyBootPlatform(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), cls3, Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    /* compiled from: JdkWithJettyBootPlatform.java */
    /* renamed from: c.a.g.c$a */
    /* loaded from: classes.dex */
    private static class C0869a implements InvocationHandler {

        /* renamed from: a */
        boolean f4777a;

        /* renamed from: b */
        String f4778b;

        /* renamed from: c */
        private final List<String> f4779c;

        C0869a(List<String> list) {
            this.f4779c = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = Util.f4517b;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return true;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f4777a = true;
                return null;
            } else if (name.equals("protocols") && objArr.length == 0) {
                return this.f4779c;
            } else {
                if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1 && (objArr[0] instanceof List)) {
                    List list = (List) objArr[0];
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        if (this.f4779c.contains(list.get(i))) {
                            String str = (String) list.get(i);
                            this.f4778b = str;
                            return str;
                        }
                    }
                    String str2 = this.f4779c.get(0);
                    this.f4778b = str2;
                    return str2;
                } else if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                    return method.invoke(this, objArr);
                } else {
                    this.f4778b = (String) objArr[0];
                    return null;
                }
            }
        }
    }
}
