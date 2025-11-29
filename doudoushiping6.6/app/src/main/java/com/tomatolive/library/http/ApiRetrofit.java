package com.tomatolive.library.http;

import com.tomatolive.library.http.interceptor.AddHeaderInterceptor;
import com.tomatolive.library.http.interceptor.BaseUrlManagerInterceptor;
import com.tomatolive.library.http.interceptor.SignRequestInterceptor;
import com.tomatolive.library.http.utils.CustomGsonConverterFactory;
import com.tomatolive.library.http.utils.HttpsUtils;
import com.tomatolive.library.utils.AppUtils;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import okhttp3.C20164z;
import retrofit2.C21807s;
import retrofit2.adapter.rxjava2.C21718g;

/* loaded from: classes3.dex */
public class ApiRetrofit {
    private ApiService mApiService;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$new$0(String str, SSLSession sSLSession) {
        return true;
    }

    private ApiRetrofit() {
        this.mApiService = null;
        try {
            HttpsUtils.SSLParams sslSocketFactory = HttpsUtils.getSslSocketFactory(null, null, null);
            this.mApiService = (ApiService) new C21807s.C21809a().m269a(AppUtils.getApiURl()).m263a(CustomGsonConverterFactory.create()).m264a(C21718g.m407a()).m265a(new C20164z.C20166a().m7534a(new BaseUrlManagerInterceptor()).m7534a(new AddHeaderInterceptor()).m7534a(new SignRequestInterceptor()).m7531b(6L, TimeUnit.SECONDS).m7524c(30L, TimeUnit.SECONDS).m7521d(30L, TimeUnit.SECONDS).m7545a(sslSocketFactory.sSLSocketFactory, sslSocketFactory.trustManager).m7547a($$Lambda$ApiRetrofit$iu5P2JclTluLIXZx0dZfIDluCk.INSTANCE).m7525c()).m260c().m285a(ApiService.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class SingletonHolder {
        private static final ApiRetrofit INSTANCE = new ApiRetrofit();

        private SingletonHolder() {
        }
    }

    public static ApiRetrofit getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public ApiService getApiService() {
        return this.mApiService;
    }

    public boolean isApiService() {
        return this.mApiService != null;
    }
}
