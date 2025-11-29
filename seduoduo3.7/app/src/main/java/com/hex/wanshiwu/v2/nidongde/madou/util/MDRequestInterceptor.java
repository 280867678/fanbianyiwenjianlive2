package com.hex.wanshiwu.v2.nidongde.madou.util;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* compiled from: MDRequestInterceptor.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.util.MDRequestInterceptor */
/* loaded from: classes2.dex */
public final class MDRequestInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.m3923c(chain, "chain");
        Request.Builder f = chain.mo2856y().m3157f();
        f.m3153a("User-Agent");
        f.m3152a("User-Agent", "okhttp/3.12.0");
        Response a = chain.mo2863a(f.m3155a());
        ResponseBody a2 = a.m3134a();
        Intrinsics.m3934a(a2);
        try {
            String a3 = MaDouUtil.m12086a(a2.m3096h());
            ResponseBody a4 = a.m3134a();
            Intrinsics.m3934a(a4);
            Response a5 = a.m3124i().m3111a(ResponseBody.m3101a(a4.mo223f(), a3)).m3122a();
            Intrinsics.m3926b(a5, "response.newBuilder().body(body).build()");
            return a5;
        } catch (Exception e) {
            e.printStackTrace();
            throw new IOException();
        }
    }
}
