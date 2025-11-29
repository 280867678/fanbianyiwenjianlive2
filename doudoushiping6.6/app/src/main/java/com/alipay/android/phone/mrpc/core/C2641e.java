package com.alipay.android.phone.mrpc.core;

import org.apache.http.HttpResponse;
import org.apache.http.impl.client.DefaultRedirectHandler;
import org.apache.http.protocol.HttpContext;

/* renamed from: com.alipay.android.phone.mrpc.core.e */
/* loaded from: classes2.dex */
final class C2641e extends DefaultRedirectHandler {

    /* renamed from: a */
    int f5167a;

    /* renamed from: b */
    final /* synthetic */ C2640d f5168b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2641e(C2640d dVar) {
        this.f5168b = dVar;
    }

    public final boolean isRedirectRequested(HttpResponse httpResponse, HttpContext httpContext) {
        int statusCode;
        this.f5167a++;
        boolean isRedirectRequested = C2641e.super.isRedirectRequested(httpResponse, httpContext);
        if (isRedirectRequested || this.f5167a >= 5 || ((statusCode = httpResponse.getStatusLine().getStatusCode()) != 301 && statusCode != 302)) {
            return isRedirectRequested;
        }
        return true;
    }
}
