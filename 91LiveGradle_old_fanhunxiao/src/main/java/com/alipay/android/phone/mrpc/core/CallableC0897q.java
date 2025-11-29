package com.alipay.android.phone.mrpc.core;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.j256.ormlite.stmt.query.SimpleComparison;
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

/* renamed from: com.alipay.android.phone.mrpc.core.q */
public final class CallableC0897q implements Callable<C0901u> {

    /* renamed from: e */
    private static final HttpRequestRetryHandler f823e = new C0878ad();

    /* renamed from: a */
    protected C0892l f824a;

    /* renamed from: b */
    protected Context f825b;

    /* renamed from: c */
    protected C0895o f826c;

    /* renamed from: d */
    String f827d;

    /* renamed from: f */
    private HttpUriRequest f828f;

    /* renamed from: g */
    private HttpContext f829g = new BasicHttpContext();

    /* renamed from: h */
    private CookieStore f830h = new BasicCookieStore();

    /* renamed from: i */
    private CookieManager f831i;

    /* renamed from: j */
    private AbstractHttpEntity f832j;

    /* renamed from: k */
    private HttpHost f833k;

    /* renamed from: l */
    private URL f834l;

    /* renamed from: m */
    private int f835m = 0;

    /* renamed from: n */
    private boolean f836n = false;

    /* renamed from: o */
    private boolean f837o = false;

    /* renamed from: p */
    private String f838p = null;

    /* renamed from: q */
    private String f839q;

    public CallableC0897q(C0892l lVar, C0895o oVar) {
        this.f824a = lVar;
        this.f825b = this.f824a.f801a;
        this.f826c = oVar;
    }

    /* renamed from: a */
    private static long m913a(String[] strArr) {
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
        return 0;
    }

    /* renamed from: a */
    private static HttpUrlHeader m914a(HttpResponse httpResponse) {
        HttpUrlHeader httpUrlHeader = new HttpUrlHeader();
        Header[] allHeaders = httpResponse.getAllHeaders();
        for (Header header : allHeaders) {
            httpUrlHeader.setHead(header.getName(), header.getValue());
        }
        return httpUrlHeader;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x00c6 A[SYNTHETIC, Splitter:B:23:0x00c6] */
    /* renamed from: a */
    private C0901u m915a(HttpResponse httpResponse, int i, String str) {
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
                    m917a(entity, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    this.f837o = false;
                    this.f824a.mo12557c(System.currentTimeMillis() - currentTimeMillis);
                    this.f824a.mo12555a((long) byteArray.length);
                    new StringBuilder("res:").append(byteArray.length);
                    C0896p pVar = new C0896p(m914a(httpResponse), i, str, byteArray);
                    long b = m918b(httpResponse);
                    Header contentType = httpResponse.getEntity().getContentType();
                    if (contentType != null) {
                        HashMap<String, String> a = m916a(contentType.getValue());
                        str3 = a.get("charset");
                        str2 = a.get("Content-Type");
                    } else {
                        str2 = null;
                    }
                    pVar.mo12583b(str2);
                    pVar.mo12576a(str3);
                    pVar.mo12575a(System.currentTimeMillis());
                    pVar.mo12577b(b);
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
                if (byteArrayOutputStream != null) {
                }
                throw th;
            }
        } else if (entity != null) {
            return null;
        } else {
            httpResponse.getStatusLine().getStatusCode();
            return null;
        }
    }

    /* renamed from: a */
    private static HashMap<String, String> m916a(String str) {
        HashMap<String, String> hashMap = new HashMap<>();
        String[] split = str.split(";");
        for (String str2 : split) {
            String[] split2 = str2.indexOf(61) == -1 ? new String[]{"Content-Type", str2} : str2.split(SimpleComparison.EQUAL_TO_OPERATION);
            hashMap.put(split2[0], split2[1]);
        }
        return hashMap;
    }

