package com.aliyun.player;

import android.graphics.Bitmap;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.nativeclass.CacheConfig;
import com.aliyun.player.nativeclass.MediaInfo;
import com.aliyun.player.nativeclass.PlayerConfig;
import com.aliyun.player.nativeclass.TrackInfo;
import com.aliyun.player.videoview.AliDisplayView;
import com.aliyun.thumbnail.ThumbnailBitmapInfo;
import com.cicada.player.utils.FrameInfo;
import com.cicada.player.utils.media.DrmCallback;
import com.google.android.material.bottomappbar.BottomAppBarTopEdgeTreatment;
import java.util.Map;

/* loaded from: classes3.dex */
public interface IPlayer {
    public static final int completion = 6;
    public static final int error = 7;
    public static final int idle = 0;
    public static final int initalized = 1;
    public static final int paused = 4;
    public static final int prepared = 2;
    public static final int started = 3;
    public static final int stopped = 5;
    public static final int unknow = -1;

    /* loaded from: classes3.dex */
    public interface ConvertURLCallback {
        String convertURL(String str, String str2);
    }

    /* loaded from: classes3.dex */
    public enum IPResolveType {
        IpResolveWhatEver,
        IpResolveV4,
        IpResolveV6
    }

    /* loaded from: classes3.dex */
    public enum MirrorMode {
        MIRROR_MODE_NONE(0),
        MIRROR_MODE_HORIZONTAL(1),
        MIRROR_MODE_VERTICAL(2);
        
        public int mValue;

