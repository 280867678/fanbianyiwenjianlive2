package p485tv.danmaku.ijk.media.exo2;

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
import p063c.p118i.p119a.p120a.AbstractC2183m1;
import p063c.p118i.p119a.p120a.AbstractC2521y1;
import p063c.p118i.p119a.p120a.AbstractC2526z0;
import p063c.p118i.p119a.p120a.C1585a1;
import p063c.p118i.p119a.p120a.C2048j1;
import p063c.p118i.p119a.p120a.C2176l1;
import p063c.p118i.p119a.p120a.C2182m0;
import p063c.p118i.p119a.p120a.C2378o0;
import p063c.p118i.p119a.p120a.C2414p0;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2506v1;
import p063c.p118i.p119a.p120a.C2509w1;
import p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1;
import p063c.p118i.p119a.p120a.p121b2.C1614e1;
import p063c.p118i.p119a.p120a.p122c2.C1696n;
import p063c.p118i.p119a.p120a.p124e2.C1746d;
import p063c.p118i.p119a.p120a.p124e2.C1750g;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.C2189a0;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p151m2.C2279w;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2403j;
import p063c.p118i.p119a.p120a.p164o2.C2387f;
import p063c.p118i.p119a.p120a.p164o2.C2406l;
import p485tv.danmaku.ijk.media.exo2.demo.EventLogger;
import p485tv.danmaku.ijk.media.player.AbstractMediaPlayer;
import p485tv.danmaku.ijk.media.player.IMediaPlayer;
import p485tv.danmaku.ijk.media.player.MediaInfo;
import p485tv.danmaku.ijk.media.player.misc.IjkTrackInfo;

