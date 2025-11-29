package com.shuyu.gsyvideoplayer.p361o;

import android.content.Context;
import android.os.Message;
import com.shuyu.gsyvideoplayer.p358l.AbstractC6206b;
import com.shuyu.gsyvideoplayer.p360n.C6221c;
import java.util.List;
import p485tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.o.c */
/* loaded from: classes.dex */
public interface AbstractC6224c {
    int getBufferedPercentage();

    long getCurrentPosition();

    long getDuration();

    IMediaPlayer getMediaPlayer();

    long getNetSpeed();

    int getVideoHeight();

    int getVideoSarDen();

    int getVideoSarNum();

    int getVideoWidth();

    void initVideoPlayer(Context context, Message message, List<C6221c> list, AbstractC6206b abstractC6206b);

    boolean isPlaying();

    boolean isSurfaceSupportLockCanvas();

    void pause();

    void release();

    void releaseSurface();

    void seekTo(long j);

    void setNeedMute(boolean z);

    void setSpeed(float f, boolean z);

    void setSpeedPlaying(float f, boolean z);

    void showDisplay(Message message);

    void start();

    void stop();
}
