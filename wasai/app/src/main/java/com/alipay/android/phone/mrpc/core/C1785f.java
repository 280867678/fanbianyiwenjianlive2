package com.alipay.android.phone.mrpc.core;

import org.apache.http.HttpResponse;
import org.apache.http.conn.ConnectionKeepAliveStrategy;
import org.apache.http.protocol.HttpContext;

/* renamed from: com.alipay.android.phone.mrpc.core.f */
/* loaded from: classes.dex */
final class C1785f implements ConnectionKeepAliveStrategy {

    /* renamed from: a */
    final /* synthetic */ C1783d f7991a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C1785f(C1783d dVar) {
        this.f7991a = dVar;
    }

    public final long getKeepAliveDuration(HttpResponse httpResponse, HttpContext httpContext) {
        return 180000L;
    }
}
