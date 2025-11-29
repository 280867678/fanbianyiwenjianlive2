package com.hex.wanshiwu.download.version_update.request;

import java.util.concurrent.TimeUnit;
import okhttp3.Cache;
import okhttp3.OkHttpClient;

/* loaded from: classes2.dex */
public class OkHttpUtils {

    /* renamed from: a */
    public static OkHttpClient f28606a;

    /* renamed from: a */
    public static OkHttpClient m14906a() {
        if (f28606a == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.m3182b(10L, TimeUnit.SECONDS);
            builder.m3181c(10L, TimeUnit.SECONDS);
            builder.m3180d(10L, TimeUnit.SECONDS);
            builder.m3183a(true);
            builder.m3185a((Cache) null);
            f28606a = builder.m3188a();
        }
        return f28606a;
    }
}
