package com.seven.movie.smallweb.app;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.gen.p031mh.webapps.utils.Utils;
import com.jess.arms.base.delegate.AppLifecycles;
import com.jess.arms.integration.ConfigModule;
import com.jess.arms.p047di.module.GlobalConfigModule;
import com.seven.movie.commonservice.api.ClientIdentity;
import java.util.List;

/* loaded from: classes4.dex */
public final class GlobalConfiguration implements ConfigModule {
    @Override // com.jess.arms.integration.ConfigModule
    public void applyOptions(Context context, GlobalConfigModule.Builder builder) {
    }

    @Override // com.jess.arms.integration.ConfigModule
    public void injectActivityLifecycle(Context context, List<Application.ActivityLifecycleCallbacks> list) {
    }

    @Override // com.jess.arms.integration.ConfigModule
    public void injectFragmentLifecycle(Context context, List<FragmentManager.FragmentLifecycleCallbacks> list) {
    }

    @Override // com.jess.arms.integration.ConfigModule
    public void injectAppLifecycle(Context context, List<AppLifecycles> list) {
        list.add(new AppLifecyclesImpl());
        ClientIdentity.getDefault().smallWebVersion = Utils.SDK_VERSION;
    }
}
