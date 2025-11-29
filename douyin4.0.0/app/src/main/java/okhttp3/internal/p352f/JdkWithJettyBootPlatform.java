package okhttp3.internal.p352f;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.Protocol;
import okhttp3.internal.C7516c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okhttp3.internal.f.d */
/* loaded from: classes2.dex */
public class JdkWithJettyBootPlatform extends Platform {

    /* renamed from: a */
    private final Method f36904a;

    /* renamed from: b */
    private final Method f36905b;

    /* renamed from: e */
    private final Method f36906e;

    /* renamed from: f */
    private final Class<?> f36907f;

    /* renamed from: g */
    private final Class<?> f36908g;

    JdkWithJettyBootPlatform(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f36904a = method;
        this.f36905b = method2;
        this.f36906e = method3;
        this.f36907f = cls;
        this.f36908g = cls2;
    }

    @Override // okhttp3.internal.p352f.Platform
    /* renamed from: a */
    public void mo1455a(SSLSocket sSLSocket, String str, List<Protocol> list) {
        try {
            this.f36904a.invoke(null, sSLSocket, Proxy.newProxyInstance(Platform.class.getClassLoader(), new Class[]{this.f36907f, this.f36908g}, new C7536a(m1457a(list))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw C7516c.m1632a("unable to set alpn", (Exception) e);
        }
    }

    @Override // okhttp3.internal.p352f.Platform
    /* renamed from: b */
    public void mo1449b(SSLSocket sSLSocket) {
        try {
            this.f36906e.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw C7516c.m1632a("unable to remove alpn", (Exception) e);
        }
    }

    @Override // okhttp3.internal.p352f.Platform
    @Nullable
    /* renamed from: a */
    public String mo1456a(SSLSocket sSLSocket) {
        try {
            C7536a aVar = (C7536a) Proxy.getInvocationHandler(this.f36905b.invoke(null, sSLSocket));
            if (!aVar.f36909a && aVar.f36910b == null) {
                Platform.m1446c().mo1462a(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", (Throwable) null);
                return null;
            } else if (aVar.f36909a) {
                return null;
            } else {
                return aVar.f36910b;
            }
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw C7516c.m1632a("unable to get selected protocol", (Exception) e);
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
    private static class C7536a implements InvocationHandler {

        /* renamed from: a */
        boolean f36909a;

        /* renamed from: b */
        String f36910b;

        /* renamed from: c */
        private final List<String> f36911c;

        C7536a(List<String> list) {
            this.f36911c = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = C7516c.f36746b;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return true;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f36909a = true;
                return null;
            } else if (name.equals("protocols") && objArr.length == 0) {
                return this.f36911c;
            } else {
                if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1 && (objArr[0] instanceof List)) {
                    List list = (List) objArr[0];
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        if (this.f36911c.contains(list.get(i))) {
                            String str = (String) list.get(i);
                            this.f36910b = str;
                            return str;
                        }
                    }
                    String str2 = this.f36911c.get(0);
                    this.f36910b = str2;
                    return str2;
                } else if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                    return method.invoke(this, objArr);
                } else {
                    this.f36910b = (String) objArr[0];
                    return null;
                }
            }
        }
    }
}
