package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio;

public enum CZMediaPlayer$State {
    IDLE(0),
    INITIALIZED(1),
    PREPARING(2),
    PREPARED(3),
    STARTED(4),
    PAUSED(5),
    STOP(6),
    PLAYBACKCOMPLETED(7),
    END(8),
    ERROR(9);
    
    private int index;

    private CZMediaPlayer$State(int i) {
        this.index = -1;
        this.index = i;
    }
}
