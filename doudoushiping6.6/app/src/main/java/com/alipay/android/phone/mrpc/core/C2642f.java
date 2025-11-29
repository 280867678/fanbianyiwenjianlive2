package com.alipay.android.phone.mrpc.core;

import org.apache.http.HttpResponse;
import org.apache.http.conn.ConnectionKeepAliveStrategy;
import org.apache.http.protocol.HttpContext;

/* renamed from: com.alipay.android.phone.mrpc.core.f */
/* loaded from: classes2.dex */
final class C2642f implements ConnectionKeepAliveStrategy {

    /* renamed from: a */
    final /* synthetic */ C2640d f5169a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2642f(C2640d dVar) {
        this.f5169a = dVar;
    }

    public final long getKeepAliveDuration(HttpResponse httpResponse, HttpContext httpContext) {
        return 180000L;
    }
}
