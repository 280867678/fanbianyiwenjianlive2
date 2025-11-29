package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.qcloud.core.http.HttpConstants;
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
public final class CallableC1797q implements Callable<C1801u> {

    /* renamed from: e */
    private static final HttpRequestRetryHandler f8025e = new C1778ad();

    /* renamed from: a */
    protected C1792l f8026a;

    /* renamed from: b */
    protected Context f8027b;

    /* renamed from: c */
    protected C1795o f8028c;

    /* renamed from: d */
    String f8029d;

    /* renamed from: f */
    private HttpUriRequest f8030f;

    /* renamed from: i */
    private CookieManager f8033i;

    /* renamed from: j */
    private AbstractHttpEntity f8034j;

    /* renamed from: k */
    private HttpHost f8035k;

    /* renamed from: l */
    private URL f8036l;

    /* renamed from: q */
    private String f8041q;

    /* renamed from: g */
    private HttpContext f8031g = new BasicHttpContext();

    /* renamed from: h */
    private CookieStore f8032h = new BasicCookieStore();

    /* renamed from: m */
    private int f8037m = 0;

    /* renamed from: n */
    private boolean f8038n = false;

    /* renamed from: o */
    private boolean f8039o = false;

    /* renamed from: p */
    private String f8040p = null;

    public CallableC1797q(C1792l lVar, C1795o oVar) {
        this.f8026a = lVar;
        this.f8027b = this.f8026a.f8003a;
        this.f8028c = oVar;
    }

