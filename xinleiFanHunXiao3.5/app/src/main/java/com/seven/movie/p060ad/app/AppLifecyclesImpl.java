package com.seven.movie.p060ad.app;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.common.use.util.ProcessUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.base.delegate.AppLifecycles;
import com.seven.movie.p060ad.link.SystemDownload;
import com.squareup.leakcanary.LeakCanary;

/* renamed from: com.seven.movie.ad.app.AppLifecyclesImpl */
/* loaded from: classes8.dex */
public class AppLifecyclesImpl implements AppLifecycles {
    @Override // com.jess.arms.base.delegate.AppLifecycles
    public void attachBaseContext(@NonNull Context context) {
    }

    @Override // com.jess.arms.base.delegate.AppLifecycles
    public void onTerminate(@NonNull Application application) {
    }

    @Override // com.jess.arms.base.delegate.AppLifecycles
    public void onCreate(@NonNull Application application) {
        if (!LeakCanary.isInAnalyzerProcess(application)) {
            SystemDownload.getSystemDownload().setDownReceiver(application);
            initPieWebView(application);
        }
    }

    private void initPieWebView(Application application) {
        if (Build.VERSION.SDK_INT >= 28) {
            String processName = getProcessName(application.getApplicationContext());
            String currentProcessName = ProcessUtils.getCurrentProcessName();
            if (!StringUtils.equals(processName, currentProcessName)) {
                WebView.setDataDirectorySuffix(currentProcessName);
            }
        }
    }

    public String getProcessName(Context context) {
        if (context == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == Process.myPid()) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }
}
