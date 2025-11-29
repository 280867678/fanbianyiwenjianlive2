package com.seven.movie.player.app;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import com.danikula.videocache.log.LogUtil;
import com.jess.arms.base.delegate.AppLifecycles;
import com.squareup.leakcanary.LeakCanary;

public class AppLifecyclesImpl implements AppLifecycles {
    public void attachBaseContext(@NonNull Context context) {
    }

    public void onTerminate(@NonNull Application application) {
    }

    public void onCreate(@NonNull Application application) {
        LogUtil.enable();
        if (LeakCanary.isInAnalyzerProcess(application) == null) {
        }
    }
}
