package tv.danmaku.ijk.media.exo2;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import p067e.p170j.p171a.p172a.DefaultLoadControl;
import p067e.p170j.p171a.p172a.DefaultRenderersFactory;
import p067e.p170j.p171a.p172a.ExoPlayerFactory;
import p067e.p170j.p171a.p172a.PlaybackParameters;
import p067e.p170j.p171a.p172a.Player;
import p067e.p170j.p171a.p172a.SimpleExoPlayer;
import p067e.p170j.p171a.p172a.Timeline;
import p067e.p170j.p171a.p172a.p173h0.AbstractC4358c;
import p067e.p170j.p171a.p172a.p173h0.AnalyticsListener;
import p067e.p170j.p171a.p172a.p175j0.DecoderCounters;
import p067e.p170j.p171a.p172a.p196r0.MediaSource;
import p067e.p170j.p171a.p172a.p196r0.MediaSourceEventListener;
import p067e.p170j.p171a.p172a.p214t0.TrackSelectionArray;
import tv.danmaku.ijk.media.exo2.demo.EventLogger;
import tv.danmaku.ijk.media.player.AbstractMediaPlayer;
import tv.danmaku.ijk.media.player.MediaInfo;
import tv.danmaku.ijk.media.player.misc.IjkTrackInfo;

