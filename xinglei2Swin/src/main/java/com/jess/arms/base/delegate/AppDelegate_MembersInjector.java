package com.jess.arms.base.delegate;

import android.app.Application.ActivityLifecycleCallbacks;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class AppDelegate_MembersInjector implements MembersInjector<AppDelegate> {
    private final Provider<ActivityLifecycleCallbacks> mActivityLifecycleForRxLifecycleProvider;
    private final Provider<ActivityLifecycleCallbacks> mActivityLifecycleProvider;

    public AppDelegate_MembersInjector(Provider<ActivityLifecycleCallbacks> provider, Provider<ActivityLifecycleCallbacks> provider2) {
        this.mActivityLifecycleProvider = provider;
        this.mActivityLifecycleForRxLifecycleProvider = provider2;
    }

    public static MembersInjector<AppDelegate> create(Provider<ActivityLifecycleCallbacks> provider, Provider<ActivityLifecycleCallbacks> provider2) {
        return new AppDelegate_MembersInjector(provider, provider2);
    }

    public void injectMembers(AppDelegate appDelegate) {
        injectMActivityLifecycle(appDelegate, (ActivityLifecycleCallbacks) this.mActivityLifecycleProvider.get());
        injectMActivityLifecycleForRxLifecycle(appDelegate, (ActivityLifecycleCallbacks) this.mActivityLifecycleForRxLifecycleProvider.get());
    }

    public static void injectMActivityLifecycle(AppDelegate appDelegate, ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        appDelegate.mActivityLifecycle = activityLifecycleCallbacks;
    }

    public static void injectMActivityLifecycleForRxLifecycle(AppDelegate appDelegate, ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        appDelegate.mActivityLifecycleForRxLifecycle = activityLifecycleCallbacks;
    }
}
