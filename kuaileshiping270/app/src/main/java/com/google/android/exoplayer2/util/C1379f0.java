package com.google.android.exoplayer2.util;

import android.annotation.SuppressLint;
import com.google.android.exoplayer2.util.w50;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* renamed from: com.google.android.exoplayer2.util.f0 */
/* loaded from: classes3.dex */
public class C1379f0 {

    /* renamed from: com.google.android.exoplayer2.util.f0$OooO0O0 */
    /* loaded from: classes3.dex */
    public static class OooO0O0 implements X509TrustManager {
        public OooO0O0() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    @SuppressLint({"TrulyRandom"})
    public static SSLSocketFactory OooO00o() {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{new OooO0O0()}, new SecureRandom());
            return sSLContext.getSocketFactory();
        } catch (Exception unused) {
            return null;
        }
    }

    public static w50 OooO0O0() {
        try {
            w50.OooO0O0 oooO0O0 = new w50.OooO0O0();
            oooO0O0.OooO(OooO00o());
            oooO0O0.OooO0o0(C2020x.OooO00o);
            oooO0O0.OooO0Oo(20L, TimeUnit.SECONDS);
            oooO0O0.OooO0oO(20L, TimeUnit.SECONDS);
            return oooO0O0.OooO0O0();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static /* synthetic */ boolean OooO0OO(String str, SSLSession sSLSession) {
        return true;
    }
}
