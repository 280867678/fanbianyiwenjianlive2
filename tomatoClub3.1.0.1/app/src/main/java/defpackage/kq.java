package defpackage;

import android.annotation.SuppressLint;
import cn.jiguang.api.utils.ByteBufferUtils;
import com.zzhoujay.richtext.exceptions.HttpResponseCodeException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* compiled from: DefaultImageDownloader.java */
/* renamed from: kq  reason: default package */
/* loaded from: classes2.dex */
public class kq implements nq {
    public static final String a = "kq";
    private static SSLContext b;
    private static HostnameVerifier c = new a();

    /* compiled from: DefaultImageDownloader.java */
    /* renamed from: kq$a */
    /* loaded from: classes2.dex */
    static class a implements HostnameVerifier {
        a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        @SuppressLint({"BadHostnameVerifier"})
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* compiled from: DefaultImageDownloader.java */
    /* renamed from: kq$b */
    /* loaded from: classes2.dex */
    static class b implements X509TrustManager {
        b() {
        }

        @Override // javax.net.ssl.X509TrustManager
        @SuppressLint({"TrustAllX509TrustManager"})
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        @SuppressLint({"TrustAllX509TrustManager"})
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    /* compiled from: DefaultImageDownloader.java */
    /* renamed from: kq$c */
    /* loaded from: classes2.dex */
    private static class c implements gp {
        private final String a;
        private HttpURLConnection b;
        private InputStream c;

        /* synthetic */ c(String str, a aVar) {
            this(str);
        }

        @Override // defpackage.gp
        public InputStream a() throws IOException {
            this.b = (HttpURLConnection) new URL(this.a).openConnection();
            this.b.setConnectTimeout(ByteBufferUtils.ERROR_CODE);
            this.b.setDoInput(true);
            this.b.addRequestProperty("Connection", "Keep-Alive");
            HttpURLConnection httpURLConnection = this.b;
            if (httpURLConnection instanceof HttpsURLConnection) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
                httpsURLConnection.setHostnameVerifier(kq.c);
                httpsURLConnection.setSSLSocketFactory(kq.b.getSocketFactory());
            }
            this.b.connect();
            int responseCode = this.b.getResponseCode();
            if (responseCode == 200) {
                this.c = this.b.getInputStream();
                return this.c;
            }
            throw new HttpResponseCodeException(responseCode);
        }

        @Override // defpackage.ip
        public void close() throws IOException {
            InputStream inputStream = this.c;
            if (inputStream != null) {
                inputStream.close();
            }
            HttpURLConnection httpURLConnection = this.b;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }

        private c(String str) {
            this.a = str;
        }
    }

    static {
        b bVar = new b();
        try {
            b = SSLContext.getInstance("SSL");
            b.init(null, new TrustManager[]{bVar}, new SecureRandom());
        } catch (KeyManagementException | NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.nq
    public gp a(String str) throws IOException {
        return new c(str, null);
    }
}
