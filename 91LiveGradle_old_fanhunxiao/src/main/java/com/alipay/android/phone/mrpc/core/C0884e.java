package com.alipay.android.phone.mrpc.core;

import org.apache.http.HttpResponse;
import org.apache.http.impl.client.DefaultRedirectHandler;
import org.apache.http.protocol.HttpContext;

/* renamed from: com.alipay.android.phone.mrpc.core.e */
final class C0884e extends DefaultRedirectHandler {

    /* renamed from: a */
    int f787a;

    /* renamed from: b */
    final /* synthetic */ C0883d f788b;

    C0884e(C0883d dVar) {
        this.f788b = dVar;
    }

    public final boolean isRedirectRequested(HttpResponse httpResponse, HttpContext httpContext) {
        int statusCode;
        this.f787a++;
        boolean isRedirectRequested = C0884e.super.isRedirectRequested(httpResponse, httpContext);
        if (isRedirectRequested || this.f787a >= 5 || ((statusCode = httpResponse.getStatusLine().getStatusCode()) != 301 && statusCode != 302)) {
            return isRedirectRequested;
        }
        return true;
    }
}
