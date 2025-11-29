package e.t.a.d;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* compiled from: AppSateManager.java */
@SuppressLint({"NewApi"})
/* loaded from: classes2.dex */
public class c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: c  reason: collision with root package name */
    public static volatile c f11748c;

    /* renamed from: b  reason: collision with root package name */
    public int f11749b;

    public c() {
        new WeakReference(null);
    }

    public static c a() {
        if (f11748c == null) {
            synchronized (c.class) {
                if (f11748c == null) {
                    f11748c = new c();
                }
            }
        }
        return f11748c;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        a(activity);
        activity.isChild();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.isChild();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        a(activity);
        if (!activity.isChild()) {
            activity.getWindow().getDecorView().hashCode();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.f11749b++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        this.f11749b--;
    }

    public void a(Activity activity) {
        new WeakReference(activity);
    }
}