/* loaded from: classes2.dex */
public class IjkExo2MediaPlayer extends AbstractMediaPlayer implements Player.AbstractC4632b, AbstractC4358c {
    public static int ON_POSITION_DISCOUNTINUITY = 2702;
    public static final String TAG = "IjkExo2MediaPlayer";
    public boolean isLastReportedPlayWhenReady;
    public Context mAppContext;
    public File mCacheDir;
    public String mDataSource;
    public EventLogger mEventLogger;
    public ExoSourceManager mExoHelper;
    public SimpleExoPlayer mInternalPlayer;
    public MediaSource mMediaSource;
    public String mOverrideExtension;
    public PlaybackParameters mSpeedPlaybackParameters;
    public Surface mSurface;
    public DefaultTrackSelector mTrackSelector;
    public int mVideoHeight;
    public int mVideoWidth;
    public DefaultRenderersFactory rendererFactory;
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
            for (int i = 0; i < this.mInternalPlayer.m8769y(); i++) {
                if (this.mInternalPlayer.mo6396a(i) == 2) {
                    return i;
                }
            }
        }
        return 0;
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    /* renamed from: a */
    public /* synthetic */ void mo15a(AbstractC4358c.C4359a aVar) {
        AnalyticsListener.m8695b(this, aVar);
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    /* renamed from: a */
    public /* synthetic */ void mo14a(AbstractC4358c.C4359a aVar, float f) {
        AnalyticsListener.m8697a(this, aVar, f);
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    /* renamed from: a */
    public /* synthetic */ void mo13a(AbstractC4358c.C4359a aVar, int i, int i2) {
        AnalyticsListener.m8696a(this, aVar, i, i2);
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    /* renamed from: b */
    public /* synthetic */ void mo12b(AbstractC4358c.C4359a aVar) {
        AnalyticsListener.m8698a(this, aVar);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getAudioSessionId() {
        return this.audioSessionId;
    }

    public int getBufferedPercentage() {
        SimpleExoPlayer f0Var = this.mInternalPlayer;
        if (f0Var == null) {
            return 0;
        }
        return f0Var.m8832a();
    }

    public File getCacheDir() {
        return this.mCacheDir;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getCurrentPosition() {
        SimpleExoPlayer f0Var = this.mInternalPlayer;
        if (f0Var == null) {
            return 0L;
        }
        return f0Var.getCurrentPosition();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public String getDataSource() {
        return this.mDataSource;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getDuration() {
        SimpleExoPlayer f0Var = this.mInternalPlayer;
        if (f0Var == null) {
            return 0L;
        }
        return f0Var.getDuration();
    }

    public ExoSourceManager getExoHelper() {
        return this.mExoHelper;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public MediaInfo getMediaInfo() {
        return null;
    }

    public MediaSource getMediaSource() {
        return this.mMediaSource;
    }

    public String getOverrideExtension() {
        return this.mOverrideExtension;
    }

    public float getSpeed() {
        return this.mInternalPlayer.mo6392b().f16113a;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public IjkTrackInfo[] getTrackInfo() {
        return null;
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
        SimpleExoPlayer f0Var = this.mInternalPlayer;
        if (f0Var == null) {
            return false;
        }
        int playbackState = f0Var.getPlaybackState();
        if (playbackState == 2 || playbackState == 3) {
            return this.mInternalPlayer.mo6386e();
        }
        return false;
    }

    public boolean isPreview() {
        return this.isPreview;
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onAudioSessionId(AbstractC4358c.C4359a aVar, int i) {
        this.audioSessionId = i;
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onAudioUnderrun(AbstractC4358c.C4359a aVar, int i, long j, long j2) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onBandwidthEstimate(AbstractC4358c.C4359a aVar, int i, long j, long j2) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onDecoderDisabled(AbstractC4358c.C4359a aVar, int i, DecoderCounters dVar) {
        this.audioSessionId = 0;
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onDecoderEnabled(AbstractC4358c.C4359a aVar, int i, DecoderCounters dVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onDecoderInitialized(AbstractC4358c.C4359a aVar, int i, String str, long j) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onDecoderInputFormatChanged(AbstractC4358c.C4359a aVar, int i, Format format) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onDownstreamFormatChanged(AbstractC4358c.C4359a aVar, MediaSourceEventListener.C4486c cVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onDrmKeysLoaded(AbstractC4358c.C4359a aVar) {
    }

    public void onDrmKeysRemoved(AbstractC4358c.C4359a aVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onDrmKeysRestored(AbstractC4358c.C4359a aVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onDrmSessionManagerError(AbstractC4358c.C4359a aVar, Exception exc) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onDroppedVideoFrames(AbstractC4358c.C4359a aVar, int i, long j) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onLoadCanceled(AbstractC4358c.C4359a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onLoadCompleted(AbstractC4358c.C4359a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onLoadError(AbstractC4358c.C4359a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar, IOException iOException, boolean z) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onLoadStarted(AbstractC4358c.C4359a aVar, MediaSourceEventListener.C4485b bVar, MediaSourceEventListener.C4486c cVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onLoadingChanged(AbstractC4358c.C4359a aVar, boolean z) {
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onLoadingChanged(boolean z) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onMediaPeriodCreated(AbstractC4358c.C4359a aVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onMediaPeriodReleased(AbstractC4358c.C4359a aVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onMetadata(AbstractC4358c.C4359a aVar, Metadata metadata) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onPlaybackParametersChanged(AbstractC4358c.C4359a aVar, PlaybackParameters uVar) {
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onPlaybackParametersChanged(PlaybackParameters uVar) {
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onPlayerError(ExoPlaybackException exoPlaybackException) {
        notifyOnError(1, 1);
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onPlayerError(AbstractC4358c.C4359a aVar, ExoPlaybackException exoPlaybackException) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onPlayerStateChanged(AbstractC4358c.C4359a aVar, boolean z, int i) {
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onPlayerStateChanged(boolean z, int i) {
        if (!(this.isLastReportedPlayWhenReady == z && this.lastReportedPlaybackState == i)) {
            if (this.isBuffering && (i == 3 || i == 4)) {
                notifyOnInfo(702, this.mInternalPlayer.m8832a());
                this.isBuffering = false;
            }
            if (this.isPreparing && i == 3) {
                notifyOnPrepared();
                this.isPreparing = false;
            }
            if (i == 2) {
                notifyOnInfo(701, this.mInternalPlayer.m8832a());
                this.isBuffering = true;
            } else if (i != 3 && i == 4) {
                notifyOnCompletion();
            }
        }
        this.isLastReportedPlayWhenReady = z;
        this.lastReportedPlaybackState = i;
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onPositionDiscontinuity(int i) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onPositionDiscontinuity(AbstractC4358c.C4359a aVar, int i) {
        notifyOnInfo(ON_POSITION_DISCOUNTINUITY, i);
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onReadingStarted(AbstractC4358c.C4359a aVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onRenderedFirstFrame(AbstractC4358c.C4359a aVar, Surface surface) {
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onRepeatModeChanged(int i) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onRepeatModeChanged(AbstractC4358c.C4359a aVar, int i) {
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onSeekProcessed() {
        notifyOnSeekComplete();
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onSeekProcessed(AbstractC4358c.C4359a aVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onSeekStarted(AbstractC4358c.C4359a aVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onShuffleModeChanged(AbstractC4358c.C4359a aVar, boolean z) {
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onShuffleModeEnabledChanged(boolean z) {
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onTimelineChanged(Timeline g0Var, Object obj, int i) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onTimelineChanged(AbstractC4358c.C4359a aVar, int i) {
    }

    @Override // p067e.p170j.p171a.p172a.Player.AbstractC4632b
    public void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onTracksChanged(AbstractC4358c.C4359a aVar, TrackGroupArray trackGroupArray, TrackSelectionArray gVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onUpstreamDiscarded(AbstractC4358c.C4359a aVar, MediaSourceEventListener.C4486c cVar) {
    }

    @Override // p067e.p170j.p171a.p172a.p173h0.AbstractC4358c
    public void onVideoSizeChanged(AbstractC4358c.C4359a aVar, int i, int i2, int i3, float f) {
        this.mVideoWidth = i;
        this.mVideoHeight = i2;
        notifyOnVideoSizeChanged(i, i2, 1, 1);
        if (i3 > 0) {
            notifyOnInfo(10001, i3);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void pause() throws IllegalStateException {
        SimpleExoPlayer f0Var = this.mInternalPlayer;
        if (f0Var != null) {
            f0Var.mo6388c(false);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void prepareAsync() throws IllegalStateException {
        if (this.mInternalPlayer == null) {
            prepareAsyncInternal();
            return;
        }
        throw new IllegalStateException("can't prepare a prepared player");
    }

    public void prepareAsyncInternal() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer.1
            @Override // java.lang.Runnable
            public void run() {
                IjkExo2MediaPlayer.this.mTrackSelector = new DefaultTrackSelector();
                IjkExo2MediaPlayer ijkExo2MediaPlayer = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer.mEventLogger = new EventLogger(ijkExo2MediaPlayer.mTrackSelector);
                IjkExo2MediaPlayer ijkExo2MediaPlayer2 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer2.rendererFactory = new DefaultRenderersFactory(ijkExo2MediaPlayer2.mAppContext, 2);
                DefaultLoadControl gVar = new DefaultLoadControl();
                IjkExo2MediaPlayer ijkExo2MediaPlayer3 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer3.mInternalPlayer = ExoPlayerFactory.m8492a(ijkExo2MediaPlayer3.mAppContext, ijkExo2MediaPlayer3.rendererFactory, ijkExo2MediaPlayer3.mTrackSelector, gVar, null, Looper.getMainLooper());
                IjkExo2MediaPlayer ijkExo2MediaPlayer4 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer4.mInternalPlayer.mo6394a((Player.AbstractC4632b) ijkExo2MediaPlayer4);
                IjkExo2MediaPlayer ijkExo2MediaPlayer5 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer5.mInternalPlayer.m8786a((AbstractC4358c) ijkExo2MediaPlayer5);
                IjkExo2MediaPlayer ijkExo2MediaPlayer6 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer6.mInternalPlayer.mo6394a((Player.AbstractC4632b) ijkExo2MediaPlayer6.mEventLogger);
                IjkExo2MediaPlayer ijkExo2MediaPlayer7 = IjkExo2MediaPlayer.this;
                PlaybackParameters uVar = ijkExo2MediaPlayer7.mSpeedPlaybackParameters;
                if (uVar != null) {
                    ijkExo2MediaPlayer7.mInternalPlayer.m8782a(uVar);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer8 = IjkExo2MediaPlayer.this;
                Surface surface = ijkExo2MediaPlayer8.mSurface;
                if (surface != null) {
                    ijkExo2MediaPlayer8.mInternalPlayer.mo6367a(surface);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer9 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer9.mInternalPlayer.m8784a(ijkExo2MediaPlayer9.mMediaSource);
                IjkExo2MediaPlayer.this.mInternalPlayer.mo6388c(false);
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
        SimpleExoPlayer f0Var = this.mInternalPlayer;
        if (f0Var != null) {
            f0Var.m8768z();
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
    public void seekTo(long j) throws IllegalStateException {
        SimpleExoPlayer f0Var = this.mInternalPlayer;
        if (f0Var != null) {
            f0Var.m8831a(j);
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

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLogEnabled(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLooping(boolean z) {
        this.isLooping = z;
    }

    public void setMediaSource(MediaSource zVar) {
        this.mMediaSource = zVar;
    }

    public void setOverrideExtension(String str) {
        this.mOverrideExtension = str;
    }

    public void setPreview(boolean z) {
        this.isPreview = z;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setScreenOnWhilePlaying(boolean z) {
    }

    public void setSpeed(@Size(min = 0) float f, @Size(min = 0) float f2) {
        PlaybackParameters uVar = new PlaybackParameters(f, f2);
        this.mSpeedPlaybackParameters = uVar;
        SimpleExoPlayer f0Var = this.mInternalPlayer;
        if (f0Var != null) {
            f0Var.m8782a(uVar);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setSurface(Surface surface) {
        this.mSurface = surface;
        if (this.mInternalPlayer != null) {
            if (surface != null && !surface.isValid()) {
                this.mSurface = null;
            }
            this.mInternalPlayer.mo6367a(surface);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setVolume(float f, float f2) {
        SimpleExoPlayer f0Var = this.mInternalPlayer;
        if (f0Var != null) {
            f0Var.m8798a((f + f2) / 2.0f);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setWakeMode(Context context, int i) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void start() throws IllegalStateException {
        SimpleExoPlayer f0Var = this.mInternalPlayer;
        if (f0Var != null) {
            f0Var.mo6388c(true);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void stop() throws IllegalStateException {
        SimpleExoPlayer f0Var = this.mInternalPlayer;
        if (f0Var != null) {
            f0Var.m8768z();
        }
    }

    public void stopPlayback() {
        this.mInternalPlayer.m8828x();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(String str) {
        setDataSource(this.mAppContext, Uri.parse(str));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(Context context, Uri uri) {
        this.mDataSource = uri.toString();
        this.mMediaSource = this.mExoHelper.getMediaSource(this.mDataSource, this.isPreview, this.isCache, this.isLooping, this.mCacheDir, this.mOverrideExtension);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(FileDescriptor fileDescriptor) {
        throw new UnsupportedOperationException("no support");
    }
}
