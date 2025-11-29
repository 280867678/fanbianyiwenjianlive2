package com.seven.movie.net.interceptor;

import com.alipay.sdk.sys.C1031a;
import com.common.use.util.StringUtils;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.net.app.NetConfig;
import java.io.IOException;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import timber.log.Timber;

@Deprecated
/* loaded from: classes14.dex */
public class EnvCheckInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (RunEnv.getInstance().isHlw()) {
            return chain.proceed(request);
        }
        HttpUrl url = request.url();
        HttpUrl.Builder newBuilder = url.newBuilder();
        changePath(url.encodedPathSegments(), newBuilder);
        Request build = request.newBuilder().url(newBuilder.scheme(url.scheme()).host(url.host()).port(url.port()).build()).build();
        Timber.Tree tag = Timber.tag("ArmsHttpLog");
        tag.mo18i("change url, old url:" + request.url().toString() + " , new url: " + build.url().toString(), new Object[0]);
        return chain.proceed(build);
    }

    public boolean hasPathChange(List<String> list) {
        int size;
        if (list == null || list.size() == 0 || (size = list.size() - 1) < 1 || StringUtils.isEmpty(list.get(size))) {
        }
        return false;
    }

    public void changePath(List<String> list, HttpUrl.Builder builder) {
        if (!(list == null || list.size() == 0 || builder == null)) {
            StringBuffer stringBuffer = new StringBuffer();
            for (String str : list) {
                stringBuffer.append(str);
                stringBuffer.append(C1031a.f565b);
            }
            String stringBuffer2 = stringBuffer.toString();
            if (!StringUtils.isEmpty(stringBuffer2) && stringBuffer2.contains(NetConfig.ENV_URL_HLW_VIDEO)) {
                for (int i = 0; i < list.size(); i++) {
                    builder.removePathSegment(0);
                }
                for (String str2 : list) {
                    if (str2 == "" || !str2.equals("video")) {
                        builder.addEncodedPathSegment(str2);
                    } else {
                        builder.addEncodedPathSegment(NetConfig.ENV_URL_PAOMIAN);
                    }
                }
            }
        }
    }
}