    /* renamed from: a */
    private static long m16753a(String[] strArr) {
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
    private static HttpUrlHeader m16755a(HttpResponse httpResponse) {
        Header[] allHeaders;
        HttpUrlHeader httpUrlHeader = new HttpUrlHeader();
        for (Header header : httpResponse.getAllHeaders()) {
            httpUrlHeader.setHead(header.getName(), header.getValue());
        }
        return httpUrlHeader;
    }

    /* renamed from: a */
    private C1801u m16754a(HttpResponse httpResponse, int i, String str) {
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
                    m16756a(entity, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    this.f8039o = false;
                    this.f8026a.m16774c(System.currentTimeMillis() - currentTimeMillis);
                    this.f8026a.m16779a(byteArray.length);
                    new StringBuilder("res:").append(byteArray.length);
                    C1796p pVar = new C1796p(m16755a(httpResponse), i, str, byteArray);
                    long b = m16751b(httpResponse);
                    Header contentType = httpResponse.getEntity().getContentType();
                    if (contentType != null) {
                        HashMap<String, String> a = m16757a(contentType.getValue());
                        str3 = a.get("charset");
                        str2 = a.get(HttpConstants.Header.CONTENT_TYPE);
                    } else {
                        str2 = null;
                    }
                    pVar.m16737b(str2);
                    pVar.m16760a(str3);
                    pVar.m16761a(System.currentTimeMillis());
                    pVar.m16759b(b);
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
    private static HashMap<String, String> m16757a(String str) {
        String[] split;
        HashMap<String, String> hashMap = new HashMap<>();
        for (String str2 : str.split(";")) {
            String[] split2 = str2.indexOf(61) == -1 ? new String[]{HttpConstants.Header.CONTENT_TYPE, str2} : str2.split(ContainerUtils.KEY_VALUE_DELIMITER);
            hashMap.put(split2[0], split2[1]);
        }
        return hashMap;
    }

    /* renamed from: a */
    private void m16756a(HttpEntity httpEntity, OutputStream outputStream) {
        InputStream a = C1779b.m16800a(httpEntity);
        long contentLength = httpEntity.getContentLength();
        try {
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = a.read(bArr);
                    if (read == -1 || this.f8028c.m16739h()) {
                        break;
                    }
                    outputStream.write(bArr, 0, read);
                    if (this.f8028c.m16741f() != null && contentLength > 0) {
                        this.f8028c.m16741f();
                    }
                }
                outputStream.flush();
            } catch (Exception e) {
                e.getCause();
                throw new IOException("HttpWorker Request Error!" + e.getLocalizedMessage());
            }
        } finally {
            C1798r.m16743a(a);
        }
    }

    /* renamed from: b */
    private static long m16751b(HttpResponse httpResponse) {
        Header firstHeader = httpResponse.getFirstHeader(COSRequestHeaderKey.CACHE_CONTROL);
        if (firstHeader != null) {
            String[] split = firstHeader.getValue().split(ContainerUtils.KEY_VALUE_DELIMITER);
            if (split.length >= 2) {
                try {
                    return m16753a(split);
                } catch (NumberFormatException unused) {
                }
            }
        }
        Header firstHeader2 = httpResponse.getFirstHeader(COSRequestHeaderKey.EXPIRES);
        if (firstHeader2 != null) {
            return C1779b.m16795b(firstHeader2.getValue()) - System.currentTimeMillis();
        }
        return 0L;
    }

    /* renamed from: b */
    private URI m16752b() {
        String a = this.f8028c.m16773a();
        String str = this.f8029d;
        if (str != null) {
            a = str;
        }
        if (a != null) {
            return new URI(a);
        }
        throw new RuntimeException("url should not be null");
    }

    /* renamed from: c */
    private HttpUriRequest m16750c() {
        HttpUriRequest httpUriRequest = this.f8030f;
        if (httpUriRequest != null) {
            return httpUriRequest;
        }
        if (this.f8034j == null) {
            byte[] b = this.f8028c.m16767b();
            String b2 = this.f8028c.m16766b("gzip");
            if (b != null) {
                if (TextUtils.equals(b2, "true")) {
                    this.f8034j = C1779b.m16796a(b);
                } else {
                    this.f8034j = new ByteArrayEntity(b);
                }
                this.f8034j.setContentType(this.f8028c.m16765c());
            }
        }
        AbstractHttpEntity abstractHttpEntity = this.f8034j;
        if (abstractHttpEntity != null) {
            HttpPost httpPost = new HttpPost(m16752b());
            httpPost.setEntity(abstractHttpEntity);
            this.f8030f = httpPost;
        } else {
            this.f8030f = new HttpGet(m16752b());
        }
        return this.f8030f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0118 A[Catch: Exception -> 0x0271, NullPointerException -> 0x0298, IOException -> 0x02bc, UnknownHostException -> 0x02eb, HttpHostConnectException -> 0x031c, NoHttpResponseException -> 0x0345, SocketTimeoutException -> 0x0375, ConnectTimeoutException -> 0x03a5, ConnectionPoolTimeoutException -> 0x03d4, SSLException -> 0x0403, SSLPeerUnverifiedException -> 0x0432, SSLHandshakeException -> 0x0461, URISyntaxException -> 0x0490, HttpException -> 0x049d, TryCatch #12 {HttpHostConnectException -> 0x031c, ConnectionPoolTimeoutException -> 0x03d4, NoHttpResponseException -> 0x0345, blocks: (B:3:0x0004, B:6:0x0017, B:8:0x001b, B:10:0x001f, B:12:0x0025, B:15:0x002d, B:17:0x0032, B:19:0x003a, B:20:0x003f, B:22:0x0047, B:24:0x004d, B:25:0x0051, B:27:0x0057, B:28:0x0065, B:30:0x00df, B:32:0x00e5, B:34:0x00ef, B:37:0x00f8, B:39:0x0104, B:43:0x010e, B:45:0x0115, B:46:0x0118, B:47:0x0130, B:49:0x0138, B:50:0x0145, B:52:0x016b, B:53:0x0172, B:55:0x0178, B:56:0x017c, B:58:0x0182, B:60:0x018e, B:64:0x01bd, B:65:0x01d9, B:73:0x01f6, B:74:0x020f, B:75:0x0210, B:77:0x0218, B:79:0x021e, B:83:0x022a, B:85:0x022e, B:86:0x0231, B:87:0x023e, B:89:0x0246, B:91:0x0250, B:93:0x0265, B:94:0x0270), top: B:179:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0138 A[Catch: Exception -> 0x0271, NullPointerException -> 0x0298, IOException -> 0x02bc, UnknownHostException -> 0x02eb, HttpHostConnectException -> 0x031c, NoHttpResponseException -> 0x0345, SocketTimeoutException -> 0x0375, ConnectTimeoutException -> 0x03a5, ConnectionPoolTimeoutException -> 0x03d4, SSLException -> 0x0403, SSLPeerUnverifiedException -> 0x0432, SSLHandshakeException -> 0x0461, URISyntaxException -> 0x0490, HttpException -> 0x049d, TryCatch #12 {HttpHostConnectException -> 0x031c, ConnectionPoolTimeoutException -> 0x03d4, NoHttpResponseException -> 0x0345, blocks: (B:3:0x0004, B:6:0x0017, B:8:0x001b, B:10:0x001f, B:12:0x0025, B:15:0x002d, B:17:0x0032, B:19:0x003a, B:20:0x003f, B:22:0x0047, B:24:0x004d, B:25:0x0051, B:27:0x0057, B:28:0x0065, B:30:0x00df, B:32:0x00e5, B:34:0x00ef, B:37:0x00f8, B:39:0x0104, B:43:0x010e, B:45:0x0115, B:46:0x0118, B:47:0x0130, B:49:0x0138, B:50:0x0145, B:52:0x016b, B:53:0x0172, B:55:0x0178, B:56:0x017c, B:58:0x0182, B:60:0x018e, B:64:0x01bd, B:65:0x01d9, B:73:0x01f6, B:74:0x020f, B:75:0x0210, B:77:0x0218, B:79:0x021e, B:83:0x022a, B:85:0x022e, B:86:0x0231, B:87:0x023e, B:89:0x0246, B:91:0x0250, B:93:0x0265, B:94:0x0270), top: B:179:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016b A[Catch: Exception -> 0x0271, NullPointerException -> 0x0298, IOException -> 0x02bc, UnknownHostException -> 0x02eb, HttpHostConnectException -> 0x031c, NoHttpResponseException -> 0x0345, SocketTimeoutException -> 0x0375, ConnectTimeoutException -> 0x03a5, ConnectionPoolTimeoutException -> 0x03d4, SSLException -> 0x0403, SSLPeerUnverifiedException -> 0x0432, SSLHandshakeException -> 0x0461, URISyntaxException -> 0x0490, HttpException -> 0x049d, TryCatch #12 {HttpHostConnectException -> 0x031c, ConnectionPoolTimeoutException -> 0x03d4, NoHttpResponseException -> 0x0345, blocks: (B:3:0x0004, B:6:0x0017, B:8:0x001b, B:10:0x001f, B:12:0x0025, B:15:0x002d, B:17:0x0032, B:19:0x003a, B:20:0x003f, B:22:0x0047, B:24:0x004d, B:25:0x0051, B:27:0x0057, B:28:0x0065, B:30:0x00df, B:32:0x00e5, B:34:0x00ef, B:37:0x00f8, B:39:0x0104, B:43:0x010e, B:45:0x0115, B:46:0x0118, B:47:0x0130, B:49:0x0138, B:50:0x0145, B:52:0x016b, B:53:0x0172, B:55:0x0178, B:56:0x017c, B:58:0x0182, B:60:0x018e, B:64:0x01bd, B:65:0x01d9, B:73:0x01f6, B:74:0x020f, B:75:0x0210, B:77:0x0218, B:79:0x021e, B:83:0x022a, B:85:0x022e, B:86:0x0231, B:87:0x023e, B:89:0x0246, B:91:0x0250, B:93:0x0265, B:94:0x0270), top: B:179:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0178 A[Catch: Exception -> 0x0271, NullPointerException -> 0x0298, IOException -> 0x02bc, UnknownHostException -> 0x02eb, HttpHostConnectException -> 0x031c, NoHttpResponseException -> 0x0345, SocketTimeoutException -> 0x0375, ConnectTimeoutException -> 0x03a5, ConnectionPoolTimeoutException -> 0x03d4, SSLException -> 0x0403, SSLPeerUnverifiedException -> 0x0432, SSLHandshakeException -> 0x0461, URISyntaxException -> 0x0490, HttpException -> 0x049d, TryCatch #12 {HttpHostConnectException -> 0x031c, ConnectionPoolTimeoutException -> 0x03d4, NoHttpResponseException -> 0x0345, blocks: (B:3:0x0004, B:6:0x0017, B:8:0x001b, B:10:0x001f, B:12:0x0025, B:15:0x002d, B:17:0x0032, B:19:0x003a, B:20:0x003f, B:22:0x0047, B:24:0x004d, B:25:0x0051, B:27:0x0057, B:28:0x0065, B:30:0x00df, B:32:0x00e5, B:34:0x00ef, B:37:0x00f8, B:39:0x0104, B:43:0x010e, B:45:0x0115, B:46:0x0118, B:47:0x0130, B:49:0x0138, B:50:0x0145, B:52:0x016b, B:53:0x0172, B:55:0x0178, B:56:0x017c, B:58:0x0182, B:60:0x018e, B:64:0x01bd, B:65:0x01d9, B:73:0x01f6, B:74:0x020f, B:75:0x0210, B:77:0x0218, B:79:0x021e, B:83:0x022a, B:85:0x022e, B:86:0x0231, B:87:0x023e, B:89:0x0246, B:91:0x0250, B:93:0x0265, B:94:0x0270), top: B:179:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ed  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.alipay.android.phone.mrpc.core.C1801u call() {
        /*
            Method dump skipped, instructions count: 1213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.android.phone.mrpc.core.CallableC1797q.call():com.alipay.android.phone.mrpc.core.u");
    }

    /* renamed from: e */
    private void m16748e() {
        HttpUriRequest httpUriRequest = this.f8030f;
        if (httpUriRequest != null) {
            httpUriRequest.abort();
        }
    }

    /* renamed from: f */
    private String m16747f() {
        if (!TextUtils.isEmpty(this.f8041q)) {
            return this.f8041q;
        }
        this.f8041q = this.f8028c.m16766b("operationType");
        return this.f8041q;
    }

    /* renamed from: g */
    private int m16746g() {
        URL h = m16745h();
        return h.getPort() == -1 ? h.getDefaultPort() : h.getPort();
    }

    /* renamed from: h */
    private URL m16745h() {
        URL url = this.f8036l;
        if (url != null) {
            return url;
        }
        this.f8036l = new URL(this.f8028c.m16773a());
        return this.f8036l;
    }

    /* renamed from: i */
    private CookieManager m16744i() {
        CookieManager cookieManager = this.f8033i;
        if (cookieManager != null) {
            return cookieManager;
        }
        this.f8033i = CookieManager.getInstance();
        return this.f8033i;
    }

    /* renamed from: a */
    public final C1795o m16758a() {
        return this.f8028c;
    }
}
