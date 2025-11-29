package com.niming.weipa.app.p293a;

import android.text.TextUtils;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.utils.L;
import java.io.IOException;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;

/* renamed from: com.niming.weipa.app.a.b */
/* loaded from: classes2.dex */
public class FinalInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C7483ad mo544a(Interceptor.AbstractC7583a aVar) throws IOException {
        C7478ab a = aVar.mo951a();
        String d = ConfigUtil.m12047a().m12039d(AbstractC5211a.f29096n);
        if (TextUtils.isEmpty(d)) {
            return aVar.mo949a(a);
        }
        L.m6439a("SplashActivityyyy", "apiDomain = " + d);
        HttpUrl a2 = a.m1892a();
        String path = a2.m1023b().getPath();
        if (path.endsWith(".ts")) {
            return aVar.mo949a(a);
        }
        if (a.m1892a().m1038a().toString().contains("api.weibo.com")) {
            return aVar.mo949a(a);
        }
        if (path.endsWith("/video/user/upload") || !path.endsWith("/upload")) {
            HttpUrl g = HttpUrl.m1010g(d);
            HttpUrl.C7582a v = a2.m994v();
            v.m967f(g.m1007i());
            v.m991a(g.m1006j());
            C7478ab.C7479a f = a.m1884f();
            f.m1871a(v.m977c());
            return aVar.mo949a(f.m1864d());
        }
        String a3 = m11530a();
        if (!TextUtils.isEmpty(a3)) {
            L.m6439a("FinalInterceptor", "staticUrl = " + a3);
            if (!a3.endsWith("/")) {
                HttpUrl g2 = HttpUrl.m1010g(a3 + "/");
                HttpUrl.C7582a v2 = a2.m994v();
                v2.m967f(g2.m1007i());
                v2.m991a(g2.m1006j());
                C7478ab.C7479a f2 = a.m1884f();
                f2.m1871a(v2.m977c());
                return aVar.mo949a(f2.m1864d());
            }
        }
        return aVar.mo949a(a);
    }

    /* renamed from: a */
    private String m11530a() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        return (!ObjectUtils.m30698b(authLoginDeviceModel) || !ObjectUtils.m30698b(authLoginDeviceModel.getConfig().getSys())) ? "/" : authLoginDeviceModel.getConfig().getSys().getUpload_url();
    }
}
