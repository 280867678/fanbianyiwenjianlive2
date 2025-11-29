package com.seven.movie.net.interceptor;

import com.alipay.sdk.sys.a;
import com.common.use.util.StringUtils;
import com.seven.movie.commonsdk.RunEnv;
import com.seven.movie.net.app.NetConfig;
import java.io.IOException;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.HttpUrl$Builder;
import okhttp3.Interceptor;
import okhttp3.Interceptor.Chain;
import okhttp3.Request;
import okhttp3.Response;
import timber.log.Timber;
import timber.log.Timber.Tree;

@Deprecated
public class EnvCheckInterceptor implements Interceptor {
    public Response intercept(Chain chain) throws IOException {
        Request request = chain.request();
        if (RunEnv.getInstance().isHlw()) {
            return chain.proceed(request);
        }
        HttpUrl url = request.url();
        HttpUrl$Builder newBuilder = url.newBuilder();
        changePath(url.encodedPathSegments(), newBuilder);
        Request build = request.newBuilder().url(newBuilder.scheme(url.scheme()).host(url.host()).port(url.port()).build()).build();
        Tree tag = Timber.tag("ArmsHttpLog");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("change url, old url:");
        stringBuilder.append(request.url().toString());
        stringBuilder.append(" , new url: ");
        stringBuilder.append(build.url().toString());
        tag.i(stringBuilder.toString(), new Object[0]);
        return chain.proceed(build);
    }

    public boolean hasPathChange(List<String> list) {
        if (list != null) {
            if (list.size() != 0) {
                int size = list.size() - 1;
                if (size >= 1 && StringUtils.isEmpty((String) list.get(size)) != null) {
                    return false;
                }
            }
        }
        return false;
    }

    public void changePath(List<String> list, HttpUrl$Builder httpUrl$Builder) {
        if (list != null) {
            if (list.size() != 0) {
                if (httpUrl$Builder != null) {
                    StringBuffer stringBuffer = new StringBuffer();
                    for (String append : list) {
                        stringBuffer.append(append);
                        stringBuffer.append(a.b);
                    }
                    Object stringBuffer2 = stringBuffer.toString();
                    if (!StringUtils.isEmpty(stringBuffer2) && stringBuffer2.contains(NetConfig.ENV_URL_HLW_VIDEO)) {
                        for (int i = 0; i < list.size(); i++) {
                            httpUrl$Builder.removePathSegment(0);
                        }
                        for (String str : list) {
                            if (str == "" || !str.equals("video")) {
                                httpUrl$Builder.addEncodedPathSegment(str);
                            } else {
                                httpUrl$Builder.addEncodedPathSegment(NetConfig.ENV_URL_PAOMIAN);
                            }
                        }
                    }
                }
            }
        }
    }
}
