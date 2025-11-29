package com.tencent.beacon.p029b;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.tencent.beacon.p023a.p026c.AppInfo;

/* renamed from: com.tencent.beacon.b.b */
/* loaded from: classes2.dex */
public class SimpleLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    /* renamed from: a */
    public void m12876a(Activity activity) {
        AppInfo.f9835f = true;
        activity.getApplication().unregisterActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        m12876a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        m12876a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        m12876a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        m12876a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        m12876a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        m12876a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        m12876a(activity);
    }
}
