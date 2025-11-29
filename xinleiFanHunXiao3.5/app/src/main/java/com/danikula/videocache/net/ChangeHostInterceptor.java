package com.danikula.videocache.net;

import com.danikula.videocache.log.LogUtil;
import com.seven.movie.commonres.utils.CommonUtils;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes7.dex */
public class ChangeHostInterceptor implements Interceptor {
    public static final String TAG = "Video";

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Response proceed = chain.proceed(request);
        boolean isSuccessful = proceed.isSuccessful();
        if (isSuccessful) {
            return proceed;
        }
        String httpUrl = request.url().toString();
        int code = proceed.code();
        String message = proceed.message();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(httpUrl);
        stringBuffer.append(CommonUtils.COMMA_STR);
        stringBuffer.append(isSuccessful);
        stringBuffer.append(CommonUtils.COMMA_STR);
        stringBuffer.append("http code=");
        stringBuffer.append(code);
        stringBuffer.append(CommonUtils.COMMA_STR);
        stringBuffer.append("http message=");
        stringBuffer.append(message);
        stringBuffer.append(CommonUtils.COMMA_STR);
        stringBuffer.append("request header:");
        stringBuffer.append(proceed.request().headers().toString());
        stringBuffer.append(CommonUtils.COMMA_STR);
        stringBuffer.append("response header:");
        stringBuffer.append(proceed.headers().toString());
        LogUtil.m1668i("Video", stringBuffer.toString());
        return proceed;
    }
}
