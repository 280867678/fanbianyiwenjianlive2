package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.alipay.sdk.util.C1493g;
import com.lzy.okgo.model.HttpHeaders;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.CookieStore;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.BasicCookieStore;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.HttpContext;

/* renamed from: com.alipay.android.phone.mrpc.core.q */
/* loaded from: classes.dex */
public final class CallableC1357q implements Callable<C1361u> {

    /* renamed from: e */
    private static final HttpRequestRetryHandler f9431e = new C1338ad();

    /* renamed from: a */
    protected C1352l f9432a;

    /* renamed from: b */
    protected Context f9433b;

    /* renamed from: c */
    protected C1355o f9434c;

    /* renamed from: d */
    String f9435d;

    /* renamed from: f */
    private HttpUriRequest f9436f;

    /* renamed from: i */
    private CookieManager f9439i;

    /* renamed from: j */
    private AbstractHttpEntity f9440j;

    /* renamed from: k */
    private HttpHost f9441k;

    /* renamed from: l */
    private URL f9442l;

    /* renamed from: q */
    private String f9447q;

    /* renamed from: g */
    private HttpContext f9437g = new BasicHttpContext();

    /* renamed from: h */
    private CookieStore f9438h = new BasicCookieStore();

    /* renamed from: m */
    private int f9443m = 0;

    /* renamed from: n */
    private boolean f9444n = false;

    /* renamed from: o */
    private boolean f9445o = false;

    /* renamed from: p */
    private String f9446p = null;

    public CallableC1357q(C1352l lVar, C1355o oVar) {
        this.f9432a = lVar;
        this.f9433b = this.f9432a.f9409a;
        this.f9434c = oVar;
    }

