package com.hex.wanshiwu.v2.nidongde.yingtao.api;

import com.hex.wanshiwu.v2.nidongde.yingtao.util.YTHandler;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: YTInterceptor.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.yingtao.api.YTInterceptor */
/* loaded from: classes2.dex */
public final class YTInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.m3923c(chain, "chain");
        Request.Builder f = chain.mo2856y().m3157f();
        f.m3153a("User-Agent");
        f.m3152a("User-Agent", "okhttp/3.9.1");
        HashMap<String, String> headers = YTHandler.m9554a();
        Intrinsics.m3926b(headers, "headers");
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            f.m3152a(entry.getKey(), entry.getValue());
        }
        Response a = chain.mo2863a(f.m3155a());
        Intrinsics.m3926b(a, "chain.proceed(newRequestBuilder.build())");
        return a;
    }
}
