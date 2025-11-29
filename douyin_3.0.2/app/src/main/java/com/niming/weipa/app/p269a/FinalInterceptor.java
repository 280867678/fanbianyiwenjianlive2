package com.niming.weipa.app.p269a;

import android.text.TextUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.utils.L;
import java.io.IOException;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;

/* renamed from: com.niming.weipa.app.a.b */
/* loaded from: classes2.dex */
public class FinalInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C6415ad mo544a(Interceptor.AbstractC6515a aVar) throws IOException {
        C6410ab a = aVar.mo951a();
        String d = ConfigUtil.m9667a().m9659d(AbstractC4806a.f26858n);
        if (TextUtils.isEmpty(d)) {
            return aVar.mo949a(a);
        }
        L.m6387a("SplashActivityyyy", "apiDomain = " + d);
        HttpUrl a2 = a.m1892a();
        String path = a2.m1023b().getPath();
        if (path.endsWith(".ts")) {
            return aVar.mo949a(a);
        }
        if (a.m1892a().m1038a().toString().contains("api.weibo.com")) {
            return aVar.mo949a(a);
        }
        if (path.endsWith("/upload")) {
            String a3 = m9171a();
            if (!TextUtils.isEmpty(a3)) {
                L.m6387a("FinalInterceptor", "staticUrl = " + a3);
                if (!a3.endsWith("/")) {
                    HttpUrl g = HttpUrl.m1010g(a3 + "/");
                    HttpUrl.C6514a v = a2.m994v();
                    v.m967f(g.m1007i());
                    v.m991a(g.m1006j());
                    C6410ab.C6411a f = a.m1884f();
                    f.m1871a(v.m977c());
                    return aVar.mo949a(f.m1864d());
                }
            }
            return aVar.mo949a(a);
        }
        HttpUrl g2 = HttpUrl.m1010g(d);
        HttpUrl.C6514a v2 = a2.m994v();
        v2.m967f(g2.m1007i());
        v2.m991a(g2.m1006j());
        C6410ab.C6411a f2 = a.m1884f();
        f2.m1871a(v2.m977c());
        return aVar.mo949a(f2.m1864d());
    }

    /* renamed from: a */
    private String m9171a() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26853i, (Class<Object>) AuthLoginDeviceModel.class);
        return (!ObjectUtils.m27072b(authLoginDeviceModel) || !ObjectUtils.m27072b(authLoginDeviceModel.getConfig().getSys())) ? "/" : authLoginDeviceModel.getConfig().getSys().getUpload_url();
    }
}
