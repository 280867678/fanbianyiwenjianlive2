package com.hex.wanshiwu.v2.nidongde.lsj.api;

import com.hex.wanshiwu.v2.nidongde.lsj.util.LSJRequestHandler;
import com.hex.wanshiwu.v2.repository.SPRepo;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: LSJInterceptor.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.LSJInterceptor */
/* loaded from: classes2.dex */
public final class LSJInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.m3923c(chain, "chain");
        Request.Builder f = chain.mo2856y().m3157f();
        f.m3153a("User-Agent");
        HashMap<String, String> headers = LSJRequestHandler.m12454a();
        Intrinsics.m3926b(headers, "headers");
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            String key = entry.getKey();
            Intrinsics.m3926b(key, "header.key");
            String lowerCase = key.toLowerCase();
            Intrinsics.m3926b(lowerCase, "(this as java.lang.String).toLowerCase()");
            f.m3152a(lowerCase, entry.getValue());
        }
        Response response = chain.mo2863a(f.m3155a());
        if (response.m3130c() == 301) {
            SPRepo.m9034S().m8992o("");
            SPRepo.m9034S().m8994n("");
        }
        Intrinsics.m3926b(response, "response");
        return response;
    }
}
