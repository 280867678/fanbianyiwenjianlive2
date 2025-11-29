package com.seven.movie.ad.app;

import android.app.ActivityManager;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.app.Application;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Process;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.common.use.util.ProcessUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.base.delegate.AppLifecycles;
import com.seven.movie.ad.link.SystemDownload;
import com.squareup.leakcanary.LeakCanary;

public class AppLifecyclesImpl implements AppLifecycles {
    public void attachBaseContext(@NonNull Context context) {
    }

    public void onTerminate(@NonNull Application application) {
    }

    public void onCreate(@NonNull Application application) {
        if (!LeakCanary.isInAnalyzerProcess(application)) {
            SystemDownload.getSystemDownload().setDownReceiver(application);
            initPieWebView(application);
        }
    }

    private void initPieWebView(Application application) {
        if (VERSION.SDK_INT >= 28) {
            application = getProcessName(application.getApplicationContext());
            Object currentProcessName = ProcessUtils.getCurrentProcessName();
            if (StringUtils.equals(application, currentProcessName) == null) {
                WebView.setDataDirectorySuffix(currentProcessName);
            }
        }
    }

    public String getProcessName(Context context) {
        if (context == null) {
            return null;
        }
        for (RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == Process.myPid()) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }
}
