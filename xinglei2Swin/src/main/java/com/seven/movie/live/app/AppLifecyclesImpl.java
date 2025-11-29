package com.seven.movie.live.app;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import com.blankj.utilcode.util.LogUtils;
import com.jess.arms.base.delegate.AppLifecycles;
import com.squareup.leakcanary.LeakCanary;

public class AppLifecyclesImpl implements AppLifecycles {
    public void attachBaseContext(@NonNull Context context) {
    }

    public void onTerminate(@NonNull Application application) {
    }

    public void onCreate(@NonNull Application application) {
        if (LeakCanary.isInAnalyzerProcess(application) == null) {
            LogUtils.getConfig().setConsoleSwitch(false);
        }
    }
}
