package com.zzz.ipfssdk.util.app;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.zzz.ipfssdk.LogUtil;

public class AppLifecycleHandler implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public int f2982a = 0;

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
        if (this.f2982a == 0) {
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, ">>>>>>>>>>>>>>>>>>>App切到前台");
        }
        this.f2982a++;
    }

    public void onActivityStopped(Activity activity) {
        this.f2982a--;
        if (this.f2982a == 0) {
            LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, ">>>>>>>>>>>>>>>>>>>App切到后台");
        }
    }
}
