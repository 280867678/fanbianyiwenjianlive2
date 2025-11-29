package com.wasai.apk.base;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.wasai.apk.activity.PhoneLoginActivity;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.base.a */
/* loaded from: classes2.dex */
public class ActivityObserve implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private List<Activity> f22057a = new ArrayList();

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
        activity.getWindow().addFlags(8192);
        this.f22057a.add(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.f22057a.remove(activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m4470a() {
        for (Activity activity : this.f22057a) {
            if (activity.getClass() != PhoneLoginActivity.class && !activity.isFinishing()) {
                activity.finish();
            }
        }
    }
}
