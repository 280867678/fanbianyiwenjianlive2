package com.seven.movie.net.app;

import android.app.Application.ActivityLifecycleCallbacks;
import android.content.Context;
import androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks;
import com.jess.arms.base.delegate.AppLifecycles;
import com.jess.arms.di.module.ClientModule.OkhttpConfiguration;
import com.jess.arms.di.module.GlobalConfigModule.Builder;
import com.jess.arms.integration.ConfigModule;
import com.seven.movie.common.net.ResponseErrorListenerImpl;
import com.seven.movie.commonsdk.imgaEngine.Strategy.CommonGlideImageLoaderStrategy;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;
import com.seven.movie.net.global.NetHttpHandlerImpl;
import com.seven.movie.net.interceptor.CheckTokenInterceptor;
import com.seven.movie.net.interceptor.SecurityDataInterceptor;
import java.util.List;
import me.jessyan.progressmanager.ProgressManager;
import me.jessyan.retrofiturlmanager.RetrofitUrlManager;
import okhttp3.OkHttpClient;

public final class GlobalConfiguration implements ConfigModule {
    public void injectActivityLifecycle(Context context, List<ActivityLifecycleCallbacks> list) {
    }

    public void injectFragmentLifecycle(Context context, List<FragmentLifecycleCallbacks> list) {
    }

    public void applyOptions(Context context, Builder builder) {
        ServiceTransfer.getInstance().init();
        builder.baseurl(ServiceTransfer.getInstance().getApp_domain()).imageLoaderStrategy(new CommonGlideImageLoaderStrategy()).globalHttpHandler(new NetHttpHandlerImpl()).addInterceptor(new SecurityDataInterceptor()).addInterceptor(new CheckTokenInterceptor()).responseErrorListener(new ResponseErrorListenerImpl()).gsonConfiguration(-$$Lambda$GlobalConfiguration$FISz0u0RgPist8TjLZ7lrxXwfbQ.INSTANCE).okhttpConfiguration(new OkhttpConfiguration() {
            public void configOkhttp(Context context, OkHttpClient.Builder builder) {
                builder.sslSocketFactory(SSLSocketClient.getSSLSocketFactory(), SSLSocketClient.getTrustManager());
                builder.hostnameVerifier(SSLSocketClient.getHostnameVerifier());
                RetrofitUrlManager.getInstance().with(builder);
                ProgressManager.getInstance().with(builder);
            }
        }).rxCacheConfiguration(-$$Lambda$GlobalConfiguration$UJOHzynKp9EPNYUMXqSqkwZhRiY.INSTANCE);
    }

    public void injectAppLifecycle(Context context, List<AppLifecycles> list) {
        list.add(new AppLifecyclesImpl());
    }
}
