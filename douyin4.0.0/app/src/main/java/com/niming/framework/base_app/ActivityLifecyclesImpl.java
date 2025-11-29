package com.niming.framework.base_app;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.niming.framework.base.IActivity;
import com.niming.framework.p291a.EventUtils;

/* renamed from: com.niming.framework.base_app.a */
/* loaded from: classes2.dex */
public class ActivityLifecyclesImpl implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if ((activity instanceof IActivity) && ((IActivity) activity).useEventBus()) {
            EventUtils.m12182a(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if ((activity instanceof IActivity) && ((IActivity) activity).useEventBus()) {
            EventUtils.m12181b(activity);
        }
    }
}
