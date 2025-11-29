package com.hex.wanshiwu.v2.nidongde.ningmeng.util;

import android.os.Build;
import com.hex.wanshiwu.v2.config.AppConst;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: NingMengHeaderInterceptor.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.util.NingMengHeaderInterceptor */
/* loaded from: classes2.dex */
public final class NingMengHeaderInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.m3923c(chain, "chain");
        Request.Builder f = chain.mo2856y().m3157f();
        f.m3153a("User-Agent");
        f.m3152a("App-Type", AppConst.NingMengConfig.f28881d);
        String TOKEN = AppConst.NingMengConfig.f28879b;
        Intrinsics.m3926b(TOKEN, "TOKEN");
        if (TOKEN.length() > 0) {
            f.m3152a("token", AppConst.NingMengConfig.f28879b);
            f.m3152a("App-Version", AppConst.NingMengConfig.f28879b);
            f.m3152a("User-Agent", Intrinsics.m3930a("Android", (Object) Build.VERSION.RELEASE));
        }
        Response a = chain.mo2863a(f.m3155a());
        Intrinsics.m3926b(a, "chain.proceed(requestBuilder.build())");
        return a;
    }
}
