package com.zzz.ipfssdk.util.app;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.os.Bundle;
import com.zzz.ipfssdk.LogUtil;

public class AppLifecycleHandler implements ActivityLifecycleCallbacks {
    private int count = 0;

    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    public void onActivityDestroyed(Activity activity) {
    }

    public void onActivityPaused(Activity activity) {
    }

    public void onActivityResumed(Activity activity) {
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public void onActivityStarted(Activity activity) {
        if (this.count == null) {
            LogUtil.d(LogUtil.TAG_IPFS_SDK, ">>>>>>>>>>>>>>>>>>>App切到前台");
        }
        this.count++;
    }

    public void onActivityStopped(Activity activity) {
        this.count--;
        if (this.count == null) {
            LogUtil.d(LogUtil.TAG_IPFS_SDK, ">>>>>>>>>>>>>>>>>>>App切到后台");
        }
    }
}
