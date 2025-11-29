package okhttp3.internal.p325f;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.Protocol;
import okhttp3.internal.C6448c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okhttp3.internal.f.d */
/* loaded from: classes2.dex */
public class JdkWithJettyBootPlatform extends Platform {

    /* renamed from: a */
    private final Method f33386a;

    /* renamed from: b */
    private final Method f33387b;

    /* renamed from: e */
    private final Method f33388e;

    /* renamed from: f */
    private final Class<?> f33389f;

    /* renamed from: g */
    private final Class<?> f33390g;

    JdkWithJettyBootPlatform(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f33386a = method;
        this.f33387b = method2;
        this.f33388e = method3;
        this.f33389f = cls;
        this.f33390g = cls2;
    }

    @Override // okhttp3.internal.p325f.Platform
    /* renamed from: a */
    public void mo1455a(SSLSocket sSLSocket, String str, List<Protocol> list) {
        try {
            this.f33386a.invoke(null, sSLSocket, Proxy.newProxyInstance(Platform.class.getClassLoader(), new Class[]{this.f33389f, this.f33390g}, new C6468a(m1457a(list))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw C6448c.m1632a("unable to set alpn", (Exception) e);
        }
    }

    @Override // okhttp3.internal.p325f.Platform
    /* renamed from: b */
    public void mo1449b(SSLSocket sSLSocket) {
        try {
            this.f33388e.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw C6448c.m1632a("unable to remove alpn", (Exception) e);
        }
    }

    @Override // okhttp3.internal.p325f.Platform
    @Nullable
    /* renamed from: a */
    public String mo1456a(SSLSocket sSLSocket) {
        try {
            C6468a aVar = (C6468a) Proxy.getInvocationHandler(this.f33387b.invoke(null, sSLSocket));
            if (!aVar.f33391a && aVar.f33392b == null) {
                Platform.m1446c().mo1462a(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", (Throwable) null);
                return null;
            } else if (aVar.f33391a) {
                return null;
            } else {
                return aVar.f33392b;
            }
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw C6448c.m1632a("unable to get selected protocol", (Exception) e);
        }
    }

    /* renamed from: a */
    public static Platform m1471a() {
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
    /* renamed from: okhttp3.internal.f.d$a */
    /* loaded from: classes2.dex */
    private static class C6468a implements InvocationHandler {

        /* renamed from: a */
        boolean f33391a;

        /* renamed from: b */
        String f33392b;

        /* renamed from: c */
        private final List<String> f33393c;

        C6468a(List<String> list) {
            this.f33393c = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = C6448c.f33228b;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return true;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f33391a = true;
                return null;
            } else if (name.equals("protocols") && objArr.length == 0) {
                return this.f33393c;
            } else {
                if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1 && (objArr[0] instanceof List)) {
                    List list = (List) objArr[0];
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        if (this.f33393c.contains(list.get(i))) {
                            String str = (String) list.get(i);
                            this.f33392b = str;
                            return str;
                        }
                    }
                    String str2 = this.f33393c.get(0);
                    this.f33392b = str2;
                    return str2;
                } else if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                    return method.invoke(this, objArr);
                } else {
                    this.f33392b = (String) objArr[0];
                    return null;
                }
            }
        }
    }
}
