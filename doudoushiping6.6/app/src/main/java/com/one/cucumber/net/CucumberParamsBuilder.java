package com.one.cucumber.net;

import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.xutils.http.RequestParams;
import org.xutils.http.annotation.HttpRequest;
import org.xutils.http.app.ParamsBuilder;

/* loaded from: classes4.dex */
public class CucumberParamsBuilder implements ParamsBuilder {
    private static SSLSocketFactory trustAllSSlSocketFactory;
    private HashMap<String, String> headers;

    @Override // org.xutils.http.app.ParamsBuilder
    public String buildCacheKey(RequestParams requestParams, String[] strArr) {
        return null;
    }

    @Override // org.xutils.http.app.ParamsBuilder
    public void buildSign(RequestParams requestParams, String[] strArr) {
    }

    @Override // org.xutils.http.app.ParamsBuilder
    public String buildUri(RequestParams requestParams, HttpRequest httpRequest) {
        return requestParams.getUri();
    }

    @Override // org.xutils.http.app.ParamsBuilder
    public SSLSocketFactory getSSLSocketFactory() {
        return getTrustAllSSLSocketFactory();
    }

    @Override // org.xutils.http.app.ParamsBuilder
    public void buildParams(RequestParams requestParams) {
        HttpsURLConnection.setDefaultHostnameVerifier(new HostnameVerifier() { // from class: com.one.cucumber.net.CucumberParamsBuilder.1
            @Override // javax.net.ssl.HostnameVerifier
            public boolean verify(String str, SSLSession sSLSession) {
                return true;
            }
        });
        commonHeader(requestParams);
    }

    public void commonHeader(RequestParams requestParams) {
        setHeaders(C8911g.f29088x, "application/json");
        setHeaders("Authorization", C10633an.m36595a().m36569e());
        setHeaders(C8911g.f29067c, C10680c.m36289h());
        setHeaders(C8911g.f29071g, C10680c.m36281l());
        setHeaders(C8911g.f29072h, "");
        setHeaders(C8911g.f29073i, UUID.randomUUID().toString() + System.currentTimeMillis());
        setHeaders(C8911g.f29074j, C8911g.f29012V);
        setHeaders(C8911g.f29075k, System.currentTimeMillis() + "");
        setHeaders(C8911g.f29076l, ((new Random().nextInt(100000000) % 90000001) + 10000000) + "");
        setHeaders(C8911g.f29090z, "2");
        setHeaders("release", C10680c.m36267s() + "");
        setHeaders(C8911g.f28991A, C8915i.f29237c);
        if (C8915i.f29131a) {
            setHeaders("wearefamily", "ten");
        }
        if (C10680c.m36258z()) {
            setHeaders("what", "1");
        }
        setHeader(requestParams);
    }

    public void setHeader(RequestParams requestParams) {
        for (Map.Entry<String, String> entry : this.headers.entrySet()) {
            requestParams.setHeader(entry.getKey(), entry.getValue());
        }
    }

    public HashMap<String, String> gHeaders() {
        if (this.headers == null) {
            this.headers = new HashMap<>();
        }
        return this.headers;
    }

    public void setHeaders(String str, String str2) {
        if (this.headers == null) {
            this.headers = new HashMap<>();
        }
        this.headers.put(str, str2);
    }

    public static SSLSocketFactory getTrustAllSSLSocketFactory() {
        if (trustAllSSlSocketFactory == null) {
            synchronized (CucumberParamsBuilder.class) {
                if (trustAllSSlSocketFactory == null) {
                    TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: com.one.cucumber.net.CucumberParamsBuilder.2
                        @Override // javax.net.ssl.X509TrustManager
                        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
                        }

                        @Override // javax.net.ssl.X509TrustManager
                        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
                        }

                        @Override // javax.net.ssl.X509TrustManager
                        public X509Certificate[] getAcceptedIssuers() {
                            return null;
                        }
                    }};
                    SSLContext sSLContext = SSLContext.getInstance("TLS");
                    sSLContext.init(null, trustManagerArr, null);
                    trustAllSSlSocketFactory = sSLContext.getSocketFactory();
                }
            }
        }
        return trustAllSSlSocketFactory;
    }
}
