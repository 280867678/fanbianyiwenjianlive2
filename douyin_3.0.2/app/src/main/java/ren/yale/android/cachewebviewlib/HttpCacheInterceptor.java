package ren.yale.android.cachewebviewlib;

import android.text.TextUtils;
import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.Interceptor;

/* renamed from: ren.yale.android.cachewebviewlib.d */
/* loaded from: classes2.dex */
class HttpCacheInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    /* renamed from: a */
    public C6415ad mo544a(Interceptor.AbstractC6515a aVar) throws IOException {
        C6410ab a = aVar.mo951a();
        String a2 = a.m1890a(WebViewCacheInterceptor.f34040a);
        C6415ad a3 = aVar.mo949a(a);
        if (!TextUtils.isEmpty(a2)) {
            if (a2.equals(CacheType.NORMAL.ordinal() + "")) {
                return a3;
            }
        }
        return a3.m1845i().m1823b("pragma").m1823b(HttpHeaders.HEAD_KEY_CACHE_CONTROL).m1832a(HttpHeaders.HEAD_KEY_CACHE_CONTROL, "max-age=3153600000").m1836a();
    }
}
