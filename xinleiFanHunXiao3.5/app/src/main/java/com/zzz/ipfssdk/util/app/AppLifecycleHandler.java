package com.zzz.ipfssdk.util.app;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.zzz.ipfssdk.LogUtil;

/* loaded from: classes11.dex */
public class AppLifecycleHandler implements Application.ActivityLifecycleCallbacks {
    private int count = 0;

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
        if (this.count == 0) {
            LogUtil.m133d(LogUtil.TAG_IPFS_SDK, ">>>>>>>>>>>>>>>>>>>App切到前台");
        }
        this.count++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        this.count--;
        if (this.count == 0) {
            LogUtil.m133d(LogUtil.TAG_IPFS_SDK, ">>>>>>>>>>>>>>>>>>>App切到后台");
        }
    }
}
