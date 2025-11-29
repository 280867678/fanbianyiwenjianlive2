package com.hjq.toast;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.WindowManager;

@TargetApi(19)
/* loaded from: classes2.dex */
public final class WindowHelper implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public final ArrayMap<String, Activity> f32475a = new ArrayMap<>();

    /* renamed from: b */
    public final ToastHelper f32476b;

    /* renamed from: c */
    public String f32477c;

    public WindowHelper(ToastHelper toastHelper) {
        this.f32476b = toastHelper;
    }

    /* renamed from: a */
    public static WindowHelper m8713a(ToastHelper toastHelper, Application application) {
        WindowHelper windowHelper = new WindowHelper(toastHelper);
        application.registerActivityLifecycleCallbacks(windowHelper);
        return windowHelper;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.f32477c = m8712a((Object) activity);
        this.f32475a.put(this.f32477c, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.f32475a.remove(m8712a((Object) activity));
        if (m8712a((Object) activity).equals(this.f32477c)) {
            this.f32477c = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f32476b.m8734a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f32477c = m8712a((Object) activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.f32477c = m8712a((Object) activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    /* renamed from: a */
    public WindowManager m8715a() throws NullPointerException {
        Activity activity;
        String str = this.f32477c;
        if (str != null && (activity = this.f32475a.get(str)) != null) {
            return m8714a(activity);
        }
        throw new NullPointerException();
    }

    /* renamed from: a */
    public static String m8712a(Object obj) {
        return obj.getClass().getName() + Integer.toHexString(obj.hashCode());
    }

    /* renamed from: a */
    public static WindowManager m8714a(Activity activity) {
        return (WindowManager) activity.getSystemService("window");
    }
}
