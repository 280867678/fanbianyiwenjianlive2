package com.niming.weipa.utils;

import com.liulishuo.filedownloader.n0.d;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* compiled from: MyFileDownloadUrlConnection.java */
/* loaded from: classes2.dex */
public class w implements com.liulishuo.filedownloader.h0.b {

    /* renamed from: c  reason: collision with root package name */
    protected URLConnection f9340c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFileDownloadUrlConnection.java */
    /* loaded from: classes2.dex */
    public static class a implements HostnameVerifier {
        a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* compiled from: MyFileDownloadUrlConnection.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private Proxy f9341a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f9342b;

        /* renamed from: c  reason: collision with root package name */
        private Integer f9343c;

        public b a(Proxy proxy) {
            this.f9341a = proxy;
            return this;
        }

        public b b(int i) {
            this.f9342b = Integer.valueOf(i);
            return this;
        }

        public b a(int i) {
            this.f9343c = Integer.valueOf(i);
            return this;
        }
    }

    /* compiled from: MyFileDownloadUrlConnection.java */
    /* loaded from: classes2.dex */
    public static class c implements d.b {

        /* renamed from: a  reason: collision with root package name */
        private final b f9344a;

        public c() {
            this(null);
        }

        public c(b bVar) {
            this.f9344a = bVar;
        }

        w a(URL url) throws IOException {
            return new w(url, this.f9344a);
        }

        @Override // com.liulishuo.filedownloader.n0.d.b
        public w a(String str) throws IOException {
            return new w(str, this.f9344a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MyFileDownloadUrlConnection.java */
    /* loaded from: classes2.dex */
    public static class d implements X509TrustManager {
        private d() {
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

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    static {
        try {
            g();
            HttpsURLConnection.setDefaultHostnameVerifier(new a());
        } catch (Exception unused) {
        }
    }

    public w(String str, b bVar) throws IOException {
        this(new URL(str), bVar);
    }

    private static void g() throws NoSuchAlgorithmException, KeyManagementException {
        TrustManager[] trustManagerArr = {new d(null)};
        SSLContext instance = SSLContext.getInstance("SSL");
        instance.init(null, trustManagerArr, null);
        HttpsURLConnection.setDefaultSSLSocketFactory(instance.getSocketFactory());
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public void a(String str, String str2) {
        this.f9340c.addRequestProperty(str, str2);
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public boolean a(String str, long j) {
        return false;
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public boolean b(String str) throws ProtocolException {
        URLConnection uRLConnection = this.f9340c;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            return false;
        }
        ((HttpURLConnection) uRLConnection).setRequestMethod(str);
        return true;
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public Map<String, List<String>> c() {
        return this.f9340c.getHeaderFields();
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public int d() throws IOException {
        URLConnection uRLConnection = this.f9340c;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public void e() {
        try {
            this.f9340c.getInputStream().close();
        } catch (IOException unused) {
        }
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public Map<String, List<String>> f() {
        return this.f9340c.getRequestProperties();
    }

    public w(URL url, b bVar) throws IOException {
        if (bVar == null || bVar.f9341a == null) {
            this.f9340c = url.openConnection();
        } else {
            this.f9340c = url.openConnection(bVar.f9341a);
        }
        if (bVar != null) {
            if (bVar.f9342b != null) {
                this.f9340c.setReadTimeout(bVar.f9342b.intValue());
            }
            if (bVar.f9343c != null) {
                this.f9340c.setConnectTimeout(bVar.f9343c.intValue());
            }
        }
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public InputStream a() throws IOException {
        return this.f9340c.getInputStream();
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public String a(String str) {
        return this.f9340c.getHeaderField(str);
    }

    @Override // com.liulishuo.filedownloader.h0.b
    public void b() throws IOException {
        this.f9340c.connect();
    }

    public w(String str) throws IOException {
        this(str, (b) null);
    }
}
