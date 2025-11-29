package okhttp3.internal.p532g;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.Protocol;
import okhttp3.internal.C20026c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okhttp3.internal.g.d */
/* loaded from: classes3.dex */
public class C20072d extends C20075f {

    /* renamed from: a */
    private final Method f61853a;

    /* renamed from: b */
    private final Method f61854b;

    /* renamed from: e */
    private final Method f61855e;

    /* renamed from: f */
    private final Class<?> f61856f;

    /* renamed from: g */
    private final Class<?> f61857g;

    C20072d(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f61853a = method;
        this.f61854b = method2;
        this.f61855e = method3;
        this.f61856f = cls;
        this.f61857g = cls2;
    }

    @Override // okhttp3.internal.p532g.C20075f
    /* renamed from: a */
    public void mo8143a(SSLSocket sSLSocket, String str, List<Protocol> list) {
        try {
            this.f61853a.invoke(null, sSLSocket, Proxy.newProxyInstance(C20075f.class.getClassLoader(), new Class[]{this.f61856f, this.f61857g}, new C20073a(m8145a(list))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw C20026c.m8327a("unable to set alpn", (Exception) e);
        }
    }

    @Override // okhttp3.internal.p532g.C20075f
    /* renamed from: b */
    public void mo8137b(SSLSocket sSLSocket) {
        try {
            this.f61855e.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw C20026c.m8327a("unable to remove alpn", (Exception) e);
        }
    }

    @Override // okhttp3.internal.p532g.C20075f
    @Nullable
    /* renamed from: a */
    public String mo8144a(SSLSocket sSLSocket) {
        try {
            C20073a aVar = (C20073a) Proxy.getInvocationHandler(this.f61854b.invoke(null, sSLSocket));
            if (!aVar.f61858a && aVar.f61859b == null) {
                C20075f.m8134c().mo8150a(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", (Throwable) null);
                return null;
            } else if (aVar.f61858a) {
                return null;
            } else {
                return aVar.f61859b;
            }
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw C20026c.m8327a("unable to get selected protocol", (Exception) e);
        }
    }

    /* renamed from: a */
    public static C20075f m8159a() {
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN");
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider");
            return new C20072d(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), cls3, Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    /* renamed from: okhttp3.internal.g.d$a */
    /* loaded from: classes3.dex */
    private static class C20073a implements InvocationHandler {

        /* renamed from: a */
        boolean f61858a;

        /* renamed from: b */
        String f61859b;

        /* renamed from: c */
        private final List<String> f61860c;

        C20073a(List<String> list) {
            this.f61860c = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = C20026c.f61675b;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return true;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f61858a = true;
                return null;
            } else if (name.equals("protocols") && objArr.length == 0) {
                return this.f61860c;
            } else {
                if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1 && (objArr[0] instanceof List)) {
                    List list = (List) objArr[0];
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        if (this.f61860c.contains(list.get(i))) {
                            String str = (String) list.get(i);
                            this.f61859b = str;
                            return str;
                        }
                    }
                    String str2 = this.f61860c.get(0);
                    this.f61859b = str2;
                    return str2;
                } else if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                    return method.invoke(this, objArr);
                } else {
                    this.f61859b = (String) objArr[0];
                    return null;
                }
            }
        }
    }
}
