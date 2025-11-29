package com.niming.weipa.app.p293a;

import com.alibaba.fastjson.JSONObject;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.weipa.C5210a;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.utils.AESUtils;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import okhttp3.C7483ad;
import okhttp3.Interceptor;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* renamed from: com.niming.weipa.app.a.d */
/* loaded from: classes2.dex */
public class TokenInterceptor implements Interceptor {

    /* renamed from: c */
    static final /* synthetic */ boolean f29112c = !TokenInterceptor.class.desiredAssertionStatus();

    /* renamed from: d */
    private static final String f29113d = "TokenInterceptor";

    /* renamed from: a */
    StringBuilder f29114a = new StringBuilder();

    /* renamed from: b */
    Charset f29115b = Charset.forName("UTF-8");

    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C7483ad mo544a(Interceptor.AbstractC7583a aVar) throws IOException {
        C7483ad a = aVar.mo949a(aVar.mo951a());
        if (!m11527b(a)) {
            return a;
        }
        String a2 = m11529a();
        HashMap hashMap = new HashMap();
        hashMap.put("token", a2);
        hashMap.put("device_no", ConfigUtil.m12047a().m12039d(AbstractC5211a.f29083a));
        hashMap.put("device_type", "A");
        hashMap.put("version", C5210a.f29065f);
        return aVar.mo949a(aVar.mo951a().m1884f().m1869b(AbstractC5211a.f29076A).m1877a(AbstractC5211a.f29076A, AESUtils.m6658b(String.valueOf(new JSONObject(hashMap)))).m1864d());
    }

    /* renamed from: a */
    private String m11528a(C7483ad adVar) throws IOException {
        if (adVar == null) {
            return "";
        }
        try {
            this.f29114a.delete(0, this.f29114a.length());
            ResponseBody h = adVar.m1846h();
            if (h == null || h.mo1571a() == null || h.mo1570b() <= 0) {
                return "";
            }
            BufferedSource c = h.mo1569c();
            c.mo658b(Long.MAX_VALUE);
            this.f29114a.append(c.mo653c().clone().mo664a(this.f29115b));
            return this.f29114a.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: b */
    private boolean m11527b(C7483ad adVar) {
        try {
            Result result = (Result) JSONUtil.m12169a(m11528a(adVar), Result.class);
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
    private String m11529a() throws IOException {
        Result result = (Result) JSONUtil.m12169a(HttpHelper2.m11293a().m11268a(ConfigUtil.m12047a().m12039d(AbstractC5211a.f29083a), ConfigUtil.m12047a().m12039d(AbstractC5211a.f29088f)).m1846h().m1810h(), Result.class);
        if (!f29112c && result == null) {
            throw new AssertionError();
        } else if (!result.isOk()) {
            return "";
        } else {
            String token = ((AuthLoginDeviceModel.AuthBean) JSONUtil.m12169a(AESUtils.m6659a(result.getData()), AuthLoginDeviceModel.AuthBean.class)).getToken();
            ConfigUtil.m12047a().m12043a(AbstractC5211a.f29088f, token);
            return token;
        }
    }
}
