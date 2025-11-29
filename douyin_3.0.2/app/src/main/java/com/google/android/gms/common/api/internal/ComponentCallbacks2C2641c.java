package com.google.android.gms.common.api.internal;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.C2972v;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.c */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C2641c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: a */
    private static final ComponentCallbacks2C2641c f19045a = new ComponentCallbacks2C2641c();

    /* renamed from: b */
    private final AtomicBoolean f19046b = new AtomicBoolean();

    /* renamed from: c */
    private final AtomicBoolean f19047c = new AtomicBoolean();
    @GuardedBy("sInstance")

    /* renamed from: d */
    private final ArrayList<AbstractC2642a> f19048d = new ArrayList<>();
    @GuardedBy("sInstance")

    /* renamed from: e */
    private boolean f19049e = false;

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.internal.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC2642a {
        @KeepForSdk
        /* renamed from: a */
        void mo14197a(boolean z);
    }

    @KeepForSdk
    private ComponentCallbacks2C2641c() {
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
    public static ComponentCallbacks2C2641c m19640a() {
        return f19045a;
    }

    @KeepForSdk
    /* renamed from: a */
    public static void m19639a(Application application) {
        synchronized (f19045a) {
            if (!f19045a.f19049e) {
                application.registerActivityLifecycleCallbacks(f19045a);
                application.registerComponentCallbacks(f19045a);
                f19045a.f19049e = true;
            }
        }
    }

    @KeepForSdk
    @TargetApi(16)
    /* renamed from: a */
    public final boolean m19637a(boolean z) {
        if (!this.f19047c.get()) {
            if (!C2972v.m18405e()) {
                return z;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!this.f19047c.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f19046b.set(true);
            }
        }
        return m19636b();
    }

    @KeepForSdk
    /* renamed from: b */
    public final boolean m19636b() {
        return this.f19046b.get();
    }

    @KeepForSdk
    /* renamed from: a */
    public final void m19638a(AbstractC2642a aVar) {
        synchronized (f19045a) {
            this.f19048d.add(aVar);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean compareAndSet = this.f19046b.compareAndSet(true, false);
        this.f19047c.set(true);
        if (compareAndSet) {
            m19635b(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        boolean compareAndSet = this.f19046b.compareAndSet(true, false);
        this.f19047c.set(true);
        if (compareAndSet) {
            m19635b(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i == 20 && this.f19046b.compareAndSet(false, true)) {
            this.f19047c.set(true);
            m19635b(true);
        }
    }

    /* renamed from: b */
    private final void m19635b(boolean z) {
        synchronized (f19045a) {
            ArrayList<AbstractC2642a> arrayList = this.f19048d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                AbstractC2642a aVar = arrayList.get(i);
                i++;
                aVar.mo14197a(z);
            }
        }
    }
}
