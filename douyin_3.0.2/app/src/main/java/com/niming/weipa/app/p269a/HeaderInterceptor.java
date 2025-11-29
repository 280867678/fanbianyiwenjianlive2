package com.niming.weipa.app.p269a;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.lzy.okgo.model.HttpHeaders;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.C4805a;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.utils.AESUtils;
import java.io.IOException;
import java.util.HashMap;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.Interceptor;

/* renamed from: com.niming.weipa.app.a.c */
/* loaded from: classes2.dex */
public class HeaderInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C6415ad mo544a(Interceptor.AbstractC6515a aVar) throws IOException {
        C6410ab.C6411a f = aVar.mo951a().m1884f();
        f.m1868b(HttpHeaders.HEAD_KEY_ACCEPT, "application/json");
        f.m1868b(HttpHeaders.HEAD_KEY_CONTENT_TYPE, "application/json");
        String d = ConfigUtil.m9667a().m9659d(AbstractC4806a.f26850f);
        HashMap hashMap = new HashMap();
        hashMap.put("token", d);
        hashMap.put("device_no", ConfigUtil.m9667a().m9659d(AbstractC4806a.f26845a));
        hashMap.put("device_type", "A");
        hashMap.put("version", C4805a.f26830f);
        JSONObject jSONObject = new JSONObject(hashMap);
        if (!TextUtils.isEmpty(d)) {
            f.m1868b(AbstractC4806a.f26870z, AESUtils.m6496b(String.valueOf(jSONObject)));
        }
        return aVar.mo949a(f.m1864d());
    }
}
