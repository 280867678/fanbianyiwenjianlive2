package com.hex.wanshiwu.v2.nidongde.riye.api;

import com.hex.wanshiwu.v2.nidongde.riye.util.RiYeDecryptUtil;
import com.hex.wanshiwu.v2.nidongde.riye.util.RiYeHeaderUtil;
import java.io.IOException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* compiled from: RiYeInterceptor.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.api.RiYeInterceptor */
/* loaded from: classes2.dex */
public final class RiYeInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.m3923c(chain, "chain");
        Request.Builder f = chain.mo2856y().m3157f();
        f.m3153a("User-Agent");
        for (Map.Entry<String, String> entry : RiYeHeaderUtil.f31202a.m11403a().entrySet()) {
            f.m3152a(entry.getKey(), entry.getValue());
        }
        Response a = chain.mo2863a(f.m3155a());
        ResponseBody a2 = a.m3134a();
        Intrinsics.m3934a(a2);
        try {
            String b = RiYeDecryptUtil.m11407b(a2.m3096h());
            ResponseBody a3 = a.m3134a();
            Intrinsics.m3934a(a3);
            Response a4 = a.m3124i().m3111a(ResponseBody.m3101a(a3.mo223f(), b)).m3122a();
            Intrinsics.m3926b(a4, "response.newBuilder().body(body).build()");
            return a4;
        } catch (Exception e) {
            e.printStackTrace();
            throw new IOException();
        }
    }
}
