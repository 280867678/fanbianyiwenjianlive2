package com.alipay.android.phone.mrpc.core;

import org.apache.http.HttpResponse;
import org.apache.http.impl.client.DefaultRedirectHandler;
import org.apache.http.protocol.HttpContext;

/* renamed from: com.alipay.android.phone.mrpc.core.e */
/* loaded from: classes.dex */
final class C1344e extends DefaultRedirectHandler {

    /* renamed from: a */
    int f9395a;

    /* renamed from: b */
    final /* synthetic */ C1343d f9396b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1344e(C1343d dVar) {
        this.f9396b = dVar;
    }

    public final boolean isRedirectRequested(HttpResponse httpResponse, HttpContext httpContext) {
        int statusCode;
        this.f9395a++;
        boolean isRedirectRequested = C1344e.super.isRedirectRequested(httpResponse, httpContext);
        if (isRedirectRequested || this.f9395a >= 5 || ((statusCode = httpResponse.getStatusLine().getStatusCode()) != 301 && statusCode != 302)) {
            return isRedirectRequested;
        }
        return true;
    }
}
