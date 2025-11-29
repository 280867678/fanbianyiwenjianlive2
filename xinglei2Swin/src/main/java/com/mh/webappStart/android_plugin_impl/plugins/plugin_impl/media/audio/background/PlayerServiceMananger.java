package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background;

import android.content.Intent;
import android.content.ServiceConnection;
import android.media.MediaPlayer;
import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.ZZBMediaPlayer;

public class PlayerServiceMananger implements IBinderService {
    private static final String TAG = "PlayerServiceMananger";
    private static final PlayerServiceMananger ourInstance = new PlayerServiceMananger();
    private PlayerServiceMananger$MyConn conn;
    private Intent intent;
    private boolean isStarted = false;
    private PlayerServiceMananger$OnServiceStateListener onServiceStateListener;
    private IBinderService serviceBinder;

    public static PlayerServiceMananger getInstance() {
        return ourInstance;
    }

    private PlayerServiceMananger() {
    }

    public void start(PlayerServiceMananger$OnServiceStateListener playerServiceMananger$OnServiceStateListener) {
        this.onServiceStateListener = playerServiceMananger$OnServiceStateListener;
        Logger.i(TAG, "start: ");
        this.intent = new Intent(WebApplication.getInstance().getApplication(), PlayService.class);
        WebApplication.getInstance().getApplication().startService(this.intent);
        unbind();
        this.conn = new PlayerServiceMananger$MyConn(this, null);
        playerServiceMananger$OnServiceStateListener = WebApplication.getInstance().getApplication();
        Intent intent = this.intent;
        ServiceConnection serviceConnection = this.conn;
        WebApplication.getInstance().getApplication();
        playerServiceMananger$OnServiceStateListener.bindService(intent, serviceConnection, 1);
    }

    public void destroy() {
        String str = TAG;
        Logger.i(str, "destroy1: ");
        unbind();
        if (this.intent != null) {
            Logger.i(str, "destroy3: ");
            WebApplication.getInstance().getApplication().stopService(this.intent);
            this.intent = null;
        }
        this.isStarted = false;
    }

    private void unbind() {
        if (this.conn != null) {
            Logger.i(TAG, "destroy2: ");
            WebApplication.getInstance().getApplication().unbindService(this.conn);
            this.conn = null;
            this.serviceBinder = null;
        }
    }

    public ZZBMediaPlayer getMediaPlayer() {
        return checkBinder() ? this.serviceBinder.getMediaPlayer() : null;
    }

    public void change() {
        MediaPlayer mediaPlayer = getMediaPlayer();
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
        Logger.i(TAG, "please wait the serviceBinder created");
        return false;
    }

    public boolean isStarted() {
        return this.isStarted;
    }
}
