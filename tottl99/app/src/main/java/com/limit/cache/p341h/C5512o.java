package com.limit.cache.p341h;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.limit.cache.bean.SubmitUserTimeEvent;
import java.util.Date;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1453p;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.h.o */
/* loaded from: classes.dex */
public final class C5512o implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    private int f21049a;

    /* renamed from: b */
    private boolean f21050b;

    /* renamed from: c */
    private long f21051c;

    /* renamed from: d */
    private long f21052d;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        C7234l.m30617e(activity, "activity");
        long time = new Date().getTime();
        this.f21051c = time;
        C1453p.m7403a(C7234l.m30623k("应用切换onActivityCreated", Long.valueOf(time)));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        C7234l.m30617e(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        C7234l.m30617e(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        C7234l.m30617e(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        C7234l.m30617e(activity, "activity");
        C7234l.m30617e(bundle, "bundle");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        C7234l.m30617e(activity, "activity");
        C1453p.m7403a(C7234l.m30623k("应用切换栈顶的activity======", activity));
        int i = this.f21049a + 1;
        this.f21049a = i;
        if (i != 1 || !this.f21050b) {
            return;
        }
        this.f21050b = false;
        long time = new Date().getTime();
        this.f21051c = time;
        C1453p.m7403a(C7234l.m30623k("应用切换到前台", Long.valueOf(time)));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        C7234l.m30617e(activity, "activity");
        int i = this.f21049a - 1;
        this.f21049a = i;
        if (i == 0) {
            this.f21050b = true;
            long time = new Date().getTime();
            this.f21052d = time;
            C1453p.m7403a(C7234l.m30623k("应用切换到后台", Long.valueOf(time)));
            C7759c.m32683c().mo26425l(new SubmitUserTimeEvent(this.f21051c, this.f21052d));
        }
    }
}
