package com.danikula.videocache.net;

import com.danikula.videocache.log.LogUtil;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes6.dex */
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
        stringBuffer.append(",");
        stringBuffer.append(isSuccessful);
        stringBuffer.append(",");
        stringBuffer.append("http code=");
        stringBuffer.append(code);
        stringBuffer.append(",");
        stringBuffer.append("http message=");
        stringBuffer.append(message);
        stringBuffer.append(",");
        stringBuffer.append("request header:");
        stringBuffer.append(proceed.request().headers().toString());
        stringBuffer.append(",");
        stringBuffer.append("response header:");
        stringBuffer.append(proceed.headers().toString());
        LogUtil.i("Video", stringBuffer.toString());
        return proceed;
    }
}
