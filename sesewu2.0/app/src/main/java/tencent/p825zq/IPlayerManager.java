package tencent.p825zq;

import android.content.Context;
import android.os.Message;
import java.util.List;
import tencent.p732wq.ICacheManager;
import tencent.p794yq.VideoOptionModel;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* renamed from: tencent.zq.c */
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

    void initVideoPlayer(Context context, Message message, List<VideoOptionModel> list, ICacheManager aVar);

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
