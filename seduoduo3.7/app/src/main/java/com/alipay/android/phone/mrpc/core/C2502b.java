package com.alipay.android.phone.mrpc.core;

import android.net.SSLCertificateSocketFactory;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URI;
import java.security.Security;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.client.HttpClient;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.params.HttpClientParams;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.params.ConnManagerParams;
import org.apache.http.conn.params.ConnPerRouteBean;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.entity.AbstractHttpEntity;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.client.RequestWrapper;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;
import org.apache.http.protocol.HttpContext;

/* renamed from: com.alipay.android.phone.mrpc.core.b */
/* loaded from: classes.dex */
public final class C2502b implements HttpClient {

    /* renamed from: a */
    public static long f8628a = 160;

    /* renamed from: b */
    public static String[] f8629b = {"text/", "application/xml", "application/json"};

    /* renamed from: c */
    public static final HttpRequestInterceptor f8630c = new C2505c();

    /* renamed from: d */
    public final HttpClient f8631d;

    /* renamed from: e */
    public RuntimeException f8632e = new IllegalStateException("AndroidHttpClient created and never closed");

    /* renamed from: f */
    public volatile C2504b f8633f;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.android.phone.mrpc.core.b$a */
    /* loaded from: classes.dex */
    public class C2503a implements HttpRequestInterceptor {
        public C2503a() {
        }

        public /* synthetic */ C2503a(C2502b bVar, byte b) {
            this();
        }

        @Override // org.apache.http.HttpRequestInterceptor
        public final void process(HttpRequest httpRequest, HttpContext httpContext) {
            C2504b bVar = C2502b.this.f8633f;
            if (bVar != null && C2504b.m35884a(bVar) && (httpRequest instanceof HttpUriRequest)) {
                C2504b.m35883a(bVar, C2502b.m35889a((HttpUriRequest) httpRequest));
            }
        }
    }

    /* renamed from: com.alipay.android.phone.mrpc.core.b$b */
    /* loaded from: classes.dex */
    private static class C2504b {

        /* renamed from: a */
        public final String f8635a;

        /* renamed from: b */
        public final int f8636b;

        /* renamed from: a */
        public static /* synthetic */ void m35883a(C2504b bVar, String str) {
            Log.println(bVar.f8636b, bVar.f8635a, str);
        }

        /* renamed from: a */
        public static /* synthetic */ boolean m35884a(C2504b bVar) {
            return Log.isLoggable(bVar.f8635a, bVar.f8636b);
        }
    }

    public C2502b(ClientConnectionManager clientConnectionManager, HttpParams httpParams) {
        this.f8631d = new C2506d(this, clientConnectionManager, httpParams);
    }

    /* renamed from: a */
    public static C2502b m35893a(String str) {
        BasicHttpParams basicHttpParams = new BasicHttpParams();
        HttpProtocolParams.m608a(basicHttpParams, HttpVersion.f42566f);
        HttpProtocolParams.m607a((HttpParams) basicHttpParams, false);
        HttpConnectionParams.m629a((HttpParams) basicHttpParams, true);
        HttpConnectionParams.m630a(basicHttpParams, 20000);
        HttpConnectionParams.m627b(basicHttpParams, 30000);
        HttpConnectionParams.m624c(basicHttpParams, 8192);
        HttpClientParams.m1986b(basicHttpParams, true);
        HttpClientParams.m1988a(basicHttpParams, false);
        HttpProtocolParams.m605b(basicHttpParams, str);
        SchemeRegistry schemeRegistry = new SchemeRegistry();
        schemeRegistry.m1817a(new Scheme("http", PlainSocketFactory.m1825a(), 80));
        schemeRegistry.m1817a(new Scheme("https", SSLCertificateSocketFactory.getHttpSocketFactory(30000, null), 443));
        ThreadSafeClientConnManager threadSafeClientConnManager = new ThreadSafeClientConnManager(basicHttpParams, schemeRegistry);
        ConnManagerParams.m1854a((HttpParams) basicHttpParams, 60000L);
        ConnManagerParams.m1853a(basicHttpParams, new ConnPerRouteBean(10));
        ConnManagerParams.m1855a((HttpParams) basicHttpParams, 50);
        Security.setProperty("networkaddress.cache.ttl", "-1");
        HttpsURLConnection.setDefaultHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
        return new C2502b(threadSafeClientConnManager, basicHttpParams);
    }

    /* renamed from: a */
    public static InputStream m35892a(HttpEntity httpEntity) {
        Header c;
        String value;
        InputStream content = httpEntity.getContent();
        if (!(content == null || (c = httpEntity.mo815c()) == null || (value = c.getValue()) == null || !value.contains("gzip"))) {
            return new GZIPInputStream(content);
        }
        return content;
    }

