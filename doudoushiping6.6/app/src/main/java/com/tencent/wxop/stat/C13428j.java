package com.tencent.wxop.stat;

import org.apache.http.HttpResponse;
import org.apache.http.impl.client.DefaultConnectionKeepAliveStrategy;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.j */
/* loaded from: classes5.dex */
public class C13428j extends DefaultConnectionKeepAliveStrategy {

    /* renamed from: a */
    final /* synthetic */ C13427i f46981a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C13428j(C13427i iVar) {
        this.f46981a = iVar;
    }

    public long getKeepAliveDuration(HttpResponse httpResponse, HttpContext httpContext) {
        long keepAliveDuration = C13428j.super.getKeepAliveDuration(httpResponse, httpContext);
        if (keepAliveDuration == -1) {
            return 30000L;
        }
        return keepAliveDuration;
    }
}
