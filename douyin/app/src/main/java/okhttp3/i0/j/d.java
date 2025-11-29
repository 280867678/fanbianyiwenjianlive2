package okhttp3.i0.j;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.Protocol;
import okhttp3.i0.c;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JdkWithJettyBootPlatform.java */
/* loaded from: classes2.dex */
public class d extends f {
    private final Method e;
    private final Method f;
    private final Method g;
    private final Class<?> h;
    private final Class<?> i;

    /* compiled from: JdkWithJettyBootPlatform.java */
    /* loaded from: classes2.dex */
    private static class a implements InvocationHandler {
        private final List<String> o0;
        boolean p0;
        String q0;

        a(List<String> list) {
            this.o0 = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = c.f10349b;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return true;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.p0 = true;
                return null;
            } else if (name.equals("protocols") && objArr.length == 0) {
                return this.o0;
            } else {
                if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1 && (objArr[0] instanceof List)) {
                    List list = (List) objArr[0];
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        if (this.o0.contains(list.get(i))) {
                            String str = (String) list.get(i);
                            this.q0 = str;
                            return str;
                        }
                    }
                    String str2 = this.o0.get(0);
                    this.q0 = str2;
                    return str2;
                } else if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                    return method.invoke(this, objArr);
                } else {
                    this.q0 = (String) objArr[0];
                    return null;
                }
            }
        }
    }

    d(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.e = method;
        this.f = method2;
        this.g = method3;
        this.h = cls;
        this.i = cls2;
    }

    public static f c() {
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN");
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider");
            return new d(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), cls3, Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // okhttp3.i0.j.f
    public void a(SSLSocket sSLSocket, String str, List<Protocol> list) {
        try {
            this.e.invoke(null, sSLSocket, Proxy.newProxyInstance(f.class.getClassLoader(), new Class[]{this.h, this.i}, new a(f.a(list))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw c.a("unable to set alpn", (Exception) e);
        }
    }

    @Override // okhttp3.i0.j.f
    @Nullable
    public String b(SSLSocket sSLSocket) {
        try {
            a aVar = (a) Proxy.getInvocationHandler(this.f.invoke(null, sSLSocket));
            if (!aVar.p0 && aVar.q0 == null) {
                f.d().a(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", (Throwable) null);
                return null;
            } else if (aVar.p0) {
                return null;
            } else {
                return aVar.q0;
            }
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw c.a("unable to get selected protocol", (Exception) e);
        }
    }

    @Override // okhttp3.i0.j.f
    public void a(SSLSocket sSLSocket) {
        try {
            this.g.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw c.a("unable to remove alpn", (Exception) e);
        }
    }
}
