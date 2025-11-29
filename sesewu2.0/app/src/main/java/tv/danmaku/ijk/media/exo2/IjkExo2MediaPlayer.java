package tv.danmaku.ijk.media.exo2;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import tencent.p025a5.DeviceInfo;
import tencent.p120d5.DefaultExtractorsFactory;
import tencent.p340k6.Cue;
import tencent.p525q5.Metadata;
import tencent.p650u6.DefaultTrackSelector;
import tencent.p650u6.MappingTrackSelector;
import tencent.p650u6.TrackSelectionArray;
import tencent.p679v4.DefaultLoadControl;
import tencent.p679v4.DefaultRenderersFactory;
import tencent.p679v4.ExoPlaybackException;
import tencent.p679v4.ExoPlayerImpl;
import tencent.p679v4.Format;
import tencent.p679v4.LoadControl;
import tencent.p679v4.MediaItem;
import tencent.p679v4.MediaMetadata;
import tencent.p679v4.PlaybackParameters;
import tencent.p679v4.Player;
import tencent.p679v4.SeekParameters;
import tencent.p679v4.SimpleExoPlayer;
import tencent.p679v4.Timeline;
import tencent.p681v6.C5817h0;
import tencent.p710w4.AnalyticsCollector;
import tencent.p710w4.AnalyticsListener;
import tencent.p712w6.DefaultBandwidthMeter;
import tencent.p712w6.DefaultDataSourceFactory;
import tencent.p712w6.TransferListener;
import tencent.p741x4.AudioAttributes;
import tencent.p774y6.AbstractC6953h;
import tencent.p774y6.SystemHandlerWrapper;
import tencent.p803z4.DecoderCounters;
import tencent.p803z4.DecoderReuseEvaluation;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.DefaultMediaSourceFactory;
import tencent.p804z5.LoadEventInfo;
import tencent.p804z5.MediaLoadData;
import tencent.p804z5.TrackGroupArray;
import tencent.p805z6.VideoSize;
import tv.danmaku.ijk.media.exo2.demo.EventLogger;
import tv.danmaku.ijk.media.player.AbstractMediaPlayer;
import tv.danmaku.ijk.media.player.MediaInfo;
import tv.danmaku.ijk.media.player.misc.IjkTrackInfo;

/* loaded from: classes.dex */
public class IjkExo2MediaPlayer extends AbstractMediaPlayer implements Player.AbstractC5753e, AnalyticsListener {
    public static int ON_POSITION_DISCOUNTINUITY = 2702;
    private static final String TAG = "IjkExo2MediaPlayer";
    public boolean isLastReportedPlayWhenReady;
    public Context mAppContext;
    public File mCacheDir;
    public String mDataSource;
    public EventLogger mEventLogger;
    public ExoSourceManager mExoHelper;
    public SimpleExoPlayer mInternalPlayer;
    public LoadControl mLoadControl;
    public AbstractC7134d0 mMediaSource;
    private String mOverrideExtension;
    public DefaultRenderersFactory mRendererFactory;
    public PlaybackParameters mSpeedPlaybackParameters;
    public Surface mSurface;
    public MappingTrackSelector mTrackSelector;
    public int mVideoHeight;
    public int mVideoWidth;
    public Map<String, String> mHeaders = new HashMap();
    public boolean isPreparing = true;
    public boolean isBuffering = false;
    public boolean isLooping = false;
    public boolean isPreview = false;
    public boolean isCache = false;
    public int audioSessionId = 0;
    public int lastReportedPlaybackState = 1;

    public IjkExo2MediaPlayer(Context context) {
        this.mAppContext = context.getApplicationContext();
        this.mExoHelper = ExoSourceManager.newInstance(context, this.mHeaders);
    }

    private int getVideoRendererIndex() {
        if (this.mInternalPlayer != null) {
            int i = 0;
            while (true) {
                SimpleExoPlayer x1Var = this.mInternalPlayer;
                x1Var.m2604i0();
                if (i >= x1Var.f22143e.f22025d.length) {
                    break;
                }
                SimpleExoPlayer x1Var2 = this.mInternalPlayer;
                x1Var2.m2604i0();
                if (x1Var2.f22143e.f22025d[i].getTrackType() == 2) {
                    return i;
                }
                i++;
            }
        }
        return 0;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getAudioSessionId() {
        return this.audioSessionId;
    }

    public int getBufferedPercentage() {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var == null) {
            return 0;
        }
        return x1Var.m2822c();
    }

