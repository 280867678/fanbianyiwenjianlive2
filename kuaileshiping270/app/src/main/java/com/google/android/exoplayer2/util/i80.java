package com.google.android.exoplayer2.util;

import java.io.IOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okio.Buffer;

/* loaded from: classes6.dex */
public class i80 {
    public static final i80 OooO00o = OooOO0o();
    public static final Logger OooO0O0 = Logger.getLogger(w50.class.getName());

    public static List<String> OooO0O0(List<x50> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            x50 x50Var = list.get(i);
            if (x50Var != x50.HTTP_1_0) {
                arrayList.add(x50Var.toString());
            }
        }
        return arrayList;
    }

    public static byte[] OooO0o(List<x50> list) {
        Buffer buffer = new Buffer();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            x50 x50Var = list.get(i);
            if (x50Var != x50.HTTP_1_0) {
                buffer.writeByte(x50Var.toString().length());
                buffer.writeUtf8(x50Var.toString());
            }
        }
        return buffer.readByteArray();
    }

    public static i80 OooOO0() {
        i80 OooOoOO = d80.OooOoOO();
        if (OooOoOO != null) {
            return OooOoOO;
        }
        i80 OooOoOO2 = e80.OooOoOO();
        if (OooOoOO2 != null) {
            return OooOoOO2;
        }
        throw new NullPointerException("No platform found on Android");
    }

    public static i80 OooOO0O() {
        f80 OooOoO0;
        if (OooOo00() && (OooOoO0 = f80.OooOoO0()) != null) {
            return OooOoO0;
        }
        h80 OooOoO02 = h80.OooOoO0();
        if (OooOoO02 != null) {
            return OooOoO02;
        }
        i80 OooOoO03 = g80.OooOoO0();
        return OooOoO03 != null ? OooOoO03 : new i80();
    }

    public static i80 OooOO0o() {
        if (OooOOo()) {
            return OooOO0();
        }
        return OooOO0O();
    }

    public static i80 OooOOO0() {
        return OooO00o;
    }

    public static boolean OooOOo() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static boolean OooOo00() {
        if ("conscrypt".equals(j60.OooOOo0("okhttp.platform", null))) {
            return true;
        }
        return "Conscrypt".equals(Security.getProviders()[0].getName());
    }

    @Nullable
    public static <T> T OooOo0o(Object obj, Class<T> cls, String str) {
        Object OooOo0o;
        for (Class<?> cls2 = obj.getClass(); cls2 != Object.class; cls2 = cls2.getSuperclass()) {
            try {
                Field declaredField = cls2.getDeclaredField(str);
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(obj);
                if (!cls.isInstance(obj2)) {
                    return null;
                }
                return cls.cast(obj2);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            } catch (NoSuchFieldException unused2) {
            }
        }
        if (str.equals("delegate") || (OooOo0o = OooOo0o(obj, Object.class, "delegate")) == null) {
            return null;
        }
        return (T) OooOo0o(OooOo0o, cls, str);
    }

    public void OooO(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    public void OooO00o(SSLSocket sSLSocket) {
    }

    public m80 OooO0OO(SSLSocketFactory sSLSocketFactory) {
        X509TrustManager OooOo = OooOo(sSLSocketFactory);
        if (OooOo != null) {
            return OooO0Oo(OooOo);
        }
        throw new IllegalStateException("Unable to extract the trust manager on " + OooOOO0() + ", sslSocketFactory is " + sSLSocketFactory.getClass());
    }

    public m80 OooO0Oo(X509TrustManager x509TrustManager) {
        return new k80(OooO0o0(x509TrustManager));
    }

    public o80 OooO0o0(X509TrustManager x509TrustManager) {
        return new l80(x509TrustManager.getAcceptedIssuers());
    }

    public void OooO0oO(SSLSocketFactory sSLSocketFactory) {
    }

    public void OooO0oo(SSLSocket sSLSocket, @Nullable String str, List<x50> list) throws IOException {
    }

    public String OooOOO() {
        return "OkHttp";
    }

    public SSLContext OooOOOO() {
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No TLS provider", e);
        }
    }

    @Nullable
    public String OooOOOo(SSLSocket sSLSocket) {
        return null;
    }

    @Nullable
    public Object OooOOo0(String str) {
        if (OooO0O0.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public boolean OooOOoo(String str) {
        return true;
    }

    @Nullable
    public X509TrustManager OooOo(SSLSocketFactory sSLSocketFactory) {
        try {
            Object OooOo0o = OooOo0o(sSLSocketFactory, Class.forName("sun.security.ssl.SSLContextImpl"), "context");
            if (OooOo0o == null) {
                return null;
            }
            return (X509TrustManager) OooOo0o(OooOo0o, X509TrustManager.class, "trustManager");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public void OooOo0(int i, String str, @Nullable Throwable th) {
        OooO0O0.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public void OooOo0O(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        OooOo0(5, str, (Throwable) obj);
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
