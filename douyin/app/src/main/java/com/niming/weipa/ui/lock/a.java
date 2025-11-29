package com.niming.weipa.ui.lock;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.niming.framework.b.d;
import com.niming.framework.basedb.h;
import com.niming.weipa.model.RefreshEvent;
import java.math.BigDecimal;
import java.util.Date;

/* compiled from: GesturePasswordActivityLifecycle.java */
/* loaded from: classes2.dex */
public class a implements Application.ActivityLifecycleCallbacks {
    private static long p0 = -2;
    private static int q0;
    private String o0 = "GesturePasswordActivityLifecycle";

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (q0 == 0) {
            p0 = -2L;
        }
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
        q0++;
        if (q0 != 1) {
            return;
        }
        if (p0 == -2) {
            Log.d(this.o0, "===表明app第一次打开按需打开pass" + q0 + p0);
            if (!TextUtils.isEmpty(h.a().c(com.niming.weipa.b.a.k))) {
                h.a().a(com.niming.weipa.b.a.m, "2");
                return;
            }
            return;
        }
        double doubleValue = new BigDecimal(new Date().getTime()).subtract(new BigDecimal(p0)).doubleValue();
        if (doubleValue > 5000.0d) {
            Log.d(this.o0, "===表明app从后台切换到前台需打开pass" + q0 + " " + doubleValue);
            if (!TextUtils.isEmpty(h.a().c(com.niming.weipa.b.a.k))) {
                d.b(new RefreshEvent(4));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        q0--;
        if (q0 == 0) {
            p0 = new Date().getTime();
            Log.d(this.o0, ">>>>>>>>>>>>>>>>>>>切到后台  lifecycle" + p0);
        }
    }
}
