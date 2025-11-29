package com.niming.weipa.app.p269a;

import com.alibaba.fastjson.JSONObject;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p267a.JSONUtil;
import com.niming.weipa.C4805a;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.utils.AESUtils;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import okhttp3.C6415ad;
import okhttp3.Interceptor;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* renamed from: com.niming.weipa.app.a.d */
/* loaded from: classes2.dex */
public class TokenInterceptor implements Interceptor {

    /* renamed from: c */
    static final /* synthetic */ boolean f26875c = !TokenInterceptor.class.desiredAssertionStatus();

    /* renamed from: d */
    private static final String f26876d = "TokenInterceptor";

    /* renamed from: a */
    StringBuilder f26877a = new StringBuilder();

    /* renamed from: b */
    Charset f26878b = Charset.forName("UTF-8");

    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C6415ad mo544a(Interceptor.AbstractC6515a aVar) throws IOException {
        C6415ad a = aVar.mo949a(aVar.mo951a());
        if (!m9168b(a)) {
            return a;
        }
        String a2 = m9170a();
        HashMap hashMap = new HashMap();
        hashMap.put("token", a2);
        hashMap.put("device_no", ConfigUtil.m9667a().m9659d(AbstractC4806a.f26845a));
        hashMap.put("device_type", "A");
        hashMap.put("version", C4805a.f26830f);
        return aVar.mo949a(aVar.mo951a().m1884f().m1869b(AbstractC4806a.f26870z).m1877a(AbstractC4806a.f26870z, AESUtils.m6496b(String.valueOf(new JSONObject(hashMap)))).m1864d());
    }

    /* renamed from: a */
    private String m9169a(C6415ad adVar) throws IOException {
        if (adVar == null) {
            return "";
        }
        try {
            this.f26877a.delete(0, this.f26877a.length());
            ResponseBody h = adVar.m1846h();
            if (h == null || h.mo1571a() == null || h.mo1570b() <= 0) {
                return "";
            }
            BufferedSource c = h.mo1569c();
            c.mo658b(Long.MAX_VALUE);
            this.f26877a.append(c.mo653c().clone().mo664a(this.f26878b));
            return this.f26877a.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: b */
    private boolean m9168b(C6415ad adVar) {
        try {
            Result result = (Result) JSONUtil.m9779a(m9169a(adVar), Result.class);
            if (result == null) {
                return false;
            }
            return result.getCode() == 401;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    private String m9170a() throws IOException {
        Result result = (Result) JSONUtil.m9779a(HttpHelper2.m8877a().m8865a(ConfigUtil.m9667a().m9659d(AbstractC4806a.f26845a), ConfigUtil.m9667a().m9659d(AbstractC4806a.f26850f)).m1846h().m1810h(), Result.class);
        if (!f26875c && result == null) {
            throw new AssertionError();
        } else if (!result.isOk()) {
            return "";
        } else {
            String token = ((AuthLoginDeviceModel.AuthBean) JSONUtil.m9779a(AESUtils.m6497a(result.getData()), AuthLoginDeviceModel.AuthBean.class)).getToken();
            ConfigUtil.m9667a().m9663a(AbstractC4806a.f26850f, token);
            return token;
        }
    }
}
