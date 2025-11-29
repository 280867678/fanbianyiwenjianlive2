package com.jess.arms.integration;

import android.app.Application;
import androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks;
import com.jess.arms.integration.cache.Cache;
import dagger.Lazy;
import dagger.MembersInjector;
import dagger.internal.DoubleCheck;
import java.util.List;
import javax.inject.Provider;

public final class ActivityLifecycle_MembersInjector implements MembersInjector<ActivityLifecycle> {
    private final Provider<AppManager> mAppManagerProvider;
    private final Provider<Application> mApplicationProvider;
    private final Provider<Cache<String, Object>> mExtrasProvider;
    private final Provider<FragmentLifecycleCallbacks> mFragmentLifecycleProvider;
    private final Provider<List<FragmentLifecycleCallbacks>> mFragmentLifecyclesProvider;

    public ActivityLifecycle_MembersInjector(Provider<AppManager> provider, Provider<Application> provider2, Provider<Cache<String, Object>> provider3, Provider<FragmentLifecycleCallbacks> provider4, Provider<List<FragmentLifecycleCallbacks>> provider5) {
        this.mAppManagerProvider = provider;
        this.mApplicationProvider = provider2;
        this.mExtrasProvider = provider3;
        this.mFragmentLifecycleProvider = provider4;
        this.mFragmentLifecyclesProvider = provider5;
    }

    public static MembersInjector<ActivityLifecycle> create(Provider<AppManager> provider, Provider<Application> provider2, Provider<Cache<String, Object>> provider3, Provider<FragmentLifecycleCallbacks> provider4, Provider<List<FragmentLifecycleCallbacks>> provider5) {
        return new ActivityLifecycle_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public void injectMembers(ActivityLifecycle activityLifecycle) {
        injectMAppManager(activityLifecycle, (AppManager) this.mAppManagerProvider.get());
        injectMApplication(activityLifecycle, (Application) this.mApplicationProvider.get());
        injectMExtras(activityLifecycle, (Cache) this.mExtrasProvider.get());
        injectMFragmentLifecycle(activityLifecycle, DoubleCheck.lazy(this.mFragmentLifecycleProvider));
        injectMFragmentLifecycles(activityLifecycle, DoubleCheck.lazy(this.mFragmentLifecyclesProvider));
    }

    public static void injectMAppManager(ActivityLifecycle activityLifecycle, AppManager appManager) {
        activityLifecycle.mAppManager = appManager;
    }

    public static void injectMApplication(ActivityLifecycle activityLifecycle, Application application) {
        activityLifecycle.mApplication = application;
    }

    public static void injectMExtras(ActivityLifecycle activityLifecycle, Cache<String, Object> cache) {
        activityLifecycle.mExtras = cache;
    }

    public static void injectMFragmentLifecycle(ActivityLifecycle activityLifecycle, Lazy<FragmentLifecycleCallbacks> lazy) {
        activityLifecycle.mFragmentLifecycle = lazy;
    }

    public static void injectMFragmentLifecycles(ActivityLifecycle activityLifecycle, Lazy<List<FragmentLifecycleCallbacks>> lazy) {
        activityLifecycle.mFragmentLifecycles = lazy;
    }
}
