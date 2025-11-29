package tencent.p580rt;

import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import tencent.p332jt.Protocol;
import tencent.p363kt.C3002e;
import tencent.p642tt.BasicCertificateChainCleaner;
import tencent.p642tt.BasicTrustRootIndex;
import tencent.p642tt.CertificateChainCleaner;
import tencent.p642tt.TrustRootIndex;

/* renamed from: tencent.rt.b */
/* loaded from: classes.dex */
public class AndroidPlatform extends C5248f {

    /* renamed from: c */
    public final Class<?> f20066c;

    /* renamed from: d */
    public final Class<?> f20067d;

    /* renamed from: e */
    public final Method f20068e;

    /* renamed from: f */
    public final Method f20069f;

    /* renamed from: g */
    public final Method f20070g;

    /* renamed from: h */
    public final Method f20071h;

    /* renamed from: i */
    public final C5245b f20072i;

    /* compiled from: AndroidPlatform.java */
    /* renamed from: tencent.rt.b$a */
    /* loaded from: classes.dex */
    public static final class C5244a extends CertificateChainCleaner {

        /* renamed from: a */
        public final Object f20073a;

        /* renamed from: b */
        public final Method f20074b;

        public C5244a(Object obj, Method method) {
            this.f20073a = obj;
            this.f20074b = method;
        }

        @Override // tencent.p642tt.CertificateChainCleaner
        /* renamed from: a */
        public List<Certificate> mo3283a(List<Certificate> list, String str) {
            try {
                return (List) this.f20074b.invoke(this.f20073a, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
                sSLPeerUnverifiedException.initCause(e2);
                throw sSLPeerUnverifiedException;
            }
        }

        public boolean equals(Object obj) {
            return obj instanceof C5244a;
        }

        public int hashCode() {
            return 0;
        }
    }

    /* compiled from: AndroidPlatform.java */
    /* renamed from: tencent.rt.b$b */
    /* loaded from: classes.dex */
    public static final class C5245b {

        /* renamed from: a */
        public final Method f20075a;

        /* renamed from: b */
        public final Method f20076b;

        /* renamed from: c */
        public final Method f20077c;

        public C5245b(Method method, Method method2, Method method3) {
            this.f20075a = method;
            this.f20076b = method2;
            this.f20077c = method3;
        }
    }

    /* compiled from: AndroidPlatform.java */
    /* renamed from: tencent.rt.b$c */
    /* loaded from: classes.dex */
    public static final class C5246c implements TrustRootIndex {

        /* renamed from: a */
        public final X509TrustManager f20078a;

        /* renamed from: b */
        public final Method f20079b;

        public C5246c(X509TrustManager x509TrustManager, Method method) {
            this.f20079b = method;
            this.f20078a = x509TrustManager;
        }

        @Override // tencent.p642tt.TrustRootIndex
        /* renamed from: a */
        public X509Certificate mo3279a(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.f20079b.invoke(this.f20078a, x509Certificate);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
                return null;
            } catch (IllegalAccessException e) {
                throw new AssertionError("unable to get issues and signature", e);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C5246c)) {
                return false;
            }
            C5246c cVar = (C5246c) obj;
            return this.f20078a.equals(cVar.f20078a) && this.f20079b.equals(cVar.f20079b);
        }

