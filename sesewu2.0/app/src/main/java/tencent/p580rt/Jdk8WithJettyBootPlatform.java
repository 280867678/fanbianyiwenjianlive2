package tencent.p580rt;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import tencent.p332jt.Protocol;
import tencent.p363kt.C3002e;

/* renamed from: tencent.rt.d */
/* loaded from: classes.dex */
public class Jdk8WithJettyBootPlatform extends C5248f {

    /* renamed from: c */
    public final Method f20080c;

    /* renamed from: d */
    public final Method f20081d;

    /* renamed from: e */
    public final Method f20082e;

    /* renamed from: f */
    public final Class<?> f20083f;

    /* renamed from: g */
    public final Class<?> f20084g;

    /* compiled from: Jdk8WithJettyBootPlatform.java */
    /* renamed from: tencent.rt.d$a */
    /* loaded from: classes.dex */
    public static class C5247a implements InvocationHandler {

        /* renamed from: a */
        public final List<String> f20085a;

        /* renamed from: b */
        public boolean f20086b;

        /* renamed from: c */
        public String f20087c;

        public C5247a(List<String> list) {
            this.f20085a = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = C3002e.f12976b;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f20086b = true;
                return null;
            } else if (name.equals("protocols") && objArr.length == 0) {
                return this.f20085a;
            } else {
                if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1 && (objArr[0] instanceof List)) {
                    List list = (List) objArr[0];
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        String str = (String) list.get(i);
                        if (this.f20085a.contains(str)) {
                            this.f20087c = str;
                            return str;
                        }
                    }
                    String str2 = this.f20085a.get(0);
                    this.f20087c = str2;
                    return str2;
                } else if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                    return method.invoke(this, objArr);
                } else {
                    this.f20087c = (String) objArr[0];
                    return null;
                }
            }
        }
    }

    public Jdk8WithJettyBootPlatform(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f20080c = method;
        this.f20081d = method2;
        this.f20082e = method3;
        this.f20083f = cls;
        this.f20084g = cls2;
    }

    @Override // tencent.p580rt.C5248f
    /* renamed from: a */
    public void mo3691a(SSLSocket sSLSocket) {
        try {
            this.f20082e.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError("failed to remove ALPN", e);
        }
    }

    @Override // tencent.p580rt.C5248f
    /* renamed from: g */
    public void mo3685g(SSLSocket sSLSocket, String str, List<Protocol> list) {
        try {
            this.f20080c.invoke(null, sSLSocket, Proxy.newProxyInstance(C5248f.class.getClassLoader(), new Class[]{this.f20083f, this.f20084g}, new C5247a(C5248f.m3690b(list))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError("failed to set ALPN", e);
        }
    }

    @Override // tencent.p580rt.C5248f
    @Nullable
    /* renamed from: j */
    public String mo3682j(SSLSocket sSLSocket) {
        try {
            C5247a aVar = (C5247a) Proxy.getInvocationHandler(this.f20081d.invoke(null, sSLSocket));
            boolean z = aVar.f20086b;
            if (!z && aVar.f20087c == null) {
                C5248f.f20090a.mo3678n(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            } else if (z) {
                return null;
            } else {
                return aVar.f20087c;
            }
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError("failed to get ALPN selected protocol", e);
        }
    }
}