    /* renamed from: a */
    private void m917a(HttpEntity httpEntity, OutputStream outputStream) {
        InputStream a = C0879b.m864a(httpEntity);
        long contentLength = httpEntity.getContentLength();
        try {
            byte[] bArr = new byte[2048];
            while (true) {
                int read = a.read(bArr);
                if (read == -1 || this.f826c.mo12582h()) {
                    outputStream.flush();
                } else {
                    outputStream.write(bArr, 0, read);
                    if (this.f826c.mo12580f() != null) {
                        int i = (contentLength > 0 ? 1 : (contentLength == 0 ? 0 : -1));
                    }
                }
            }
            outputStream.flush();
            C0898r.m928a(a);
        } catch (Exception e) {
            e.getCause();
            throw new IOException("HttpWorker Request Error!" + e.getLocalizedMessage());
        } catch (Throwable th) {
            C0898r.m928a(a);
            throw th;
        }
    }

    /* renamed from: b */
    private static long m918b(HttpResponse httpResponse) {
        Header firstHeader = httpResponse.getFirstHeader("Cache-Control");
        if (firstHeader != null) {
            String[] split = firstHeader.getValue().split(SimpleComparison.EQUAL_TO_OPERATION);
            if (split.length >= 2) {
                try {
                    return m913a(split);
                } catch (NumberFormatException unused) {
                }
            }
        }
        Header firstHeader2 = httpResponse.getFirstHeader("Expires");
        if (firstHeader2 != null) {
            return C0879b.m869b(firstHeader2.getValue()) - System.currentTimeMillis();
        }
        return 0;
    }

    /* renamed from: b */
    private URI m919b() {
        String a = this.f826c.mo12560a();
        String str = this.f827d;
        if (str != null) {
            a = str;
        }
        if (a != null) {
            return new URI(a);
        }
        throw new RuntimeException("url should not be null");
    }

