package com.hex.wanshiwu.v2.nidongde.qiyou.util;

import com.hex.wanshiwu.v2.nidongde.p361ks.util.KSResponseUtil;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* renamed from: com.hex.wanshiwu.v2.nidongde.qiyou.util.QiYouInterceptor */
/* loaded from: classes2.dex */
public class QiYouInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request.Builder f = chain.mo2856y().m3157f();
        f.m3153a("User-Agent");
        f.m3152a("Accept-Language", "zh-CN,zh;q=0.8");
        f.m3152a("User-Agent", "okhttp-okgo/jeasonlzy");
        Response a = chain.mo2863a(f.m3155a());
        try {
            return a.m3124i().m3111a(ResponseBody.m3101a(a.m3134a().mo223f(), KSResponseUtil.m12792a(new JSONObject(a.m3134a().m3096h()).getString("data"), "e79465cfbb39cjdusihcuekd3b066a6e"))).m3122a();
        } catch (Exception e) {
            e.printStackTrace();
            throw new IOException();
        }
    }
}
