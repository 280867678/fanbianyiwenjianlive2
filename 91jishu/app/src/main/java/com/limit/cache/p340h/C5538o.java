package com.limit.cache.p340h;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.limit.cache.bean.SubmitUserTimeEvent;
import java.util.Date;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1471p;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.h.o */
/* loaded from: classes.dex */
public final class C5538o implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private int f23201a;

    /* renamed from: b */
    private boolean f23202b;

    /* renamed from: c */
    private long f23203c;

    /* renamed from: d */
    private long f23204d;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        C7261l.m1863e(activity, "activity");
        long time = new Date().getTime();
        this.f23203c = time;
        C1471p.m20642a(C7261l.m1857k("应用切换onActivityCreated", Long.valueOf(time)));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        C7261l.m1863e(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        C7261l.m1863e(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        C7261l.m1863e(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        C7261l.m1863e(activity, "activity");
        C7261l.m1863e(bundle, "bundle");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        C7261l.m1863e(activity, "activity");
        C1471p.m20642a(C7261l.m1857k("应用切换栈顶的activity======", activity));
        int i = this.f23201a + 1;
        this.f23201a = i;
        if (i != 1 || !this.f23202b) {
            return;
        }
        this.f23202b = false;
        long time = new Date().getTime();
        this.f23203c = time;
        C1471p.m20642a(C7261l.m1857k("应用切换到前台", Long.valueOf(time)));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        C7261l.m1863e(activity, "activity");
        int i = this.f23201a - 1;
        this.f23201a = i;
        if (i == 0) {
            this.f23202b = true;
            long time = new Date().getTime();
            this.f23204d = time;
            C1471p.m20642a(C7261l.m1857k("应用切换到后台", Long.valueOf(time)));
            C7786c.m177c().m168l(new SubmitUserTimeEvent(this.f23203c, this.f23204d));
        }
    }
}
