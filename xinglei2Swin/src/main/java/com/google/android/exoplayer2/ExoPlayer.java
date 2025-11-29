package com.google.android.exoplayer2;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlayerMessage.Target;
import com.google.android.exoplayer2.source.MediaSource;

public interface ExoPlayer extends Player {
    @Deprecated
    public static final int REPEAT_MODE_ALL = 2;
    @Deprecated
    public static final int REPEAT_MODE_OFF = 0;
    @Deprecated
    public static final int REPEAT_MODE_ONE = 1;
    @Deprecated
    public static final int STATE_BUFFERING = 2;
    @Deprecated
    public static final int STATE_ENDED = 4;
    @Deprecated
    public static final int STATE_IDLE = 1;
    @Deprecated
    public static final int STATE_READY = 3;

    @Deprecated
    public interface EventListener extends Player$EventListener {
    }

    @Deprecated
    public interface ExoPlayerComponent extends Target {
    }

    @Deprecated
    void blockingSendMessages(ExoPlayer$ExoPlayerMessage... exoPlayer$ExoPlayerMessageArr);

    PlayerMessage createMessage(Target target);

    Looper getPlaybackLooper();

    void prepare(MediaSource mediaSource);

    void prepare(MediaSource mediaSource, boolean z, boolean z2);

    @Deprecated
    void sendMessages(ExoPlayer$ExoPlayerMessage... exoPlayer$ExoPlayerMessageArr);

    void setSeekParameters(@Nullable SeekParameters seekParameters);
}
