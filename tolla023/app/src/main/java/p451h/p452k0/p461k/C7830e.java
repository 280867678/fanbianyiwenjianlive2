package p451h.p452k0.p461k;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p451h.EnumC7641b0;

/* renamed from: h.k0.k.e */
/* loaded from: classes2.dex */
public final class C7830e extends C7837h {

    /* renamed from: d */
    public static final C7832b f30828d = new C7832b(null);

    /* renamed from: e */
    private final Method f30829e;

    /* renamed from: f */
    private final Method f30830f;

    /* renamed from: g */
    private final Method f30831g;

    /* renamed from: h */
    private final Class<?> f30832h;

    /* renamed from: i */
    private final Class<?> f30833i;

    /* renamed from: h.k0.k.e$a */
    /* loaded from: classes2.dex */
    private static final class C7831a implements InvocationHandler {

        /* renamed from: a */
        private boolean f30834a;

        /* renamed from: b */
        private String f30835b;

        /* renamed from: c */
        private final List<String> f30836c;

        public C7831a(List<String> list) {
            C7603l.m1980e(list, "protocols");
            this.f30836c = list;
        }

        /* renamed from: a */
        public final String m1039a() {
            return this.f30835b;
        }

        /* renamed from: b */
        public final boolean m1038b() {
            return this.f30834a;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            C7603l.m1980e(obj, IOptionConstant.proxy);
            C7603l.m1980e(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (!C7603l.m1984a(name, "supports") || !C7603l.m1984a(Boolean.TYPE, returnType)) {
                if (C7603l.m1984a(name, "unsupported") && C7603l.m1984a(Void.TYPE, returnType)) {
                    this.f30834a = true;
                    return null;
                }
                if (C7603l.m1984a(name, "protocols")) {
                    if (objArr.length == 0) {
                        return this.f30836c;
                    }
                }
                if ((!C7603l.m1984a(name, "selectProtocol") && !C7603l.m1984a(name, "select")) || !C7603l.m1984a(String.class, returnType) || objArr.length != 1 || !(objArr[0] instanceof List)) {
                    if ((!C7603l.m1984a(name, "protocolSelected") && !C7603l.m1984a(name, "selected")) || objArr.length != 1) {
                        return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
                    }
                    Object obj2 = objArr[0];
                    Objects.requireNonNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    this.f30835b = (String) obj2;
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
                        if (!this.f30836c.contains(str)) {
                            if (i == size) {
                                break;
                            }
                            i++;
                        } else {
                            this.f30835b = str;
                            return str;
                        }
                    }
                }
                String str2 = this.f30836c.get(0);
                this.f30835b = str2;
                return str2;
            }
            return Boolean.TRUE;
        }
    }

    /* renamed from: h.k0.k.e$b */
    /* loaded from: classes2.dex */
    public static final class C7832b {
        private C7832b() {
        }

        public /* synthetic */ C7832b(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final C7837h m1037a() {
            String property = System.getProperty("java.specification.version", "unknown");
            try {
                C7603l.m1981d(property, "jvmVersion");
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
                C7603l.m1981d(method, "putMethod");
                C7603l.m1981d(method2, "getMethod");
                C7603l.m1981d(method3, "removeMethod");
                C7603l.m1981d(cls3, "clientProviderClass");
                C7603l.m1981d(cls4, "serverProviderClass");
                return new C7830e(method, method2, method3, cls3, cls4);
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                return null;
            }
        }
    }

    public C7830e(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        C7603l.m1980e(method, "putMethod");
        C7603l.m1980e(method2, "getMethod");
        C7603l.m1980e(method3, "removeMethod");
        C7603l.m1980e(cls, "clientProviderClass");
        C7603l.m1980e(cls2, "serverProviderClass");
        this.f30829e = method;
        this.f30830f = method2;
        this.f30831g = method3;
        this.f30832h = cls;
        this.f30833i = cls2;
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: b */
    public void mo1029b(SSLSocket sSLSocket) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        try {
            this.f30831g.invoke(null, sSLSocket);
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to remove ALPN", e);
        } catch (InvocationTargetException e2) {
            throw new AssertionError("failed to remove ALPN", e2);
        }
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: e */
    public void mo1026e(SSLSocket sSLSocket, String str, List<? extends EnumC7641b0> list) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        C7603l.m1980e(list, "protocols");
        try {
            this.f30829e.invoke(null, sSLSocket, Proxy.newProxyInstance(C7837h.class.getClassLoader(), new Class[]{this.f30832h, this.f30833i}, new C7831a(C7837h.f30844c.m1013b(list))));
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to set ALPN", e);
        } catch (InvocationTargetException e2) {
            throw new AssertionError("failed to set ALPN", e2);
        }
    }

    @Override // p451h.p452k0.p461k.C7837h
    /* renamed from: h */
    public String mo1023h(SSLSocket sSLSocket) {
        C7603l.m1980e(sSLSocket, "sslSocket");
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f30830f.invoke(null, sSLSocket));
            if (invocationHandler == null) {
                throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            }
            C7831a c7831a = (C7831a) invocationHandler;
            if (!c7831a.m1038b() && c7831a.m1039a() == null) {
                C7837h.m1019l(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                return null;
            } else if (!c7831a.m1038b()) {
                return c7831a.m1039a();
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
