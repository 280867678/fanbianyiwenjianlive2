package com.google.android.exoplayer2.util;

import android.os.Build;
import android.util.Log;
import com.google.android.exoplayer2.audio.Sonic;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes6.dex */
public class e80 extends i80 {
    public final OooO0O0 OooO = OooO0O0.OooO0O0();
    public final Class<?> OooO0OO;
    public final Class<?> OooO0Oo;
    public final Method OooO0o;
    public final Method OooO0o0;
    public final Method OooO0oO;
    public final Method OooO0oo;

    /* loaded from: classes6.dex */
    public static final class OooO00o extends m80 {
        public final Object OooO00o;
        public final Method OooO0O0;

        public OooO00o(Object obj, Method method) {
            this.OooO00o = obj;
            this.OooO0O0 = method;
        }

        @Override // com.google.android.exoplayer2.util.m80
        public List<Certificate> OooO00o(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
            try {
                return (List) this.OooO0O0.invoke(this.OooO00o, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e2.getMessage());
                sSLPeerUnverifiedException.initCause(e2);
                throw sSLPeerUnverifiedException;
            }
        }

        public boolean equals(Object obj) {
            return obj instanceof OooO00o;
        }

        public int hashCode() {
            return 0;
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0O0 {
        public final Method OooO00o;
        public final Method OooO0O0;
        public final Method OooO0OO;

        public OooO0O0(Method method, Method method2, Method method3) {
            this.OooO00o = method;
            this.OooO0O0 = method2;
            this.OooO0OO = method3;
        }

        public static OooO0O0 OooO0O0() {
            Method method;
            Method method2;
            Method method3 = null;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                Method method4 = cls.getMethod("get", new Class[0]);
                method = cls.getMethod("open", String.class);
                method2 = cls.getMethod("warnIfOpen", new Class[0]);
                method3 = method4;
            } catch (Exception unused) {
                method2 = null;
                method = null;
            }
            return new OooO0O0(method3, method, method2);
        }

        public Object OooO00o(String str) {
            Method method = this.OooO00o;
            if (method != null) {
                try {
                    Object invoke = method.invoke(null, new Object[0]);
                    this.OooO0O0.invoke(invoke, str);
                    return invoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        public boolean OooO0OO(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                this.OooO0OO.invoke(obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
    }

    /* loaded from: classes6.dex */
    public static final class OooO0OO implements o80 {
        public final X509TrustManager OooO00o;
        public final Method OooO0O0;

        public OooO0OO(X509TrustManager x509TrustManager, Method method) {
            this.OooO0O0 = method;
            this.OooO00o = x509TrustManager;
        }

        @Override // com.google.android.exoplayer2.util.o80
        public X509Certificate OooO00o(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.OooO0O0.invoke(this.OooO00o, x509Certificate);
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
            if (!(obj instanceof OooO0OO)) {
                return false;
            }
            OooO0OO oooO0OO = (OooO0OO) obj;
            return this.OooO00o.equals(oooO0OO.OooO00o) && this.OooO0O0.equals(oooO0OO.OooO0O0);
        }

        public int hashCode() {
            return this.OooO00o.hashCode() + (this.OooO0O0.hashCode() * 31);
        }
    }

    public e80(Class<?> cls, Class<?> cls2, Method method, Method method2, Method method3, Method method4) {
        this.OooO0OO = cls;
        this.OooO0Oo = cls2;
        this.OooO0o0 = method;
        this.OooO0o = method2;
        this.OooO0oO = method3;
        this.OooO0oo = method4;
    }

    @Nullable
    public static i80 OooOoOO() {
        if (!i80.OooOOo()) {
            return null;
        }
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            Class<?> cls2 = Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
            if (Build.VERSION.SDK_INT >= 21) {
                try {
                    return new e80(cls, cls2, cls2.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE), cls2.getMethod("setHostname", String.class), cls2.getMethod("getAlpnSelectedProtocol", new Class[0]), cls2.getMethod("setAlpnProtocols", byte[].class));
                } catch (NoSuchMethodException unused) {
                }
            }
            throw new IllegalStateException("Expected Android API level 21+ but was " + Build.VERSION.SDK_INT);
        } catch (ClassNotFoundException unused2) {
            return null;
        }
    }

    public static int OooOoo0() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (NoClassDefFoundError unused) {
            return 0;
        }
    }

    @Override // com.google.android.exoplayer2.util.i80
    public void OooO(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        try {
            socket.connect(inetSocketAddress, i);
        } catch (AssertionError e) {
            if (j60.OooOoO(e)) {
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

    @Override // com.google.android.exoplayer2.util.i80
    public m80 OooO0Oo(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new OooO00o(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.OooO0Oo(x509TrustManager);
        }
    }

    @Override // com.google.android.exoplayer2.util.i80
    public o80 OooO0o0(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new OooO0OO(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.OooO0o0(x509TrustManager);
        }
    }

    @Override // com.google.android.exoplayer2.util.i80
    public void OooO0oo(SSLSocket sSLSocket, String str, List<x50> list) throws IOException {
        if (this.OooO0Oo.isInstance(sSLSocket)) {
            if (str != null) {
                try {
                    this.OooO0o0.invoke(sSLSocket, Boolean.TRUE);
                    this.OooO0o.invoke(sSLSocket, str);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    throw new AssertionError(e);
                }
            }
            this.OooO0oo.invoke(sSLSocket, i80.OooO0o(list));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000b, code lost:
        if (android.os.Build.VERSION.SDK_INT < 22) goto L10;
     */
    @Override // com.google.android.exoplayer2.util.i80
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public javax.net.ssl.SSLContext OooOOOO() {
        /*
            r3 = this;
            r0 = 1
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.NoClassDefFoundError -> L10
            r2 = 16
            if (r1 < r2) goto Le
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.NoClassDefFoundError -> L10
            r2 = 22
            if (r1 >= r2) goto Le
            goto L11
        Le:
            r0 = 0
            goto L11
        L10:
        L11:
            if (r0 == 0) goto L1a
            java.lang.String r0 = "TLSv1.2"
            javax.net.ssl.SSLContext r0 = javax.net.ssl.SSLContext.getInstance(r0)     // Catch: java.security.NoSuchAlgorithmException -> L1a
            return r0
        L1a:
            java.lang.String r0 = "TLS"
            javax.net.ssl.SSLContext r0 = javax.net.ssl.SSLContext.getInstance(r0)     // Catch: java.security.NoSuchAlgorithmException -> L21
            return r0
        L21:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "No TLS provider"
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.e80.OooOOOO():javax.net.ssl.SSLContext");
    }

    @Override // com.google.android.exoplayer2.util.i80
    @Nullable
    public String OooOOOo(SSLSocket sSLSocket) {
        if (!this.OooO0Oo.isInstance(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.OooO0oO.invoke(sSLSocket, new Object[0]);
            if (bArr != null) {
                return new String(bArr, StandardCharsets.UTF_8);
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.google.android.exoplayer2.util.i80
    @Nullable
    public Object OooOOo0(String str) {
        return this.OooO.OooO00o(str);
    }

    @Override // com.google.android.exoplayer2.util.i80
    public boolean OooOOoo(String str) {
        Throwable e;
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return OooOoO(str, cls, cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.OooOOoo(str);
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

    @Override // com.google.android.exoplayer2.util.i80
    @Nullable
    public X509TrustManager OooOo(SSLSocketFactory sSLSocketFactory) {
        Object OooOo0o = i80.OooOo0o(sSLSocketFactory, this.OooO0OO, "sslParameters");
        if (OooOo0o == null) {
            try {
                OooOo0o = i80.OooOo0o(sSLSocketFactory, Class.forName("com.google.android.gms.org.conscrypt.SSLParametersImpl", false, sSLSocketFactory.getClass().getClassLoader()), "sslParameters");
            } catch (ClassNotFoundException unused) {
                return super.OooOo(sSLSocketFactory);
            }
        }
        X509TrustManager x509TrustManager = (X509TrustManager) i80.OooOo0o(OooOo0o, X509TrustManager.class, "x509TrustManager");
        return x509TrustManager != null ? x509TrustManager : (X509TrustManager) i80.OooOo0o(OooOo0o, X509TrustManager.class, "trustManager");
    }

    @Override // com.google.android.exoplayer2.util.i80
    public void OooOo0(int i, String str, @Nullable Throwable th) {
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
                min = Math.min(indexOf, i3 + Sonic.AMDF_FREQUENCY);
                Log.println(i2, "OkHttp", str.substring(i3, min));
                if (min >= indexOf) {
                    break;
                }
                i3 = min;
            }
            i3 = min + 1;
        }
    }

    @Override // com.google.android.exoplayer2.util.i80
    public void OooOo0O(String str, Object obj) {
        if (!this.OooO.OooO0OO(obj)) {
            OooOo0(5, str, null);
        }
    }

    public final boolean OooOoO(String str, Class<?> cls, Object obj) throws InvocationTargetException, IllegalAccessException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
        } catch (NoSuchMethodException unused) {
            return OooOoO0(str, cls, obj);
        }
    }

    public final boolean OooOoO0(String str, Class<?> cls, Object obj) throws InvocationTargetException, IllegalAccessException {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
        } catch (NoSuchMethodException unused) {
            return super.OooOOoo(str);
        }
    }
}
