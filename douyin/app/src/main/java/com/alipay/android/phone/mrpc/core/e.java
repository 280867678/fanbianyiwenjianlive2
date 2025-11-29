package com.alipay.android.phone.mrpc.core;

import org.apache.http.HttpResponse;
import org.apache.http.impl.client.DefaultRedirectHandler;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes.dex */
final class e extends DefaultRedirectHandler {

    /* renamed from: a  reason: collision with root package name */
    int f3047a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ d f3048b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(d dVar) {
        this.f3048b = dVar;
    }

    public final boolean isRedirectRequested(HttpResponse httpResponse, HttpContext httpContext) {
        int statusCode;
        this.f3047a++;
        boolean isRedirectRequested = e.super.isRedirectRequested(httpResponse, httpContext);
        if (isRedirectRequested || this.f3047a >= 5 || ((statusCode = httpResponse.getStatusLine().getStatusCode()) != 301 && statusCode != 302)) {
            return isRedirectRequested;
        }
        return true;
    }
}
