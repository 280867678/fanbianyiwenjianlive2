package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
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
public final class CallableC2520q implements Callable<C2524u> {

    /* renamed from: e */
    public static final HttpRequestRetryHandler f8674e = new C2501ad();

    /* renamed from: a */
    public C2515l f8675a;

    /* renamed from: b */
    public Context f8676b;

    /* renamed from: c */
    public C2518o f8677c;

    /* renamed from: d */
    public String f8678d;

    /* renamed from: f */
    public HttpUriRequest f8679f;

    /* renamed from: i */
    public CookieManager f8682i;

    /* renamed from: j */
    public AbstractHttpEntity f8683j;

    /* renamed from: k */
    public HttpHost f8684k;

    /* renamed from: l */
    public URL f8685l;

    /* renamed from: q */
    public String f8690q;

    /* renamed from: g */
    public HttpContext f8680g = new BasicHttpContext();

    /* renamed from: h */
    public CookieStore f8681h = new BasicCookieStore();

    /* renamed from: m */
    public int f8686m = 0;

    /* renamed from: n */
    public boolean f8687n = false;

    /* renamed from: o */
    public boolean f8688o = false;

    /* renamed from: p */
    public String f8689p = null;

    public CallableC2520q(C2515l lVar, C2518o oVar) {
        this.f8675a = lVar;
        this.f8676b = this.f8675a.f8652a;
        this.f8677c = oVar;
    }

    /* renamed from: a */
    public static long m35845a(String[] strArr) {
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
    public static HttpUrlHeader m35847a(HttpResponse httpResponse) {
        Header[] e;
        HttpUrlHeader httpUrlHeader = new HttpUrlHeader();
        for (Header header : httpResponse.mo728e()) {
            httpUrlHeader.setHead(header.getName(), header.getValue());
        }
        return httpUrlHeader;
    }

    /* renamed from: a */
    private C2524u m35846a(HttpResponse httpResponse, int i, String str) {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        String str2;
        new StringBuilder("开始handle，handleResponse-1,").append(Thread.currentThread().getId());
        HttpEntity a = httpResponse.mo701a();
        String str3 = null;
        if (a != null && httpResponse.mo696f().mo679d() == 200) {
            new StringBuilder("200，开始处理，handleResponse-2,threadid = ").append(Thread.currentThread().getId());
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    m35848a(a, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    this.f8688o = false;
                    this.f8675a.m35866c(System.currentTimeMillis() - currentTimeMillis);
                    this.f8675a.m35871a(byteArray.length);
                    new StringBuilder("res:").append(byteArray.length);
                    C2519p pVar = new C2519p(m35847a(httpResponse), i, str, byteArray);
                    long b = m35843b(httpResponse);
                    Header contentType = httpResponse.mo701a().getContentType();
                    if (contentType != null) {
                        HashMap<String, String> a2 = m35849a(contentType.getValue());
                        str3 = a2.get("charset");
                        str2 = a2.get("Content-Type");
                    } else {
                        str2 = null;
                    }
                    pVar.m35829b(str2);
                    pVar.m35852a(str3);
                    pVar.m35853a(System.currentTimeMillis());
                    pVar.m35851b(b);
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
        } else if (a != null) {
            return null;
        } else {
            httpResponse.mo696f().mo679d();
            return null;
        }
    }

    /* renamed from: a */
    public static HashMap<String, String> m35849a(String str) {
        String[] split;
        HashMap<String, String> hashMap = new HashMap<>();
        for (String str2 : str.split(";")) {
            String[] split2 = str2.indexOf(61) == -1 ? new String[]{"Content-Type", str2} : str2.split("=");
            hashMap.put(split2[0], split2[1]);
        }
        return hashMap;
    }

    /* renamed from: a */
    private void m35848a(HttpEntity httpEntity, OutputStream outputStream) {
        InputStream a = C2502b.m35892a(httpEntity);
        long contentLength = httpEntity.getContentLength();
        try {
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = a.read(bArr);
                    if (read == -1 || this.f8677c.m35831h()) {
                        break;
                    }
                    outputStream.write(bArr, 0, read);
                    if (this.f8677c.m35833f() != null) {
                        int i = (contentLength > 0L ? 1 : (contentLength == 0L ? 0 : -1));
                    }
                }
                outputStream.flush();
            } catch (Exception e) {
                e.getCause();
                throw new IOException("HttpWorker Request Error!" + e.getLocalizedMessage());
            }
        } finally {
            C2521r.m35835a(a);
        }
    }

