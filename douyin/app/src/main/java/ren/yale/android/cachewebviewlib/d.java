package ren.yale.android.cachewebviewlib;

import android.text.TextUtils;
import com.lzy.okgo.model.HttpHeaders;
import java.io.IOException;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.w;

/* compiled from: HttpCacheInterceptor.java */
/* loaded from: classes2.dex */
class d implements w {
    @Override // okhttp3.w
    public d0 a(w.a aVar) throws IOException {
        b0 x = aVar.x();
        String a2 = x.a(f.t);
        d0 a3 = aVar.a(x);
        if (!TextUtils.isEmpty(a2)) {
            if (a2.equals(CacheType.NORMAL.ordinal() + "")) {
                return a3;
            }
        }
        return a3.b0().b("pragma").b(HttpHeaders.HEAD_KEY_CACHE_CONTROL).b(HttpHeaders.HEAD_KEY_CACHE_CONTROL, "max-age=3153600000").a();
    }
}
