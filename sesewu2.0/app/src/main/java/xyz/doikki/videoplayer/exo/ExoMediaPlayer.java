package xyz.doikki.videoplayer.exo;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.util.List;
import java.util.Map;
import tencent.p025a5.DeviceInfo;
import tencent.p120d5.DefaultExtractorsFactory;
import tencent.p340k6.Cue;
import tencent.p525q5.Metadata;
import tencent.p650u6.DefaultTrackSelector;
import tencent.p650u6.MappingTrackSelector;
import tencent.p650u6.TrackSelectionArray;
import tencent.p650u6.TrackSelector;
import tencent.p679v4.DefaultLoadControl;
import tencent.p679v4.DefaultRenderersFactory;
import tencent.p679v4.ExoPlaybackException;
import tencent.p679v4.LoadControl;
import tencent.p679v4.MediaItem;
import tencent.p679v4.MediaMetadata;
import tencent.p679v4.PlaybackParameters;
import tencent.p679v4.Player;
import tencent.p679v4.RenderersFactory;
import tencent.p679v4.SimpleExoPlayer;
import tencent.p679v4.Timeline;
import tencent.p681v6.C5817h0;
import tencent.p710w4.AnalyticsCollector;
import tencent.p712w6.DefaultBandwidthMeter;
import tencent.p712w6.DefaultDataSourceFactory;
import tencent.p712w6.TransferListener;
import tencent.p741x4.AudioAttributes;
import tencent.p774y6.AbstractC6953h;
import tencent.p774y6.EventLogger;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.DefaultMediaSourceFactory;
import tencent.p804z5.TrackGroupArray;
import tencent.p805z6.VideoSize;
import xyz.doikki.videoplayer.player.AbstractPlayer;
import xyz.doikki.videoplayer.player.VideoViewManager;

/* loaded from: classes.dex */
public class ExoMediaPlayer extends AbstractPlayer implements Player.AbstractC5753e {
    public Context mAppContext;
    public SimpleExoPlayer mInternalPlayer;
    private boolean mIsPreparing;
    private LoadControl mLoadControl;
    public AbstractC7134d0 mMediaSource;
    public ExoMediaSourceHelper mMediaSourceHelper;
    private RenderersFactory mRenderersFactory;
    private PlaybackParameters mSpeedPlaybackParameters;
    private TrackSelector mTrackSelector;

