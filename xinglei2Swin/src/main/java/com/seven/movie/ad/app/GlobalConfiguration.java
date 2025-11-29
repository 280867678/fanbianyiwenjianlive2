package com.seven.movie.ad.app;

import android.app.Application.ActivityLifecycleCallbacks;
import android.content.Context;
import androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks;
import com.jess.arms.base.delegate.AppLifecycles;
import com.jess.arms.di.module.GlobalConfigModule.Builder;
import com.jess.arms.integration.ConfigModule;
import com.seven.movie.ad.AdInterceptor;
import com.seven.movie.ad.link.SystemDownload;
import java.util.List;

public final class GlobalConfiguration implements ConfigModule {
    public void injectActivityLifecycle(Context context, List<ActivityLifecycleCallbacks> list) {
    }

    public void injectFragmentLifecycle(Context context, List<FragmentLifecycleCallbacks> list) {
    }

    public void applyOptions(Context context, Builder builder) {
        builder.addInterceptor(new AdInterceptor());
        SystemDownload.getSystemDownload().setDownReceiver(context);
    }

    public void injectAppLifecycle(Context context, List<AppLifecycles> list) {
        list.add(new AppLifecyclesImpl());
    }
}
