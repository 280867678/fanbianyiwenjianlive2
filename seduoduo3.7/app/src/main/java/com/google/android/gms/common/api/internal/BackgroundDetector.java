package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

@KeepForSdk
/* loaded from: classes.dex */
public final class BackgroundDetector implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: a */
    public static final BackgroundDetector f19907a = new BackgroundDetector();

    /* renamed from: b */
    public final AtomicBoolean f19908b = new AtomicBoolean();

    /* renamed from: c */
    public final AtomicBoolean f19909c = new AtomicBoolean();

    /* renamed from: d */
    public final ArrayList<BackgroundStateChangeListener> f19910d = new ArrayList<>();

    /* renamed from: e */
    public boolean f19911e = false;

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface BackgroundStateChangeListener {
        @KeepForSdk
        /* renamed from: a */
        void mo16674a(boolean z);
    }

    @KeepForSdk
    /* renamed from: a */
    public static BackgroundDetector m24955a() {
        return f19907a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean compareAndSet = this.f19908b.compareAndSet(true, false);
        this.f19909c.set(true);
        if (compareAndSet) {
            m24952a(false);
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
        boolean compareAndSet = this.f19908b.compareAndSet(true, false);
        this.f19909c.set(true);
        if (compareAndSet) {
            m24952a(false);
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
        if (i == 20 && this.f19908b.compareAndSet(false, true)) {
            this.f19909c.set(true);
            m24952a(true);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m24954a(Application application) {
        synchronized (f19907a) {
            if (!f19907a.f19911e) {
                application.registerActivityLifecycleCallbacks(f19907a);
                application.registerComponentCallbacks(f19907a);
                f19907a.f19911e = true;
            }
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public final void m24953a(BackgroundStateChangeListener backgroundStateChangeListener) {
        synchronized (f19907a) {
            this.f19910d.add(backgroundStateChangeListener);
        }
    }

    /* renamed from: a */
    public final void m24952a(boolean z) {
        synchronized (f19907a) {
            ArrayList<BackgroundStateChangeListener> arrayList = this.f19910d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                BackgroundStateChangeListener backgroundStateChangeListener = arrayList.get(i);
                i++;
                backgroundStateChangeListener.mo16674a(z);
            }
        }
    }
}
