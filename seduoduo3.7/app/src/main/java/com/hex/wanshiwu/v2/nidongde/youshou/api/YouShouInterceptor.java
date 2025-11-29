package com.hex.wanshiwu.v2.nidongde.youshou.api;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouDecryptUtil;
import com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouHeaderUtil;
import java.io.IOException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* compiled from: YouShouInterceptor.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.api.YouShouInterceptor */
/* loaded from: classes2.dex */
public final class YouShouInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.m3923c(chain, "chain");
        Request.Builder f = chain.mo2856y().m3157f();
        f.m3153a("User-Agent");
        for (Map.Entry<String, String> entry : YouShouHeaderUtil.f32105a.m9445a().entrySet()) {
            f.m3152a(entry.getKey(), entry.getValue());
        }
        Response a = chain.mo2863a(f.m3155a());
        ResponseBody a2 = a.m3134a();
        Intrinsics.m3934a(a2);
        try {
            String a3 = YouShouDecryptUtil.m9455a(AppConst.YouShouConfig.f28995f, AppConst.YouShouConfig.f28994e, a2.m3096h());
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
