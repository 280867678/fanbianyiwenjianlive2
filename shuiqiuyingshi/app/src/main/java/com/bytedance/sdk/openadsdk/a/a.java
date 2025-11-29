package com.bytedance.sdk.openadsdk.a;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* compiled from: ActivityLifeCycleListener.java */
/* loaded from: classes7.dex */
class a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    private static volatile boolean f1056a;

    /* renamed from: b  reason: collision with root package name */
    private int f1057b = 0;
    private AbstractC0024a c;

    /* compiled from: ActivityLifeCycleListener.java */
    /* renamed from: com.bytedance.sdk.openadsdk.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes7.dex */
    public interface AbstractC0024a {
        void a();

        void b();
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

    public Boolean a() {
        return Boolean.valueOf(f1056a);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.f1057b++;
        f1056a = false;
        AbstractC0024a abstractC0024a = this.c;
        if (abstractC0024a != null) {
            abstractC0024a.b();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i = this.f1057b - 1;
        this.f1057b = i;
        if (i == 0) {
            f1056a = true;
            AbstractC0024a abstractC0024a = this.c;
            if (abstractC0024a == null) {
                return;
            }
            abstractC0024a.a();
        }
    }

    public void a(AbstractC0024a abstractC0024a) {
        this.c = abstractC0024a;
    }
}
