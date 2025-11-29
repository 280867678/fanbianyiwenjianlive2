package p446h.p447i0.p456k;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p446h.EnumC7298b0;

/* renamed from: h.i0.k.e */
/* loaded from: classes2.dex */
public final class C7482e extends C7489h {

    /* renamed from: d */
    public static final C7484b f30065d = new C7484b(null);

    /* renamed from: e */
    private final Method f30066e;

    /* renamed from: f */
    private final Method f30067f;

    /* renamed from: g */
    private final Method f30068g;

    /* renamed from: h */
    private final Class<?> f30069h;

    /* renamed from: i */
    private final Class<?> f30070i;

    /* renamed from: h.i0.k.e$a */
    /* loaded from: classes2.dex */
    private static final class C7483a implements InvocationHandler {

        /* renamed from: a */
        private boolean f30071a;

        /* renamed from: b */
        private String f30072b;

        /* renamed from: c */
        private final List<String> f30073c;

        public C7483a(List<String> list) {
            C7261l.m1863e(list, "protocols");
            this.f30073c = list;
        }

        /* renamed from: a */
        public final String m939a() {
            return this.f30072b;
        }

        /* renamed from: b */
        public final boolean m938b() {
            return this.f30071a;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            C7261l.m1863e(obj, IOptionConstant.proxy);
            C7261l.m1863e(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (!C7261l.m1867a(name, "supports") || !C7261l.m1867a(Boolean.TYPE, returnType)) {
                if (C7261l.m1867a(name, "unsupported") && C7261l.m1867a(Void.TYPE, returnType)) {
                    this.f30071a = true;
                    return null;
                }
                if (C7261l.m1867a(name, "protocols")) {
                    if (objArr.length == 0) {
                        return this.f30073c;
                    }
                }
                if ((!C7261l.m1867a(name, "selectProtocol") && !C7261l.m1867a(name, "select")) || !C7261l.m1867a(String.class, returnType) || objArr.length != 1 || !(objArr[0] instanceof List)) {
                    if ((!C7261l.m1867a(name, "protocolSelected") && !C7261l.m1867a(name, "selected")) || objArr.length != 1) {
                        return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
                    }
                    Object obj2 = objArr[0];
                    Objects.requireNonNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    this.f30072b = (String) obj2;
                    return null;
                }
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3, "null cannot be cast to non-null type kotlin.collections.List<*>");
                List list = (List) obj3;
                int size = list.size();
                if (size >= 0) {
                    int i = 0;
                    while (true) {
                        Object obj4 = list.get(i);
                        Objects.requireNonNull(obj4, "null cannot be cast to non-null type kotlin.String");
                        String str = (String) obj4;
                        if (!this.f30073c.contains(str)) {
                            if (i == size) {
                                break;
                            }
                            i++;
                        } else {
                            this.f30072b = str;
                            return str;
                        }
                    }
                }
                String str2 = this.f30073c.get(0);
                this.f30072b = str2;
                return str2;
            }
            return Boolean.TRUE;
        }
    }

    /* renamed from: h.i0.k.e$b */
    /* loaded from: classes2.dex */
    public static final class C7484b {
        private C7484b() {
        }

        public /* synthetic */ C7484b(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final C7489h m937a() {
            String property = System.getProperty("java.specification.version", "unknown");
            try {
                C7261l.m1864d(property, "jvmVersion");
                if (Integer.parseInt(property) >= 9) {
                    return null;
                }
            } catch (NumberFormatException unused) {
            }
            try {
                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                Method method = cls.getMethod("put", SSLSocket.class, cls2);
                Method method2 = cls.getMethod("get", SSLSocket.class);
                Method method3 = cls.getMethod("remove", SSLSocket.class);
                C7261l.m1864d(method, "putMethod");
                C7261l.m1864d(method2, "getMethod");
                C7261l.m1864d(method3, "removeMethod");
                C7261l.m1864d(cls3, "clientProviderClass");
                C7261l.m1864d(cls4, "serverProviderClass");
                return new C7482e(method, method2, method3, cls3, cls4);
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                return null;
            }
        }
    }

    public C7482e(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        C7261l.m1863e(method, "putMethod");
        C7261l.m1863e(method2, "getMethod");
        C7261l.m1863e(method3, "removeMethod");
        C7261l.m1863e(cls, "clientProviderClass");
        C7261l.m1863e(cls2, "serverProviderClass");
        this.f30066e = method;
        this.f30067f = method2;
        this.f30068g = method3;
        this.f30069h = cls;
        this.f30070i = cls2;
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: b */
    public void mo929b(SSLSocket sSLSocket) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        try {
            this.f30068g.invoke(null, sSLSocket);
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to remove ALPN", e);
        } catch (InvocationTargetException e2) {
            throw new AssertionError("failed to remove ALPN", e2);
        }
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: e */
    public void mo926e(SSLSocket sSLSocket, String str, List<? extends EnumC7298b0> list) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        C7261l.m1863e(list, "protocols");
        try {
            this.f30066e.invoke(null, sSLSocket, Proxy.newProxyInstance(C7489h.class.getClassLoader(), new Class[]{this.f30069h, this.f30070i}, new C7483a(C7489h.f30081c.m913b(list))));
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to set ALPN", e);
        } catch (InvocationTargetException e2) {
            throw new AssertionError("failed to set ALPN", e2);
        }
    }

    @Override // p446h.p447i0.p456k.C7489h
    /* renamed from: h */
    public String mo923h(SSLSocket sSLSocket) {
        C7261l.m1863e(sSLSocket, "sslSocket");
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f30067f.invoke(null, sSLSocket));
            if (invocationHandler == null) {
                throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            }
            C7483a c7483a = (C7483a) invocationHandler;
            if (!c7483a.m938b() && c7483a.m939a() == null) {
                C7489h.m919l(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                return null;
            } else if (!c7483a.m938b()) {
                return c7483a.m939a();
            } else {
                return null;
            }
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to get ALPN selected protocol", e);
        } catch (InvocationTargetException e2) {
            throw new AssertionError("failed to get ALPN selected protocol", e2);
        }
    }
}
