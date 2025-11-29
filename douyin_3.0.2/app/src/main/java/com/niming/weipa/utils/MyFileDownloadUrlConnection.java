package com.niming.weipa.utils;

import com.liulishuo.filedownloader.p244a.FileDownloadConnection;
import com.liulishuo.filedownloader.p250g.FileDownloadHelper;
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

/* renamed from: com.niming.weipa.utils.t */
/* loaded from: classes2.dex */
public class MyFileDownloadUrlConnection implements FileDownloadConnection {

    /* renamed from: c */
    protected URLConnection f29175c;

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: a */
    public boolean mo6384a(String str, long j) {
        return false;
    }

    static {
        try {
            m6376g();
            HttpsURLConnection.setDefaultHostnameVerifier(new HostnameVerifier() { // from class: com.niming.weipa.utils.t.1
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    return true;
                }
            });
        } catch (Exception unused) {
        }
    }

    /* renamed from: g */
    private static void m6376g() throws NoSuchAlgorithmException, KeyManagementException {
        TrustManager[] trustManagerArr = {new C5522c()};
        SSLContext instance = SSLContext.getInstance("SSL");
        instance.init(null, trustManagerArr, null);
        HttpsURLConnection.setDefaultSSLSocketFactory(instance.getSocketFactory());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MyFileDownloadUrlConnection.java */
    /* renamed from: com.niming.weipa.utils.t$c */
    /* loaded from: classes2.dex */
    public static class C5522c implements X509TrustManager {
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

        private C5522c() {
        }
    }

    public MyFileDownloadUrlConnection(String str, C5520a aVar) throws IOException {
        this(new URL(str), aVar);
    }

    public MyFileDownloadUrlConnection(URL url, C5520a aVar) throws IOException {
        if (aVar == null || aVar.f29176a == null) {
            this.f29175c = url.openConnection();
        } else {
            this.f29175c = url.openConnection(aVar.f29176a);
        }
        if (aVar != null) {
            if (aVar.f29177b != null) {
                this.f29175c.setReadTimeout(aVar.f29177b.intValue());
            }
            if (aVar.f29178c != null) {
                this.f29175c.setConnectTimeout(aVar.f29178c.intValue());
            }
        }
    }

    public MyFileDownloadUrlConnection(String str) throws IOException {
        this(str, (C5520a) null);
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: a */
    public void mo6383a(String str, String str2) {
        this.f29175c.addRequestProperty(str, str2);
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: a */
    public InputStream mo6386a() throws IOException {
        return this.f29175c.getInputStream();
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: b */
    public Map<String, List<String>> mo6382b() {
        return this.f29175c.getRequestProperties();
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: c */
    public Map<String, List<String>> mo6380c() {
        return this.f29175c.getHeaderFields();
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: a */
    public String mo6385a(String str) {
        return this.f29175c.getHeaderField(str);
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: b */
    public boolean mo6381b(String str) throws ProtocolException {
        URLConnection uRLConnection = this.f29175c;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            return false;
        }
        ((HttpURLConnection) uRLConnection).setRequestMethod(str);
        return true;
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: d */
    public void mo6379d() throws IOException {
        this.f29175c.connect();
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: e */
    public int mo6378e() throws IOException {
        URLConnection uRLConnection = this.f29175c;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    @Override // com.liulishuo.filedownloader.p244a.FileDownloadConnection
    /* renamed from: f */
    public void mo6377f() {
        try {
            this.f29175c.getInputStream().close();
        } catch (IOException unused) {
        }
    }

    /* compiled from: MyFileDownloadUrlConnection.java */
    /* renamed from: com.niming.weipa.utils.t$b */
    /* loaded from: classes2.dex */
    public static class C5521b implements FileDownloadHelper.AbstractC4427b {

        /* renamed from: a */
        private final C5520a f29179a;

        public C5521b() {
            this(null);
        }

        public C5521b(C5520a aVar) {
            this.f29179a = aVar;
        }

        /* renamed from: a */
        MyFileDownloadUrlConnection m6368a(URL url) throws IOException {
            return new MyFileDownloadUrlConnection(url, this.f29179a);
        }

        /* renamed from: b */
        public MyFileDownloadUrlConnection mo6369a(String str) throws IOException {
            return new MyFileDownloadUrlConnection(str, this.f29179a);
        }
    }

    /* compiled from: MyFileDownloadUrlConnection.java */
    /* renamed from: com.niming.weipa.utils.t$a */
    /* loaded from: classes2.dex */
    public static class C5520a {

        /* renamed from: a */
        private Proxy f29176a;

        /* renamed from: b */
        private Integer f29177b;

        /* renamed from: c */
        private Integer f29178c;

        /* renamed from: a */
        public C5520a m6373a(Proxy proxy) {
            this.f29176a = proxy;
            return this;
        }

        /* renamed from: a */
        public C5520a m6375a(int i) {
            this.f29177b = Integer.valueOf(i);
            return this;
        }

        /* renamed from: b */
        public C5520a m6372b(int i) {
            this.f29178c = Integer.valueOf(i);
            return this;
        }
    }
}
