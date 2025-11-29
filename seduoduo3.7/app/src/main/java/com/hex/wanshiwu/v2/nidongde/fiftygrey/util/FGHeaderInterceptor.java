package com.hex.wanshiwu.v2.nidongde.fiftygrey.util;

import com.hex.wanshiwu.v2.config.AppConst;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: FGHeaderInterceptor.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.util.FGHeaderInterceptor */
/* loaded from: classes2.dex */
public final class FGHeaderInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.m3923c(chain, "chain");
        Request y = chain.mo2856y();
        String TOKEN = AppConst.FGConfig.f28774a;
        Intrinsics.m3926b(TOKEN, "TOKEN");
        if (TOKEN.length() > 0) {
            y = y.m3157f().m3152a("token", AppConst.FGConfig.f28774a).m3155a();
        }
        Response a = chain.mo2863a(y);
        Intrinsics.m3926b(a, "chain.proceed(originalRequest)");
        return a;
    }
}
