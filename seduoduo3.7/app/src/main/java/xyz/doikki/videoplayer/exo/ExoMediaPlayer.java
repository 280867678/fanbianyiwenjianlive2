package xyz.doikki.videoplayer.exo;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.LoadControl;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.RenderersFactory;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.device.DeviceInfo;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.DefaultMediaSourceFactory;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.EventLogger;
import com.google.android.exoplayer2.video.VideoSize;
import java.util.List;
import java.util.Map;
import p013c.p017b.p018a.p019a.C0777V;
import p013c.p017b.p018a.p019a.p057q.VideoListener;
import xyz.doikki.videoplayer.player.AbstractPlayer;
import xyz.doikki.videoplayer.player.VideoViewManager;

/* loaded from: classes3.dex */
public class ExoMediaPlayer extends AbstractPlayer implements Player.Listener {
    public Context mAppContext;
    public SimpleExoPlayer mInternalPlayer;
    public boolean mIsPreparing;
    public LoadControl mLoadControl;
    public MediaSource mMediaSource;
    public ExoMediaSourceHelper mMediaSourceHelper;
    public RenderersFactory mRenderersFactory;
    public PlaybackParameters mSpeedPlaybackParameters;
    public TrackSelector mTrackSelector;

    public ExoMediaPlayer(Context context) {
        this.mAppContext = context.getApplicationContext();
        this.mMediaSourceHelper = ExoMediaSourceHelper.getInstance(context);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo22a() {
        p013c.p017b.p018a.p019a.Player.m36103a(this);
    }

    @Override // com.google.android.exoplayer2.audio.AudioListener
    /* renamed from: a */
    public /* synthetic */ void mo21a(float f) {
        C0777V.m36080a(this, f);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo20a(int i) {
        C0777V.m36079a((Player.Listener) this, i);
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    /* renamed from: a */
    public /* synthetic */ void mo19a(int i, int i2) {
        C0777V.m36078a(this, i, i2);
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo18a(int i, int i2, int i3, float f) {
        VideoListener.m35926a(this, i, i2, i3, f);
    }

    @Override // com.google.android.exoplayer2.device.DeviceListener
    /* renamed from: a */
    public /* synthetic */ void mo17a(int i, boolean z) {
        C0777V.m36077a(this, i, z);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo16a(@Nullable MediaItem mediaItem, int i) {
        C0777V.m36075a(this, mediaItem, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo15a(MediaMetadata mediaMetadata) {
        C0777V.m36074a(this, mediaMetadata);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo14a(Player.Commands commands) {
        C0777V.m36072a(this, commands);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo13a(Player player, Player.Events events) {
        C0777V.m36070a(this, player, events);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo12a(Timeline timeline, int i) {
        C0777V.m36069a(this, timeline, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo11a(Timeline timeline, @Nullable Object obj, int i) {
        p013c.p017b.p018a.p019a.Player.m36093a(this, timeline, obj, i);
    }

    @Override // com.google.android.exoplayer2.device.DeviceListener
    /* renamed from: a */
    public /* synthetic */ void mo10a(DeviceInfo deviceInfo) {
        C0777V.m36068a(this, deviceInfo);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo9a(List<Metadata> list) {
        C0777V.m36060b(this, list);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo8a(boolean z) {
        p013c.p017b.p018a.p019a.Player.m36084c(this, z);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo7a(boolean z, int i) {
        p013c.p017b.p018a.p019a.Player.m36086b(this, z, i);
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    /* renamed from: b */
    public /* synthetic */ void mo6b() {
        C0777V.m36081a(this);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    /* renamed from: b */
    public /* synthetic */ void mo5b(int i) {
        p013c.p017b.p018a.p019a.Player.m36085c(this, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: b */
    public /* synthetic */ void mo4b(boolean z) {
        C0777V.m36059b(this, z);
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public int getBufferedPercentage() {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer == null) {
            return 0;
        }
        return simpleExoPlayer.m30795A();
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public long getCurrentPosition() {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer == null) {
            return 0L;
        }
        return simpleExoPlayer.getCurrentPosition();
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public long getDuration() {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer == null) {
            return 0L;
        }
        return simpleExoPlayer.getDuration();
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public float getSpeed() {
        PlaybackParameters playbackParameters = this.mSpeedPlaybackParameters;
        if (playbackParameters != null) {
            return playbackParameters.f14191c;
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
        RenderersFactory renderersFactory = this.mRenderersFactory;
        if (renderersFactory == null) {
            renderersFactory = new DefaultRenderersFactory(context);
            this.mRenderersFactory = renderersFactory;
        }
        RenderersFactory renderersFactory2 = renderersFactory;
        TrackSelector trackSelector = this.mTrackSelector;
        if (trackSelector == null) {
            trackSelector = new DefaultTrackSelector(this.mAppContext);
            this.mTrackSelector = trackSelector;
        }
        TrackSelector trackSelector2 = trackSelector;
        DefaultMediaSourceFactory defaultMediaSourceFactory = new DefaultMediaSourceFactory(this.mAppContext);
        LoadControl loadControl = this.mLoadControl;
        if (loadControl == null) {
            loadControl = new DefaultLoadControl();
            this.mLoadControl = loadControl;
        }
        this.mInternalPlayer = new SimpleExoPlayer.Builder(context, renderersFactory2, trackSelector2, defaultMediaSourceFactory, loadControl, DefaultBandwidthMeter.m25986a(this.mAppContext), new AnalyticsCollector(Clock.f19436a)).m30132a();
        setOptions();
        if (VideoViewManager.getConfig().mIsEnableLog) {
            TrackSelector trackSelector3 = this.mTrackSelector;
            if (trackSelector3 instanceof MappingTrackSelector) {
                this.mInternalPlayer.m30200a((AnalyticsListener) new EventLogger((MappingTrackSelector) trackSelector3, "ExoPlayer"));
            }
        }
        this.mInternalPlayer.mo30182b((Player.Listener) this);
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public boolean isPlaying() {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer == null) {
            return false;
        }
        int playbackState = simpleExoPlayer.getPlaybackState();
        if (playbackState == 2 || playbackState == 3) {
            return this.mInternalPlayer.mo30139q();
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.text.TextOutput
    public /* synthetic */ void onCues(List<Cue> list) {
        C0777V.m36064a(this, list);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onIsLoadingChanged(boolean z) {
        C0777V.m36063a(this, z);
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataOutput
    public /* synthetic */ void onMetadata(Metadata metadata) {
        C0777V.m36067a(this, metadata);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        C0777V.m36062a(this, z, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        C0777V.m36073a(this, playbackParameters);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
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

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlayerError(ExoPlaybackException exoPlaybackException) {
        AbstractPlayer.PlayerEventListener playerEventListener = this.mPlayerEventListener;
        if (playerEventListener != null) {
            playerEventListener.onError();
        }
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        C0777V.m36071a(this, positionInfo, positionInfo2, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onRepeatModeChanged(int i) {
        C0777V.m36061b(this, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
        C0777V.m36058c(this, z);
    }

    @Override // com.google.android.exoplayer2.audio.AudioListener, com.google.android.exoplayer2.audio.AudioRendererEventListener
    public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        C0777V.m36057d(this, z);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        C0777V.m36066a(this, trackGroupArray, trackSelectionArray);
    }

    @Override // com.google.android.exoplayer2.video.VideoListener, com.google.android.exoplayer2.video.VideoRendererEventListener
    public void onVideoSizeChanged(VideoSize videoSize) {
        AbstractPlayer.PlayerEventListener playerEventListener = this.mPlayerEventListener;
        if (playerEventListener != null) {
            playerEventListener.onVideoSizeChanged(videoSize.f19765c, videoSize.f19766d);
            int i = videoSize.f19767e;
            if (i > 0) {
                this.mPlayerEventListener.onInfo(10001, i);
            }
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void pause() {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.mo30192a(false);
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void prepareAsync() {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null && this.mMediaSource != null) {
            PlaybackParameters playbackParameters = this.mSpeedPlaybackParameters;
            if (playbackParameters != null) {
                simpleExoPlayer.mo30216a(playbackParameters);
            }
            this.mIsPreparing = true;
            this.mInternalPlayer.m30196a(this.mMediaSource);
            this.mInternalPlayer.prepare();
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void release() {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.mo30214a((Player.Listener) this);
            this.mInternalPlayer.m30231P();
            this.mInternalPlayer = null;
        }
        this.mIsPreparing = false;
        this.mSpeedPlaybackParameters = null;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void reset() {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.m30789G();
            this.mInternalPlayer.m30786z();
            this.mInternalPlayer.m30220a((Surface) null);
            this.mIsPreparing = false;
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void seekTo(long j) {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.m30788a(j);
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

    public void setLoadControl(LoadControl loadControl) {
        this.mLoadControl = loadControl;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setLooping(boolean z) {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.setRepeatMode(z ? 2 : 0);
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setOptions() {
        this.mInternalPlayer.mo30192a(true);
    }

    public void setRenderersFactory(RenderersFactory renderersFactory) {
        this.mRenderersFactory = renderersFactory;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setSpeed(float f) {
        PlaybackParameters playbackParameters = new PlaybackParameters(f);
        this.mSpeedPlaybackParameters = playbackParameters;
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.mo30216a(playbackParameters);
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setSurface(Surface surface) {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.m30220a(surface);
        }
    }

    public void setTrackSelector(TrackSelector trackSelector) {
        this.mTrackSelector = trackSelector;
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void setVolume(float f, float f2) {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.m30225a((f + f2) / 2.0f);
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void start() {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.mo30192a(true);
        }
    }

    @Override // xyz.doikki.videoplayer.player.AbstractPlayer
    public void stop() {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.m30789G();
        }
    }
}
