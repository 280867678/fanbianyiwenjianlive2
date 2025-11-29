package tv.danmaku.ijk.media.exo2;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.LoadControl;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.device.DeviceInfo;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.video.VideoSize;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p013c.p017b.p018a.p019a.C0777V;
import p013c.p017b.p018a.p019a.p057q.VideoListener;
import tv.danmaku.ijk.media.exo2.demo.EventLogger;
import tv.danmaku.ijk.media.player.AbstractMediaPlayer;
import tv.danmaku.ijk.media.player.MediaInfo;
import tv.danmaku.ijk.media.player.misc.IjkTrackInfo;

/* loaded from: classes3.dex */
public class IjkExo2MediaPlayer extends AbstractMediaPlayer implements Player.Listener, AnalyticsListener {
    public static int ON_POSITION_DISCOUNTINUITY = 2702;
    public static final String TAG = "IjkExo2MediaPlayer";
    public boolean isLastReportedPlayWhenReady;
    public Context mAppContext;
    public File mCacheDir;
    public String mDataSource;
    public EventLogger mEventLogger;
    public ExoSourceManager mExoHelper;
    public SimpleExoPlayer mInternalPlayer;
    public LoadControl mLoadControl;
    public MediaSource mMediaSource;
    public String mOverrideExtension;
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
            for (int i = 0; i < this.mInternalPlayer.m30235L(); i++) {
                if (this.mInternalPlayer.m30188b(i) == 2) {
                    return i;
                }
            }
        }
        return 0;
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

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo105a(Player player, AnalyticsListener.Events events) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36050a(this, player, events);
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

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo104a(AnalyticsListener.EventTime eventTime) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35983h(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo103a(AnalyticsListener.EventTime eventTime, float f) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36048a((AnalyticsListener) this, eventTime, f);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo102a(AnalyticsListener.EventTime eventTime, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36047a((AnalyticsListener) this, eventTime, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo101a(AnalyticsListener.EventTime eventTime, int i, int i2) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36046a((AnalyticsListener) this, eventTime, i, i2);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo100a(AnalyticsListener.EventTime eventTime, int i, int i2, int i3, float f) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36045a(this, eventTime, i, i2, i3, f);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo99a(AnalyticsListener.EventTime eventTime, int i, Format format) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36042a(this, eventTime, i, format);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo98a(AnalyticsListener.EventTime eventTime, int i, DecoderCounters decoderCounters) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36012b(this, eventTime, i, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo97a(AnalyticsListener.EventTime eventTime, int i, String str, long j) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36040a(this, eventTime, i, str, j);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo96a(AnalyticsListener.EventTime eventTime, long j) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36039a(this, eventTime, j);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo95a(AnalyticsListener.EventTime eventTime, long j, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36038a(this, eventTime, j, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo94a(AnalyticsListener.EventTime eventTime, Format format) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36011b(this, eventTime, format);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo93a(AnalyticsListener.EventTime eventTime, Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36010b(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo92a(AnalyticsListener.EventTime eventTime, @Nullable MediaItem mediaItem, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36034a((AnalyticsListener) this, eventTime, mediaItem, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo91a(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36033a(this, eventTime, mediaMetadata);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo90a(AnalyticsListener.EventTime eventTime, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36031a(this, eventTime, positionInfo, positionInfo2, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo89a(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36009b(this, eventTime, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo88a(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35997c(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo87a(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36027a(this, eventTime, loadEventInfo, mediaLoadData, iOException, z);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo86a(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36026a(this, eventTime, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo85a(AnalyticsListener.EventTime eventTime, Exception exc) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36006b(this, eventTime, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo84a(AnalyticsListener.EventTime eventTime, String str) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36005b(this, eventTime, str);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo83a(AnalyticsListener.EventTime eventTime, String str, long j) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36020a((AnalyticsListener) this, eventTime, str, j);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo82a(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36003b(this, eventTime, str, j, j2);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: a */
    public /* synthetic */ void mo81a(AnalyticsListener.EventTime eventTime, List<Metadata> list) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36018a(this, eventTime, list);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo80a(AnalyticsListener.EventTime eventTime, boolean z) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35995c(this, eventTime, z);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo79a(AnalyticsListener.EventTime eventTime, boolean z, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36001b(this, eventTime, z, i);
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

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: b */
    public /* synthetic */ void mo78b(AnalyticsListener.EventTime eventTime) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35994d(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo77b(AnalyticsListener.EventTime eventTime, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35999c(this, eventTime, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: b */
    public /* synthetic */ void mo76b(AnalyticsListener.EventTime eventTime, int i, DecoderCounters decoderCounters) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36041a(this, eventTime, i, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: b */
    public /* synthetic */ void mo75b(AnalyticsListener.EventTime eventTime, Format format) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36036a(this, eventTime, format);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo74b(AnalyticsListener.EventTime eventTime, Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36035a(this, eventTime, format, decoderReuseEvaluation);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo73b(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35998c(this, eventTime, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo72b(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36028a(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo71b(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36007b(this, eventTime, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo70b(AnalyticsListener.EventTime eventTime, Exception exc) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35991d(this, eventTime, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo69b(AnalyticsListener.EventTime eventTime, String str) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36021a(this, eventTime, str);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: b */
    public /* synthetic */ void mo68b(AnalyticsListener.EventTime eventTime, String str, long j) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36004b(this, eventTime, str, j);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo67b(AnalyticsListener.EventTime eventTime, String str, long j, long j2) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36019a(this, eventTime, str, j, j2);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: b */
    public /* synthetic */ void mo66b(AnalyticsListener.EventTime eventTime, boolean z) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35987e(this, eventTime, z);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: b */
    public /* synthetic */ void mo4b(boolean z) {
        C0777V.m36059b(this, z);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: c */
    public /* synthetic */ void mo65c(AnalyticsListener.EventTime eventTime) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35984g(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: c */
    public /* synthetic */ void mo64c(AnalyticsListener.EventTime eventTime, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36014b(this, eventTime, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: c */
    public /* synthetic */ void mo63c(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35992d(this, eventTime, decoderCounters);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: c */
    public /* synthetic */ void mo62c(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36008b(this, eventTime, loadEventInfo, mediaLoadData);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: c */
    public /* synthetic */ void mo61c(AnalyticsListener.EventTime eventTime, Exception exc) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36023a(this, eventTime, exc);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: c */
    public /* synthetic */ void mo60c(AnalyticsListener.EventTime eventTime, boolean z) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m36002b(this, eventTime, z);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: d */
    public /* synthetic */ void mo59d(AnalyticsListener.EventTime eventTime) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35989e(this, eventTime);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    @Deprecated
    /* renamed from: d */
    public /* synthetic */ void mo58d(AnalyticsListener.EventTime eventTime, int i) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35993d(this, eventTime, i);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    /* renamed from: e */
    public /* synthetic */ void mo57e(AnalyticsListener.EventTime eventTime) {
        p013c.p017b.p018a.p019a.p020a.AnalyticsListener.m35986f(this, eventTime);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getAudioSessionId() {
        return this.audioSessionId;
    }

    public int getBufferedPercentage() {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer == null) {
            return 0;
        }
        return simpleExoPlayer.m30795A();
    }

    public File getCacheDir() {
        return this.mCacheDir;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getCurrentPosition() {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer == null) {
            return 0L;
        }
        return simpleExoPlayer.getCurrentPosition();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public String getDataSource() {
        return this.mDataSource;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getDuration() {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer == null) {
            return 0L;
        }
        return simpleExoPlayer.getDuration();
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

    public MediaSource getMediaSource() {
        return this.mMediaSource;
    }

    public String getOverrideExtension() {
        return this.mOverrideExtension;
    }

    public DefaultRenderersFactory getRendererFactory() {
        return this.mRendererFactory;
    }

    public float getSpeed() {
        return this.mInternalPlayer.mo30226a().f14191c;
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

    public boolean isPreview() {
        return this.isPreview;
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onAudioDisabled(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        this.audioSessionId = 0;
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onAudioUnderrun(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onBandwidthEstimate(AnalyticsListener.EventTime eventTime, int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.text.TextOutput
    public void onCues(List<Cue> list) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDrmKeysLoaded(AnalyticsListener.EventTime eventTime) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDrmKeysRemoved(AnalyticsListener.EventTime eventTime) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDrmKeysRestored(AnalyticsListener.EventTime eventTime) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDrmSessionManagerError(AnalyticsListener.EventTime eventTime, Exception exc) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onDroppedVideoFrames(AnalyticsListener.EventTime eventTime, int i, long j) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onIsLoadingChanged(AnalyticsListener.EventTime eventTime, boolean z) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onIsLoadingChanged(boolean z) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onMetadata(AnalyticsListener.EventTime eventTime, Metadata metadata) {
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataOutput
    public void onMetadata(Metadata metadata) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onPlayWhenReadyChanged(AnalyticsListener.EventTime eventTime, boolean z, int i) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlayWhenReadyChanged(boolean z, int i) {
        if (!(this.isLastReportedPlayWhenReady == z && this.lastReportedPlaybackState == i)) {
            SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
            int A = simpleExoPlayer != null ? simpleExoPlayer.m30795A() : 0;
            if (this.isBuffering && (i == 3 || i == 4)) {
                notifyOnInfo(702, A);
                this.isBuffering = false;
            }
            if (this.isPreparing && i == 3) {
                notifyOnPrepared();
                this.isPreparing = false;
            }
            if (i == 2) {
                notifyOnInfo(701, A);
                this.isBuffering = true;
            } else if (i != 3 && i == 4) {
                notifyOnCompletion();
            }
        }
        this.isLastReportedPlayWhenReady = z;
        this.lastReportedPlaybackState = i;
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onPlaybackParametersChanged(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlaybackStateChanged(int i) {
        onPlayWhenReadyChanged(this.isLastReportedPlayWhenReady, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPlayerError(ExoPlaybackException exoPlaybackException) {
        notifyOnError(1, 1);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onPlayerError(AnalyticsListener.EventTime eventTime, ExoPlaybackException exoPlaybackException) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        notifyOnInfo(ON_POSITION_DISCOUNTINUITY, i);
        if (i == 1) {
            notifyOnSeekComplete();
        }
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onRenderedFirstFrame(AnalyticsListener.EventTime eventTime, Object obj, long j) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onRepeatModeChanged(int i) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onRepeatModeChanged(AnalyticsListener.EventTime eventTime, int i) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onShuffleModeChanged(AnalyticsListener.EventTime eventTime, boolean z) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onShuffleModeEnabledChanged(boolean z) {
    }

    @Override // com.google.android.exoplayer2.audio.AudioListener, com.google.android.exoplayer2.audio.AudioRendererEventListener
    public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        C0777V.m36057d(this, z);
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onTimelineChanged(AnalyticsListener.EventTime eventTime, int i) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onTracksChanged(AnalyticsListener.EventTime eventTime, TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
    }

    @Override // com.google.android.exoplayer2.analytics.AnalyticsListener
    public void onVideoSizeChanged(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
        int i = videoSize.f19765c;
        float f = videoSize.f19768f;
        this.mVideoWidth = (int) (i * f);
        int i2 = videoSize.f19766d;
        this.mVideoHeight = i2;
        notifyOnVideoSizeChanged((int) (i * f), i2, 1, 1);
        int i3 = videoSize.f19767e;
        if (i3 > 0) {
            notifyOnInfo(10001, i3);
        }
    }

    @Override // com.google.android.exoplayer2.video.VideoListener, com.google.android.exoplayer2.video.VideoRendererEventListener
    public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
        C0777V.m36065a(this, videoSize);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void pause() throws IllegalStateException {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.mo30192a(false);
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
        new Handler(Looper.myLooper()).post(new Runnable() { // from class: tv.danmaku.ijk.media.exo2.IjkExo2MediaPlayer.1
            @Override // java.lang.Runnable
            public void run() {
                IjkExo2MediaPlayer ijkExo2MediaPlayer = IjkExo2MediaPlayer.this;
                if (ijkExo2MediaPlayer.mTrackSelector == null) {
                    ijkExo2MediaPlayer.mTrackSelector = new DefaultTrackSelector(ijkExo2MediaPlayer.mAppContext);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer2 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer2.mEventLogger = new EventLogger(ijkExo2MediaPlayer2.mTrackSelector);
                IjkExo2MediaPlayer ijkExo2MediaPlayer3 = IjkExo2MediaPlayer.this;
                if (ijkExo2MediaPlayer3.mRendererFactory == null) {
                    ijkExo2MediaPlayer3.mRendererFactory = new DefaultRenderersFactory(ijkExo2MediaPlayer3.mAppContext);
                    IjkExo2MediaPlayer.this.mRendererFactory.m30737a(2);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer4 = IjkExo2MediaPlayer.this;
                if (ijkExo2MediaPlayer4.mLoadControl == null) {
                    ijkExo2MediaPlayer4.mLoadControl = new DefaultLoadControl();
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer5 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer5.mInternalPlayer = new SimpleExoPlayer.Builder(ijkExo2MediaPlayer5.mAppContext, ijkExo2MediaPlayer5.mRendererFactory).m30131a(Looper.myLooper()).m30128a(IjkExo2MediaPlayer.this.mTrackSelector).m30130a(IjkExo2MediaPlayer.this.mLoadControl).m30132a();
                IjkExo2MediaPlayer ijkExo2MediaPlayer6 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer6.mInternalPlayer.mo30182b((Player.Listener) ijkExo2MediaPlayer6);
                IjkExo2MediaPlayer ijkExo2MediaPlayer7 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer7.mInternalPlayer.m30200a((AnalyticsListener) ijkExo2MediaPlayer7);
                IjkExo2MediaPlayer ijkExo2MediaPlayer8 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer8.mInternalPlayer.mo30182b((Player.Listener) ijkExo2MediaPlayer8.mEventLogger);
                IjkExo2MediaPlayer ijkExo2MediaPlayer9 = IjkExo2MediaPlayer.this;
                PlaybackParameters playbackParameters = ijkExo2MediaPlayer9.mSpeedPlaybackParameters;
                if (playbackParameters != null) {
                    ijkExo2MediaPlayer9.mInternalPlayer.mo30216a(playbackParameters);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer10 = IjkExo2MediaPlayer.this;
                if (ijkExo2MediaPlayer10.isLooping) {
                    ijkExo2MediaPlayer10.mInternalPlayer.setRepeatMode(2);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer11 = IjkExo2MediaPlayer.this;
                Surface surface = ijkExo2MediaPlayer11.mSurface;
                if (surface != null) {
                    ijkExo2MediaPlayer11.mInternalPlayer.m30220a(surface);
                }
                IjkExo2MediaPlayer ijkExo2MediaPlayer12 = IjkExo2MediaPlayer.this;
                ijkExo2MediaPlayer12.mInternalPlayer.m30196a(ijkExo2MediaPlayer12.mMediaSource);
                IjkExo2MediaPlayer.this.mInternalPlayer.prepare();
                IjkExo2MediaPlayer.this.mInternalPlayer.mo30192a(false);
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
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.m30231P();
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
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.m30788a(j);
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

    public void setLoadControl(LoadControl loadControl) {
        this.mLoadControl = loadControl;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLogEnabled(boolean z) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLooping(boolean z) {
        this.isLooping = z;
    }

    public void setMediaSource(MediaSource mediaSource) {
        this.mMediaSource = mediaSource;
    }

    public void setOverrideExtension(String str) {
        this.mOverrideExtension = str;
    }

    public void setPreview(boolean z) {
        this.isPreview = z;
    }

    public void setRendererFactory(DefaultRenderersFactory defaultRenderersFactory) {
        this.mRendererFactory = defaultRenderersFactory;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setScreenOnWhilePlaying(boolean z) {
    }

    public void setSeekParameter(@Nullable SeekParameters seekParameters) {
        this.mInternalPlayer.m30213a(seekParameters);
    }

    public void setSpeed(@Size(min = 0) float f, @Size(min = 0) float f2) {
        PlaybackParameters playbackParameters = new PlaybackParameters(f, f2);
        this.mSpeedPlaybackParameters = playbackParameters;
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.mo30216a(playbackParameters);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setSurface(Surface surface) {
        this.mSurface = surface;
        if (this.mInternalPlayer != null) {
            if (surface != null && !surface.isValid()) {
                this.mSurface = null;
            }
            this.mInternalPlayer.m30220a(surface);
        }
    }

    public void setTrackSelector(MappingTrackSelector mappingTrackSelector) {
        this.mTrackSelector = mappingTrackSelector;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setVolume(float f, float f2) {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.m30225a((f + f2) / 2.0f);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setWakeMode(Context context, int i) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void start() throws IllegalStateException {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.mo30192a(true);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void stop() throws IllegalStateException {
        SimpleExoPlayer simpleExoPlayer = this.mInternalPlayer;
        if (simpleExoPlayer != null) {
            simpleExoPlayer.m30231P();
        }
    }

    public void stopPlayback() {
        this.mInternalPlayer.m30789G();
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
