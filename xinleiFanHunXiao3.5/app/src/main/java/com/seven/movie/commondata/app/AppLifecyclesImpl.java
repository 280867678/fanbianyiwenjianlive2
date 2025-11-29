package com.seven.movie.commondata.app;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import com.jess.arms.base.delegate.AppLifecycles;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.squareup.leakcanary.LeakCanary;

/* loaded from: classes10.dex */
public class AppLifecyclesImpl implements AppLifecycles {
    @Override // com.jess.arms.base.delegate.AppLifecycles
    public void attachBaseContext(@NonNull Context context) {
    }

    @Override // com.jess.arms.base.delegate.AppLifecycles
    public void onTerminate(@NonNull Application application) {
    }

    @Override // com.jess.arms.base.delegate.AppLifecycles
    public void onCreate(@NonNull Application application) {
        SessionManager.init(new SessionManager.Builder().withContext(application).build());
        if (LeakCanary.isInAnalyzerProcess(application)) {
        }
    }
}
