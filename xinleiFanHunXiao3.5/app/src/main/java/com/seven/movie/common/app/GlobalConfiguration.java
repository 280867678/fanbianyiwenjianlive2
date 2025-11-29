package com.seven.movie.common.app;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.common.use.util.ToastUtils;
import com.jess.arms.base.delegate.AppLifecycles;
import com.jess.arms.integration.ConfigModule;
import com.jess.arms.p047di.module.GlobalConfigModule;
import com.seven.movie.common.C3954R;
import com.seven.movie.commonres.loading.Gloading;
import com.seven.movie.commonres.loading.GlobalViewAdapter;
import java.util.List;

/* loaded from: classes10.dex */
public final class GlobalConfiguration implements ConfigModule {
    @Override // com.jess.arms.integration.ConfigModule
    public void injectActivityLifecycle(Context context, List<Application.ActivityLifecycleCallbacks> list) {
    }

    @Override // com.jess.arms.integration.ConfigModule
    public void injectFragmentLifecycle(Context context, List<FragmentManager.FragmentLifecycleCallbacks> list) {
    }

    @Override // com.jess.arms.integration.ConfigModule
    public void applyOptions(Context context, GlobalConfigModule.Builder builder) {
        Gloading.initDefault(new GlobalViewAdapter());
        ToastUtils.setGloableLayout(C3954R.C3961layout.toast_layout, C3954R.C3959id.tv_toast);
    }

    @Override // com.jess.arms.integration.ConfigModule
    public void injectAppLifecycle(Context context, List<AppLifecycles> list) {
        list.add(new AppLifecyclesImpl());
    }
}
