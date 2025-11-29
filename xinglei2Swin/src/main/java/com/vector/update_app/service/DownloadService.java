package com.vector.update_app.service;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Build.VERSION;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat.Builder;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferService;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;
import com.vector.update_app.HttpManager.FileCallback;
import com.vector.update_app.R;
import com.vector.update_app.UpdateAppBean;
import com.vector.update_app.utils.AppUpdateUtils;
import java.io.File;

public class DownloadService extends Service {
    private static final String CHANNEL_ID = "app_update_id";
    private static final CharSequence CHANNEL_NAME = "app_update_channel";
    private static final int NOTIFY_ID = 0;
    private static final String TAG = DownloadService.class.getSimpleName();
    public static boolean isRunning = false;
    private DownloadBinder binder = new DownloadBinder();
    private Builder mBuilder;
    private boolean mDismissNotificationProgress = false;
    private NotificationManager mNotificationManager;

    public interface DownloadCallback {
        void onError(String str);

        boolean onFinish(File file);

        boolean onInstallAppAndAppOnForeground(File file);

        void onProgress(float f, long j);

        void onStart();

        void setMax(long j);
    }

    public class DownloadBinder extends Binder {
        public void start(UpdateAppBean updateAppBean, DownloadCallback downloadCallback) {
            DownloadService.this.startDownload(updateAppBean, downloadCallback);
        }

        public void stop(String str) {
            DownloadService.this.stop(str);
        }
    }

    class FileDownloadCallBack implements FileCallback {
        private final DownloadCallback mCallBack;
        int oldRate = null;

        public FileDownloadCallBack(@Nullable DownloadCallback downloadCallback) {
            this.mCallBack = downloadCallback;
        }

        public void onBefore() {
            DownloadService.this.setUpNotification();
            DownloadCallback downloadCallback = this.mCallBack;
            if (downloadCallback != null) {
                downloadCallback.onStart();
            }
        }

        public void onProgress(float f, long j) {
            int round = Math.round(100.0f * f);
            if (this.oldRate != round) {
                DownloadCallback downloadCallback = this.mCallBack;
                if (downloadCallback != null) {
                    downloadCallback.setMax(j);
                    this.mCallBack.onProgress(f, j);
                }
                if (DownloadService.this.mBuilder != null) {
                    f = DownloadService.this.mBuilder;
                    j = new StringBuilder();
                    j.append("正在下载：");
                    j.append(AppUpdateUtils.getAppName(DownloadService.this));
                    f = f.setContentTitle(j.toString());
                    j = new StringBuilder();
                    j.append(round);
                    j.append("%");
                    f.setContentText(j.toString()).setProgress(100, round, false).setWhen(System.currentTimeMillis());
                    f = DownloadService.this.mBuilder.build();
                    f.flags = 24;
                    DownloadService.this.mNotificationManager.notify(0, f);
                }
                this.oldRate = round;
            }
        }

        public void onError(String str) {
            DownloadCallback downloadCallback = this.mCallBack;
            if (downloadCallback != null) {
                downloadCallback.onError(str);
            }
            try {
                DownloadService.this.mNotificationManager.cancel(0);
                DownloadService.this.close();
            } catch (String str2) {
                str2.printStackTrace();
            }
        }

