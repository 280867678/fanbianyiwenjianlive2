package com.niming.weipa.app.p293a;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.blankj.utilcode.util.LogUtils;
import com.lzy.okgo.model.HttpHeaders;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.C5210a;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.utils.AESUtils;
import com.niming.weipa.utils.MyAppUtil;
import java.io.IOException;
import java.util.HashMap;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.Interceptor;

/* renamed from: com.niming.weipa.app.a.c */
/* loaded from: classes2.dex */
public class HeaderInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C7483ad mo544a(Interceptor.AbstractC7583a aVar) throws IOException {
        C7478ab a = aVar.mo951a();
        C7478ab.C7479a f = a.m1884f();
        f.m1868b(HttpHeaders.HEAD_KEY_ACCEPT, "application/json");
        f.m1868b(HttpHeaders.HEAD_KEY_CONTENT_TYPE, "application/json");
        String a2 = MyAppUtil.f32702a.m6435a(a.m1892a().m1023b().getPath());
        LogUtils.m31414b("gaoFangHeader", a2);
        f.m1868b("X-JSL-API-AUTH", a2);
        String d = ConfigUtil.m12047a().m12039d(AbstractC5211a.f29088f);
        HashMap hashMap = new HashMap();
        hashMap.put("token", d);
        hashMap.put("device_no", ConfigUtil.m12047a().m12039d(AbstractC5211a.f29083a));
        hashMap.put("device_type", "A");
        hashMap.put("version", C5210a.f29065f);
        JSONObject jSONObject = new JSONObject(hashMap);
        if (!TextUtils.isEmpty(d)) {
            f.m1868b(AbstractC5211a.f29076A, AESUtils.m6658b(String.valueOf(jSONObject)));
        }
        return aVar.mo949a(f.m1864d());
    }
}
