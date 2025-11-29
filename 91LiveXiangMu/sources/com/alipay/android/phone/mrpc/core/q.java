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

/* loaded from: classes2.dex */
public final class q implements Callable<u> {
    private static final HttpRequestRetryHandler e = new ad();

    /* renamed from: a  reason: collision with root package name */
    protected l f286a;

    /* renamed from: b  reason: collision with root package name */
    protected Context f287b;
    protected o c;
    String d;
    private HttpUriRequest f;
    private CookieManager i;
    private AbstractHttpEntity j;
    private HttpHost k;
    private URL l;
    private String q;
    private HttpContext g = new BasicHttpContext();
    private CookieStore h = new BasicCookieStore();
    private int m = 0;
    private boolean n = false;
    private boolean o = false;
    private String p = null;

    public q(l lVar, o oVar) {
        this.f286a = lVar;
        this.f287b = this.f286a.f281a;
        this.c = oVar;
    }

    private static long a(String[] strArr) {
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

    private static HttpUrlHeader a(HttpResponse httpResponse) {
        Header[] allHeaders;
        HttpUrlHeader httpUrlHeader = new HttpUrlHeader();
        for (Header header : httpResponse.getAllHeaders()) {
            httpUrlHeader.setHead(header.getName(), header.getValue());
        }
        return httpUrlHeader;
    }

    private u a(HttpResponse httpResponse, int i, String str) {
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
                    a(entity, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    this.o = false;
                    this.f286a.c(System.currentTimeMillis() - currentTimeMillis);
                    this.f286a.a(byteArray.length);
                    new StringBuilder("res:").append(byteArray.length);
                    p pVar = new p(a(httpResponse), i, str, byteArray);
                    long b2 = b(httpResponse);
                    Header contentType = httpResponse.getEntity().getContentType();
                    if (contentType != null) {
                        HashMap<String, String> a2 = a(contentType.getValue());
                        str3 = a2.get("charset");
                        str2 = a2.get("Content-Type");
                    } else {
                        str2 = null;
                    }
                    pVar.b(str2);
                    pVar.a(str3);
                    pVar.a(System.currentTimeMillis());
                    pVar.b(b2);
                    try {
                        byteArrayOutputStream.close();
                        return pVar;
                    } catch (IOException e2) {
                        throw new RuntimeException("ArrayOutputStream close error!", e2.getCause());
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (IOException e3) {
                            throw new RuntimeException("ArrayOutputStream close error!", e3.getCause());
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

    private static HashMap<String, String> a(String str) {
        String[] split;
        HashMap<String, String> hashMap = new HashMap<>();
        for (String str2 : str.split(";")) {
            String[] split2 = str2.indexOf(61) == -1 ? new String[]{"Content-Type", str2} : str2.split(SimpleComparison.EQUAL_TO_OPERATION);
            hashMap.put(split2[0], split2[1]);
        }
        return hashMap;
    }

    private void a(HttpEntity httpEntity, OutputStream outputStream) {
        InputStream a2 = b.a(httpEntity);
        long contentLength = httpEntity.getContentLength();
        try {
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = a2.read(bArr);
                    if (read == -1 || this.c.h()) {
                        break;
                    }
                    outputStream.write(bArr, 0, read);
                    if (this.c.f() != null) {
                        int i = (contentLength > 0L ? 1 : (contentLength == 0L ? 0 : -1));
                    }
                }
                outputStream.flush();
            } catch (Exception e2) {
                e2.getCause();
                throw new IOException("HttpWorker Request Error!" + e2.getLocalizedMessage());
            }
        } finally {
            r.a(a2);
        }
    }

    private static long b(HttpResponse httpResponse) {
        Header firstHeader = httpResponse.getFirstHeader("Cache-Control");
        if (firstHeader != null) {
            String[] split = firstHeader.getValue().split(SimpleComparison.EQUAL_TO_OPERATION);
            if (split.length >= 2) {
                try {
                    return a(split);
                } catch (NumberFormatException unused) {
                }
            }
        }
        Header firstHeader2 = httpResponse.getFirstHeader("Expires");
        if (firstHeader2 != null) {
            return b.b(firstHeader2.getValue()) - System.currentTimeMillis();
        }
        return 0L;
    }

    private URI b() {
        String a2 = this.c.a();
        String str = this.d;
        if (str != null) {
            a2 = str;
        }
        if (a2 != null) {
            return new URI(a2);
        }
        throw new RuntimeException("url should not be null");
    }

    private HttpUriRequest c() {
        HttpUriRequest httpUriRequest = this.f;
        if (httpUriRequest != null) {
            return httpUriRequest;
        }
        if (this.j == null) {
            byte[] b2 = this.c.b();
            String b3 = this.c.b("gzip");
            if (b2 != null) {
                if (TextUtils.equals(b3, "true")) {
                    this.j = b.a(b2);
                } else {
                    this.j = new ByteArrayEntity(b2);
                }
                this.j.setContentType(this.c.c());
            }
        }
        AbstractHttpEntity abstractHttpEntity = this.j;
        if (abstractHttpEntity != null) {
            HttpPost httpPost = new HttpPost(b());
            httpPost.setEntity(abstractHttpEntity);
            this.f = httpPost;
        } else {
            this.f = new HttpGet(b());
        }
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0110 A[Catch: Exception -> 0x0270, NullPointerException -> 0x0292, IOException -> 0x02b6, UnknownHostException -> 0x02e0, HttpHostConnectException -> 0x030c, NoHttpResponseException -> 0x0330, SocketTimeoutException -> 0x035b, ConnectTimeoutException -> 0x0386, ConnectionPoolTimeoutException -> 0x03b0, SSLException -> 0x03da, SSLPeerUnverifiedException -> 0x0404, SSLHandshakeException -> 0x042e, URISyntaxException -> 0x0458, HttpException -> 0x0466, TryCatch #3 {SocketTimeoutException -> 0x035b, HttpHostConnectException -> 0x030c, HttpException -> 0x0466, URISyntaxException -> 0x0458, UnknownHostException -> 0x02e0, SSLHandshakeException -> 0x042e, SSLException -> 0x03da, IOException -> 0x02b6, Exception -> 0x0270, ConnectionPoolTimeoutException -> 0x03b0, NullPointerException -> 0x0292, SSLPeerUnverifiedException -> 0x0404, ConnectTimeoutException -> 0x0386, NoHttpResponseException -> 0x0330, blocks: (B:4:0x0007, B:7:0x0018, B:9:0x001c, B:11:0x0020, B:13:0x0026, B:16:0x002e, B:18:0x0033, B:20:0x003b, B:22:0x0041, B:23:0x0045, B:25:0x004b, B:26:0x0059, B:28:0x00d6, B:30:0x00dc, B:32:0x00e6, B:35:0x00ef, B:37:0x00fc, B:41:0x0106, B:43:0x010d, B:44:0x0110, B:45:0x0128, B:47:0x0130, B:48:0x013d, B:50:0x0163, B:51:0x016a, B:53:0x0170, B:54:0x0174, B:56:0x017a, B:58:0x0186, B:62:0x01b9, B:63:0x01d5, B:71:0x01f2, B:72:0x020b, B:73:0x020c, B:75:0x0214, B:77:0x021a, B:81:0x0226, B:83:0x022a, B:85:0x023b, B:87:0x0243, B:89:0x024d, B:91:0x0263, B:92:0x026f), top: B:177:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0130 A[Catch: Exception -> 0x0270, NullPointerException -> 0x0292, IOException -> 0x02b6, UnknownHostException -> 0x02e0, HttpHostConnectException -> 0x030c, NoHttpResponseException -> 0x0330, SocketTimeoutException -> 0x035b, ConnectTimeoutException -> 0x0386, ConnectionPoolTimeoutException -> 0x03b0, SSLException -> 0x03da, SSLPeerUnverifiedException -> 0x0404, SSLHandshakeException -> 0x042e, URISyntaxException -> 0x0458, HttpException -> 0x0466, TryCatch #3 {SocketTimeoutException -> 0x035b, HttpHostConnectException -> 0x030c, HttpException -> 0x0466, URISyntaxException -> 0x0458, UnknownHostException -> 0x02e0, SSLHandshakeException -> 0x042e, SSLException -> 0x03da, IOException -> 0x02b6, Exception -> 0x0270, ConnectionPoolTimeoutException -> 0x03b0, NullPointerException -> 0x0292, SSLPeerUnverifiedException -> 0x0404, ConnectTimeoutException -> 0x0386, NoHttpResponseException -> 0x0330, blocks: (B:4:0x0007, B:7:0x0018, B:9:0x001c, B:11:0x0020, B:13:0x0026, B:16:0x002e, B:18:0x0033, B:20:0x003b, B:22:0x0041, B:23:0x0045, B:25:0x004b, B:26:0x0059, B:28:0x00d6, B:30:0x00dc, B:32:0x00e6, B:35:0x00ef, B:37:0x00fc, B:41:0x0106, B:43:0x010d, B:44:0x0110, B:45:0x0128, B:47:0x0130, B:48:0x013d, B:50:0x0163, B:51:0x016a, B:53:0x0170, B:54:0x0174, B:56:0x017a, B:58:0x0186, B:62:0x01b9, B:63:0x01d5, B:71:0x01f2, B:72:0x020b, B:73:0x020c, B:75:0x0214, B:77:0x021a, B:81:0x0226, B:83:0x022a, B:85:0x023b, B:87:0x0243, B:89:0x024d, B:91:0x0263, B:92:0x026f), top: B:177:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0163 A[Catch: Exception -> 0x0270, NullPointerException -> 0x0292, IOException -> 0x02b6, UnknownHostException -> 0x02e0, HttpHostConnectException -> 0x030c, NoHttpResponseException -> 0x0330, SocketTimeoutException -> 0x035b, ConnectTimeoutException -> 0x0386, ConnectionPoolTimeoutException -> 0x03b0, SSLException -> 0x03da, SSLPeerUnverifiedException -> 0x0404, SSLHandshakeException -> 0x042e, URISyntaxException -> 0x0458, HttpException -> 0x0466, TryCatch #3 {SocketTimeoutException -> 0x035b, HttpHostConnectException -> 0x030c, HttpException -> 0x0466, URISyntaxException -> 0x0458, UnknownHostException -> 0x02e0, SSLHandshakeException -> 0x042e, SSLException -> 0x03da, IOException -> 0x02b6, Exception -> 0x0270, ConnectionPoolTimeoutException -> 0x03b0, NullPointerException -> 0x0292, SSLPeerUnverifiedException -> 0x0404, ConnectTimeoutException -> 0x0386, NoHttpResponseException -> 0x0330, blocks: (B:4:0x0007, B:7:0x0018, B:9:0x001c, B:11:0x0020, B:13:0x0026, B:16:0x002e, B:18:0x0033, B:20:0x003b, B:22:0x0041, B:23:0x0045, B:25:0x004b, B:26:0x0059, B:28:0x00d6, B:30:0x00dc, B:32:0x00e6, B:35:0x00ef, B:37:0x00fc, B:41:0x0106, B:43:0x010d, B:44:0x0110, B:45:0x0128, B:47:0x0130, B:48:0x013d, B:50:0x0163, B:51:0x016a, B:53:0x0170, B:54:0x0174, B:56:0x017a, B:58:0x0186, B:62:0x01b9, B:63:0x01d5, B:71:0x01f2, B:72:0x020b, B:73:0x020c, B:75:0x0214, B:77:0x021a, B:81:0x0226, B:83:0x022a, B:85:0x023b, B:87:0x0243, B:89:0x024d, B:91:0x0263, B:92:0x026f), top: B:177:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0170 A[Catch: Exception -> 0x0270, NullPointerException -> 0x0292, IOException -> 0x02b6, UnknownHostException -> 0x02e0, HttpHostConnectException -> 0x030c, NoHttpResponseException -> 0x0330, SocketTimeoutException -> 0x035b, ConnectTimeoutException -> 0x0386, ConnectionPoolTimeoutException -> 0x03b0, SSLException -> 0x03da, SSLPeerUnverifiedException -> 0x0404, SSLHandshakeException -> 0x042e, URISyntaxException -> 0x0458, HttpException -> 0x0466, TryCatch #3 {SocketTimeoutException -> 0x035b, HttpHostConnectException -> 0x030c, HttpException -> 0x0466, URISyntaxException -> 0x0458, UnknownHostException -> 0x02e0, SSLHandshakeException -> 0x042e, SSLException -> 0x03da, IOException -> 0x02b6, Exception -> 0x0270, ConnectionPoolTimeoutException -> 0x03b0, NullPointerException -> 0x0292, SSLPeerUnverifiedException -> 0x0404, ConnectTimeoutException -> 0x0386, NoHttpResponseException -> 0x0330, blocks: (B:4:0x0007, B:7:0x0018, B:9:0x001c, B:11:0x0020, B:13:0x0026, B:16:0x002e, B:18:0x0033, B:20:0x003b, B:22:0x0041, B:23:0x0045, B:25:0x004b, B:26:0x0059, B:28:0x00d6, B:30:0x00dc, B:32:0x00e6, B:35:0x00ef, B:37:0x00fc, B:41:0x0106, B:43:0x010d, B:44:0x0110, B:45:0x0128, B:47:0x0130, B:48:0x013d, B:50:0x0163, B:51:0x016a, B:53:0x0170, B:54:0x0174, B:56:0x017a, B:58:0x0186, B:62:0x01b9, B:63:0x01d5, B:71:0x01f2, B:72:0x020b, B:73:0x020c, B:75:0x0214, B:77:0x021a, B:81:0x0226, B:83:0x022a, B:85:0x023b, B:87:0x0243, B:89:0x024d, B:91:0x0263, B:92:0x026f), top: B:177:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e9  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u call() {
        boolean z;
        HttpHost httpHost;
        List<Cookie> cookies;
        int statusCode;
        u a2;
        String a3;
        while (true) {
            try {
                NetworkInfo[] allNetworkInfo = ((ConnectivityManager) this.f287b.getSystemService("connectivity")).getAllNetworkInfo();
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
                    ArrayList<Header> d = this.c.d();
                    if (d != null && !d.isEmpty()) {
                        Iterator<Header> it2 = d.iterator();
                        while (it2.hasNext()) {
                            c().addHeader(it2.next());
                        }
                    }
                    b.a((HttpRequest) c());
                    b.b((HttpRequest) c());
                    c().addHeader("cookie", i().getCookie(this.c.a()));
                    this.g.setAttribute("http.cookie-store", this.h);
                    this.f286a.a().a(e);
                    long currentTimeMillis = System.currentTimeMillis();
                    StringBuilder sb = new StringBuilder("By Http/Https to request. operationType=");
                    sb.append(f());
                    sb.append(" url=");
                    sb.append(this.f.getURI().toString());
                    HttpParams params = this.f286a.a().getParams();
                    NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f287b.getSystemService("connectivity")).getActiveNetworkInfo();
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
                            if (this.k == null) {
                                URL h = h();
                                this.k = new HttpHost(h.getHost(), g(), h.getProtocol());
                            }
                            HttpHost httpHost3 = this.k;
                            if (g() == 80) {
                                httpHost3 = new HttpHost(h().getHost());
                            }
                            HttpResponse execute = this.f286a.a().execute(httpHost3, (HttpRequest) this.f, this.g);
                            this.f286a.b(System.currentTimeMillis() - currentTimeMillis);
                            cookies = this.h.getCookies();
                            if (this.c.e()) {
                                i().removeAllCookie();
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
                                        i().setCookie(this.c.a(), sb2.toString());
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
                            a2 = a(execute, statusCode, reasonPhrase);
                            if (((a2 != null || a2.b() == null) ? -1L : a2.b().length) == -1 && (a2 instanceof p)) {
                                try {
                                    Long.parseLong(((p) a2).a().getHead("Content-Length"));
                                } catch (Exception unused) {
                                }
                            }
                            a3 = this.c.a();
                            if (a3 != null && !TextUtils.isEmpty(f())) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(a3);
                                sb3.append("#");
                                sb3.append(f());
                            }
                            return a2;
                        }
                    }
                    httpHost = null;
                    if (httpHost != null) {
                    }
                    httpHost2 = httpHost;
                    params.setParameter("http.route.default-proxy", httpHost2);
                    if (this.k == null) {
                    }
                    HttpHost httpHost32 = this.k;
                    if (g() == 80) {
                    }
                    HttpResponse execute2 = this.f286a.a().execute(httpHost32, (HttpRequest) this.f, this.g);
                    this.f286a.b(System.currentTimeMillis() - currentTimeMillis);
                    cookies = this.h.getCookies();
                    if (this.c.e()) {
                    }
                    if (!cookies.isEmpty()) {
                    }
                    statusCode = execute2.getStatusLine().getStatusCode();
                    String reasonPhrase2 = execute2.getStatusLine().getReasonPhrase();
                    if (statusCode != 200) {
                    }
                    a2 = a(execute2, statusCode, reasonPhrase2);
                    if (((a2 != null || a2.b() == null) ? -1L : a2.b().length) == -1) {
                        Long.parseLong(((p) a2).a().getHead("Content-Length"));
                    }
                    a3 = this.c.a();
                    if (a3 != null) {
                        StringBuilder sb32 = new StringBuilder();
                        sb32.append(a3);
                        sb32.append("#");
                        sb32.append(f());
                    }
                    return a2;
                }
                throw new HttpException(1, "The network is not available");
            } catch (SocketTimeoutException e2) {
                e();
                if (this.c.f() != null) {
                    new StringBuilder().append(e2);
                }
                new StringBuilder().append(e2);
                throw new HttpException(4, String.valueOf(e2));
            } catch (HttpHostConnectException e3) {
                e();
                if (this.c.f() != null) {
                    new StringBuilder().append(e3);
                }
                throw new HttpException(8, String.valueOf(e3));
            } catch (HttpException e4) {
                e();
                if (this.c.f() != null) {
                    e4.getCode();
                    e4.getMsg();
                }
                new StringBuilder().append(e4);
                throw e4;
            } catch (URISyntaxException e5) {
                throw new RuntimeException("Url parser error!", e5.getCause());
            } catch (UnknownHostException e6) {
                e();
                if (this.c.f() != null) {
                    new StringBuilder().append(e6);
                }
                new StringBuilder().append(e6);
                throw new HttpException(9, String.valueOf(e6));
            } catch (SSLHandshakeException e7) {
                e();
                if (this.c.f() != null) {
                    new StringBuilder().append(e7);
                }
                new StringBuilder().append(e7);
                throw new HttpException(2, String.valueOf(e7));
            } catch (SSLException e8) {
                e();
                if (this.c.f() != null) {
                    new StringBuilder().append(e8);
                }
                new StringBuilder().append(e8);
                throw new HttpException(6, String.valueOf(e8));
            } catch (IOException e9) {
                e();
                if (this.c.f() != null) {
                    new StringBuilder().append(e9);
                }
                new StringBuilder().append(e9);
                throw new HttpException(6, String.valueOf(e9));
            } catch (Exception e10) {
                e();
                if (this.c.f() != null) {
                    new StringBuilder().append(e10);
                }
                throw new HttpException(0, String.valueOf(e10));
            } catch (ConnectionPoolTimeoutException e11) {
                e();
                if (this.c.f() != null) {
                    new StringBuilder().append(e11);
                }
                new StringBuilder().append(e11);
                throw new HttpException(3, String.valueOf(e11));
            } catch (NullPointerException e12) {
                e();
                int i = this.m;
                if (i <= 0) {
                    this.m = i + 1;
                } else {
                    new StringBuilder().append(e12);
                    throw new HttpException(0, String.valueOf(e12));
                }
            } catch (SSLPeerUnverifiedException e13) {
                e();
                if (this.c.f() != null) {
                    new StringBuilder().append(e13);
                }
                new StringBuilder().append(e13);
                throw new HttpException(2, String.valueOf(e13));
            } catch (ConnectTimeoutException e14) {
                e();
                if (this.c.f() != null) {
                    new StringBuilder().append(e14);
                }
                new StringBuilder().append(e14);
                throw new HttpException(3, String.valueOf(e14));
            } catch (NoHttpResponseException e15) {
                e();
                if (this.c.f() != null) {
                    new StringBuilder().append(e15);
                }
                new StringBuilder().append(e15);
                throw new HttpException(5, String.valueOf(e15));
            }
        }
    }

    private void e() {
        HttpUriRequest httpUriRequest = this.f;
        if (httpUriRequest != null) {
            httpUriRequest.abort();
        }
    }

    private String f() {
        if (!TextUtils.isEmpty(this.q)) {
            return this.q;
        }
        this.q = this.c.b("operationType");
        return this.q;
    }

    private int g() {
        URL h = h();
        return h.getPort() == -1 ? h.getDefaultPort() : h.getPort();
    }

    private URL h() {
        URL url = this.l;
        if (url != null) {
            return url;
        }
        this.l = new URL(this.c.a());
        return this.l;
    }

    private CookieManager i() {
        CookieManager cookieManager = this.i;
        if (cookieManager != null) {
            return cookieManager;
        }
        this.i = CookieManager.getInstance();
        return this.i;
    }

    public final o a() {
        return this.c;
    }
}
