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
import p063c.p120j.p121a.p122a.AbstractC2225m1;
import p063c.p120j.p121a.p122a.AbstractC2563y1;
import p063c.p120j.p121a.p122a.AbstractC2568z0;
import p063c.p120j.p121a.p122a.C1627a1;
import p063c.p120j.p121a.p122a.C2090j1;
import p063c.p120j.p121a.p122a.C2218l1;
import p063c.p120j.p121a.p122a.C2224m0;
import p063c.p120j.p121a.p122a.C2420o0;
import p063c.p120j.p121a.p122a.C2456p0;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.C2548v1;
import p063c.p120j.p121a.p122a.C2551w1;
import p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1;
import p063c.p120j.p121a.p122a.p123b2.C1656e1;
import p063c.p120j.p121a.p122a.p124c2.C1738n;
import p063c.p120j.p121a.p122a.p126e2.C1788d;
import p063c.p120j.p121a.p122a.p126e2.C1792g;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.C2231a0;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p153m2.C2321w;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2445j;
import p063c.p120j.p121a.p122a.p166o2.C2429f;
import p063c.p120j.p121a.p122a.p166o2.C2448l;
import tv.danmaku.ijk.media.exo2.demo.EventLogger;
import tv.danmaku.ijk.media.player.AbstractMediaPlayer;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.MediaInfo;
import tv.danmaku.ijk.media.player.misc.IjkTrackInfo;

