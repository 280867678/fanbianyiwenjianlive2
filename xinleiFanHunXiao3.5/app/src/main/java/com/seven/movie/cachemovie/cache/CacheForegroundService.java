package com.seven.movie.cachemovie.cache;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferService;
import com.common.use.util.AppUtils;
import com.jess.arms.base.BaseService;
import com.seven.movie.cachemovie.C3850R;
import com.slzhibo.library.p115ui.view.widget.pop.basepopup.BasePopupFlag;

/* loaded from: classes9.dex */
public class CacheForegroundService extends BaseService {
    public static final int notifyID = 17746;
    private Notification notification;

    @Override // com.jess.arms.base.BaseService, android.app.Service
    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override // com.jess.arms.base.BaseService
    public void init() {
        if (Build.VERSION.SDK_INT >= 26) {
            createNotificationChannel();
        }
    }

    private void createNotificationChannel() {
        NotificationManager notificationManager = (NotificationManager) getSystemService(TransferService.INTENT_KEY_NOTIFICATION);
        String appName = AppUtils.getAppName();
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("hlw_channel_01", appName, 4);
            notificationChannel.setDescription("通知栏");
            notificationManager.createNotificationChannel(notificationChannel);
            Intent intent = new Intent(this, NotificationBroadcastReceiver.class);
            intent.setAction("notification_clicked");
            intent.putExtra(NotificationBroadcastReceiver.TYPE, notifyID);
            PendingIntent broadcast = PendingIntent.getBroadcast(this, 0, intent, BasePopupFlag.TOUCHABLE);
            Intent intent2 = new Intent(this, NotificationBroadcastReceiver.class);
            intent.setAction("notification_cancelled");
            intent.putExtra(NotificationBroadcastReceiver.TYPE, notifyID);
            PendingIntent broadcast2 = PendingIntent.getBroadcast(this, 0, intent2, BasePopupFlag.TOUCHABLE);
            Notification.Builder contentTitle = new Notification.Builder(this).setContentTitle("正在缓存");
            this.notification = contentTitle.setContentText("点击打开" + ((Object) appName)).setSmallIcon(C3850R.mipmap.app_icon).setChannelId("hlw_channel_01").setContentIntent(broadcast).setDeleteIntent(broadcast2).setAutoCancel(true).setShowWhen(true).build();
            startForeground(notifyID, this.notification);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        Notification notification;
        if (Build.VERSION.SDK_INT >= 26 && (notification = this.notification) != null) {
            startForeground(notifyID, notification);
        }
        return super.onStartCommand(intent, i, i2);
    }

    @Override // com.jess.arms.base.BaseService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
    }
}
