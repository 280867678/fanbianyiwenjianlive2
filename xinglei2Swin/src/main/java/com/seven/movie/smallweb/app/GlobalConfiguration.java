package com.seven.movie.smallweb.app;

import android.app.Application.ActivityLifecycleCallbacks;
import android.content.Context;
import androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks;
import com.gen.mh.webapps.utils.Utils;
import com.jess.arms.base.delegate.AppLifecycles;
import com.jess.arms.di.module.GlobalConfigModule.Builder;
import com.jess.arms.integration.ConfigModule;
import com.seven.movie.commonservice.api.ClientIdentity;
import java.util.List;

public final class GlobalConfiguration implements ConfigModule {
    public void applyOptions(Context context, Builder builder) {
    }

    public void injectActivityLifecycle(Context context, List<ActivityLifecycleCallbacks> list) {
    }

    public void injectFragmentLifecycle(Context context, List<FragmentLifecycleCallbacks> list) {
    }

    public void injectAppLifecycle(Context context, List<AppLifecycles> list) {
        list.add(new AppLifecyclesImpl());
        ClientIdentity.getDefault().smallWebVersion = Utils.SDK_VERSION;
    }
}