    /* renamed from: a */
    private static long m29238a(String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            if ("max-age".equalsIgnoreCase(strArr[i])) {
                int i2 = i + 1;
                if (strArr[i2] != null) {
                    try {
                        return Long.parseLong(strArr[i2]);
                    } catch (Exception unused) {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        return 0L;
    }

    /* renamed from: a */
    private static HttpUrlHeader m29240a(HttpResponse httpResponse) {
        Header[] allHeaders;
        HttpUrlHeader httpUrlHeader = new HttpUrlHeader();
        for (Header header : httpResponse.getAllHeaders()) {
            httpUrlHeader.setHead(header.getName(), header.getValue());
        }
        return httpUrlHeader;
    }

    /* renamed from: a */
    private C1361u m29239a(HttpResponse httpResponse, int i, String str) {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        String str2;
        new StringBuilder("开始handle，handleResponse-1,").append(Thread.currentThread().getId());
        HttpEntity entity = httpResponse.getEntity();
        String str3 = null;
        if (entity != null && httpResponse.getStatusLine().getStatusCode() == 200) {
            new StringBuilder("200，开始处理，handleResponse-2,threadid = ").append(Thread.currentThread().getId());
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    m29241a(entity, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    this.f9445o = false;
                    this.f9432a.m29259c(System.currentTimeMillis() - currentTimeMillis);
                    this.f9432a.m29264a(byteArray.length);
                    new StringBuilder("res:").append(byteArray.length);
                    C1356p pVar = new C1356p(m29240a(httpResponse), i, str, byteArray);
                    long b = m29236b(httpResponse);
                    Header contentType = httpResponse.getEntity().getContentType();
                    if (contentType != null) {
                        HashMap<String, String> a = m29242a(contentType.getValue());
                        str3 = a.get("charset");
                        str2 = a.get(HttpHeaders.HEAD_KEY_CONTENT_TYPE);
                    } else {
                        str2 = null;
                    }
                    pVar.m29222b(str2);
                    pVar.m29245a(str3);
                    pVar.m29246a(System.currentTimeMillis());
                    pVar.m29244b(b);
                    try {
                        byteArrayOutputStream.close();
                        return pVar;
                    } catch (IOException e) {
                        throw new RuntimeException("ArrayOutputStream close error!", e.getCause());
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e2) {
                            throw new RuntimeException("ArrayOutputStream close error!", e2.getCause());
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = null;
            }
        } else if (entity != null) {
            return null;
        } else {
            httpResponse.getStatusLine().getStatusCode();
            return null;
        }
    }

    /* renamed from: a */
    private static HashMap<String, String> m29242a(String str) {
        String[] split;
        HashMap<String, String> hashMap = new HashMap<>();
        for (String str2 : str.split(C1493g.f10006b)) {
            String[] split2 = str2.indexOf(61) == -1 ? new String[]{HttpHeaders.HEAD_KEY_CONTENT_TYPE, str2} : str2.split("=");
            hashMap.put(split2[0], split2[1]);
        }
        return hashMap;
    }

    /* renamed from: a */
    private void m29241a(HttpEntity httpEntity, OutputStream outputStream) {
        InputStream a = C1339b.m29285a(httpEntity);
        long contentLength = httpEntity.getContentLength();
        try {
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = a.read(bArr);
                    if (read == -1 || this.f9434c.m29224h()) {
                        break;
                    }
                    outputStream.write(bArr, 0, read);
                    if (this.f9434c.m29226f() != null) {
                        int i = (contentLength > 0L ? 1 : (contentLength == 0L ? 0 : -1));
                    }
                }
                outputStream.flush();
            } catch (Exception e) {
                e.getCause();
                throw new IOException("HttpWorker Request Error!" + e.getLocalizedMessage());
            }
        } finally {
            C1358r.m29228a(a);
        }
    }

    /* renamed from: b */
    private static long m29236b(HttpResponse httpResponse) {
        Header firstHeader = httpResponse.getFirstHeader(HttpHeaders.HEAD_KEY_CACHE_CONTROL);
        if (firstHeader != null) {
            String[] split = firstHeader.getValue().split("=");
            if (split.length >= 2) {
                try {
                    return m29238a(split);
                } catch (NumberFormatException unused) {
                }
            }
        }
        Header firstHeader2 = httpResponse.getFirstHeader(HttpHeaders.HEAD_KEY_EXPIRES);
        if (firstHeader2 != null) {
            return C1339b.m29280b(firstHeader2.getValue()) - System.currentTimeMillis();
        }
        return 0L;
    }

    /* renamed from: b */
    private URI m29237b() {
        String a = this.f9434c.m29258a();
        String str = this.f9435d;
        if (str != null) {
            a = str;
        }
        if (a != null) {
            return new URI(a);
        }
        throw new RuntimeException("url should not be null");
    }

    /* renamed from: c */
    private HttpUriRequest m29235c() {
        HttpUriRequest httpUriRequest = this.f9436f;
        if (httpUriRequest != null) {
            return httpUriRequest;
        }
        if (this.f9440j == null) {
            byte[] b = this.f9434c.m29252b();
            String b2 = this.f9434c.m29251b("gzip");
            if (b != null) {
                if (TextUtils.equals(b2, "true")) {
                    this.f9440j = C1339b.m29281a(b);
                } else {
                    this.f9440j = new ByteArrayEntity(b);
                }
                this.f9440j.setContentType(this.f9434c.m29250c());
            }
        }
        AbstractHttpEntity abstractHttpEntity = this.f9440j;
        if (abstractHttpEntity != null) {
            HttpPost httpPost = new HttpPost(m29237b());
            httpPost.setEntity(abstractHttpEntity);
            this.f9436f = httpPost;
        } else {
            this.f9436f = new HttpGet(m29237b());
        }
        return this.f9436f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010b A[Catch: Exception -> 0x0264, NullPointerException -> 0x0286, IOException -> 0x02aa, UnknownHostException -> 0x02d4, HttpHostConnectException -> 0x0300, NoHttpResponseException -> 0x0324, SocketTimeoutException -> 0x034f, ConnectTimeoutException -> 0x037a, ConnectionPoolTimeoutException -> 0x03a4, SSLException -> 0x03ce, SSLPeerUnverifiedException -> 0x03f8, SSLHandshakeException -> 0x0422, URISyntaxException -> 0x044c, HttpException -> 0x0459, TryCatch #10 {ConnectionPoolTimeoutException -> 0x03a4, HttpHostConnectException -> 0x0300, NoHttpResponseException -> 0x0324, blocks: (B:3:0x0004, B:6:0x0017, B:8:0x001b, B:10:0x001f, B:12:0x0025, B:15:0x002d, B:17:0x0032, B:19:0x003a, B:21:0x0040, B:22:0x0044, B:24:0x004a, B:25:0x0058, B:27:0x00d2, B:29:0x00d8, B:31:0x00e2, B:34:0x00eb, B:36:0x00f7, B:40:0x0101, B:42:0x0108, B:43:0x010b, B:44:0x0123, B:46:0x012b, B:47:0x0138, B:49:0x015e, B:50:0x0165, B:52:0x016b, B:53:0x016f, B:55:0x0175, B:57:0x0181, B:61:0x01b0, B:62:0x01cc, B:70:0x01e9, B:71:0x0202, B:72:0x0203, B:74:0x020b, B:76:0x0211, B:80:0x021d, B:82:0x0221, B:83:0x0224, B:84:0x0231, B:86:0x0239, B:88:0x0243, B:90:0x0258, B:91:0x0263), top: B:176:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012b A[Catch: Exception -> 0x0264, NullPointerException -> 0x0286, IOException -> 0x02aa, UnknownHostException -> 0x02d4, HttpHostConnectException -> 0x0300, NoHttpResponseException -> 0x0324, SocketTimeoutException -> 0x034f, ConnectTimeoutException -> 0x037a, ConnectionPoolTimeoutException -> 0x03a4, SSLException -> 0x03ce, SSLPeerUnverifiedException -> 0x03f8, SSLHandshakeException -> 0x0422, URISyntaxException -> 0x044c, HttpException -> 0x0459, TryCatch #10 {ConnectionPoolTimeoutException -> 0x03a4, HttpHostConnectException -> 0x0300, NoHttpResponseException -> 0x0324, blocks: (B:3:0x0004, B:6:0x0017, B:8:0x001b, B:10:0x001f, B:12:0x0025, B:15:0x002d, B:17:0x0032, B:19:0x003a, B:21:0x0040, B:22:0x0044, B:24:0x004a, B:25:0x0058, B:27:0x00d2, B:29:0x00d8, B:31:0x00e2, B:34:0x00eb, B:36:0x00f7, B:40:0x0101, B:42:0x0108, B:43:0x010b, B:44:0x0123, B:46:0x012b, B:47:0x0138, B:49:0x015e, B:50:0x0165, B:52:0x016b, B:53:0x016f, B:55:0x0175, B:57:0x0181, B:61:0x01b0, B:62:0x01cc, B:70:0x01e9, B:71:0x0202, B:72:0x0203, B:74:0x020b, B:76:0x0211, B:80:0x021d, B:82:0x0221, B:83:0x0224, B:84:0x0231, B:86:0x0239, B:88:0x0243, B:90:0x0258, B:91:0x0263), top: B:176:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x015e A[Catch: Exception -> 0x0264, NullPointerException -> 0x0286, IOException -> 0x02aa, UnknownHostException -> 0x02d4, HttpHostConnectException -> 0x0300, NoHttpResponseException -> 0x0324, SocketTimeoutException -> 0x034f, ConnectTimeoutException -> 0x037a, ConnectionPoolTimeoutException -> 0x03a4, SSLException -> 0x03ce, SSLPeerUnverifiedException -> 0x03f8, SSLHandshakeException -> 0x0422, URISyntaxException -> 0x044c, HttpException -> 0x0459, TryCatch #10 {ConnectionPoolTimeoutException -> 0x03a4, HttpHostConnectException -> 0x0300, NoHttpResponseException -> 0x0324, blocks: (B:3:0x0004, B:6:0x0017, B:8:0x001b, B:10:0x001f, B:12:0x0025, B:15:0x002d, B:17:0x0032, B:19:0x003a, B:21:0x0040, B:22:0x0044, B:24:0x004a, B:25:0x0058, B:27:0x00d2, B:29:0x00d8, B:31:0x00e2, B:34:0x00eb, B:36:0x00f7, B:40:0x0101, B:42:0x0108, B:43:0x010b, B:44:0x0123, B:46:0x012b, B:47:0x0138, B:49:0x015e, B:50:0x0165, B:52:0x016b, B:53:0x016f, B:55:0x0175, B:57:0x0181, B:61:0x01b0, B:62:0x01cc, B:70:0x01e9, B:71:0x0202, B:72:0x0203, B:74:0x020b, B:76:0x0211, B:80:0x021d, B:82:0x0221, B:83:0x0224, B:84:0x0231, B:86:0x0239, B:88:0x0243, B:90:0x0258, B:91:0x0263), top: B:176:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016b A[Catch: Exception -> 0x0264, NullPointerException -> 0x0286, IOException -> 0x02aa, UnknownHostException -> 0x02d4, HttpHostConnectException -> 0x0300, NoHttpResponseException -> 0x0324, SocketTimeoutException -> 0x034f, ConnectTimeoutException -> 0x037a, ConnectionPoolTimeoutException -> 0x03a4, SSLException -> 0x03ce, SSLPeerUnverifiedException -> 0x03f8, SSLHandshakeException -> 0x0422, URISyntaxException -> 0x044c, HttpException -> 0x0459, TryCatch #10 {ConnectionPoolTimeoutException -> 0x03a4, HttpHostConnectException -> 0x0300, NoHttpResponseException -> 0x0324, blocks: (B:3:0x0004, B:6:0x0017, B:8:0x001b, B:10:0x001f, B:12:0x0025, B:15:0x002d, B:17:0x0032, B:19:0x003a, B:21:0x0040, B:22:0x0044, B:24:0x004a, B:25:0x0058, B:27:0x00d2, B:29:0x00d8, B:31:0x00e2, B:34:0x00eb, B:36:0x00f7, B:40:0x0101, B:42:0x0108, B:43:0x010b, B:44:0x0123, B:46:0x012b, B:47:0x0138, B:49:0x015e, B:50:0x0165, B:52:0x016b, B:53:0x016f, B:55:0x0175, B:57:0x0181, B:61:0x01b0, B:62:0x01cc, B:70:0x01e9, B:71:0x0202, B:72:0x0203, B:74:0x020b, B:76:0x0211, B:80:0x021d, B:82:0x0221, B:83:0x0224, B:84:0x0231, B:86:0x0239, B:88:0x0243, B:90:0x0258, B:91:0x0263), top: B:176:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e0  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.alipay.android.phone.mrpc.core.C1361u call() {
        /*
            Method dump skipped, instructions count: 1140
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.android.phone.mrpc.core.CallableC1357q.call():com.alipay.android.phone.mrpc.core.u");
    }

    /* renamed from: e */
    private void m29233e() {
        HttpUriRequest httpUriRequest = this.f9436f;
        if (httpUriRequest != null) {
            httpUriRequest.abort();
        }
    }

    /* renamed from: f */
    private String m29232f() {
        if (!TextUtils.isEmpty(this.f9447q)) {
            return this.f9447q;
        }
        this.f9447q = this.f9434c.m29251b("operationType");
        return this.f9447q;
    }

    /* renamed from: g */
    private int m29231g() {
        URL h = m29230h();
        return h.getPort() == -1 ? h.getDefaultPort() : h.getPort();
    }

    /* renamed from: h */
    private URL m29230h() {
        URL url = this.f9442l;
        if (url != null) {
            return url;
        }
        this.f9442l = new URL(this.f9434c.m29258a());
        return this.f9442l;
    }

    /* renamed from: i */
    private CookieManager m29229i() {
        CookieManager cookieManager = this.f9439i;
        if (cookieManager != null) {
            return cookieManager;
        }
        this.f9439i = CookieManager.getInstance();
        return this.f9439i;
    }

    /* renamed from: a */
    public final C1355o m29243a() {
        return this.f9434c;
    }
}
