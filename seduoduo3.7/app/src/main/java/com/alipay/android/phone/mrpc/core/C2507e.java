package com.alipay.android.phone.mrpc.core;

import org.apache.http.HttpResponse;
import org.apache.http.impl.client.DefaultRedirectHandler;
import org.apache.http.protocol.HttpContext;

/* renamed from: com.alipay.android.phone.mrpc.core.e */
/* loaded from: classes.dex */
public final class C2507e extends DefaultRedirectHandler {

    /* renamed from: a */
    public int f8638a;

    /* renamed from: b */
    public final /* synthetic */ C2506d f8639b;

    public C2507e(C2506d dVar) {
        this.f8639b = dVar;
    }

    @Override // org.apache.http.impl.client.DefaultRedirectHandler, org.apache.http.client.RedirectHandler
    public final boolean isRedirectRequested(HttpResponse httpResponse, HttpContext httpContext) {
        int d;
        this.f8638a++;
        boolean isRedirectRequested = super.isRedirectRequested(httpResponse, httpContext);
        if (isRedirectRequested || this.f8638a >= 5 || ((d = httpResponse.mo696f().mo679d()) != 301 && d != 302)) {
            return isRedirectRequested;
        }
        return true;
    }
}
