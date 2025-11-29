package com.google.android.exoplayer2.util;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes6.dex */
public final class h80 extends i80 {
    public final Method OooO0OO;
    public final Method OooO0Oo;

    public h80(Method method, Method method2) {
        this.OooO0OO = method;
        this.OooO0Oo = method2;
    }

    public static h80 OooOoO0() {
        try {
            return new h80(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // com.google.android.exoplayer2.util.i80
    public void OooO0oo(SSLSocket sSLSocket, String str, List<x50> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            List<String> OooO0O0 = i80.OooO0O0(list);
            this.OooO0OO.invoke(sSLParameters, OooO0O0.toArray(new String[OooO0O0.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError("failed to set SSL parameters", e);
        }
    }

    @Override // com.google.android.exoplayer2.util.i80
    @Nullable
    public String OooOOOo(SSLSocket sSLSocket) {
        try {
            String str = (String) this.OooO0Oo.invoke(sSLSocket, new Object[0]);
            if (str != null) {
                if (!str.equals("")) {
                    return str;
                }
            }
            return null;
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to get ALPN selected protocol", e);
        } catch (InvocationTargetException e2) {
            if (e2.getCause() instanceof UnsupportedOperationException) {
                return null;
            }
            throw new AssertionError("failed to get ALPN selected protocol", e2);
        }
    }

    @Override // com.google.android.exoplayer2.util.i80
    public X509TrustManager OooOo(SSLSocketFactory sSLSocketFactory) {
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on JDK 9+");
    }
}
