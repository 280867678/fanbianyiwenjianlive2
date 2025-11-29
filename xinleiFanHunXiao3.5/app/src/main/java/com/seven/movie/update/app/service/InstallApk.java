package com.seven.movie.update.app.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.vector.update_app.utils.AppUpdateUtils;
import java.io.File;
import timber.log.Timber;

/* loaded from: classes5.dex */
public class InstallApk {
    private InstallBroadcastReceiver installBroadcastReceiver;
    private String installPackageName;
    private String installPath;

    public InstallApk() {
    }

    public InstallApk(String str, String str2) {
        this.installPath = str;
        this.installPackageName = str2;
    }

    public void install() {
        this.installBroadcastReceiver = new InstallBroadcastReceiver(this.installPackageName);
        registerInstallBroadcastReceiver();
        AppUpdateUtils.installApp(AppManager.getAppManager().getTopActivity(), new File(this.installPath));
    }

    public void registerInstallBroadcastReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addDataScheme("package");
        AppManager.getAppManager().getTopActivity().registerReceiver(this.installBroadcastReceiver, intentFilter);
    }

    public void unregisterInstallBroadcastReceiver() {
        AppManager.getAppManager().getTopActivity().unregisterReceiver(this.installBroadcastReceiver);
    }

    public String getInstallPath() {
        return this.installPath;
    }

    public void setInstallPath(String str) {
        this.installPath = str;
    }

    public String getInstallPackageName() {
        return this.installPackageName;
    }

    public void setInstallPackageName(String str) {
        this.installPackageName = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class InstallBroadcastReceiver extends BroadcastReceiver {
        private String installPackageName;

        public InstallBroadcastReceiver(String str) {
            this.installPackageName = str;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Timber.Tree tag = Timber.tag("InstallBR");
            tag.mo18i("intent:" + intent.toString(), new Object[0]);
            if (StringUtils.equalsIgnoreCase(action, "android.intent.action.PACKAGE_ADDED")) {
                String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
                Timber.Tree tag2 = Timber.tag("InstallBR");
                tag2.mo18i("currentPackageName:" + schemeSpecificPart, new Object[0]);
                AppManager.getAppManager().appExit();
                InstallApk.this.unregisterInstallBroadcastReceiver();
            }
        }
    }
}
