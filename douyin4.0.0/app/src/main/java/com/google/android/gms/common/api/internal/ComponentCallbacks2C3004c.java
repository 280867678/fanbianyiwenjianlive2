package com.google.android.gms.common.api.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.C3335v;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.c */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C3004c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: a */
    private static final ComponentCallbacks2C3004c f21071a = new ComponentCallbacks2C3004c();

    /* renamed from: b */
    private final AtomicBoolean f21072b = new AtomicBoolean();

    /* renamed from: c */
    private final AtomicBoolean f21073c = new AtomicBoolean();
    @GuardedBy("sInstance")

    /* renamed from: d */
    private final ArrayList<AbstractC3005a> f21074d = new ArrayList<>();
    @GuardedBy("sInstance")

    /* renamed from: e */
    private boolean f21075e = false;

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.internal.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC3005a {
        @KeepForSdk
        /* renamed from: a */
        void mo16782a(boolean z);
    }

    @KeepForSdk
    private ComponentCallbacks2C3004c() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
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

    @KeepForSdk
    /* renamed from: a */
    public static ComponentCallbacks2C3004c m22225a() {
        return f21071a;
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m22224a(Application application) {
        synchronized (f21071a) {
            if (!f21071a.f21075e) {
                application.registerActivityLifecycleCallbacks(f21071a);
                application.registerComponentCallbacks(f21071a);
                f21071a.f21075e = true;
            }
        }
    }

    @KeepForSdk
    @TargetApi(16)
    /* renamed from: a */
    public final boolean m22222a(boolean z) {
        if (!this.f21073c.get()) {
            if (!C3335v.m20990e()) {
                return z;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!this.f21073c.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f21072b.set(true);
            }
        }
        return m22221b();
    }

    @KeepForSdk
    /* renamed from: b */
    public final boolean m22221b() {
        return this.f21072b.get();
    }

    @KeepForSdk
    /* renamed from: a */
    public final void m22223a(AbstractC3005a aVar) {
        synchronized (f21071a) {
            this.f21074d.add(aVar);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean compareAndSet = this.f21072b.compareAndSet(true, false);
        this.f21073c.set(true);
        if (compareAndSet) {
            m22220b(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        boolean compareAndSet = this.f21072b.compareAndSet(true, false);
        this.f21073c.set(true);
        if (compareAndSet) {
            m22220b(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i == 20 && this.f21072b.compareAndSet(false, true)) {
            this.f21073c.set(true);
            m22220b(true);
        }
    }

    /* renamed from: b */
    private final void m22220b(boolean z) {
        synchronized (f21071a) {
            ArrayList<AbstractC3005a> arrayList = this.f21074d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                AbstractC3005a aVar = arrayList.get(i);
                i++;
                aVar.mo16782a(z);
            }
        }
    }
}
