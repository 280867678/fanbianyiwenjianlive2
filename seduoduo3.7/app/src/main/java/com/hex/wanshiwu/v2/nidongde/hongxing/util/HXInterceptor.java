package com.hex.wanshiwu.v2.nidongde.hongxing.util;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.util.HXInterceptor */
/* loaded from: classes2.dex */
public class HXInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Response a = chain.mo2863a(chain.mo2856y());
        try {
            return a.m3124i().m3111a(ResponseBody.m3101a(a.m3134a().mo223f(), HXAesUtil.m13301a(a.m3134a().m3096h()))).m3122a();
        } catch (Exception e) {
            e.printStackTrace();
            throw new IOException();
        }
    }
}
