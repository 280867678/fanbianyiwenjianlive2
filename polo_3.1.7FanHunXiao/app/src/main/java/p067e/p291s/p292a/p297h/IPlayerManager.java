package p067e.p291s.p292a.p297h;

import android.content.Context;
import android.os.Message;
import java.util.List;
import p067e.p291s.p292a.p294e.ICacheManager;
import p067e.p291s.p292a.p296g.VideoOptionModel;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: e.s.a.h.a */
/* loaded from: classes.dex */
public interface IPlayerManager {
    int getBufferedPercentage();

    long getCurrentPosition();

    long getDuration();

    IMediaPlayer getMediaPlayer();

    long getNetSpeed();

    int getVideoHeight();

    int getVideoSarDen();

    int getVideoSarNum();

    int getVideoWidth();

    void initVideoPlayer(Context context, Message message, List<VideoOptionModel> list, ICacheManager bVar);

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
