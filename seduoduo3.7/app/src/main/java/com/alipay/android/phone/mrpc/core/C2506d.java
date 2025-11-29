package com.alipay.android.phone.mrpc.core;

import com.alipay.android.phone.mrpc.core.C2502b;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.client.RedirectHandler;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.ConnectionKeepAliveStrategy;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.BasicHttpProcessor;
import org.apache.http.protocol.HttpContext;

/* renamed from: com.alipay.android.phone.mrpc.core.d */
/* loaded from: classes.dex */
public final class C2506d extends DefaultHttpClient {

    /* renamed from: a */
    public final /* synthetic */ C2502b f8637a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2506d(C2502b bVar, ClientConnectionManager clientConnectionManager, HttpParams httpParams) {
        super(clientConnectionManager, httpParams);
        this.f8637a = bVar;
    }

    @Override // org.apache.http.impl.client.AbstractHttpClient
    public final ConnectionKeepAliveStrategy createConnectionKeepAliveStrategy() {
        return new C2508f(this);
    }

    @Override // org.apache.http.impl.client.AbstractHttpClient
    public final HttpContext createHttpContext() {
        BasicHttpContext basicHttpContext = new BasicHttpContext();
        basicHttpContext.mo488a("http.authscheme-registry", getAuthSchemes());
        basicHttpContext.mo488a("http.cookiespec-registry", getCookieSpecs());
        basicHttpContext.mo488a("http.auth.credentials-provider", getCredentialsProvider());
        return basicHttpContext;
    }

    @Override // org.apache.http.impl.client.DefaultHttpClient, org.apache.http.impl.client.AbstractHttpClient
    public final BasicHttpProcessor createHttpProcessor() {
        HttpRequestInterceptor httpRequestInterceptor;
        BasicHttpProcessor createHttpProcessor = super.createHttpProcessor();
        httpRequestInterceptor = C2502b.f8630c;
        createHttpProcessor.m535b(httpRequestInterceptor);
        createHttpProcessor.m535b(new C2502b.C2503a(this.f8637a, (byte) 0));
        return createHttpProcessor;
    }

    @Override // org.apache.http.impl.client.AbstractHttpClient
    public final RedirectHandler createRedirectHandler() {
        return new C2507e(this);
    }
}
