package okhttp3.internal.platform;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;
import okhttp3.Protocol;
import okhttp3.internal.Util;

/* loaded from: classes3.dex */
public class Jdk8WithJettyBootPlatform extends Platform {

    /* renamed from: c */
    public final Method f42079c;

    /* renamed from: d */
    public final Method f42080d;

    /* renamed from: e */
    public final Method f42081e;

    /* renamed from: f */
    public final Class<?> f42082f;

    /* renamed from: g */
    public final Class<?> f42083g;

    /* loaded from: classes3.dex */
    private static class AlpnProvider implements InvocationHandler {

        /* renamed from: a */
        public final List<String> f42084a;

        /* renamed from: b */
        public boolean f42085b;

        /* renamed from: c */
        public String f42086c;

        public AlpnProvider(List<String> list) {
            this.f42084a = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = Util.f41693b;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return true;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f42085b = true;
                return null;
            } else if (name.equals("protocols") && objArr.length == 0) {
                return this.f42084a;
            } else {
                if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1 && (objArr[0] instanceof List)) {
                    List list = (List) objArr[0];
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        String str = (String) list.get(i);
                        if (this.f42084a.contains(str)) {
                            this.f42086c = str;
                            return str;
                        }
                    }
                    String str2 = this.f42084a.get(0);
                    this.f42086c = str2;
                    return str2;
                } else if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                    return method.invoke(this, objArr);
                } else {
                    this.f42086c = (String) objArr[0];
                    return null;
                }
            }
        }
    }

    public Jdk8WithJettyBootPlatform(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f42079c = method;
        this.f42080d = method2;
        this.f42081e = method3;
        this.f42082f = cls;
        this.f42083g = cls2;
    }

    /* renamed from: i */
    public static Platform m2635i() {
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
            return new Jdk8WithJettyBootPlatform(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), cls3, Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: a */
    public void mo2625a(SSLSocket sSLSocket, String str, List<Protocol> list) {
        try {
            this.f42079c.invoke(null, sSLSocket, Proxy.newProxyInstance(Platform.class.getClassLoader(), new Class[]{this.f42082f, this.f42083g}, new AlpnProvider(Platform.m2627a(list))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError("failed to set ALPN", e);
        }
    }

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: b */
    public String mo2619b(SSLSocket sSLSocket) {
        try {
            AlpnProvider alpnProvider = (AlpnProvider) Proxy.getInvocationHandler(this.f42080d.invoke(null, sSLSocket));
            if (!alpnProvider.f42085b && alpnProvider.f42086c == null) {
                Platform.m2614d().mo2632a(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", (Throwable) null);
                return null;
            } else if (alpnProvider.f42085b) {
                return null;
            } else {
                return alpnProvider.f42086c;
            }
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError("failed to get ALPN selected protocol", e);
        }
    }

    @Override // okhttp3.internal.platform.Platform
    /* renamed from: a */
    public void mo2626a(SSLSocket sSLSocket) {
        try {
            this.f42081e.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError("failed to remove ALPN", e);
        }
    }
}
