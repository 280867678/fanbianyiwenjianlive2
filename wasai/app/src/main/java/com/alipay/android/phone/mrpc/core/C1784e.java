package com.alipay.android.phone.mrpc.core;

import org.apache.http.HttpResponse;
import org.apache.http.impl.client.DefaultRedirectHandler;
import org.apache.http.protocol.HttpContext;

/* renamed from: com.alipay.android.phone.mrpc.core.e */
/* loaded from: classes.dex */
final class C1784e extends DefaultRedirectHandler {

    /* renamed from: a */
    int f7989a;

    /* renamed from: b */
    final /* synthetic */ C1783d f7990b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1784e(C1783d dVar) {
        this.f7990b = dVar;
    }

    public final boolean isRedirectRequested(HttpResponse httpResponse, HttpContext httpContext) {
        int statusCode;
        this.f7989a++;
        boolean isRedirectRequested = C1784e.super.isRedirectRequested(httpResponse, httpContext);
        if (isRedirectRequested || this.f7989a >= 5 || ((statusCode = httpResponse.getStatusLine().getStatusCode()) != 301 && statusCode != 302)) {
            return isRedirectRequested;
        }
        return true;
    }
}
