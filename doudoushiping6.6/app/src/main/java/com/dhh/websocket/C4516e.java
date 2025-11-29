package com.dhh.websocket;

import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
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

/* renamed from: com.dhh.websocket.e */
/* loaded from: classes2.dex */
public class C4516e {

    /* renamed from: com.dhh.websocket.e$b */
    /* loaded from: classes2.dex */
    public static class C4519b {

        /* renamed from: a */
        public SSLSocketFactory f13173a;

        /* renamed from: b */
        public X509TrustManager f13174b;
    }

    /* renamed from: a */
    public static C4519b m55487a(InputStream[] inputStreamArr, InputStream inputStream, String str) {
        X509TrustManager x509TrustManager;
        C4519b bVar = new C4519b();
        try {
            TrustManager[] a = m55488a(inputStreamArr);
            KeyManager[] a2 = m55489a(inputStream, str);
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            if (a != null) {
                x509TrustManager = new C4518a(m55485b(a));
            } else {
                x509TrustManager = new C4521d();
            }
            sSLContext.init(a2, new TrustManager[]{x509TrustManager}, null);
            bVar.f13173a = sSLContext.getSocketFactory();
            bVar.f13174b = x509TrustManager;
            return bVar;
        } catch (Exception e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: com.dhh.websocket.e$c */
    /* loaded from: classes2.dex */
    private class C4520c implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }

        private C4520c() {
        }
    }

    /* renamed from: com.dhh.websocket.e$d */
    /* loaded from: classes2.dex */
    private static class C4521d implements X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        private C4521d() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    /* renamed from: a */
    private static TrustManager[] m55488a(InputStream... inputStreamArr) {
        if (inputStreamArr != null && inputStreamArr.length > 0) {
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
                keyStore.load(null);
                int i = 0;
                for (InputStream inputStream : inputStreamArr) {
                    i++;
                    keyStore.setCertificateEntry(Integer.toString(i), certificateFactory.generateCertificate(inputStream));
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                }
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init(keyStore);
                return trustManagerFactory.getTrustManagers();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: a */
    private static KeyManager[] m55489a(InputStream inputStream, String str) {
        if (!(inputStream == null || str == null)) {
            try {
                KeyStore keyStore = KeyStore.getInstance("BKS");
                keyStore.load(inputStream, str.toCharArray());
                KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
                keyManagerFactory.init(keyStore, str.toCharArray());
                return keyManagerFactory.getKeyManagers();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static X509TrustManager m55485b(TrustManager[] trustManagerArr) {
        for (TrustManager trustManager : trustManagerArr) {
            if (trustManager instanceof X509TrustManager) {
                return (X509TrustManager) trustManager;
            }
        }
        return null;
    }

    /* renamed from: com.dhh.websocket.e$a */
    /* loaded from: classes2.dex */
    private static class C4518a implements X509TrustManager {

        /* renamed from: a */
        private X509TrustManager f13171a;

        /* renamed from: b */
        private X509TrustManager f13172b;

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        public C4518a(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyStoreException {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            this.f13171a = C4516e.m55485b(trustManagerFactory.getTrustManagers());
            this.f13172b = x509TrustManager;
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            try {
                this.f13171a.checkServerTrusted(x509CertificateArr, str);
            } catch (CertificateException unused) {
                this.f13172b.checkServerTrusted(x509CertificateArr, str);
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }
}