    /* renamed from: b */
    public static long m35843b(HttpResponse httpResponse) {
        Header e = httpResponse.mo727e("Cache-Control");
        if (e != null) {
            String[] split = e.getValue().split("=");
            if (split.length >= 2) {
                try {
                    return m35845a(split);
                } catch (NumberFormatException unused) {
                }
            }
        }
        Header e2 = httpResponse.mo727e("Expires");
        if (e2 != null) {
            return C2502b.m35887b(e2.getValue()) - System.currentTimeMillis();
        }
        return 0L;
    }

    /* renamed from: b */
    private URI m35844b() {
        String a = this.f8677c.m35865a();
        String str = this.f8678d;
        if (str != null) {
            a = str;
        }
        if (a != null) {
            return new URI(a);
        }
        throw new RuntimeException("url should not be null");
    }

    /* renamed from: c */
    private HttpUriRequest m35842c() {
        HttpUriRequest httpUriRequest = this.f8679f;
        if (httpUriRequest != null) {
            return httpUriRequest;
        }
        if (this.f8683j == null) {
            byte[] b = this.f8677c.m35859b();
            String b2 = this.f8677c.m35858b("gzip");
            if (b != null) {
                if (TextUtils.equals(b2, "true")) {
                    this.f8683j = C2502b.m35888a(b);
                } else {
                    this.f8683j = new ByteArrayEntity(b);
                }
                this.f8683j.m1745b(this.f8677c.m35857c());
            }
        }
        AbstractHttpEntity abstractHttpEntity = this.f8683j;
        if (abstractHttpEntity != null) {
            HttpPost httpPost = new HttpPost(m35844b());
            httpPost.mo704a(abstractHttpEntity);
            this.f8679f = httpPost;
        } else {
            this.f8679f = new HttpGet(m35844b());
        }
        return this.f8679f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0109 A[Catch: Exception -> 0x0262, NullPointerException -> 0x0284, IOException -> 0x02a8, UnknownHostException -> 0x02d2, HttpHostConnectException -> 0x02fe, NoHttpResponseException -> 0x0322, SocketTimeoutException -> 0x034d, ConnectTimeoutException -> 0x0378, ConnectionPoolTimeoutException -> 0x03a2, SSLException -> 0x03cc, SSLPeerUnverifiedException -> 0x03f6, SSLHandshakeException -> 0x0420, URISyntaxException -> 0x044a, HttpException -> 0x0457, TryCatch #3 {HttpException -> 0x0457, NullPointerException -> 0x0284, SocketTimeoutException -> 0x034d, URISyntaxException -> 0x044a, UnknownHostException -> 0x02d2, SSLHandshakeException -> 0x0420, SSLPeerUnverifiedException -> 0x03f6, SSLException -> 0x03cc, NoHttpResponseException -> 0x0322, ConnectionPoolTimeoutException -> 0x03a2, ConnectTimeoutException -> 0x0378, HttpHostConnectException -> 0x02fe, IOException -> 0x02a8, Exception -> 0x0262, blocks: (B:4:0x0006, B:7:0x0017, B:9:0x001b, B:11:0x001f, B:13:0x0025, B:16:0x002d, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:23:0x0044, B:25:0x004a, B:26:0x0058, B:28:0x00d0, B:30:0x00d6, B:32:0x00e0, B:35:0x00e9, B:37:0x00f5, B:41:0x00ff, B:43:0x0106, B:44:0x0109, B:45:0x0121, B:47:0x0129, B:48:0x0136, B:50:0x015c, B:51:0x0163, B:53:0x0169, B:54:0x016d, B:56:0x0173, B:58:0x017f, B:62:0x01ae, B:63:0x01ca, B:71:0x01e7, B:72:0x0200, B:73:0x0201, B:75:0x0209, B:77:0x020f, B:81:0x021b, B:83:0x021f, B:85:0x022f, B:87:0x0237, B:89:0x0241, B:91:0x0256, B:92:0x0261), top: B:177:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0129 A[Catch: Exception -> 0x0262, NullPointerException -> 0x0284, IOException -> 0x02a8, UnknownHostException -> 0x02d2, HttpHostConnectException -> 0x02fe, NoHttpResponseException -> 0x0322, SocketTimeoutException -> 0x034d, ConnectTimeoutException -> 0x0378, ConnectionPoolTimeoutException -> 0x03a2, SSLException -> 0x03cc, SSLPeerUnverifiedException -> 0x03f6, SSLHandshakeException -> 0x0420, URISyntaxException -> 0x044a, HttpException -> 0x0457, TryCatch #3 {HttpException -> 0x0457, NullPointerException -> 0x0284, SocketTimeoutException -> 0x034d, URISyntaxException -> 0x044a, UnknownHostException -> 0x02d2, SSLHandshakeException -> 0x0420, SSLPeerUnverifiedException -> 0x03f6, SSLException -> 0x03cc, NoHttpResponseException -> 0x0322, ConnectionPoolTimeoutException -> 0x03a2, ConnectTimeoutException -> 0x0378, HttpHostConnectException -> 0x02fe, IOException -> 0x02a8, Exception -> 0x0262, blocks: (B:4:0x0006, B:7:0x0017, B:9:0x001b, B:11:0x001f, B:13:0x0025, B:16:0x002d, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:23:0x0044, B:25:0x004a, B:26:0x0058, B:28:0x00d0, B:30:0x00d6, B:32:0x00e0, B:35:0x00e9, B:37:0x00f5, B:41:0x00ff, B:43:0x0106, B:44:0x0109, B:45:0x0121, B:47:0x0129, B:48:0x0136, B:50:0x015c, B:51:0x0163, B:53:0x0169, B:54:0x016d, B:56:0x0173, B:58:0x017f, B:62:0x01ae, B:63:0x01ca, B:71:0x01e7, B:72:0x0200, B:73:0x0201, B:75:0x0209, B:77:0x020f, B:81:0x021b, B:83:0x021f, B:85:0x022f, B:87:0x0237, B:89:0x0241, B:91:0x0256, B:92:0x0261), top: B:177:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015c A[Catch: Exception -> 0x0262, NullPointerException -> 0x0284, IOException -> 0x02a8, UnknownHostException -> 0x02d2, HttpHostConnectException -> 0x02fe, NoHttpResponseException -> 0x0322, SocketTimeoutException -> 0x034d, ConnectTimeoutException -> 0x0378, ConnectionPoolTimeoutException -> 0x03a2, SSLException -> 0x03cc, SSLPeerUnverifiedException -> 0x03f6, SSLHandshakeException -> 0x0420, URISyntaxException -> 0x044a, HttpException -> 0x0457, TryCatch #3 {HttpException -> 0x0457, NullPointerException -> 0x0284, SocketTimeoutException -> 0x034d, URISyntaxException -> 0x044a, UnknownHostException -> 0x02d2, SSLHandshakeException -> 0x0420, SSLPeerUnverifiedException -> 0x03f6, SSLException -> 0x03cc, NoHttpResponseException -> 0x0322, ConnectionPoolTimeoutException -> 0x03a2, ConnectTimeoutException -> 0x0378, HttpHostConnectException -> 0x02fe, IOException -> 0x02a8, Exception -> 0x0262, blocks: (B:4:0x0006, B:7:0x0017, B:9:0x001b, B:11:0x001f, B:13:0x0025, B:16:0x002d, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:23:0x0044, B:25:0x004a, B:26:0x0058, B:28:0x00d0, B:30:0x00d6, B:32:0x00e0, B:35:0x00e9, B:37:0x00f5, B:41:0x00ff, B:43:0x0106, B:44:0x0109, B:45:0x0121, B:47:0x0129, B:48:0x0136, B:50:0x015c, B:51:0x0163, B:53:0x0169, B:54:0x016d, B:56:0x0173, B:58:0x017f, B:62:0x01ae, B:63:0x01ca, B:71:0x01e7, B:72:0x0200, B:73:0x0201, B:75:0x0209, B:77:0x020f, B:81:0x021b, B:83:0x021f, B:85:0x022f, B:87:0x0237, B:89:0x0241, B:91:0x0256, B:92:0x0261), top: B:177:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0169 A[Catch: Exception -> 0x0262, NullPointerException -> 0x0284, IOException -> 0x02a8, UnknownHostException -> 0x02d2, HttpHostConnectException -> 0x02fe, NoHttpResponseException -> 0x0322, SocketTimeoutException -> 0x034d, ConnectTimeoutException -> 0x0378, ConnectionPoolTimeoutException -> 0x03a2, SSLException -> 0x03cc, SSLPeerUnverifiedException -> 0x03f6, SSLHandshakeException -> 0x0420, URISyntaxException -> 0x044a, HttpException -> 0x0457, TryCatch #3 {HttpException -> 0x0457, NullPointerException -> 0x0284, SocketTimeoutException -> 0x034d, URISyntaxException -> 0x044a, UnknownHostException -> 0x02d2, SSLHandshakeException -> 0x0420, SSLPeerUnverifiedException -> 0x03f6, SSLException -> 0x03cc, NoHttpResponseException -> 0x0322, ConnectionPoolTimeoutException -> 0x03a2, ConnectTimeoutException -> 0x0378, HttpHostConnectException -> 0x02fe, IOException -> 0x02a8, Exception -> 0x0262, blocks: (B:4:0x0006, B:7:0x0017, B:9:0x001b, B:11:0x001f, B:13:0x0025, B:16:0x002d, B:18:0x0032, B:20:0x003a, B:22:0x0040, B:23:0x0044, B:25:0x004a, B:26:0x0058, B:28:0x00d0, B:30:0x00d6, B:32:0x00e0, B:35:0x00e9, B:37:0x00f5, B:41:0x00ff, B:43:0x0106, B:44:0x0109, B:45:0x0121, B:47:0x0129, B:48:0x0136, B:50:0x015c, B:51:0x0163, B:53:0x0169, B:54:0x016d, B:56:0x0173, B:58:0x017f, B:62:0x01ae, B:63:0x01ca, B:71:0x01e7, B:72:0x0200, B:73:0x0201, B:75:0x0209, B:77:0x020f, B:81:0x021b, B:83:0x021f, B:85:0x022f, B:87:0x0237, B:89:0x0241, B:91:0x0256, B:92:0x0261), top: B:177:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01de  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.alipay.android.phone.mrpc.core.C2524u call() {
        /*
            Method dump skipped, instructions count: 1138
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.android.phone.mrpc.core.CallableC2520q.call():com.alipay.android.phone.mrpc.core.u");
    }

    /* renamed from: e */
    private void m35840e() {
        HttpUriRequest httpUriRequest = this.f8679f;
        if (httpUriRequest != null) {
            httpUriRequest.abort();
        }
    }

    /* renamed from: f */
    private String m35839f() {
        if (!TextUtils.isEmpty(this.f8690q)) {
            return this.f8690q;
        }
        this.f8690q = this.f8677c.m35858b("operationType");
        return this.f8690q;
    }

    /* renamed from: g */
    private int m35838g() {
        URL h = m35837h();
        return h.getPort() == -1 ? h.getDefaultPort() : h.getPort();
    }

    /* renamed from: h */
    private URL m35837h() {
        URL url = this.f8685l;
        if (url != null) {
            return url;
        }
        this.f8685l = new URL(this.f8677c.m35865a());
        return this.f8685l;
    }

    /* renamed from: i */
    private CookieManager m35836i() {
        CookieManager cookieManager = this.f8682i;
        if (cookieManager != null) {
            return cookieManager;
        }
        this.f8682i = CookieManager.getInstance();
        return this.f8682i;
    }

    /* renamed from: a */
    public final C2518o m35850a() {
        return this.f8677c;
    }
}
