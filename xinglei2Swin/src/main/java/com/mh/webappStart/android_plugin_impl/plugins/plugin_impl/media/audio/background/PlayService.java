package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.IBinder;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat.Builder;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferService;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.Wx;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer$PlayStateListener;
import com.mh.webappStart.util.ActivityManager;
import java.io.File;

public class PlayService extends Service {
    private static final String TAG = "PlayService";
    private final String ACTION_CANCEL = "action_cancel";
    private final String ACTION_CENTER = "action_center";
    private final String ACTION_LAST = "action_last";
    private final String ACTION_NEXT = "action_next";
    private final int PID = Process.myPid();
    private BackgroundAudioManagerZZBMediaPlayer backgroundAudioManager;
    private boolean isServiceDestroyed = true;
    private Mp3Receiver mp3Receiver;
    private Notification notification;
    private NotificationManager notificationManager;
    private CZMediaPlayer$PlayStateListener playStateListener = new PlayService$1(this);
    private RemoteViews remoteView;

    public class Mp3Receiver extends BroadcastReceiver {
        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onReceive(android.content.Context r4, android.content.Intent r5) {
            /*
            r3 = this;
            r4 = r5.getAction();
            r5 = r4.hashCode();
            r0 = 3;
            r1 = 2;
            r2 = 1;
            switch(r5) {
                case 1064330403: goto L_0x002d;
                case 1068040830: goto L_0x0023;
                case 1583496959: goto L_0x0019;
                case 1583560540: goto L_0x000f;
                default: goto L_0x000e;
            };
        L_0x000e:
            goto L_0x0037;
        L_0x000f:
            r5 = "action_next";
            r4 = r4.equals(r5);
            if (r4 == 0) goto L_0x0037;
        L_0x0017:
            r4 = 2;
            goto L_0x0038;
        L_0x0019:
            r5 = "action_last";
            r4 = r4.equals(r5);
            if (r4 == 0) goto L_0x0037;
        L_0x0021:
            r4 = 1;
            goto L_0x0038;
        L_0x0023:
            r5 = "action_center";
            r4 = r4.equals(r5);
            if (r4 == 0) goto L_0x0037;
        L_0x002b:
            r4 = 0;
            goto L_0x0038;
        L_0x002d:
            r5 = "action_cancel";
            r4 = r4.equals(r5);
            if (r4 == 0) goto L_0x0037;
        L_0x0035:
            r4 = 3;
            goto L_0x0038;
        L_0x0037:
            r4 = -1;
        L_0x0038:
            if (r4 == 0) goto L_0x005c;
        L_0x003a:
            r5 = "PlayService";
            if (r4 == r2) goto L_0x0056;
        L_0x003e:
            if (r4 == r1) goto L_0x0050;
        L_0x0040:
            if (r4 == r0) goto L_0x0043;
        L_0x0042:
            goto L_0x007b;
        L_0x0043:
            r4 = "取消";
            com.gen.mh.webapps.utils.Logger.i(r5, r4);
            r4 = com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayerServiceMananger.getInstance();
            r4.destroy();
            goto L_0x007b;
        L_0x0050:
            r4 = "下一首";
            com.gen.mh.webapps.utils.Logger.i(r5, r4);
            goto L_0x007b;
        L_0x0056:
            r4 = "上一首";
            com.gen.mh.webapps.utils.Logger.i(r5, r4);
            goto L_0x007b;
        L_0x005c:
            r4 = com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayService.this;
            r4 = r4.backgroundAudioManager;
            r4 = r4.isPlaying();
            if (r4 == 0) goto L_0x0072;
        L_0x0068:
            r4 = com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayService.this;
            r4 = r4.backgroundAudioManager;
            r4.pause();
            goto L_0x007b;
        L_0x0072:
            r4 = com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayService.this;
            r4 = r4.backgroundAudioManager;
            r4.start();
        L_0x007b:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayService.Mp3Receiver.onReceive(android.content.Context, android.content.Intent):void");
        }
    }

    public void onCreate() {
        super.onCreate();
        this.isServiceDestroyed = false;
        Log.e(TAG, "onCreate: ");
        this.notificationManager = (NotificationManager) getSystemService(TransferService.INTENT_KEY_NOTIFICATION);
        initMediaPlayer();
        registMap3Receiver();
    }

    public int onStartCommand(Intent intent, int i, int i2) {
        this.notification = initNotificationBar();
        Log.e(TAG, "onStartCommand: ");
        return super.onStartCommand(intent, 1, i2);
    }

    public void onDestroy() {
        Logger.i(TAG, "onDestroy");
        this.isServiceDestroyed = true;
        BroadcastReceiver broadcastReceiver = this.mp3Receiver;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
            this.mp3Receiver = null;
        }
        ((NotificationManager) getSystemService(TransferService.INTENT_KEY_NOTIFICATION)).cancel(this.PID);
        this.backgroundAudioManager.stop();
        if (ActivityManager.getInstance().getActivity(PlayingDetailActivity.class) != null) {
            ActivityManager.getInstance().finishActivity(PlayingDetailActivity.class);
        }
        super.onDestroy();
    }

    private void registMap3Receiver() {
        this.mp3Receiver = new Mp3Receiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action_center");
        intentFilter.addAction("action_last");
        intentFilter.addAction("action_next");
        intentFilter.addAction("action_cancel");
        registerReceiver(this.mp3Receiver, intentFilter);
    }

    private void initMediaPlayer() {
        this.backgroundAudioManager = Wx.getBackgroundAudioManager();
        this.backgroundAudioManager.addPlayStateListener(this.playStateListener);
    }

    public Notification initNotificationBar() {
        String str = "001";
        if (VERSION.SDK_INT >= 26) {
            this.notificationManager.createNotificationChannel(new NotificationChannel(str, "channel_name", 4));
        }
        Intent intent = new Intent(getApplicationContext(), PlayingDetailActivity.class);
        intent.addFlags(268435456);
        PendingIntent activity = PendingIntent.getActivity(getApplicationContext(), 0, intent, 0);
        this.remoteView = new RemoteViews(getPackageName(), R.layout.web_sdk_notification_control2);
        Notification build = new Builder(getApplicationContext(), str).setWhen(System.currentTimeMillis()).setSmallIcon(R.mipmap.app_logo).setLargeIcon(BitmapFactory.decodeResource(getResources(), R.mipmap.app_logo)).setContentIntent(activity).build();
        build.flags |= 16;
        initRemoteView(build);
        return build;
    }

    private void initRemoteView(Notification notification) {
        StringBuilder stringBuilder;
        this.remoteView.setOnClickPendingIntent(R.id.btn_center, PendingIntent.getBroadcast(this, 0, new Intent("action_center"), 0));
        this.remoteView.setOnClickPendingIntent(R.id.btn_next, PendingIntent.getBroadcast(this, 0, new Intent("action_next"), 0));
        this.remoteView.setOnClickPendingIntent(R.id.btn_last, PendingIntent.getBroadcast(this, 0, new Intent("action_last"), 0));
        this.remoteView.setOnClickPendingIntent(R.id.btn_cancel, PendingIntent.getBroadcast(this, 0, new Intent("action_cancel"), 0));
        String str = TAG;
        Log.e(str, "initNotificationBarXXX: ");
        if (TextUtils.isEmpty(this.backgroundAudioManager.getCoverImgUrl())) {
            Log.e(str, "initNotificationBar000: ");
        } else if (this.backgroundAudioManager.getCoverImgUrl().startsWith("app")) {
            File file = new File(this.backgroundAudioManager.getWebViewFragment().realPath(this.backgroundAudioManager.getCoverImgUrl()));
            stringBuilder = new StringBuilder();
            stringBuilder.append("initNotificationBar111: ");
            stringBuilder.append(file.getAbsolutePath());
            Log.e(str, stringBuilder.toString());
            this.remoteView.setImageViewUri(R.id.img, Uri.parse(file.toString()));
        } else {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("initNotificationBar222: ");
            stringBuilder2.append(this.backgroundAudioManager.getCoverImgUrl());
            Log.e(str, stringBuilder2.toString());
            SelectionSpec.getInstance().imageEngine.download(WebApplication.getInstance().getApplication(), this.backgroundAudioManager.getCoverImgUrl(), new PlayService$2(this, notification));
        }
        this.remoteView.setTextViewText(R.id.tv_title, this.backgroundAudioManager.getTitle());
        RemoteViews remoteViews = this.remoteView;
        int i = R.id.tv_desc;
        stringBuilder = new StringBuilder();
        stringBuilder.append(this.backgroundAudioManager.getSinger());
        stringBuilder.append(this.backgroundAudioManager.getEpname());
        remoteViews.setTextViewText(i, stringBuilder.toString());
        updateRemoteView(notification);
    }

    private void updateRemoteView(Notification notification) {
        if (!this.isServiceDestroyed) {
            notification.contentView = this.remoteView;
            this.notificationManager.notify(this.PID, notification);
        }
    }

    private String createNotificationChannel(Context context) {
        if (VERSION.SDK_INT < 26) {
            return null;
        }
        String str = "channelId";
        NotificationChannel notificationChannel = new NotificationChannel(str, "channelName", 3);
        notificationChannel.setDescription("channelDescription");
        notificationChannel.enableVibration(true);
        notificationChannel.setLockscreenVisibility(1);
        ((NotificationManager) context.getSystemService(TransferService.INTENT_KEY_NOTIFICATION)).createNotificationChannel(notificationChannel);
        return str;
    }

    @Nullable
    public IBinder onBind(Intent intent) {
        Log.e(TAG, "onBind: ");
        return new PlayService$MyBinder(this);
    }
}