    /* renamed from: a */
    public static /* synthetic */ String m35889a(HttpUriRequest httpUriRequest) {
        Header[] e;
        HttpEntity a;
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("curl ");
        for (Header header : httpUriRequest.mo728e()) {
            if (!header.getName().equals("Authorization") && !header.getName().equals("Cookie")) {
                sb.append("--header \"");
                sb.append(header.toString().trim());
                sb.append("\" ");
            }
        }
        URI j = httpUriRequest.mo1433j();
        if (httpUriRequest instanceof RequestWrapper) {
            HttpRequest l = ((RequestWrapper) httpUriRequest).m1431l();
            if (l instanceof HttpUriRequest) {
                j = ((HttpUriRequest) l).mo1433j();
            }
        }
        sb.append("\"");
        sb.append(j);
        sb.append("\"");
        if ((httpUriRequest instanceof HttpEntityEnclosingRequest) && (a = ((HttpEntityEnclosingRequest) httpUriRequest).mo705a()) != null && a.isRepeatable()) {
            if (a.getContentLength() < 1024) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                a.writeTo(byteArrayOutputStream);
                if (m35885b(httpUriRequest)) {
                    sb.insert(0, "echo '" + Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2) + "' | base64 -d > /tmp/$$.bin; ");
                    str = " --data-binary @/tmp/$$.bin";
                } else {
                    String byteArrayOutputStream2 = byteArrayOutputStream.toString();
                    sb.append(" --data-ascii \"");
                    sb.append(byteArrayOutputStream2);
                    sb.append("\"");
                }
            } else {
                str = " [TOO MUCH DATA TO INCLUDE]";
            }
            sb.append(str);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static AbstractHttpEntity m35888a(byte[] bArr) {
        if (bArr.length < f8628a) {
            return new ByteArrayEntity(bArr);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(bArr);
        gZIPOutputStream.close();
        ByteArrayEntity byteArrayEntity = new ByteArrayEntity(byteArrayOutputStream.toByteArray());
        byteArrayEntity.m1748a("gzip");
        StringBuilder sb = new StringBuilder("gzip size:");
        sb.append(bArr.length);
        sb.append("->");
        sb.append(byteArrayEntity.getContentLength());
        return byteArrayEntity;
    }

    /* renamed from: a */
    public static void m35891a(HttpRequest httpRequest) {
        httpRequest.mo739a("Accept-Encoding", "gzip");
    }

    /* renamed from: b */
    public static long m35887b(String str) {
        return C2513k.m35877a(str);
    }

    /* renamed from: b */
    public static void m35886b(HttpRequest httpRequest) {
        httpRequest.mo739a("Connection", "Keep-Alive");
    }

    /* renamed from: b */
    public static boolean m35885b(HttpUriRequest httpUriRequest) {
        Header[] a = httpUriRequest.mo740a("content-encoding");
        if (a != null) {
            for (Header header : a) {
                if ("gzip".equalsIgnoreCase(header.getValue())) {
                    return true;
                }
            }
        }
        Header[] a2 = httpUriRequest.mo740a("content-type");
        if (a2 != null) {
            for (Header header2 : a2) {
                for (String str : f8629b) {
                    if (header2.getValue().startsWith(str)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public final void m35890a(HttpRequestRetryHandler httpRequestRetryHandler) {
        ((DefaultHttpClient) this.f8631d).setHttpRequestRetryHandler(httpRequestRetryHandler);
    }

    @Override // org.apache.http.client.HttpClient
    public final <T> T execute(HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler) {
        return (T) this.f8631d.execute(httpHost, httpRequest, responseHandler);
    }

    @Override // org.apache.http.client.HttpClient
    public final <T> T execute(HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) {
        return (T) this.f8631d.execute(httpHost, httpRequest, responseHandler, httpContext);
    }

    @Override // org.apache.http.client.HttpClient
    public final <T> T execute(HttpUriRequest httpUriRequest, ResponseHandler<? extends T> responseHandler) {
        return (T) this.f8631d.execute(httpUriRequest, responseHandler);
    }

    @Override // org.apache.http.client.HttpClient
    public final <T> T execute(HttpUriRequest httpUriRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) {
        return (T) this.f8631d.execute(httpUriRequest, responseHandler, httpContext);
    }

    @Override // org.apache.http.client.HttpClient
    public final HttpResponse execute(HttpHost httpHost, HttpRequest httpRequest) {
        return this.f8631d.execute(httpHost, httpRequest);
    }

    @Override // org.apache.http.client.HttpClient
    public final HttpResponse execute(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) {
        return this.f8631d.execute(httpHost, httpRequest, httpContext);
    }

    @Override // org.apache.http.client.HttpClient
    public final HttpResponse execute(HttpUriRequest httpUriRequest) {
        return this.f8631d.execute(httpUriRequest);
    }

    @Override // org.apache.http.client.HttpClient
    public final HttpResponse execute(HttpUriRequest httpUriRequest, HttpContext httpContext) {
        return this.f8631d.execute(httpUriRequest, httpContext);
    }

    @Override // org.apache.http.client.HttpClient
    public final ClientConnectionManager getConnectionManager() {
        return this.f8631d.getConnectionManager();
    }

    @Override // org.apache.http.client.HttpClient
    public final HttpParams getParams() {
        return this.f8631d.getParams();
    }
}
