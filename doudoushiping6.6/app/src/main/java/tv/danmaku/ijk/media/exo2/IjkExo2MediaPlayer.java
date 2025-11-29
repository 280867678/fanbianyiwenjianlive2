package tv.danmaku.ijk.media.exo2;

import android.content.Context;
import android.net.NetworkInfo;
import android.net.Uri;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.AbstractC6873x;
import com.google.android.exoplayer2.C5955ae;
import com.google.android.exoplayer2.C6236f;
import com.google.android.exoplayer2.C6240h;
import com.google.android.exoplayer2.C6246j;
import com.google.android.exoplayer2.C6849v;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.AbstractC6065d;
import com.google.android.exoplayer2.drm.C6077h;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.p192a.AbstractC5948b;
import com.google.android.exoplayer2.p194c.C6032d;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.google.android.exoplayer2.trackselection.C6689g;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.upstream.C6788l;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import tv.danmaku.ijk.media.exo2.demo.EventLogger;
import tv.danmaku.ijk.media.player.AbstractMediaPlayer;
import tv.danmaku.ijk.media.player.MediaInfo;
import tv.danmaku.ijk.media.player.misc.IjkTrackInfo;

/* loaded from: classes.dex */
public class IjkExo2MediaPlayer extends AbstractMediaPlayer implements AbstractC5948b, AbstractC6873x.AbstractC6876c {
    public static int ON_POSITION_DISCOUNTINUITY = 2702;
    private static final String TAG = "IjkExo2MediaPlayer";
    protected boolean isLastReportedPlayWhenReady;
    protected Context mAppContext;
    protected File mCacheDir;
    protected String mDataSource;
    protected EventLogger mEventLogger;
    protected ExoSourceManager mExoHelper;
    protected C5955ae mInternalPlayer;
    protected AbstractC6541s mMediaSource;
    protected C6849v mSpeedPlaybackParameters;
    protected Surface mSurface;
    protected DefaultTrackSelector mTrackSelector;
    protected int mVideoHeight;
    protected int mVideoWidth;
    protected C6240h rendererFactory;
    protected Map<String, String> mHeaders = new HashMap();
    protected boolean isPreparing = true;
    protected boolean isBuffering = false;
    protected boolean isLooping = false;
    protected boolean isPreview = false;
    protected boolean isCache = false;
    protected int audioSessionId = 0;
    protected int lastReportedPlaybackState = 1;

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public MediaInfo getMediaInfo() {
        return null;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public IjkTrackInfo[] getTrackInfo() {
        return null;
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
    public boolean isPlayable() {
        return true;
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onAudioUnderrun(AbstractC5948b.C5949a aVar, int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onBandwidthEstimate(AbstractC5948b.C5949a aVar, int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDecoderEnabled(AbstractC5948b.C5949a aVar, int i, C6032d dVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDecoderInitialized(AbstractC5948b.C5949a aVar, int i, String str, long j) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDecoderInputFormatChanged(AbstractC5948b.C5949a aVar, int i, Format format) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDownstreamFormatChanged(AbstractC5948b.C5949a aVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDrmKeysLoaded(AbstractC5948b.C5949a aVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDrmKeysRemoved(AbstractC5948b.C5949a aVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDrmKeysRestored(AbstractC5948b.C5949a aVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDrmSessionManagerError(AbstractC5948b.C5949a aVar, Exception exc) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDroppedVideoFrames(AbstractC5948b.C5949a aVar, int i, long j) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onLoadCanceled(AbstractC5948b.C5949a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onLoadCompleted(AbstractC5948b.C5949a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onLoadError(AbstractC5948b.C5949a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar, IOException iOException, boolean z) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onLoadStarted(AbstractC5948b.C5949a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onLoadingChanged(AbstractC5948b.C5949a aVar, boolean z) {
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onLoadingChanged(boolean z) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onMediaPeriodCreated(AbstractC5948b.C5949a aVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onMediaPeriodReleased(AbstractC5948b.C5949a aVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onMetadata(AbstractC5948b.C5949a aVar, Metadata metadata) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onNetworkTypeChanged(AbstractC5948b.C5949a aVar, NetworkInfo networkInfo) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onPlaybackParametersChanged(AbstractC5948b.C5949a aVar, C6849v vVar) {
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onPlaybackParametersChanged(C6849v vVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onPlayerError(AbstractC5948b.C5949a aVar, ExoPlaybackException exoPlaybackException) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onPlayerStateChanged(AbstractC5948b.C5949a aVar, boolean z, int i) {
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onPositionDiscontinuity(int i) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onReadingStarted(AbstractC5948b.C5949a aVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onRenderedFirstFrame(AbstractC5948b.C5949a aVar, Surface surface) {
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onRepeatModeChanged(int i) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onRepeatModeChanged(AbstractC5948b.C5949a aVar, int i) {
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onSeekProcessed() {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onSeekProcessed(AbstractC5948b.C5949a aVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onSeekStarted(AbstractC5948b.C5949a aVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onShuffleModeChanged(AbstractC5948b.C5949a aVar, boolean z) {
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onShuffleModeEnabledChanged(boolean z) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onTimelineChanged(AbstractC5948b.C5949a aVar, int i) {
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onTimelineChanged(AbstractC5959af afVar, Object obj, int i) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onTracksChanged(AbstractC5948b.C5949a aVar, TrackGroupArray trackGroupArray, C6689g gVar) {
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onTracksChanged(TrackGroupArray trackGroupArray, C6689g gVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onUpstreamDiscarded(AbstractC5948b.C5949a aVar, AbstractC6568t.C6581c cVar) {
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onViewportSizeChange(AbstractC5948b.C5949a aVar, int i, int i2) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setAudioStreamType(int i) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setKeepInBackground(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLogEnabled(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setScreenOnWhilePlaying(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setWakeMode(Context context, int i) {
    }

    public IjkExo2MediaPlayer(Context context) {
        this.mAppContext = context.getApplicationContext();
        this.mExoHelper = ExoSourceManager.newInstance(context, this.mHeaders);
    }

    private int getVideoRendererIndex() {
        if (this.mInternalPlayer != null) {
            for (int i = 0; i < this.mInternalPlayer.mo47436C(); i++) {
                if (this.mInternalPlayer.mo47420c(i) == 2) {
                    return i;
                }
            }
        }
        return 0;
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
    public void setSurface(Surface surface) {
        this.mSurface = surface;
        if (this.mInternalPlayer != null) {
            if (surface != null && !surface.isValid()) {
                this.mSurface = null;
            }
            this.mInternalPlayer.mo47390a(surface);
        }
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
    public void setDataSource(String str) {
        setDataSource(this.mAppContext, Uri.parse(str));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(Context context, Uri uri) {
        this.mDataSource = uri.toString();
        this.mMediaSource = this.mExoHelper.getMediaSource(this.mDataSource, this.isPreview, this.isCache, this.isLooping, this.mCacheDir);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(FileDescriptor fileDescriptor) {
        throw new UnsupportedOperationException("no support");
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public String getDataSource() {
        return this.mDataSource;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void prepareAsync() throws IllegalStateException {
        if (this.mInternalPlayer == null) {
            this.mTrackSelector = new DefaultTrackSelector(new C6676a.C6677a(new C6788l()));
            this.mEventLogger = new EventLogger(this.mTrackSelector);
            this.rendererFactory = new C6240h(this.mAppContext, 2);
            this.mInternalPlayer = C6246j.m50118a(this.rendererFactory, this.mTrackSelector, new C6236f(), (AbstractC6065d<C6077h>) null);
            this.mInternalPlayer.mo47427a((AbstractC6873x.AbstractC6876c) this);
            this.mInternalPlayer.m51063a((AbstractC5948b) this);
            this.mInternalPlayer.mo47427a((AbstractC6873x.AbstractC6876c) this.mEventLogger);
            C6849v vVar = this.mSpeedPlaybackParameters;
            if (vVar != null) {
                this.mInternalPlayer.mo47428a(vVar);
            }
            Surface surface = this.mSurface;
            if (surface != null) {
                this.mInternalPlayer.mo47390a(surface);
            }
            this.mInternalPlayer.mo50110a(this.mMediaSource);
            this.mInternalPlayer.mo47426a(false);
            return;
        }
        throw new IllegalStateException("can't prepare a prepared player");
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void start() throws IllegalStateException {
        C5955ae aeVar = this.mInternalPlayer;
        if (aeVar != null) {
            aeVar.mo47426a(true);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void stop() throws IllegalStateException {
        C5955ae aeVar = this.mInternalPlayer;
        if (aeVar != null) {
            aeVar.mo47408n();
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void pause() throws IllegalStateException {
        C5955ae aeVar = this.mInternalPlayer;
        if (aeVar != null) {
            aeVar.mo47426a(false);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoHeight() {
        return this.mVideoHeight;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isPlaying() {
        C5955ae aeVar = this.mInternalPlayer;
        if (aeVar == null) {
            return false;
        }
        int d = aeVar.mo47418d();
        if (d == 2 || d == 3) {
            return this.mInternalPlayer.mo47416f();
        }
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void seekTo(long j) throws IllegalStateException {
        C5955ae aeVar = this.mInternalPlayer;
        if (aeVar != null) {
            aeVar.mo47429a(j);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getCurrentPosition() {
        C5955ae aeVar = this.mInternalPlayer;
        if (aeVar == null) {
            return 0L;
        }
        return aeVar.mo47402t();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getDuration() {
        C5955ae aeVar = this.mInternalPlayer;
        if (aeVar == null) {
            return 0L;
        }
        return aeVar.mo47403s();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void reset() {
        C5955ae aeVar = this.mInternalPlayer;
        if (aeVar != null) {
            aeVar.mo47408n();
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
    public void setLooping(boolean z) {
        this.isLooping = z;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isLooping() {
        return this.isLooping;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setVolume(float f, float f2) {
        C5955ae aeVar = this.mInternalPlayer;
        if (aeVar != null) {
            aeVar.m51066a((f + f2) / 2.0f);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getAudioSessionId() {
        return this.audioSessionId;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void release() {
        if (this.mInternalPlayer != null) {
            reset();
            this.mEventLogger = null;
        }
    }

    public void stopPlayback() {
        this.mInternalPlayer.mo47409m();
    }

    public void setPreview(boolean z) {
        this.isPreview = z;
    }

    public boolean isPreview() {
        return this.isPreview;
    }

    public boolean isCache() {
        return this.isCache;
    }

    public void setCache(boolean z) {
        this.isCache = z;
    }

    public File getCacheDir() {
        return this.mCacheDir;
    }

    public void setCacheDir(File file) {
        this.mCacheDir = file;
    }

    public AbstractC6541s getMediaSource() {
        return this.mMediaSource;
    }

    public void setMediaSource(AbstractC6541s sVar) {
        this.mMediaSource = sVar;
    }

    public ExoSourceManager getExoHelper() {
        return this.mExoHelper;
    }

    public void setSpeed(float f, float f2) {
        C6849v vVar = new C6849v(f, f2);
        this.mSpeedPlaybackParameters = vVar;
        C5955ae aeVar = this.mInternalPlayer;
        if (aeVar != null) {
            aeVar.mo47428a(vVar);
        }
    }

    public float getSpeed() {
        return this.mInternalPlayer.mo47411k().f22667b;
    }

    public int getBufferedPercentage() {
        C5955ae aeVar = this.mInternalPlayer;
        if (aeVar == null) {
            return 0;
        }
        return aeVar.mo47400v();
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onPlayerStateChanged(boolean z, int i) {
        if (!(this.isLastReportedPlayWhenReady == z && this.lastReportedPlaybackState == i)) {
            if (this.isBuffering && (i == 3 || i == 4)) {
                notifyOnInfo(702, this.mInternalPlayer.mo47400v());
                this.isBuffering = false;
            }
            if (this.isPreparing && i == 3) {
                notifyOnPrepared();
                this.isPreparing = false;
            }
            if (i == 2) {
                notifyOnInfo(701, this.mInternalPlayer.mo47400v());
                this.isBuffering = true;
            } else if (i != 3 && i == 4) {
                notifyOnCompletion();
            }
        }
        this.isLastReportedPlayWhenReady = z;
        this.lastReportedPlaybackState = i;
    }

    @Override // com.google.android.exoplayer2.AbstractC6873x.AbstractC6876c
    public void onPlayerError(ExoPlaybackException exoPlaybackException) {
        notifyOnError(1, 1);
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onPositionDiscontinuity(AbstractC5948b.C5949a aVar, int i) {
        notifyOnInfo(ON_POSITION_DISCOUNTINUITY, i);
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onDecoderDisabled(AbstractC5948b.C5949a aVar, int i, C6032d dVar) {
        this.audioSessionId = 0;
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onAudioSessionId(AbstractC5948b.C5949a aVar, int i) {
        this.audioSessionId = i;
    }

    @Override // com.google.android.exoplayer2.p192a.AbstractC5948b
    public void onVideoSizeChanged(AbstractC5948b.C5949a aVar, int i, int i2, int i3, float f) {
        this.mVideoWidth = i;
        this.mVideoHeight = i2;
        notifyOnVideoSizeChanged(i, i2, 1, 1);
        if (i3 > 0) {
            notifyOnInfo(10001, i3);
        }
    }
}
