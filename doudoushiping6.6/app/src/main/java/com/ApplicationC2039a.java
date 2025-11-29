package com;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import arm.model.soft.SoftInfo;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ۖۢۢۢۖۖۢۢۖۖۢۖۢۖۢۢۢۢۢۖۢۖۢۢۢۖۢۖۢۖ */
/* renamed from: com.a */
/* loaded from: classes6.dex */
public class ApplicationC2039a extends Application implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public final AtomicReference<SoftInfo> f4023a = new AtomicReference<>();

    /* renamed from: a */
    public /* synthetic */ void m68431a(Activity activity, C7731jX jXVar) {
        this.f4023a.set(jXVar);
        C11426rF c = C11426rF.m33600c();
        c.m33633a(activity);
        c.f39113c.set(jXVar);
        c.m33613b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(final Activity activity, Bundle bundle) {
        if (this.f4023a.get() == null) {
            C7706iz.m44029b().m44035a(new AbstractC3278aq() { // from class: com.ar
                @Override // com.AbstractC3278aq
                /* renamed from: a */
                public final void mo33536a(Object obj) {
                    ApplicationC2039a.this.m68431a(activity, (C7731jX) obj);
                }
            }, C7715jH.appkey.get());
            return;
        }
        C11426rF c = C11426rF.m33600c();
        c.m33633a(activity);
        c.f39113c.set((C7731jX) this.f4023a.get());
        c.m33613b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        registerActivityLifecycleCallbacks(this);
    }
}
