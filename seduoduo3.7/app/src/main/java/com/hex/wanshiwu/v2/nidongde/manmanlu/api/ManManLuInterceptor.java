package com.hex.wanshiwu.v2.nidongde.manmanlu.api;

import com.hex.wanshiwu.v2.nidongde.manmanlu.util.ManManLuDecryptUtil;
import com.hex.wanshiwu.v2.nidongde.manmanlu.util.ManManLuHandler;
import java.io.IOException;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.api.ManManLuInterceptor */
/* loaded from: classes2.dex */
public class ManManLuInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request y = chain.mo2856y();
        Request.Builder f = y.m3157f();
        Map<String, String> a = ManManLuHandler.f30967a.m11972a(y.m3156g().m3272c().substring(1));
        f.m3153a("user-agent");
        for (Map.Entry<String, String> entry : a.entrySet()) {
            f.m3152a(entry.getKey(), entry.getValue());
        }
        if (!ManManLuHandler.f30967a.m11970c().isEmpty()) {
            f.m3152a("authorization", "Bearer " + ManManLuHandler.f30967a.m11970c());
        }
        Response a2 = chain.mo2863a(f.m3155a());
        if (a2.m3133a("x-response-length") == null) {
            return a2;
        }
        return a2.m3124i().m3111a(ResponseBody.m3101a(a2.m3134a().mo223f(), ManManLuDecryptUtil.m11976a(a2.m3134a().m3096h(), a2.m3133a("x-response-length")))).m3122a();
    }
}
