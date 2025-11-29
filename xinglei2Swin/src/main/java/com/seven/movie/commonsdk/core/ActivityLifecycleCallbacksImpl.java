package com.seven.movie.commonsdk.core;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.os.Bundle;
import timber.log.Timber;

public class ActivityLifecycleCallbacksImpl implements ActivityLifecycleCallbacks {
    public void onActivityCreated(Activity activity, Bundle bundle) {
        bundle = new StringBuilder();
        bundle.append(activity);
        bundle.append(" - onActivityCreated");
        Timber.i(bundle.toString(), new Object[null]);
    }

    public void onActivityStarted(Activity activity) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(activity);
        stringBuilder.append(" - onActivityStarted");
        Timber.i(stringBuilder.toString(), new Object[0]);
        activity.getIntent().getBooleanExtra("isInitToolbar", false);
    }

    public void onActivityResumed(Activity activity) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(activity);
        stringBuilder.append(" - onActivityResumed");
        Timber.i(stringBuilder.toString(), new Object[0]);
    }

    public void onActivityPaused(Activity activity) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(activity);
        stringBuilder.append(" - onActivityPaused");
        Timber.i(stringBuilder.toString(), new Object[0]);
    }

    public void onActivityStopped(Activity activity) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(activity);
        stringBuilder.append(" - onActivityStopped");
        Timber.i(stringBuilder.toString(), new Object[0]);
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        bundle = new StringBuilder();
        bundle.append(activity);
        bundle.append(" - onActivitySaveInstanceState");
        Timber.i(bundle.toString(), new Object[null]);
    }

    public void onActivityDestroyed(Activity activity) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(activity);
        stringBuilder.append(" - onActivityDestroyed");
        Timber.i(stringBuilder.toString(), new Object[0]);
        activity.getIntent().removeExtra("isInitToolbar");
    }
}
