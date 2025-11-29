package p448h.p449i0.p458k;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p448h.EnumC7271b0;

/* renamed from: h.i0.k.e */
/* loaded from: classes2.dex */
public final class C7455e extends C7462h {

    /* renamed from: d */
    public static final C7457b f27216d = new C7457b(null);

    /* renamed from: e */
    private final Method f27217e;

    /* renamed from: f */
    private final Method f27218f;

    /* renamed from: g */
    private final Method f27219g;

    /* renamed from: h */
    private final Class<?> f27220h;

    /* renamed from: i */
    private final Class<?> f27221i;

    /* renamed from: h.i0.k.e$a */
    /* loaded from: classes2.dex */
    private static final class C7456a implements InvocationHandler {

        /* renamed from: a */
        private boolean f27222a;

        /* renamed from: b */
        private String f27223b;

        /* renamed from: c */
        private final List<String> f27224c;

        public C7456a(List<String> list) {
            C7234l.m30617e(list, "protocols");
            this.f27224c = list;
        }

        /* renamed from: a */
        public final String mo25753a() {
            return this.f27223b;
        }

        /* renamed from: b */
        public final boolean mo25754b() {
            return this.f27222a;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            C7234l.m30617e(obj, IOptionConstant.proxy);
            C7234l.m30617e(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (!C7234l.m30613a(name, "supports") || !C7234l.m30613a(Boolean.TYPE, returnType)) {
                if (C7234l.m30613a(name, "unsupported") && C7234l.m30613a(Void.TYPE, returnType)) {
                    this.f27222a = true;
                    return null;
                }
                if (C7234l.m30613a(name, "protocols")) {
                    if (objArr.length == 0) {
                        return this.f27224c;
                    }
                }
                if ((!C7234l.m30613a(name, "selectProtocol") && !C7234l.m30613a(name, "select")) || !C7234l.m30613a(String.class, returnType) || objArr.length != 1 || !(objArr[0] instanceof List)) {
                    if ((!C7234l.m30613a(name, "protocolSelected") && !C7234l.m30613a(name, "selected")) || objArr.length != 1) {
                        return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
                    }
                    Object obj2 = objArr[0];
                    Objects.requireNonNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    this.f27223b = (String) obj2;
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
                        if (!this.f27224c.contains(str)) {
                            if (i == size) {
                                break;
                            }
                            i++;
                        } else {
                            this.f27223b = str;
                            return str;
                        }
                    }
                }
                String str2 = this.f27224c.get(0);
                this.f27223b = str2;
                return str2;
            }
            return Boolean.TRUE;
        }
    }

    /* renamed from: h.i0.k.e$b */
    /* loaded from: classes2.dex */
    public static final class C7457b {
        private C7457b() {
        }

        public /* synthetic */ C7457b(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final C7462h mo25756a() {
            String property = System.getProperty("java.specification.version", "unknown");
            try {
                C7234l.m30616d(property, "jvmVersion");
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
                C7234l.m30616d(method, "putMethod");
                C7234l.m30616d(method2, "getMethod");
                C7234l.m30616d(method3, "removeMethod");
                C7234l.m30616d(cls3, "clientProviderClass");
                C7234l.m30616d(cls4, "serverProviderClass");
                return new C7455e(method, method2, method3, cls3, cls4);
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                return null;
            }
        }
    }

    public C7455e(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        C7234l.m30617e(method, "putMethod");
        C7234l.m30617e(method2, "getMethod");
        C7234l.m30617e(method3, "removeMethod");
        C7234l.m30617e(cls, "clientProviderClass");
        C7234l.m30617e(cls2, "serverProviderClass");
        this.f27217e = method;
        this.f27218f = method2;
        this.f27219g = method3;
        this.f27220h = cls;
        this.f27221i = cls2;
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: b */
    public void mo25752b(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        try {
            this.f27219g.invoke(null, sSLSocket);
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to remove ALPN", e);
        } catch (InvocationTargetException e2) {
            throw new AssertionError("failed to remove ALPN", e2);
        }
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: e */
    public void mo25729e(SSLSocket sSLSocket, String str, List<? extends EnumC7271b0> list) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        C7234l.m30617e(list, "protocols");
        try {
            this.f27217e.invoke(null, sSLSocket, Proxy.newProxyInstance(C7462h.class.getClassLoader(), new Class[]{this.f27220h, this.f27221i}, new C7456a(C7462h.f27232c.mo25764b(list))));
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to set ALPN", e);
        } catch (InvocationTargetException e2) {
            throw new AssertionError("failed to set ALPN", e2);
        }
    }

    @Override // p448h.p449i0.p458k.C7462h
    /* renamed from: h */
    public String mo25730h(SSLSocket sSLSocket) {
        C7234l.m30617e(sSLSocket, "sslSocket");
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f27218f.invoke(null, sSLSocket));
            if (invocationHandler == null) {
                throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            }
            C7456a c7456a = (C7456a) invocationHandler;
            if (!c7456a.mo25754b() && c7456a.mo25753a() == null) {
                C7462h.m31707l(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                return null;
            } else if (!c7456a.mo25754b()) {
                return c7456a.mo25753a();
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
