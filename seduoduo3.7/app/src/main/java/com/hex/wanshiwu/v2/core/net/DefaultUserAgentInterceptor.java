package com.hex.wanshiwu.v2.core.net;

import com.hex.wanshiwu.v2.core.cache.InMemoryRepo;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* renamed from: com.hex.wanshiwu.v2.core.net.DefaultUserAgentInterceptor */
/* loaded from: classes2.dex */
public class DefaultUserAgentInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request y = chain.mo2856y();
        Request.Builder f = y.m3157f();
        if (y.m3163a("User-Agent") == null) {
            f.m3146b("User-Agent", InMemoryRepo.m14647c().f29017g + "okhttp/3.14.9");
        }
        return chain.mo2863a(f.m3155a());
    }
}
