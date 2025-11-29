package com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: TianMeiFakeInterceptor.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeInterceptor */
/* loaded from: classes2.dex */
public final class TianMeiFakeInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.m3923c(chain, "chain");
        Request.Builder f = chain.mo2856y().m3157f();
        f.m3153a("User-Agent");
        f.m3152a("User-Agent", "okhttp/3.9.0");
        f.m3152a("Referer", "https://www.hahaha.hehe/");
        Response a = chain.mo2863a(f.m3155a());
        Intrinsics.m3926b(a, "chain.proceed(newRequestBuilder.build())");
        return a;
    }
}
