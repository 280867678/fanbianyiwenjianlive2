package com.seven.movie.player.app;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import com.danikula.videocache.log.LogUtil;
import com.jess.arms.base.delegate.AppLifecycles;
import com.squareup.leakcanary.LeakCanary;

/* loaded from: classes3.dex */
public class AppLifecyclesImpl implements AppLifecycles {
    @Override // com.jess.arms.base.delegate.AppLifecycles
    public void attachBaseContext(@NonNull Context context) {
    }

    @Override // com.jess.arms.base.delegate.AppLifecycles
    public void onTerminate(@NonNull Application application) {
    }

    @Override // com.jess.arms.base.delegate.AppLifecycles
    public void onCreate(@NonNull Application application) {
        LogUtil.enable();
        if (LeakCanary.isInAnalyzerProcess(application)) {
        }
    }
}