/* renamed from: tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer */
/* loaded from: classes2.dex */
public class IjkExo2MediaPlayer extends AbstractMediaPlayer implements AbstractC2183m1.AbstractC2184a, AbstractC1617f1 {
    public static int ON_POSITION_DISCOUNTINUITY = 2702;
    private static final String TAG = "IjkExo2MediaPlayer";
    protected boolean isLastReportedPlayWhenReady;
    protected Context mAppContext;
    protected File mCacheDir;
    protected String mDataSource;
    protected EventLogger mEventLogger;
    protected ExoSourceManager mExoHelper;
    protected C2509w1 mInternalPlayer;
    protected AbstractC2526z0 mLoadControl;
    protected AbstractC2198e0 mMediaSource;
    private String mOverrideExtension;
    protected C2378o0 mRendererFactory;
    protected C2048j1 mSpeedPlaybackParameters;
    protected Surface mSurface;
    protected AbstractC2403j mTrackSelector;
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
            for (int i = 0; i < this.mInternalPlayer.mo9090M0(); i++) {
                if (this.mInternalPlayer.mo8243X(i) == 2) {
                    return i;
                }
            }
        }
        return 0;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public int getAudioSessionId() {
        return this.audioSessionId;
    }

    public int getBufferedPercentage() {
        C2509w1 c2509w1 = this.mInternalPlayer;
        if (c2509w1 == null) {
            return 0;
        }
        return c2509w1.mo7430a0();
    }

    public File getCacheDir() {
        return this.mCacheDir;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public long getCurrentPosition() {
        C2509w1 c2509w1 = this.mInternalPlayer;
        if (c2509w1 == null) {
            return 0L;
        }
        return c2509w1.getCurrentPosition();
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public String getDataSource() {
        return this.mDataSource;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public long getDuration() {
        C2509w1 c2509w1 = this.mInternalPlayer;
        if (c2509w1 == null) {
            return 0L;
        }
        return c2509w1.getDuration();
    }

    public ExoSourceManager getExoHelper() {
        return this.mExoHelper;
    }

    public AbstractC2526z0 getLoadControl() {
        return this.mLoadControl;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public MediaInfo getMediaInfo() {
        return null;
    }

    public AbstractC2198e0 getMediaSource() {
        return this.mMediaSource;
    }

    public String getOverrideExtension() {
        return this.mOverrideExtension;
    }

    public C2378o0 getRendererFactory() {
        return this.mRendererFactory;
    }

    public float getSpeed() {
        return this.mInternalPlayer.mo8245c().f9031b;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: getTrackInfo */
    public IjkTrackInfo[] mo33120getTrackInfo() {
        return null;
    }

    public AbstractC2403j getTrackSelector() {
        return this.mTrackSelector;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoHeight() {
        return this.mVideoHeight;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoSarDen() {
        return 1;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoSarNum() {
        return 1;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    public boolean isCache() {
        return this.isCache;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isLooping() {
        return this.isLooping;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isPlayable() {
        return true;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isPlaying() {
        C2509w1 c2509w1 = this.mInternalPlayer;
        if (c2509w1 == null) {
            return false;
        }
        int mo8232G = c2509w1.mo8232G();
        if (mo8232G != 2 && mo8232G != 3) {
            return false;
        }
        return this.mInternalPlayer.mo8253j();
    }

    public boolean isPreview() {
        return this.isPreview;
    }

    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(AbstractC1617f1.C1618a c1618a, C1696n c1696n) {
        C1614e1.m7894a(this, c1618a, c1696n);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onAudioDecoderInitialized(AbstractC1617f1.C1618a c1618a, String str, long j) {
        C1614e1.m7895b(this, c1618a, str, j);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onAudioDecoderReleased(AbstractC1617f1.C1618a c1618a, String str) {
        C1614e1.m7896c(this, c1618a, str);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onAudioDisabled(AbstractC1617f1.C1618a c1618a, C1746d c1746d) {
        C1614e1.m7897d(this, c1618a, c1746d);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onAudioEnabled(AbstractC1617f1.C1618a c1618a, C1746d c1746d) {
        C1614e1.m7898e(this, c1618a, c1746d);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    @Deprecated
    public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(AbstractC1617f1.C1618a c1618a, C2503v0 c2503v0) {
        C1614e1.m7899f(this, c1618a, c2503v0);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(AbstractC1617f1.C1618a c1618a, C2503v0 c2503v0, C1750g c1750g) {
        C1614e1.m7900g(this, c1618a, c2503v0, c1750g);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onAudioPositionAdvancing(AbstractC1617f1.C1618a c1618a, long j) {
        C1614e1.m7901h(this, c1618a, j);
    }

    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(AbstractC1617f1.C1618a c1618a, int i) {
        C1614e1.m7902i(this, c1618a, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onAudioSinkError(AbstractC1617f1.C1618a c1618a, Exception exc) {
        C1614e1.m7903j(this, c1618a, exc);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onAudioUnderrun(AbstractC1617f1.C1618a c1618a, int i, long j, long j2) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onBandwidthEstimate(AbstractC1617f1.C1618a c1618a, int i, long j, long j2) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onDecoderDisabled(AbstractC1617f1.C1618a c1618a, int i, C1746d c1746d) {
        this.audioSessionId = 0;
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onDecoderEnabled(AbstractC1617f1.C1618a c1618a, int i, C1746d c1746d) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onDecoderInitialized(AbstractC1617f1.C1618a c1618a, int i, String str, long j) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onDecoderInputFormatChanged(AbstractC1617f1.C1618a c1618a, int i, C2503v0 c2503v0) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onDownstreamFormatChanged(AbstractC1617f1.C1618a c1618a, C2189a0 c2189a0) {
        C1614e1.m7904k(this, c1618a, c2189a0);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onDrmKeysLoaded(AbstractC1617f1.C1618a c1618a) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onDrmKeysRemoved(AbstractC1617f1.C1618a c1618a) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onDrmKeysRestored(AbstractC1617f1.C1618a c1618a) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onDrmSessionAcquired(AbstractC1617f1.C1618a c1618a) {
        C1614e1.m7905l(this, c1618a);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onDrmSessionManagerError(AbstractC1617f1.C1618a c1618a, Exception exc) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onDrmSessionReleased(AbstractC1617f1.C1618a c1618a) {
        C1614e1.m7906m(this, c1618a);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onDroppedVideoFrames(AbstractC1617f1.C1618a c1618a, int i, long j) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onEvents(AbstractC2183m1 abstractC2183m1, AbstractC1617f1.C1619b c1619b) {
        C1614e1.m7907n(this, abstractC2183m1, c1619b);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* bridge */ /* synthetic */ void onEvents(AbstractC2183m1 abstractC2183m1, AbstractC2183m1.C2185b c2185b) {
        C2176l1.m10372a(this, abstractC2183m1, c2185b);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
    public /* bridge */ /* synthetic */ void mo32896x285eed75(boolean z) {
        C2176l1.m10373b(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    /* renamed from: onExperimentalSleepingForOffloadChanged */
    public /* bridge */ /* synthetic */ void mo32895x87d9a236(boolean z) {
        C2176l1.m10374c(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(AbstractC1617f1.C1618a c1618a, boolean z) {
        C1614e1.m7908o(this, c1618a, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
        C2176l1.m10375d(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onIsPlayingChanged(AbstractC1617f1.C1618a c1618a, boolean z) {
        C1614e1.m7909p(this, c1618a, z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
        C2176l1.m10376e(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onLoadCanceled(AbstractC1617f1.C1618a c1618a, C2279w c2279w, C2189a0 c2189a0) {
        C1614e1.m7910q(this, c1618a, c2279w, c2189a0);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onLoadCompleted(AbstractC1617f1.C1618a c1618a, C2279w c2279w, C2189a0 c2189a0) {
        C1614e1.m7911r(this, c1618a, c2279w, c2189a0);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onLoadError(AbstractC1617f1.C1618a c1618a, C2279w c2279w, C2189a0 c2189a0, IOException iOException, boolean z) {
        C1614e1.m7912s(this, c1618a, c2279w, c2189a0, iOException, z);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onLoadStarted(AbstractC1617f1.C1618a c1618a, C2279w c2279w, C2189a0 c2189a0) {
        C1614e1.m7913t(this, c1618a, c2279w, c2189a0);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onLoadingChanged(AbstractC1617f1.C1618a c1618a, boolean z) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onLoadingChanged(boolean z) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* bridge */ /* synthetic */ void onMediaItemTransition(C1585a1 c1585a1, int i) {
        C2176l1.m10378g(this, c1585a1, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onMediaItemTransition(AbstractC1617f1.C1618a c1618a, C1585a1 c1585a1, int i) {
        C1614e1.m7914u(this, c1618a, c1585a1, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onMetadata(AbstractC1617f1.C1618a c1618a, C2092a c2092a) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(AbstractC1617f1.C1618a c1618a, boolean z, int i) {
        C1614e1.m7915v(this, c1618a, z, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        C2176l1.m10379h(this, z, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onPlaybackParametersChanged(AbstractC1617f1.C1618a c1618a, C2048j1 c2048j1) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onPlaybackParametersChanged(C2048j1 c2048j1) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i) {
        C2176l1.m10381j(this, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onPlaybackStateChanged(AbstractC1617f1.C1618a c1618a, int i) {
        C1614e1.m7916w(this, c1618a, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    /* renamed from: onPlaybackSuppressionReasonChanged */
    public /* bridge */ /* synthetic */ void mo32894x54c8497(int i) {
        C2176l1.m10382k(this, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    /* renamed from: onPlaybackSuppressionReasonChanged */
    public /* bridge */ /* synthetic */ void mo32897x54c8497(AbstractC1617f1.C1618a c1618a, int i) {
        C1614e1.m7917x(this, c1618a, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onPlayerError(AbstractC1617f1.C1618a c1618a, C2414p0 c2414p0) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onPlayerError(C2414p0 c2414p0) {
        notifyOnError(1, 1);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onPlayerReleased(AbstractC1617f1.C1618a c1618a) {
        C1614e1.m7918y(this, c1618a);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onPlayerStateChanged(AbstractC1617f1.C1618a c1618a, boolean z, int i) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onPlayerStateChanged(boolean z, int i) {
        if (this.isLastReportedPlayWhenReady != z || this.lastReportedPlaybackState != i) {
            C2509w1 c2509w1 = this.mInternalPlayer;
            int mo7430a0 = c2509w1 != null ? c2509w1.mo7430a0() : 0;
            if (this.isBuffering && (i == 3 || i == 4)) {
                notifyOnInfo(IMediaPlayer.MEDIA_INFO_BUFFERING_END, mo7430a0);
                this.isBuffering = false;
            }
            if (this.isPreparing && i == 3) {
                notifyOnPrepared();
                this.isPreparing = false;
            }
            if (i == 2) {
                notifyOnInfo(IMediaPlayer.MEDIA_INFO_BUFFERING_START, mo7430a0);
                this.isBuffering = true;
            } else if (i == 4) {
                notifyOnCompletion();
            }
        }
        this.isLastReportedPlayWhenReady = z;
        this.lastReportedPlaybackState = i;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onPositionDiscontinuity(int i) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onPositionDiscontinuity(AbstractC1617f1.C1618a c1618a, int i) {
        notifyOnInfo(ON_POSITION_DISCOUNTINUITY, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onRenderedFirstFrame(AbstractC1617f1.C1618a c1618a, Surface surface) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onRepeatModeChanged(int i) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onRepeatModeChanged(AbstractC1617f1.C1618a c1618a, int i) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onSeekProcessed() {
        notifyOnSeekComplete();
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onSeekProcessed(AbstractC1617f1.C1618a c1618a) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onSeekStarted(AbstractC1617f1.C1618a c1618a) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onShuffleModeChanged(AbstractC1617f1.C1618a c1618a, boolean z) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onShuffleModeEnabledChanged(boolean z) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(AbstractC1617f1.C1618a c1618a, boolean z) {
        C1614e1.m7919z(this, c1618a, z);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onStaticMetadataChanged(AbstractC1617f1.C1618a c1618a, List<C2092a> list) {
        C1614e1.m7883A(this, c1618a, list);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* bridge */ /* synthetic */ void onStaticMetadataChanged(List<C2092a> list) {
        C2176l1.m10389r(this, list);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(AbstractC1617f1.C1618a c1618a, int i, int i2) {
        C1614e1.m7884B(this, c1618a, i, i2);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onTimelineChanged(AbstractC1617f1.C1618a c1618a, int i) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public /* bridge */ /* synthetic */ void onTimelineChanged(AbstractC2521y1 abstractC2521y1, int i) {
        C2176l1.m10390s(this, abstractC2521y1, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onTimelineChanged(AbstractC2521y1 abstractC2521y1, Object obj, int i) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onTracksChanged(AbstractC1617f1.C1618a c1618a, C2247s0 c2247s0, C2406l c2406l) {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
    public void onTracksChanged(C2247s0 c2247s0, C2406l c2406l) {
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onUpstreamDiscarded(AbstractC1617f1.C1618a c1618a, C2189a0 c2189a0) {
        C1614e1.m7885C(this, c1618a, c2189a0);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(AbstractC1617f1.C1618a c1618a, String str, long j) {
        C1614e1.m7886D(this, c1618a, str, j);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onVideoDecoderReleased(AbstractC1617f1.C1618a c1618a, String str) {
        C1614e1.m7887E(this, c1618a, str);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onVideoDisabled(AbstractC1617f1.C1618a c1618a, C1746d c1746d) {
        C1614e1.m7888F(this, c1618a, c1746d);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onVideoEnabled(AbstractC1617f1.C1618a c1618a, C1746d c1746d) {
        C1614e1.m7889G(this, c1618a, c1746d);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onVideoFrameProcessingOffset(AbstractC1617f1.C1618a c1618a, long j, int i) {
        C1614e1.m7890H(this, c1618a, j, i);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    @Deprecated
    public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(AbstractC1617f1.C1618a c1618a, C2503v0 c2503v0) {
        C1614e1.m7891I(this, c1618a, c2503v0);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(AbstractC1617f1.C1618a c1618a, C2503v0 c2503v0, C1750g c1750g) {
        C1614e1.m7892J(this, c1618a, c2503v0, c1750g);
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public void onVideoSizeChanged(AbstractC1617f1.C1618a c1618a, int i, int i2, int i3, float f) {
        int i4 = (int) (i * f);
        this.mVideoWidth = i4;
        this.mVideoHeight = i2;
        notifyOnVideoSizeChanged(i4, i2, 1, 1);
        if (i3 > 0) {
            notifyOnInfo(10001, i3);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1
    public /* bridge */ /* synthetic */ void onVolumeChanged(AbstractC1617f1.C1618a c1618a, float f) {
        C1614e1.m7893K(this, c1618a, f);
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void pause() {
        C2509w1 c2509w1 = this.mInternalPlayer;
        if (c2509w1 == null) {
            return;
        }
        c2509w1.mo8228B(false);
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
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
                    ijkExo2MediaPlayer.mTrackSelector = new C2387f(IjkExo2MediaPlayer.this.mAppContext);
                }
                IjkExo2MediaPlayer.this.mEventLogger = new EventLogger(IjkExo2MediaPlayer.this.mTrackSelector);
                IjkExo2MediaPlayer ijkExo2MediaPlayer2 = IjkExo2MediaPlayer.this;
                if (ijkExo2MediaPlayer2.mRendererFactory == null) {
                    ijkExo2MediaPlayer2.mRendererFactory = new C2378o0(ijkExo2MediaPlayer2.mAppContext);
                    IjkExo2MediaPlayer.this.mRendererFactory.mo8722i(2);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer3 = IjkExo2MediaPlayer.this;
                if (ijkExo2MediaPlayer3.mLoadControl == null) {
                    ijkExo2MediaPlayer3.mLoadControl = new C2182m0();
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer4 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer4.mInternalPlayer = new C2509w1.C2511b(ijkExo2MediaPlayer4.mAppContext, ijkExo2MediaPlayer4.mRendererFactory).mo9098y(Looper.myLooper()).mo9099z(IjkExo2MediaPlayer.this.mTrackSelector).mo9097x(IjkExo2MediaPlayer.this.mLoadControl).mo9096w();
                IjkExo2MediaPlayer ijkExo2MediaPlayer5 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer5.mInternalPlayer.mo8258t(ijkExo2MediaPlayer5);
                IjkExo2MediaPlayer ijkExo2MediaPlayer6 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer6.mInternalPlayer.mo9086G0(ijkExo2MediaPlayer6);
                IjkExo2MediaPlayer ijkExo2MediaPlayer7 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer7.mInternalPlayer.mo8258t(ijkExo2MediaPlayer7.mEventLogger);
                IjkExo2MediaPlayer ijkExo2MediaPlayer8 = IjkExo2MediaPlayer.this;
                C2048j1 c2048j1 = ijkExo2MediaPlayer8.mSpeedPlaybackParameters;
                if (c2048j1 != null) {
                    ijkExo2MediaPlayer8.mInternalPlayer.mo8246d(c2048j1);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer9 = IjkExo2MediaPlayer.this;
                Surface surface = ijkExo2MediaPlayer9.mSurface;
                if (surface != null) {
                    ijkExo2MediaPlayer9.mInternalPlayer.mo8270a(surface);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer10 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer10.mInternalPlayer.mo9092U0(ijkExo2MediaPlayer10.mMediaSource);
                IjkExo2MediaPlayer.this.mInternalPlayer.mo8247e();
                IjkExo2MediaPlayer.this.mInternalPlayer.mo8228B(false);
            }
        });
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void release() {
        if (this.mInternalPlayer != null) {
            reset();
            this.mEventLogger = null;
        }
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void reset() {
        C2509w1 c2509w1 = this.mInternalPlayer;
        if (c2509w1 != null) {
            c2509w1.mo9091Q0();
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

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void seekTo(long j) {
        C2509w1 c2509w1 = this.mInternalPlayer;
        if (c2509w1 == null) {
            return;
        }
        c2509w1.mo7432d0(j);
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void setAudioStreamType(int i) {
    }

    public void setCache(boolean z) {
        this.isCache = z;
    }

    public void setCacheDir(File file) {
        this.mCacheDir = file;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(Context context, Uri uri) {
        String uri2 = uri.toString();
        this.mDataSource = uri2;
        this.mMediaSource = this.mExoHelper.getMediaSource(uri2, this.isPreview, this.isCache, this.isLooping, this.mCacheDir, this.mOverrideExtension);
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(Context context, Uri uri, Map<String, String> map) {
        if (map != null) {
            this.mHeaders.clear();
            this.mHeaders.putAll(map);
        }
        setDataSource(context, uri);
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(FileDescriptor fileDescriptor) {
        throw new UnsupportedOperationException("no support");
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(String str) {
        setDataSource(this.mAppContext, Uri.parse(str));
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDisplay(SurfaceHolder surfaceHolder) {
        setSurface(surfaceHolder == null ? null : surfaceHolder.getSurface());
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void setKeepInBackground(boolean z) {
    }

    public void setLoadControl(AbstractC2526z0 abstractC2526z0) {
        this.mLoadControl = abstractC2526z0;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLogEnabled(boolean z) {
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLooping(boolean z) {
        this.isLooping = z;
    }

    public void setMediaSource(AbstractC2198e0 abstractC2198e0) {
        this.mMediaSource = abstractC2198e0;
    }

    public void setOverrideExtension(String str) {
        this.mOverrideExtension = str;
    }

    public void setPreview(boolean z) {
        this.isPreview = z;
    }

    public void setRendererFactory(C2378o0 c2378o0) {
        this.mRendererFactory = c2378o0;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void setScreenOnWhilePlaying(boolean z) {
    }

    public void setSeekParameter(C2506v1 c2506v1) {
        this.mInternalPlayer.mo9093V0(c2506v1);
    }

    public void setSpeed(float f, float f2) {
        C2048j1 c2048j1 = new C2048j1(f, f2);
        this.mSpeedPlaybackParameters = c2048j1;
        C2509w1 c2509w1 = this.mInternalPlayer;
        if (c2509w1 != null) {
            c2509w1.mo8246d(c2048j1);
        }
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void setSurface(Surface surface) {
        this.mSurface = surface;
        if (this.mInternalPlayer != null) {
            if (surface != null && !surface.isValid()) {
                this.mSurface = null;
            }
            this.mInternalPlayer.mo8270a(surface);
        }
    }

    public void setTrackSelector(AbstractC2403j abstractC2403j) {
        this.mTrackSelector = abstractC2403j;
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void setVolume(float f, float f2) {
        C2509w1 c2509w1 = this.mInternalPlayer;
        if (c2509w1 != null) {
            c2509w1.mo9095Z0((f + f2) / 2.0f);
        }
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void setWakeMode(Context context, int i) {
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void start() {
        C2509w1 c2509w1 = this.mInternalPlayer;
        if (c2509w1 == null) {
            return;
        }
        c2509w1.mo8228B(true);
    }

    @Override // p485tv.danmaku.ijk.media.player.IMediaPlayer
    public void stop() {
        C2509w1 c2509w1 = this.mInternalPlayer;
        if (c2509w1 == null) {
            return;
        }
        c2509w1.mo9091Q0();
    }

    public void stopPlayback() {
        this.mInternalPlayer.mo7433e0();
    }
}
