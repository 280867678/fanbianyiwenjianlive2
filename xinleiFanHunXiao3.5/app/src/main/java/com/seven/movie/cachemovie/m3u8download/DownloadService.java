package com.seven.movie.cachemovie.m3u8download;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferService;
import com.jess.arms.base.BaseService;
import com.seven.movie.commondata.C4018R;
import com.slzhibo.library.p115ui.view.widget.pop.basepopup.BasePopupFlag;

/* loaded from: classes9.dex */
public class DownloadService extends BaseService {
    public static final int notifyID = 17426;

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
        String string = getString(C4018R.string.app_name);
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("mahua_channel_01", string, 4);
            notificationChannel.setDescription("通知栏");
            notificationManager.createNotificationChannel(notificationChannel);
            Intent intent = new Intent(this, DownNotificationBroadcastReceiver.class);
            intent.setAction("notification_clicked");
            intent.putExtra(DownNotificationBroadcastReceiver.TYPE, notifyID);
            PendingIntent broadcast = PendingIntent.getBroadcast(this, 0, intent, BasePopupFlag.TOUCHABLE);
            Intent intent2 = new Intent(this, DownNotificationBroadcastReceiver.class);
            intent.setAction("notification_cancelled");
            intent.putExtra(DownNotificationBroadcastReceiver.TYPE, notifyID);
            PendingIntent broadcast2 = PendingIntent.getBroadcast(this, 0, intent2, BasePopupFlag.TOUCHABLE);
            Notification.Builder contentTitle = new Notification.Builder(this).setContentTitle("正在缓存");
            startForeground(notifyID, contentTitle.setContentText("点击打开" + ((Object) string)).setChannelId("mahua_channel_01").setContentIntent(broadcast).setDeleteIntent(broadcast2).setAutoCancel(true).setShowWhen(true).build());
        }
    }

    @Override // com.jess.arms.base.BaseService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
    }
}
