package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.alipay.sdk.util.C1047i;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.NoHttpResponseException;
import org.apache.http.client.CookieStore;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.conn.ConnectionPoolTimeoutException;
import org.apache.http.conn.HttpHostConnectException;
import org.apache.http.cookie.Cookie;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.BasicCookieStore;
import org.apache.http.params.HttpParams;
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
    private static long m2434a(String[] strArr) {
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
    private static HttpUrlHeader m2436a(HttpResponse httpResponse) {
        Header[] allHeaders;
        HttpUrlHeader httpUrlHeader = new HttpUrlHeader();
        for (Header header : httpResponse.getAllHeaders()) {
            httpUrlHeader.setHead(header.getName(), header.getValue());
        }
        return httpUrlHeader;
    }

    /* renamed from: a */
    private C0947u m2435a(HttpResponse httpResponse, int i, String str) {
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
                    m2437a(entity, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    this.f170o = false;
                    this.f157a.m2455c(System.currentTimeMillis() - currentTimeMillis);
                    this.f157a.m2460a(byteArray.length);
                    new StringBuilder("res:").append(byteArray.length);
                    C0942p pVar = new C0942p(m2436a(httpResponse), i, str, byteArray);
                    long b = m2432b(httpResponse);
                    Header contentType = httpResponse.getEntity().getContentType();
                    if (contentType != null) {
                        HashMap<String, String> a = m2438a(contentType.getValue());
                        str3 = a.get("charset");
                        str2 = a.get("Content-Type");
                    } else {
                        str2 = null;
                    }
                    pVar.m2418b(str2);
                    pVar.m2441a(str3);
                    pVar.m2442a(System.currentTimeMillis());
                    pVar.m2440b(b);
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
    private static HashMap<String, String> m2438a(String str) {
        String[] split;
        HashMap<String, String> hashMap = new HashMap<>();
        for (String str2 : str.split(C1047i.f649b)) {
            String[] split2 = str2.indexOf(61) == -1 ? new String[]{"Content-Type", str2} : str2.split("=");
            hashMap.put(split2[0], split2[1]);
        }
        return hashMap;
    }

    /* renamed from: a */
    private void m2437a(HttpEntity httpEntity, OutputStream outputStream) {
        InputStream a = C0925b.m2481a(httpEntity);
        long contentLength = httpEntity.getContentLength();
        try {
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = a.read(bArr);
                    if (read == -1 || this.f159c.m2420h()) {
                        break;
                    }
                    outputStream.write(bArr, 0, read);
                    if (this.f159c.m2422f() != null) {
                        int i = (contentLength > 0L ? 1 : (contentLength == 0L ? 0 : -1));
                    }
                }
                outputStream.flush();
            } catch (Exception e) {
                e.getCause();
                throw new IOException("HttpWorker Request Error!" + e.getLocalizedMessage());
            }
        } finally {
            C0944r.m2424a(a);
        }
    }

    /* renamed from: b */
    private static long m2432b(HttpResponse httpResponse) {
        Header firstHeader = httpResponse.getFirstHeader("Cache-Control");
        if (firstHeader != null) {
            String[] split = firstHeader.getValue().split("=");
            if (split.length >= 2) {
                try {
                    return m2434a(split);
                } catch (NumberFormatException unused) {
                }
            }
        }
        Header firstHeader2 = httpResponse.getFirstHeader("Expires");
        if (firstHeader2 != null) {
            return C0925b.m2476b(firstHeader2.getValue()) - System.currentTimeMillis();
        }
        return 0L;
    }

    /* renamed from: b */
    private URI m2433b() {
        String a = this.f159c.m2454a();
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
    private HttpUriRequest m2431c() {
        HttpUriRequest httpUriRequest = this.f161f;
        if (httpUriRequest != null) {
            return httpUriRequest;
        }
        if (this.f165j == null) {
            byte[] b = this.f159c.m2448b();
            String b2 = this.f159c.m2447b(HttpHeaderValues.GZIP);
            if (b != null) {
                if (TextUtils.equals(b2, "true")) {
                    this.f165j = C0925b.m2477a(b);
                } else {
                    this.f165j = new ByteArrayEntity(b);
                }
                this.f165j.setContentType(this.f159c.m2446c());
            }
        }
        AbstractHttpEntity abstractHttpEntity = this.f165j;
        if (abstractHttpEntity != null) {
            HttpPost httpPost = new HttpPost(m2433b());
            httpPost.setEntity(abstractHttpEntity);
            this.f161f = httpPost;
        } else {
            this.f161f = new HttpGet(m2433b());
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
    */
    public C0947u call() {
        boolean z;
        HttpHost httpHost;
        List<Cookie> cookies;
        int statusCode;
        C0947u a;
        String a2;
        while (true) {
            try {
                NetworkInfo[] allNetworkInfo = ((ConnectivityManager) this.f158b.getSystemService("connectivity")).getAllNetworkInfo();
                boolean z2 = true;
                if (allNetworkInfo != null) {
                    for (NetworkInfo networkInfo : allNetworkInfo) {
                        if (networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnectedOrConnecting()) {
                            z = true;
                            break;
                        }
                    }
                }
                z = false;
                if (z) {
                    ArrayList<Header> d = this.f159c.m2445d();
                    if (d != null && !d.isEmpty()) {
                        Iterator<Header> it2 = d.iterator();
                        while (it2.hasNext()) {
                            m2431c().addHeader(it2.next());
                        }
                    }
                    C0925b.m2480a((HttpRequest) m2431c());
                    C0925b.m2475b((HttpRequest) m2431c());
                    m2431c().addHeader("cookie", m2425i().getCookie(this.f159c.m2454a()));
                    this.f162g.setAttribute("http.cookie-store", this.f163h);
                    this.f157a.m2461a().m2479a(f156e);
                    long currentTimeMillis = System.currentTimeMillis();
                    StringBuilder sb = new StringBuilder("By Http/Https to request. operationType=");
                    sb.append(m2428f());
                    sb.append(" url=");
                    sb.append(this.f161f.getURI().toString());
                    HttpParams params = this.f157a.m2461a().getParams();
                    NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f158b.getSystemService("connectivity")).getActiveNetworkInfo();
                    HttpHost httpHost2 = null;
                    if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                        String defaultHost = Proxy.getDefaultHost();
                        int defaultPort = Proxy.getDefaultPort();
                        if (defaultHost != null) {
                            httpHost = new HttpHost(defaultHost, defaultPort);
                            if (httpHost != null || !TextUtils.equals(httpHost.getHostName(), "127.0.0.1") || httpHost.getPort() != 8087) {
                                httpHost2 = httpHost;
                            }
                            params.setParameter("http.route.default-proxy", httpHost2);
                            if (this.f166k == null) {
                                URL h = m2426h();
                                this.f166k = new HttpHost(h.getHost(), m2427g(), h.getProtocol());
                            }
                            HttpHost httpHost3 = this.f166k;
                            if (m2427g() == 80) {
                                httpHost3 = new HttpHost(m2426h().getHost());
                            }
                            HttpResponse execute = this.f157a.m2461a().execute(httpHost3, (HttpRequest) this.f161f, this.f162g);
                            this.f157a.m2457b(System.currentTimeMillis() - currentTimeMillis);
                            cookies = this.f163h.getCookies();
                            if (this.f159c.m2444e()) {
                                m2425i().removeAllCookie();
                            }
                            if (!cookies.isEmpty()) {
                                for (Cookie cookie : cookies) {
                                    if (cookie.getDomain() != null) {
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(cookie.getName());
                                        sb2.append("=");
                                        sb2.append(cookie.getValue());
                                        sb2.append("; domain=");
                                        sb2.append(cookie.getDomain());
                                        sb2.append(cookie.isSecure() ? "; Secure" : "");
                                        m2425i().setCookie(this.f159c.m2454a(), sb2.toString());
                                        CookieSyncManager.getInstance().sync();
                                    }
                                }
                            }
                            statusCode = execute.getStatusLine().getStatusCode();
                            String reasonPhrase = execute.getStatusLine().getReasonPhrase();
                            if (statusCode != 200) {
                                if (statusCode != 304) {
                                    z2 = false;
                                }
                                if (!z2) {
                                    throw new HttpException(Integer.valueOf(execute.getStatusLine().getStatusCode()), execute.getStatusLine().getReasonPhrase());
                                }
                            }
                            a = m2435a(execute, statusCode, reasonPhrase);
                            if (((a != null || a.m2419b() == null) ? -1L : a.m2419b().length) == -1 && (a instanceof C0942p)) {
                                try {
                                    Long.parseLong(((C0942p) a).m2443a().getHead("Content-Length"));
                                } catch (Exception unused) {
                                }
                            }
                            a2 = this.f159c.m2454a();
                            if (a2 != null && !TextUtils.isEmpty(m2428f())) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(a2);
                                sb3.append("#");
                                sb3.append(m2428f());
                            }
                            return a;
                        }
                    }
                    httpHost = null;
                    if (httpHost != null) {
                    }
                    httpHost2 = httpHost;
                    params.setParameter("http.route.default-proxy", httpHost2);
                    if (this.f166k == null) {
                    }
                    HttpHost httpHost32 = this.f166k;
                    if (m2427g() == 80) {
                    }
                    HttpResponse execute2 = this.f157a.m2461a().execute(httpHost32, (HttpRequest) this.f161f, this.f162g);
                    this.f157a.m2457b(System.currentTimeMillis() - currentTimeMillis);
                    cookies = this.f163h.getCookies();
                    if (this.f159c.m2444e()) {
                    }
                    if (!cookies.isEmpty()) {
                    }
                    statusCode = execute2.getStatusLine().getStatusCode();
                    String reasonPhrase2 = execute2.getStatusLine().getReasonPhrase();
                    if (statusCode != 200) {
                    }
                    a = m2435a(execute2, statusCode, reasonPhrase2);
                    if (((a != null || a.m2419b() == null) ? -1L : a.m2419b().length) == -1) {
                        Long.parseLong(((C0942p) a).m2443a().getHead("Content-Length"));
                    }
                    a2 = this.f159c.m2454a();
                    if (a2 != null) {
                        StringBuilder sb32 = new StringBuilder();
                        sb32.append(a2);
                        sb32.append("#");
                        sb32.append(m2428f());
                    }
                    return a;
                }
                throw new HttpException(1, "The network is not available");
            } catch (HttpException e) {
                m2429e();
                if (this.f159c.m2422f() != null) {
                    e.getCode();
                    e.getMsg();
                }
                new StringBuilder().append(e);
                throw e;
            } catch (NullPointerException e2) {
                m2429e();
                int i = this.f168m;
                if (i <= 0) {
                    this.f168m = i + 1;
                } else {
                    new StringBuilder().append(e2);
                    throw new HttpException(0, String.valueOf(e2));
                }
            } catch (SocketTimeoutException e3) {
                m2429e();
                if (this.f159c.m2422f() != null) {
                    new StringBuilder().append(e3);
                }
                new StringBuilder().append(e3);
                throw new HttpException(4, String.valueOf(e3));
            } catch (URISyntaxException e4) {
                throw new RuntimeException("Url parser error!", e4.getCause());
            } catch (UnknownHostException e5) {
                m2429e();
                if (this.f159c.m2422f() != null) {
                    new StringBuilder().append(e5);
                }
                new StringBuilder().append(e5);
                throw new HttpException(9, String.valueOf(e5));
            } catch (SSLHandshakeException e6) {
                m2429e();
                if (this.f159c.m2422f() != null) {
                    new StringBuilder().append(e6);
                }
                new StringBuilder().append(e6);
                throw new HttpException(2, String.valueOf(e6));
            } catch (SSLException e7) {
                m2429e();
                if (this.f159c.m2422f() != null) {
                    new StringBuilder().append(e7);
                }
                new StringBuilder().append(e7);
                throw new HttpException(6, String.valueOf(e7));
            } catch (ConnectTimeoutException e8) {
                m2429e();
                if (this.f159c.m2422f() != null) {
                    new StringBuilder().append(e8);
                }
                new StringBuilder().append(e8);
                throw new HttpException(3, String.valueOf(e8));
            } catch (Exception e9) {
                m2429e();
                if (this.f159c.m2422f() != null) {
                    new StringBuilder().append(e9);
                }
                throw new HttpException(0, String.valueOf(e9));
            } catch (HttpHostConnectException e10) {
                m2429e();
                if (this.f159c.m2422f() != null) {
                    new StringBuilder().append(e10);
                }
                throw new HttpException(8, String.valueOf(e10));
            } catch (ConnectionPoolTimeoutException e11) {
                m2429e();
                if (this.f159c.m2422f() != null) {
                    new StringBuilder().append(e11);
                }
                new StringBuilder().append(e11);
                throw new HttpException(3, String.valueOf(e11));
            } catch (SSLPeerUnverifiedException e12) {
                m2429e();
                if (this.f159c.m2422f() != null) {
                    new StringBuilder().append(e12);
                }
                new StringBuilder().append(e12);
                throw new HttpException(2, String.valueOf(e12));
            } catch (IOException e13) {
                m2429e();
                if (this.f159c.m2422f() != null) {
                    new StringBuilder().append(e13);
                }
                new StringBuilder().append(e13);
                throw new HttpException(6, String.valueOf(e13));
            } catch (NoHttpResponseException e14) {
                m2429e();
                if (this.f159c.m2422f() != null) {
                    new StringBuilder().append(e14);
                }
                new StringBuilder().append(e14);
                throw new HttpException(5, String.valueOf(e14));
            }
        }
    }

    /* renamed from: e */
    private void m2429e() {
        HttpUriRequest httpUriRequest = this.f161f;
        if (httpUriRequest != null) {
            httpUriRequest.abort();
        }
    }

    /* renamed from: f */
    private String m2428f() {
        if (!TextUtils.isEmpty(this.f172q)) {
            return this.f172q;
        }
        this.f172q = this.f159c.m2447b("operationType");
        return this.f172q;
    }

    /* renamed from: g */
    private int m2427g() {
        URL h = m2426h();
        return h.getPort() == -1 ? h.getDefaultPort() : h.getPort();
    }

    /* renamed from: h */
    private URL m2426h() {
        URL url = this.f167l;
        if (url != null) {
            return url;
        }
        this.f167l = new URL(this.f159c.m2454a());
        return this.f167l;
    }

    /* renamed from: i */
    private CookieManager m2425i() {
        CookieManager cookieManager = this.f164i;
        if (cookieManager != null) {
            return cookieManager;
        }
        this.f164i = CookieManager.getInstance();
        return this.f164i;
    }

    /* renamed from: a */
    public final C0941o m2439a() {
        return this.f159c;
    }
}
