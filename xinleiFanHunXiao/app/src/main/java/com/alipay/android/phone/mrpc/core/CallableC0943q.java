package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.alipay.sdk.util.C1047i;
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
import org.eclipse.jetty.http.HttpHeaderValues;

/* renamed from: com.alipay.android.phone.mrpc.core.q */
/* loaded from: classes.dex */
public final class CallableC0943q implements Callable<C0947u> {

    /* renamed from: e */
    private static final HttpRequestRetryHandler f156e = new C0924ad();

    /* renamed from: a */
    protected C0938l f157a;

    /* renamed from: b */
    protected Context f158b;

    /* renamed from: c */
    protected C0941o f159c;

    /* renamed from: d */
    String f160d;

    /* renamed from: f */
    private HttpUriRequest f161f;

    /* renamed from: i */
    private CookieManager f164i;

    /* renamed from: j */
    private AbstractHttpEntity f165j;

    /* renamed from: k */
    private HttpHost f166k;

    /* renamed from: l */
    private URL f167l;

    /* renamed from: q */
    private String f172q;

    /* renamed from: g */
    private HttpContext f162g = new BasicHttpContext();

    /* renamed from: h */
    private CookieStore f163h = new BasicCookieStore();

    /* renamed from: m */
    private int f168m = 0;

    /* renamed from: n */
    private boolean f169n = false;

    /* renamed from: o */
    private boolean f170o = false;

    /* renamed from: p */
    private String f171p = null;

    public CallableC0943q(C0938l lVar, C0941o oVar) {
        this.f157a = lVar;
        this.f158b = this.f157a.f134a;
        this.f159c = oVar;
    }

