package com.google.android.exoplayer2;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.AudioBecomingNoisyManager;
import com.google.android.exoplayer2.AudioFocusManager;
import com.google.android.exoplayer2.DefaultLivePlaybackSpeedControl;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.PlayerMessage;
import com.google.android.exoplayer2.StreamVolumeManager;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.audio.AudioListener;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.device.DeviceInfo;
import com.google.android.exoplayer2.device.DeviceListener;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataOutput;
import com.google.android.exoplayer2.source.DefaultMediaSourceFactory;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.ConditionVariable;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer;
import com.google.android.exoplayer2.video.VideoFrameMetadataListener;
import com.google.android.exoplayer2.video.VideoListener;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.android.exoplayer2.video.spherical.CameraMotionListener;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import de.robv.android.xposed.callbacks.XCallback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public class SimpleExoPlayer extends BasePlayer implements ExoPlayer, ExoPlayer.AudioComponent, ExoPlayer.VideoComponent, ExoPlayer.TextComponent, ExoPlayer.MetadataComponent, ExoPlayer.DeviceComponent {

    /* renamed from: A */
    public boolean f14238A;
    @Nullable

    /* renamed from: B */
    public TextureView f14239B;

    /* renamed from: C */
    public int f14240C;

    /* renamed from: D */
    public int f14241D;

    /* renamed from: E */
    public int f14242E;
    @Nullable

    /* renamed from: F */
    public DecoderCounters f14243F;
    @Nullable

    /* renamed from: G */
    public DecoderCounters f14244G;

    /* renamed from: H */
    public int f14245H;

    /* renamed from: I */
    public AudioAttributes f14246I;

    /* renamed from: J */
    public float f14247J;

    /* renamed from: K */
    public boolean f14248K;

    /* renamed from: L */
    public List<Cue> f14249L;

    /* renamed from: M */
    public boolean f14250M;

    /* renamed from: N */
    public boolean f14251N;
    @Nullable

    /* renamed from: O */
    public PriorityTaskManager f14252O;

    /* renamed from: P */
    public boolean f14253P;

    /* renamed from: Q */
    public boolean f14254Q;

    /* renamed from: R */
    public DeviceInfo f14255R;

    /* renamed from: S */
    public VideoSize f14256S;

    /* renamed from: b */
    public final Renderer[] f14257b;

    /* renamed from: c */
    public final ConditionVariable f14258c = new ConditionVariable();

    /* renamed from: d */
    public final Context f14259d;

    /* renamed from: e */
    public final ExoPlayerImpl f14260e;

    /* renamed from: f */
    public final ComponentListener f14261f;

    /* renamed from: g */
    public final FrameMetadataListener f14262g;

    /* renamed from: h */
    public final CopyOnWriteArraySet<VideoListener> f14263h;

    /* renamed from: i */
    public final CopyOnWriteArraySet<AudioListener> f14264i;

    /* renamed from: j */
    public final CopyOnWriteArraySet<TextOutput> f14265j;

    /* renamed from: k */
    public final CopyOnWriteArraySet<MetadataOutput> f14266k;

    /* renamed from: l */
    public final CopyOnWriteArraySet<DeviceListener> f14267l;

    /* renamed from: m */
    public final AnalyticsCollector f14268m;

    /* renamed from: n */
    public final AudioBecomingNoisyManager f14269n;

    /* renamed from: o */
    public final AudioFocusManager f14270o;

    /* renamed from: p */
    public final StreamVolumeManager f14271p;

    /* renamed from: q */
    public final WakeLockManager f14272q;

    /* renamed from: r */
    public final WifiLockManager f14273r;

    /* renamed from: s */
    public final long f14274s;
    @Nullable

    /* renamed from: t */
    public Format f14275t;
    @Nullable

    /* renamed from: u */
    public Format f14276u;
    @Nullable

    /* renamed from: v */
    public AudioTrack f14277v;
    @Nullable

    /* renamed from: w */
    public Object f14278w;
    @Nullable

    /* renamed from: x */
    public Surface f14279x;
    @Nullable

    /* renamed from: y */
    public SurfaceHolder f14280y;
    @Nullable

    /* renamed from: z */
    public SphericalGLSurfaceView f14281z;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public final Context f14282a;

        /* renamed from: b */
        public final RenderersFactory f14283b;

        /* renamed from: c */
        public Clock f14284c;

        /* renamed from: d */
        public long f14285d;

        /* renamed from: e */
        public TrackSelector f14286e;

        /* renamed from: f */
        public MediaSourceFactory f14287f;

        /* renamed from: g */
        public LoadControl f14288g;

        /* renamed from: h */
        public BandwidthMeter f14289h;

        /* renamed from: i */
        public AnalyticsCollector f14290i;

        /* renamed from: j */
        public Looper f14291j;
        @Nullable

        /* renamed from: k */
        public PriorityTaskManager f14292k;

        /* renamed from: l */
        public AudioAttributes f14293l;

        /* renamed from: m */
        public boolean f14294m;

        /* renamed from: n */
        public int f14295n;

        /* renamed from: o */
        public boolean f14296o;

        /* renamed from: p */
        public boolean f14297p;

        /* renamed from: q */
        public int f14298q;

        /* renamed from: r */
        public boolean f14299r;

        /* renamed from: s */
        public SeekParameters f14300s;

        /* renamed from: t */
        public LivePlaybackSpeedControl f14301t;

        /* renamed from: u */
        public long f14302u;

        /* renamed from: v */
        public long f14303v;

        /* renamed from: w */
        public boolean f14304w;

        /* renamed from: x */
        public boolean f14305x;

        public Builder(Context context, RenderersFactory renderersFactory) {
            this(context, renderersFactory, new DefaultExtractorsFactory());
        }

        public Builder(Context context, RenderersFactory renderersFactory, ExtractorsFactory extractorsFactory) {
            this(context, renderersFactory, new DefaultTrackSelector(context), new DefaultMediaSourceFactory(context, extractorsFactory), new DefaultLoadControl(), DefaultBandwidthMeter.m25986a(context), new AnalyticsCollector(Clock.f19436a));
        }

        /* renamed from: a */
        public Builder m30128a(TrackSelector trackSelector) {
            Assertions.m25710b(!this.f14305x);
            this.f14286e = trackSelector;
            return this;
        }

        /* renamed from: a */
        public Builder m30130a(LoadControl loadControl) {
            Assertions.m25710b(!this.f14305x);
            this.f14288g = loadControl;
            return this;
        }

        public Builder(Context context, RenderersFactory renderersFactory, TrackSelector trackSelector, MediaSourceFactory mediaSourceFactory, LoadControl loadControl, BandwidthMeter bandwidthMeter, AnalyticsCollector analyticsCollector) {
            this.f14282a = context;
            this.f14283b = renderersFactory;
            this.f14286e = trackSelector;
            this.f14287f = mediaSourceFactory;
            this.f14288g = loadControl;
            this.f14289h = bandwidthMeter;
            this.f14290i = analyticsCollector;
            this.f14291j = Util.m25277d();
            this.f14293l = AudioAttributes.f14541a;
            this.f14295n = 0;
            this.f14298q = 1;
            this.f14299r = true;
            this.f14300s = SeekParameters.f14235e;
            this.f14301t = new DefaultLivePlaybackSpeedControl.Builder().m30750a();
            this.f14284c = Clock.f19436a;
            this.f14302u = 500L;
            this.f14303v = 2000L;
        }

        /* renamed from: a */
        public Builder m30131a(Looper looper) {
            Assertions.m25710b(!this.f14305x);
            this.f14291j = looper;
            return this;
        }

        /* renamed from: a */
        public SimpleExoPlayer m30132a() {
            Assertions.m25710b(!this.f14305x);
            this.f14305x = true;
            return new SimpleExoPlayer(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class ComponentListener implements VideoRendererEventListener, AudioRendererEventListener, TextOutput, MetadataOutput, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.VideoSurfaceListener, AudioFocusManager.PlayerControl, AudioBecomingNoisyManager.EventListener, StreamVolumeManager.Listener, Player.EventListener, ExoPlayer.AudioOffloadListener {
        public ComponentListener() {
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo22a() {
            p013c.p017b.p018a.p019a.Player.m36103a(this);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo20a(int i) {
            p013c.p017b.p018a.p019a.Player.m36088b(this, i);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo50a(Format format) {
            p013c.p017b.p018a.p019a.p057q.VideoRendererEventListener.m35923a(this, format);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo16a(@Nullable MediaItem mediaItem, int i) {
            p013c.p017b.p018a.p019a.Player.m36100a(this, mediaItem, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo15a(MediaMetadata mediaMetadata) {
            p013c.p017b.p018a.p019a.Player.m36099a(this, mediaMetadata);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo14a(Player.Commands commands) {
            p013c.p017b.p018a.p019a.Player.m36097a(this, commands);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo13a(Player player, Player.Events events) {
            p013c.p017b.p018a.p019a.Player.m36095a(this, player, events);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo12a(Timeline timeline, int i) {
            p013c.p017b.p018a.p019a.Player.m36094a(this, timeline, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo11a(Timeline timeline, @Nullable Object obj, int i) {
            p013c.p017b.p018a.p019a.Player.m36093a(this, timeline, obj, i);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: a */
        public void mo48a(String str) {
            SimpleExoPlayer.this.f14268m.mo48a(str);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo9a(List<Metadata> list) {
            p013c.p017b.p018a.p019a.Player.m36091a(this, list);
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

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: b */
        public /* synthetic */ void mo5b(int i) {
            p013c.p017b.p018a.p019a.Player.m36085c(this, i);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        @Deprecated
        /* renamed from: b */
        public /* synthetic */ void mo45b(Format format) {
            p013c.p017b.p018a.p019a.p021b.AudioRendererEventListener.m35980a(this, format);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: b */
        public void mo44b(Exception exc) {
            SimpleExoPlayer.this.f14268m.mo44b(exc);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: b */
        public /* synthetic */ void mo4b(boolean z) {
            p013c.p017b.p018a.p019a.Player.m36087b(this, z);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: c */
        public void mo41c(Exception exc) {
            SimpleExoPlayer.this.f14268m.mo41c(exc);
        }

        @Override // com.google.android.exoplayer2.AudioFocusManager.PlayerControl
        /* renamed from: d */
        public void mo30102d(int i) {
            boolean q = SimpleExoPlayer.this.mo30139q();
            SimpleExoPlayer.this.m30190a(q, i, SimpleExoPlayer.m30170b(q, i));
        }

        @Override // com.google.android.exoplayer2.ExoPlayer.AudioOffloadListener
        /* renamed from: d */
        public /* synthetic */ void mo30101d(boolean z) {
            p013c.p017b.p018a.p019a.ExoPlayer.m36104a(this, z);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public void onAudioDecoderInitialized(String str, long j, long j2) {
            SimpleExoPlayer.this.f14268m.onAudioDecoderInitialized(str, j, j2);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public void onAudioDisabled(DecoderCounters decoderCounters) {
            SimpleExoPlayer.this.f14268m.onAudioDisabled(decoderCounters);
            SimpleExoPlayer.this.f14276u = null;
            SimpleExoPlayer.this.f14244G = null;
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public void onAudioEnabled(DecoderCounters decoderCounters) {
            SimpleExoPlayer.this.f14244G = decoderCounters;
            SimpleExoPlayer.this.f14268m.onAudioEnabled(decoderCounters);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public void onAudioInputFormatChanged(Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
            SimpleExoPlayer.this.f14276u = format;
            SimpleExoPlayer.this.f14268m.onAudioInputFormatChanged(format, decoderReuseEvaluation);
        }

        @Override // com.google.android.exoplayer2.text.TextOutput
        public void onCues(List<Cue> list) {
            SimpleExoPlayer.this.f14249L = list;
            Iterator it = SimpleExoPlayer.this.f14265j.iterator();
            while (it.hasNext()) {
                ((TextOutput) it.next()).onCues(list);
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public void onDroppedFrames(int i, long j) {
            SimpleExoPlayer.this.f14268m.onDroppedFrames(i, j);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public void onIsLoadingChanged(boolean z) {
            if (SimpleExoPlayer.this.f14252O == null) {
                return;
            }
            if (z && !SimpleExoPlayer.this.f14253P) {
                SimpleExoPlayer.this.f14252O.m25465a(0);
                SimpleExoPlayer.this.f14253P = true;
            } else if (!z && SimpleExoPlayer.this.f14253P) {
                SimpleExoPlayer.this.f14252O.m25462d(0);
                SimpleExoPlayer.this.f14253P = false;
            }
        }

        @Override // com.google.android.exoplayer2.metadata.MetadataOutput
        public void onMetadata(Metadata metadata) {
            SimpleExoPlayer.this.f14268m.onMetadata(metadata);
            SimpleExoPlayer.this.f14260e.m30695a(metadata);
            Iterator it = SimpleExoPlayer.this.f14266k.iterator();
            while (it.hasNext()) {
                ((MetadataOutput) it.next()).onMetadata(metadata);
            }
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public void onPlayWhenReadyChanged(boolean z, int i) {
            SimpleExoPlayer.this.m30228S();
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            p013c.p017b.p018a.p019a.Player.m36098a(this, playbackParameters);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public void onPlaybackStateChanged(int i) {
            SimpleExoPlayer.this.m30228S();
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlayerError(ExoPlaybackException exoPlaybackException) {
            p013c.p017b.p018a.p019a.Player.m36101a(this, exoPlaybackException);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            p013c.p017b.p018a.p019a.Player.m36096a(this, positionInfo, positionInfo2, i);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public void onRenderedFirstFrame(Object obj, long j) {
            SimpleExoPlayer.this.f14268m.onRenderedFirstFrame(obj, j);
            if (SimpleExoPlayer.this.f14278w == obj) {
                Iterator it = SimpleExoPlayer.this.f14263h.iterator();
                while (it.hasNext()) {
                    ((VideoListener) it.next()).mo6b();
                }
            }
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onRepeatModeChanged(int i) {
            p013c.p017b.p018a.p019a.Player.m36083d(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            p013c.p017b.p018a.p019a.Player.m36082d(this, z);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public void onSkipSilenceEnabledChanged(boolean z) {
            if (SimpleExoPlayer.this.f14248K != z) {
                SimpleExoPlayer.this.f14248K = z;
                SimpleExoPlayer.this.m30232O();
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            SimpleExoPlayer.this.m30221a(surfaceTexture);
            SimpleExoPlayer.this.m30187b(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            SimpleExoPlayer.this.m30193a((Object) null);
            SimpleExoPlayer.this.m30187b(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            SimpleExoPlayer.this.m30187b(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
            p013c.p017b.p018a.p019a.Player.m36092a(this, trackGroupArray, trackSelectionArray);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public void onVideoDecoderInitialized(String str, long j, long j2) {
            SimpleExoPlayer.this.f14268m.onVideoDecoderInitialized(str, j, j2);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public void onVideoDisabled(DecoderCounters decoderCounters) {
            SimpleExoPlayer.this.f14268m.onVideoDisabled(decoderCounters);
            SimpleExoPlayer.this.f14275t = null;
            SimpleExoPlayer.this.f14243F = null;
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public void onVideoEnabled(DecoderCounters decoderCounters) {
            SimpleExoPlayer.this.f14243F = decoderCounters;
            SimpleExoPlayer.this.f14268m.onVideoEnabled(decoderCounters);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public void onVideoInputFormatChanged(Format format, @Nullable DecoderReuseEvaluation decoderReuseEvaluation) {
            SimpleExoPlayer.this.f14275t = format;
            SimpleExoPlayer.this.f14268m.onVideoInputFormatChanged(format, decoderReuseEvaluation);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public void onVideoSizeChanged(VideoSize videoSize) {
            SimpleExoPlayer.this.f14256S = videoSize;
            SimpleExoPlayer.this.f14268m.onVideoSizeChanged(videoSize);
            Iterator it = SimpleExoPlayer.this.f14263h.iterator();
            while (it.hasNext()) {
                VideoListener videoListener = (VideoListener) it.next();
                videoListener.onVideoSizeChanged(videoSize);
                videoListener.mo18a(videoSize.f19765c, videoSize.f19766d, videoSize.f19767e, videoSize.f19768f);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            SimpleExoPlayer.this.m30187b(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (SimpleExoPlayer.this.f14238A) {
                SimpleExoPlayer.this.m30193a((Object) surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (SimpleExoPlayer.this.f14238A) {
                SimpleExoPlayer.this.m30193a((Object) null);
            }
            SimpleExoPlayer.this.m30187b(0, 0);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* renamed from: a */
        public void mo51a(long j, int i) {
            SimpleExoPlayer.this.f14268m.mo51a(j, i);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: b */
        public void mo43b(String str) {
            SimpleExoPlayer.this.f14268m.mo43b(str);
        }

        @Override // com.google.android.exoplayer2.StreamVolumeManager.Listener
        /* renamed from: c */
        public void mo30090c(int i) {
            DeviceInfo b = SimpleExoPlayer.m30177b(SimpleExoPlayer.this.f14271p);
            if (!b.equals(SimpleExoPlayer.this.f14255R)) {
                SimpleExoPlayer.this.f14255R = b;
                Iterator it = SimpleExoPlayer.this.f14267l.iterator();
                while (it.hasNext()) {
                    ((DeviceListener) it.next()).mo10a(b);
                }
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: a */
        public void mo52a(long j) {
            SimpleExoPlayer.this.f14268m.mo52a(j);
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.VideoSurfaceListener
        /* renamed from: b */
        public void mo25011b(Surface surface) {
            SimpleExoPlayer.this.m30193a((Object) surface);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: a */
        public void mo56a(int i, long j, long j2) {
            SimpleExoPlayer.this.f14268m.mo56a(i, j, j2);
        }

        @Override // com.google.android.exoplayer2.AudioBecomingNoisyManager.EventListener
        /* renamed from: b */
        public void mo30104b() {
            SimpleExoPlayer.this.m30190a(false, -1, 3);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* renamed from: a */
        public void mo49a(Exception exc) {
            SimpleExoPlayer.this.f14268m.mo49a(exc);
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.VideoSurfaceListener
        /* renamed from: a */
        public void mo25012a(Surface surface) {
            SimpleExoPlayer.this.m30193a((Object) null);
        }

        @Override // com.google.android.exoplayer2.AudioFocusManager.PlayerControl
        /* renamed from: a */
        public void mo30105a(float f) {
            SimpleExoPlayer.this.m30229R();
        }

        @Override // com.google.android.exoplayer2.ExoPlayer.AudioOffloadListener
        /* renamed from: c */
        public void mo30103c(boolean z) {
            SimpleExoPlayer.this.m30228S();
        }

        @Override // com.google.android.exoplayer2.StreamVolumeManager.Listener
        /* renamed from: a */
        public void mo30091a(int i, boolean z) {
            Iterator it = SimpleExoPlayer.this.f14267l.iterator();
            while (it.hasNext()) {
                ((DeviceListener) it.next()).mo17a(i, z);
            }
        }
    }

    public SimpleExoPlayer(Builder builder) {
        SimpleExoPlayer simpleExoPlayer;
        Throwable th;
        try {
            this.f14259d = builder.f14282a.getApplicationContext();
            this.f14268m = builder.f14290i;
            this.f14252O = builder.f14292k;
            this.f14246I = builder.f14293l;
            this.f14240C = builder.f14298q;
            this.f14248K = builder.f14297p;
            this.f14274s = builder.f14303v;
            this.f14261f = new ComponentListener();
            this.f14262g = new FrameMetadataListener();
            this.f14263h = new CopyOnWriteArraySet<>();
            this.f14264i = new CopyOnWriteArraySet<>();
            this.f14265j = new CopyOnWriteArraySet<>();
            this.f14266k = new CopyOnWriteArraySet<>();
            this.f14267l = new CopyOnWriteArraySet<>();
            Handler handler = new Handler(builder.f14291j);
            this.f14257b = builder.f14283b.mo26441a(handler, this.f14261f, this.f14261f, this.f14261f, this.f14261f);
            this.f14247J = 1.0f;
            if (Util.f19577a < 21) {
                this.f14245H = m30168c(0);
            } else {
                this.f14245H = C2980C.m30774a(this.f14259d);
            }
            this.f14249L = Collections.emptyList();
            this.f14250M = true;
            try {
                simpleExoPlayer = this;
                try {
                    simpleExoPlayer.f14260e = new ExoPlayerImpl(this.f14257b, builder.f14286e, builder.f14287f, builder.f14288g, builder.f14289h, this.f14268m, builder.f14299r, builder.f14300s, builder.f14301t, builder.f14302u, builder.f14304w, builder.f14284c, builder.f14291j, this, new Player.Commands.Builder().m30272a(15, 16, 17, 18, 19, 20, 21, 22).m30276a());
                    simpleExoPlayer.f14260e.mo30183b(simpleExoPlayer.f14261f);
                    simpleExoPlayer.f14260e.m30712a((ExoPlayer.AudioOffloadListener) simpleExoPlayer.f14261f);
                    if (builder.f14285d > 0) {
                        simpleExoPlayer.f14260e.m30685b(builder.f14285d);
                    }
                    simpleExoPlayer.f14269n = new AudioBecomingNoisyManager(builder.f14282a, handler, simpleExoPlayer.f14261f);
                    simpleExoPlayer.f14269n.m30814a(builder.f14296o);
                    simpleExoPlayer.f14270o = new AudioFocusManager(builder.f14282a, handler, simpleExoPlayer.f14261f);
                    simpleExoPlayer.f14270o.m30806b(builder.f14294m ? simpleExoPlayer.f14246I : null);
                    simpleExoPlayer.f14271p = new StreamVolumeManager(builder.f14282a, handler, simpleExoPlayer.f14261f);
                    simpleExoPlayer.f14271p.m30099a(Util.m25284c(simpleExoPlayer.f14246I.f14545e));
                    simpleExoPlayer.f14272q = new WakeLockManager(builder.f14282a);
                    simpleExoPlayer.f14272q.m30055a(builder.f14295n != 0);
                    simpleExoPlayer.f14273r = new WifiLockManager(builder.f14282a);
                    simpleExoPlayer.f14273r.m30052a(builder.f14295n == 2);
                    simpleExoPlayer.f14255R = m30177b(simpleExoPlayer.f14271p);
                    simpleExoPlayer.f14256S = VideoSize.f19763a;
                    simpleExoPlayer.m30223a(1, 102, Integer.valueOf(simpleExoPlayer.f14245H));
                    simpleExoPlayer.m30223a(2, 102, Integer.valueOf(simpleExoPlayer.f14245H));
                    simpleExoPlayer.m30223a(1, 3, simpleExoPlayer.f14246I);
                    simpleExoPlayer.m30223a(2, 4, Integer.valueOf(simpleExoPlayer.f14240C));
                    simpleExoPlayer.m30223a(1, 101, Boolean.valueOf(simpleExoPlayer.f14248K));
                    simpleExoPlayer.m30223a(2, 6, simpleExoPlayer.f14262g);
                    simpleExoPlayer.m30223a(6, 7, simpleExoPlayer.f14262g);
                    simpleExoPlayer.f14258c.m25685e();
                } catch (Throwable th2) {
                    th = th2;
                    simpleExoPlayer.f14258c.m25685e();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                simpleExoPlayer = this;
            }
        } catch (Throwable th4) {
            th = th4;
            simpleExoPlayer = this;
        }
    }

    /* renamed from: b */
    public static int m30170b(boolean z, int i) {
        return (!z || i == 1) ? 1 : 2;
    }

    /* renamed from: H */
    public void m30239H() {
        m30227T();
        m30230Q();
        m30193a((Object) null);
        m30187b(0, 0);
    }

    /* renamed from: I */
    public boolean m30238I() {
        m30227T();
        return this.f14260e.m30721I();
    }

    @Nullable
    /* renamed from: J */
    public DecoderCounters m30237J() {
        return this.f14244G;
    }

    @Nullable
    /* renamed from: K */
    public Format m30236K() {
        return this.f14276u;
    }

    /* renamed from: L */
    public int m30235L() {
        m30227T();
        return this.f14260e.m30719K();
    }

    @Nullable
    /* renamed from: M */
    public DecoderCounters m30234M() {
        return this.f14243F;
    }

    @Nullable
    /* renamed from: N */
    public Format m30233N() {
        return this.f14275t;
    }

    /* renamed from: O */
    public final void m30232O() {
        this.f14268m.onSkipSilenceEnabledChanged(this.f14248K);
        Iterator<AudioListener> it = this.f14264i.iterator();
        while (it.hasNext()) {
            it.next().onSkipSilenceEnabledChanged(this.f14248K);
        }
    }

    /* renamed from: P */
    public void m30231P() {
        AudioTrack audioTrack;
        m30227T();
        if (Util.f19577a < 21 && (audioTrack = this.f14277v) != null) {
            audioTrack.release();
            this.f14277v = null;
        }
        this.f14269n.m30814a(false);
        this.f14271p.m30093c();
        this.f14272q.m30054b(false);
        this.f14273r.m30051b(false);
        this.f14270o.m30801e();
        this.f14260e.m30718L();
        this.f14268m.m29981h();
        m30230Q();
        Surface surface = this.f14279x;
        if (surface != null) {
            surface.release();
            this.f14279x = null;
        }
        if (this.f14253P) {
            PriorityTaskManager priorityTaskManager = this.f14252O;
            Assertions.m25717a(priorityTaskManager);
            priorityTaskManager.m25462d(0);
            this.f14253P = false;
        }
        this.f14249L = Collections.emptyList();
        this.f14254Q = true;
    }

    /* renamed from: Q */
    public final void m30230Q() {
        if (this.f14281z != null) {
            this.f14260e.m30700a(this.f14262g).m30268a(XCallback.PRIORITY_HIGHEST).m30266a((Object) null).m30256j();
            this.f14281z.m25015b(this.f14261f);
            this.f14281z = null;
        }
        TextureView textureView = this.f14239B;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f14261f) {
                Log.m25592d("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f14239B.setSurfaceTextureListener(null);
            }
            this.f14239B = null;
        }
        SurfaceHolder surfaceHolder = this.f14280y;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f14261f);
            this.f14280y = null;
        }
    }

    /* renamed from: R */
    public final void m30229R() {
        m30223a(1, 2, Float.valueOf(this.f14247J * this.f14270o.m30803d()));
    }

    /* renamed from: S */
    public final void m30228S() {
        int playbackState = getPlaybackState();
        boolean z = true;
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                boolean I = m30238I();
                WakeLockManager wakeLockManager = this.f14272q;
                if (!mo30139q() || I) {
                    z = false;
                }
                wakeLockManager.m30054b(z);
                this.f14273r.m30051b(mo30139q());
                return;
            } else if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        this.f14272q.m30054b(false);
        this.f14273r.m30051b(false);
    }

    /* renamed from: T */
    public final void m30227T() {
        this.f14258c.m25688b();
        if (Thread.currentThread() != mo30145n().getThread()) {
            String a = Util.m25329a("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), mo30145n().getThread().getName());
            if (!this.f14250M) {
                Log.m25595b("SimpleExoPlayer", a, this.f14251N ? null : new IllegalStateException());
                this.f14251N = true;
                return;
            }
            throw new IllegalStateException(a);
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public long getCurrentPosition() {
        m30227T();
        return this.f14260e.getCurrentPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getDuration() {
        m30227T();
        return this.f14260e.getDuration();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackState() {
        m30227T();
        return this.f14260e.getPlaybackState();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRepeatMode() {
        m30227T();
        return this.f14260e.getRepeatMode();
    }

    @Override // com.google.android.exoplayer2.Player
    public void prepare() {
        m30227T();
        boolean q = mo30139q();
        int a = this.f14270o.m30809a(q, 2);
        m30190a(q, a, m30170b(q, a));
        this.f14260e.prepare();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: q */
    public boolean mo30139q() {
        m30227T();
        return this.f14260e.mo30139q();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: r */
    public int mo30138r() {
        m30227T();
        return this.f14260e.mo30138r();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: s */
    public int mo30137s() {
        m30227T();
        return this.f14260e.mo30137s();
    }

    @Override // com.google.android.exoplayer2.Player
    public void setRepeatMode(int i) {
        m30227T();
        this.f14260e.setRepeatMode(i);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: t */
    public long mo30136t() {
        m30227T();
        return this.f14260e.mo30136t();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: v */
    public long mo30135v() {
        m30227T();
        return this.f14260e.mo30135v();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: x */
    public boolean mo30134x() {
        m30227T();
        return this.f14260e.mo30134x();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: y */
    public long mo30133y() {
        m30227T();
        return this.f14260e.mo30133y();
    }

    /* renamed from: c */
    public void m30167c(@Nullable SurfaceHolder surfaceHolder) {
        m30227T();
        if (surfaceHolder == null) {
            m30239H();
            return;
        }
        m30230Q();
        this.f14238A = true;
        this.f14280y = surfaceHolder;
        surfaceHolder.addCallback(this.f14261f);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            m30193a((Object) null);
            m30187b(0, 0);
            return;
        }
        m30193a((Object) surface);
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        m30187b(surfaceFrame.width(), surfaceFrame.height());
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    @Nullable
    /* renamed from: d */
    public TrackSelector mo30164d() {
        m30227T();
        return this.f14260e.mo30164d();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: e */
    public List<Metadata> mo30162e() {
        m30227T();
        return this.f14260e.mo30162e();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: g */
    public int mo30159g() {
        m30227T();
        return this.f14260e.mo30159g();
    }

    @Override // com.google.android.exoplayer2.Player
    @Nullable
    /* renamed from: h */
    public ExoPlaybackException mo30157h() {
        m30227T();
        return this.f14260e.mo30157h();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: i */
    public List<Cue> mo30155i() {
        m30227T();
        return this.f14249L;
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: j */
    public int mo30153j() {
        m30227T();
        return this.f14260e.mo30153j();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: k */
    public int mo30151k() {
        m30227T();
        return this.f14260e.mo30151k();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: l */
    public TrackGroupArray mo30149l() {
        m30227T();
        return this.f14260e.mo30149l();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: m */
    public Timeline mo30147m() {
        m30227T();
        return this.f14260e.mo30147m();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: n */
    public Looper mo30145n() {
        return this.f14260e.mo30145n();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: o */
    public TrackSelectionArray mo30143o() {
        m30227T();
        return this.f14260e.mo30143o();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: p */
    public Player.Commands mo30141p() {
        m30227T();
        return this.f14260e.mo30141p();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo30185b(@Nullable SurfaceView surfaceView) {
        m30227T();
        m30219a(surfaceView == null ? null : surfaceView.getHolder());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class FrameMetadataListener implements VideoFrameMetadataListener, CameraMotionListener, PlayerMessage.Target {
        @Nullable

        /* renamed from: a */
        public VideoFrameMetadataListener f14306a;
        @Nullable

        /* renamed from: b */
        public CameraMotionListener f14307b;
        @Nullable

        /* renamed from: c */
        public VideoFrameMetadataListener f14308c;
        @Nullable

        /* renamed from: d */
        public CameraMotionListener f14309d;

        public FrameMetadataListener() {
        }

        @Override // com.google.android.exoplayer2.PlayerMessage.Target
        /* renamed from: a */
        public void mo25070a(int i, @Nullable Object obj) {
            if (i == 6) {
                this.f14306a = (VideoFrameMetadataListener) obj;
            } else if (i == 7) {
                this.f14307b = (CameraMotionListener) obj;
            } else if (i == 10000) {
                SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
                if (sphericalGLSurfaceView == null) {
                    this.f14308c = null;
                    this.f14309d = null;
                    return;
                }
                this.f14308c = sphericalGLSurfaceView.getVideoFrameMetadataListener();
                this.f14309d = sphericalGLSurfaceView.getCameraMotionListener();
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoFrameMetadataListener
        /* renamed from: a */
        public void mo25028a(long j, long j2, Format format, @Nullable MediaFormat mediaFormat) {
            VideoFrameMetadataListener videoFrameMetadataListener = this.f14308c;
            if (videoFrameMetadataListener != null) {
                videoFrameMetadataListener.mo25028a(j, j2, format, mediaFormat);
            }
            VideoFrameMetadataListener videoFrameMetadataListener2 = this.f14306a;
            if (videoFrameMetadataListener2 != null) {
                videoFrameMetadataListener2.mo25028a(j, j2, format, mediaFormat);
            }
        }

        @Override // com.google.android.exoplayer2.video.spherical.CameraMotionListener
        /* renamed from: a */
        public void mo25027a(long j, float[] fArr) {
            CameraMotionListener cameraMotionListener = this.f14309d;
            if (cameraMotionListener != null) {
                cameraMotionListener.mo25027a(j, fArr);
            }
            CameraMotionListener cameraMotionListener2 = this.f14307b;
            if (cameraMotionListener2 != null) {
                cameraMotionListener2.mo25027a(j, fArr);
            }
        }

        @Override // com.google.android.exoplayer2.video.spherical.CameraMotionListener
        /* renamed from: a */
        public void mo25030a() {
            CameraMotionListener cameraMotionListener = this.f14309d;
            if (cameraMotionListener != null) {
                cameraMotionListener.mo25030a();
            }
            CameraMotionListener cameraMotionListener2 = this.f14307b;
            if (cameraMotionListener2 != null) {
                cameraMotionListener2.mo25030a();
            }
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo30184b(@Nullable TextureView textureView) {
        m30227T();
        if (textureView != null && textureView == this.f14239B) {
            m30239H();
        }
    }

    @Deprecated
    /* renamed from: b */
    public void m30176b(AudioListener audioListener) {
        this.f14264i.remove(audioListener);
    }

    @Deprecated
    /* renamed from: b */
    public void m30172b(VideoListener videoListener) {
        this.f14263h.remove(videoListener);
    }

    @Deprecated
    /* renamed from: b */
    public void m30173b(TextOutput textOutput) {
        this.f14265j.remove(textOutput);
    }

    @Deprecated
    /* renamed from: b */
    public void m30174b(MetadataOutput metadataOutput) {
        this.f14266k.remove(metadataOutput);
    }

    /* renamed from: a */
    public void m30220a(@Nullable Surface surface) {
        m30227T();
        m30230Q();
        m30193a((Object) surface);
        int i = surface == null ? 0 : -1;
        m30187b(i, i);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo30182b(Player.Listener listener) {
        Assertions.m25717a(listener);
        m30199a((AudioListener) listener);
        m30194a((VideoListener) listener);
        m30195a((TextOutput) listener);
        m30197a((MetadataOutput) listener);
        m30198a((DeviceListener) listener);
        mo30183b((Player.EventListener) listener);
    }

    @Override // com.google.android.exoplayer2.Player
    @Deprecated
    /* renamed from: c */
    public void mo30165c(boolean z) {
        m30227T();
        this.f14270o.m30809a(mo30139q(), 1);
        this.f14260e.mo30165c(z);
        this.f14249L = Collections.emptyList();
    }

    /* renamed from: a */
    public void m30219a(@Nullable SurfaceHolder surfaceHolder) {
        m30227T();
        if (surfaceHolder != null && surfaceHolder == this.f14280y) {
            m30239H();
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: c */
    public long mo30169c() {
        m30227T();
        return this.f14260e.mo30169c();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo30218a(@Nullable SurfaceView surfaceView) {
        m30227T();
        if (surfaceView instanceof VideoDecoderOutputBufferRenderer) {
            m30230Q();
            m30193a((Object) surfaceView);
            m30186b(surfaceView.getHolder());
        } else if (surfaceView instanceof SphericalGLSurfaceView) {
            m30230Q();
            this.f14281z = (SphericalGLSurfaceView) surfaceView;
            this.f14260e.m30700a(this.f14262g).m30268a(XCallback.PRIORITY_HIGHEST).m30266a(this.f14281z).m30256j();
            this.f14281z.m25019a(this.f14261f);
            m30193a((Object) this.f14281z.getVideoSurface());
            m30186b(surfaceView.getHolder());
        } else {
            m30167c(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    @Override // com.google.android.exoplayer2.Player
    @Deprecated
    /* renamed from: b */
    public void mo30183b(Player.EventListener eventListener) {
        Assertions.m25717a(eventListener);
        this.f14260e.mo30183b(eventListener);
    }

    /* renamed from: c */
    public final int m30168c(int i) {
        AudioTrack audioTrack = this.f14277v;
        if (!(audioTrack == null || audioTrack.getAudioSessionId() == i)) {
            this.f14277v.release();
            this.f14277v = null;
        }
        if (this.f14277v == null) {
            this.f14277v = new AudioTrack(3, 4000, 4, 2, 2, 0, i);
        }
        return this.f14277v.getAudioSessionId();
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public void mo30171b(boolean z) {
        m30227T();
        this.f14260e.mo30171b(z);
    }

    /* renamed from: b */
    public int m30188b(int i) {
        m30227T();
        return this.f14260e.m30687b(i);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: b */
    public boolean mo30189b() {
        m30227T();
        return this.f14260e.mo30189b();
    }

    @Deprecated
    /* renamed from: b */
    public void m30175b(DeviceListener deviceListener) {
        this.f14267l.remove(deviceListener);
    }

    /* renamed from: b */
    public final void m30186b(SurfaceHolder surfaceHolder) {
        this.f14238A = false;
        this.f14280y = surfaceHolder;
        this.f14280y.addCallback(this.f14261f);
        Surface surface = this.f14280y.getSurface();
        if (surface == null || !surface.isValid()) {
            m30187b(0, 0);
            return;
        }
        Rect surfaceFrame = this.f14280y.getSurfaceFrame();
        m30187b(surfaceFrame.width(), surfaceFrame.height());
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo30217a(@Nullable TextureView textureView) {
        m30227T();
        if (textureView == null) {
            m30239H();
            return;
        }
        m30230Q();
        this.f14239B = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            Log.m25592d("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f14261f);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            m30193a((Object) null);
            m30187b(0, 0);
            return;
        }
        m30221a(surfaceTexture);
        m30187b(textureView.getWidth(), textureView.getHeight());
    }

    /* renamed from: b */
    public final void m30187b(int i, int i2) {
        if (i != this.f14241D || i2 != this.f14242E) {
            this.f14241D = i;
            this.f14242E = i2;
            this.f14268m.mo19a(i, i2);
            Iterator<VideoListener> it = this.f14263h.iterator();
            while (it.hasNext()) {
                it.next().mo19a(i, i2);
            }
        }
    }

    /* renamed from: b */
    public static DeviceInfo m30177b(StreamVolumeManager streamVolumeManager) {
        return new DeviceInfo(0, streamVolumeManager.m30096b(), streamVolumeManager.m30100a());
    }

    @Deprecated
    /* renamed from: a */
    public void m30199a(AudioListener audioListener) {
        Assertions.m25717a(audioListener);
        this.f14264i.add(audioListener);
    }

    /* renamed from: a */
    public void m30225a(float f) {
        m30227T();
        float a = Util.m25364a(f, 0.0f, 1.0f);
        if (this.f14247J != a) {
            this.f14247J = a;
            m30229R();
            this.f14268m.mo21a(a);
            Iterator<AudioListener> it = this.f14264i.iterator();
            while (it.hasNext()) {
                it.next().mo21a(a);
            }
        }
    }

    /* renamed from: a */
    public void m30200a(AnalyticsListener analyticsListener) {
        Assertions.m25717a(analyticsListener);
        this.f14268m.m30018a(analyticsListener);
    }

    @Deprecated
    /* renamed from: a */
    public void m30194a(VideoListener videoListener) {
        Assertions.m25717a(videoListener);
        this.f14263h.add(videoListener);
    }

    @Deprecated
    /* renamed from: a */
    public void m30195a(TextOutput textOutput) {
        Assertions.m25717a(textOutput);
        this.f14265j.add(textOutput);
    }

    @Deprecated
    /* renamed from: a */
    public void m30197a(MetadataOutput metadataOutput) {
        Assertions.m25717a(metadataOutput);
        this.f14266k.add(metadataOutput);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo30214a(Player.Listener listener) {
        Assertions.m25717a(listener);
        m30176b((AudioListener) listener);
        m30172b((VideoListener) listener);
        m30173b((TextOutput) listener);
        m30174b((MetadataOutput) listener);
        m30175b((DeviceListener) listener);
        mo30215a((Player.EventListener) listener);
    }

    @Override // com.google.android.exoplayer2.Player
    @Deprecated
    /* renamed from: a */
    public void mo30215a(Player.EventListener eventListener) {
        this.f14260e.mo30215a(eventListener);
    }

    /* renamed from: a */
    public void m30196a(MediaSource mediaSource) {
        m30227T();
        this.f14260e.m30694a(mediaSource);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo30224a(int i, int i2) {
        m30227T();
        this.f14260e.mo30224a(i, i2);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo30192a(boolean z) {
        m30227T();
        int a = this.f14270o.m30809a(z, getPlaybackState());
        m30190a(z, a, m30170b(z, a));
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo30222a(int i, long j) {
        m30227T();
        this.f14268m.m29983g();
        this.f14260e.mo30222a(i, j);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public void mo30216a(PlaybackParameters playbackParameters) {
        m30227T();
        this.f14260e.mo30216a(playbackParameters);
    }

    @Override // com.google.android.exoplayer2.Player
    /* renamed from: a */
    public PlaybackParameters mo30226a() {
        m30227T();
        return this.f14260e.mo30226a();
    }

    /* renamed from: a */
    public void m30213a(@Nullable SeekParameters seekParameters) {
        m30227T();
        this.f14260e.m30699a(seekParameters);
    }

    @Deprecated
    /* renamed from: a */
    public void m30198a(DeviceListener deviceListener) {
        Assertions.m25717a(deviceListener);
        this.f14267l.add(deviceListener);
    }

    /* renamed from: a */
    public final void m30221a(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        m30193a((Object) surface);
        this.f14279x = surface;
    }

    /* renamed from: a */
    public final void m30193a(@Nullable Object obj) {
        Renderer[] rendererArr;
        ArrayList<PlayerMessage> arrayList = new ArrayList();
        for (Renderer renderer : this.f14257b) {
            if (renderer.getTrackType() == 2) {
                arrayList.add(this.f14260e.m30700a(renderer).m30268a(1).m30266a(obj).m30256j());
            }
        }
        Object obj2 = this.f14278w;
        if (!(obj2 == null || obj2 == obj)) {
            try {
                for (PlayerMessage playerMessage : arrayList) {
                    playerMessage.m30267a(this.f14274s);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                this.f14260e.m30689a(false, ExoPlaybackException.m30726a(new ExoTimeoutException(3)));
            }
            Object obj3 = this.f14278w;
            Surface surface = this.f14279x;
            if (obj3 == surface) {
                surface.release();
                this.f14279x = null;
            }
        }
        this.f14278w = obj;
    }

    /* renamed from: a */
    public final void m30190a(boolean z, int i, int i2) {
        int i3 = 0;
        boolean z2 = z && i != -1;
        if (z2 && i != 1) {
            i3 = 1;
        }
        this.f14260e.m30690a(z2, i3, i2);
    }

    /* renamed from: a */
    public final void m30223a(int i, int i2, @Nullable Object obj) {
        Renderer[] rendererArr;
        for (Renderer renderer : this.f14257b) {
            if (renderer.getTrackType() == i) {
                this.f14260e.m30700a(renderer).m30268a(i2).m30266a(obj).m30256j();
            }
        }
    }
}
