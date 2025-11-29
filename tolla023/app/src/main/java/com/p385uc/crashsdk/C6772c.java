package com.p385uc.crashsdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.p385uc.crashsdk.p386a.C6762a;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.uc.crashsdk.c */
/* loaded from: classes.dex */
public final class C6772c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private boolean f26658a = false;

    /* renamed from: b */
    private boolean f26659b = false;

    /* renamed from: a */
    private void m4468a(int i) {
        WeakHashMap weakHashMap;
        WeakHashMap weakHashMap2;
        if (C6774e.m4328u()) {
            C6762a.m4670a("crashsdk", "[LifeCycle] ignore state change while crashing");
            return;
        }
        boolean z = true;
        boolean z2 = 1 == i;
        if (!z2) {
            weakHashMap2 = C6771b.f26623ab;
            for (Map.Entry entry : weakHashMap2.entrySet()) {
                Object value = entry.getValue();
                if (value != null && ((Integer) value).intValue() == 1) {
                    break;
                }
            }
        }
        z = z2;
        if (this.f26658a != z) {
            C6771b.m4498b(z);
            this.f26658a = z;
        }
        weakHashMap = C6771b.f26623ab;
        boolean isEmpty = weakHashMap.isEmpty();
        if (this.f26659b == isEmpty) {
            return;
        }
        if (isEmpty) {
            C6771b.m4472w();
        }
        this.f26659b = isEmpty;
    }

    /* renamed from: a */
    private void m4467a(Activity activity, int i) {
        WeakHashMap weakHashMap;
        WeakHashMap weakHashMap2;
        String unused = C6771b.f26625ad = 1 == i ? activity.getComponentName().flattenToShortString() : "";
        C6771b.m4538D();
        if (C6780g.m4272J()) {
            boolean unused2 = C6771b.f26624ac = true;
            weakHashMap = C6771b.f26623ab;
            synchronized (weakHashMap) {
                weakHashMap2 = C6771b.f26623ab;
                weakHashMap2.put(activity, Integer.valueOf(i));
                m4468a(i);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m4467a(activity, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        WeakHashMap weakHashMap;
        WeakHashMap weakHashMap2;
        if (C6780g.m4272J()) {
            boolean unused = C6771b.f26624ac = true;
            weakHashMap = C6771b.f26623ab;
            synchronized (weakHashMap) {
                weakHashMap2 = C6771b.f26623ab;
                weakHashMap2.remove(activity);
                m4468a(2);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m4467a(activity, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m4467a(activity, 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        m4467a(activity, 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        m4467a(activity, 2);
    }
}
