package tencent.p740x3;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Set;
import tencent.p740x3.C6535p;

/* renamed from: tencent.x3.q */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C6551q extends C6423g7<C6535p> implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: l */
    public static String f24545l;

    /* renamed from: j */
    public int f24546j;

    /* renamed from: k */
    public final Set<String> f24547k;

    public ComponentCallbacks2C6551q() {
        super("ApplicationLifecycleProvider");
        this.f24546j = 0;
        Application application = (Application) C6431h0.f24264a;
        if (application != null) {
            this.f24546j = application.getResources().getConfiguration().orientation;
            application.registerActivityLifecycleCallbacks(this);
            application.registerComponentCallbacks(this);
        }
        this.f24547k = new HashSet();
    }

    /* renamed from: k */
    public final void m1532k(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("trim_memory_level", i);
        mo1542e(new C6452i7(this, new C6535p(C6535p.EnumC6536a.TRIM_MEMORY, bundle)));
    }

    /* renamed from: l */
    public final void m1531l(Activity activity, C6535p.EnumC6536a aVar) {
        Bundle extras;
        Bundle bundle = new Bundle();
        bundle.putString("activity_name", activity.getLocalClassName());
        if (C6535p.EnumC6536a.CREATED.equals(aVar)) {
            try {
                Intent intent = activity.getIntent();
                if (!(intent == null || (extras = intent.getExtras()) == null)) {
                    bundle.putBundle("launch_options", extras);
                }
            } catch (Throwable unused) {
            }
        }
        mo1542e(new C6452i7(this, new C6535p(aVar, bundle)));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m1531l(activity, C6535p.EnumC6536a.CREATED);
        synchronized (this) {
            if (f24545l == null) {
                f24545l = activity.getClass().getName();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        m1531l(activity, C6535p.EnumC6536a.DESTROYED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m1531l(activity, C6535p.EnumC6536a.PAUSED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m1531l(activity, C6535p.EnumC6536a.RESUMED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        m1531l(activity, C6535p.EnumC6536a.SAVE_STATE);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.f24547k.add(activity.toString());
        m1531l(activity, C6535p.EnumC6536a.STARTED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        this.f24547k.remove(activity.toString());
        m1531l(activity, C6535p.EnumC6536a.STOPPED);
        if (this.f24547k.isEmpty()) {
            m1531l(activity, C6535p.EnumC6536a.APP_BACKGROUND);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        int i = configuration.orientation;
        if (this.f24546j != i) {
            this.f24546j = i;
            Bundle bundle = new Bundle();
            bundle.putInt("orientation_name", this.f24546j);
            mo1542e(new C6452i7(this, new C6535p(C6535p.EnumC6536a.APP_ORIENTATION_CHANGE, bundle)));
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        m1532k(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        m1532k(i);
    }
}
