package org.apache.http.client.fluent;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.SSLContext;
import org.apache.http.client.AuthCache;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.CookieStore;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.client.HttpClient;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.config.RegistryBuilder;
import org.apache.http.conn.HttpClientConnectionManager;
import org.apache.http.conn.socket.PlainConnectionSocketFactory;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.SSLInitializationException;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;

/* loaded from: classes3.dex */
public class Executor {

    /* renamed from: a */
    public static final PoolingHttpClientConnectionManager f42680a;

    /* renamed from: b */
    public static final HttpClient f42681b;

    /* renamed from: c */
    public final HttpClient f42682c;

    /* renamed from: d */
    public volatile AuthCache f42683d;

    /* renamed from: e */
    public volatile CredentialsProvider f42684e;

    /* renamed from: f */
    public volatile CookieStore f42685f;

    static {
        SSLConnectionSocketFactory sSLConnectionSocketFactory = null;
        try {
            try {
                sSLConnectionSocketFactory = SSLConnectionSocketFactory.m1790c();
            } catch (SecurityException | KeyManagementException | NoSuchAlgorithmException unused) {
            }
        } catch (SSLInitializationException unused2) {
            SSLContext sSLContext = SSLContext.getInstance(SSLSocketFactory.TLS);
            sSLContext.init(null, null, null);
            sSLConnectionSocketFactory = new SSLConnectionSocketFactory(sSLContext);
        }
        RegistryBuilder a = RegistryBuilder.m1873b().m1874a("http", PlainConnectionSocketFactory.m1815a());
        if (sSLConnectionSocketFactory == null) {
            sSLConnectionSocketFactory = SSLConnectionSocketFactory.m1792b();
        }
        f42680a = new PoolingHttpClientConnectionManager(a.m1874a("https", sSLConnectionSocketFactory).m1875a());
        f42680a.m1008a(100);
        f42680a.m990e(200);
        f42680a.m989f(1000);
        f42681b = HttpClientBuilder.m1454b().m1456a((HttpClientConnectionManager) f42680a).m1459a();
    }

    /* renamed from: a */
    public Response m2013a(Request request) throws ClientProtocolException, IOException {
        HttpClientContext e = HttpClientContext.m1979e();
        if (this.f42684e != null) {
            e.mo488a("http.auth.credentials-provider", this.f42684e);
        }
        if (this.f42683d != null) {
            e.mo488a("http.auth.auth-cache", this.f42683d);
        }
        if (this.f42685f != null) {
            e.mo488a("http.cookie-store", this.f42685f);
        }
        return new Response(request.m2011a(this.f42682c, e));
    }
}
