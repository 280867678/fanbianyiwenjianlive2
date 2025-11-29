package com.tomatolive.library.download;

import com.tomatolive.library.http.ApiService;
import com.tomatolive.library.http.interceptor.AddHeaderInterceptor;
import com.tomatolive.library.http.utils.HttpsUtils;
import com.tomatolive.library.utils.AppUtils;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import okhttp3.C20164z;
import retrofit2.C21807s;
import retrofit2.adapter.rxjava2.C21718g;
import retrofit2.p607a.p608a.C21704a;

/* loaded from: classes5.dex */
public class DownLoadRetrofit {
    private ApiService mApiService;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$new$0(String str, SSLSession sSLSession) {
        return true;
    }

    private DownLoadRetrofit() {
        this.mApiService = null;
        try {
            HttpsUtils.SSLParams sslSocketFactory = HttpsUtils.getSslSocketFactory(null, null, null);
            this.mApiService = (ApiService) new C21807s.C21809a().m269a(AppUtils.getImgDownloadURl()).m263a(C21704a.m419a()).m264a(C21718g.m407a()).m265a(new C20164z.C20166a().m7534a(new DownBaseUrlManagerInterceptor()).m7534a(new AddHeaderInterceptor()).m7531b(10L, TimeUnit.SECONDS).m7524c(30L, TimeUnit.SECONDS).m7521d(30L, TimeUnit.SECONDS).m7545a(sslSocketFactory.sSLSocketFactory, sslSocketFactory.trustManager).m7547a($$Lambda$DownLoadRetrofit$zxOJ7ZXEdWEJptYCXR9uSPYv7Rw.INSTANCE).m7525c()).m260c().m285a(ApiService.class);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class SingletonHolder {
        private static final DownLoadRetrofit INSTANCE = new DownLoadRetrofit();

        private SingletonHolder() {
        }
    }

    public static DownLoadRetrofit getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public ApiService getApiService() {
        return this.mApiService;
    }

    public boolean isApiService() {
        return this.mApiService != null;
    }
}
