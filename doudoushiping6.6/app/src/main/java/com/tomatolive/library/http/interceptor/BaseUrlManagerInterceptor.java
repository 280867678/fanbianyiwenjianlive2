package com.tomatolive.library.http.interceptor;

import android.support.annotation.AbstractC0208af;
import android.text.TextUtils;
import com.tomatolive.library.utils.AppUtils;
import java.io.IOException;
import java.util.List;
import okhttp3.AbstractC20158w;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import okhttp3.C20156v;

/* loaded from: classes5.dex */
public class BaseUrlManagerInterceptor implements AbstractC20158w {
    @Override // okhttp3.AbstractC20158w
    public C19977ad intercept(@AbstractC0208af AbstractC20158w.AbstractC20159a aVar) throws IOException {
        C19971ab a = aVar.mo7636a();
        C20156v a2 = a.m8572a();
        C19971ab.C19972a f = a.m8564f();
        C20156v g = C20156v.m7695g(AppUtils.getApiURl());
        if (g == null) {
            return aVar.mo7634a(aVar.mo7636a());
        }
        List<String> b = a.m8568b("urlName");
        if (b != null && b.size() > 0) {
            f.m8549b("urlName");
            if (TextUtils.equals("upload", b.get(0))) {
                g = C20156v.m7695g(AppUtils.getImgUploadUrl());
            }
        }
        if (g == null) {
            return aVar.mo7634a(aVar.mo7636a());
        }
        return aVar.mo7634a(f.m8551a(a2.m7679v().m7674a(g.m7704c()).m7652f(g.m7692i()).m7676a(g.m7691j()).m7662c()).m8544d());
    }
}
