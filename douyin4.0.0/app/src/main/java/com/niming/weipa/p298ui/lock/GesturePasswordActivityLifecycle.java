package com.niming.weipa.p298ui.lock;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.p291a.EventUtils;
import com.niming.weipa.model.RefreshEvent;
import com.niming.weipa.p292a.AbstractC5211a;
import java.math.BigDecimal;
import java.util.Date;

/* renamed from: com.niming.weipa.ui.lock.a */
/* loaded from: classes2.dex */
public class GesturePasswordActivityLifecycle implements Application.ActivityLifecycleCallbacks {

    /* renamed from: b */
    private static long f31050b = -2;

    /* renamed from: c */
    private static int f31051c;

    /* renamed from: a */
    private String f31052a = "GesturePasswordActivityLifecycle";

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
        f31051c++;
        if (f31051c != 1) {
            return;
        }
        if (f31050b == -2) {
            Log.d(this.f31052a, "===表明app第一次打开按需打开pass" + f31051c + f31050b);
            if (!TextUtils.isEmpty(ConfigUtil.m12047a().m12039d(AbstractC5211a.f29093k))) {
                ConfigUtil.m12047a().m12043a(AbstractC5211a.f29095m, "2");
                return;
            }
            return;
        }
        double doubleValue = new BigDecimal(new Date().getTime()).subtract(new BigDecimal(f31050b)).doubleValue();
        if (doubleValue > 5000.0d) {
            Log.d(this.f31052a, "===表明app从后台切换到前台需打开pass" + f31051c + " " + doubleValue);
            if (!TextUtils.isEmpty(ConfigUtil.m12047a().m12039d(AbstractC5211a.f29093k))) {
                EventUtils.m12180c(new RefreshEvent(4));
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        f31051c--;
        if (f31051c == 0) {
            f31050b = new Date().getTime();
            Log.d(this.f31052a, ">>>>>>>>>>>>>>>>>>>切到后台  lifecycle" + f31050b);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (f31051c == 0) {
            f31050b = -2L;
        }
    }
}