/* loaded from: classes2.dex */
public class IjkExo2MediaPlayer extends AbstractMediaPlayer implements AbstractC2225m1.AbstractC2226a, AbstractC1659f1 {
    public static int ON_POSITION_DISCOUNTINUITY = 2702;
    private static final String TAG = "IjkExo2MediaPlayer";
    protected boolean isLastReportedPlayWhenReady;
    protected Context mAppContext;
    protected File mCacheDir;
    protected String mDataSource;
    protected EventLogger mEventLogger;
    protected ExoSourceManager mExoHelper;
    protected C2551w1 mInternalPlayer;
    protected AbstractC2568z0 mLoadControl;
    protected AbstractC2240e0 mMediaSource;
    private String mOverrideExtension;
    protected C2420o0 mRendererFactory;
    protected C2090j1 mSpeedPlaybackParameters;
    protected Surface mSurface;
    protected AbstractC2445j mTrackSelector;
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
            for (int i = 0; i < this.mInternalPlayer.m17961M0(); i++) {
                if (this.mInternalPlayer.mo17940X(i) == 2) {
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
        C2551w1 c2551w1 = this.mInternalPlayer;
        if (c2551w1 == null) {
            return 0;
        }
        return c2551w1.m20798a0();
    }

    public File getCacheDir() {
        return this.mCacheDir;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getCurrentPosition() {
        C2551w1 c2551w1 = this.mInternalPlayer;
        if (c2551w1 == null) {
            return 0L;
        }
        return c2551w1.getCurrentPosition();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public String getDataSource() {
        return this.mDataSource;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getDuration() {
        C2551w1 c2551w1 = this.mInternalPlayer;
        if (c2551w1 == null) {
            return 0L;
        }
        return c2551w1.getDuration();
    }

    public ExoSourceManager getExoHelper() {
        return this.mExoHelper;
    }

    public AbstractC2568z0 getLoadControl() {
        return this.mLoadControl;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public MediaInfo getMediaInfo() {
        return null;
    }

    public AbstractC2240e0 getMediaSource() {
        return this.mMediaSource;
    }

    public String getOverrideExtension() {
        return this.mOverrideExtension;
    }

    public C2420o0 getRendererFactory() {
        return this.mRendererFactory;
    }

    public float getSpeed() {
        return this.mInternalPlayer.mo17930c().f9065b;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    /* renamed from: getTrackInfo */
    public IjkTrackInfo[] mo27698getTrackInfo() {
        return null;
    }

    public AbstractC2445j getTrackSelector() {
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
        C2551w1 c2551w1 = this.mInternalPlayer;
        if (c2551w1 == null) {
            return false;
        }
        int mo17973G = c2551w1.mo17973G();
        if (mo17973G != 2 && mo17973G != 3) {
            return false;
        }
        return this.mInternalPlayer.mo17918j();
    }

    public boolean isPreview() {
        return this.isPreview;
    }

    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(AbstractC1659f1.C1660a c1660a, C1738n c1738n) {
        C1656e1.m21248a(this, c1660a, c1738n);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onAudioDecoderInitialized(AbstractC1659f1.C1660a c1660a, String str, long j) {
        C1656e1.m21247b(this, c1660a, str, j);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onAudioDecoderReleased(AbstractC1659f1.C1660a c1660a, String str) {
        C1656e1.m21246c(this, c1660a, str);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onAudioDisabled(AbstractC1659f1.C1660a c1660a, C1788d c1788d) {
        C1656e1.m21245d(this, c1660a, c1788d);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onAudioEnabled(AbstractC1659f1.C1660a c1660a, C1788d c1788d) {
        C1656e1.m21244e(this, c1660a, c1788d);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    @Deprecated
    public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(AbstractC1659f1.C1660a c1660a, C2545v0 c2545v0) {
        C1656e1.m21243f(this, c1660a, c2545v0);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onAudioInputFormatChanged(AbstractC1659f1.C1660a c1660a, C2545v0 c2545v0, C1792g c1792g) {
        C1656e1.m21242g(this, c1660a, c2545v0, c1792g);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onAudioPositionAdvancing(AbstractC1659f1.C1660a c1660a, long j) {
        C1656e1.m21241h(this, c1660a, j);
    }

    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(AbstractC1659f1.C1660a c1660a, int i) {
        C1656e1.m21240i(this, c1660a, i);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onAudioSinkError(AbstractC1659f1.C1660a c1660a, Exception exc) {
        C1656e1.m21239j(this, c1660a, exc);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onAudioUnderrun(AbstractC1659f1.C1660a c1660a, int i, long j, long j2) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onBandwidthEstimate(AbstractC1659f1.C1660a c1660a, int i, long j, long j2) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onDecoderDisabled(AbstractC1659f1.C1660a c1660a, int i, C1788d c1788d) {
        this.audioSessionId = 0;
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onDecoderEnabled(AbstractC1659f1.C1660a c1660a, int i, C1788d c1788d) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onDecoderInitialized(AbstractC1659f1.C1660a c1660a, int i, String str, long j) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onDecoderInputFormatChanged(AbstractC1659f1.C1660a c1660a, int i, C2545v0 c2545v0) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onDownstreamFormatChanged(AbstractC1659f1.C1660a c1660a, C2231a0 c2231a0) {
        C1656e1.m21238k(this, c1660a, c2231a0);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onDrmKeysLoaded(AbstractC1659f1.C1660a c1660a) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onDrmKeysRemoved(AbstractC1659f1.C1660a c1660a) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onDrmKeysRestored(AbstractC1659f1.C1660a c1660a) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onDrmSessionAcquired(AbstractC1659f1.C1660a c1660a) {
        C1656e1.m21237l(this, c1660a);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onDrmSessionManagerError(AbstractC1659f1.C1660a c1660a, Exception exc) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onDrmSessionReleased(AbstractC1659f1.C1660a c1660a) {
        C1656e1.m21236m(this, c1660a);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onDroppedVideoFrames(AbstractC1659f1.C1660a c1660a, int i, long j) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onEvents(AbstractC2225m1 abstractC2225m1, AbstractC1659f1.C1661b c1661b) {
        C1656e1.m21235n(this, abstractC2225m1, c1661b);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* bridge */ /* synthetic */ void onEvents(AbstractC2225m1 abstractC2225m1, AbstractC2225m1.C2227b c2227b) {
        C2218l1.m19517a(this, abstractC2225m1, c2227b);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
    public /* bridge */ /* synthetic */ void mo12x285eed75(boolean z) {
        C2218l1.m19516b(this, z);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    /* renamed from: onExperimentalSleepingForOffloadChanged */
    public /* bridge */ /* synthetic */ void mo11x87d9a236(boolean z) {
        C2218l1.m19515c(this, z);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(AbstractC1659f1.C1660a c1660a, boolean z) {
        C1656e1.m21234o(this, c1660a, z);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z) {
        C2218l1.m19514d(this, z);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onIsPlayingChanged(AbstractC1659f1.C1660a c1660a, boolean z) {
        C1656e1.m21233p(this, c1660a, z);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z) {
        C2218l1.m19513e(this, z);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onLoadCanceled(AbstractC1659f1.C1660a c1660a, C2321w c2321w, C2231a0 c2231a0) {
        C1656e1.m21232q(this, c1660a, c2321w, c2231a0);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onLoadCompleted(AbstractC1659f1.C1660a c1660a, C2321w c2321w, C2231a0 c2231a0) {
        C1656e1.m21231r(this, c1660a, c2321w, c2231a0);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onLoadError(AbstractC1659f1.C1660a c1660a, C2321w c2321w, C2231a0 c2231a0, IOException iOException, boolean z) {
        C1656e1.m21230s(this, c1660a, c2321w, c2231a0, iOException, z);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onLoadStarted(AbstractC1659f1.C1660a c1660a, C2321w c2321w, C2231a0 c2231a0) {
        C1656e1.m21229t(this, c1660a, c2321w, c2231a0);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onLoadingChanged(AbstractC1659f1.C1660a c1660a, boolean z) {
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onLoadingChanged(boolean z) {
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* bridge */ /* synthetic */ void onMediaItemTransition(C1627a1 c1627a1, int i) {
        C2218l1.m19511g(this, c1627a1, i);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onMediaItemTransition(AbstractC1659f1.C1660a c1660a, C1627a1 c1627a1, int i) {
        C1656e1.m21228u(this, c1660a, c1627a1, i);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onMetadata(AbstractC1659f1.C1660a c1660a, C2134a c2134a) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(AbstractC1659f1.C1660a c1660a, boolean z, int i) {
        C1656e1.m21227v(this, c1660a, z, i);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        C2218l1.m19510h(this, z, i);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onPlaybackParametersChanged(AbstractC1659f1.C1660a c1660a, C2090j1 c2090j1) {
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onPlaybackParametersChanged(C2090j1 c2090j1) {
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i) {
        C2218l1.m19508j(this, i);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onPlaybackStateChanged(AbstractC1659f1.C1660a c1660a, int i) {
        C1656e1.m21226w(this, c1660a, i);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    /* renamed from: onPlaybackSuppressionReasonChanged */
    public /* bridge */ /* synthetic */ void mo10x54c8497(int i) {
        C2218l1.m19507k(this, i);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    /* renamed from: onPlaybackSuppressionReasonChanged */
    public /* bridge */ /* synthetic */ void mo13x54c8497(AbstractC1659f1.C1660a c1660a, int i) {
        C1656e1.m21225x(this, c1660a, i);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onPlayerError(AbstractC1659f1.C1660a c1660a, C2456p0 c2456p0) {
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onPlayerError(C2456p0 c2456p0) {
        notifyOnError(1, 1);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onPlayerReleased(AbstractC1659f1.C1660a c1660a) {
        C1656e1.m21224y(this, c1660a);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onPlayerStateChanged(AbstractC1659f1.C1660a c1660a, boolean z, int i) {
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onPlayerStateChanged(boolean z, int i) {
        if (this.isLastReportedPlayWhenReady != z || this.lastReportedPlaybackState != i) {
            C2551w1 c2551w1 = this.mInternalPlayer;
            int m20798a0 = c2551w1 != null ? c2551w1.m20798a0() : 0;
            if (this.isBuffering && (i == 3 || i == 4)) {
                notifyOnInfo(IMediaPlayer.MEDIA_INFO_BUFFERING_END, m20798a0);
                this.isBuffering = false;
            }
            if (this.isPreparing && i == 3) {
                notifyOnPrepared();
                this.isPreparing = false;
            }
            if (i == 2) {
                notifyOnInfo(IMediaPlayer.MEDIA_INFO_BUFFERING_START, m20798a0);
                this.isBuffering = true;
            } else if (i == 4) {
                notifyOnCompletion();
            }
        }
        this.isLastReportedPlayWhenReady = z;
        this.lastReportedPlaybackState = i;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onPositionDiscontinuity(int i) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onPositionDiscontinuity(AbstractC1659f1.C1660a c1660a, int i) {
        notifyOnInfo(ON_POSITION_DISCOUNTINUITY, i);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onRenderedFirstFrame(AbstractC1659f1.C1660a c1660a, Surface surface) {
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onRepeatModeChanged(int i) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onRepeatModeChanged(AbstractC1659f1.C1660a c1660a, int i) {
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onSeekProcessed() {
        notifyOnSeekComplete();
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onSeekProcessed(AbstractC1659f1.C1660a c1660a) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onSeekStarted(AbstractC1659f1.C1660a c1660a) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onShuffleModeChanged(AbstractC1659f1.C1660a c1660a, boolean z) {
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onShuffleModeEnabledChanged(boolean z) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(AbstractC1659f1.C1660a c1660a, boolean z) {
        C1656e1.m21223z(this, c1660a, z);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onStaticMetadataChanged(AbstractC1659f1.C1660a c1660a, List<C2134a> list) {
        C1656e1.m21259A(this, c1660a, list);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* bridge */ /* synthetic */ void onStaticMetadataChanged(List<C2134a> list) {
        C2218l1.m19500r(this, list);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(AbstractC1659f1.C1660a c1660a, int i, int i2) {
        C1656e1.m21258B(this, c1660a, i, i2);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onTimelineChanged(AbstractC1659f1.C1660a c1660a, int i) {
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public /* bridge */ /* synthetic */ void onTimelineChanged(AbstractC2563y1 abstractC2563y1, int i) {
        C2218l1.m19499s(this, abstractC2563y1, i);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onTimelineChanged(AbstractC2563y1 abstractC2563y1, Object obj, int i) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onTracksChanged(AbstractC1659f1.C1660a c1660a, C2289s0 c2289s0, C2448l c2448l) {
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
    public void onTracksChanged(C2289s0 c2289s0, C2448l c2448l) {
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onUpstreamDiscarded(AbstractC1659f1.C1660a c1660a, C2231a0 c2231a0) {
        C1656e1.m21257C(this, c1660a, c2231a0);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onVideoDecoderInitialized(AbstractC1659f1.C1660a c1660a, String str, long j) {
        C1656e1.m21256D(this, c1660a, str, j);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onVideoDecoderReleased(AbstractC1659f1.C1660a c1660a, String str) {
        C1656e1.m21255E(this, c1660a, str);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onVideoDisabled(AbstractC1659f1.C1660a c1660a, C1788d c1788d) {
        C1656e1.m21254F(this, c1660a, c1788d);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onVideoEnabled(AbstractC1659f1.C1660a c1660a, C1788d c1788d) {
        C1656e1.m21253G(this, c1660a, c1788d);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onVideoFrameProcessingOffset(AbstractC1659f1.C1660a c1660a, long j, int i) {
        C1656e1.m21252H(this, c1660a, j, i);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    @Deprecated
    public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(AbstractC1659f1.C1660a c1660a, C2545v0 c2545v0) {
        C1656e1.m21251I(this, c1660a, c2545v0);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onVideoInputFormatChanged(AbstractC1659f1.C1660a c1660a, C2545v0 c2545v0, C1792g c1792g) {
        C1656e1.m21250J(this, c1660a, c2545v0, c1792g);
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public void onVideoSizeChanged(AbstractC1659f1.C1660a c1660a, int i, int i2, int i3, float f) {
        int i4 = (int) (i * f);
        this.mVideoWidth = i4;
        this.mVideoHeight = i2;
        notifyOnVideoSizeChanged(i4, i2, 1, 1);
        if (i3 > 0) {
            notifyOnInfo(10001, i3);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1
    public /* bridge */ /* synthetic */ void onVolumeChanged(AbstractC1659f1.C1660a c1660a, float f) {
        C1656e1.m21249K(this, c1660a, f);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void pause() {
        C2551w1 c2551w1 = this.mInternalPlayer;
        if (c2551w1 == null) {
            return;
        }
        c2551w1.mo17982B(false);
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
                    ijkExo2MediaPlayer.mTrackSelector = new C2429f(IjkExo2MediaPlayer.this.mAppContext);
                }
                IjkExo2MediaPlayer.this.mEventLogger = new EventLogger(IjkExo2MediaPlayer.this.mTrackSelector);
                IjkExo2MediaPlayer ijkExo2MediaPlayer2 = IjkExo2MediaPlayer.this;
                if (ijkExo2MediaPlayer2.mRendererFactory == null) {
                    ijkExo2MediaPlayer2.mRendererFactory = new C2420o0(ijkExo2MediaPlayer2.mAppContext);
                    IjkExo2MediaPlayer.this.mRendererFactory.m18784i(2);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer3 = IjkExo2MediaPlayer.this;
                if (ijkExo2MediaPlayer3.mLoadControl == null) {
                    ijkExo2MediaPlayer3.mLoadControl = new C2224m0();
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer4 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer4.mInternalPlayer = new C2551w1.C2553b(ijkExo2MediaPlayer4.mAppContext, ijkExo2MediaPlayer4.mRendererFactory).m17861y(Looper.myLooper()).m17860z(IjkExo2MediaPlayer.this.mTrackSelector).m17862x(IjkExo2MediaPlayer.this.mLoadControl).m17863w();
                IjkExo2MediaPlayer ijkExo2MediaPlayer5 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer5.mInternalPlayer.mo17899t(ijkExo2MediaPlayer5);
                IjkExo2MediaPlayer ijkExo2MediaPlayer6 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer6.mInternalPlayer.m17972G0(ijkExo2MediaPlayer6);
                IjkExo2MediaPlayer ijkExo2MediaPlayer7 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer7.mInternalPlayer.mo17899t(ijkExo2MediaPlayer7.mEventLogger);
                IjkExo2MediaPlayer ijkExo2MediaPlayer8 = IjkExo2MediaPlayer.this;
                C2090j1 c2090j1 = ijkExo2MediaPlayer8.mSpeedPlaybackParameters;
                if (c2090j1 != null) {
                    ijkExo2MediaPlayer8.mInternalPlayer.mo17928d(c2090j1);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer9 = IjkExo2MediaPlayer.this;
                Surface surface = ijkExo2MediaPlayer9.mSurface;
                if (surface != null) {
                    ijkExo2MediaPlayer9.mInternalPlayer.mo17934a(surface);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer10 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer10.mInternalPlayer.m17945U0(ijkExo2MediaPlayer10.mMediaSource);
                IjkExo2MediaPlayer.this.mInternalPlayer.mo17927e();
                IjkExo2MediaPlayer.this.mInternalPlayer.mo17982B(false);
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
        C2551w1 c2551w1 = this.mInternalPlayer;
        if (c2551w1 != null) {
            c2551w1.m17953Q0();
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
        C2551w1 c2551w1 = this.mInternalPlayer;
        if (c2551w1 == null) {
            return;
        }
        c2551w1.m20795d0(j);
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

    public void setLoadControl(AbstractC2568z0 abstractC2568z0) {
        this.mLoadControl = abstractC2568z0;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLogEnabled(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLooping(boolean z) {
        this.isLooping = z;
    }

    public void setMediaSource(AbstractC2240e0 abstractC2240e0) {
        this.mMediaSource = abstractC2240e0;
    }

    public void setOverrideExtension(String str) {
        this.mOverrideExtension = str;
    }

    public void setPreview(boolean z) {
        this.isPreview = z;
    }

    public void setRendererFactory(C2420o0 c2420o0) {
        this.mRendererFactory = c2420o0;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setScreenOnWhilePlaying(boolean z) {
    }

    public void setSeekParameter(C2548v1 c2548v1) {
        this.mInternalPlayer.m17943V0(c2548v1);
    }

    public void setSpeed(float f, float f2) {
        C2090j1 c2090j1 = new C2090j1(f, f2);
        this.mSpeedPlaybackParameters = c2090j1;
        C2551w1 c2551w1 = this.mInternalPlayer;
        if (c2551w1 != null) {
            c2551w1.mo17928d(c2090j1);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setSurface(Surface surface) {
        this.mSurface = surface;
        if (this.mInternalPlayer != null) {
            if (surface != null && !surface.isValid()) {
                this.mSurface = null;
            }
            this.mInternalPlayer.mo17934a(surface);
        }
    }

    public void setTrackSelector(AbstractC2445j abstractC2445j) {
        this.mTrackSelector = abstractC2445j;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setVolume(float f, float f2) {
        C2551w1 c2551w1 = this.mInternalPlayer;
        if (c2551w1 != null) {
            c2551w1.m17935Z0((f + f2) / 2.0f);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setWakeMode(Context context, int i) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void start() {
        C2551w1 c2551w1 = this.mInternalPlayer;
        if (c2551w1 == null) {
            return;
        }
        c2551w1.mo17982B(true);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void stop() {
        C2551w1 c2551w1 = this.mInternalPlayer;
        if (c2551w1 == null) {
            return;
        }
        c2551w1.m17953Q0();
    }

    public void stopPlayback() {
        this.mInternalPlayer.m20794e0();
    }
}
