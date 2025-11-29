package com.io.liquidlink.p069d;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;

/* access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.d.c */
public class C2070c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    long f1452a = 0;

    /* renamed from: b */
    final /* synthetic */ C2068a f1453b;

    C2070c(C2068a aVar) {
        this.f1453b = aVar;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    public void onActivityDestroyed(Activity activity) {
    }

    public void onActivityPaused(Activity activity) {
    }

    public void onActivityResumed(Activity activity) {
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public void onActivityStarted(Activity activity) {
        if (this.f1453b.f1448f == 0) {
            this.f1452a = SystemClock.elapsedRealtime();
        }
        C2068a.m1797e(this.f1453b);
    }

    public void onActivityStopped(Activity activity) {
        C2068a.m1798f(this.f1453b);
        if (this.f1453b.f1448f == 0) {
            this.f1453b.mo33403a((SystemClock.elapsedRealtime() - this.f1452a) / 1000);
        }
    }
}
