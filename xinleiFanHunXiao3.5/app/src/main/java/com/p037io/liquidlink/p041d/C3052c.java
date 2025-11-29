package com.p037io.liquidlink.p041d;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.d.c */
/* loaded from: classes7.dex */
public class C3052c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    long f1282a = 0;

    /* renamed from: b */
    final /* synthetic */ C3050a f1283b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3052c(C3050a aVar) {
        this.f1283b = aVar;
    }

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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        int i;
        i = this.f1283b.f1278f;
        if (i == 0) {
            this.f1282a = SystemClock.elapsedRealtime();
        }
        C3050a.m1439e(this.f1283b);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i;
        C3050a.m1438f(this.f1283b);
        i = this.f1283b.f1278f;
        if (i == 0) {
            this.f1283b.m1447a((SystemClock.elapsedRealtime() - this.f1282a) / 1000);
        }
    }
}