        MirrorMode(int i) {
            this.mValue = i;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    /* loaded from: classes3.dex */
    public interface OnChooseTrackIndexListener {
        int onChooseTrackIndex(TrackInfo[] trackInfoArr);
    }

    /* loaded from: classes3.dex */
    public interface OnCompletionListener {
        void onCompletion();
    }

    /* loaded from: classes3.dex */
    public interface OnErrorListener {
        void onError(ErrorInfo errorInfo);
    }

    /* loaded from: classes3.dex */
    public interface OnInfoListener {
        void onInfo(InfoBean infoBean);
    }

    /* loaded from: classes3.dex */
    public interface OnLoadingStatusListener {
        void onLoadingBegin();

        void onLoadingEnd();

        void onLoadingProgress(int i, float f);
    }

    /* loaded from: classes3.dex */
    public interface OnPreparedListener {
        void onPrepared();
    }

    /* loaded from: classes3.dex */
    public interface OnRenderFrameCallback {
        boolean onRenderFrame(FrameInfo frameInfo);
    }

    /* loaded from: classes3.dex */
    public interface OnRenderingStartListener {
        void onRenderingStart();
    }

    /* loaded from: classes3.dex */
    public interface OnReportEventListener {
        void onEventParam(Map<String, String> map);
    }

    /* loaded from: classes3.dex */
    public interface OnSeekCompleteListener {
        void onSeekComplete();
    }

    /* loaded from: classes3.dex */
    public interface OnSeiDataListener {
        void onSeiData(int i, byte[] bArr);
    }

    /* loaded from: classes3.dex */
    public interface OnSnapShotListener {
        void onSnapShot(Bitmap bitmap, int i, int i2);
    }

    /* loaded from: classes3.dex */
    public interface OnStateChangedListener {
        void onStateChanged(int i);
    }

    /* loaded from: classes3.dex */
    public interface OnSubtitleDisplayListener {
        void onSubtitleExtAdded(int i, String str);

        void onSubtitleHeader(int i, String str);

        void onSubtitleHide(int i, long j);

        void onSubtitleShow(int i, long j, String str);
    }

    /* loaded from: classes3.dex */
    public interface OnThumbnailListener {
        void onGetFail(long j, ErrorInfo errorInfo);

        void onGetSuccess(long j, ThumbnailBitmapInfo thumbnailBitmapInfo);
    }

    /* loaded from: classes3.dex */
    public interface OnTrackChangedListener {
        void onChangedFail(TrackInfo trackInfo, ErrorInfo errorInfo);

        void onChangedSuccess(TrackInfo trackInfo);
    }

    /* loaded from: classes3.dex */
    public interface OnTrackReadyListener {
        void onTrackReady(MediaInfo mediaInfo);
    }

    /* loaded from: classes3.dex */
    public interface OnVideoRenderedListener {
        void onVideoRendered(long j, long j2);
    }

    /* loaded from: classes3.dex */
    public interface OnVideoSizeChangedListener {
        void onVideoSizeChanged(int i, int i2);
    }

    /* loaded from: classes3.dex */
    public static class Option {
        public static Option RenderFPS = new Option("renderFps");
        public String mValue;

        public Option(String str) {
            this.mValue = str;
        }

        public String getValue() {
            return this.mValue;
        }
    }

    /* loaded from: classes3.dex */
    public enum PropertyKey {
        RESPONSE_INFO(0),
        CONNECT_INFO(1);
        
        public int mValue;

        PropertyKey(int i) {
            this.mValue = i;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    /* loaded from: classes3.dex */
    public static class RenderFrameCallbackConfig {
        public boolean mVideoDataAddr = true;
        public boolean mAudioDataAddr = false;
    }

    /* loaded from: classes3.dex */
    public enum RotateMode {
        ROTATE_0(0),
        ROTATE_90(90),
        ROTATE_180(180),
        ROTATE_270(BottomAppBarTopEdgeTreatment.ANGLE_UP);
        
        public int mValue;

        RotateMode(int i) {
            this.mValue = i;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    /* loaded from: classes3.dex */
    public enum ScaleMode {
        SCALE_ASPECT_FIT(0),
        SCALE_ASPECT_FILL(1),
        SCALE_TO_FILL(2);
        
        public int mValue;

        ScaleMode(int i) {
            this.mValue = i;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    /* loaded from: classes3.dex */
    public enum SeekMode {
        Accurate(1),
        Inaccurate(16);
        
        public int mValue;

        SeekMode(int i) {
            this.mValue = i;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    void addExtSubtitle(String str);

    void clearScreen();

    @Deprecated
    TrackInfo currentTrack(int i);

    TrackInfo currentTrack(TrackInfo.Type type);

    void enableHardwareDecoder(boolean z);

    String getCacheFilePath(String str);

    String getCacheFilePath(String str, String str2, String str3, int i);

    PlayerConfig getConfig();

    long getDuration();

    MediaInfo getMediaInfo();

    MirrorMode getMirrorMode();

    Object getOption(Option option);

    String getPlayerName();

    String getPropertyString(PropertyKey propertyKey);

    RotateMode getRotateMode();

    ScaleMode getScaleMode();

    float getSpeed();

    int getVideoHeight();

    int getVideoRotation();

    int getVideoWidth();

    float getVolume();

    boolean isAutoPlay();

    boolean isLoop();

    boolean isMute();

    void pause();

    void prepare();

    @Deprecated
    void redraw();

    void release();

    void reload();

    void reset();

    void seekTo(long j);

    void seekTo(long j, SeekMode seekMode);

    void selectExtSubtitle(int i, boolean z);

    void selectTrack(int i);

    void selectTrack(int i, boolean z);

    void sendCustomEvent(String str);

    void setAutoPlay(boolean z);

    void setCacheConfig(CacheConfig cacheConfig);

    void setConfig(PlayerConfig playerConfig);

    void setDefaultBandWidth(int i);

    void setDisplay(SurfaceHolder surfaceHolder);

    void setDisplayView(AliDisplayView aliDisplayView);

    void setDrmCallback(DrmCallback drmCallback);

    void setFastStart(boolean z);

    void setIPResolveType(IPResolveType iPResolveType);

    void setLoop(boolean z);

    void setMaxAccurateSeekDelta(int i);

    void setMirrorMode(MirrorMode mirrorMode);

    void setMute(boolean z);

    void setOnChooseTrackIndexListener(OnChooseTrackIndexListener onChooseTrackIndexListener);

    void setOnCompletionListener(OnCompletionListener onCompletionListener);

    void setOnErrorListener(OnErrorListener onErrorListener);

    void setOnInfoListener(OnInfoListener onInfoListener);

    void setOnLoadingStatusListener(OnLoadingStatusListener onLoadingStatusListener);

    void setOnPreparedListener(OnPreparedListener onPreparedListener);

    void setOnRenderFrameCallback(OnRenderFrameCallback onRenderFrameCallback);

    void setOnRenderingStartListener(OnRenderingStartListener onRenderingStartListener);

    void setOnReportEventListener(OnReportEventListener onReportEventListener);

    void setOnSeekCompleteListener(OnSeekCompleteListener onSeekCompleteListener);

    void setOnSeiDataListener(OnSeiDataListener onSeiDataListener);

    void setOnSnapShotListener(OnSnapShotListener onSnapShotListener);

    void setOnStateChangedListener(OnStateChangedListener onStateChangedListener);

    void setOnSubtitleDisplayListener(OnSubtitleDisplayListener onSubtitleDisplayListener);

    void setOnTrackChangedListener(OnTrackChangedListener onTrackChangedListener);

    void setOnTrackReadyListener(OnTrackReadyListener onTrackReadyListener);

    void setOnVideoRenderedListener(OnVideoRenderedListener onVideoRenderedListener);

    void setOnVideoSizeChangedListener(OnVideoSizeChangedListener onVideoSizeChangedListener);

    void setPreferPlayerName(String str);

    void setRenderFrameCallbackConfig(RenderFrameCallbackConfig renderFrameCallbackConfig);

    void setRotateMode(RotateMode rotateMode);

    void setScaleMode(ScaleMode scaleMode);

    void setSpeed(float f);

    void setStreamDelayTime(int i, int i2);

    void setSurface(Surface surface);

    void setTraceId(String str);

    void setVideoBackgroundColor(int i);

    void setVideoTag(int[] iArr);

    void setVolume(float f);

    void snapshot();

    void start();

    void stop();

    void surfaceChanged();
}
