package com.hex.wanshiwu.v2.nidongde.lailiao.api;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.lailiao.util.LaiLiaoHeaderEncryptUtil;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaiLiaoInterceptor.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.api.LaiLiaoInterceptor */
/* loaded from: classes2.dex */
public final class LaiLiaoInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.m3923c(chain, "chain");
        Request.Builder f = chain.mo2856y().m3157f();
        f.m3153a("User-Agent");
        f.m3152a("User-Agent", AppConst.LaiLiaoConfig.f28826b);
        f.m3152a("Time", String.valueOf(System.currentTimeMillis() / 1000));
        f.m3152a("Rand", AppConst.LaiLiaoConfig.f28830f);
        f.m3152a("Sign", LaiLiaoHeaderEncryptUtil.m12671a(AppConst.LaiLiaoConfig.f28829e, AppConst.LaiLiaoConfig.f28830f));
        f.m3152a("Referer", AppConst.LaiLiaoConfig.f28829e);
        Response a = chain.mo2863a(f.m3155a());
        Intrinsics.m3926b(a, "chain.proceed(newRequestBuilder.build())");
        return a;
    }
}
