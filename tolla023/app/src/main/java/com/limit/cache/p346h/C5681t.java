package com.limit.cache.p346h;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.limit.cache.bean.SubmitUserTimeEvent;
import java.util.Date;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1487q;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.h.t */
/* loaded from: classes.dex */
public final class C5681t implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private int f23546a;

    /* renamed from: b */
    private boolean f23547b;

    /* renamed from: c */
    private long f23548c;

    /* renamed from: d */
    private long f23549d;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        C7603l.m1980e(activity, "activity");
        long time = new Date().getTime();
        this.f23548c = time;
        C1487q.m21656a(C7603l.m1974k("应用切换onActivityCreated", Long.valueOf(time)));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        C7603l.m1980e(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        C7603l.m1980e(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        C7603l.m1980e(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        C7603l.m1980e(activity, "activity");
        C7603l.m1980e(bundle, "bundle");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        C7603l.m1980e(activity, "activity");
        C1487q.m21656a(C7603l.m1974k("应用切换栈顶的activity======", activity));
        int i = this.f23546a + 1;
        this.f23546a = i;
        if (i != 1 || !this.f23547b) {
            return;
        }
        this.f23547b = false;
        long time = new Date().getTime();
        this.f23548c = time;
        C1487q.m21656a(C7603l.m1974k("应用切换到前台", Long.valueOf(time)));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        C7603l.m1980e(activity, "activity");
        int i = this.f23546a - 1;
        this.f23546a = i;
        if (i == 0) {
            this.f23547b = true;
            long time = new Date().getTime();
            this.f23549d = time;
            C1487q.m21656a(C7603l.m1974k("应用切换到后台", Long.valueOf(time)));
            C8162c.m177c().m168l(new SubmitUserTimeEvent(this.f23548c, this.f23549d));
        }
    }
}
