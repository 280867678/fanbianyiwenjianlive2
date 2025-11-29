package com.alipay.android.phone.mrpc.core;

import org.apache.http.HttpResponse;
import org.apache.http.conn.ConnectionKeepAliveStrategy;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes2.dex */
final class f implements ConnectionKeepAliveStrategy {

    /* renamed from: a */
    final /* synthetic */ d f288a;

    public f(d dVar) {
        this.f288a = dVar;
    }

    public final long getKeepAliveDuration(HttpResponse httpResponse, HttpContext httpContext) {
        return 180000L;
    }
}
