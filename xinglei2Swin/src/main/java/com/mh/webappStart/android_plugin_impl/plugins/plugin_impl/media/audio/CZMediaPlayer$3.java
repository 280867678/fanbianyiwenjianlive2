package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio;

import android.media.MediaPlayer;
import android.media.MediaPlayer.OnPreparedListener;

class CZMediaPlayer$3 implements OnPreparedListener {
    final /* synthetic */ CZMediaPlayer this$0;

    CZMediaPlayer$3(CZMediaPlayer cZMediaPlayer) {
        this.this$0 = cZMediaPlayer;
    }

    public void onPrepared(MediaPlayer mediaPlayer) {
        mediaPlayer = this.this$0;
        mediaPlayer.mState = CZMediaPlayer$State.PREPARED;
        mediaPlayer.myStart();
    }
}
