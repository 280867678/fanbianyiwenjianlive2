package g.k0.m;

import g.a0;
import g.k0.c;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: JdkWithJettyBootPlatform.java */
/* loaded from: classes.dex */
public class d extends f {

    /* renamed from: c  reason: collision with root package name */
    private final Method f12252c;

    /* renamed from: d  reason: collision with root package name */
    private final Method f12253d;

    /* renamed from: e  reason: collision with root package name */
    private final Method f12254e;

    /* renamed from: f  reason: collision with root package name */
    private final Class<?> f12255f;

    /* renamed from: g  reason: collision with root package name */
    private final Class<?> f12256g;

    /* compiled from: JdkWithJettyBootPlatform.java */
    /* loaded from: classes.dex */
    private static class a implements InvocationHandler {

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f12257a;

        /* renamed from: b  reason: collision with root package name */
        boolean f12258b;

        /* renamed from: c  reason: collision with root package name */
        String f12259c;

        a(List<String> list) {
            this.f12257a = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = c.EMPTY_STRING_ARRAY;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return true;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f12258b = true;
                return null;
            } else if (name.equals("protocols") && objArr.length == 0) {
                return this.f12257a;
            } else {
                if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1 && (objArr[0] instanceof List)) {
                    List list = (List) objArr[0];
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (this.f12257a.contains(list.get(i2))) {
                            String str = (String) list.get(i2);
                            this.f12259c = str;
                            return str;
                        }
                    }
                    String str2 = this.f12257a.get(0);
                    this.f12259c = str2;
                    return str2;
                } else if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                    return method.invoke(this, objArr);
                } else {
                    this.f12259c = (String) objArr[0];
                    return null;
                }
            }
        }
    }

    d(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f12252c = method;
        this.f12253d = method2;
        this.f12254e = method3;
        this.f12255f = cls;
        this.f12256g = cls2;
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

    @Override // g.k0.m.f
    public void a(SSLSocket sSLSocket, String str, List<a0> list) {
        try {
            this.f12252c.invoke(null, sSLSocket, Proxy.newProxyInstance(f.class.getClassLoader(), new Class[]{this.f12255f, this.f12256g}, new a(f.a(list))));
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw c.a("unable to set alpn", (Exception) e2);
        }
    }

    @Override // g.k0.m.f
    @Nullable
    public String b(SSLSocket sSLSocket) {
        try {
            a aVar = (a) Proxy.getInvocationHandler(this.f12253d.invoke(null, sSLSocket));
            if (!aVar.f12258b && aVar.f12259c == null) {
                f.d().a(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", (Throwable) null);
                return null;
            } else if (aVar.f12258b) {
                return null;
            } else {
                return aVar.f12259c;
            }
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw c.a("unable to get selected protocol", (Exception) e2);
        }
    }

    @Override // g.k0.m.f
    public void a(SSLSocket sSLSocket) {
        try {
            this.f12254e.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw c.a("unable to remove alpn", (Exception) e2);
        }
    }
}
