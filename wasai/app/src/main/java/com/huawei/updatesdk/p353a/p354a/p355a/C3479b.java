package com.huawei.updatesdk.p353a.p354a.p355a;

import android.content.Context;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p354a.p359c.AbstractC3500d;
import com.huawei.updatesdk.p353a.p354a.p359c.C3490b;
import com.huawei.updatesdk.p353a.p354a.p359c.p361b.C3498b;
import com.huawei.updatesdk.service.p377f.C3552a;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.qcloud.core.http.HttpConstants;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* renamed from: com.huawei.updatesdk.a.a.a.b */
/* loaded from: classes.dex */
public class C3479b {

    /* renamed from: a */
    private HttpURLConnection f16397a = null;

    /* renamed from: com.huawei.updatesdk.a.a.a.b$a */
    /* loaded from: classes.dex */
    public static class C3480a {

        /* renamed from: a */
        private String f16398a;

        /* renamed from: b */
        private int f16399b;

        /* renamed from: a */
        public String m7793a() {
            return (String) C3552a.m7476a(this.f16398a);
        }

        /* renamed from: b */
        public int m7790b() {
            return ((Integer) C3552a.m7476a(Integer.valueOf(this.f16399b))).intValue();
        }
    }

    /* renamed from: a */
    private HttpURLConnection m7796a(String str, Context context) throws IOException, CertificateException, NoSuchAlgorithmException, KeyStoreException, KeyManagementException, IllegalAccessException {
        HttpsURLConnection httpsURLConnection;
        URL url = new URL(str);
        Proxy d = C3498b.m7712d(context);
        if (HttpConstants.Scheme.HTTPS.equals(url.getProtocol())) {
            httpsURLConnection = (HttpsURLConnection) (d == null ? url.openConnection() : url.openConnection(d));
            HttpsURLConnection httpsURLConnection2 = httpsURLConnection;
            httpsURLConnection2.setSSLSocketFactory(C3482d.m7782a(context));
            httpsURLConnection2.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
        } else {
            httpsURLConnection = null;
        }
        return "http".equals(url.getProtocol()) ? (HttpURLConnection) url.openConnection() : httpsURLConnection;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.DataOutputStream] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* renamed from: a */
    private byte[] m7794a(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream;
        IOException e;
        DataOutputStream dataOutputStream;
        DataOutputStream dataOutputStream2 = 0;
        try {
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        dataOutputStream = new DataOutputStream(new GZIPOutputStream(byteArrayOutputStream, bArr.length));
                        dataOutputStream2 = 0;
                    } catch (IOException e2) {
                        e = e2;
                    }
                } catch (IOException e3) {
                    e = e3;
                    byteArrayOutputStream = null;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e4) {
            dataOutputStream2 = "HttpsUtil";
            C3484a.m7780a(dataOutputStream2, "gzip error!", e4);
        }
        try {
            dataOutputStream.write(bArr, 0, bArr.length);
            dataOutputStream.flush();
            dataOutputStream.close();
        } catch (IOException e5) {
            e = e5;
            dataOutputStream2 = dataOutputStream;
            C3484a.m7780a("HttpsUtil", "gzip error!", e);
            if (dataOutputStream2 != 0) {
                dataOutputStream2.close();
                dataOutputStream2 = dataOutputStream2;
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            dataOutputStream2 = dataOutputStream;
            if (dataOutputStream2 != null) {
                try {
                    dataOutputStream2.close();
                } catch (IOException e6) {
                    C3484a.m7780a("HttpsUtil", "gzip error!", e6);
                }
            }
            throw th;
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public C3480a m7795a(String str, String str2, String str3, String str4, Context context) throws IOException, CertificateException, IllegalAccessException, NoSuchAlgorithmException, KeyStoreException, KeyManagementException {
        Throwable th;
        HttpURLConnection httpURLConnection;
        C3480a aVar = new C3480a();
        BufferedInputStream bufferedInputStream = null;
        try {
            httpURLConnection = m7796a(str, context);
            if (httpURLConnection == null) {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                AbstractC3500d.m7708a((Closeable) null);
                AbstractC3500d.m7708a((Closeable) null);
                return aVar;
            }
            try {
                this.f16397a = httpURLConnection;
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setConnectTimeout(GLMapStaticValue.TMC_REFRESH_TIMELIMIT);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty(HttpConstants.Header.CONTENT_TYPE, "application/x-gzip");
                httpURLConnection.setRequestProperty(COSRequestHeaderKey.CONTENT_ENCODING, "gzip");
                httpURLConnection.setRequestProperty(HttpConstants.Header.CONNECTION, "Keep-Alive");
                httpURLConnection.setRequestProperty(HttpConstants.Header.USER_AGENT, str4);
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                try {
                    dataOutputStream.write(m7794a(str2.getBytes(str3)));
                    dataOutputStream.flush();
                    int responseCode = httpURLConnection.getResponseCode();
                    aVar.f16399b = responseCode;
                    bufferedInputStream = responseCode == 200 ? new BufferedInputStream(httpURLConnection.getInputStream()) : new BufferedInputStream(httpURLConnection.getErrorStream());
                    C3490b bVar = new C3490b();
                    byte[] b = C3478a.m7800a().m7798b();
                    while (true) {
                        int read = bufferedInputStream.read(b);
                        if (read == -1) {
                            break;
                        }
                        bVar.m7741a(b, read);
                    }
                    C3478a.m7800a().m7799a(b);
                    aVar.f16398a = bVar.m7743a();
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    AbstractC3500d.m7708a(dataOutputStream);
                    AbstractC3500d.m7708a(bufferedInputStream);
                    return aVar;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = dataOutputStream;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    AbstractC3500d.m7708a(bufferedInputStream);
                    AbstractC3500d.m7708a(bufferedInputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
            bufferedInputStream = null;
        }
    }

    /* renamed from: a */
    public void m7797a() {
        HttpURLConnection httpURLConnection = this.f16397a;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }
}
