package com.niming.weipa.utils;

import com.liulishuo.filedownloader.p268a.FileDownloadConnection;
import com.liulishuo.filedownloader.p274g.FileDownloadHelper;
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

/* renamed from: com.niming.weipa.utils.w */
/* loaded from: classes2.dex */
public class MyFileDownloadUrlConnection implements FileDownloadConnection {

    /* renamed from: c */
    protected URLConnection f32704c;

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: a */
    public boolean mo6421a(String str, long j) {
        return false;
    }

    static {
        try {
            m6413g();
            HttpsURLConnection.setDefaultHostnameVerifier(new HostnameVerifier() { // from class: com.niming.weipa.utils.w.1
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    return true;
                }
            });
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    private static void m6413g() throws NoSuchAlgorithmException, KeyManagementException {
        TrustManager[] trustManagerArr = {new C6566c()};
        SSLContext instance = SSLContext.getInstance("SSL");
        instance.init(null, trustManagerArr, null);
        HttpsURLConnection.setDefaultSSLSocketFactory(instance.getSocketFactory());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MyFileDownloadUrlConnection.java */
    /* renamed from: com.niming.weipa.utils.w$c */
    /* loaded from: classes2.dex */
    public static class C6566c implements X509TrustManager {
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

        private C6566c() {
        }
    }

    public MyFileDownloadUrlConnection(String str, C6564a aVar) throws IOException {
        this(new URL(str), aVar);
    }

    public MyFileDownloadUrlConnection(URL url, C6564a aVar) throws IOException {
        if (aVar == null || aVar.f32705a == null) {
            this.f32704c = url.openConnection();
        } else {
            this.f32704c = url.openConnection(aVar.f32705a);
        }
        if (aVar != null) {
            if (aVar.f32706b != null) {
                this.f32704c.setReadTimeout(aVar.f32706b.intValue());
            }
            if (aVar.f32707c != null) {
                this.f32704c.setConnectTimeout(aVar.f32707c.intValue());
            }
        }
    }

    public MyFileDownloadUrlConnection(String str) throws IOException {
        this(str, (C6564a) null);
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: a */
    public void mo6420a(String str, String str2) {
        this.f32704c.addRequestProperty(str, str2);
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: a */
    public InputStream mo6423a() throws IOException {
        return this.f32704c.getInputStream();
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: b */
    public Map<String, List<String>> mo6419b() {
        return this.f32704c.getRequestProperties();
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: c */
    public Map<String, List<String>> mo6417c() {
        return this.f32704c.getHeaderFields();
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: a */
    public String mo6422a(String str) {
        return this.f32704c.getHeaderField(str);
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: b */
    public boolean mo6418b(String str) throws ProtocolException {
        URLConnection uRLConnection = this.f32704c;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            return false;
        }
        ((HttpURLConnection) uRLConnection).setRequestMethod(str);
        return true;
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: d */
    public void mo6416d() throws IOException {
        this.f32704c.connect();
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: e */
    public int mo6415e() throws IOException {
        URLConnection uRLConnection = this.f32704c;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    @Override // com.liulishuo.filedownloader.p268a.FileDownloadConnection
    /* renamed from: f */
    public void mo6414f() {
        try {
            this.f32704c.getInputStream().close();
        } catch (IOException unused) {
        }
    }

    /* compiled from: MyFileDownloadUrlConnection.java */
    /* renamed from: com.niming.weipa.utils.w$b */
    /* loaded from: classes2.dex */
    public static class C6565b implements FileDownloadHelper.AbstractC4816b {

        /* renamed from: a */
        private final C6564a f32708a;

        public C6565b() {
            this(null);
        }

        public C6565b(C6564a aVar) {
            this.f32708a = aVar;
        }

        /* renamed from: a */
        MyFileDownloadUrlConnection m6405a(URL url) throws IOException {
            return new MyFileDownloadUrlConnection(url, this.f32708a);
        }

        /* renamed from: b */
        public MyFileDownloadUrlConnection mo6406a(String str) throws IOException {
            return new MyFileDownloadUrlConnection(str, this.f32708a);
        }
    }

    /* compiled from: MyFileDownloadUrlConnection.java */
    /* renamed from: com.niming.weipa.utils.w$a */
    /* loaded from: classes2.dex */
    public static class C6564a {

        /* renamed from: a */
        private Proxy f32705a;

        /* renamed from: b */
        private Integer f32706b;

        /* renamed from: c */
        private Integer f32707c;

        /* renamed from: a */
        public C6564a m6410a(Proxy proxy) {
            this.f32705a = proxy;
            return this;
        }

        /* renamed from: a */
        public C6564a m6412a(int i) {
            this.f32706b = Integer.valueOf(i);
            return this;
        }

        /* renamed from: b */
        public C6564a m6409b(int i) {
            this.f32707c = Integer.valueOf(i);
            return this;
        }
    }
}