        public int hashCode() {
            return (this.f20079b.hashCode() * 31) + this.f20078a.hashCode();
        }
    }

    public AndroidPlatform(Class<?> cls, Class<?> cls2, Method method, Method method2, Method method3, Method method4) {
        Method method5;
        Method method6;
        Method method7 = null;
        try {
            Class<?> cls3 = Class.forName("dalvik.system.CloseGuard");
            Method method8 = cls3.getMethod("get", new Class[0]);
            method5 = cls3.getMethod("open", String.class);
            method6 = cls3.getMethod("warnIfOpen", new Class[0]);
            method7 = method8;
        } catch (Exception unused) {
            method6 = null;
            method5 = null;
        }
        this.f20072i = new C5245b(method7, method5, method6);
        this.f20066c = cls;
        this.f20067d = cls2;
        this.f20068e = method;
        this.f20069f = method2;
        this.f20070g = method3;
        this.f20071h = method4;
    }

    @Override // tencent.p580rt.C5248f
    /* renamed from: c */
    public CertificateChainCleaner mo3689c(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new C5244a(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return new BasicCertificateChainCleaner(mo3688d(x509TrustManager));
        }
    }

    @Override // tencent.p580rt.C5248f
    /* renamed from: d */
    public TrustRootIndex mo3688d(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new C5246c(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return new BasicTrustRootIndex(x509TrustManager.getAcceptedIssuers());
        }
    }

    @Override // tencent.p580rt.C5248f
    /* renamed from: g */
    public void mo3685g(SSLSocket sSLSocket, String str, List<Protocol> list) {
        if (this.f20067d.isInstance(sSLSocket)) {
            if (str != null) {
                try {
                    this.f20068e.invoke(sSLSocket, Boolean.TRUE);
                    this.f20069f.invoke(sSLSocket, str);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    throw new AssertionError(e);
                }
            }
            this.f20071h.invoke(sSLSocket, C5248f.m3687e(list));
        }
    }

    @Override // tencent.p580rt.C5248f
    /* renamed from: h */
    public void mo3684h(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (AssertionError e) {
            if (C3002e.m7290r(e)) {
                throw new IOException(e);
            }
            throw e;
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT == 26) {
                throw new IOException("Exception in connect", e2);
            }
            throw e2;
        }
    }

    @Override // tencent.p580rt.C5248f
    /* renamed from: i */
    public SSLContext mo3683i() {
        if (0 != 0) {
            try {
                return SSLContext.getInstance("TLSv1.2");
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No TLS provider", e);
        }
    }

    @Override // tencent.p580rt.C5248f
    @Nullable
    /* renamed from: j */
    public String mo3682j(SSLSocket sSLSocket) {
        if (!this.f20067d.isInstance(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f20070g.invoke(sSLSocket, new Object[0]);
            if (bArr != null) {
                return new String(bArr, StandardCharsets.UTF_8);
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError(e);
        }
    }

    @Override // tencent.p580rt.C5248f
    @Nullable
    /* renamed from: k */
    public Object mo3681k(String str) {
        C5245b bVar = this.f20072i;
        Method method = bVar.f20075a;
        if (method == null) {
            return null;
        }
        try {
            Object invoke = method.invoke(null, new Object[0]);
            bVar.f20076b.invoke(invoke, str);
            return invoke;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // tencent.p580rt.C5248f
    /* renamed from: m */
    public boolean mo3679m(String str) {
        Throwable e;
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return m3694r(str, cls, cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return true;
        } catch (IllegalAccessException e2) {
            e = e2;
            throw new AssertionError("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e3) {
            e = e3;
            throw new AssertionError("unable to determine cleartext support", e);
        } catch (InvocationTargetException e4) {
            e = e4;
            throw new AssertionError("unable to determine cleartext support", e);
        }
    }

    @Override // tencent.p580rt.C5248f
    /* renamed from: n */
    public void mo3678n(int i, String str, @Nullable Throwable th) {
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

    @Override // tencent.p580rt.C5248f
    /* renamed from: o */
    public void mo3677o(String str, Object obj) {
        C5245b bVar = this.f20072i;
        Objects.requireNonNull(bVar);
        boolean z = false;
        if (obj != null) {
            try {
                bVar.f20077c.invoke(obj, new Object[0]);
                z = true;
            } catch (Exception unused) {
            }
        }
        if (!z) {
            mo3678n(5, str, null);
        }
    }

    @Override // tencent.p580rt.C5248f
    @Nullable
    /* renamed from: q */
    public X509TrustManager mo3675q(SSLSocketFactory sSLSocketFactory) {
        Object p = C5248f.m3676p(sSLSocketFactory, this.f20066c, "sslParameters");
        if (p == null) {
            try {
                p = C5248f.m3676p(sSLSocketFactory, Class.forName("com.google.android.gms.org.conscrypt.SSLParametersImpl", false, sSLSocketFactory.getClass().getClassLoader()), "sslParameters");
            } catch (ClassNotFoundException unused) {
                return super.mo3675q(sSLSocketFactory);
            }
        }
        X509TrustManager x509TrustManager = (X509TrustManager) C5248f.m3676p(p, X509TrustManager.class, "x509TrustManager");
        return x509TrustManager != null ? x509TrustManager : (X509TrustManager) C5248f.m3676p(p, X509TrustManager.class, "trustManager");
    }

    /* renamed from: r */
    public final boolean m3694r(String str, Class<?> cls, Object obj) {
        try {
            try {
                return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
            } catch (NoSuchMethodException unused) {
                return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
            }
        } catch (NoSuchMethodException unused2) {
            return true;
        }
    }
}
