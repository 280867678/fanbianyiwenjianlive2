package com.shuyu.gsyvideoplayer.p360o;

import android.content.Context;
import android.os.Message;
import com.shuyu.gsyvideoplayer.p357l.AbstractC6233b;
import com.shuyu.gsyvideoplayer.p359n.C6248c;
import java.util.List;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: com.shuyu.gsyvideoplayer.o.c */
/* loaded from: classes.dex */
public interface AbstractC6251c {
    int getBufferedPercentage();

    long getCurrentPosition();

    long getDuration();

    IMediaPlayer getMediaPlayer();

    long getNetSpeed();

    int getVideoHeight();

    int getVideoSarDen();

    int getVideoSarNum();

    int getVideoWidth();

    void initVideoPlayer(Context context, Message message, List<C6248c> list, AbstractC6233b abstractC6233b);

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
