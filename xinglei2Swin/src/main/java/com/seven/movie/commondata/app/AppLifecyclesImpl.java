package com.seven.movie.commondata.app;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import com.jess.arms.base.delegate.AppLifecycles;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.cache.session.SessionManager.Builder;
import com.squareup.leakcanary.LeakCanary;

public class AppLifecyclesImpl implements AppLifecycles {
    public void attachBaseContext(@NonNull Context context) {
    }

    public void onTerminate(@NonNull Application application) {
    }

    public void onCreate(@NonNull Application application) {
        SessionManager.init(new Builder().withContext(application).build());
        if (LeakCanary.isInAnalyzerProcess(application) == null) {
        }
    }
}
