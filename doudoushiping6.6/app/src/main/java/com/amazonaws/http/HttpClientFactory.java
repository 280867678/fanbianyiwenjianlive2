package com.amazonaws.http;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.http.impl.client.HttpRequestNoRetryHandler;
import com.amazonaws.http.impl.client.SdkHttpClient;
import com.amazonaws.logging.Log;
import com.umeng.socialize.p418c.C16310c;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.NTCredentials;
import org.apache.http.client.HttpClient;
import org.apache.http.conn.params.ConnRouteParams;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.impl.client.DefaultRedirectHandler;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes2.dex */
class HttpClientFactory {

    /* renamed from: a */
    private static final int f6264a = 80;

    /* renamed from: b */
    private static final int f6265b = 443;

    /* renamed from: a */
    public HttpClient m65977a(ClientConfiguration clientConfiguration) {
        BasicHttpParams basicHttpParams = new BasicHttpParams();
        HttpConnectionParams.setConnectionTimeout(basicHttpParams, clientConfiguration.m66345n());
        HttpConnectionParams.setSoTimeout(basicHttpParams, clientConfiguration.m66347m());
        HttpConnectionParams.setStaleCheckingEnabled(basicHttpParams, true);
        HttpConnectionParams.setTcpNoDelay(basicHttpParams, true);
        int i = clientConfiguration.m66342p()[0];
        int i2 = clientConfiguration.m66342p()[1];
        if (i > 0 || i2 > 0) {
            HttpConnectionParams.setSocketBufferSize(basicHttpParams, Math.max(i, i2));
        }
        ThreadSafeClientConnManager a = ConnectionManagerFactory.m65986a(clientConfiguration, basicHttpParams);
        SdkHttpClient sdkHttpClient = new SdkHttpClient(a, basicHttpParams);
        sdkHttpClient.setHttpRequestRetryHandler(HttpRequestNoRetryHandler.f6342a);
        sdkHttpClient.setRedirectHandler(new LocationHeaderNotRequiredRedirectHandler());
        if (clientConfiguration.m66376d() != null) {
            ConnRouteParams.setLocalAddress(basicHttpParams, clientConfiguration.m66376d());
        }
        Scheme scheme = new Scheme("http", PlainSocketFactory.getSocketFactory(), 80);
        SSLSocketFactory socketFactory = SSLSocketFactory.getSocketFactory();
        socketFactory.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
        Scheme scheme2 = new Scheme("https", socketFactory, 443);
        SchemeRegistry schemeRegistry = a.getSchemeRegistry();
        schemeRegistry.register(scheme);
        schemeRegistry.register(scheme2);
        String e = clientConfiguration.m66372e();
        int f = clientConfiguration.m66368f();
        if (e != null && f > 0) {
            Log log = AmazonHttpClient.f6238a;
            log.mo65847c("Configuring Proxy. Proxy Host: " + e + " Proxy Port: " + f);
            sdkHttpClient.getParams().setParameter("http.route.default-proxy", new HttpHost(e, f));
            String g = clientConfiguration.m66364g();
            String h = clientConfiguration.m66360h();
            String i3 = clientConfiguration.m66357i();
            String j = clientConfiguration.m66354j();
            if (!(g == null || h == null)) {
                sdkHttpClient.getCredentialsProvider().setCredentials(new AuthScope(e, f), new NTCredentials(g, h, j, i3));
            }
        }
        return sdkHttpClient;
    }

    /* loaded from: classes2.dex */
    private static final class LocationHeaderNotRequiredRedirectHandler extends DefaultRedirectHandler {
        private LocationHeaderNotRequiredRedirectHandler() {
        }

        public boolean isRedirectRequested(HttpResponse httpResponse, HttpContext httpContext) {
            int statusCode = httpResponse.getStatusLine().getStatusCode();
            if (httpResponse.getFirstHeader(C16310c.f50908v) == null && statusCode == 301) {
                return false;
            }
            return HttpClientFactory.super.isRedirectRequested(httpResponse, httpContext);
        }
    }
}
