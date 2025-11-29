package com.google.android.exoplayer2.util;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* loaded from: classes6.dex */
public class g80 extends i80 {
    public final Method OooO0OO;
    public final Method OooO0Oo;
    public final Class<?> OooO0o;
    public final Method OooO0o0;
    public final Class<?> OooO0oO;

    /* loaded from: classes6.dex */
    public static class OooO00o implements InvocationHandler {
        public final List<String> OooO00o;
        public boolean OooO0O0;
        public String OooO0OO;

        public OooO00o(List<String> list) {
            this.OooO00o = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = j60.OooO0O0;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.OooO0O0 = true;
                return null;
            } else if (name.equals("protocols") && objArr.length == 0) {
                return this.OooO00o;
            } else {
                if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1 && (objArr[0] instanceof List)) {
                    List list = (List) objArr[0];
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        String str = (String) list.get(i);
                        if (this.OooO00o.contains(str)) {
                            this.OooO0OO = str;
                            return str;
                        }
                    }
                    String str2 = this.OooO00o.get(0);
                    this.OooO0OO = str2;
                    return str2;
                } else if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                    return method.invoke(this, objArr);
                } else {
                    this.OooO0OO = (String) objArr[0];
                    return null;
                }
            }
        }
    }

    public g80(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.OooO0OO = method;
        this.OooO0Oo = method2;
        this.OooO0o0 = method3;
        this.OooO0o = cls;
        this.OooO0oO = cls2;
    }

    public static i80 OooOoO0() {
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
            return new g80(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), cls3, Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // com.google.android.exoplayer2.util.i80
    public void OooO00o(SSLSocket sSLSocket) {
        try {
            this.OooO0o0.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError("failed to remove ALPN", e);
        }
    }

    @Override // com.google.android.exoplayer2.util.i80
    public void OooO0oo(SSLSocket sSLSocket, String str, List<x50> list) {
        try {
            this.OooO0OO.invoke(null, sSLSocket, Proxy.newProxyInstance(i80.class.getClassLoader(), new Class[]{this.OooO0o, this.OooO0oO}, new OooO00o(i80.OooO0O0(list))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError("failed to set ALPN", e);
        }
    }

    @Override // com.google.android.exoplayer2.util.i80
    @Nullable
    public String OooOOOo(SSLSocket sSLSocket) {
        try {
            OooO00o oooO00o = (OooO00o) Proxy.getInvocationHandler(this.OooO0Oo.invoke(null, sSLSocket));
            if (!oooO00o.OooO0O0 && oooO00o.OooO0OO == null) {
                i80.OooOOO0().OooOo0(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            } else if (oooO00o.OooO0O0) {
                return null;
            } else {
                return oooO00o.OooO0OO;
            }
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError("failed to get ALPN selected protocol", e);
        }
    }
}
