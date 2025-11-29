package com.squareup.okhttp.internal;

import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.p331a.C11857l;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import okio.C20173c;

/* renamed from: com.squareup.okhttp.internal.g */
/* loaded from: classes5.dex */
public class C11886g {

    /* renamed from: a */
    private static final C11886g f40383a = m32381c();

    /* renamed from: a */
    public String mo32376a(SSLSocket sSLSocket) {
        return null;
    }

    /* renamed from: a */
    public void mo32380a(Socket socket) throws SocketException {
    }

    /* renamed from: a */
    public void mo32375a(SSLSocket sSLSocket, List<Protocol> list) {
    }

    /* renamed from: b */
    public String m32382b() {
        return "OkHttp";
    }

    /* renamed from: b */
    public void mo32377b(Socket socket) throws SocketException {
    }

    /* renamed from: a */
    public static C11886g m32386a() {
        return f40383a;
    }

    /* renamed from: a */
    public void m32385a(String str) {
        System.out.println(str);
    }

    /* renamed from: a */
    public URI m32384a(URL url) throws URISyntaxException {
        return url.toURI();
    }

    /* renamed from: a */
    public void mo32378a(SSLSocket sSLSocket, String str, String str2) {
        if (str2.equals(C11857l.f40267b)) {
            sSLSocket.setEnabledProtocols(new String[]{C11857l.f40267b});
        }
    }

