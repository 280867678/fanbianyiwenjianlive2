package com.cxw.comment.video;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.annotation.NonNull;
import com.cxw.comment.video.JZMediaHlsExo;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.upstream.DefaultAllocator;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.util.C1452h3;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.o000;
import com.google.android.exoplayer2.util.o000O00;
import com.google.android.exoplayer2.util.o000O0o;
import com.google.android.exoplayer2.video.VideoListener;

/* loaded from: classes3.dex */
public class JZMediaHlsExo extends o000 implements Player.EventListener, VideoListener {
    public Runnable callback;
    public long previousSeek = 0;
    public SimpleExoPlayer simpleExoPlayer;

    /* loaded from: classes3.dex */
    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        public /* synthetic */ void OooO00o(int i) {
            JZMediaHlsExo.this.jzvd.setBufferProgress(i);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (JZMediaHlsExo.this.simpleExoPlayer != null) {
                final int bufferedPercentage = JZMediaHlsExo.this.simpleExoPlayer.getBufferedPercentage();
                JZMediaHlsExo.this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.m2
                    @Override // java.lang.Runnable
                    public final void run() {
                        JZMediaHlsExo.OooO0O0.this.OooO00o(bufferedPercentage);
                    }
                });
                if (bufferedPercentage < 100) {
                    JZMediaHlsExo jZMediaHlsExo = JZMediaHlsExo.this;
                    jZMediaHlsExo.handler.postDelayed(jZMediaHlsExo.callback, 300L);
                    return;
                }
                JZMediaHlsExo jZMediaHlsExo2 = JZMediaHlsExo.this;
                jZMediaHlsExo2.handler.removeCallbacks(jZMediaHlsExo2.callback);
            }
        }
    }

    public JZMediaHlsExo(o000O00 o000o00) {
        super(o000o00);
    }

    public static /* synthetic */ void OooO0o(SimpleExoPlayer simpleExoPlayer, HandlerThread handlerThread) {
        simpleExoPlayer.release();
        handlerThread.quit();
    }

    public /* synthetic */ void OooO00o() {
        this.jzvd.onError(1000, 1000);
    }

    public /* synthetic */ void OooO0O0(int i, boolean z) {
        if (i == 2) {
            this.jzvd.onStatePreparingPlaying();
            this.handler.post(this.callback);
        } else if (i != 3) {
            if (i == 4) {
                this.jzvd.onCompletion();
            }
        } else if (z) {
            this.jzvd.onStatePlaying();
        }
    }

    public /* synthetic */ void OooO0OO() {
        this.jzvd.onSeekComplete();
    }

    public /* synthetic */ void OooO0Oo(int i, int i2) {
        this.jzvd.onVideoSizeChanged(i, i2);
    }

    public /* synthetic */ void OooO0o0(Context context) {
        SurfaceTexture surfaceTexture;
        DefaultTrackSelector defaultTrackSelector = new DefaultTrackSelector(context, new AdaptiveTrackSelection.Factory());
        this.simpleExoPlayer = new SimpleExoPlayer.Builder(context, new DefaultRenderersFactory(context)).setTrackSelector(defaultTrackSelector).setLoadControl(new DefaultLoadControl.Builder().setAllocator(new DefaultAllocator(true, 65536)).setBufferDurationsMs(360000, 600000, 1000, 5000).setPrioritizeTimeOverSizeThresholds(false).setTargetBufferBytes(-1).createDefaultLoadControl()).setBandwidthMeter(new DefaultBandwidthMeter.Builder(context).build()).build();
        String obj = this.jzvd.jzDataSource.OooO0Oo().toString();
        HlsMediaSource.Factory factory = new HlsMediaSource.Factory(new DefaultDataSourceFactory(context, Util.getUserAgent(context, "hv")));
        factory.setPlaylistParserFactory(new C1452h3());
        factory.setUseSessionKeys(true);
        HlsMediaSource createMediaSource = factory.createMediaSource(Uri.parse(obj));
        this.simpleExoPlayer.addVideoListener(this);
        this.simpleExoPlayer.addListener(this);
        if (this.jzvd.jzDataSource.OooO0o0) {
            this.simpleExoPlayer.setRepeatMode(1);
        } else {
            this.simpleExoPlayer.setRepeatMode(0);
        }
        this.simpleExoPlayer.prepare(createMediaSource);
        this.simpleExoPlayer.setPlayWhenReady(true);
        this.callback = new OooO0O0();
        o000O0o o000o0o = this.jzvd.textureView;
        if (o000o0o != null && (surfaceTexture = o000o0o.getSurfaceTexture()) != null) {
            this.simpleExoPlayer.setVideoSurface(new Surface(surfaceTexture));
        }
    }

    @Override // com.google.android.exoplayer2.util.o000
    public long getCurrentPosition() {
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayer;
        if (simpleExoPlayer != null) {
            return simpleExoPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.google.android.exoplayer2.util.o000
    public long getDuration() {
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayer;
        if (simpleExoPlayer != null) {
            return simpleExoPlayer.getDuration();
        }
        return 0L;
    }

    @Override // com.google.android.exoplayer2.util.o000
    public boolean isPlaying() {
        return this.simpleExoPlayer.getPlayWhenReady();
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onIsPlayingChanged(boolean z) {
        com.google.android.exoplayer2.util.Player.$default$onIsPlayingChanged(this, z);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onLoadingChanged(boolean z) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlaybackParametersChanged(@NonNull PlaybackParameters playbackParameters) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
        com.google.android.exoplayer2.util.Player.$default$onPlaybackSuppressionReasonChanged(this, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlayerError(@NonNull ExoPlaybackException exoPlaybackException) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.k2
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaHlsExo.this.OooO00o();
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlayerStateChanged(final boolean z, final int i) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.g2
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaHlsExo.this.OooO0O0(i, z);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPositionDiscontinuity(int i) {
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    public void onRenderedFirstFrame() {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onRepeatModeChanged(int i) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onSeekProcessed() {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.i2
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaHlsExo.this.OooO0OO();
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onShuffleModeEnabledChanged(boolean z) {
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    public /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
        com.google.android.exoplayer2.util.VideoListener.$default$onSurfaceSizeChanged(this, i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        SurfaceTexture surfaceTexture2 = o000.SAVED_SURFACE;
        if (surfaceTexture2 == null) {
            o000.SAVED_SURFACE = surfaceTexture;
            prepare();
            return;
        }
        this.jzvd.textureView.setSurfaceTexture(surfaceTexture2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onTimelineChanged(Timeline timeline, int i) {
        onTimelineChanged(timeline, r3.getWindowCount() == 1 ? timeline.getWindow(0, new Timeline.Window()).manifest : null, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onTimelineChanged(@NonNull Timeline timeline, @NonNull Object obj, int i) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onTracksChanged(@NonNull TrackGroupArray trackGroupArray, @NonNull TrackSelectionArray trackSelectionArray) {
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    public void onVideoSizeChanged(final int i, final int i2, int i3, float f) {
        this.handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.j2
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaHlsExo.this.OooO0Oo(i, i2);
            }
        });
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void pause() {
        this.simpleExoPlayer.setPlayWhenReady(false);
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void prepare() {
        final Context context = this.jzvd.getContext();
        release();
        HandlerThread handlerThread = new HandlerThread(o000O00.TAG);
        this.mMediaHandlerThread = handlerThread;
        handlerThread.start();
        this.mMediaHandler = new Handler(context.getMainLooper());
        this.handler = new Handler();
        this.mMediaHandler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.h2
            @Override // java.lang.Runnable
            public final void run() {
                JZMediaHlsExo.this.OooO0o0(context);
            }
        });
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void release() {
        final HandlerThread handlerThread;
        final SimpleExoPlayer simpleExoPlayer;
        Handler handler = this.mMediaHandler;
        if (handler != null && (handlerThread = this.mMediaHandlerThread) != null && (simpleExoPlayer = this.simpleExoPlayer) != null) {
            o000.SAVED_SURFACE = null;
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.util.l2
                @Override // java.lang.Runnable
                public final void run() {
                    JZMediaHlsExo.OooO0o(SimpleExoPlayer.this, handlerThread);
                }
            });
            this.simpleExoPlayer = null;
        }
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void seekTo(long j) {
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayer;
        if (simpleExoPlayer != null && j != this.previousSeek) {
            if (j >= simpleExoPlayer.getBufferedPosition()) {
                this.jzvd.onStatePreparingPlaying();
            }
            this.simpleExoPlayer.seekTo(j);
            this.previousSeek = j;
            this.jzvd.seekToInAdvance = j;
        }
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void setSpeed(float f) {
        this.simpleExoPlayer.setPlaybackParameters(new PlaybackParameters(f, 1.0f));
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void setSurface(Surface surface) {
        SimpleExoPlayer simpleExoPlayer = this.simpleExoPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.setVideoSurface(surface);
        }
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void setVolume(float f, float f2) {
        this.simpleExoPlayer.setVolume(f);
        this.simpleExoPlayer.setVolume(f2);
    }

    @Override // com.google.android.exoplayer2.util.o000
    public void start() {
        this.simpleExoPlayer.setPlayWhenReady(true);
    }
}
