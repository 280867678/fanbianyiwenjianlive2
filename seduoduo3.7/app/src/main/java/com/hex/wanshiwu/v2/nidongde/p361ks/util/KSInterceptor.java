package com.hex.wanshiwu.v2.nidongde.p361ks.util;

import com.hex.wanshiwu.v2.config.AppConst;
import java.io.IOException;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.util.KSInterceptor */
/* loaded from: classes2.dex */
public class KSInterceptor implements Interceptor {

    /* renamed from: a */
    public boolean f30348a;

    public KSInterceptor(boolean z) {
        this.f30348a = false;
        this.f30348a = z;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request.Builder f = chain.mo2856y().m3157f();
        f.m3153a("User-Agent");
        for (Map.Entry<String, String> entry : AppConst.KSConfig.f28815g.entrySet()) {
            f.m3152a(entry.getKey(), entry.getValue());
        }
        Response a = chain.mo2863a(f.m3155a());
        try {
            return a.m3124i().m3111a(ResponseBody.m3101a(a.m3134a().mo223f(), KSResponseUtil.m12791b(new JSONObject(a.m3134a().m3096h()).getString("data")))).m3122a();
        } catch (Exception e) {
            e.printStackTrace();
            throw new IOException();
        }
    }

    public KSInterceptor() {
        this.f30348a = false;
    }
}