    /* renamed from: a */
    public void mo32379a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    /* renamed from: c */
    private static C11886g m32381c() {
        Class<?> cls;
        Class<?> cls2;
        Method method;
        Method method2;
        Method method3;
        try {
            try {
                cls2 = Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
            } catch (ClassNotFoundException | NoSuchMethodException unused) {
                String str = "org.eclipse.jetty.alpn.ALPN";
                try {
                    try {
                        cls = Class.forName(str);
                    } catch (ClassNotFoundException unused2) {
                        str = "org.eclipse.jetty.npn.NextProtoNego";
                        cls = Class.forName(str);
                    }
                    Class<?> cls3 = Class.forName(str + "$Provider");
                    return new C11889b(cls.getMethod("put", SSLSocket.class, cls3), cls.getMethod("get", SSLSocket.class), Class.forName(str + "$ClientProvider"), Class.forName(str + "$ServerProvider"));
                } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                    return new C11886g();
                }
            }
        } catch (ClassNotFoundException unused4) {
            cls2 = Class.forName("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
        }
        Class<?> cls4 = cls2;
        Method method4 = cls4.getMethod("setUseSessionTickets", Boolean.TYPE);
        Method method5 = cls4.getMethod("setHostname", String.class);
        Method method6 = null;
        try {
            Class<?> cls5 = Class.forName("android.net.TrafficStats");
            method2 = cls5.getMethod("tagSocket", Socket.class);
            try {
                method = cls5.getMethod("untagSocket", Socket.class);
            } catch (ClassNotFoundException | NoSuchMethodException unused5) {
                method = null;
                method3 = cls4.getMethod("setNpnProtocols", byte[].class);
                method6 = cls4.getMethod("getNpnSelectedProtocol", new Class[0]);
                return new C11888a(cls4, method4, method5, method2, method, method3, method6);
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused6) {
            method2 = null;
        }
        try {
            method3 = cls4.getMethod("setNpnProtocols", byte[].class);
            try {
                method6 = cls4.getMethod("getNpnSelectedProtocol", new Class[0]);
            } catch (NoSuchMethodException unused7) {
            }
        } catch (NoSuchMethodException unused8) {
            method3 = null;
        }
        return new C11888a(cls4, method4, method5, method2, method, method3, method6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.squareup.okhttp.internal.g$a */
    /* loaded from: classes5.dex */
    public static class C11888a extends C11886g {

        /* renamed from: a */
        protected final Class<?> f40384a;

        /* renamed from: b */
        private final Method f40385b;

        /* renamed from: c */
        private final Method f40386c;

        /* renamed from: d */
        private final Method f40387d;

        /* renamed from: e */
        private final Method f40388e;

        /* renamed from: f */
        private final Method f40389f;

        /* renamed from: g */
        private final Method f40390g;

        private C11888a(Class<?> cls, Method method, Method method2, Method method3, Method method4, Method method5, Method method6) {
            this.f40384a = cls;
            this.f40385b = method;
            this.f40386c = method2;
            this.f40387d = method3;
            this.f40388e = method4;
            this.f40389f = method5;
            this.f40390g = method6;
        }

        @Override // com.squareup.okhttp.internal.C11886g
        /* renamed from: a */
        public void mo32379a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
            try {
                socket.connect(inetSocketAddress, i);
            } catch (SecurityException e) {
                IOException iOException = new IOException("Exception in connect");
                iOException.initCause(e);
                throw iOException;
            }
        }

        @Override // com.squareup.okhttp.internal.C11886g
        /* renamed from: a */
        public void mo32378a(SSLSocket sSLSocket, String str, String str2) {
            C11886g.super.mo32378a(sSLSocket, str, str2);
            if (str2.equals(C11857l.f40266a) && this.f40384a.isInstance(sSLSocket)) {
                try {
                    this.f40385b.invoke(sSLSocket, true);
                    this.f40386c.invoke(sSLSocket, str);
                } catch (IllegalAccessException e) {
                    throw new AssertionError(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }

        @Override // com.squareup.okhttp.internal.C11886g
        /* renamed from: a */
        public void mo32375a(SSLSocket sSLSocket, List<Protocol> list) {
            if (this.f40389f != null && this.f40384a.isInstance(sSLSocket)) {
                try {
                    this.f40389f.invoke(sSLSocket, m32383a(list));
                } catch (IllegalAccessException e) {
                    throw new AssertionError(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }

        @Override // com.squareup.okhttp.internal.C11886g
        /* renamed from: a */
        public String mo32376a(SSLSocket sSLSocket) {
            if (this.f40390g == null || !this.f40384a.isInstance(sSLSocket)) {
                return null;
            }
            try {
                byte[] bArr = (byte[]) this.f40390g.invoke(sSLSocket, new Object[0]);
                if (bArr == null) {
                    return null;
                }
                return new String(bArr, C11892i.f40402d);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                throw new RuntimeException(e2);
            }
        }

        @Override // com.squareup.okhttp.internal.C11886g
        /* renamed from: a */
        public void mo32380a(Socket socket) throws SocketException {
            Method method = this.f40387d;
            if (method != null) {
                try {
                    method.invoke(null, socket);
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }

        @Override // com.squareup.okhttp.internal.C11886g
        /* renamed from: b */
        public void mo32377b(Socket socket) throws SocketException {
            Method method = this.f40388e;
            if (method != null) {
                try {
                    method.invoke(null, socket);
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                } catch (InvocationTargetException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.squareup.okhttp.internal.g$b */
    /* loaded from: classes5.dex */
    public static class C11889b extends C11886g {

        /* renamed from: a */
        private final Method f40391a;

        /* renamed from: b */
        private final Method f40392b;

        /* renamed from: c */
        private final Class<?> f40393c;

        /* renamed from: d */
        private final Class<?> f40394d;

        public C11889b(Method method, Method method2, Class<?> cls, Class<?> cls2) {
            this.f40392b = method;
            this.f40391a = method2;
            this.f40393c = cls;
            this.f40394d = cls2;
        }

        @Override // com.squareup.okhttp.internal.C11886g
        /* renamed from: a */
        public void mo32375a(SSLSocket sSLSocket, List<Protocol> list) {
            try {
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Protocol protocol = list.get(i);
                    if (protocol != Protocol.HTTP_1_0) {
                        arrayList.add(protocol.toString());
                    }
                }
                this.f40392b.invoke(null, sSLSocket, Proxy.newProxyInstance(C11886g.class.getClassLoader(), new Class[]{this.f40393c, this.f40394d}, new C11890c(arrayList)));
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                throw new AssertionError(e2);
            }
        }

        @Override // com.squareup.okhttp.internal.C11886g
        /* renamed from: a */
        public String mo32376a(SSLSocket sSLSocket) {
            try {
                C11890c cVar = (C11890c) Proxy.getInvocationHandler(this.f40391a.invoke(null, sSLSocket));
                if (!cVar.f40396b && cVar.f40397c == null) {
                    Logger.getLogger("com.squareup.okhttp.OkHttpClient").log(Level.INFO, "NPN/ALPN callback dropped: SPDY and HTTP/2 are disabled. Is npn-boot or alpn-boot on the boot class path?");
                    return null;
                } else if (cVar.f40396b) {
                    return null;
                } else {
                    return cVar.f40397c;
                }
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (InvocationTargetException unused2) {
                throw new AssertionError();
            }
        }
    }

    /* renamed from: com.squareup.okhttp.internal.g$c */
    /* loaded from: classes5.dex */
    private static class C11890c implements InvocationHandler {

        /* renamed from: a */
        private final List<String> f40395a;

        /* renamed from: b */
        private boolean f40396b;

        /* renamed from: c */
        private String f40397c;

        public C11890c(List<String> list) {
            this.f40395a = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = C11892i.f40400b;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return true;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f40396b = true;
                return null;
            } else if (name.equals("protocols") && objArr.length == 0) {
                return this.f40395a;
            } else {
                if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1 && (objArr[0] instanceof List)) {
                    List list = (List) objArr[0];
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        if (this.f40395a.contains(list.get(i))) {
                            String str = (String) list.get(i);
                            this.f40397c = str;
                            return str;
                        }
                    }
                    String str2 = this.f40395a.get(0);
                    this.f40397c = str2;
                    return str2;
                } else if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                    return method.invoke(this, objArr);
                } else {
                    this.f40397c = (String) objArr[0];
                    return null;
                }
            }
        }
    }

    /* renamed from: a */
    static byte[] m32383a(List<Protocol> list) {
        C20173c cVar = new C20173c();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Protocol protocol = list.get(i);
            if (protocol != Protocol.HTTP_1_0) {
                cVar.mo7371m(protocol.toString().length());
                cVar.mo7384b(protocol.toString());
            }
        }
        return cVar.mo7324w();
    }
}
