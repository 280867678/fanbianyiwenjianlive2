package com.vector.update_app;

import com.vector.update_app.service.DownloadService.DownloadCallback;
import com.vector.update_app.utils.AppUpdateUtils;
import java.io.File;

public class SilenceUpdateCallback extends UpdateCallback {
    protected final void hasNewApp(final UpdateAppBean updateAppBean, final UpdateAppManager updateAppManager) {
        updateAppManager.fillUpdateAppData().dismissNotificationProgress(true);
        if (AppUpdateUtils.appIsDownloaded(updateAppBean)) {
            showDialog(updateAppBean, updateAppManager, AppUpdateUtils.getAppFile(updateAppBean));
        } else if (!updateAppBean.isOnlyWifi() || AppUpdateUtils.isWifi(updateAppManager.getContext())) {
            updateAppManager.download(new DownloadCallback() {
                public void onError(String str) {
                }

                public boolean onInstallAppAndAppOnForeground(File file) {
                    return false;
                }

                public void onProgress(float f, long j) {
                }

                public void onStart() {
                }

                public void setMax(long j) {
                }

                public boolean onFinish(File file) {
                    SilenceUpdateCallback.this.showDialog(updateAppBean, updateAppManager, file);
                    return null;
                }
            });
        }
    }

    protected void showDialog(UpdateAppBean updateAppBean, UpdateAppManager updateAppManager, File file) {
        updateAppManager.showDialogFragment();
    }
}
