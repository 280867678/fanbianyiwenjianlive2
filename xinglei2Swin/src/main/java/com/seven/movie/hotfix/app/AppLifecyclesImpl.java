package com.seven.movie.hotfix.app;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import com.jess.arms.base.delegate.AppLifecycles;
import com.seven.movie.hotfix.fix.FixDexUtils;
import com.squareup.leakcanary.LeakCanary;

public class AppLifecyclesImpl implements AppLifecycles {
    public void onTerminate(@NonNull Application application) {
    }

    public void attachBaseContext(@NonNull Context context) {
        FixDexUtils.loadDex(context);
    }

    public void onCreate(@NonNull Application application) {
        if (LeakCanary.isInAnalyzerProcess(application) == null) {
        }
    }
}
