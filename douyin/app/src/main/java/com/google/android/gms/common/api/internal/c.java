package com.google.android.gms.common.api.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.v;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
/* loaded from: classes.dex */
public final class c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
    private static final c s0 = new c();
    private final AtomicBoolean o0 = new AtomicBoolean();
    private final AtomicBoolean p0 = new AtomicBoolean();
    @GuardedBy("sInstance")
    private final ArrayList<a> q0 = new ArrayList<>();
    @GuardedBy("sInstance")
    private boolean r0 = false;

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface a {
        @KeepForSdk
        void a(boolean z);
    }

    @KeepForSdk
    private c() {
    }

    @KeepForSdk
    public static void a(Application application) {
        synchronized (s0) {
            if (!s0.r0) {
                application.registerActivityLifecycleCallbacks(s0);
                application.registerComponentCallbacks(s0);
                s0.r0 = true;
            }
        }
    }

    @KeepForSdk
    public static c b() {
        return s0;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean compareAndSet = this.o0.compareAndSet(true, false);
        this.p0.set(true);
        if (compareAndSet) {
            b(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        boolean compareAndSet = this.o0.compareAndSet(true, false);
        this.p0.set(true);
        if (compareAndSet) {
            b(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i == 20 && this.o0.compareAndSet(false, true)) {
            this.p0.set(true);
            b(true);
        }
    }

    private final void b(boolean z) {
        synchronized (s0) {
            ArrayList<a> arrayList = this.q0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                a aVar = arrayList.get(i);
                i++;
                aVar.a(z);
            }
        }
    }

    @KeepForSdk
    @TargetApi(16)
    public final boolean a(boolean z) {
        if (!this.p0.get()) {
            if (!v.e()) {
                return z;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!this.p0.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.o0.set(true);
            }
        }
        return a();
    }

    @KeepForSdk
    public final boolean a() {
        return this.o0.get();
    }

    @KeepForSdk
    public final void a(a aVar) {
        synchronized (s0) {
            this.q0.add(aVar);
        }
    }
}
