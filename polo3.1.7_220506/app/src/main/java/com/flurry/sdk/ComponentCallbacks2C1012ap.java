package com.flurry.sdk;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import com.flurry.sdk.C1010ao;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.flurry.sdk.ap */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C1012ap extends C1409m<C1010ao> implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: d */
    public static String f2266d;

    /* renamed from: a */
    public int f2267a;

    /* renamed from: b */
    public final Set<String> f2268b;

    public ComponentCallbacks2C1012ap() {
        super("ApplicationLifecycleProvider");
        this.f2267a = 0;
        Application application = (Application) C1038b.m19815a();
        if (application != null) {
            this.f2267a = application.getResources().getConfiguration().orientation;
            application.registerActivityLifecycleCallbacks(this);
            application.registerComponentCallbacks(this);
        } else {
            C1150cy.m19609a(6, "ApplicationLifecycleProvider", "Context is null when initializing.");
        }
        this.f2268b = new HashSet();
    }

    /* renamed from: a */
    private void m19853a(Activity activity, C1010ao.EnumC1011a aVar) {
        Bundle extras;
        Bundle bundle = new Bundle();
        bundle.putString("activity_name", activity.getLocalClassName());
        if (C1010ao.EnumC1011a.CREATED.equals(aVar)) {
            try {
                Intent intent = activity.getIntent();
                if (!(intent == null || (extras = intent.getExtras()) == null)) {
                    bundle.putBundle("launch_options", extras);
                }
            } catch (Throwable unused) {
                C1150cy.m19609a(6, "ApplicationLifecycleProvider", "Error to get Launch Options from the Intent.");
            }
        }
        notifyObservers(new C1010ao(aVar, bundle));
    }

    @Override // com.flurry.sdk.C1409m
    public final void destroy() {
        super.destroy();
        Application application = (Application) C1038b.m19815a();
        application.unregisterActivityLifecycleCallbacks(this);
        application.unregisterComponentCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m19853a(activity, C1010ao.EnumC1011a.CREATED);
        synchronized (this) {
            if (f2266d == null) {
                f2266d = activity.getClass().getName();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        m19853a(activity, C1010ao.EnumC1011a.DESTROYED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m19853a(activity, C1010ao.EnumC1011a.PAUSED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m19853a(activity, C1010ao.EnumC1011a.RESUMED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        m19853a(activity, C1010ao.EnumC1011a.SAVE_STATE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.f2268b.add(activity.toString());
        m19853a(activity, C1010ao.EnumC1011a.STARTED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        this.f2268b.remove(activity.toString());
        m19853a(activity, C1010ao.EnumC1011a.STOPPED);
        if (this.f2268b.isEmpty()) {
            m19853a(activity, C1010ao.EnumC1011a.APP_BACKGROUND);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int i = configuration.orientation;
        if (this.f2267a != i) {
            this.f2267a = i;
            Bundle bundle = new Bundle();
            bundle.putInt("orientation_name", this.f2267a);
            notifyObservers(new C1010ao(C1010ao.EnumC1011a.APP_ORIENTATION_CHANGE, bundle));
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        m19854a(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        m19854a(i);
    }

    /* renamed from: a */
    private void m19854a(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("trim_memory_level", i);
        notifyObservers(new C1010ao(C1010ao.EnumC1011a.TRIM_MEMORY, bundle));
    }
}
