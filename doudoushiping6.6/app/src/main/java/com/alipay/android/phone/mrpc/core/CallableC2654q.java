package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.alipay.sdk.util.C2794j;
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
/* loaded from: classes2.dex */
public final class CallableC2654q implements Callable<C2658u> {

    /* renamed from: e */
    private static final HttpRequestRetryHandler f5203e = new C2635ad();

    /* renamed from: a */
    protected C2649l f5204a;

    /* renamed from: b */
    protected Context f5205b;

    /* renamed from: c */
    protected C2652o f5206c;

    /* renamed from: d */
    String f5207d;

    /* renamed from: f */
    private HttpUriRequest f5208f;

    /* renamed from: i */
    private CookieManager f5211i;

    /* renamed from: j */
    private AbstractHttpEntity f5212j;

    /* renamed from: k */
    private HttpHost f5213k;

    /* renamed from: l */
    private URL f5214l;

    /* renamed from: q */
    private String f5219q;

    /* renamed from: g */
    private HttpContext f5209g = new BasicHttpContext();

    /* renamed from: h */
    private CookieStore f5210h = new BasicCookieStore();

    /* renamed from: m */
    private int f5215m = 0;

    /* renamed from: n */
    private boolean f5216n = false;

    /* renamed from: o */
    private boolean f5217o = false;

    /* renamed from: p */
    private String f5218p = null;

    public CallableC2654q(C2649l lVar, C2652o oVar) {
        this.f5204a = lVar;
        this.f5205b = this.f5204a.f5181a;
        this.f5206c = oVar;
    }

