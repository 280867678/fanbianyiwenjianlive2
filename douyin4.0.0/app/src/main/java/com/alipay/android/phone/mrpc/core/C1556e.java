package com.alipay.android.phone.mrpc.core;

import org.apache.http.HttpResponse;
import org.apache.http.impl.client.DefaultRedirectHandler;
import org.apache.http.protocol.HttpContext;

/* renamed from: com.alipay.android.phone.mrpc.core.e */
/* loaded from: classes.dex */
final class C1556e extends DefaultRedirectHandler {

    /* renamed from: a */
    int f10925a;

    /* renamed from: b */
    final /* synthetic */ C1555d f10926b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1556e(C1555d dVar) {
        this.f10926b = dVar;
    }

    public final boolean isRedirectRequested(HttpResponse httpResponse, HttpContext httpContext) {
        int statusCode;
        this.f10925a++;
        boolean isRedirectRequested = C1556e.super.isRedirectRequested(httpResponse, httpContext);
        if (isRedirectRequested || this.f10925a >= 5 || ((statusCode = httpResponse.getStatusLine().getStatusCode()) != 301 && statusCode != 302)) {
            return isRedirectRequested;
        }
        return true;
    }
}