    /* renamed from: a */
    private static long m2561a(String[] strArr) {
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
    private static HttpUrlHeader m2563a(HttpResponse httpResponse) {
        Header[] allHeaders;
        HttpUrlHeader httpUrlHeader = new HttpUrlHeader();
        for (Header header : httpResponse.getAllHeaders()) {
            httpUrlHeader.setHead(header.getName(), header.getValue());
        }
        return httpUrlHeader;
    }

    /* renamed from: a */
    private C0947u m2562a(HttpResponse httpResponse, int i, String str) {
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
                    m2564a(entity, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    this.f170o = false;
                    this.f157a.m2582c(System.currentTimeMillis() - currentTimeMillis);
                    this.f157a.m2587a(byteArray.length);
                    new StringBuilder("res:").append(byteArray.length);
                    C0942p pVar = new C0942p(m2563a(httpResponse), i, str, byteArray);
                    long b = m2559b(httpResponse);
                    Header contentType = httpResponse.getEntity().getContentType();
                    if (contentType != null) {
                        HashMap<String, String> a = m2565a(contentType.getValue());
                        str3 = a.get("charset");
                        str2 = a.get("Content-Type");
                    } else {
                        str2 = null;
                    }
                    pVar.m2545b(str2);
                    pVar.m2568a(str3);
                    pVar.m2569a(System.currentTimeMillis());
                    pVar.m2567b(b);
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
    private static HashMap<String, String> m2565a(String str) {
        String[] split;
        HashMap<String, String> hashMap = new HashMap<>();
        for (String str2 : str.split(C1047i.f649b)) {
            String[] split2 = str2.indexOf(61) == -1 ? new String[]{"Content-Type", str2} : str2.split("=");
            hashMap.put(split2[0], split2[1]);
        }
        return hashMap;
    }

    /* renamed from: a */
    private void m2564a(HttpEntity httpEntity, OutputStream outputStream) {
        InputStream a = C0925b.m2608a(httpEntity);
        long contentLength = httpEntity.getContentLength();
        try {
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = a.read(bArr);
                    if (read == -1 || this.f159c.m2547h()) {
                        break;
                    }
                    outputStream.write(bArr, 0, read);
                    if (this.f159c.m2549f() != null) {
                        int i = (contentLength > 0L ? 1 : (contentLength == 0L ? 0 : -1));
                    }
                }
                outputStream.flush();
            } catch (Exception e) {
                e.getCause();
                throw new IOException("HttpWorker Request Error!" + e.getLocalizedMessage());
            }
        } finally {
            C0944r.m2551a(a);
        }
    }

    /* renamed from: b */
    private static long m2559b(HttpResponse httpResponse) {
        Header firstHeader = httpResponse.getFirstHeader("Cache-Control");
        if (firstHeader != null) {
            String[] split = firstHeader.getValue().split("=");
            if (split.length >= 2) {
                try {
                    return m2561a(split);
                } catch (NumberFormatException unused) {
                }
            }
        }
        Header firstHeader2 = httpResponse.getFirstHeader("Expires");
        if (firstHeader2 != null) {
            return C0925b.m2603b(firstHeader2.getValue()) - System.currentTimeMillis();
        }
        return 0L;
    }

    /* renamed from: b */
    private URI m2560b() {
        String a = this.f159c.m2581a();
        String str = this.f160d;
        if (str != null) {
            a = str;
        }
        if (a != null) {
            return new URI(a);
        }
        throw new RuntimeException("url should not be null");
    }

    /* renamed from: c */
    private HttpUriRequest m2558c() {
        HttpUriRequest httpUriRequest = this.f161f;
        if (httpUriRequest != null) {
            return httpUriRequest;
        }
        if (this.f165j == null) {
            byte[] b = this.f159c.m2575b();
            String b2 = this.f159c.m2574b(HttpHeaderValues.GZIP);
            if (b != null) {
                if (TextUtils.equals(b2, "true")) {
                    this.f165j = C0925b.m2604a(b);
                } else {
                    this.f165j = new ByteArrayEntity(b);
                }
                this.f165j.setContentType(this.f159c.m2573c());
            }
        }
        AbstractHttpEntity abstractHttpEntity = this.f165j;
        if (abstractHttpEntity != null) {
            HttpPost httpPost = new HttpPost(m2560b());
            httpPost.setEntity(abstractHttpEntity);
            this.f161f = httpPost;
        } else {
            this.f161f = new HttpGet(m2560b());
        }
        return this.f161f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0109 A[Catch: Exception -> 0x0262, NullPointerException -> 0x0284, IOException -> 0x02a8, UnknownHostException -> 0x02d2, HttpHostConnectException -> 0x02fe, NoHttpResponseException -> 0x0322, SocketTimeoutException -> 0x034d, ConnectTimeoutException -> 0x0378, ConnectionPoolTimeoutException -> 0x03a2, SSLException -> 0x03cc, SSLPeerUnverifiedException -> 0x03f6, SSLHandshakeException -> 0x0420, URISyntaxException -> 0x044a, HttpException -> 0x0457, TryCatch #3 {HttpException -> 0x0457, NullPointerException -> 0x0284, SocketTimeoutException -> 0x034d, URISyntaxException -> 0x044a, UnknownHostException -> 0x02d2, SSLHandshakeException -> 0x0420, SSLException -> 0x03cc, ConnectTimeoutException -> 0x0378, Exception -> 0x0262, HttpHostConnectException -> 0x02fe, ConnectionPoolTimeoutException -> 0x03a2, SSLPeerUnverifiedException -> 0x03f6, IOException -> 0x02a8, NoHttpResponseException -> 0x0322, blocks: (B:4:0x0006, B:7:0x0017, B:9:0x001b, B:11:0x001f, B:13:0x0025, B:16:0x002d, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:23:0x0044, B:25:0x004a, B:26:0x0058, B:28:0x00d0, B:30:0x00d6, B:32:0x00e0, B:35:0x00e9, B:37:0x00f5, B:41:0x00ff, B:43:0x0106, B:44:0x0109, B:45:0x0121, B:47:0x0129, B:48:0x0136, B:50:0x015c, B:51:0x0163, B:53:0x0169, B:54:0x016d, B:56:0x0173, B:58:0x017f, B:62:0x01ae, B:63:0x01ca, B:71:0x01e7, B:72:0x0200, B:73:0x0201, B:75:0x0209, B:77:0x020f, B:81:0x021b, B:83:0x021f, B:85:0x022f, B:87:0x0237, B:89:0x0241, B:91:0x0256, B:92:0x0261), top: B:177:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0129 A[Catch: Exception -> 0x0262, NullPointerException -> 0x0284, IOException -> 0x02a8, UnknownHostException -> 0x02d2, HttpHostConnectException -> 0x02fe, NoHttpResponseException -> 0x0322, SocketTimeoutException -> 0x034d, ConnectTimeoutException -> 0x0378, ConnectionPoolTimeoutException -> 0x03a2, SSLException -> 0x03cc, SSLPeerUnverifiedException -> 0x03f6, SSLHandshakeException -> 0x0420, URISyntaxException -> 0x044a, HttpException -> 0x0457, TryCatch #3 {HttpException -> 0x0457, NullPointerException -> 0x0284, SocketTimeoutException -> 0x034d, URISyntaxException -> 0x044a, UnknownHostException -> 0x02d2, SSLHandshakeException -> 0x0420, SSLException -> 0x03cc, ConnectTimeoutException -> 0x0378, Exception -> 0x0262, HttpHostConnectException -> 0x02fe, ConnectionPoolTimeoutException -> 0x03a2, SSLPeerUnverifiedException -> 0x03f6, IOException -> 0x02a8, NoHttpResponseException -> 0x0322, blocks: (B:4:0x0006, B:7:0x0017, B:9:0x001b, B:11:0x001f, B:13:0x0025, B:16:0x002d, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:23:0x0044, B:25:0x004a, B:26:0x0058, B:28:0x00d0, B:30:0x00d6, B:32:0x00e0, B:35:0x00e9, B:37:0x00f5, B:41:0x00ff, B:43:0x0106, B:44:0x0109, B:45:0x0121, B:47:0x0129, B:48:0x0136, B:50:0x015c, B:51:0x0163, B:53:0x0169, B:54:0x016d, B:56:0x0173, B:58:0x017f, B:62:0x01ae, B:63:0x01ca, B:71:0x01e7, B:72:0x0200, B:73:0x0201, B:75:0x0209, B:77:0x020f, B:81:0x021b, B:83:0x021f, B:85:0x022f, B:87:0x0237, B:89:0x0241, B:91:0x0256, B:92:0x0261), top: B:177:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015c A[Catch: Exception -> 0x0262, NullPointerException -> 0x0284, IOException -> 0x02a8, UnknownHostException -> 0x02d2, HttpHostConnectException -> 0x02fe, NoHttpResponseException -> 0x0322, SocketTimeoutException -> 0x034d, ConnectTimeoutException -> 0x0378, ConnectionPoolTimeoutException -> 0x03a2, SSLException -> 0x03cc, SSLPeerUnverifiedException -> 0x03f6, SSLHandshakeException -> 0x0420, URISyntaxException -> 0x044a, HttpException -> 0x0457, TryCatch #3 {HttpException -> 0x0457, NullPointerException -> 0x0284, SocketTimeoutException -> 0x034d, URISyntaxException -> 0x044a, UnknownHostException -> 0x02d2, SSLHandshakeException -> 0x0420, SSLException -> 0x03cc, ConnectTimeoutException -> 0x0378, Exception -> 0x0262, HttpHostConnectException -> 0x02fe, ConnectionPoolTimeoutException -> 0x03a2, SSLPeerUnverifiedException -> 0x03f6, IOException -> 0x02a8, NoHttpResponseException -> 0x0322, blocks: (B:4:0x0006, B:7:0x0017, B:9:0x001b, B:11:0x001f, B:13:0x0025, B:16:0x002d, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:23:0x0044, B:25:0x004a, B:26:0x0058, B:28:0x00d0, B:30:0x00d6, B:32:0x00e0, B:35:0x00e9, B:37:0x00f5, B:41:0x00ff, B:43:0x0106, B:44:0x0109, B:45:0x0121, B:47:0x0129, B:48:0x0136, B:50:0x015c, B:51:0x0163, B:53:0x0169, B:54:0x016d, B:56:0x0173, B:58:0x017f, B:62:0x01ae, B:63:0x01ca, B:71:0x01e7, B:72:0x0200, B:73:0x0201, B:75:0x0209, B:77:0x020f, B:81:0x021b, B:83:0x021f, B:85:0x022f, B:87:0x0237, B:89:0x0241, B:91:0x0256, B:92:0x0261), top: B:177:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0169 A[Catch: Exception -> 0x0262, NullPointerException -> 0x0284, IOException -> 0x02a8, UnknownHostException -> 0x02d2, HttpHostConnectException -> 0x02fe, NoHttpResponseException -> 0x0322, SocketTimeoutException -> 0x034d, ConnectTimeoutException -> 0x0378, ConnectionPoolTimeoutException -> 0x03a2, SSLException -> 0x03cc, SSLPeerUnverifiedException -> 0x03f6, SSLHandshakeException -> 0x0420, URISyntaxException -> 0x044a, HttpException -> 0x0457, TryCatch #3 {HttpException -> 0x0457, NullPointerException -> 0x0284, SocketTimeoutException -> 0x034d, URISyntaxException -> 0x044a, UnknownHostException -> 0x02d2, SSLHandshakeException -> 0x0420, SSLException -> 0x03cc, ConnectTimeoutException -> 0x0378, Exception -> 0x0262, HttpHostConnectException -> 0x02fe, ConnectionPoolTimeoutException -> 0x03a2, SSLPeerUnverifiedException -> 0x03f6, IOException -> 0x02a8, NoHttpResponseException -> 0x0322, blocks: (B:4:0x0006, B:7:0x0017, B:9:0x001b, B:11:0x001f, B:13:0x0025, B:16:0x002d, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:23:0x0044, B:25:0x004a, B:26:0x0058, B:28:0x00d0, B:30:0x00d6, B:32:0x00e0, B:35:0x00e9, B:37:0x00f5, B:41:0x00ff, B:43:0x0106, B:44:0x0109, B:45:0x0121, B:47:0x0129, B:48:0x0136, B:50:0x015c, B:51:0x0163, B:53:0x0169, B:54:0x016d, B:56:0x0173, B:58:0x017f, B:62:0x01ae, B:63:0x01ca, B:71:0x01e7, B:72:0x0200, B:73:0x0201, B:75:0x0209, B:77:0x020f, B:81:0x021b, B:83:0x021f, B:85:0x022f, B:87:0x0237, B:89:0x0241, B:91:0x0256, B:92:0x0261), top: B:177:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01de  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.alipay.android.phone.mrpc.core.C0947u call() {
        /*
            Method dump skipped, instructions count: 1140
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.android.phone.mrpc.core.CallableC0943q.call():com.alipay.android.phone.mrpc.core.u");
    }

    /* renamed from: e */
    private void m2556e() {
        HttpUriRequest httpUriRequest = this.f161f;
        if (httpUriRequest != null) {
            httpUriRequest.abort();
        }
    }

    /* renamed from: f */
    private String m2555f() {
        if (!TextUtils.isEmpty(this.f172q)) {
            return this.f172q;
        }
        this.f172q = this.f159c.m2574b("operationType");
        return this.f172q;
    }

    /* renamed from: g */
    private int m2554g() {
        URL h = m2553h();
        return h.getPort() == -1 ? h.getDefaultPort() : h.getPort();
    }

    /* renamed from: h */
    private URL m2553h() {
        URL url = this.f167l;
        if (url != null) {
            return url;
        }
        this.f167l = new URL(this.f159c.m2581a());
        return this.f167l;
    }

    /* renamed from: i */
    private CookieManager m2552i() {
        CookieManager cookieManager = this.f164i;
        if (cookieManager != null) {
            return cookieManager;
        }
        this.f164i = CookieManager.getInstance();
        return this.f164i;
    }

    /* renamed from: a */
    public final C0941o m2566a() {
        return this.f159c;
    }
}
