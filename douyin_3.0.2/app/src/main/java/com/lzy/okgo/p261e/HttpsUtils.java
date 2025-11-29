package com.lzy.okgo.p261e;

import com.lzy.okgo.p262f.OkLogger;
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
    public static X509TrustManager f26165a = new X509TrustManager() { // from class: com.lzy.okgo.e.a.1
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
    public static HostnameVerifier f26166b = new HostnameVerifier() { // from class: com.lzy.okgo.e.a.2
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    };

    /* compiled from: HttpsUtils.java */
    /* renamed from: com.lzy.okgo.e.a$a */
    /* loaded from: classes2.dex */
    public static class C4632a {

        /* renamed from: a */
        public SSLSocketFactory f26167a;

        /* renamed from: b */
        public X509TrustManager f26168b;
    }

    /* renamed from: a */
    public static C4632a m10221a() {
        return m10216a(null, null, null, new InputStream[0]);
    }

    /* renamed from: a */
    public static C4632a m10217a(X509TrustManager x509TrustManager) {
        return m10216a(x509TrustManager, null, null, new InputStream[0]);
    }

    /* renamed from: a */
    public static C4632a m10215a(InputStream... inputStreamArr) {
        return m10216a(null, null, null, inputStreamArr);
    }

    /* renamed from: a */
    public static C4632a m10218a(InputStream inputStream, String str, InputStream... inputStreamArr) {
        return m10216a(null, inputStream, str, inputStreamArr);
    }

    /* renamed from: a */
    public static C4632a m10219a(InputStream inputStream, String str, X509TrustManager x509TrustManager) {
        return m10216a(x509TrustManager, inputStream, str, new InputStream[0]);
    }

    /* renamed from: a */
    private static C4632a m10216a(X509TrustManager x509TrustManager, InputStream inputStream, String str, InputStream... inputStreamArr) {
        C4632a aVar = new C4632a();
        try {
            KeyManager[] a = m10220a(inputStream, str);
            TrustManager[] b = m10213b(inputStreamArr);
            if (x509TrustManager == null) {
                if (b != null) {
                    x509TrustManager = m10214a(b);
                } else {
                    x509TrustManager = f26165a;
                }
            }
            SSLContext instance = SSLContext.getInstance("TLS");
            instance.init(a, new TrustManager[]{x509TrustManager}, null);
            aVar.f26167a = instance.getSocketFactory();
            aVar.f26168b = x509TrustManager;
            return aVar;
        } catch (KeyManagementException e) {
            throw new AssertionError(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    /* renamed from: a */
    private static KeyManager[] m10220a(InputStream inputStream, String str) {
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
            OkLogger.m10135a(e);
            return null;
        }
    }

    /* renamed from: b */
    private static TrustManager[] m10213b(InputStream... inputStreamArr) {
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
                        OkLogger.m10135a(e);
                    }
                }
            }
            TrustManagerFactory instance3 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            instance3.init(instance2);
            return instance3.getTrustManagers();
        } catch (Exception e2) {
            OkLogger.m10135a(e2);
            return null;
        }
    }

    /* renamed from: a */
    private static X509TrustManager m10214a(TrustManager[] trustManagerArr) {
        for (TrustManager trustManager : trustManagerArr) {
            if (trustManager instanceof X509TrustManager) {
                return (X509TrustManager) trustManager;
            }
        }
        return null;
    }
}
