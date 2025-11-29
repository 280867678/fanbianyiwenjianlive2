package com.p381uc.crashsdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.p381uc.crashsdk.p382a.C6393a;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.uc.crashsdk.c */
/* loaded from: classes.dex */
public final class C6403c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private boolean f23743a = false;

    /* renamed from: b */
    private boolean f23744b = false;

    /* renamed from: a */
    private void m27765a(int i) {
        WeakHashMap weakHashMap;
        WeakHashMap weakHashMap2;
        if (C6405e.m27904u()) {
            C6393a.m27563a("crashsdk", "[LifeCycle] ignore state change while crashing");
            return;
        }
        boolean z = true;
        boolean z2 = 1 == i;
        if (!z2) {
            weakHashMap2 = C6402b.f23708ab;
            for (Map.Entry entry : weakHashMap2.entrySet()) {
                Object value = entry.getValue();
                if (value != null && ((Integer) value).intValue() == 1) {
                    break;
                }
            }
        }
        z = z2;
        if (this.f23743a != z) {
            C6402b.m27735b(z);
            this.f23743a = z;
        }
        weakHashMap = C6402b.f23708ab;
        boolean isEmpty = weakHashMap.isEmpty();
        if (this.f23744b == isEmpty) {
            return;
        }
        if (isEmpty) {
            C6402b.m27761w();
        }
        this.f23744b = isEmpty;
    }

    /* renamed from: a */
    private void m27766a(Activity activity, int i) {
        WeakHashMap weakHashMap;
        WeakHashMap weakHashMap2;
        String unused = C6402b.f23710ad = 1 == i ? activity.getComponentName().flattenToShortString() : "";
        C6402b.m27695D();
        if (C6411g.m27961J()) {
            boolean unused2 = C6402b.f23709ac = true;
            weakHashMap = C6402b.f23708ab;
            synchronized (weakHashMap) {
                weakHashMap2 = C6402b.f23708ab;
                weakHashMap2.put(activity, Integer.valueOf(i));
                m27765a(i);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        m27766a(activity, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        WeakHashMap weakHashMap;
        WeakHashMap weakHashMap2;
        if (C6411g.m27961J()) {
            boolean unused = C6402b.f23709ac = true;
            weakHashMap = C6402b.f23708ab;
            synchronized (weakHashMap) {
                weakHashMap2 = C6402b.f23708ab;
                weakHashMap2.remove(activity);
                m27765a(2);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        m27766a(activity, 2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        m27766a(activity, 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        m27766a(activity, 1);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        m27766a(activity, 2);
    }
}
