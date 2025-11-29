package com.hex.wanshiwu.v2.nidongde.zyd.api;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.zyd.util.ZYDDecrypt;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* compiled from: ZYDInterceptor.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.ZYDInterceptor */
/* loaded from: classes2.dex */
public final class ZYDInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.m3923c(chain, "chain");
        Request.Builder f = chain.mo2856y().m3157f();
        f.m3153a("User-Agent");
        f.m3152a("User-Agent", "okhttp-okgo/jeasonlzy");
        f.m3152a("accept-language", "zh-CN,zh;q=0.8");
        String httpUrl = chain.mo2856y().m3156g().toString();
        Intrinsics.m3926b(httpUrl, "chain.request().url().toString()");
        if (!StringsKt__StringsKt.m3696a((CharSequence) httpUrl, (CharSequence) "login", false, 2, (Object) null)) {
            String httpUrl2 = chain.mo2856y().m3156g().toString();
            Intrinsics.m3926b(httpUrl2, "chain.request().url().toString()");
            if (StringsKt__StringsKt.m3696a((CharSequence) httpUrl2, (CharSequence) "get_ip", false, 2, (Object) null)) {
                f.m3152a("token", AppConst.ZYDConfig.f29002d).m3155a();
            }
        }
        Response a = chain.mo2863a(f.m3155a());
        ResponseBody a2 = a.m3134a();
        Intrinsics.m3934a(a2);
        try {
            String a3 = ZYDDecrypt.m9186a(a2.m3096h(), "AbpDspjkVNnnXVwg", "tSKANBW7rhGW5hN3");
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
