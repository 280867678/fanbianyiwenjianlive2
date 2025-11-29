package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio;

import android.media.MediaPlayer.OnBufferingUpdateListener;
import android.media.MediaPlayer.OnCompletionListener;
import android.media.MediaPlayer.OnErrorListener;
import android.media.MediaPlayer.OnInfoListener;
import android.media.MediaPlayer.OnSeekCompleteListener;

public interface CZMediaPlayer$PlayStateListener extends OnBufferingUpdateListener, OnCompletionListener, OnErrorListener, OnInfoListener, OnSeekCompleteListener {
    void onMpPause();

    void onMpStart();

    void onMpStop();

    void onPlaying(int i, int i2);

    void onPrepare();

    void onSeeking();
}
