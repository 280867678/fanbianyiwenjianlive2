package com.seven.movie.ad;

import android.util.Log;
import com.common.use.util.EncodeUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.ad.app.service.AdLoader;
import java.io.IOException;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Interceptor.Chain;
import okhttp3.Response;

public class AdInterceptor implements Interceptor {
    private static final String AD_HEADER_VERSION = "X-Ad-Version";

    public Response intercept(Chain chain) throws IOException {
        chain = chain.proceed(chain.request());
        Headers headers = chain.headers();
        if (headers == null) {
            return chain;
        }
        Object obj = headers.get(AD_HEADER_VERSION);
        if (StringUtils.isEmpty(obj)) {
            return chain;
        }
        try {
            String httpUrl = chain.request().url().toString();
            String str = new String(EncodeUtils.base64Decode(obj.getBytes()));
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AdInterceptor:");
            stringBuilder.append(str);
            Log.i("TTT", stringBuilder.toString());
            AdLoader.getInstance().loadAdData(str, httpUrl);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return chain;
    }
}
