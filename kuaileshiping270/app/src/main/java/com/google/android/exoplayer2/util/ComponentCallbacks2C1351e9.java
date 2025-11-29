package com.google.android.exoplayer2.util;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import com.google.android.exoplayer2.util.C1315d9;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.google.android.exoplayer2.util.e9 */
/* loaded from: classes6.dex */
public final class ComponentCallbacks2C1351e9 extends C1820rg<C1315d9> implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
    public static String OooOOOO;
    public final Set<String> OooOOO;
    public int OooOOO0;

    public ComponentCallbacks2C1351e9() {
        super("ApplicationLifecycleProvider");
        this.OooOOO0 = 0;
        Application application = (Application) C1742p9.OooO00o();
        if (application != null) {
            this.OooOOO0 = application.getResources().getConfiguration().orientation;
            application.registerActivityLifecycleCallbacks(this);
            application.registerComponentCallbacks(this);
        } else {
            C1779qa.OooO0OO(6, "ApplicationLifecycleProvider", "Context is null when initializing.");
        }
        this.OooOOO = new HashSet();
    }

    public final void OooOo0O(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("trim_memory_level", i);
        OooOOo(new C1315d9(C1315d9.OooO00o.TRIM_MEMORY, bundle));
    }

    public final void OooOo0o(Activity activity, C1315d9.OooO00o oooO00o) {
        Bundle extras;
        Bundle bundle = new Bundle();
        bundle.putString("activity_name", activity.getLocalClassName());
        if (C1315d9.OooO00o.CREATED.equals(oooO00o)) {
            try {
                Intent intent = activity.getIntent();
                if (!(intent == null || (extras = intent.getExtras()) == null)) {
                    bundle.putBundle("launch_options", extras);
                }
            } catch (Throwable unused) {
                C1779qa.OooO0OO(6, "ApplicationLifecycleProvider", "Error to get Launch Options from the Intent.");
            }
        }
        OooOOo(new C1315d9(oooO00o, bundle));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        OooOo0o(activity, C1315d9.OooO00o.CREATED);
        synchronized (this) {
            if (OooOOOO == null) {
                OooOOOO = activity.getClass().getName();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        OooOo0o(activity, C1315d9.OooO00o.DESTROYED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        OooOo0o(activity, C1315d9.OooO00o.PAUSED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        OooOo0o(activity, C1315d9.OooO00o.RESUMED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        OooOo0o(activity, C1315d9.OooO00o.SAVE_STATE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.OooOOO.add(activity.toString());
        OooOo0o(activity, C1315d9.OooO00o.STARTED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        this.OooOOO.remove(activity.toString());
        OooOo0o(activity, C1315d9.OooO00o.STOPPED);
        if (this.OooOOO.isEmpty()) {
            OooOo0o(activity, C1315d9.OooO00o.APP_BACKGROUND);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int i = configuration.orientation;
        if (this.OooOOO0 != i) {
            this.OooOOO0 = i;
            Bundle bundle = new Bundle();
            bundle.putInt("orientation_name", this.OooOOO0);
            OooOOo(new C1315d9(C1315d9.OooO00o.APP_ORIENTATION_CHANGE, bundle));
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        OooOo0O(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        OooOo0O(i);
    }
}
