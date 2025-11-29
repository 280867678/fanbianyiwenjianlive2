package tencent.p062bb;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.ArrayMap;
import android.view.WindowManager;

@TargetApi(19)
/* renamed from: tencent.bb.g */
/* loaded from: classes.dex */
public final class WindowHelper implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public final ArrayMap<String, Activity> f5998a = new ArrayMap<>();

    /* renamed from: b */
    public final ToastHelper f5999b;

    /* renamed from: c */
    public String f6000c;

    public WindowHelper(ToastHelper dVar) {
        this.f5999b = dVar;
    }

    /* renamed from: a */
    public static String m9703a(Object obj) {
        return obj.getClass().getName() + Integer.toHexString(obj.hashCode());
    }

    /* renamed from: b */
    public WindowManager m9702b() {
        Activity activity;
        String str = this.f6000c;
        if (str != null && (activity = this.f5998a.get(str)) != null) {
            return (WindowManager) activity.getSystemService("window");
        }
        throw null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        String a = m9703a(activity);
        this.f6000c = a;
        this.f5998a.put(a, activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.f5998a.remove(m9703a(activity));
        if (m9703a(activity).equals(this.f6000c)) {
            this.f6000c = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f5999b.m9704a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f6000c = m9703a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.f6000c = m9703a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
