package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.Process;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Log;
import android.widget.RemoteViews;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferService;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.WebApplication;
import com.gen.p172mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.C8188Wx;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;
import com.p262mh.webappStart.util.C8220a;
import com.p262mh.webappStart.util.C8232d;
import com.p262mh.webappStart.util.C8249h;
import com.umeng.socialize.net.dplus.C16398a;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.File;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayService */
/* loaded from: classes4.dex */
public class PlayService extends Service {
    private static final String TAG = "PlayService";
    private BackgroundAudioManagerZZBMediaPlayer backgroundAudioManager;
    private Mp3Receiver mp3Receiver;
    private Notification notification;
    private NotificationManager notificationManager;
    private RemoteViews remoteView;
    private final String ACTION_CENTER = "action_center";
    private final String ACTION_NEXT = "action_next";
    private final String ACTION_LAST = "action_last";
    private final String ACTION_CANCEL = "action_cancel";
    private final int PID = Process.myPid();
    private boolean isServiceDestroyed = true;
    private CZMediaPlayer.PlayStateListener playStateListener = new CZMediaPlayer.PlayStateListener() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayService.1
        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
        }

        @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
        public void onPlaying(int i, int i2) {
        }

        @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
        public void onPrepare() {
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
        }

        @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
        public void onSeeking() {
        }

        @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
        public void onMpStart() {
            Logger.m51440i(PlayService.TAG, "onMpStart: ");
            PlayService.this.remoteView.setImageViewResource(C5201R.C5204id.btn_center, C5201R.mipmap.btn_pause);
            PlayService playService = PlayService.this;
            playService.updateRemoteView(playService.notification);
        }

        @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
        public void onMpStop() {
            Logger.m51440i(PlayService.TAG, "onMpStop: ");
            PlayService.this.remoteView.setImageViewResource(C5201R.C5204id.btn_center, C5201R.mipmap.btn_play);
            PlayService playService = PlayService.this;
            playService.updateRemoteView(playService.notification);
        }

        @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer.PlayStateListener
        public void onMpPause() {
            Logger.m51440i(PlayService.TAG, "onMpPause: ");
            PlayService.this.remoteView.setImageViewResource(C5201R.C5204id.btn_center, C5201R.mipmap.btn_play);
            PlayService playService = PlayService.this;
            playService.updateRemoteView(playService.notification);
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            Logger.m51440i(PlayService.TAG, "onError: what = " + i + ",extra = " + i2);
            return false;
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
            Logger.m51440i(PlayService.TAG, "onInfo: what = " + i + ",extra = " + i2);
            return false;
        }
    };

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.isServiceDestroyed = false;
        Log.e(TAG, "onCreate: ");
        this.notificationManager = (NotificationManager) getSystemService(TransferService.f7606c);
        initMediaPlayer();
        registMap3Receiver();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        this.notification = initNotificationBar();
        Log.e(TAG, "onStartCommand: ");
        return super.onStartCommand(intent, 1, i2);
    }

    @Override // android.app.Service
    public void onDestroy() {
        Logger.m51440i(TAG, "onDestroy");
        this.isServiceDestroyed = true;
        Mp3Receiver mp3Receiver = this.mp3Receiver;
        if (mp3Receiver != null) {
            unregisterReceiver(mp3Receiver);
            this.mp3Receiver = null;
        }
        ((NotificationManager) getSystemService(TransferService.f7606c)).cancel(this.PID);
        this.backgroundAudioManager.stop();
        if (C8220a.m43414a().m43410b(PlayingDetailActivity.class) != null) {
            C8220a.m43414a().m43412a(PlayingDetailActivity.class);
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
        this.backgroundAudioManager = C8188Wx.getBackgroundAudioManager();
        this.backgroundAudioManager.addPlayStateListener(this.playStateListener);
    }

    public Notification initNotificationBar() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.notificationManager.createNotificationChannel(new NotificationChannel("001", "channel_name", 4));
        }
        Intent intent = new Intent(getApplicationContext(), PlayingDetailActivity.class);
        intent.addFlags(C16398a.f51297ad);
        PendingIntent activity = PendingIntent.getActivity(getApplicationContext(), 0, intent, 0);
        this.remoteView = new RemoteViews(getPackageName(), C5201R.C5205layout.web_sdk_notification_control2);
        Notification build = new NotificationCompat.Builder(getApplicationContext(), "001").setWhen(System.currentTimeMillis()).setSmallIcon(C5201R.mipmap.app_logo).setLargeIcon(BitmapFactory.decodeResource(getResources(), C5201R.mipmap.app_logo)).setContentIntent(activity).build();
        build.flags |= 16;
        initRemoteView(build);
        return build;
    }

    private void initRemoteView(final Notification notification) {
        this.remoteView.setOnClickPendingIntent(C5201R.C5204id.btn_center, PendingIntent.getBroadcast(this, 0, new Intent("action_center"), 0));
        this.remoteView.setOnClickPendingIntent(C5201R.C5204id.btn_next, PendingIntent.getBroadcast(this, 0, new Intent("action_next"), 0));
        this.remoteView.setOnClickPendingIntent(C5201R.C5204id.btn_last, PendingIntent.getBroadcast(this, 0, new Intent("action_last"), 0));
        this.remoteView.setOnClickPendingIntent(C5201R.C5204id.btn_cancel, PendingIntent.getBroadcast(this, 0, new Intent("action_cancel"), 0));
        Log.e(TAG, "initNotificationBarXXX: ");
        if (TextUtils.isEmpty(this.backgroundAudioManager.getCoverImgUrl())) {
            Log.e(TAG, "initNotificationBar000: ");
        } else if (this.backgroundAudioManager.getCoverImgUrl().startsWith(C17720u.f56329b)) {
            File file = new File(this.backgroundAudioManager.getWebViewFragment().realPath(this.backgroundAudioManager.getCoverImgUrl()));
            Log.e(TAG, "initNotificationBar111: " + file.getAbsolutePath());
            this.remoteView.setImageViewUri(C5201R.C5204id.img, Uri.parse(file.toString()));
        } else {
            Log.e(TAG, "initNotificationBar222: " + this.backgroundAudioManager.getCoverImgUrl());
            SelectionSpec.getInstance().imageEngine.download(WebApplication.getInstance().getApplication(), this.backgroundAudioManager.getCoverImgUrl(), new CommonCallBack<File>() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayService.2
                public void onResult(File file2) {
                    Log.e(PlayService.TAG, "initNotificationBar333: " + file2.getAbsolutePath());
                    Bitmap a = C8249h.m43340a(BitmapFactory.decodeFile(file2.getAbsolutePath()), (double) C8232d.m43382a(50.0f), (double) C8232d.m43382a(50.0f));
                    PlayService.this.remoteView.setImageViewBitmap(C5201R.C5204id.img, a);
                    Log.e(PlayService.TAG, "onResult: setImageViewBitmap " + a);
                    PlayService.this.updateRemoteView(notification);
                }

                @Override // com.p262mh.webappStart.android_plugin_impl.callback.CommonCallBack
                public void onFailure(Exception exc) {
                    Log.e(PlayService.TAG, "initNotificationBar444: ");
                    exc.printStackTrace();
                }
            });
        }
        this.remoteView.setTextViewText(C5201R.C5204id.tv_title, this.backgroundAudioManager.getTitle());
        RemoteViews remoteViews = this.remoteView;
        int i = C5201R.C5204id.tv_desc;
        remoteViews.setTextViewText(i, this.backgroundAudioManager.getSinger() + this.backgroundAudioManager.getEpname());
        updateRemoteView(notification);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRemoteView(Notification notification) {
        if (!this.isServiceDestroyed) {
            notification.contentView = this.remoteView;
            this.notificationManager.notify(this.PID, notification);
        }
    }

    private String createNotificationChannel(Context context) {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        NotificationChannel notificationChannel = new NotificationChannel("channelId", "channelName", 3);
        notificationChannel.setDescription("channelDescription");
        notificationChannel.enableVibration(true);
        notificationChannel.setLockscreenVisibility(1);
        ((NotificationManager) context.getSystemService(TransferService.f7606c)).createNotificationChannel(notificationChannel);
        return "channelId";
    }

    @Override // android.app.Service
    @AbstractC0209ag
    public IBinder onBind(Intent intent) {
        Log.e(TAG, "onBind: ");
        return new MyBinder();
    }

    /* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayService$MyBinder */
    /* loaded from: classes4.dex */
    public class MyBinder extends Binder implements IBinderService {
        public MyBinder() {
        }

        @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.IBinderService
        public ZZBMediaPlayer getMediaPlayer() {
            return PlayService.this.backgroundAudioManager;
        }
    }

    /* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayService$Mp3Receiver */
    /* loaded from: classes4.dex */
    public class Mp3Receiver extends BroadcastReceiver {
        public Mp3Receiver() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            char c;
            String action = intent.getAction();
            switch (action.hashCode()) {
                case 1064330403:
                    if (action.equals("action_cancel")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 1068040830:
                    if (action.equals("action_center")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 1583496959:
                    if (action.equals("action_last")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 1583560540:
                    if (action.equals("action_next")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c != 0) {
                if (c == 1) {
                    Logger.m51440i(PlayService.TAG, "上一首");
                } else if (c == 2) {
                    Logger.m51440i(PlayService.TAG, "下一首");
                } else if (c == 3) {
                    Logger.m51440i(PlayService.TAG, "取消");
                    PlayerServiceMananger.getInstance().destroy();
                }
            } else if (PlayService.this.backgroundAudioManager.isPlaying()) {
                PlayService.this.backgroundAudioManager.pause();
            } else {
                PlayService.this.backgroundAudioManager.start();
            }
        }
    }
}
