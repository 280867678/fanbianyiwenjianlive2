package com.slzhibo.library.http.interceptor;

import android.support.annotation.NonNull;
import com.eclipsesource.v8.Platform;
import com.slzhibo.library.utils.LogConstants;
import com.slzhibo.library.utils.UserInfoManager;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Response;

public class StatisticsHeaderInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        return chain.proceed(chain.request().newBuilder().header("deviceType", Platform.ANDROID).header(LogConstants.APP_ID, UserInfoManager.getInstance().getAppId()).build());
    }
}
