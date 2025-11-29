package com.seven.movie.common.app;

import android.app.Application.ActivityLifecycleCallbacks;
import android.content.Context;
import androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks;
import com.common.use.util.ToastUtils;
import com.jess.arms.base.delegate.AppLifecycles;
import com.jess.arms.di.module.GlobalConfigModule.Builder;
import com.jess.arms.integration.ConfigModule;
import com.seven.movie.common.R;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.GlobalViewAdapter;
import java.util.List;

public final class GlobalConfiguration implements ConfigModule {
    public void injectActivityLifecycle(Context context, List<ActivityLifecycleCallbacks> list) {
    }

    public void injectFragmentLifecycle(Context context, List<FragmentLifecycleCallbacks> list) {
    }

    public void applyOptions(Context context, Builder builder) {
        Gloading.initDefault(new GlobalViewAdapter());
        ToastUtils.setGloableLayout(R.layout.toast_layout, R.id.tv_toast);
    }

    public void injectAppLifecycle(Context context, List<AppLifecycles> list) {
        list.add(new AppLifecyclesImpl());
    }
}
