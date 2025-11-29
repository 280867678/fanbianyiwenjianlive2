package com.huxq17.floatball.libarary;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* renamed from: com.huxq17.floatball.libarary.a */
/* loaded from: classes2.dex */
public class ActivityLifeCycleListener implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private int f26538a;

    /* renamed from: b */
    private FloatBallManager f26539b;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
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

    public ActivityLifeCycleListener(FloatBallManager cVar) {
        this.f26539b = cVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f26538a++;
        m14866a(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f26538a--;
        if (!m14867a()) {
            m14866a(false);
        }
    }

    /* renamed from: a */
    public boolean m14867a() {
        return this.f26538a > 0;
    }

    /* renamed from: a */
    private void m14866a(boolean z) {
        if (z) {
            this.f26539b.m14801g();
        } else {
            this.f26539b.m14797k();
        }
    }
}
