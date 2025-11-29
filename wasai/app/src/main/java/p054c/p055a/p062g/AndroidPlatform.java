package p054c.p055a.p062g;

import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import p054c.Protocol;
import p054c.p055a.Util;
import p054c.p055a.p064i.CertificateChainCleaner;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.a.g.a */
/* loaded from: classes.dex */
public class AndroidPlatform extends Platform {

    /* renamed from: a */
    private final Class<?> f4759a;

    /* renamed from: b */
    private final OptionalMethod<Socket> f4760b;

    /* renamed from: c */
    private final OptionalMethod<Socket> f4761c;

    /* renamed from: d */
    private final OptionalMethod<Socket> f4762d;

    /* renamed from: e */
    private final OptionalMethod<Socket> f4763e;

    /* renamed from: f */
    private final C0868b f4764f = C0868b.m21246a();

    AndroidPlatform(Class<?> cls, OptionalMethod<Socket> dVar, OptionalMethod<Socket> dVar2, OptionalMethod<Socket> dVar3, OptionalMethod<Socket> dVar4) {
        this.f4759a = cls;
        this.f4760b = dVar;
        this.f4761c = dVar2;
        this.f4762d = dVar3;
        this.f4763e = dVar4;
    }

    @Override // p054c.p055a.p062g.Platform
    /* renamed from: a */
    public void mo21230a(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (AssertionError e) {
            if (Util.m21478a(e)) {
                throw new IOException(e);
            }
            throw e;
        } catch (SecurityException e2) {
            IOException iOException = new IOException("Exception in connect");
            iOException.initCause(e2);
            throw iOException;
        }
    }

    @Override // p054c.p055a.p062g.Platform
    /* renamed from: a */
    public void mo21227a(SSLSocket sSLSocket, String str, List<Protocol> list) {
        if (str != null) {
            this.f4760b.m21237b(sSLSocket, true);
            this.f4761c.m21237b(sSLSocket, str);
        }
        OptionalMethod<Socket> dVar = this.f4763e;
        if (dVar != null && dVar.m21239a((OptionalMethod<Socket>) sSLSocket)) {
            this.f4763e.m21235d(sSLSocket, m21223b(list));
        }
    }

    @Override // p054c.p055a.p062g.Platform
    /* renamed from: a */
    public String mo21228a(SSLSocket sSLSocket) {
        byte[] bArr;
        OptionalMethod<Socket> dVar = this.f4762d;
        if (dVar == null || !dVar.m21239a((OptionalMethod<Socket>) sSLSocket) || (bArr = (byte[]) this.f4762d.m21235d(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, Util.f4520e);
    }

    @Override // p054c.p055a.p062g.Platform
    /* renamed from: a */
    public void mo21233a(int i, String str, Throwable th) {
        int min;
        int i2 = 5;
        if (i != 5) {
            i2 = 3;
        }
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        int i3 = 0;
        int length = str.length();
        while (i3 < length) {
            int indexOf = str.indexOf(10, i3);
            if (indexOf == -1) {
                indexOf = length;
            }
            while (true) {
                min = Math.min(indexOf, i3 + 4000);
                Log.println(i2, "OkHttp", str.substring(i3, min));
                if (min >= indexOf) {
                    break;
                }
                i3 = min;
            }
            i3 = min + 1;
        }
    }

    @Override // p054c.p055a.p062g.Platform
    /* renamed from: a */
    public Object mo21232a(String str) {
        return this.f4764f.m21244a(str);
    }

    @Override // p054c.p055a.p062g.Platform
    /* renamed from: a */
    public void mo21231a(String str, Object obj) {
        if (!this.f4764f.m21245a(obj)) {
            mo21233a(5, str, (Throwable) null);
        }
    }

    @Override // p054c.p055a.p062g.Platform
    /* renamed from: b */
    public boolean mo21224b(String str) {
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), str)).booleanValue();
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.mo21224b(str);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused2) {
            throw new AssertionError();
        }
    }

    @Override // p054c.p055a.p062g.Platform
    /* renamed from: a */
    public CertificateChainCleaner mo21226a(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new C0867a(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.mo21226a(x509TrustManager);
        }
    }

    /* renamed from: a */
    public static Platform m21247a() {
        Class<?> cls;
        OptionalMethod dVar;
        OptionalMethod dVar2;
        try {
            try {
                cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            } catch (ClassNotFoundException unused) {
                cls = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            }
            OptionalMethod dVar3 = new OptionalMethod(null, "setUseSessionTickets", Boolean.TYPE);
            OptionalMethod dVar4 = new OptionalMethod(null, "setHostname", String.class);
            try {
                Class.forName("android.net.Network");
                dVar2 = new OptionalMethod(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
            } catch (ClassNotFoundException unused2) {
                dVar2 = null;
            }
            try {
                dVar = new OptionalMethod(null, "setAlpnProtocols", byte[].class);
                dVar2 = dVar2;
            } catch (ClassNotFoundException unused3) {
                dVar = null;
                return new AndroidPlatform(cls, dVar3, dVar4, dVar2, dVar);
            }
            return new AndroidPlatform(cls, dVar3, dVar4, dVar2, dVar);
        } catch (ClassNotFoundException unused4) {
            return null;
        }
    }

    /* compiled from: AndroidPlatform.java */
    /* renamed from: c.a.g.a$a */
    /* loaded from: classes.dex */
    static final class C0867a extends CertificateChainCleaner {

        /* renamed from: a */
        private final Object f4765a;

        /* renamed from: b */
        private final Method f4766b;

        public int hashCode() {
            return 0;
        }

        C0867a(Object obj, Method method) {
            this.f4765a = obj;
            this.f4766b = method;
        }

        @Override // p054c.p055a.p064i.CertificateChainCleaner
        /* renamed from: a */
        public List<Certificate> mo21215a(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
            try {
                return (List) this.f4766b.invoke(this.f4765a, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
                sSLPeerUnverifiedException.initCause(e2);
                throw sSLPeerUnverifiedException;
            }
        }

        public boolean equals(Object obj) {
            return obj instanceof C0867a;
        }
    }

    /* compiled from: AndroidPlatform.java */
    /* renamed from: c.a.g.a$b */
    /* loaded from: classes.dex */
    static final class C0868b {

        /* renamed from: a */
        private final Method f4767a;

        /* renamed from: b */
        private final Method f4768b;

        /* renamed from: c */
        private final Method f4769c;

        C0868b(Method method, Method method2, Method method3) {
            this.f4767a = method;
            this.f4768b = method2;
            this.f4769c = method3;
        }

        /* renamed from: a */
        Object m21244a(String str) {
            Method method = this.f4767a;
            if (method != null) {
                try {
                    Object invoke = method.invoke(null, new Object[0]);
                    this.f4768b.invoke(invoke, str);
                    return invoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        /* renamed from: a */
        boolean m21245a(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                this.f4769c.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        /* renamed from: a */
        static C0868b m21246a() {
            Method method;
            Method method2;
            Method method3 = null;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                method3 = cls.getMethod("get", new Class[0]);
                method = cls.getMethod("open", String.class);
                method2 = cls.getMethod("warnIfOpen", new Class[0]);
            } catch (Exception unused) {
                method2 = null;
                method = null;
            }
            return new C0868b(method3, method, method2);
        }
    }
}
