package com.huawei.updatesdk.p353a.p363b.p365b;

import com.huawei.updatesdk.p353a.p354a.p355a.C3482d;
import com.huawei.updatesdk.p353a.p354a.p359c.p361b.C3498b;
import com.huawei.updatesdk.p353a.p363b.p364a.C3504a;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import javax.net.ssl.HttpsURLConnection;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* renamed from: com.huawei.updatesdk.a.b.b.c */
/* loaded from: classes.dex */
public class C3510c {

    /* renamed from: a */
    private static volatile C3510c f16458a;

    /* renamed from: a */
    public static synchronized C3510c m7670a() {
        C3510c cVar;
        synchronized (C3510c.class) {
            if (f16458a == null) {
                f16458a = new C3510c();
            }
            cVar = f16458a;
        }
        return cVar;
    }

    /* renamed from: b */
    private Proxy m7668b() {
        if (C3498b.m7714b(C3504a.m7692a().m7690b())) {
            return C3498b.m7720a();
        }
        return null;
    }

    /* renamed from: a */
    public HttpURLConnection m7669a(String str) throws IOException, CertificateException, NoSuchAlgorithmException, KeyStoreException, KeyManagementException, IllegalAccessException {
        URL url = new URL(str);
        Proxy b = m7668b();
        HttpURLConnection httpURLConnection = (HttpURLConnection) (b == null ? url.openConnection() : url.openConnection(b));
        httpURLConnection.setConnectTimeout(7000);
        httpURLConnection.setReadTimeout(10000);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
        httpURLConnection.setInstanceFollowRedirects(true);
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            httpsURLConnection.setSSLSocketFactory(C3482d.m7782a(C3504a.m7692a().m7690b()));
            httpsURLConnection.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
        }
        return httpURLConnection;
    }
}