    public ExoMediaPlayer(Context context) {
        this.mAppContext = context.getApplicationContext();
        this.mMediaSourceHelper = ExoMediaSourceHelper.getInstance(context);
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public int getBufferedPercentage() {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var == null) {
            return 0;
        }
        return x1Var.m2822c();
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public long getCurrentPosition() {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var == null) {
            return 0L;
        }
        return x1Var.getCurrentPosition();
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public long getDuration() {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var == null) {
            return 0L;
        }
        return x1Var.getDuration();
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public float getSpeed() {
        PlaybackParameters m1Var = this.mSpeedPlaybackParameters;
        if (m1Var != null) {
            return m1Var.f21943a;
        }
        return 1.0f;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public long getTcpSpeed() {
        return 0L;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void initPlayer() {
        Context context = this.mAppContext;
        RenderersFactory v1Var = this.mRenderersFactory;
        if (v1Var == null) {
            v1Var = new DefaultRenderersFactory(context);
            this.mRenderersFactory = v1Var;
        }
        RenderersFactory v1Var2 = v1Var;
        TrackSelector mVar = this.mTrackSelector;
        if (mVar == null) {
            mVar = new DefaultTrackSelector(this.mAppContext);
            this.mTrackSelector = mVar;
        }
        TrackSelector mVar2 = mVar;
        DefaultMediaSourceFactory tVar = new DefaultMediaSourceFactory(new DefaultDataSourceFactory(this.mAppContext, (String) null, (TransferListener) null), new DefaultExtractorsFactory());
        LoadControl c1Var = this.mLoadControl;
        if (c1Var == null) {
            c1Var = new DefaultLoadControl();
            this.mLoadControl = c1Var;
        }
        SimpleExoPlayer.C5779b bVar = new SimpleExoPlayer.C5779b(context, v1Var2, mVar2, tVar, c1Var, DefaultBandwidthMeter.m1865l(this.mAppContext), new AnalyticsCollector(AbstractC6953h.f26316a));
        C5817h0.m2426r(!bVar.f22181q);
        bVar.f22181q = true;
        this.mInternalPlayer = new SimpleExoPlayer(bVar);
        setOptions();
        if (VideoViewManager.getConfig().mIsEnableLog && (this.mTrackSelector instanceof MappingTrackSelector)) {
            this.mInternalPlayer.m2628S(new EventLogger((MappingTrackSelector) this.mTrackSelector, "ExoPlayer"));
        }
        this.mInternalPlayer.mo2603j(this);
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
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

    public void onAudioAttributesChanged(AudioAttributes oVar) {
    }

    public void onAudioSessionIdChanged(int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onAvailableCommandsChanged(Player.C5749b bVar) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p340k6.TextOutput
    public void onCues(List<Cue> list) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p025a5.DeviceListener
    public void onDeviceInfoChanged(DeviceInfo aVar) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p025a5.DeviceListener
    public void onDeviceVolumeChanged(int i, boolean z) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onEvents(Player o1Var, Player.C5752d dVar) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onIsLoadingChanged(boolean z) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onIsPlayingChanged(boolean z) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    @Deprecated
    public void onLoadingChanged(boolean z) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onMediaItemTransition(MediaItem d1Var, int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onMediaMetadataChanged(MediaMetadata e1Var) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p525q5.MetadataOutput
    public void onMetadata(Metadata aVar) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    public void onPlayWhenReadyChanged(boolean z, int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onPlaybackParametersChanged(PlaybackParameters m1Var) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    public void onPlaybackStateChanged(int i) {
        AbstractPlayer.PlayerEventListener playerEventListener = this.mPlayerEventListener;
        if (playerEventListener != null) {
            if (this.mIsPreparing) {
                if (i == 3) {
                    playerEventListener.onPrepared();
                    this.mPlayerEventListener.onInfo(3, 0);
                    this.mIsPreparing = false;
                }
            } else if (i == 2) {
                playerEventListener.onInfo(701, getBufferedPercentage());
            } else if (i == 3) {
                playerEventListener.onInfo(702, getBufferedPercentage());
            } else if (i == 4) {
                playerEventListener.onCompletion();
            }
        }
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onPlaybackSuppressionReasonChanged(int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onPlayerError(ExoPlaybackException r0Var) {
        AbstractPlayer.PlayerEventListener playerEventListener = this.mPlayerEventListener;
        if (playerEventListener != null) {
            playerEventListener.onError();
        }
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
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p805z6.VideoListener
    public void onRenderedFirstFrame() {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onRepeatModeChanged(int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    @Deprecated
    public void onSeekProcessed() {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onShuffleModeEnabledChanged(boolean z) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p741x4.AudioListener
    public void onSkipSilenceEnabledChanged(boolean z) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onStaticMetadataChanged(List<Metadata> list) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p805z6.VideoListener
    public void onSurfaceSizeChanged(int i, int i2) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p679v4.Player.AbstractC5751c
    public void onTimelineChanged(Timeline z1Var, int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    @Deprecated
    public void onTimelineChanged(Timeline z1Var, Object obj, int i) {
    }

    @Override // tencent.p679v4.Player.AbstractC5751c
    public void onTracksChanged(TrackGroupArray r0Var, TrackSelectionArray kVar) {
    }

    @Override // tencent.p805z6.VideoListener
    @Deprecated
    public void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p805z6.VideoListener
    public void onVideoSizeChanged(VideoSize zVar) {
        AbstractPlayer.PlayerEventListener playerEventListener = this.mPlayerEventListener;
        if (playerEventListener != null) {
            playerEventListener.onVideoSizeChanged(zVar.f27379a, zVar.f27380b);
            int i = zVar.f27381c;
            if (i > 0) {
                this.mPlayerEventListener.onInfo(10001, i);
            }
        }
    }

    @Override // tencent.p679v4.Player.AbstractC5753e, tencent.p741x4.AudioListener
    public void onVolumeChanged(float f) {
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void pause() {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null) {
            x1Var.mo2609g(false);
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void prepareAsync() {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null && this.mMediaSource != null) {
            PlaybackParameters m1Var = this.mSpeedPlaybackParameters;
            if (m1Var != null) {
                x1Var.mo2615d(m1Var);
            }
            this.mIsPreparing = true;
            this.mInternalPlayer.m2617b0(this.mMediaSource);
            this.mInternalPlayer.mo2613e();
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void release() {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null) {
            x1Var.mo2591x(this);
            this.mInternalPlayer.m2623X();
            this.mInternalPlayer = null;
        }
        this.mIsPreparing = false;
        this.mSpeedPlaybackParameters = null;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void reset() {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null) {
            x1Var.m2608g0(false);
            this.mInternalPlayer.m2622Y(0, Integer.MAX_VALUE);
            this.mInternalPlayer.m2612e0(null);
            this.mIsPreparing = false;
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void seekTo(long j) {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null) {
            x1Var.mo2601l(x1Var.mo2632O(), j);
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setDataSource(AssetFileDescriptor assetFileDescriptor) {
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setDataSource(String str, Map<String, String> map) {
        this.mMediaSource = this.mMediaSourceHelper.getMediaSource(str, map);
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setDisplay(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == null) {
            setSurface(null);
        } else {
            setSurface(surfaceHolder.getSurface());
        }
    }

    public void setLoadControl(LoadControl c1Var) {
        this.mLoadControl = c1Var;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setLooping(boolean z) {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null) {
            x1Var.mo2645A(z ? 2 : 0);
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setOptions() {
        this.mInternalPlayer.mo2609g(true);
    }

    public void setRenderersFactory(RenderersFactory v1Var) {
        this.mRenderersFactory = v1Var;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setSpeed(float f) {
        PlaybackParameters m1Var = new PlaybackParameters(f, 1.0f);
        this.mSpeedPlaybackParameters = m1Var;
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null) {
            x1Var.m2604i0();
            x1Var.f22143e.mo2615d(m1Var);
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setSurface(Surface surface) {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null) {
            x1Var.m2612e0(surface);
        }
    }

    public void setTrackSelector(TrackSelector mVar) {
        this.mTrackSelector = mVar;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setVolume(float f, float f2) {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null) {
            x1Var.m2610f0((f + f2) / 2.0f);
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void start() {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null) {
            x1Var.mo2609g(true);
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void stop() {
        SimpleExoPlayer x1Var = this.mInternalPlayer;
        if (x1Var != null) {
            x1Var.m2608g0(false);
        }
    }
}
