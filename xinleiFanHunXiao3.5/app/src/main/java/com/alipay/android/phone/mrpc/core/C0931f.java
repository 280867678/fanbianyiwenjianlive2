package com.alipay.android.phone.mrpc.core;

import org.apache.http.HttpResponse;
import org.apache.http.conn.ConnectionKeepAliveStrategy;
import org.apache.http.protocol.HttpContext;

/* renamed from: com.alipay.android.phone.mrpc.core.f */
/* loaded from: classes.dex */
final class C0931f implements ConnectionKeepAliveStrategy {

    /* renamed from: a */
    final /* synthetic */ C0929d f122a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0931f(C0929d dVar) {
        this.f122a = dVar;
    }

    public final long getKeepAliveDuration(HttpResponse httpResponse, HttpContext httpContext) {
        return 180000L;
    }
}
