package com.hex.wanshiwu.v2.nidongde.xiaozhu.api;

import com.hex.wanshiwu.v2.config.AppConst;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: XiaoZhuInterceptor.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiaozhu.api.XiaoZhuInterceptor */
/* loaded from: classes2.dex */
public final class XiaoZhuInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.m3923c(chain, "chain");
        Request.Builder f = chain.mo2856y().m3157f();
        f.m3152a("Origin", AppConst.XiaoZhuConfig.f28947a);
        f.m3152a("Referer", AppConst.XiaoZhuConfig.f28947a);
        f.m3152a("pv", AppConst.XiaoZhuConfig.f28950d);
        Response a = chain.mo2863a(f.m3155a());
        Intrinsics.m3926b(a, "chain.proceed(requestBuilder.build())");
        return a;
    }
}
