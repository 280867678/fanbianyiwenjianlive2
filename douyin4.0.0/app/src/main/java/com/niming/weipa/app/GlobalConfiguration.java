package com.niming.weipa.app;

import android.app.Application;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.niming.framework.base_app.AppLifecycles;
import com.niming.framework.base_app.AppLifecyclesImpl;
import com.niming.framework.base_app.ConfigModule;
import java.util.List;

/* loaded from: classes2.dex */
public class GlobalConfiguration implements ConfigModule {
    @Override // com.niming.framework.base_app.ConfigModule
    public void injectActivityLifecycle(Context context, List<Application.ActivityLifecycleCallbacks> list) {
    }

    @Override // com.niming.framework.base_app.ConfigModule
    public void injectFragmentLifecycle(Context context, List<FragmentManager.AbstractC0712b> list) {
    }

    @Override // com.niming.framework.base_app.ConfigModule
    public void injectAppLifecycle(Context context, List<AppLifecycles> list) {
        list.add(new AppLifecyclesImpl());
    }
}