    public File getCacheDir() {
        return this.mCacheDir;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getCurrentPosition() {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var == null) {
            return 0L;
        }
        return x1Var.getCurrentPosition();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public String getDataSource() {
        return this.mDataSource;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getDuration() {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var == null) {
            return 0L;
        }
        return x1Var.getDuration();
    }

    public ExoSourceManager getExoHelper() {
        return this.mExoHelper;
    }

    public LoadControl getLoadControl() {
        return this.mLoadControl;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public MediaInfo getMediaInfo() {
        return null;
    }

    public AbstractC7134d0 getMediaSource() {
        return this.mMediaSource;
    }

    public String getOverrideExtension() {
        return this.mOverrideExtension;
    }

    public DefaultRenderersFactory getRendererFactory() {
        return this.mRendererFactory;
    }

    public float getSpeed() {
        return this.mInternalPlayer.mo2618b().f21943a;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public IjkTrackInfo[] getTrackInfo() {
        return null;
    }

    public MappingTrackSelector getTrackSelector() {
        return this.mTrackSelector;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoHeight() {
        return this.mVideoHeight;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoSarDen() {
        return 1;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoSarNum() {
        return 1;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    public boolean isCache() {
        return this.isCache;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isLooping() {
        return this.isLooping;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isPlayable() {
        return true;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isPlaying() {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var == null) {
            return false;
        }
        int r = x1Var.mo2596r();
        if (r == 2 || r == 3) {
            return this.mInternalPlayer.mo2598p();
        }
        return false;
    }

    public boolean isPreview() {
        return this.isPreview;
    }

    public void onAudioAttributesChanged(AnalyticsListener.C6072a aVar, AudioAttributes oVar) {
    }

    public void onAudioAttributesChanged(AudioAttributes oVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onAudioCodecError(AnalyticsListener.C6072a aVar, Exception exc) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    @Deprecated
    public void onAudioDecoderInitialized(AnalyticsListener.C6072a aVar, String str, long j) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onAudioDecoderInitialized(AnalyticsListener.C6072a aVar, String str, long j, long j2) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onAudioDecoderReleased(AnalyticsListener.C6072a aVar, String str) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onAudioDisabled(AnalyticsListener.C6072a aVar, DecoderCounters dVar) {
        this.audioSessionId = 0;
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onAudioEnabled(AnalyticsListener.C6072a aVar, DecoderCounters dVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    @Deprecated
    public void onAudioInputFormatChanged(AnalyticsListener.C6072a aVar, Format y0Var) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onAudioInputFormatChanged(AnalyticsListener.C6072a aVar, Format y0Var, DecoderReuseEvaluation gVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onAudioPositionAdvancing(AnalyticsListener.C6072a aVar, long j) {
    }

    public void onAudioSessionIdChanged(int i) {
    }

    public void onAudioSessionIdChanged(AnalyticsListener.C6072a aVar, int i) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onAudioSinkError(AnalyticsListener.C6072a aVar, Exception exc) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onAudioUnderrun(AnalyticsListener.C6072a aVar, int i, long j, long j2) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onAvailableCommandsChanged(Player.C5749b bVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onBandwidthEstimate(AnalyticsListener.C6072a aVar, int i, long j, long j2) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p340k6.TextOutput
    public void onCues(List<Cue> list) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    @Deprecated
    public void onDecoderDisabled(AnalyticsListener.C6072a aVar, int i, DecoderCounters dVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    @Deprecated
    public void onDecoderEnabled(AnalyticsListener.C6072a aVar, int i, DecoderCounters dVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    @Deprecated
    public void onDecoderInitialized(AnalyticsListener.C6072a aVar, int i, String str, long j) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    @Deprecated
    public void onDecoderInputFormatChanged(AnalyticsListener.C6072a aVar, int i, Format y0Var) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p025a5.DeviceListener
    public void onDeviceInfoChanged(DeviceInfo aVar) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p025a5.DeviceListener
    public void onDeviceVolumeChanged(int i, boolean z) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onDownstreamFormatChanged(AnalyticsListener.C6072a aVar, MediaLoadData a0Var) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onDrmKeysLoaded(AnalyticsListener.C6072a aVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onDrmKeysRemoved(AnalyticsListener.C6072a aVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onDrmKeysRestored(AnalyticsListener.C6072a aVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    @Deprecated
    public void onDrmSessionAcquired(AnalyticsListener.C6072a aVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onDrmSessionAcquired(AnalyticsListener.C6072a aVar, int i) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onDrmSessionManagerError(AnalyticsListener.C6072a aVar, Exception exc) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onDrmSessionReleased(AnalyticsListener.C6072a aVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onDroppedVideoFrames(AnalyticsListener.C6072a aVar, int i, long j) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onEvents(Player o1Var, Player.C5752d dVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onEvents(Player o1Var, AnalyticsListener.C6073b bVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onIsLoadingChanged(AnalyticsListener.C6072a aVar, boolean z) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onIsLoadingChanged(boolean z) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onIsPlayingChanged(AnalyticsListener.C6072a aVar, boolean z) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onIsPlayingChanged(boolean z) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onLoadCanceled(AnalyticsListener.C6072a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onLoadCompleted(AnalyticsListener.C6072a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onLoadError(AnalyticsListener.C6072a aVar, LoadEventInfo xVar, MediaLoadData a0Var, IOException iOException, boolean z) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onLoadStarted(AnalyticsListener.C6072a aVar, LoadEventInfo xVar, MediaLoadData a0Var) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    @Deprecated
    public void onLoadingChanged(AnalyticsListener.C6072a aVar, boolean z) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    @Deprecated
    public void onLoadingChanged(boolean z) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onMediaItemTransition(MediaItem d1Var, int i) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onMediaItemTransition(AnalyticsListener.C6072a aVar, MediaItem d1Var, int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onMediaMetadataChanged(MediaMetadata e1Var) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onMediaMetadataChanged(AnalyticsListener.C6072a aVar, MediaMetadata e1Var) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p525q5.MetadataOutput
    public void onMetadata(Metadata aVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onMetadata(AnalyticsListener.C6072a aVar, Metadata aVar2) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onPlayWhenReadyChanged(AnalyticsListener.C6072a aVar, boolean z, int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    public void onPlayWhenReadyChanged(boolean z, int i) {
        if (!(this.isLastReportedPlayWhenReady == z && this.lastReportedPlaybackState == i)) {
            SimpleExoPlayer x1Var = this.mInternalPlayer;
            int c = x1Var != null ? x1Var.m2822c() : 0;
            if (this.isBuffering && (i == 3 || i == 4)) {
                notifyOnInfo(702, c);
                this.isBuffering = false;
            }
            if (this.isPreparing && i == 3) {
                notifyOnPrepared();
                this.isPreparing = false;
            }
            if (i == 2) {
                notifyOnInfo(701, c);
                this.isBuffering = true;
            } else if (i == 4) {
                notifyOnCompletion();
            }
        }
        this.isLastReportedPlayWhenReady = z;
        this.lastReportedPlaybackState = i;
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onPlaybackParametersChanged(PlaybackParameters m1Var) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onPlaybackParametersChanged(AnalyticsListener.C6072a aVar, PlaybackParameters m1Var) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    public void onPlaybackStateChanged(int i) {
        onPlayWhenReadyChanged(this.isLastReportedPlayWhenReady, i);
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onPlaybackStateChanged(AnalyticsListener.C6072a aVar, int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onPlaybackSuppressionReasonChanged(int i) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onPlaybackSuppressionReasonChanged(AnalyticsListener.C6072a aVar, int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onPlayerError(ExoPlaybackException r0Var) {
        notifyOnError(1, 1);
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onPlayerError(AnalyticsListener.C6072a aVar, ExoPlaybackException r0Var) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onPlayerReleased(AnalyticsListener.C6072a aVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    @Deprecated
    public void onPlayerStateChanged(AnalyticsListener.C6072a aVar, boolean z, int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    @Deprecated
    public void onPlayerStateChanged(boolean z, int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    @Deprecated
    public void onPositionDiscontinuity(int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    public void onPositionDiscontinuity(Player.C5754f fVar, Player.C5754f fVar2, int i) {
        notifyOnInfo(ON_POSITION_DISCOUNTINUITY, i);
        if (i == 1) {
            notifyOnSeekComplete();
        }
    }

    @Override // tencent.p710w4.AnalyticsListener
    @Deprecated
    public void onPositionDiscontinuity(AnalyticsListener.C6072a aVar, int i) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onPositionDiscontinuity(AnalyticsListener.C6072a aVar, Player.C5754f fVar, Player.C5754f fVar2, int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p805z6.VideoListener
    public void onRenderedFirstFrame() {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onRenderedFirstFrame(AnalyticsListener.C6072a aVar, Object obj, long j) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onRepeatModeChanged(int i) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onRepeatModeChanged(AnalyticsListener.C6072a aVar, int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    @Deprecated
    public void onSeekProcessed() {
    }

    @Override // tencent.p710w4.AnalyticsListener
    @Deprecated
    public void onSeekProcessed(AnalyticsListener.C6072a aVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    @Deprecated
    public void onSeekStarted(AnalyticsListener.C6072a aVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onShuffleModeChanged(AnalyticsListener.C6072a aVar, boolean z) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onShuffleModeEnabledChanged(boolean z) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onSkipSilenceEnabledChanged(AnalyticsListener.C6072a aVar, boolean z) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p741x4.AudioListener
    public void onSkipSilenceEnabledChanged(boolean z) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onStaticMetadataChanged(List<Metadata> list) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onStaticMetadataChanged(AnalyticsListener.C6072a aVar, List<Metadata> list) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p805z6.VideoListener
    public void onSurfaceSizeChanged(int i, int i2) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onSurfaceSizeChanged(AnalyticsListener.C6072a aVar, int i, int i2) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onTimelineChanged(Timeline z1Var, int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    @Deprecated
    public void onTimelineChanged(Timeline z1Var, Object obj, int i) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onTimelineChanged(AnalyticsListener.C6072a aVar, int i) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onTracksChanged(AnalyticsListener.C6072a aVar, TrackGroupArray r0Var, TrackSelectionArray kVar) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    public void onTracksChanged(TrackGroupArray r0Var, TrackSelectionArray kVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onUpstreamDiscarded(AnalyticsListener.C6072a aVar, MediaLoadData a0Var) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onVideoCodecError(AnalyticsListener.C6072a aVar, Exception exc) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    @Deprecated
    public void onVideoDecoderInitialized(AnalyticsListener.C6072a aVar, String str, long j) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onVideoDecoderInitialized(AnalyticsListener.C6072a aVar, String str, long j, long j2) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onVideoDecoderReleased(AnalyticsListener.C6072a aVar, String str) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onVideoDisabled(AnalyticsListener.C6072a aVar, DecoderCounters dVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onVideoEnabled(AnalyticsListener.C6072a aVar, DecoderCounters dVar) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onVideoFrameProcessingOffset(AnalyticsListener.C6072a aVar, long j, int i) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    @Deprecated
    public void onVideoInputFormatChanged(AnalyticsListener.C6072a aVar, Format y0Var) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onVideoInputFormatChanged(AnalyticsListener.C6072a aVar, Format y0Var, DecoderReuseEvaluation gVar) {
    }

    @Override // tencent.p805z6.VideoListener
    @Deprecated
    public void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    @Deprecated
    public void onVideoSizeChanged(AnalyticsListener.C6072a aVar, int i, int i2, int i3, float f) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onVideoSizeChanged(AnalyticsListener.C6072a aVar, VideoSize zVar) {
        int i = zVar.f27379a;
        float f = zVar.f27382d;
        this.mVideoWidth = (int) (i * f);
        int i2 = zVar.f27380b;
        this.mVideoHeight = i2;
        notifyOnVideoSizeChanged((int) (i * f), i2, 1, 1);
        int i3 = zVar.f27381c;
        if (i3 > 0) {
            notifyOnInfo(10001, i3);
        }
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p805z6.VideoListener
    public void onVideoSizeChanged(VideoSize zVar) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p741x4.AudioListener
    public void onVolumeChanged(float f) {
    }

    @Override // tencent.p710w4.AnalyticsListener
    public void onVolumeChanged(AnalyticsListener.C6072a aVar, float f) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void pause() {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null) {
            x1Var.mo2609g(false);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void prepareAsync() {
        if (this.mInternalPlayer == null) {
            prepareAsyncInternal();
            return;
        }
        throw new IllegalStateException("can't prepare a prepared player");
    }

    public void prepareAsyncInternal() {
        new Handler(Looper.myLooper()).post(new Runnable() { // from class: tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer.1
            @Override // java.lang.Runnable
            public void run() {
                IjkExo2MediaPlayer ijkExo2MediaPlayer = IjkExo2MediaPlayer.this;
                if (ijkExo2MediaPlayer.mTrackSelector == null) {
                    ijkExo2MediaPlayer.mTrackSelector = new DefaultTrackSelector(IjkExo2MediaPlayer.this.mAppContext);
                }
                IjkExo2MediaPlayer.this.mEventLogger = new EventLogger(IjkExo2MediaPlayer.this.mTrackSelector);
                IjkExo2MediaPlayer ijkExo2MediaPlayer2 = IjkExo2MediaPlayer.this;
                if (ijkExo2MediaPlayer2.mRendererFactory == null) {
                    ijkExo2MediaPlayer2.mRendererFactory = new DefaultRenderersFactory(ijkExo2MediaPlayer2.mAppContext);
                    IjkExo2MediaPlayer.this.mRendererFactory.f22005b = 2;
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer3 = IjkExo2MediaPlayer.this;
                if (ijkExo2MediaPlayer3.mLoadControl == null) {
                    ijkExo2MediaPlayer3.mLoadControl = new DefaultLoadControl();
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer4 = IjkExo2MediaPlayer.this;
                Context context = ijkExo2MediaPlayer4.mAppContext;
                SimpleExoPlayer.C5779b bVar = new SimpleExoPlayer.C5779b(context, ijkExo2MediaPlayer4.mRendererFactory, new DefaultTrackSelector(context), new DefaultMediaSourceFactory(new DefaultDataSourceFactory(context, (String) null, (TransferListener) null), new DefaultExtractorsFactory()), new DefaultLoadControl(), DefaultBandwidthMeter.m1865l(context), new AnalyticsCollector(AbstractC6953h.f26316a));
                Looper myLooper = Looper.myLooper();
                C5817h0.m2426r(!bVar.f22181q);
                bVar.f22173i = myLooper;
                MappingTrackSelector iVar = IjkExo2MediaPlayer.this.mTrackSelector;
                C5817h0.m2426r(!bVar.f22181q);
                bVar.f22168d = iVar;
                LoadControl c1Var = IjkExo2MediaPlayer.this.mLoadControl;
                C5817h0.m2426r(!bVar.f22181q);
                bVar.f22170f = c1Var;
                C5817h0.m2426r(!bVar.f22181q);
                bVar.f22181q = true;
                ijkExo2MediaPlayer4.mInternalPlayer = new SimpleExoPlayer(bVar);
                IjkExo2MediaPlayer ijkExo2MediaPlayer5 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer5.mInternalPlayer.mo2603j(ijkExo2MediaPlayer5);
                IjkExo2MediaPlayer ijkExo2MediaPlayer6 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer6.mInternalPlayer.m2628S(ijkExo2MediaPlayer6);
                IjkExo2MediaPlayer ijkExo2MediaPlayer7 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer7.mInternalPlayer.mo2603j(ijkExo2MediaPlayer7.mEventLogger);
                IjkExo2MediaPlayer ijkExo2MediaPlayer8 = IjkExo2MediaPlayer.this;
                PlaybackParameters m1Var = ijkExo2MediaPlayer8.mSpeedPlaybackParameters;
                if (m1Var != null) {
                    SimpleExoPlayer x1Var = ijkExo2MediaPlayer8.mInternalPlayer;
                    x1Var.m2604i0();
                    x1Var.f22143e.mo2615d(m1Var);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer9 = IjkExo2MediaPlayer.this;
                if (ijkExo2MediaPlayer9.isLooping) {
                    ijkExo2MediaPlayer9.mInternalPlayer.mo2645A(2);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer10 = IjkExo2MediaPlayer.this;
                Surface surface = ijkExo2MediaPlayer10.mSurface;
                if (surface != null) {
                    ijkExo2MediaPlayer10.mInternalPlayer.m2612e0(surface);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer11 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer11.mInternalPlayer.m2617b0(ijkExo2MediaPlayer11.mMediaSource);
                IjkExo2MediaPlayer.this.mInternalPlayer.mo2613e();
                IjkExo2MediaPlayer.this.mInternalPlayer.mo2609g(false);
            }
        });
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void release() {
        if (this.mInternalPlayer != null) {
            reset();
            this.mEventLogger = null;
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void reset() {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null) {
            x1Var.m2623X();
            this.mInternalPlayer = null;
        }
        ExoSourceManager exoSourceManager = this.mExoHelper;
        if (exoSourceManager != null) {
            exoSourceManager.release();
        }
        this.mSurface = null;
        this.mDataSource = null;
        this.mVideoWidth = 0;
        this.mVideoHeight = 0;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void seekTo(long j) {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null) {
            x1Var.mo2601l(x1Var.mo2632O(), j);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setAudioStreamType(int i) {
    }

    public void setCache(boolean z) {
        this.isCache = z;
    }

    public void setCacheDir(File file) {
        this.mCacheDir = file;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(Context context, Uri uri, Map<String, String> map) {
        if (map != null) {
            this.mHeaders.clear();
            this.mHeaders.putAll(map);
        }
        setDataSource(context, uri);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDisplay(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == null) {
            setSurface(null);
        } else {
            setSurface(surfaceHolder.getSurface());
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setKeepInBackground(boolean z) {
    }

    public void setLoadControl(LoadControl c1Var) {
        this.mLoadControl = c1Var;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLogEnabled(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLooping(boolean z) {
        this.isLooping = z;
    }

    public void setMediaSource(AbstractC7134d0 d0Var) {
        this.mMediaSource = d0Var;
    }

    public void setOverrideExtension(String str) {
        this.mOverrideExtension = str;
    }

    public void setPreview(boolean z) {
        this.isPreview = z;
    }

    public void setRendererFactory(DefaultRenderersFactory q0Var) {
        this.mRendererFactory = q0Var;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setScreenOnWhilePlaying(boolean z) {
    }

    public void setSeekParameter(SeekParameters w1Var) {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        x1Var.m2604i0();
        ExoPlayerImpl t0Var = x1Var.f22143e;
        Objects.requireNonNull(t0Var);
        if (w1Var == null) {
            w1Var = SeekParameters.f22124d;
        }
        if (!t0Var.f22046y.equals(w1Var)) {
            t0Var.f22046y = w1Var;
            ((SystemHandlerWrapper.C6956b) ((SystemHandlerWrapper) t0Var.f22029h.f22076g).m671c(5, w1Var)).m667b();
        }
    }

    public void setSpeed(float f, float f2) {
        PlaybackParameters m1Var = new PlaybackParameters(f, f2);
        this.mSpeedPlaybackParameters = m1Var;
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null) {
            x1Var.m2604i0();
            x1Var.f22143e.mo2615d(m1Var);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setSurface(Surface surface) {
        this.mSurface = surface;
        if (this.mInternalPlayer != null) {
            if (surface != null && !surface.isValid()) {
                this.mSurface = null;
            }
            this.mInternalPlayer.m2612e0(surface);
        }
    }

    public void setTrackSelector(MappingTrackSelector iVar) {
        this.mTrackSelector = iVar;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setVolume(float f, float f2) {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null) {
            x1Var.m2610f0((f + f2) / 2.0f);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setWakeMode(Context context, int i) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void start() {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null) {
            x1Var.mo2609g(true);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void stop() {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null) {
            x1Var.m2623X();
        }
    }

    public void stopPlayback() {
        this.mInternalPlayer.m2608g0(false);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(String str) {
        setDataSource(this.mAppContext, Uri.parse(str));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(Context context, Uri uri) {
        String uri2 = uri.toString();
        this.mDataSource = uri2;
        this.mMediaSource = this.mExoHelper.getMediaSource(uri2, this.isPreview, this.isCache, this.isLooping, this.mCacheDir, this.mOverrideExtension);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(FileDescriptor fileDescriptor) {
        throw new UnsupportedOperationException("no support");
    }
}
