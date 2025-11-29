package com.p380uc.crashsdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.p380uc.crashsdk.p381a.C6420a;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.uc.crashsdk.c */
/* loaded from: classes.dex */
public final class C6430c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private boolean f25900a = false;

    /* renamed from: b */
    private boolean f25901b = false;

    /* renamed from: a */
    private void m4339a(int i) {
        WeakHashMap weakHashMap;
        WeakHashMap weakHashMap2;
        if (C6432e.m4199u()) {
            C6420a.m4541a("crashsdk", "[LifeCycle] ignore state change while crashing");
            return;
        }
        boolean z = true;
        boolean z2 = 1 == i;
        if (!z2) {
            weakHashMap2 = C6429b.f25865ab;
            for (Map.Entry entry : weakHashMap2.entrySet()) {
                Object value = entry.getValue();
                if (value != null && ((Integer) value).intValue() == 1) {
                    break;
                }
            }
        }
        z = z2;
        if (this.f25900a != z) {
            C6429b.m4369b(z);
            this.f25900a = z;
        }
        weakHashMap = C6429b.f25865ab;
        boolean isEmpty = weakHashMap.isEmpty();
        if (this.f25901b == isEmpty) {
            return;
        }
        if (isEmpty) {
            C6429b.m4343w();
        }
        this.f25901b = isEmpty;
    }

    /* renamed from: a */
    private void m4338a(Activity activity, int i) {
        WeakHashMap weakHashMap;
        WeakHashMap weakHashMap2;
        String unused = C6429b.f25867ad = 1 == i ? activity.getComponentName().flattenToShortString() : "";
        C6429b.m4409D();
        if (C6438g.m4143J()) {
            boolean unused2 = C6429b.f25866ac = true;
            weakHashMap = C6429b.f25865ab;
            synchronized (weakHashMap) {
                weakHashMap2 = C6429b.f25865ab;
                weakHashMap2.put(activity, Integer.valueOf(i));
                m4339a(i);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m4338a(activity, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        WeakHashMap weakHashMap;
        WeakHashMap weakHashMap2;
        if (C6438g.m4143J()) {
            boolean unused = C6429b.f25866ac = true;
            weakHashMap = C6429b.f25865ab;
            synchronized (weakHashMap) {
                weakHashMap2 = C6429b.f25865ab;
                weakHashMap2.remove(activity);
                m4339a(2);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m4338a(activity, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m4338a(activity, 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        m4338a(activity, 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        m4338a(activity, 2);
    }
}
