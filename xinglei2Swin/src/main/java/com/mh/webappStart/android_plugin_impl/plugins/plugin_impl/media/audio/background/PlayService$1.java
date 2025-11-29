package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.background;

import android.media.MediaPlayer;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.CZMediaPlayer$PlayStateListener;

class PlayService$1 implements CZMediaPlayer$PlayStateListener {
    final /* synthetic */ PlayService this$0;

    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
    }

    public void onCompletion(MediaPlayer mediaPlayer) {
    }

    public void onPlaying(int i, int i2) {
    }

    public void onPrepare() {
    }

    public void onSeekComplete(MediaPlayer mediaPlayer) {
    }

    public void onSeeking() {
    }

    PlayService$1(PlayService playService) {
        this.this$0 = playService;
    }

    public void onMpStart() {
        Logger.i("PlayService", "onMpStart: ");
        PlayService.access$000(this.this$0).setImageViewResource(R.id.btn_center, R.mipmap.btn_pause);
        PlayService playService = this.this$0;
        PlayService.access$200(playService, PlayService.access$100(playService));
    }

    public void onMpStop() {
        Logger.i("PlayService", "onMpStop: ");
        PlayService.access$000(this.this$0).setImageViewResource(R.id.btn_center, R.mipmap.btn_play);
        PlayService playService = this.this$0;
        PlayService.access$200(playService, PlayService.access$100(playService));
    }

    public void onMpPause() {
        Logger.i("PlayService", "onMpPause: ");
        PlayService.access$000(this.this$0).setImageViewResource(R.id.btn_center, R.mipmap.btn_play);
        PlayService playService = this.this$0;
        PlayService.access$200(playService, PlayService.access$100(playService));
    }

    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        mediaPlayer = new StringBuilder();
        mediaPlayer.append("onError: what = ");
        mediaPlayer.append(i);
        mediaPlayer.append(",extra = ");
        mediaPlayer.append(i2);
        Logger.i("PlayService", mediaPlayer.toString());
        return null;
    }

    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        mediaPlayer = new StringBuilder();
        mediaPlayer.append("onInfo: what = ");
        mediaPlayer.append(i);
        mediaPlayer.append(",extra = ");
        mediaPlayer.append(i2);
        Logger.i("PlayService", mediaPlayer.toString());
        return null;
    }
}
