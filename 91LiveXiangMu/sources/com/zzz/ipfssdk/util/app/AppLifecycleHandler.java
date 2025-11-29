package com.zzz.ipfssdk.util.app;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.zzz.ipfssdk.LogUtil;

/* loaded from: classes.dex */
public class AppLifecycleHandler implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public int f1032a = 0;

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
        if (this.f1032a == 0) {
            LogUtil.d(LogUtil.TAG_IPFS_SDK, ">>>>>>>>>>>>>>>>>>>App切到前台");
        }
        this.f1032a++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        this.f1032a--;
        if (this.f1032a == 0) {
            LogUtil.d(LogUtil.TAG_IPFS_SDK, ">>>>>>>>>>>>>>>>>>>App切到后台");
        }
    }
}
