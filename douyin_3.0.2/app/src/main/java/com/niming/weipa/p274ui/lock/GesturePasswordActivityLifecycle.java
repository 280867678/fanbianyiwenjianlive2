package com.niming.weipa.p274ui.lock;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.p267a.EventUtils;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.p268a.AbstractC4806a;
import java.math.BigDecimal;
import java.util.Date;

/* renamed from: com.niming.weipa.ui.lock.a */
/* loaded from: classes2.dex */
public class GesturePasswordActivityLifecycle implements Application.ActivityLifecycleCallbacks {

    /* renamed from: b */
    private static long f28039b = -2;

    /* renamed from: c */
    private static int f28040c;

    /* renamed from: a */
    private String f28041a = "GesturePasswordActivityLifecycle";

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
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
        f28040c++;
        if (f28040c != 1) {
            return;
        }
        if (f28039b == -2) {
            Log.d(this.f28041a, "===表明app第一次打开按需打开pass" + f28040c + f28039b);
            if (!TextUtils.isEmpty(ConfigUtil.m9667a().m9659d(AbstractC4806a.f26855k))) {
                ConfigUtil.m9667a().m9663a(AbstractC4806a.f26857m, "2");
                return;
            }
            return;
        }
        double doubleValue = new BigDecimal(new Date().getTime()).subtract(new BigDecimal(f28039b)).doubleValue();
        if (doubleValue > 5000.0d) {
            Log.d(this.f28041a, "===表明app从后台切换到前台需打开pass" + f28040c + " " + doubleValue);
            if (!TextUtils.isEmpty(ConfigUtil.m9667a().m9659d(AbstractC4806a.f26855k))) {
                EventUtils.m9790c(new RefreshEvent(4));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        f28040c--;
        if (f28040c == 0) {
            f28039b = new Date().getTime();
            Log.d(this.f28041a, ">>>>>>>>>>>>>>>>>>>切到后台  lifecycle" + f28039b);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (f28040c == 0) {
            f28039b = -2L;
        }
    }
}
