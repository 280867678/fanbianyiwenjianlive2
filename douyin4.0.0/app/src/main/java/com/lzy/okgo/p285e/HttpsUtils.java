package com.lzy.okgo.p285e;

import com.lzy.okgo.p286f.OkLogger;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* renamed from: com.lzy.okgo.e.a */
/* loaded from: classes2.dex */
public class HttpsUtils {

    /* renamed from: a */
    public static X509TrustManager f28349a = new X509TrustManager() { // from class: com.lzy.okgo.e.a.1
        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    };

    /* renamed from: b */
    public static HostnameVerifier f28350b = new HostnameVerifier() { // from class: com.lzy.okgo.e.a.2
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    };

    /* compiled from: HttpsUtils.java */
    /* renamed from: com.lzy.okgo.e.a$a */
    /* loaded from: classes2.dex */
    public static class C5021a {

        /* renamed from: a */
        public SSLSocketFactory f28351a;

        /* renamed from: b */
        public X509TrustManager f28352b;
    }

    /* renamed from: a */
    public static C5021a m12634a() {
        return m12629a(null, null, null, new InputStream[0]);
    }

    /* renamed from: a */
    public static C5021a m12630a(X509TrustManager x509TrustManager) {
        return m12629a(x509TrustManager, null, null, new InputStream[0]);
    }

    /* renamed from: a */
    public static C5021a m12628a(InputStream... inputStreamArr) {
        return m12629a(null, null, null, inputStreamArr);
    }

    /* renamed from: a */
    public static C5021a m12631a(InputStream inputStream, String str, InputStream... inputStreamArr) {
        return m12629a(null, inputStream, str, inputStreamArr);
    }

    /* renamed from: a */
    public static C5021a m12632a(InputStream inputStream, String str, X509TrustManager x509TrustManager) {
        return m12629a(x509TrustManager, inputStream, str, new InputStream[0]);
    }

    /* renamed from: a */
    private static C5021a m12629a(X509TrustManager x509TrustManager, InputStream inputStream, String str, InputStream... inputStreamArr) {
        C5021a aVar = new C5021a();
        try {
            KeyManager[] a = m12633a(inputStream, str);
            TrustManager[] b = m12626b(inputStreamArr);
            if (x509TrustManager == null) {
                if (b != null) {
                    x509TrustManager = m12627a(b);
                } else {
                    x509TrustManager = f28349a;
                }
            }
            SSLContext instance = SSLContext.getInstance("TLS");
            instance.init(a, new TrustManager[]{x509TrustManager}, null);
            aVar.f28351a = instance.getSocketFactory();
            aVar.f28352b = x509TrustManager;
            return aVar;
        } catch (KeyManagementException e) {
            throw new AssertionError(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    /* renamed from: a */
    private static KeyManager[] m12633a(InputStream inputStream, String str) {
        if (inputStream == null || str == null) {
            return null;
        }
        try {
            KeyStore instance = KeyStore.getInstance("BKS");
            instance.load(inputStream, str.toCharArray());
            KeyManagerFactory instance2 = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            instance2.init(instance, str.toCharArray());
            return instance2.getKeyManagers();
        } catch (Exception e) {
            OkLogger.m12547a(e);
            return null;
        }
    }

    /* renamed from: b */
    private static TrustManager[] m12626b(InputStream... inputStreamArr) {
        if (inputStreamArr == null || inputStreamArr.length <= 0) {
            return null;
        }
        try {
            CertificateFactory instance = CertificateFactory.getInstance("X.509");
            KeyStore instance2 = KeyStore.getInstance(KeyStore.getDefaultType());
            instance2.load(null);
            int i = 0;
            for (InputStream inputStream : inputStreamArr) {
                i++;
                instance2.setCertificateEntry(Integer.toString(i), instance.generateCertificate(inputStream));
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e) {
                        OkLogger.m12547a(e);
                    }
                }
            }
            TrustManagerFactory instance3 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            instance3.init(instance2);
            return instance3.getTrustManagers();
        } catch (Exception e2) {
            OkLogger.m12547a(e2);
            return null;
        }
    }

    /* renamed from: a */
    private static X509TrustManager m12627a(TrustManager[] trustManagerArr) {
        for (TrustManager trustManager : trustManagerArr) {
            if (trustManager instanceof X509TrustManager) {
                return (X509TrustManager) trustManager;
            }
        }
        return null;
    }
}
