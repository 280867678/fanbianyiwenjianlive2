package e.j0.k;

import d.j.b.d;
import e.b0;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class e extends h {

    /* renamed from: d  reason: collision with root package name */
    public final Method f3331d;

    /* renamed from: e  reason: collision with root package name */
    public final Method f3332e;

    /* renamed from: f  reason: collision with root package name */
    public final Method f3333f;

    /* renamed from: g  reason: collision with root package name */
    public final Class<?> f3334g;
    public final Class<?> h;

    /* loaded from: classes.dex */
    public static final class a implements InvocationHandler {

        /* renamed from: a  reason: collision with root package name */
        public boolean f3335a;

        /* renamed from: b  reason: collision with root package name */
        public String f3336b;

        /* renamed from: c  reason: collision with root package name */
        public final List<String> f3337c;

        public a(List<String> list) {
            d.d(list, "protocols");
            this.f3337c = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            d.d(obj, "proxy");
            d.d(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (d.a(name, "supports") && d.a(Boolean.TYPE, returnType)) {
                return Boolean.TRUE;
            }
            if (!d.a(name, "unsupported") || !d.a(Void.TYPE, returnType)) {
                if (d.a(name, "protocols")) {
                    if (objArr.length == 0) {
                        return this.f3337c;
                    }
                }
                if ((d.a(name, "selectProtocol") || d.a(name, "select")) && d.a(String.class, returnType) && objArr.length == 1 && (objArr[0] instanceof List)) {
                    Object obj2 = objArr[0];
                    if (obj2 != null) {
                        List list = (List) obj2;
                        int size = list.size();
                        if (size >= 0) {
                            int i = 0;
                            while (true) {
                                Object obj3 = list.get(i);
                                if (obj3 != null) {
                                    String str = (String) obj3;
                                    if (!this.f3337c.contains(str)) {
                                        if (i == size) {
                                            break;
                                        }
                                        i++;
                                    } else {
                                        this.f3336b = str;
                                        return str;
                                    }
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                }
                            }
                        }
                        String str2 = this.f3337c.get(0);
                        this.f3336b = str2;
                        return str2;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<*>");
                } else if ((!d.a(name, "protocolSelected") && !d.a(name, "selected")) || objArr.length != 1) {
                    return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
                } else {
                    Object obj4 = objArr[0];
                    if (obj4 != null) {
                        this.f3336b = (String) obj4;
                        return null;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else {
                this.f3335a = true;
                return null;
            }
        }
    }

    public e(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        d.d(method, "putMethod");
        d.d(method2, "getMethod");
        d.d(method3, "removeMethod");
        d.d(cls, "clientProviderClass");
        d.d(cls2, "serverProviderClass");
        this.f3331d = method;
        this.f3332e = method2;
        this.f3333f = method3;
        this.f3334g = cls;
        this.h = cls2;
    }

    @Override // e.j0.k.h
    public void a(SSLSocket sSLSocket) {
        d.d(sSLSocket, "sslSocket");
        try {
            this.f3333f.invoke(null, sSLSocket);
        } catch (IllegalAccessException e2) {
            AssertionError assertionError = new AssertionError("failed to remove ALPN");
            assertionError.initCause(e2);
            throw assertionError;
        } catch (InvocationTargetException e3) {
            AssertionError assertionError2 = new AssertionError("failed to remove ALPN");
            assertionError2.initCause(e3);
            throw assertionError2;
        }
    }

    @Override // e.j0.k.h
    public void d(SSLSocket sSLSocket, String str, List<? extends b0> list) {
        d.d(sSLSocket, "sslSocket");
        d.d(list, "protocols");
        d.d(list, "protocols");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((b0) next) == b0.HTTP_1_0) {
                z = false;
            }
            if (z) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(b.b.a.a.a.l(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((b0) it2.next()).f2973b);
        }
        try {
            this.f3331d.invoke(null, sSLSocket, Proxy.newProxyInstance(h.class.getClassLoader(), new Class[]{this.f3334g, this.h}, new a(arrayList2)));
        } catch (IllegalAccessException e2) {
            AssertionError assertionError = new AssertionError("failed to set ALPN");
            assertionError.initCause(e2);
            throw assertionError;
        } catch (InvocationTargetException e3) {
            AssertionError assertionError2 = new AssertionError("failed to set ALPN");
            assertionError2.initCause(e3);
            throw assertionError2;
        }
    }

    @Override // e.j0.k.h
    public String f(SSLSocket sSLSocket) {
        d.d(sSLSocket, "sslSocket");
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f3332e.invoke(null, sSLSocket));
            if (invocationHandler != null) {
                a aVar = (a) invocationHandler;
                boolean z = aVar.f3335a;
                if (!z && aVar.f3336b == null) {
                    h.j(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                    return null;
                } else if (z) {
                    return null;
                } else {
                    return aVar.f3336b;
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            }
        } catch (IllegalAccessException e2) {
            AssertionError assertionError = new AssertionError("failed to get ALPN selected protocol");
            assertionError.initCause(e2);
            throw assertionError;
        } catch (InvocationTargetException e3) {
            AssertionError assertionError2 = new AssertionError("failed to get ALPN selected protocol");
            assertionError2.initCause(e3);
            throw assertionError2;
        }
    }
}
