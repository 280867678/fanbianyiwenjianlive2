package c.f.a.h;

import c.f.a.i.d;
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

/* compiled from: HttpsUtils.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static X509TrustManager f2822a = new C0102a();

    /* renamed from: b  reason: collision with root package name */
    public static HostnameVerifier f2823b = new b();

    /* compiled from: HttpsUtils.java */
    /* renamed from: c.f.a.h.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    static class C0102a implements X509TrustManager {
        C0102a() {
        }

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
    }

    /* compiled from: HttpsUtils.java */
    /* loaded from: classes2.dex */
    static class b implements HostnameVerifier {
        b() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* compiled from: HttpsUtils.java */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public SSLSocketFactory f2824a;

        /* renamed from: b  reason: collision with root package name */
        public X509TrustManager f2825b;
    }

    public static c a() {
        return a(null, null, null, new InputStream[0]);
    }

    private static TrustManager[] b(InputStream... inputStreamArr) {
        if (inputStreamArr != null && inputStreamArr.length > 0) {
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
                            d.a(e);
                        }
                    }
                }
                TrustManagerFactory instance3 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                instance3.init(instance2);
                return instance3.getTrustManagers();
            } catch (Exception e2) {
                d.a(e2);
            }
        }
        return null;
    }

    public static c a(X509TrustManager x509TrustManager) {
        return a(x509TrustManager, null, null, new InputStream[0]);
    }

    public static c a(InputStream... inputStreamArr) {
        return a(null, null, null, inputStreamArr);
    }

    public static c a(InputStream inputStream, String str, InputStream... inputStreamArr) {
        return a(null, inputStream, str, inputStreamArr);
    }

    public static c a(InputStream inputStream, String str, X509TrustManager x509TrustManager) {
        return a(x509TrustManager, inputStream, str, new InputStream[0]);
    }

    private static c a(X509TrustManager x509TrustManager, InputStream inputStream, String str, InputStream... inputStreamArr) {
        c cVar = new c();
        try {
            KeyManager[] a2 = a(inputStream, str);
            TrustManager[] b2 = b(inputStreamArr);
            if (x509TrustManager == null) {
                if (b2 != null) {
                    x509TrustManager = a(b2);
                } else {
                    x509TrustManager = f2822a;
                }
            }
            SSLContext instance = SSLContext.getInstance("TLS");
            instance.init(a2, new TrustManager[]{x509TrustManager}, null);
            cVar.f2824a = instance.getSocketFactory();
            cVar.f2825b = x509TrustManager;
            return cVar;
        } catch (KeyManagementException e) {
            throw new AssertionError(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    private static KeyManager[] a(InputStream inputStream, String str) {
        if (!(inputStream == null || str == null)) {
            try {
                KeyStore instance = KeyStore.getInstance("BKS");
                instance.load(inputStream, str.toCharArray());
                KeyManagerFactory instance2 = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
                instance2.init(instance, str.toCharArray());
                return instance2.getKeyManagers();
            } catch (Exception e) {
                d.a(e);
            }
        }
        return null;
    }

    private static X509TrustManager a(TrustManager[] trustManagerArr) {
        for (TrustManager trustManager : trustManagerArr) {
            if (trustManager instanceof X509TrustManager) {
                return (X509TrustManager) trustManager;
            }
        }
        return null;
    }
}
