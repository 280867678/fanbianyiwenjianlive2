package com.jess.arms.integration.lifecycle;

import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes7.dex */
public final class ActivityLifecycleForRxLifecycle_Factory implements Factory<ActivityLifecycleForRxLifecycle> {
    private final Provider<FragmentLifecycleForRxLifecycle> mFragmentLifecycleProvider;

    public ActivityLifecycleForRxLifecycle_Factory(Provider<FragmentLifecycleForRxLifecycle> provider) {
        this.mFragmentLifecycleProvider = provider;
    }

    @Override // javax.inject.Provider
    public ActivityLifecycleForRxLifecycle get() {
        return provideInstance(this.mFragmentLifecycleProvider);
    }

    public static ActivityLifecycleForRxLifecycle provideInstance(Provider<FragmentLifecycleForRxLifecycle> provider) {
        ActivityLifecycleForRxLifecycle activityLifecycleForRxLifecycle = new ActivityLifecycleForRxLifecycle();
        ActivityLifecycleForRxLifecycle_MembersInjector.injectMFragmentLifecycle(activityLifecycleForRxLifecycle, DoubleCheck.lazy(provider));
        return activityLifecycleForRxLifecycle;
    }

    public static ActivityLifecycleForRxLifecycle_Factory create(Provider<FragmentLifecycleForRxLifecycle> provider) {
        return new ActivityLifecycleForRxLifecycle_Factory(provider);
    }

    public static ActivityLifecycleForRxLifecycle newActivityLifecycleForRxLifecycle() {
        return new ActivityLifecycleForRxLifecycle();
    }
}
