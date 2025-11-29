package com.dueeeke.videoplayer.listener;

/* loaded from: classes.dex */
public interface PlayerEventListener {
    void onCompletion();

    void onError();

    void onInfo(int i, int i2);

    void onPrepared();

    void onVideoSizeChanged(int i, int i2);
}