    /* renamed from: a */
    private static long m67128a(String[] strArr) {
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
    private static HttpUrlHeader m67130a(HttpResponse httpResponse) {
        Header[] allHeaders;
        HttpUrlHeader httpUrlHeader = new HttpUrlHeader();
        for (Header header : httpResponse.getAllHeaders()) {
            httpUrlHeader.setHead(header.getName(), header.getValue());
        }
        return httpUrlHeader;
    }

    /* renamed from: a */
    private C2658u m67129a(HttpResponse httpResponse, int i, String str) {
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
                    m67131a(entity, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    this.f5217o = false;
                    this.f5204a.m67149c(System.currentTimeMillis() - currentTimeMillis);
                    this.f5204a.m67154a(byteArray.length);
                    new StringBuilder("res:").append(byteArray.length);
                    C2653p pVar = new C2653p(m67130a(httpResponse), i, str, byteArray);
                    long b = m67126b(httpResponse);
                    Header contentType = httpResponse.getEntity().getContentType();
                    if (contentType != null) {
                        HashMap<String, String> a = m67132a(contentType.getValue());
                        str3 = a.get("charset");
                        str2 = a.get("Content-Type");
                    } else {
                        str2 = null;
                    }
                    pVar.m67112b(str2);
                    pVar.m67135a(str3);
                    pVar.m67136a(System.currentTimeMillis());
                    pVar.m67134b(b);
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
    private static HashMap<String, String> m67132a(String str) {
        String[] split;
        HashMap<String, String> hashMap = new HashMap<>();
        for (String str2 : str.split(C2794j.f5764b)) {
            String[] split2 = str2.indexOf(61) == -1 ? new String[]{"Content-Type", str2} : str2.split("=");
            hashMap.put(split2[0], split2[1]);
        }
        return hashMap;
    }

    /* renamed from: a */
    private void m67131a(HttpEntity httpEntity, OutputStream outputStream) {
        InputStream a = C2636b.m67175a(httpEntity);
        long contentLength = httpEntity.getContentLength();
        try {
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = a.read(bArr);
                    if (read == -1 || this.f5206c.m67114h()) {
                        break;
                    }
                    outputStream.write(bArr, 0, read);
                    if (this.f5206c.m67116f() != null) {
                        int i = (contentLength > 0L ? 1 : (contentLength == 0L ? 0 : -1));
                    }
                }
                outputStream.flush();
            } catch (Exception e) {
                e.getCause();
                throw new IOException("HttpWorker Request Error!" + e.getLocalizedMessage());
            }
        } finally {
            C2655r.m67118a(a);
        }
    }

    /* renamed from: b */
    private static long m67126b(HttpResponse httpResponse) {
        Header firstHeader = httpResponse.getFirstHeader("Cache-Control");
        if (firstHeader != null) {
            String[] split = firstHeader.getValue().split("=");
            if (split.length >= 2) {
                try {
                    return m67128a(split);
                } catch (NumberFormatException unused) {
                }
            }
        }
        Header firstHeader2 = httpResponse.getFirstHeader("Expires");
        if (firstHeader2 != null) {
            return C2636b.m67170b(firstHeader2.getValue()) - System.currentTimeMillis();
        }
        return 0L;
    }

    /* renamed from: b */
    private URI m67127b() {
        String a = this.f5206c.m67148a();
        String str = this.f5207d;
        if (str != null) {
            a = str;
        }
        if (a != null) {
            return new URI(a);
        }
        throw new RuntimeException("url should not be null");
    }

    /* renamed from: c */
    private HttpUriRequest m67125c() {
        HttpUriRequest httpUriRequest = this.f5208f;
        if (httpUriRequest != null) {
            return httpUriRequest;
        }
        if (this.f5212j == null) {
            byte[] b = this.f5206c.m67142b();
            String b2 = this.f5206c.m67141b("gzip");
            if (b != null) {
                if (TextUtils.equals(b2, "true")) {
                    this.f5212j = C2636b.m67171a(b);
                } else {
                    this.f5212j = new ByteArrayEntity(b);
                }
                this.f5212j.setContentType(this.f5206c.m67140c());
            }
        }
        AbstractHttpEntity abstractHttpEntity = this.f5212j;
        if (abstractHttpEntity != null) {
            HttpPost httpPost = new HttpPost(m67127b());
            httpPost.setEntity(abstractHttpEntity);
            this.f5208f = httpPost;
        } else {
            this.f5208f = new HttpGet(m67127b());
        }
        return this.f5208f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0109 A[Catch: Exception -> 0x0262, NullPointerException -> 0x0284, IOException -> 0x02a8, UnknownHostException -> 0x02d2, HttpHostConnectException -> 0x02fe, NoHttpResponseException -> 0x0322, SocketTimeoutException -> 0x034d, ConnectTimeoutException -> 0x0378, ConnectionPoolTimeoutException -> 0x03a2, SSLException -> 0x03cc, SSLPeerUnverifiedException -> 0x03f6, SSLHandshakeException -> 0x0420, URISyntaxException -> 0x044a, HttpException -> 0x0457, TryCatch #10 {NoHttpResponseException -> 0x0322, HttpHostConnectException -> 0x02fe, ConnectionPoolTimeoutException -> 0x03a2, blocks: (B:4:0x0006, B:7:0x0017, B:9:0x001b, B:11:0x001f, B:13:0x0025, B:16:0x002d, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:23:0x0044, B:25:0x004a, B:26:0x0058, B:28:0x00d0, B:30:0x00d6, B:32:0x00e0, B:35:0x00e9, B:37:0x00f5, B:41:0x00ff, B:43:0x0106, B:44:0x0109, B:45:0x0121, B:47:0x0129, B:48:0x0136, B:50:0x015c, B:51:0x0163, B:53:0x0169, B:54:0x016d, B:56:0x0173, B:58:0x017f, B:62:0x01ae, B:63:0x01ca, B:71:0x01e7, B:72:0x0200, B:73:0x0201, B:75:0x0209, B:77:0x020f, B:81:0x021b, B:83:0x021f, B:84:0x0222, B:85:0x022f, B:87:0x0237, B:89:0x0241, B:91:0x0256, B:92:0x0261), top: B:177:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0129 A[Catch: Exception -> 0x0262, NullPointerException -> 0x0284, IOException -> 0x02a8, UnknownHostException -> 0x02d2, HttpHostConnectException -> 0x02fe, NoHttpResponseException -> 0x0322, SocketTimeoutException -> 0x034d, ConnectTimeoutException -> 0x0378, ConnectionPoolTimeoutException -> 0x03a2, SSLException -> 0x03cc, SSLPeerUnverifiedException -> 0x03f6, SSLHandshakeException -> 0x0420, URISyntaxException -> 0x044a, HttpException -> 0x0457, TryCatch #10 {NoHttpResponseException -> 0x0322, HttpHostConnectException -> 0x02fe, ConnectionPoolTimeoutException -> 0x03a2, blocks: (B:4:0x0006, B:7:0x0017, B:9:0x001b, B:11:0x001f, B:13:0x0025, B:16:0x002d, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:23:0x0044, B:25:0x004a, B:26:0x0058, B:28:0x00d0, B:30:0x00d6, B:32:0x00e0, B:35:0x00e9, B:37:0x00f5, B:41:0x00ff, B:43:0x0106, B:44:0x0109, B:45:0x0121, B:47:0x0129, B:48:0x0136, B:50:0x015c, B:51:0x0163, B:53:0x0169, B:54:0x016d, B:56:0x0173, B:58:0x017f, B:62:0x01ae, B:63:0x01ca, B:71:0x01e7, B:72:0x0200, B:73:0x0201, B:75:0x0209, B:77:0x020f, B:81:0x021b, B:83:0x021f, B:84:0x0222, B:85:0x022f, B:87:0x0237, B:89:0x0241, B:91:0x0256, B:92:0x0261), top: B:177:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015c A[Catch: Exception -> 0x0262, NullPointerException -> 0x0284, IOException -> 0x02a8, UnknownHostException -> 0x02d2, HttpHostConnectException -> 0x02fe, NoHttpResponseException -> 0x0322, SocketTimeoutException -> 0x034d, ConnectTimeoutException -> 0x0378, ConnectionPoolTimeoutException -> 0x03a2, SSLException -> 0x03cc, SSLPeerUnverifiedException -> 0x03f6, SSLHandshakeException -> 0x0420, URISyntaxException -> 0x044a, HttpException -> 0x0457, TryCatch #10 {NoHttpResponseException -> 0x0322, HttpHostConnectException -> 0x02fe, ConnectionPoolTimeoutException -> 0x03a2, blocks: (B:4:0x0006, B:7:0x0017, B:9:0x001b, B:11:0x001f, B:13:0x0025, B:16:0x002d, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:23:0x0044, B:25:0x004a, B:26:0x0058, B:28:0x00d0, B:30:0x00d6, B:32:0x00e0, B:35:0x00e9, B:37:0x00f5, B:41:0x00ff, B:43:0x0106, B:44:0x0109, B:45:0x0121, B:47:0x0129, B:48:0x0136, B:50:0x015c, B:51:0x0163, B:53:0x0169, B:54:0x016d, B:56:0x0173, B:58:0x017f, B:62:0x01ae, B:63:0x01ca, B:71:0x01e7, B:72:0x0200, B:73:0x0201, B:75:0x0209, B:77:0x020f, B:81:0x021b, B:83:0x021f, B:84:0x0222, B:85:0x022f, B:87:0x0237, B:89:0x0241, B:91:0x0256, B:92:0x0261), top: B:177:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0169 A[Catch: Exception -> 0x0262, NullPointerException -> 0x0284, IOException -> 0x02a8, UnknownHostException -> 0x02d2, HttpHostConnectException -> 0x02fe, NoHttpResponseException -> 0x0322, SocketTimeoutException -> 0x034d, ConnectTimeoutException -> 0x0378, ConnectionPoolTimeoutException -> 0x03a2, SSLException -> 0x03cc, SSLPeerUnverifiedException -> 0x03f6, SSLHandshakeException -> 0x0420, URISyntaxException -> 0x044a, HttpException -> 0x0457, TryCatch #10 {NoHttpResponseException -> 0x0322, HttpHostConnectException -> 0x02fe, ConnectionPoolTimeoutException -> 0x03a2, blocks: (B:4:0x0006, B:7:0x0017, B:9:0x001b, B:11:0x001f, B:13:0x0025, B:16:0x002d, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:23:0x0044, B:25:0x004a, B:26:0x0058, B:28:0x00d0, B:30:0x00d6, B:32:0x00e0, B:35:0x00e9, B:37:0x00f5, B:41:0x00ff, B:43:0x0106, B:44:0x0109, B:45:0x0121, B:47:0x0129, B:48:0x0136, B:50:0x015c, B:51:0x0163, B:53:0x0169, B:54:0x016d, B:56:0x0173, B:58:0x017f, B:62:0x01ae, B:63:0x01ca, B:71:0x01e7, B:72:0x0200, B:73:0x0201, B:75:0x0209, B:77:0x020f, B:81:0x021b, B:83:0x021f, B:84:0x0222, B:85:0x022f, B:87:0x0237, B:89:0x0241, B:91:0x0256, B:92:0x0261), top: B:177:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01de  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.alipay.android.phone.mrpc.core.C2658u call() {
        /*
            Method dump skipped, instructions count: 1140
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.android.phone.mrpc.core.CallableC2654q.call():com.alipay.android.phone.mrpc.core.u");
    }

    /* renamed from: e */
    private void m67123e() {
        HttpUriRequest httpUriRequest = this.f5208f;
        if (httpUriRequest != null) {
            httpUriRequest.abort();
        }
    }

    /* renamed from: f */
    private String m67122f() {
        if (!TextUtils.isEmpty(this.f5219q)) {
            return this.f5219q;
        }
        this.f5219q = this.f5206c.m67141b("operationType");
        return this.f5219q;
    }

    /* renamed from: g */
    private int m67121g() {
        URL h = m67120h();
        return h.getPort() == -1 ? h.getDefaultPort() : h.getPort();
    }

    /* renamed from: h */
    private URL m67120h() {
        URL url = this.f5214l;
        if (url != null) {
            return url;
        }
        this.f5214l = new URL(this.f5206c.m67148a());
        return this.f5214l;
    }

    /* renamed from: i */
    private CookieManager m67119i() {
        CookieManager cookieManager = this.f5211i;
        if (cookieManager != null) {
            return cookieManager;
        }
        this.f5211i = CookieManager.getInstance();
        return this.f5211i;
    }

    /* renamed from: a */
    public final C2652o m67133a() {
        return this.f5206c;
    }
}
