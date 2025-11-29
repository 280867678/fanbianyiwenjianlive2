package com.hex.wanshiwu.v2.nidongde.xiangyao.api;

import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.nidongde.xiangyao.util.XiangYaoResponseDecrypt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* compiled from: XiangYaoInterceptor.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiangyao.api.XiangYaoInterceptor */
/* loaded from: classes2.dex */
public final class XiangYaoInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        String h;
        Intrinsics.m3923c(chain, "chain");
        Request.Builder f = chain.mo2856y().m3157f();
        f.m3153a("User-Agent");
        f.m3152a("User-Agent", AppConst.XiangYaoConfig.f28944c);
        Response a = chain.mo2863a(f.m3155a());
        ResponseBody a2 = a.m3134a();
        String str = "";
        if (!(a2 == null || (h = a2.m3096h()) == null)) {
            try {
                String a3 = XiangYaoResponseDecrypt.m10158a(h);
                Intrinsics.m3926b(a3, "decrypt(this)");
                str = a3;
            } catch (Exception unused) {
            }
        }
        Response.Builder i = a.m3124i();
        ResponseBody a4 = a.m3134a();
        Intrinsics.m3934a(a4);
        Response a5 = i.m3111a(ResponseBody.m3101a(a4.mo223f(), str)).m3122a();
        Intrinsics.m3926b(a5, "response.newBuilder().body(\n            ResponseBody.create(\n                response.body()!!.contentType(),\n                decryptContent\n            )\n        ).build()");
        return a5;
    }
}
