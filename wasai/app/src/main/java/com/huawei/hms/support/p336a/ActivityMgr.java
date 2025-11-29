package com.huawei.hms.support.p336a;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.huawei.hms.support.p344d.HMSLog;
import java.lang.ref.WeakReference;

/* renamed from: com.huawei.hms.support.a.a */
/* loaded from: classes.dex */
public final class ActivityMgr implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public static final ActivityMgr f16224a = new ActivityMgr();

    /* renamed from: b */
    private WeakReference<Activity> f16225b;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    private ActivityMgr() {
    }

    /* renamed from: a */
    public Activity m8066a() {
        if (this.f16225b == null) {
            HMSLog.m7977b("ActivityMgr", "mCurrentActivity is " + this.f16225b);
            return null;
        }
        HMSLog.m7977b("ActivityMgr", "mCurrentActivity.get() is " + this.f16225b.get());
        return this.f16225b.get();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        HMSLog.m7979a("ActivityMgr", "onCreated:" + m8065a(activity));
        this.f16225b = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        HMSLog.m7979a("ActivityMgr", "onStarted:" + m8065a(activity));
        this.f16225b = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        HMSLog.m7979a("ActivityMgr", "onResumed:" + m8065a(activity));
        this.f16225b = new WeakReference<>(activity);
    }

    /* renamed from: a */
    private static String m8065a(Object obj) {
        if (obj == null) {
            return "null";
        }
        return obj.getClass().getName() + '@' + Integer.toHexString(obj.hashCode());
    }
}
