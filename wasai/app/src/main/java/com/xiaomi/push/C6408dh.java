package com.xiaomi.push;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: com.xiaomi.push.dh */
/* loaded from: classes2.dex */
public class C6408dh implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private Context f24263a;

    /* renamed from: a */
    private String f24264a;

    /* renamed from: b */
    private String f24265b;

    public C6408dh(Context context, String str) {
        this.f24264a = "";
        this.f24263a = context;
        this.f24264a = str;
    }

    /* renamed from: a */
    private void m2277a(String str) {
        C6552hn hnVar = new C6552hn();
        hnVar.m1585a(str);
        hnVar.m1589a(System.currentTimeMillis());
        hnVar.m1588a(EnumC6546hh.ActivityActiveTimeStamp);
        AbstractC6417dq.m2258a(this.f24263a, hnVar);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (!TextUtils.isEmpty(this.f24264a) && !TextUtils.isEmpty(localClassName)) {
            this.f24265b = "";
            if (TextUtils.isEmpty(this.f24265b) || TextUtils.equals(this.f24265b, localClassName)) {
                m2277a(this.f24263a.getPackageName() + "|" + localClassName + ":" + this.f24264a + "," + String.valueOf(System.currentTimeMillis() / 1000));
                this.f24264a = "";
                this.f24265b = "";
                return;
            }
            this.f24264a = "";
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (TextUtils.isEmpty(this.f24265b)) {
            this.f24265b = activity.getLocalClassName();
        }
        this.f24264a = String.valueOf(System.currentTimeMillis() / 1000);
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
}
