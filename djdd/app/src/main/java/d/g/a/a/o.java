package d.g.a.a;

import e.a.a.d.c.b;
import java.io.IOException;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.apache.http.HttpVersion;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpProtocolParams;

/* compiled from: MySSLSocketFactory.java */
/* loaded from: classes.dex */
public class o extends SSLSocketFactory {

    /* renamed from: a  reason: collision with root package name */
    SSLContext f9481a = SSLContext.getInstance("TLS");

    /* compiled from: MySSLSocketFactory.java */
    /* loaded from: classes.dex */
    class a implements X509TrustManager {
        a() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return null;
        }
    }

    public o(KeyStore keyStore) throws NoSuchAlgorithmException, KeyManagementException, KeyStoreException, UnrecoverableKeyException {
        super(keyStore);
        this.f9481a.init(null, new TrustManager[]{new a()}, null);
    }

    public static SSLSocketFactory b() {
        try {
            o oVar = new o(c());
            oVar.setHostnameVerifier(SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);
            return oVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return SSLSocketFactory.getSocketFactory();
        }
    }

    public static KeyStore c() {
        Throwable th;
        KeyStore instance;
        KeyStore keyStore = null;
        try {
            instance = KeyStore.getInstance(KeyStore.getDefaultType());
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            instance.load(null, null);
            return instance;
        } catch (Throwable th3) {
            th = th3;
            keyStore = instance;
            th.printStackTrace();
            return keyStore;
        }
    }

    public void a() {
        HttpsURLConnection.setDefaultSSLSocketFactory(this.f9481a.getSocketFactory());
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.LayeredSocketFactory
    public Socket createSocket(Socket socket, String str, int i2, boolean z) throws IOException {
        return this.f9481a.getSocketFactory().createSocket(socket, str, i2, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.security.KeyStore a(java.io.InputStream r3) {
        /*
            r0 = 0
            java.lang.String r1 = "X.509"
            java.security.cert.CertificateFactory r1 = java.security.cert.CertificateFactory.getInstance(r1)     // Catch: all -> 0x001b, CertificateException -> 0x001d
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream     // Catch: all -> 0x001b, CertificateException -> 0x001d
            r2.<init>(r3)     // Catch: all -> 0x001b, CertificateException -> 0x001d
            java.security.cert.Certificate r3 = r1.generateCertificate(r2)     // Catch: CertificateException -> 0x0019, all -> 0x0046
            r2.close()     // Catch: IOException -> 0x0014
            goto L_0x002d
        L_0x0014:
            r1 = move-exception
            r1.printStackTrace()
            goto L_0x002d
        L_0x0019:
            r3 = move-exception
            goto L_0x001f
        L_0x001b:
            r3 = move-exception
            goto L_0x0048
        L_0x001d:
            r3 = move-exception
            r2 = r0
        L_0x001f:
            r3.printStackTrace()     // Catch: all -> 0x0046
            if (r2 == 0) goto L_0x002c
            r2.close()     // Catch: IOException -> 0x0028
            goto L_0x002c
        L_0x0028:
            r3 = move-exception
            r3.printStackTrace()
        L_0x002c:
            r3 = r0
        L_0x002d:
            java.lang.String r1 = java.security.KeyStore.getDefaultType()
            java.security.KeyStore r1 = java.security.KeyStore.getInstance(r1)     // Catch: Exception -> 0x0040
            r1.load(r0, r0)     // Catch: Exception -> 0x003e
            java.lang.String r0 = "ca"
            r1.setCertificateEntry(r0, r3)     // Catch: Exception -> 0x003e
            goto L_0x0045
        L_0x003e:
            r3 = move-exception
            goto L_0x0042
        L_0x0040:
            r3 = move-exception
            r1 = r0
        L_0x0042:
            r3.printStackTrace()
        L_0x0045:
            return r1
        L_0x0046:
            r3 = move-exception
            r0 = r2
        L_0x0048:
            if (r0 == 0) goto L_0x0052
            r0.close()     // Catch: IOException -> 0x004e
            goto L_0x0052
        L_0x004e:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0052:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: d.g.a.a.o.a(java.io.InputStream):java.security.KeyStore");
    }

    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.SocketFactory
    public Socket createSocket() throws IOException {
        return this.f9481a.getSocketFactory().createSocket();
    }

    public static DefaultHttpClient a(KeyStore keyStore) {
        try {
            o oVar = new o(keyStore);
            SchemeRegistry schemeRegistry = new SchemeRegistry();
            schemeRegistry.register(new Scheme(b.SCHEME_HTTP_TAG, PlainSocketFactory.getSocketFactory(), 80));
            schemeRegistry.register(new Scheme(b.SCHEME_HTTPS_TAG, oVar, 443));
            BasicHttpParams basicHttpParams = new BasicHttpParams();
            HttpProtocolParams.setVersion(basicHttpParams, HttpVersion.HTTP_1_1);
            HttpProtocolParams.setContentCharset(basicHttpParams, "UTF-8");
            return new DefaultHttpClient(new ThreadSafeClientConnManager(basicHttpParams, schemeRegistry), basicHttpParams);
        } catch (Exception unused) {
            return new DefaultHttpClient();
        }
    }
}
