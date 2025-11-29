package com.alipay.android.phone.mrpc.core;

import com.alipay.android.phone.mrpc.core.C0879b;
import org.apache.http.client.RedirectHandler;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.ConnectionKeepAliveStrategy;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.BasicHttpContext;
import org.apache.http.protocol.BasicHttpProcessor;
import org.apache.http.protocol.HttpContext;

/* renamed from: com.alipay.android.phone.mrpc.core.d */
final class C0883d extends DefaultHttpClient {

    /* renamed from: a */
    final /* synthetic */ C0879b f786a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    C0883d(C0879b bVar, ClientConnectionManager clientConnectionManager, HttpParams httpParams) {
        super(clientConnectionManager, httpParams);
        this.f786a = bVar;
    }

    /* access modifiers changed from: protected */
    public final ConnectionKeepAliveStrategy createConnectionKeepAliveStrategy() {
        return new C0885f(this);
    }

    /* access modifiers changed from: protected */
    public final HttpContext createHttpContext() {
        BasicHttpContext basicHttpContext = new BasicHttpContext();
        basicHttpContext.setAttribute("http.authscheme-registry", getAuthSchemes());
        basicHttpContext.setAttribute("http.cookiespec-registry", getCookieSpecs());
        basicHttpContext.setAttribute("http.auth.credentials-provider", getCredentialsProvider());
        return basicHttpContext;
    }

    /* access modifiers changed from: protected */
    public final BasicHttpProcessor createHttpProcessor() {
        BasicHttpProcessor createHttpProcessor = C0883d.super.createHttpProcessor();
        createHttpProcessor.addRequestInterceptor(C0879b.f779c);
        createHttpProcessor.addRequestInterceptor(new C0879b.C0880a(this.f786a, (byte) 0));
        return createHttpProcessor;
    }

    /* access modifiers changed from: protected */
    public final RedirectHandler createRedirectHandler() {
        return new C0884e(this);
    }
}