        public void onResponse(File file) {
            DownloadCallback downloadCallback = this.mCallBack;
            if (downloadCallback == null || downloadCallback.onFinish(file)) {
                try {
                    if (!AppUpdateUtils.isAppOnForeground(DownloadService.this)) {
                        if (DownloadService.this.mBuilder != null) {
                            DownloadService.this.mBuilder.setContentIntent(PendingIntent.getActivity(DownloadService.this, 0, AppUpdateUtils.getInstallAppIntent(DownloadService.this, file), BasePopupFlag.TOUCHABLE)).setContentTitle(AppUpdateUtils.getAppName(DownloadService.this)).setContentText("下载完成，请点击安装").setProgress(0, 0, false).setDefaults(-1);
                            file = DownloadService.this.mBuilder.build();
                            file.flags = 16;
                            DownloadService.this.mNotificationManager.notify(0, file);
                            DownloadService.this.close();
                            DownloadService.this.close();
                            return;
                        }
                    }
                    DownloadService.this.mNotificationManager.cancel(0);
                    if (this.mCallBack == null) {
                        AppUpdateUtils.installApp(DownloadService.this, file);
                    } else if (!this.mCallBack.onInstallAppAndAppOnForeground(file)) {
                        AppUpdateUtils.installApp(DownloadService.this, file);
                    }
                    DownloadService.this.close();
                } catch (File file2) {
                    file2.printStackTrace();
                } catch (Throwable th) {
                    DownloadService.this.close();
                }
                DownloadService.this.close();
                return;
            }
            DownloadService.this.close();
        }
    }

    public static void bindService(Context context, ServiceConnection serviceConnection) {
        Intent intent = new Intent(context, DownloadService.class);
        context.startService(intent);
        context.bindService(intent, serviceConnection, 1);
        isRunning = true;
    }

    public boolean onUnbind(Intent intent) {
        isRunning = false;
        return super.onUnbind(intent);
    }

    public void onCreate() {
        super.onCreate();
        this.mNotificationManager = (NotificationManager) getSystemService(TransferService.INTENT_KEY_NOTIFICATION);
    }

    public IBinder onBind(Intent intent) {
        return this.binder;
    }

    public void onDestroy() {
        this.mNotificationManager = null;
        super.onDestroy();
    }

    private void setUpNotification() {
        if (!this.mDismissNotificationProgress) {
            int i = VERSION.SDK_INT;
            String str = CHANNEL_ID;
            if (i >= 26) {
                NotificationChannel notificationChannel = new NotificationChannel(str, CHANNEL_NAME, 4);
                notificationChannel.enableVibration(false);
                notificationChannel.enableLights(false);
                this.mNotificationManager.createNotificationChannel(notificationChannel);
            }
            this.mBuilder = new Builder(this, str);
            this.mBuilder.setContentTitle("开始下载").setContentText("正在连接服务器").setSmallIcon(R.mipmap.lib_update_app_update_icon).setLargeIcon(AppUpdateUtils.drawableToBitmap(AppUpdateUtils.getAppIcon(this))).setOngoing(true).setAutoCancel(true).setWhen(System.currentTimeMillis());
            this.mNotificationManager.notify(0, this.mBuilder.build());
        }
    }

    private void startDownload(UpdateAppBean updateAppBean, DownloadCallback downloadCallback) {
        this.mDismissNotificationProgress = updateAppBean.isDismissNotificationProgress();
        Object apkFileUrl = updateAppBean.getApkFileUrl();
        if (TextUtils.isEmpty(apkFileUrl)) {
            stop("新版本下载路径错误");
            return;
        }
        String fileName = updateAppBean.getFileName();
        if (TextUtils.isEmpty(fileName)) {
            fileName = AppUpdateUtils.getApkName(updateAppBean);
        }
        File file = new File(updateAppBean.getTargetPath());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(file);
        stringBuilder.append(File.separator);
        stringBuilder.append(updateAppBean.getNewVersion());
        String stringBuilder2 = stringBuilder.toString();
        File file2 = new File(stringBuilder2);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        updateAppBean.getHttpManager().download(apkFileUrl, stringBuilder2, fileName, new FileDownloadCallBack(downloadCallback));
    }

    private void stop(String str) {
        Builder builder = this.mBuilder;
        if (builder != null) {
            builder.setContentTitle(AppUpdateUtils.getAppName(this)).setContentText(str);
            str = this.mBuilder.build();
            str.flags = 16;
            this.mNotificationManager.notify(0, str);
        }
        close();
    }

    private void close() {
        stopSelf();
        isRunning = false;
    }
}
