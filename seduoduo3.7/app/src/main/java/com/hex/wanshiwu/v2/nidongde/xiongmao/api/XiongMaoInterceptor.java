package com.hex.wanshiwu.v2.nidongde.xiongmao.api;

import com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoRequestHelper;
import java.net.URLDecoder;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.FormBody;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: XiongMaoInterceptor.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.api.XiongMaoInterceptor */
/* loaded from: classes2.dex */
public final class XiongMaoInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.m3923c(chain, "chain");
        Request y = chain.mo2856y();
        Request.Builder f = y.m3157f();
        f.m3153a("User-Agent");
        f.m3152a("User-Agent", "okhttp/4.9.0");
        RequestBody a = y.m3165a();
        FormBody formBody = a instanceof FormBody ? (FormBody) a : null;
        StringBuilder sb = new StringBuilder();
        if (formBody != null) {
            for (int i = 0; i < formBody.m3317e(); i++) {
                sb.append(formBody.m3320a(i));
                sb.append("=");
                sb.append(URLDecoder.decode(formBody.m3318b(i)));
                sb.append("&");
            }
        }
        XiongMaoRequestHelper xiongMaoRequestHelper = XiongMaoRequestHelper.f31976a;
        String substring = sb.substring(0, sb.length() - 1);
        Intrinsics.m3926b(substring, "requestParams.substring(0, requestParams.length - 1)");
        String httpUrl = y.m3156g().toString();
        Intrinsics.m3926b(httpUrl, "request.url().toString()");
        f.m3147b(xiongMaoRequestHelper.m9745a(substring, httpUrl));
        Response a2 = chain.mo2863a(f.m3155a());
        Intrinsics.m3926b(a2, "chain.proceed(newRequestBuilder.build())");
        return a2;
    }
}
