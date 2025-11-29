package com.hex.wanshiwu.v2.nidongde.tom.api;

import com.hex.wanshiwu.v2.nidongde.tom.util.TomDecrypt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* compiled from: TomInterceptor.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tom.api.TomInterceptor */
/* loaded from: classes2.dex */
public final class TomInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.m3923c(chain, "chain");
        Response a = chain.mo2863a(chain.mo2856y());
        ResponseBody a2 = a.m3134a();
        Intrinsics.m3934a(a2);
        String a3 = TomDecrypt.m10815a(a2.m3096h());
        ResponseBody a4 = a.m3134a();
        Intrinsics.m3934a(a4);
        Response a5 = a.m3124i().m3111a(ResponseBody.m3101a(a4.mo223f(), a3)).m3122a();
        Intrinsics.m3926b(a5, "response.newBuilder().body(body).build()");
        return a5;
    }
}
