package com.seven.movie.p060ad;

import android.util.Log;
import com.common.use.util.EncodeUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.p060ad.app.service.AdLoader;
import java.io.IOException;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Response;

/* renamed from: com.seven.movie.ad.AdInterceptor */
/* loaded from: classes8.dex */
public class AdInterceptor implements Interceptor {
    private static final String AD_HEADER_VERSION = "X-Ad-Version";

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Response proceed = chain.proceed(chain.request());
        Headers headers = proceed.headers();
        if (headers == null) {
            return proceed;
        }
        String str = headers.get(AD_HEADER_VERSION);
        if (StringUtils.isEmpty(str)) {
            return proceed;
        }
        try {
            String httpUrl = proceed.request().url().toString();
            String str2 = new String(EncodeUtils.base64Decode(str.getBytes()));
            Log.i("TTT", "AdInterceptor:" + str2);
            AdLoader.getInstance().loadAdData(str2, httpUrl);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return proceed;
    }
}
