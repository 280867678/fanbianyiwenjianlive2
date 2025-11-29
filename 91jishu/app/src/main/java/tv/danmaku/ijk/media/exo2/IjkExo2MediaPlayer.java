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
import p063c.p118i.p119a.p120a.AbstractC2201m1;
import p063c.p118i.p119a.p120a.AbstractC2539y1;
import p063c.p118i.p119a.p120a.AbstractC2544z0;
import p063c.p118i.p119a.p120a.C1603a1;
import p063c.p118i.p119a.p120a.C2066j1;
import p063c.p118i.p119a.p120a.C2194l1;
import p063c.p118i.p119a.p120a.C2200m0;
import p063c.p118i.p119a.p120a.C2396o0;
import p063c.p118i.p119a.p120a.C2432p0;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2524v1;
import p063c.p118i.p119a.p120a.C2527w1;
import p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1;
import p063c.p118i.p119a.p120a.p121b2.C1632e1;
import p063c.p118i.p119a.p120a.p122c2.C1714n;
import p063c.p118i.p119a.p120a.p124e2.C1764d;
import p063c.p118i.p119a.p120a.p124e2.C1768g;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.C2207a0;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p151m2.C2297w;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2421j;
import p063c.p118i.p119a.p120a.p164o2.C2405f;
import p063c.p118i.p119a.p120a.p164o2.C2424l;
import tv.danmaku.ijk.media.exo2.demo.EventLogger;
import tv.danmaku.ijk.media.player.AbstractMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.MediaInfo;
import tv.danmaku.ijk.media.player.misc.IjkTrackInfo;

/* loaded from: classes2.dex */
public class IjkExo2MediaPlayer extends AbstractMediaPlayer implements AbstractC2201m1.AbstractC2202a, AbstractC1635f1 {
    public static int ON_POSITION_DISCOUNTINUITY = 2702;
    private static final String TAG = "IjkExo2MediaPlayer";
    protected boolean isLastReportedPlayWhenReady;
    protected Context mAppContext;
    protected File mCacheDir;
    protected String mDataSource;
    protected EventLogger mEventLogger;
    protected ExoSourceManager mExoHelper;
    protected C2527w1 mInternalPlayer;
    protected AbstractC2544z0 mLoadControl;
    protected AbstractC2216e0 mMediaSource;
    private String mOverrideExtension;
    protected C2396o0 mRendererFactory;
    protected C2066j1 mSpeedPlaybackParameters;
    protected Surface mSurface;
    protected AbstractC2421j mTrackSelector;
    protected int mVideoHeight;
    protected int mVideoWidth;
    protected Map<String, String> mHeaders = new HashMap();
    protected boolean isPreparing = true;
    protected boolean isBuffering = false;
    protected boolean isLooping = false;
    protected boolean isPreview = false;
    protected boolean isCache = false;
    protected int audioSessionId = 0;
    protected int lastReportedPlaybackState = 1;

    public IjkExo2MediaPlayer(Context context) {
        this.mAppContext = context.getApplicationContext();
        this.mExoHelper = ExoSourceManager.newInstance(context, this.mHeaders);
    }

