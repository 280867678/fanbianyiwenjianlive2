package p485tv.danmaku.ijk.media.player;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.FileDescriptor;
import java.util.Map;
import p485tv.danmaku.ijk.media.player.misc.IMediaDataSource;
import p485tv.danmaku.ijk.media.player.misc.ITrackInfo;

/* renamed from: tv.danmaku.ijk.media.player.IMediaPlayer */
/* loaded from: classes2.dex */
public interface IMediaPlayer {
    public static final int MEDIA_ERROR_IO = -1004;
    public static final int MEDIA_ERROR_MALFORMED = -1007;

    /* renamed from: MEDIA_ERROR_NOT_VALID_FOR_PROGRESSIVE_PLAYBACK */
    public static final int f31218xc5f7e426 = 200;
    public static final int MEDIA_ERROR_SERVER_DIED = 100;
    public static final int MEDIA_ERROR_TIMED_OUT = -110;
    public static final int MEDIA_ERROR_UNKNOWN = 1;
    public static final int MEDIA_ERROR_UNSUPPORTED = -1010;
    public static final int MEDIA_INFO_AUDIO_DECODED_START = 10003;

    /* renamed from: MEDIA_INFO_AUDIO_RENDERING_START */
    public static final int f31219xe63a3eb0 = 10002;

    /* renamed from: MEDIA_INFO_AUDIO_SEEK_RENDERING_START */
    public static final int f31220x9d04f87 = 10009;
    public static final int MEDIA_INFO_BAD_INTERLEAVING = 800;
    public static final int MEDIA_INFO_BUFFERING_END = 702;
    public static final int MEDIA_INFO_BUFFERING_START = 701;
    public static final int MEDIA_INFO_COMPONENT_OPEN = 10007;
    public static final int MEDIA_INFO_FIND_STREAM_INFO = 10006;

    /* renamed from: MEDIA_INFO_MEDIA_ACCURATE_SEEK_COMPLETE */
    public static final int f31221x1ab96426 = 10100;
    public static final int MEDIA_INFO_METADATA_UPDATE = 802;
    public static final int MEDIA_INFO_NETWORK_BANDWIDTH = 703;
    public static final int MEDIA_INFO_NOT_SEEKABLE = 801;
    public static final int MEDIA_INFO_OPEN_INPUT = 10005;
    public static final int MEDIA_INFO_STARTED_AS_NEXT = 2;
    public static final int MEDIA_INFO_SUBTITLE_TIMED_OUT = 902;
    public static final int MEDIA_INFO_TIMED_TEXT_ERROR = 900;
    public static final int MEDIA_INFO_UNKNOWN = 1;

    /* renamed from: MEDIA_INFO_UNSUPPORTED_SUBTITLE */
    public static final int f31222x55083938 = 901;
    public static final int MEDIA_INFO_VIDEO_DECODED_START = 10004;

    /* renamed from: MEDIA_INFO_VIDEO_RENDERING_START */
    public static final int f31223xe8cd55 = 3;

    /* renamed from: MEDIA_INFO_VIDEO_ROTATION_CHANGED */
    public static final int f31224xefa622ed = 10001;

    /* renamed from: MEDIA_INFO_VIDEO_SEEK_RENDERING_START */
    public static final int f31225xd59a2002 = 10008;
    public static final int MEDIA_INFO_VIDEO_TRACK_LAGGING = 700;

    /* renamed from: tv.danmaku.ijk.media.player.IMediaPlayer$OnBufferingUpdateListener */
    /* loaded from: classes2.dex */
    public interface OnBufferingUpdateListener {
        void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i);
    }

    /* renamed from: tv.danmaku.ijk.media.player.IMediaPlayer$OnCompletionListener */
    /* loaded from: classes2.dex */
    public interface OnCompletionListener {
        void onCompletion(IMediaPlayer iMediaPlayer);
    }

    /* renamed from: tv.danmaku.ijk.media.player.IMediaPlayer$OnErrorListener */
    /* loaded from: classes2.dex */
    public interface OnErrorListener {
        boolean onError(IMediaPlayer iMediaPlayer, int i, int i2);
    }

    /* renamed from: tv.danmaku.ijk.media.player.IMediaPlayer$OnInfoListener */
    /* loaded from: classes2.dex */
    public interface OnInfoListener {
        boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2);
    }

    /* renamed from: tv.danmaku.ijk.media.player.IMediaPlayer$OnPreparedListener */
    /* loaded from: classes2.dex */
    public interface OnPreparedListener {
        void onPrepared(IMediaPlayer iMediaPlayer);
    }

    /* renamed from: tv.danmaku.ijk.media.player.IMediaPlayer$OnSeekCompleteListener */
    /* loaded from: classes2.dex */
    public interface OnSeekCompleteListener {
        void onSeekComplete(IMediaPlayer iMediaPlayer);
    }

    /* renamed from: tv.danmaku.ijk.media.player.IMediaPlayer$OnTimedTextListener */
    /* loaded from: classes2.dex */
    public interface OnTimedTextListener {
        void onTimedText(IMediaPlayer iMediaPlayer, IjkTimedText ijkTimedText);
    }

    /* renamed from: tv.danmaku.ijk.media.player.IMediaPlayer$OnVideoSizeChangedListener */
    /* loaded from: classes2.dex */
    public interface OnVideoSizeChangedListener {
        void onVideoSizeChanged(IMediaPlayer iMediaPlayer, int i, int i2, int i3, int i4);
    }

    int getAudioSessionId();

    long getCurrentPosition();

    String getDataSource();

    long getDuration();

    MediaInfo getMediaInfo();

    /* renamed from: getTrackInfo */
    ITrackInfo[] mo33120getTrackInfo();

    int getVideoHeight();

    int getVideoSarDen();

    int getVideoSarNum();

    int getVideoWidth();

    boolean isLooping();

    @Deprecated
    boolean isPlayable();

    boolean isPlaying();

    void pause();

    void prepareAsync();

    void release();

    void reset();

    void seekTo(long j);

    void setAudioStreamType(int i);

    void setDataSource(Context context, Uri uri);

    @TargetApi(14)
    void setDataSource(Context context, Uri uri, Map<String, String> map);

    void setDataSource(FileDescriptor fileDescriptor);

    void setDataSource(String str);

    void setDataSource(IMediaDataSource iMediaDataSource);

    void setDisplay(SurfaceHolder surfaceHolder);

    @Deprecated
    void setKeepInBackground(boolean z);

    @Deprecated
    void setLogEnabled(boolean z);

    void setLooping(boolean z);

    void setOnBufferingUpdateListener(OnBufferingUpdateListener onBufferingUpdateListener);

    void setOnCompletionListener(OnCompletionListener onCompletionListener);

    void setOnErrorListener(OnErrorListener onErrorListener);

    void setOnInfoListener(OnInfoListener onInfoListener);

    void setOnPreparedListener(OnPreparedListener onPreparedListener);

    void setOnSeekCompleteListener(OnSeekCompleteListener onSeekCompleteListener);

    void setOnTimedTextListener(OnTimedTextListener onTimedTextListener);

    void setOnVideoSizeChangedListener(OnVideoSizeChangedListener onVideoSizeChangedListener);

    void setScreenOnWhilePlaying(boolean z);

    void setSurface(Surface surface);

    void setVolume(float f, float f2);

    @Deprecated
    void setWakeMode(Context context, int i);

    void start();

    void stop();
}