    /* renamed from: c */
    private HttpUriRequest m920c() {
        HttpUriRequest httpUriRequest = this.f828f;
        if (httpUriRequest != null) {
            return httpUriRequest;
        }
        if (this.f832j == null) {
            byte[] b = this.f826c.mo12567b();
            String b2 = this.f826c.mo12566b("gzip");
            if (b != null) {
                if (TextUtils.equals(b2, "true")) {
                    this.f832j = C0879b.m867a(b);
                } else {
                    this.f832j = new ByteArrayEntity(b);
                }
                this.f832j.setContentType(this.f826c.mo12568c());
            }
        }
        AbstractHttpEntity abstractHttpEntity = this.f832j;
        if (abstractHttpEntity != null) {
            HttpPost httpPost = new HttpPost(m919b());
            httpPost.setEntity(abstractHttpEntity);
            this.f828f = httpPost;
        } else {
            this.f828f = new HttpGet(m919b());
        }
        return this.f828f;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0033 A[Catch:{ HttpException -> 0x0466, URISyntaxException -> 0x0458, SSLHandshakeException -> 0x042e, SSLPeerUnverifiedException -> 0x0404, SSLException -> 0x03da, ConnectionPoolTimeoutException -> 0x03b0, ConnectTimeoutException -> 0x0386, SocketTimeoutException -> 0x035b, NoHttpResponseException -> 0x0330, HttpHostConnectException -> 0x030c, UnknownHostException -> 0x02e0, IOException -> 0x02b6, NullPointerException -> 0x0292, Exception -> 0x0270 }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0110 A[Catch:{ HttpException -> 0x0466, URISyntaxException -> 0x0458, SSLHandshakeException -> 0x042e, SSLPeerUnverifiedException -> 0x0404, SSLException -> 0x03da, ConnectionPoolTimeoutException -> 0x03b0, ConnectTimeoutException -> 0x0386, SocketTimeoutException -> 0x035b, NoHttpResponseException -> 0x0330, HttpHostConnectException -> 0x030c, UnknownHostException -> 0x02e0, IOException -> 0x02b6, NullPointerException -> 0x0292, Exception -> 0x0270 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0130 A[Catch:{ HttpException -> 0x0466, URISyntaxException -> 0x0458, SSLHandshakeException -> 0x042e, SSLPeerUnverifiedException -> 0x0404, SSLException -> 0x03da, ConnectionPoolTimeoutException -> 0x03b0, ConnectTimeoutException -> 0x0386, SocketTimeoutException -> 0x035b, NoHttpResponseException -> 0x0330, HttpHostConnectException -> 0x030c, UnknownHostException -> 0x02e0, IOException -> 0x02b6, NullPointerException -> 0x0292, Exception -> 0x0270 }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0163 A[Catch:{ HttpException -> 0x0466, URISyntaxException -> 0x0458, SSLHandshakeException -> 0x042e, SSLPeerUnverifiedException -> 0x0404, SSLException -> 0x03da, ConnectionPoolTimeoutException -> 0x03b0, ConnectTimeoutException -> 0x0386, SocketTimeoutException -> 0x035b, NoHttpResponseException -> 0x0330, HttpHostConnectException -> 0x030c, UnknownHostException -> 0x02e0, IOException -> 0x02b6, NullPointerException -> 0x0292, Exception -> 0x0270 }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0170 A[Catch:{ HttpException -> 0x0466, URISyntaxException -> 0x0458, SSLHandshakeException -> 0x042e, SSLPeerUnverifiedException -> 0x0404, SSLException -> 0x03da, ConnectionPoolTimeoutException -> 0x03b0, ConnectTimeoutException -> 0x0386, SocketTimeoutException -> 0x035b, NoHttpResponseException -> 0x0330, HttpHostConnectException -> 0x030c, UnknownHostException -> 0x02e0, IOException -> 0x02b6, NullPointerException -> 0x0292, Exception -> 0x0270 }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01e9 A[Catch:{ HttpException -> 0x0466, URISyntaxException -> 0x0458, SSLHandshakeException -> 0x042e, SSLPeerUnverifiedException -> 0x0404, SSLException -> 0x03da, ConnectionPoolTimeoutException -> 0x03b0, ConnectTimeoutException -> 0x0386, SocketTimeoutException -> 0x035b, NoHttpResponseException -> 0x0330, HttpHostConnectException -> 0x030c, UnknownHostException -> 0x02e0, IOException -> 0x02b6, NullPointerException -> 0x0292, Exception -> 0x0270 }] */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0263  */
    /* renamed from: d */
    public C0901u call() {
        boolean z;
        HttpHost httpHost;
        List<Cookie> cookies;
        int statusCode;
        C0901u a;
        String a2;
        while (true) {
            try {
                NetworkInfo[] allNetworkInfo = ((ConnectivityManager) this.f825b.getSystemService("connectivity")).getAllNetworkInfo();
                boolean z2 = true;
                if (allNetworkInfo != null) {
                    int length = allNetworkInfo.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        NetworkInfo networkInfo = allNetworkInfo[i];
                        if (networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnectedOrConnecting()) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                    if (!z) {
                        ArrayList<Header> d = this.f826c.mo12569d();
                        if (d != null && !d.isEmpty()) {
                            Iterator<Header> it = d.iterator();
                            while (it.hasNext()) {
                                m920c().addHeader(it.next());
                            }
                        }
                        C0879b.m868a((HttpRequest) m920c());
                        C0879b.m870b((HttpRequest) m920c());
                        m920c().addHeader("cookie", m926i().getCookie(this.f826c.mo12560a()));
                        this.f829g.setAttribute("http.cookie-store", this.f830h);
                        this.f824a.mo12554a().mo12529a(f823e);
                        long currentTimeMillis = System.currentTimeMillis();
                        StringBuilder sb = new StringBuilder("By Http/Https to request. operationType=");
                        sb.append(m923f());
                        sb.append(" url=");
                        sb.append(this.f828f.getURI().toString());
                        HttpParams params = this.f824a.mo12554a().getParams();
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f825b.getSystemService("connectivity")).getActiveNetworkInfo();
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
                                if (this.f833k == null) {
                                    URL h = m925h();
                                    this.f833k = new HttpHost(h.getHost(), m924g(), h.getProtocol());
                                }
                                HttpHost httpHost3 = this.f833k;
                                if (m924g() == 80) {
                                    httpHost3 = new HttpHost(m925h().getHost());
                                }
                                HttpResponse execute = this.f824a.mo12554a().execute(httpHost3, (HttpRequest) this.f828f, this.f829g);
                                this.f824a.mo12556b(System.currentTimeMillis() - currentTimeMillis);
                                cookies = this.f830h.getCookies();
                                if (this.f826c.mo12570e()) {
                                    m926i().removeAllCookie();
                                }
                                if (!cookies.isEmpty()) {
                                    for (Cookie cookie : cookies) {
                                        if (cookie.getDomain() != null) {
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(cookie.getName());
                                            sb2.append(SimpleComparison.EQUAL_TO_OPERATION);
                                            sb2.append(cookie.getValue());
                                            sb2.append("; domain=");
                                            sb2.append(cookie.getDomain());
                                            sb2.append(cookie.isSecure() ? "; Secure" : "");
                                            m926i().setCookie(this.f826c.mo12560a(), sb2.toString());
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
                                a = m915a(execute, statusCode, reasonPhrase);
                                if (((a != null || a.mo12584b() == null) ? -1 : (long) a.mo12584b().length) == -1 && (a instanceof C0896p)) {
                                    Long.parseLong(((C0896p) a).mo12574a().getHead("Content-Length"));
                                }
                                a2 = this.f826c.mo12560a();
                                if (a2 != null && !TextUtils.isEmpty(m923f())) {
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(a2);
                                    sb3.append("#");
                                    sb3.append(m923f());
                                }
                                return a;
                            }
                        }
                        httpHost = null;
                        if (httpHost != null) {
                        }
                        httpHost2 = httpHost;
                        params.setParameter("http.route.default-proxy", httpHost2);
                        if (this.f833k == null) {
                        }
                        HttpHost httpHost32 = this.f833k;
                        if (m924g() == 80) {
                        }
                        HttpResponse execute2 = this.f824a.mo12554a().execute(httpHost32, (HttpRequest) this.f828f, this.f829g);
                        this.f824a.mo12556b(System.currentTimeMillis() - currentTimeMillis);
                        cookies = this.f830h.getCookies();
                        if (this.f826c.mo12570e()) {
                        }
                        if (!cookies.isEmpty()) {
                        }
                        statusCode = execute2.getStatusLine().getStatusCode();
                        String reasonPhrase2 = execute2.getStatusLine().getReasonPhrase();
                        if (statusCode != 200) {
                        }
                        a = m915a(execute2, statusCode, reasonPhrase2);
                        try {
                            Long.parseLong(((C0896p) a).mo12574a().getHead("Content-Length"));
                        } catch (Exception unused) {
                        }
                        a2 = this.f826c.mo12560a();
                        StringBuilder sb32 = new StringBuilder();
                        sb32.append(a2);
                        sb32.append("#");
                        sb32.append(m923f());
                        return a;
                    }
                    throw new HttpException(1, "The network is not available");
                }
                z = false;
                if (!z) {
                }
            } catch (HttpException e) {
                m922e();
                if (this.f826c.mo12580f() != null) {
                    e.getCode();
                    e.getMsg();
                }
                new StringBuilder().append(e);
                throw e;
            } catch (URISyntaxException e2) {
                throw new RuntimeException("Url parser error!", e2.getCause());
            } catch (SSLHandshakeException e3) {
                m922e();
                if (this.f826c.mo12580f() != null) {
                    new StringBuilder().append(e3);
                }
                new StringBuilder().append(e3);
                throw new HttpException(2, String.valueOf(e3));
            } catch (SSLPeerUnverifiedException e4) {
                m922e();
                if (this.f826c.mo12580f() != null) {
                    new StringBuilder().append(e4);
                }
                new StringBuilder().append(e4);
                throw new HttpException(2, String.valueOf(e4));
            } catch (SSLException e5) {
                m922e();
                if (this.f826c.mo12580f() != null) {
                    new StringBuilder().append(e5);
                }
                new StringBuilder().append(e5);
                throw new HttpException(6, String.valueOf(e5));
            } catch (ConnectionPoolTimeoutException e6) {
                m922e();
                if (this.f826c.mo12580f() != null) {
                    new StringBuilder().append(e6);
                }
                new StringBuilder().append(e6);
                throw new HttpException(3, String.valueOf(e6));
            } catch (ConnectTimeoutException e7) {
                m922e();
                if (this.f826c.mo12580f() != null) {
                    new StringBuilder().append(e7);
                }
                new StringBuilder().append(e7);
                throw new HttpException(3, String.valueOf(e7));
            } catch (SocketTimeoutException e8) {
                m922e();
                if (this.f826c.mo12580f() != null) {
                    new StringBuilder().append(e8);
                }
                new StringBuilder().append(e8);
                throw new HttpException(4, String.valueOf(e8));
            } catch (NoHttpResponseException e9) {
                m922e();
                if (this.f826c.mo12580f() != null) {
                    new StringBuilder().append(e9);
                }
                new StringBuilder().append(e9);
                throw new HttpException(5, String.valueOf(e9));
            } catch (HttpHostConnectException e10) {
                m922e();
                if (this.f826c.mo12580f() != null) {
                    new StringBuilder().append(e10);
                }
                throw new HttpException(8, String.valueOf(e10));
            } catch (UnknownHostException e11) {
                m922e();
                if (this.f826c.mo12580f() != null) {
                    new StringBuilder().append(e11);
                }
                new StringBuilder().append(e11);
                throw new HttpException(9, String.valueOf(e11));
            } catch (IOException e12) {
                m922e();
                if (this.f826c.mo12580f() != null) {
                    new StringBuilder().append(e12);
                }
                new StringBuilder().append(e12);
                throw new HttpException(6, String.valueOf(e12));
            } catch (NullPointerException e13) {
                m922e();
                int i2 = this.f835m;
                if (i2 <= 0) {
                    this.f835m = i2 + 1;
                } else {
                    new StringBuilder().append(e13);
                    throw new HttpException(0, String.valueOf(e13));
                }
            } catch (Exception e14) {
                m922e();
                if (this.f826c.mo12580f() != null) {
                    new StringBuilder().append(e14);
                }
                throw new HttpException(0, String.valueOf(e14));
            }
        }
    }

    /* renamed from: e */
    private void m922e() {
        HttpUriRequest httpUriRequest = this.f828f;
        if (httpUriRequest != null) {
            httpUriRequest.abort();
        }
    }

    /* renamed from: f */
    private String m923f() {
        if (!TextUtils.isEmpty(this.f839q)) {
            return this.f839q;
        }
        this.f839q = this.f826c.mo12566b("operationType");
        return this.f839q;
    }

    /* renamed from: g */
    private int m924g() {
        URL h = m925h();
        return h.getPort() == -1 ? h.getDefaultPort() : h.getPort();
    }

    /* renamed from: h */
    private URL m925h() {
        URL url = this.f834l;
        if (url != null) {
            return url;
        }
        this.f834l = new URL(this.f826c.mo12560a());
        return this.f834l;
    }

    /* renamed from: i */
    private CookieManager m926i() {
        CookieManager cookieManager = this.f831i;
        if (cookieManager != null) {
            return cookieManager;
        }
        this.f831i = CookieManager.getInstance();
        return this.f831i;
    }

    /* renamed from: a */
    public final C0895o mo12578a() {
        return this.f826c;
    }
}
