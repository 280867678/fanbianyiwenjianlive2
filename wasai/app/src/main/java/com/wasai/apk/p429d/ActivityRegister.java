package com.wasai.apk.p429d;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.p431f.OnCommonListener;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.d.a */
/* loaded from: classes2.dex */
public class ActivityRegister implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private static ActivityRegister f22062a;

    /* renamed from: b */
    private int f22063b;

    /* renamed from: c */
    private boolean f22064c;

    /* renamed from: d */
    private List<OnCommonListener<Boolean>> f22065d = new ArrayList();

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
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

    private ActivityRegister() {
        AppManager.m4489h().registerActivityLifecycleCallbacks(this);
    }

    /* renamed from: a */
    public static ActivityRegister m4468a() {
        if (f22062a == null) {
            f22062a = new ActivityRegister();
        }
        return f22062a;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.f22063b++;
        m4466b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        this.f22063b--;
        m4466b();
    }

    /* renamed from: a */
    public final void m4467a(OnCommonListener<Boolean> aVar) {
        if (aVar != null && !this.f22065d.contains(aVar)) {
            this.f22065d.add(aVar);
        }
    }

    /* renamed from: b */
    private void m4466b() {
        boolean z = this.f22063b == 0;
        if (z != this.f22064c) {
            this.f22064c = z;
            for (OnCommonListener<Boolean> aVar : this.f22065d) {
                aVar.mo3663a(Boolean.valueOf(this.f22064c));
            }
        }
    }
}
