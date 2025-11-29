package com.kwad.sdk.core.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
class KSLifecycleOld implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    private static KSLifecycleOld f3303a;

    /* renamed from: b  reason: collision with root package name */
    private Application f3304b;
    private WeakReference<Activity> e;
    private boolean c = true;
    private int d = 0;
    private final List<b> f = new CopyOnWriteArrayList();

    private KSLifecycleOld() {
    }

    public static KSLifecycleOld a() {
        if (f3303a == null) {
            synchronized (KSLifecycleOld.class) {
                if (f3303a == null) {
                    f3303a = new KSLifecycleOld();
                }
            }
        }
        return f3303a;
    }

    private void b() {
        try {
            this.c = false;
            for (b bVar : this.f) {
                bVar.a();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void c() {
        try {
            this.c = true;
            for (b bVar : this.f) {
                bVar.b();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void a(Context context) {
        try {
            Application application = (Application) context;
            this.f3304b = application;
            application.registerActivityLifecycleCallbacks(this);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public Application getApplication() {
        return this.f3304b;
    }

    public Activity getCurrentActivity() {
        WeakReference<Activity> weakReference = this.e;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public boolean isAppOnForeground() {
        return !this.c;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            for (b bVar : this.f) {
                bVar.a(activity, bundle);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        try {
            for (b bVar : this.f) {
                bVar.c(activity);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        try {
            for (b bVar : this.f) {
                bVar.b(activity);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        try {
            this.e = new WeakReference<>(activity);
            for (b bVar : this.f) {
                bVar.a(activity);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        try {
            int i = this.d + 1;
            this.d = i;
            if (i != 1) {
                return;
            }
            b();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        try {
            int i = this.d - 1;
            this.d = i;
            if (i != 0) {
                return;
            }
            c();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void registerLifecycleListener(b bVar) {
        this.f.add(bVar);
    }

    public void unRegisterLifecycleListener(b bVar) {
        this.f.remove(bVar);
    }
}