    private int getVideoRendererIndex() {
        if (this.mInternalPlayer != null) {
            for (int i = 0; i < this.mInternalPlayer.m16954M0(); i++) {
                if (this.mInternalPlayer.mo16933X(i) == 2) {
                    return i;
                }
            }
        }
        return 0;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getAudioSessionId() {
        return this.audioSessionId;
    }

    public int getBufferedPercentage() {
        C2527w1 c2527w1 = this.mInternalPlayer;
        if (c2527w1 == null) {
            return 0;
        }
        return c2527w1.m19791a0();
    }

    public File getCacheDir() {
        return this.mCacheDir;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getCurrentPosition() {
        C2527w1 c2527w1 = this.mInternalPlayer;
        if (c2527w1 == null) {
            return 0L;
        }
        return c2527w1.getCurrentPosition();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public String getDataSource() {
        return this.mDataSource;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getDuration() {
        C2527w1 c2527w1 = this.mInternalPlayer;
        if (c2527w1 == null) {
            return 0L;
        }
        return c2527w1.getDuration();
    }

    public ExoSourceManager getExoHelper() {
        return this.mExoHelper;
    }

    public AbstractC2544z0 getLoadControl() {
        return this.mLoadControl;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public MediaInfo getMediaInfo() {
        return null;
    }

    public AbstractC2216e0 getMediaSource() {
        return this.mMediaSource;
    }

    public String getOverrideExtension() {
        return this.mOverrideExtension;
    }

    public C2396o0 getRendererFactory() {
        return this.mRendererFactory;
    }

    public float getSpeed() {
        return this.mInternalPlayer.mo16923c().f9037b;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: getTrackInfo */
    public IjkTrackInfo[] mo26656getTrackInfo() {
        return null;
    }

    public AbstractC2421j getTrackSelector() {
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
        C2527w1 c2527w1 = this.mInternalPlayer;
        if (c2527w1 == null) {
            return false;
        }
        int mo16966G = c2527w1.mo16966G();
        if (mo16966G != 2 && mo16966G != 3) {
            return false;
        }
        return this.mInternalPlayer.mo16911j();
    }

    public boolean isPreview() {
        return this.isPreview;
    }

    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(AbstractC1635f1.C1636a c1636a, C1714n c1714n) {
        C1632e1.m20241a(this, c1636a, c1714n);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onAudioDecoderInitialized(AbstractC1635f1.C1636a c1636a, String str, long j) {
        C1632e1.m20240b(this, c1636a, str, j);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onAudioDecoderReleased(AbstractC1635f1.C1636a c1636a, String str) {
        C1632e1.m20239c(this, c1636a, str);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onAudioDisabled(AbstractC1635f1.C1636a c1636a, C1764d c1764d) {
        C1632e1.m20238d(this, c1636a, c1764d);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onAudioEnabled(AbstractC1635f1.C1636a c1636a, C1764d c1764d) {
        C1632e1.m20237e(this, c1636a, c1764d);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    @Deprecated
    public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(AbstractC1635f1.C1636a c1636a, C2521v0 c2521v0) {
        C1632e1.m20236f(this, c1636a, c2521v0);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(AbstractC1635f1.C1636a c1636a, C2521v0 c2521v0, C1768g c1768g) {
        C1632e1.m20235g(this, c1636a, c2521v0, c1768g);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onAudioPositionAdvancing(AbstractC1635f1.C1636a c1636a, long j) {
        C1632e1.m20234h(this, c1636a, j);
    }

    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(AbstractC1635f1.C1636a c1636a, int i) {
        C1632e1.m20233i(this, c1636a, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onAudioSinkError(AbstractC1635f1.C1636a c1636a, Exception exc) {
        C1632e1.m20232j(this, c1636a, exc);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onAudioUnderrun(AbstractC1635f1.C1636a c1636a, int i, long j, long j2) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onBandwidthEstimate(AbstractC1635f1.C1636a c1636a, int i, long j, long j2) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onDecoderDisabled(AbstractC1635f1.C1636a c1636a, int i, C1764d c1764d) {
        this.audioSessionId = 0;
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onDecoderEnabled(AbstractC1635f1.C1636a c1636a, int i, C1764d c1764d) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onDecoderInitialized(AbstractC1635f1.C1636a c1636a, int i, String str, long j) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onDecoderInputFormatChanged(AbstractC1635f1.C1636a c1636a, int i, C2521v0 c2521v0) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onDownstreamFormatChanged(AbstractC1635f1.C1636a c1636a, C2207a0 c2207a0) {
        C1632e1.m20231k(this, c1636a, c2207a0);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onDrmKeysLoaded(AbstractC1635f1.C1636a c1636a) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onDrmKeysRemoved(AbstractC1635f1.C1636a c1636a) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onDrmKeysRestored(AbstractC1635f1.C1636a c1636a) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onDrmSessionAcquired(AbstractC1635f1.C1636a c1636a) {
        C1632e1.m20230l(this, c1636a);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onDrmSessionManagerError(AbstractC1635f1.C1636a c1636a, Exception exc) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onDrmSessionReleased(AbstractC1635f1.C1636a c1636a) {
        C1632e1.m20229m(this, c1636a);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onDroppedVideoFrames(AbstractC1635f1.C1636a c1636a, int i, long j) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onEvents(AbstractC2201m1 abstractC2201m1, AbstractC1635f1.C1637b c1637b) {
        C1632e1.m20228n(this, abstractC2201m1, c1637b);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* bridge */ /* synthetic */ void onEvents(AbstractC2201m1 abstractC2201m1, AbstractC2201m1.C2203b c2203b) {
        C2194l1.m18510a(this, abstractC2201m1, c2203b);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
    public /* bridge */ /* synthetic */ void mo12x285eed75(boolean z) {
        C2194l1.m18509b(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    /* renamed from: onExperimentalSleepingForOffloadChanged */
    public /* bridge */ /* synthetic */ void mo11x87d9a236(boolean z) {
        C2194l1.m18508c(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(AbstractC1635f1.C1636a c1636a, boolean z) {
        C1632e1.m20227o(this, c1636a, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
        C2194l1.m18507d(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onIsPlayingChanged(AbstractC1635f1.C1636a c1636a, boolean z) {
        C1632e1.m20226p(this, c1636a, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
        C2194l1.m18506e(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onLoadCanceled(AbstractC1635f1.C1636a c1636a, C2297w c2297w, C2207a0 c2207a0) {
        C1632e1.m20225q(this, c1636a, c2297w, c2207a0);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onLoadCompleted(AbstractC1635f1.C1636a c1636a, C2297w c2297w, C2207a0 c2207a0) {
        C1632e1.m20224r(this, c1636a, c2297w, c2207a0);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onLoadError(AbstractC1635f1.C1636a c1636a, C2297w c2297w, C2207a0 c2207a0, IOException iOException, boolean z) {
        C1632e1.m20223s(this, c1636a, c2297w, c2207a0, iOException, z);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onLoadStarted(AbstractC1635f1.C1636a c1636a, C2297w c2297w, C2207a0 c2207a0) {
        C1632e1.m20222t(this, c1636a, c2297w, c2207a0);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onLoadingChanged(AbstractC1635f1.C1636a c1636a, boolean z) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onLoadingChanged(boolean z) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* bridge */ /* synthetic */ void onMediaItemTransition(C1603a1 c1603a1, int i) {
        C2194l1.m18504g(this, c1603a1, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onMediaItemTransition(AbstractC1635f1.C1636a c1636a, C1603a1 c1603a1, int i) {
        C1632e1.m20221u(this, c1636a, c1603a1, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onMetadata(AbstractC1635f1.C1636a c1636a, C2110a c2110a) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(AbstractC1635f1.C1636a c1636a, boolean z, int i) {
        C1632e1.m20220v(this, c1636a, z, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        C2194l1.m18503h(this, z, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onPlaybackParametersChanged(AbstractC1635f1.C1636a c1636a, C2066j1 c2066j1) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onPlaybackParametersChanged(C2066j1 c2066j1) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i) {
        C2194l1.m18501j(this, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onPlaybackStateChanged(AbstractC1635f1.C1636a c1636a, int i) {
        C1632e1.m20219w(this, c1636a, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    /* renamed from: onPlaybackSuppressionReasonChanged */
    public /* bridge */ /* synthetic */ void mo10x54c8497(int i) {
        C2194l1.m18500k(this, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    /* renamed from: onPlaybackSuppressionReasonChanged */
    public /* bridge */ /* synthetic */ void mo13x54c8497(AbstractC1635f1.C1636a c1636a, int i) {
        C1632e1.m20218x(this, c1636a, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onPlayerError(AbstractC1635f1.C1636a c1636a, C2432p0 c2432p0) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onPlayerError(C2432p0 c2432p0) {
        notifyOnError(1, 1);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onPlayerReleased(AbstractC1635f1.C1636a c1636a) {
        C1632e1.m20217y(this, c1636a);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onPlayerStateChanged(AbstractC1635f1.C1636a c1636a, boolean z, int i) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onPlayerStateChanged(boolean z, int i) {
        if (this.isLastReportedPlayWhenReady != z || this.lastReportedPlaybackState != i) {
            C2527w1 c2527w1 = this.mInternalPlayer;
            int m19791a0 = c2527w1 != null ? c2527w1.m19791a0() : 0;
            if (this.isBuffering && (i == 3 || i == 4)) {
                notifyOnInfo(IMediaPlayer.MEDIA_INFO_BUFFERING_END, m19791a0);
                this.isBuffering = false;
            }
            if (this.isPreparing && i == 3) {
                notifyOnPrepared();
                this.isPreparing = false;
            }
            if (i == 2) {
                notifyOnInfo(IMediaPlayer.MEDIA_INFO_BUFFERING_START, m19791a0);
                this.isBuffering = true;
            } else if (i == 4) {
                notifyOnCompletion();
            }
        }
        this.isLastReportedPlayWhenReady = z;
        this.lastReportedPlaybackState = i;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onPositionDiscontinuity(int i) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onPositionDiscontinuity(AbstractC1635f1.C1636a c1636a, int i) {
        notifyOnInfo(ON_POSITION_DISCOUNTINUITY, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onRenderedFirstFrame(AbstractC1635f1.C1636a c1636a, Surface surface) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onRepeatModeChanged(int i) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onRepeatModeChanged(AbstractC1635f1.C1636a c1636a, int i) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onSeekProcessed() {
        notifyOnSeekComplete();
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onSeekProcessed(AbstractC1635f1.C1636a c1636a) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onSeekStarted(AbstractC1635f1.C1636a c1636a) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onShuffleModeChanged(AbstractC1635f1.C1636a c1636a, boolean z) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onShuffleModeEnabledChanged(boolean z) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(AbstractC1635f1.C1636a c1636a, boolean z) {
        C1632e1.m20216z(this, c1636a, z);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onStaticMetadataChanged(AbstractC1635f1.C1636a c1636a, List<C2110a> list) {
        C1632e1.m20252A(this, c1636a, list);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* bridge */ /* synthetic */ void onStaticMetadataChanged(List<C2110a> list) {
        C2194l1.m18493r(this, list);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(AbstractC1635f1.C1636a c1636a, int i, int i2) {
        C1632e1.m20251B(this, c1636a, i, i2);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onTimelineChanged(AbstractC1635f1.C1636a c1636a, int i) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public /* bridge */ /* synthetic */ void onTimelineChanged(AbstractC2539y1 abstractC2539y1, int i) {
        C2194l1.m18492s(this, abstractC2539y1, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onTimelineChanged(AbstractC2539y1 abstractC2539y1, Object obj, int i) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onTracksChanged(AbstractC1635f1.C1636a c1636a, C2265s0 c2265s0, C2424l c2424l) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
    public void onTracksChanged(C2265s0 c2265s0, C2424l c2424l) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onUpstreamDiscarded(AbstractC1635f1.C1636a c1636a, C2207a0 c2207a0) {
        C1632e1.m20250C(this, c1636a, c2207a0);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(AbstractC1635f1.C1636a c1636a, String str, long j) {
        C1632e1.m20249D(this, c1636a, str, j);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onVideoDecoderReleased(AbstractC1635f1.C1636a c1636a, String str) {
        C1632e1.m20248E(this, c1636a, str);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onVideoDisabled(AbstractC1635f1.C1636a c1636a, C1764d c1764d) {
        C1632e1.m20247F(this, c1636a, c1764d);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onVideoEnabled(AbstractC1635f1.C1636a c1636a, C1764d c1764d) {
        C1632e1.m20246G(this, c1636a, c1764d);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onVideoFrameProcessingOffset(AbstractC1635f1.C1636a c1636a, long j, int i) {
        C1632e1.m20245H(this, c1636a, j, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    @Deprecated
    public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(AbstractC1635f1.C1636a c1636a, C2521v0 c2521v0) {
        C1632e1.m20244I(this, c1636a, c2521v0);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(AbstractC1635f1.C1636a c1636a, C2521v0 c2521v0, C1768g c1768g) {
        C1632e1.m20243J(this, c1636a, c2521v0, c1768g);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public void onVideoSizeChanged(AbstractC1635f1.C1636a c1636a, int i, int i2, int i3, float f) {
        int i4 = (int) (i * f);
        this.mVideoWidth = i4;
        this.mVideoHeight = i2;
        notifyOnVideoSizeChanged(i4, i2, 1, 1);
        if (i3 > 0) {
            notifyOnInfo(10001, i3);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1
    public /* bridge */ /* synthetic */ void onVolumeChanged(AbstractC1635f1.C1636a c1636a, float f) {
        C1632e1.m20242K(this, c1636a, f);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void pause() {
        C2527w1 c2527w1 = this.mInternalPlayer;
        if (c2527w1 == null) {
            return;
        }
        c2527w1.mo16975B(false);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void prepareAsync() {
        if (this.mInternalPlayer == null) {
            prepareAsyncInternal();
            return;
        }
        throw new IllegalStateException("can't prepare a prepared player");
    }

    protected void prepareAsyncInternal() {
        new Handler(Looper.myLooper()).post(new Runnable() { // from class: tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer.1
            {
                IjkExo2MediaPlayer.this = this;
            }

            @Override // java.lang.Runnable
            public void run() {
                IjkExo2MediaPlayer ijkExo2MediaPlayer = IjkExo2MediaPlayer.this;
                if (ijkExo2MediaPlayer.mTrackSelector == null) {
                    ijkExo2MediaPlayer.mTrackSelector = new C2405f(IjkExo2MediaPlayer.this.mAppContext);
                }
                IjkExo2MediaPlayer.this.mEventLogger = new EventLogger(IjkExo2MediaPlayer.this.mTrackSelector);
                IjkExo2MediaPlayer ijkExo2MediaPlayer2 = IjkExo2MediaPlayer.this;
                if (ijkExo2MediaPlayer2.mRendererFactory == null) {
                    ijkExo2MediaPlayer2.mRendererFactory = new C2396o0(ijkExo2MediaPlayer2.mAppContext);
                    IjkExo2MediaPlayer.this.mRendererFactory.m17777i(2);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer3 = IjkExo2MediaPlayer.this;
                if (ijkExo2MediaPlayer3.mLoadControl == null) {
                    ijkExo2MediaPlayer3.mLoadControl = new C2200m0();
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer4 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer4.mInternalPlayer = new C2527w1.C2529b(ijkExo2MediaPlayer4.mAppContext, ijkExo2MediaPlayer4.mRendererFactory).m16854y(Looper.myLooper()).m16853z(IjkExo2MediaPlayer.this.mTrackSelector).m16855x(IjkExo2MediaPlayer.this.mLoadControl).m16856w();
                IjkExo2MediaPlayer ijkExo2MediaPlayer5 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer5.mInternalPlayer.mo16892t(ijkExo2MediaPlayer5);
                IjkExo2MediaPlayer ijkExo2MediaPlayer6 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer6.mInternalPlayer.m16965G0(ijkExo2MediaPlayer6);
                IjkExo2MediaPlayer ijkExo2MediaPlayer7 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer7.mInternalPlayer.mo16892t(ijkExo2MediaPlayer7.mEventLogger);
                IjkExo2MediaPlayer ijkExo2MediaPlayer8 = IjkExo2MediaPlayer.this;
                C2066j1 c2066j1 = ijkExo2MediaPlayer8.mSpeedPlaybackParameters;
                if (c2066j1 != null) {
                    ijkExo2MediaPlayer8.mInternalPlayer.mo16921d(c2066j1);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer9 = IjkExo2MediaPlayer.this;
                Surface surface = ijkExo2MediaPlayer9.mSurface;
                if (surface != null) {
                    ijkExo2MediaPlayer9.mInternalPlayer.mo16927a(surface);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer10 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer10.mInternalPlayer.m16938U0(ijkExo2MediaPlayer10.mMediaSource);
                IjkExo2MediaPlayer.this.mInternalPlayer.mo16920e();
                IjkExo2MediaPlayer.this.mInternalPlayer.mo16975B(false);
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
        C2527w1 c2527w1 = this.mInternalPlayer;
        if (c2527w1 != null) {
            c2527w1.m16946Q0();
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
        C2527w1 c2527w1 = this.mInternalPlayer;
        if (c2527w1 == null) {
            return;
        }
        c2527w1.m19788d0(j);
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
    public void setDataSource(Context context, Uri uri) {
        String uri2 = uri.toString();
        this.mDataSource = uri2;
        this.mMediaSource = this.mExoHelper.getMediaSource(uri2, this.isPreview, this.isCache, this.isLooping, this.mCacheDir, this.mOverrideExtension);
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
    public void setDataSource(FileDescriptor fileDescriptor) {
        throw new UnsupportedOperationException("no support");
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(String str) {
        setDataSource(this.mAppContext, Uri.parse(str));
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDisplay(SurfaceHolder surfaceHolder) {
        setSurface(surfaceHolder == null ? null : surfaceHolder.getSurface());
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setKeepInBackground(boolean z) {
    }

    public void setLoadControl(AbstractC2544z0 abstractC2544z0) {
        this.mLoadControl = abstractC2544z0;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLogEnabled(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLooping(boolean z) {
        this.isLooping = z;
    }

    public void setMediaSource(AbstractC2216e0 abstractC2216e0) {
        this.mMediaSource = abstractC2216e0;
    }

    public void setOverrideExtension(String str) {
        this.mOverrideExtension = str;
    }

    public void setPreview(boolean z) {
        this.isPreview = z;
    }

    public void setRendererFactory(C2396o0 c2396o0) {
        this.mRendererFactory = c2396o0;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setScreenOnWhilePlaying(boolean z) {
    }

    public void setSeekParameter(C2524v1 c2524v1) {
        this.mInternalPlayer.m16936V0(c2524v1);
    }

    public void setSpeed(float f, float f2) {
        C2066j1 c2066j1 = new C2066j1(f, f2);
        this.mSpeedPlaybackParameters = c2066j1;
        C2527w1 c2527w1 = this.mInternalPlayer;
        if (c2527w1 != null) {
            c2527w1.mo16921d(c2066j1);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setSurface(Surface surface) {
        this.mSurface = surface;
        if (this.mInternalPlayer != null) {
            if (surface != null && !surface.isValid()) {
                this.mSurface = null;
            }
            this.mInternalPlayer.mo16927a(surface);
        }
    }

    public void setTrackSelector(AbstractC2421j abstractC2421j) {
        this.mTrackSelector = abstractC2421j;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setVolume(float f, float f2) {
        C2527w1 c2527w1 = this.mInternalPlayer;
        if (c2527w1 != null) {
            c2527w1.m16928Z0((f + f2) / 2.0f);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setWakeMode(Context context, int i) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void start() {
        C2527w1 c2527w1 = this.mInternalPlayer;
        if (c2527w1 == null) {
            return;
        }
        c2527w1.mo16975B(true);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void stop() {
        C2527w1 c2527w1 = this.mInternalPlayer;
        if (c2527w1 == null) {
            return;
        }
        c2527w1.m16946Q0();
    }

    public void stopPlayback() {
        this.mInternalPlayer.m19787e0();
    }
}
