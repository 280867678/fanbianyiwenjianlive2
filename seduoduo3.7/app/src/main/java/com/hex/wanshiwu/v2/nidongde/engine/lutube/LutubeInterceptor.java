package com.hex.wanshiwu.v2.nidongde.engine.lutube;

import com.hex.wanshiwu.v2.config.AppConst;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeInterceptor */
/* loaded from: classes2.dex */
public class LutubeInterceptor implements Interceptor {

    /* renamed from: a */
    public static String f29622a = "";

    /* renamed from: a */
    public final boolean m13761a(String str) {
        return AppConst.LutubeConfig.f28833b.contains(str) || AppConst.LutubeConfig.f28834c.contains(str) || AppConst.LutubeConfig.f28835d.contains(str);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        String a;
        Request y = chain.mo2856y();
        if (m13761a(y.m3156g().m3264g()) && !f29622a.isEmpty()) {
            Request.Builder f = y.m3157f();
            y = f.m3152a("cookie", "lu_s=" + f29622a).m3155a();
        }
        Response a2 = chain.mo2863a(y);
        if (m13761a(a2.m3136U().m3156g().m3264g()) && (a = a2.m3133a("Set-Cookie")) != null && a.contains("lu_s")) {
            f29622a = a.substring(5);
        }
        return a2.m3133a("x-vtag") == null ? a2 : a2.m3124i().m3111a(ResponseBody.m3101a(a2.m3134a().mo223f(), Lutube.m13789a(a2.m3133a("x-vtag"), a2.m3134a().m3096h()))).m3122a();
    }
}
