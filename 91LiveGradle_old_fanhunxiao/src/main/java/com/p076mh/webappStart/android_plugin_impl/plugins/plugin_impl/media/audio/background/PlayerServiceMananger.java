package com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.gen.p060mh.webapp_extensions.WebApplication;
import com.gen.p060mh.webapps.utils.Logger;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayerServiceMananger */
public class PlayerServiceMananger implements IBinderService {
    private static final String TAG = "PlayerServiceMananger";
    private static final PlayerServiceMananger ourInstance = new PlayerServiceMananger();
    private MyConn conn;
    private Intent intent;
    private boolean isStarted = false;
    private OnServiceStateListener onServiceStateListener;
    private IBinderService serviceBinder;

    /* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayerServiceMananger$OnServiceStateListener */
    public interface OnServiceStateListener {
        void onServiceCreated();
    }

    public static PlayerServiceMananger getInstance() {
        return ourInstance;
    }

    private PlayerServiceMananger() {
    }

    public void start(OnServiceStateListener onServiceStateListener2) {
        this.onServiceStateListener = onServiceStateListener2;
        Logger.m1712i(TAG, "start: ");
        this.intent = new Intent(WebApplication.getInstance().getApplication(), PlayService.class);
        WebApplication.getInstance().getApplication().startService(this.intent);
        unbind();
        this.conn = new MyConn();
        Application application = WebApplication.getInstance().getApplication();
        Intent intent2 = this.intent;
        MyConn myConn = this.conn;
        WebApplication.getInstance().getApplication();
        application.bindService(intent2, myConn, 1);
    }

    public void destroy() {
        Logger.m1712i(TAG, "destroy1: ");
        unbind();
        if (this.intent != null) {
            Logger.m1712i(TAG, "destroy3: ");
            WebApplication.getInstance().getApplication().stopService(this.intent);
            this.intent = null;
        }
        this.isStarted = false;
    }

    private void unbind() {
        if (this.conn != null) {
            Logger.m1712i(TAG, "destroy2: ");
            WebApplication.getInstance().getApplication().unbindService(this.conn);
            this.conn = null;
            this.serviceBinder = null;
        }
    }

    @Override // com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.IBinderService
    public ZZBMediaPlayer getMediaPlayer() {
        if (checkBinder()) {
            return this.serviceBinder.getMediaPlayer();
        }
        return null;
    }

    public void change() {
        ZZBMediaPlayer mediaPlayer = getMediaPlayer();
        if (mediaPlayer == null) {
            return;
        }
        if (mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        } else {
            mediaPlayer.start();
        }
    }

    private boolean checkBinder() {
        if (this.serviceBinder != null) {
            return true;
        }
        Logger.m1712i(TAG, "please wait the serviceBinder created");
        return false;
    }

    /* access modifiers changed from: private */
    /* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background.PlayerServiceMananger$MyConn */
    public class MyConn implements ServiceConnection {
        private MyConn() {
        }

        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Logger.m1712i(PlayerServiceMananger.TAG, "绑定后台播放服务成功");
            PlayerServiceMananger.this.serviceBinder = (IBinderService) iBinder;
            if (PlayerServiceMananger.this.onServiceStateListener != null) {
                PlayerServiceMananger.this.onServiceStateListener.onServiceCreated();
            }
            PlayerServiceMananger.this.isStarted = true;
        }

        public void onServiceDisconnected(ComponentName componentName) {
            Logger.m1712i(PlayerServiceMananger.TAG, "绑定后台播放服务失败");
            PlayerServiceMananger.this.isStarted = false;
        }
    }

    public boolean isStarted() {
        return this.isStarted;
    }
}
