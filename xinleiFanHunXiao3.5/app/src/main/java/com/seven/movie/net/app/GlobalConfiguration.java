package com.seven.movie.net.app;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.jess.arms.base.delegate.AppLifecycles;
import com.jess.arms.integration.ConfigModule;
import com.jess.arms.p047di.module.ClientModule;
import com.jess.arms.p047di.module.GlobalConfigModule;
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

/* loaded from: classes14.dex */
public final class GlobalConfiguration implements ConfigModule {
    @Override // com.jess.arms.integration.ConfigModule
    public void injectActivityLifecycle(Context context, List<Application.ActivityLifecycleCallbacks> list) {
    }

    @Override // com.jess.arms.integration.ConfigModule
    public void injectFragmentLifecycle(Context context, List<FragmentManager.FragmentLifecycleCallbacks> list) {
    }

    @Override // com.jess.arms.integration.ConfigModule
    public void applyOptions(Context context, GlobalConfigModule.Builder builder) {
        ServiceTransfer.getInstance().init();
        builder.baseurl(ServiceTransfer.getInstance().getApp_domain()).imageLoaderStrategy(new CommonGlideImageLoaderStrategy()).globalHttpHandler(new NetHttpHandlerImpl()).addInterceptor(new SecurityDataInterceptor()).addInterceptor(new CheckTokenInterceptor()).responseErrorListener(new ResponseErrorListenerImpl()).gsonConfiguration($$Lambda$GlobalConfiguration$FISz0u0RgPist8TjLZ7lrxXwfbQ.INSTANCE).okhttpConfiguration(new ClientModule.OkhttpConfiguration() { // from class: com.seven.movie.net.app.GlobalConfiguration.1
            @Override // com.jess.arms.p047di.module.ClientModule.OkhttpConfiguration
            public void configOkhttp(Context context2, OkHttpClient.Builder builder2) {
                builder2.sslSocketFactory(SSLSocketClient.getSSLSocketFactory(), SSLSocketClient.getTrustManager());
                builder2.hostnameVerifier(SSLSocketClient.getHostnameVerifier());
                RetrofitUrlManager.getInstance().with(builder2);
                ProgressManager.getInstance().with(builder2);
            }
        }).rxCacheConfiguration($$Lambda$GlobalConfiguration$UJOHzynKp9EPNYUMXqSqkwZhRiY.INSTANCE);
    }

    @Override // com.jess.arms.integration.ConfigModule
    public void injectAppLifecycle(Context context, List<AppLifecycles> list) {
        list.add(new AppLifecyclesImpl());
    }
}
