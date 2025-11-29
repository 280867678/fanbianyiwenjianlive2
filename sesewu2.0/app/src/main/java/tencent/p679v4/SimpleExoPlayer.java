package tencent.p679v4;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import tencent.p025a5.DeviceInfo;
import tencent.p025a5.DeviceListener;
import tencent.p027a7.CameraMotionListener;
import tencent.p340k6.Cue;
import tencent.p340k6.TextOutput;
import tencent.p525q5.Metadata;
import tencent.p525q5.MetadataOutput;
import tencent.p583s1.outline;
import tencent.p650u6.TrackSelectionArray;
import tencent.p650u6.TrackSelector;
import tencent.p679v4.AudioBecomingNoisyManager;
import tencent.p679v4.AudioFocusManager;
import tencent.p679v4.C5768v0;
import tencent.p679v4.ExoPlayer;
import tencent.p679v4.ExoPlayerImpl;
import tencent.p679v4.MediaMetadata;
import tencent.p679v4.MediaSourceList;
import tencent.p679v4.Player;
import tencent.p679v4.PlayerMessage;
import tencent.p679v4.StreamVolumeManager;
import tencent.p681v6.C5817h0;
import tencent.p710w4.AnalyticsCollector;
import tencent.p710w4.AnalyticsListener;
import tencent.p712w6.BandwidthMeter;
import tencent.p741x4.AudioAttributes;
import tencent.p741x4.AudioListener;
import tencent.p741x4.AudioRendererEventListener;
import tencent.p774y6.AbstractC6953h;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ConditionVariable;
import tencent.p774y6.ExoFlags;
import tencent.p774y6.ListenerSet;
import tencent.p774y6.SystemHandlerWrapper;
import tencent.p803z4.DecoderCounters;
import tencent.p803z4.DecoderReuseEvaluation;
import tencent.p804z5.AbstractC7134d0;
import tencent.p804z5.MediaSourceFactory;
import tencent.p804z5.ShuffleOrder;
import tencent.p804z5.TrackGroupArray;
import tencent.p805z6.VideoDecoderOutputBufferRenderer;
import tencent.p805z6.VideoFrameMetadataListener;
import tencent.p805z6.VideoListener;
import tencent.p805z6.VideoRendererEventListener;
import tencent.p805z6.VideoSize;

/* renamed from: tencent.v4.x1 */
/* loaded from: classes.dex */
public class SimpleExoPlayer extends BasePlayer implements ExoPlayer {

    /* renamed from: A */
    public int f22128A;

    /* renamed from: B */
    public int f22129B;

    /* renamed from: C */
    public int f22130C;

    /* renamed from: D */
    public int f22131D;

    /* renamed from: E */
    public AudioAttributes f22132E;

    /* renamed from: F */
    public float f22133F;

    /* renamed from: G */
    public boolean f22134G;

    /* renamed from: H */
    public List<Cue> f22135H;

    /* renamed from: I */
    public boolean f22136I;

    /* renamed from: J */
    public boolean f22137J;

    /* renamed from: K */
    public boolean f22138K;

    /* renamed from: L */
    public DeviceInfo f22139L;

    /* renamed from: b */
    public final Renderer[] f22140b;

    /* renamed from: c */
    public final ConditionVariable f22141c = new ConditionVariable();

    /* renamed from: d */
    public final Context f22142d;

    /* renamed from: e */
    public final ExoPlayerImpl f22143e;

    /* renamed from: f */
    public final SurfaceHolder$CallbackC5780c f22144f;

    /* renamed from: g */
    public final C5781d f22145g;

    /* renamed from: h */
    public final CopyOnWriteArraySet<VideoListener> f22146h;

    /* renamed from: i */
    public final CopyOnWriteArraySet<AudioListener> f22147i;

    /* renamed from: j */
    public final CopyOnWriteArraySet<TextOutput> f22148j;

    /* renamed from: k */
    public final CopyOnWriteArraySet<MetadataOutput> f22149k;

    /* renamed from: l */
    public final CopyOnWriteArraySet<DeviceListener> f22150l;

    /* renamed from: m */
    public final AnalyticsCollector f22151m;

    /* renamed from: n */
    public final AudioBecomingNoisyManager f22152n;

    /* renamed from: o */
    public final AudioFocusManager f22153o;

    /* renamed from: p */
    public final StreamVolumeManager f22154p;

    /* renamed from: q */
    public final WakeLockManager f22155q;

    /* renamed from: r */
    public final WifiLockManager f22156r;

    /* renamed from: s */
    public final long f22157s;

    /* renamed from: t */
    public AudioTrack f22158t;

    /* renamed from: u */
    public Object f22159u;

    /* renamed from: v */
    public Surface f22160v;

    /* renamed from: w */
    public SurfaceHolder f22161w;

    /* renamed from: x */
    public SphericalGLSurfaceView f22162x;

    /* renamed from: y */
    public boolean f22163y;

    /* renamed from: z */
    public TextureView f22164z;

    /* compiled from: SimpleExoPlayer.java */
    /* renamed from: tencent.v4.x1$b */
    /* loaded from: classes.dex */
    public static final class C5779b {

        /* renamed from: a */
        public final Context f22165a;

        /* renamed from: b */
        public final RenderersFactory f22166b;

        /* renamed from: d */
        public TrackSelector f22168d;

        /* renamed from: e */
        public MediaSourceFactory f22169e;

        /* renamed from: f */
        public LoadControl f22170f;

        /* renamed from: g */
        public BandwidthMeter f22171g;

        /* renamed from: h */
        public AnalyticsCollector f22172h;

        /* renamed from: q */
        public boolean f22181q;

        /* renamed from: i */
        public Looper f22173i = C6958m0.m609t();

        /* renamed from: j */
        public AudioAttributes f22174j = AudioAttributes.f25038f;

        /* renamed from: k */
        public int f22175k = 1;

        /* renamed from: l */
        public boolean f22176l = true;

        /* renamed from: m */
        public SeekParameters f22177m = SeekParameters.f22124d;

        /* renamed from: n */
        public LivePlaybackSpeedControl f22178n = new DefaultLivePlaybackSpeedControl(0.97f, 1.03f, 1000, 1.0E-7f, C.m2788b(20), C.m2788b(500), 0.999f, null);

        /* renamed from: c */
        public AbstractC6953h f22167c = AbstractC6953h.f26316a;

        /* renamed from: o */
        public long f22179o = 500;

        /* renamed from: p */
        public long f22180p = 2000;

        public C5779b(Context context, RenderersFactory v1Var, TrackSelector mVar, MediaSourceFactory f0Var, LoadControl c1Var, BandwidthMeter eVar, AnalyticsCollector f1Var) {
            this.f22165a = context;
            this.f22166b = v1Var;
            this.f22168d = mVar;
            this.f22169e = f0Var;
            this.f22170f = c1Var;
            this.f22171g = eVar;
            this.f22172h = f1Var;
        }
    }

    /* compiled from: SimpleExoPlayer.java */
    /* renamed from: tencent.v4.x1$c */
    /* loaded from: classes.dex */
    public final class SurfaceHolder$CallbackC5780c implements VideoRendererEventListener, AudioRendererEventListener, TextOutput, MetadataOutput, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.AbstractC0333b, AudioFocusManager.AbstractC5734b, AudioBecomingNoisyManager.AbstractC5731b, StreamVolumeManager.AbstractC5786b, Player.AbstractC5751c, ExoPlayer.AbstractC5762a {
        public SurfaceHolder$CallbackC5780c(C5778a aVar) {
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.AbstractC0333b
        /* renamed from: a */
        public void mo2589a(Surface surface) {
            SimpleExoPlayer.this.m2614d0(null);
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.AbstractC0333b
        /* renamed from: b */
        public void mo2588b(Surface surface) {
            SimpleExoPlayer.this.m2614d0(surface);
        }

        @Override // tencent.p679v4.ExoPlayer.AbstractC5762a
        /* renamed from: d */
        public void mo2587d(boolean z) {
            SimpleExoPlayer.m2629R(SimpleExoPlayer.this);
        }

        @Override // tencent.p741x4.AudioRendererEventListener
        public void onAudioCodecError(Exception exc) {
            SimpleExoPlayer.this.f22151m.onAudioCodecError(exc);
        }

        @Override // tencent.p741x4.AudioRendererEventListener
        public void onAudioDecoderInitialized(String str, long j, long j2) {
            SimpleExoPlayer.this.f22151m.onAudioDecoderInitialized(str, j, j2);
        }

        @Override // tencent.p741x4.AudioRendererEventListener
        public void onAudioDecoderReleased(String str) {
            SimpleExoPlayer.this.f22151m.onAudioDecoderReleased(str);
        }

        @Override // tencent.p741x4.AudioRendererEventListener
        public void onAudioDisabled(DecoderCounters dVar) {
            SimpleExoPlayer.this.f22151m.onAudioDisabled(dVar);
            Objects.requireNonNull(SimpleExoPlayer.this);
            Objects.requireNonNull(SimpleExoPlayer.this);
        }

        @Override // tencent.p741x4.AudioRendererEventListener
        public void onAudioEnabled(DecoderCounters dVar) {
            Objects.requireNonNull(SimpleExoPlayer.this);
            SimpleExoPlayer.this.f22151m.onAudioEnabled(dVar);
        }

        @Override // tencent.p741x4.AudioRendererEventListener
        public void onAudioInputFormatChanged(Format y0Var, DecoderReuseEvaluation gVar) {
            Objects.requireNonNull(SimpleExoPlayer.this);
            SimpleExoPlayer.this.f22151m.onAudioInputFormatChanged(y0Var, gVar);
        }

        @Override // tencent.p741x4.AudioRendererEventListener
        public void onAudioPositionAdvancing(long j) {
            SimpleExoPlayer.this.f22151m.onAudioPositionAdvancing(j);
        }

        @Override // tencent.p741x4.AudioRendererEventListener
        public void onAudioSinkError(Exception exc) {
            SimpleExoPlayer.this.f22151m.onAudioSinkError(exc);
        }

        @Override // tencent.p741x4.AudioRendererEventListener
        public void onAudioUnderrun(int i, long j, long j2) {
            SimpleExoPlayer.this.f22151m.onAudioUnderrun(i, j, j2);
        }

        @Override // tencent.p340k6.TextOutput
        public void onCues(List<Cue> list) {
            SimpleExoPlayer x1Var = SimpleExoPlayer.this;
            x1Var.f22135H = list;
            Iterator<TextOutput> it = x1Var.f22148j.iterator();
            while (it.hasNext()) {
                it.next().onCues(list);
            }
        }

        @Override // tencent.p805z6.VideoRendererEventListener
        public void onDroppedFrames(int i, long j) {
            SimpleExoPlayer.this.f22151m.onDroppedFrames(i, j);
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        public void onIsLoadingChanged(boolean z) {
            Objects.requireNonNull(SimpleExoPlayer.this);
        }

        @Override // tencent.p525q5.MetadataOutput
        public void onMetadata(Metadata aVar) {
            SimpleExoPlayer.this.f22151m.onMetadata(aVar);
            final ExoPlayerImpl t0Var = SimpleExoPlayer.this.f22143e;
            MediaMetadata.C5728b bVar = new MediaMetadata.C5728b(t0Var.f22019B, null);
            int i = 0;
            while (true) {
                Metadata.AbstractC4477b[] bVarArr = aVar.f17734a;
                if (i >= bVarArr.length) {
                    break;
                }
                bVarArr[i].mo2532f(bVar);
                i++;
            }
            MediaMetadata a = bVar.m2840a();
            if (!a.equals(t0Var.f22019B)) {
                t0Var.f22019B = a;
                ListenerSet<Player.AbstractC5751c> tVar = t0Var.f22030i;
                tVar.m590b(15, new ListenerSet.AbstractC6964a() { // from class: tencent.v4.q
                    @Override // tencent.p774y6.ListenerSet.AbstractC6964a
                    /* renamed from: a */
                    public final void mo588a(Object obj) {
                        ((Player.AbstractC5751c) obj).onMediaMetadataChanged(ExoPlayerImpl.this.f22019B);
                    }
                });
                tVar.m591a();
            }
            Iterator<MetadataOutput> it = SimpleExoPlayer.this.f22149k.iterator();
            while (it.hasNext()) {
                it.next().onMetadata(aVar);
            }
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        public void onPlayWhenReadyChanged(boolean z, int i) {
            SimpleExoPlayer.m2629R(SimpleExoPlayer.this);
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        public void onPlaybackStateChanged(int i) {
            SimpleExoPlayer.m2629R(SimpleExoPlayer.this);
        }

        @Override // tencent.p805z6.VideoRendererEventListener
        public void onRenderedFirstFrame(Object obj, long j) {
            SimpleExoPlayer.this.f22151m.onRenderedFirstFrame(obj, j);
            SimpleExoPlayer x1Var = SimpleExoPlayer.this;
            if (x1Var.f22159u == obj) {
                Iterator<VideoListener> it = x1Var.f22146h.iterator();
                while (it.hasNext()) {
                    it.next().onRenderedFirstFrame();
                }
            }
        }

        @Override // tencent.p741x4.AudioRendererEventListener
        public void onSkipSilenceEnabledChanged(boolean z) {
            SimpleExoPlayer x1Var = SimpleExoPlayer.this;
            if (x1Var.f22134G != z) {
                x1Var.f22134G = z;
                x1Var.f22151m.onSkipSilenceEnabledChanged(z);
                Iterator<AudioListener> it = x1Var.f22147i.iterator();
                while (it.hasNext()) {
                    it.next().onSkipSilenceEnabledChanged(x1Var.f22134G);
                }
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            SimpleExoPlayer x1Var = SimpleExoPlayer.this;
            Objects.requireNonNull(x1Var);
            Surface surface = new Surface(surfaceTexture);
            x1Var.m2614d0(surface);
            x1Var.f22160v = surface;
            SimpleExoPlayer.this.m2624W(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            SimpleExoPlayer.this.m2614d0(null);
            SimpleExoPlayer.this.m2624W(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            SimpleExoPlayer.this.m2624W(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // tencent.p805z6.VideoRendererEventListener
        public void onVideoCodecError(Exception exc) {
            SimpleExoPlayer.this.f22151m.onVideoCodecError(exc);
        }

        @Override // tencent.p805z6.VideoRendererEventListener
        public void onVideoDecoderInitialized(String str, long j, long j2) {
            SimpleExoPlayer.this.f22151m.onVideoDecoderInitialized(str, j, j2);
        }

        @Override // tencent.p805z6.VideoRendererEventListener
        public void onVideoDecoderReleased(String str) {
            SimpleExoPlayer.this.f22151m.onVideoDecoderReleased(str);
        }

        @Override // tencent.p805z6.VideoRendererEventListener
        public void onVideoDisabled(DecoderCounters dVar) {
            SimpleExoPlayer.this.f22151m.onVideoDisabled(dVar);
            Objects.requireNonNull(SimpleExoPlayer.this);
            Objects.requireNonNull(SimpleExoPlayer.this);
        }

        @Override // tencent.p805z6.VideoRendererEventListener
        public void onVideoEnabled(DecoderCounters dVar) {
            Objects.requireNonNull(SimpleExoPlayer.this);
            SimpleExoPlayer.this.f22151m.onVideoEnabled(dVar);
        }

        @Override // tencent.p805z6.VideoRendererEventListener
        public void onVideoFrameProcessingOffset(long j, int i) {
            SimpleExoPlayer.this.f22151m.onVideoFrameProcessingOffset(j, i);
        }

        @Override // tencent.p805z6.VideoRendererEventListener
        public void onVideoInputFormatChanged(Format y0Var, DecoderReuseEvaluation gVar) {
            Objects.requireNonNull(SimpleExoPlayer.this);
            SimpleExoPlayer.this.f22151m.onVideoInputFormatChanged(y0Var, gVar);
        }

        @Override // tencent.p805z6.VideoRendererEventListener
        public void onVideoSizeChanged(VideoSize zVar) {
            Objects.requireNonNull(SimpleExoPlayer.this);
            SimpleExoPlayer.this.f22151m.onVideoSizeChanged(zVar);
            Iterator<VideoListener> it = SimpleExoPlayer.this.f22146h.iterator();
            while (it.hasNext()) {
                VideoListener next = it.next();
                next.onVideoSizeChanged(zVar);
                next.onVideoSizeChanged(zVar.f27379a, zVar.f27380b, zVar.f27381c, zVar.f27382d);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            SimpleExoPlayer.this.m2624W(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            SimpleExoPlayer x1Var = SimpleExoPlayer.this;
            if (x1Var.f22163y) {
                x1Var.m2614d0(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            SimpleExoPlayer x1Var = SimpleExoPlayer.this;
            if (x1Var.f22163y) {
                x1Var.m2614d0(null);
            }
            SimpleExoPlayer.this.m2624W(0, 0);
        }
    }

    /* compiled from: SimpleExoPlayer.java */
    /* renamed from: tencent.v4.x1$d */
    /* loaded from: classes.dex */
    public static final class C5781d implements VideoFrameMetadataListener, CameraMotionListener, PlayerMessage.AbstractC5758b {

        /* renamed from: a */
        public VideoFrameMetadataListener f22182a;

        /* renamed from: b */
        public CameraMotionListener f22183b;

        /* renamed from: c */
        public VideoFrameMetadataListener f22184c;

        /* renamed from: d */
        public CameraMotionListener f22185d;

        public C5781d(C5778a aVar) {
        }

        @Override // tencent.p027a7.CameraMotionListener
        /* renamed from: b */
        public void mo2586b(long j, float[] fArr) {
            CameraMotionListener dVar = this.f22185d;
            if (dVar != null) {
                dVar.mo2586b(j, fArr);
            }
            CameraMotionListener dVar2 = this.f22183b;
            if (dVar2 != null) {
                dVar2.mo2586b(j, fArr);
            }
        }

        @Override // tencent.p027a7.CameraMotionListener
        /* renamed from: c */
        public void mo2585c() {
            CameraMotionListener dVar = this.f22185d;
            if (dVar != null) {
                dVar.mo2585c();
            }
            CameraMotionListener dVar2 = this.f22183b;
            if (dVar2 != null) {
                dVar2.mo2585c();
            }
        }

        @Override // tencent.p805z6.VideoFrameMetadataListener
        /* renamed from: d */
        public void mo126d(long j, long j2, Format y0Var, MediaFormat mediaFormat) {
            VideoFrameMetadataListener vVar = this.f22184c;
            if (vVar != null) {
                vVar.mo126d(j, j2, y0Var, mediaFormat);
            }
            VideoFrameMetadataListener vVar2 = this.f22182a;
            if (vVar2 != null) {
                vVar2.mo126d(j, j2, y0Var, mediaFormat);
            }
        }

        @Override // tencent.p679v4.PlayerMessage.AbstractC5758b
        /* renamed from: m */
        public void mo135m(int i, Object obj) {
            if (i == 6) {
                this.f22182a = (VideoFrameMetadataListener) obj;
            } else if (i == 7) {
                this.f22183b = (CameraMotionListener) obj;
            } else if (i == 10000) {
                SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
                if (sphericalGLSurfaceView == null) {
                    this.f22184c = null;
                    this.f22185d = null;
                    return;
                }
                this.f22184c = sphericalGLSurfaceView.getVideoFrameMetadataListener();
                this.f22185d = sphericalGLSurfaceView.getCameraMotionListener();
            }
        }
    }

    public SimpleExoPlayer(C5779b bVar) {
        SimpleExoPlayer x1Var;
        Throwable th;
        try {
            Context applicationContext = bVar.f22165a.getApplicationContext();
            this.f22142d = applicationContext;
            this.f22151m = bVar.f22172h;
            this.f22132E = bVar.f22174j;
            this.f22128A = bVar.f22175k;
            this.f22134G = false;
            this.f22157s = bVar.f22180p;
            SurfaceHolder$CallbackC5780c cVar = new SurfaceHolder$CallbackC5780c(null);
            this.f22144f = cVar;
            this.f22145g = new C5781d(null);
            this.f22146h = new CopyOnWriteArraySet<>();
            this.f22147i = new CopyOnWriteArraySet<>();
            this.f22148j = new CopyOnWriteArraySet<>();
            this.f22149k = new CopyOnWriteArraySet<>();
            this.f22150l = new CopyOnWriteArraySet<>();
            Handler handler = new Handler(bVar.f22173i);
            this.f22140b = ((DefaultRenderersFactory) bVar.f22166b).m2751a(handler, cVar, cVar, cVar, cVar);
            this.f22133F = 1.0f;
            if (C6958m0.f26345a < 21) {
                AudioTrack audioTrack = this.f22158t;
                if (!(audioTrack == null || audioTrack.getAudioSessionId() == 0)) {
                    this.f22158t.release();
                    this.f22158t = null;
                }
                if (this.f22158t == null) {
                    this.f22158t = new AudioTrack(3, 4000, 4, 2, 2, 0, 0);
                }
                this.f22131D = this.f22158t.getAudioSessionId();
            } else {
                UUID uuid = C.f21912a;
                AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
                this.f22131D = audioManager == null ? -1 : audioManager.generateAudioSessionId();
            }
            this.f22135H = Collections.emptyList();
            this.f22136I = true;
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {15, 16, 17, 18, 19, 20, 21, 22};
            for (int i = 0; i < 8; i++) {
                int i2 = iArr[i];
                C5817h0.m2426r(!false);
                sparseBooleanArray.append(i2, true);
            }
            C5817h0.m2426r(!false);
            try {
                ExoPlayerImpl t0Var = new ExoPlayerImpl(this.f22140b, bVar.f22168d, bVar.f22169e, bVar.f22170f, bVar.f22171g, this.f22151m, bVar.f22176l, bVar.f22177m, bVar.f22178n, bVar.f22179o, false, bVar.f22167c, bVar.f22173i, this, new Player.C5749b(new ExoFlags(sparseBooleanArray, null), null));
                x1Var = this;
                try {
                    x1Var.f22143e = t0Var;
                    t0Var.mo2644C(x1Var.f22144f);
                    t0Var.f22031j.add(x1Var.f22144f);
                    AudioBecomingNoisyManager f0Var = new AudioBecomingNoisyManager(bVar.f22165a, handler, x1Var.f22144f);
                    x1Var.f22152n = f0Var;
                    f0Var.m2839a(false);
                    AudioFocusManager g0Var = new AudioFocusManager(bVar.f22165a, handler, x1Var.f22144f);
                    x1Var.f22153o = g0Var;
                    g0Var.m2827c(null);
                    StreamVolumeManager y1Var = new StreamVolumeManager(bVar.f22165a, handler, x1Var.f22144f);
                    x1Var.f22154p = y1Var;
                    y1Var.m2575c(C6958m0.m603z(x1Var.f22132E.f25041c));
                    WakeLockManager a2Var = new WakeLockManager(bVar.f22165a);
                    x1Var.f22155q = a2Var;
                    a2Var.f21704c = false;
                    a2Var.m2848a();
                    WifiLockManager b2Var = new WifiLockManager(bVar.f22165a);
                    x1Var.f22156r = b2Var;
                    b2Var.f21711c = false;
                    b2Var.m2847a();
                    x1Var.f22139L = m2626U(y1Var);
                    x1Var.m2619a0(1, 102, Integer.valueOf(x1Var.f22131D));
                    x1Var.m2619a0(2, 102, Integer.valueOf(x1Var.f22131D));
                    x1Var.m2619a0(1, 3, x1Var.f22132E);
                    x1Var.m2619a0(2, 4, Integer.valueOf(x1Var.f22128A));
                    x1Var.m2619a0(1, UMErrorCode.E_UM_BE_SAVE_FAILED, Boolean.valueOf(x1Var.f22134G));
                    x1Var.m2619a0(2, 6, x1Var.f22145g);
                    x1Var.m2619a0(6, 7, x1Var.f22145g);
                    x1Var.f22141c.m665b();
                } catch (Throwable th2) {
                    th = th2;
                    x1Var.f22141c.m665b();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                x1Var = this;
            }
        } catch (Throwable th4) {
            th = th4;
            x1Var = this;
        }
    }

    /* renamed from: R */
    public static void m2629R(SimpleExoPlayer x1Var) {
        int r = x1Var.mo2596r();
        boolean z = true;
        if (r != 1) {
            if (r == 2 || r == 3) {
                x1Var.m2604i0();
                boolean z2 = x1Var.f22143e.f22020C.f21934p;
                WakeLockManager a2Var = x1Var.f22155q;
                if (!x1Var.mo2598p() || z2) {
                    z = false;
                }
                a2Var.f21705d = z;
                a2Var.m2848a();
                WifiLockManager b2Var = x1Var.f22156r;
                b2Var.f21712d = x1Var.mo2598p();
                b2Var.m2847a();
                return;
            } else if (r != 4) {
                throw new IllegalStateException();
            }
        }
        WakeLockManager a2Var2 = x1Var.f22155q;
        a2Var2.f21705d = false;
        a2Var2.m2848a();
        WifiLockManager b2Var2 = x1Var.f22156r;
        b2Var2.f21712d = false;
        b2Var2.m2847a();
    }

    /* renamed from: U */
    public static DeviceInfo m2626U(StreamVolumeManager y1Var) {
        Objects.requireNonNull(y1Var);
        return new DeviceInfo(0, C6958m0.f26345a >= 28 ? y1Var.f22253d.getStreamMinVolume(y1Var.f22255f) : 0, y1Var.f22253d.getStreamMaxVolume(y1Var.f22255f));
    }

    /* renamed from: V */
    public static int m2625V(boolean z, int i) {
        return (!z || i == 1) ? 1 : 2;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: A */
    public void mo2645A(int i) {
        m2604i0();
        this.f22143e.mo2645A(i);
    }

    @Override // tencent.p679v4.Player
    @Deprecated
    /* renamed from: C */
    public void mo2644C(Player.AbstractC5751c cVar) {
        Objects.requireNonNull(cVar);
        this.f22143e.mo2644C(cVar);
    }

    @Override // tencent.p679v4.Player
    /* renamed from: D */
    public int mo2643D() {
        m2604i0();
        return this.f22143e.mo2643D();
    }

    @Override // tencent.p679v4.Player
    /* renamed from: E */
    public void mo2642E(SurfaceView surfaceView) {
        m2604i0();
        if (surfaceView instanceof VideoDecoderOutputBufferRenderer) {
            m2621Z();
            m2614d0(surfaceView);
            m2616c0(surfaceView.getHolder());
        } else if (surfaceView instanceof SphericalGLSurfaceView) {
            m2621Z();
            this.f22162x = (SphericalGLSurfaceView) surfaceView;
            PlayerMessage R = this.f22143e.m2733R(this.f22145g);
            R.m2752f(10000);
            R.m2753e(this.f22162x);
            R.m2754d();
            this.f22162x.f1891a.add(this.f22144f);
            m2614d0(this.f22162x.getVideoSurface());
            m2616c0(surfaceView.getHolder());
        } else {
            SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
            m2604i0();
            if (holder == null) {
                m2627T();
                return;
            }
            m2621Z();
            this.f22163y = true;
            this.f22161w = holder;
            holder.addCallback(this.f22144f);
            Surface surface = holder.getSurface();
            if (surface == null || !surface.isValid()) {
                m2614d0(null);
                m2624W(0, 0);
                return;
            }
            m2614d0(surface);
            Rect surfaceFrame = holder.getSurfaceFrame();
            m2624W(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // tencent.p679v4.Player
    /* renamed from: F */
    public void mo2641F(SurfaceView surfaceView) {
        m2604i0();
        SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
        m2604i0();
        if (holder != null && holder == this.f22161w) {
            m2627T();
        }
    }

    @Override // tencent.p679v4.Player
    /* renamed from: G */
    public int mo2640G() {
        m2604i0();
        return this.f22143e.f22020C.f21931m;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: H */
    public TrackGroupArray mo2639H() {
        m2604i0();
        return this.f22143e.f22020C.f21926h;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: I */
    public int mo2638I() {
        m2604i0();
        return this.f22143e.f22040s;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: J */
    public Timeline mo2637J() {
        m2604i0();
        return this.f22143e.f22020C.f21919a;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: K */
    public Looper mo2636K() {
        return this.f22143e.f22037p;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: L */
    public boolean mo2635L() {
        m2604i0();
        return this.f22143e.f22041t;
    }

    @Override // tencent.p679v4.Player
    @Deprecated
    /* renamed from: M */
    public void mo2634M(Player.AbstractC5751c cVar) {
        this.f22143e.mo2634M(cVar);
    }

    @Override // tencent.p679v4.Player
    /* renamed from: N */
    public long mo2633N() {
        m2604i0();
        return this.f22143e.mo2633N();
    }

    @Override // tencent.p679v4.Player
    /* renamed from: O */
    public int mo2632O() {
        m2604i0();
        return this.f22143e.mo2632O();
    }

    @Override // tencent.p679v4.Player
    /* renamed from: P */
    public void mo2631P(TextureView textureView) {
        m2604i0();
        if (textureView == null) {
            m2627T();
            return;
        }
        m2621Z();
        this.f22164z = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            Log.w("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f22144f);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            m2614d0(null);
            m2624W(0, 0);
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        m2614d0(surface);
        this.f22160v = surface;
        m2624W(textureView.getWidth(), textureView.getHeight());
    }

    @Override // tencent.p679v4.Player
    /* renamed from: Q */
    public TrackSelectionArray mo2630Q() {
        m2604i0();
        return this.f22143e.mo2630Q();
    }

    /* renamed from: S */
    public void m2628S(AnalyticsListener g1Var) {
        Objects.requireNonNull(g1Var);
        AnalyticsCollector f1Var = this.f22151m;
        Objects.requireNonNull(f1Var);
        ListenerSet<AnalyticsListener> tVar = f1Var.f23290f;
        if (!tVar.f26386g) {
            tVar.f26383d.add(new ListenerSet.C6966c<>(g1Var));
        }
    }

    /* renamed from: T */
    public void m2627T() {
        m2604i0();
        m2621Z();
        m2614d0(null);
        m2624W(0, 0);
    }

    /* renamed from: W */
    public final void m2624W(int i, int i2) {
        if (i != this.f22129B || i2 != this.f22130C) {
            this.f22129B = i;
            this.f22130C = i2;
            this.f22151m.onSurfaceSizeChanged(i, i2);
            Iterator<VideoListener> it = this.f22146h.iterator();
            while (it.hasNext()) {
                it.next().onSurfaceSizeChanged(i, i2);
            }
        }
    }

    /* renamed from: X */
    public void m2623X() {
        String str;
        boolean z;
        AudioTrack audioTrack;
        m2604i0();
        if (C6958m0.f26345a < 21 && (audioTrack = this.f22158t) != null) {
            audioTrack.release();
            this.f22158t = null;
        }
        this.f22152n.m2839a(false);
        StreamVolumeManager y1Var = this.f22154p;
        StreamVolumeManager.C5787c cVar = y1Var.f22254e;
        if (cVar != null) {
            try {
                y1Var.f22250a.unregisterReceiver(cVar);
            } catch (RuntimeException e) {
                tencent.p774y6.Log.m583d("StreamVolumeManager", "Error unregistering stream volume receiver", e);
            }
            y1Var.f22254e = null;
        }
        WakeLockManager a2Var = this.f22155q;
        a2Var.f21705d = false;
        a2Var.m2848a();
        WifiLockManager b2Var = this.f22156r;
        b2Var.f21712d = false;
        b2Var.m2847a();
        AudioFocusManager g0Var = this.f22153o;
        g0Var.f21846c = null;
        g0Var.m2829a();
        ExoPlayerImpl t0Var = this.f22143e;
        Objects.requireNonNull(t0Var);
        String hexString = Integer.toHexString(System.identityHashCode(t0Var));
        String str2 = C6958m0.f26349e;
        HashSet<String> hashSet = ExoPlayerLibraryInfo.f22121a;
        synchronized (ExoPlayerLibraryInfo.class) {
            str = ExoPlayerLibraryInfo.f22122b;
        }
        StringBuilder R = outline.m3648R(outline.m3657I(str, outline.m3657I(str2, outline.m3657I(hexString, 36))), "Release ", hexString, " [", "ExoPlayerLib/2.14.2");
        outline.m3602s0(R, "] [", str2, "] [", str);
        R.append("]");
        Log.i("ExoPlayerImpl", R.toString());
        C5768v0 v0Var = t0Var.f22029h;
        synchronized (v0Var) {
            if (!v0Var.f22094y && v0Var.f22077h.isAlive()) {
                ((SystemHandlerWrapper) v0Var.f22076g).m669e(7);
                long j = v0Var.f22090u;
                synchronized (v0Var) {
                    long d = v0Var.f22085p.mo675d() + j;
                    boolean z2 = false;
                    while (!Boolean.valueOf(v0Var.f22094y).booleanValue() && j > 0) {
                        try {
                            v0Var.f22085p.mo676c();
                            v0Var.wait(j);
                        } catch (InterruptedException unused) {
                            z2 = true;
                        }
                        j = d - v0Var.f22085p.mo675d();
                    }
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    z = v0Var.f22094y;
                }
            }
            z = true;
        }
        if (!z) {
            ListenerSet<Player.AbstractC5751c> tVar = t0Var.f22030i;
            tVar.m590b(11, C5761s.f22016a);
            tVar.m591a();
        }
        t0Var.f22030i.m589c();
        ((SystemHandlerWrapper) t0Var.f22027f).f26329a.removeCallbacksAndMessages(null);
        AnalyticsCollector f1Var = t0Var.f22036o;
        if (f1Var != null) {
            t0Var.f22038q.mo1874b(f1Var);
        }
        PlaybackInfo g = t0Var.f22020C.m2780g(1);
        t0Var.f22020C = g;
        PlaybackInfo a = g.m2786a(g.f21920b);
        t0Var.f22020C = a;
        a.f21935q = a.f21937s;
        t0Var.f22020C.f21936r = 0L;
        AnalyticsCollector f1Var2 = this.f22151m;
        final AnalyticsListener.C6072a g2 = f1Var2.m1900g();
        f1Var2.f23289e.put(1036, g2);
        ListenerSet<AnalyticsListener> tVar2 = f1Var2.f23290f;
        ListenerSet.AbstractC6964a a0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.a0
            @Override // tencent.p774y6.ListenerSet.AbstractC6964a
            /* renamed from: a */
            public final void mo588a(Object obj) {
                ((AnalyticsListener) obj).onPlayerReleased(AnalyticsListener.C6072a.this);
            }
        };
        SystemHandlerWrapper j0Var = (SystemHandlerWrapper) tVar2.f26381b;
        Objects.requireNonNull(j0Var);
        SystemHandlerWrapper.C6956b d2 = SystemHandlerWrapper.m670d();
        d2.f26330a = j0Var.f26329a.obtainMessage(1, 1036, 0, a0Var);
        d2.m667b();
        m2621Z();
        Surface surface = this.f22160v;
        if (surface != null) {
            surface.release();
            this.f22160v = null;
        }
        if (!this.f22138K) {
            this.f22135H = Collections.emptyList();
            return;
        }
        throw null;
    }

    /* renamed from: Y */
    public void m2622Y(int i, int i2) {
        m2604i0();
        this.f22143e.m2725Z(i, i2);
    }

    /* renamed from: Z */
    public final void m2621Z() {
        if (this.f22162x != null) {
            PlayerMessage R = this.f22143e.m2733R(this.f22145g);
            R.m2752f(10000);
            R.m2753e(null);
            R.m2754d();
            SphericalGLSurfaceView sphericalGLSurfaceView = this.f22162x;
            sphericalGLSurfaceView.f1891a.remove(this.f22144f);
            this.f22162x = null;
        }
        TextureView textureView = this.f22164z;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f22144f) {
                Log.w("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f22164z.setSurfaceTextureListener(null);
            }
            this.f22164z = null;
        }
        SurfaceHolder surfaceHolder = this.f22161w;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f22144f);
            this.f22161w = null;
        }
    }

    @Override // tencent.p679v4.ExoPlayer
    /* renamed from: a */
    public TrackSelector mo2620a() {
        m2604i0();
        return this.f22143e.f22026e;
    }

    /* renamed from: a0 */
    public final void m2619a0(int i, int i2, Object obj) {
        Renderer[] s1VarArr;
        for (Renderer s1Var : this.f22140b) {
            if (s1Var.getTrackType() == i) {
                PlayerMessage R = this.f22143e.m2733R(s1Var);
                C5817h0.m2426r(!R.f22000i);
                R.f21996e = i2;
                C5817h0.m2426r(!R.f22000i);
                R.f21997f = obj;
                R.m2754d();
            }
        }
    }

    @Override // tencent.p679v4.Player
    /* renamed from: b */
    public PlaybackParameters mo2618b() {
        m2604i0();
        return this.f22143e.f22020C.f21932n;
    }

    /* renamed from: b0 */
    public void m2617b0(AbstractC7134d0 d0Var) {
        m2604i0();
        ExoPlayerImpl t0Var = this.f22143e;
        Objects.requireNonNull(t0Var);
        List singletonList = Collections.singletonList(d0Var);
        t0Var.m2731T();
        t0Var.getCurrentPosition();
        t0Var.f22042u++;
        if (!t0Var.f22033l.isEmpty()) {
            t0Var.m2723b0(0, t0Var.f22033l.size());
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < singletonList.size(); i++) {
            MediaSourceList.C5740c cVar = new MediaSourceList.C5740c((AbstractC7134d0) singletonList.get(i), t0Var.f22034m);
            arrayList.add(cVar);
            t0Var.f22033l.add(i + 0, new ExoPlayerImpl.C5765a(cVar.f21907b, cVar.f21906a.f27235n));
        }
        ShuffleOrder d = t0Var.f22047z.mo260d(0, arrayList.size());
        t0Var.f22047z = d;
        PlaylistTimeline q1Var = new PlaylistTimeline(t0Var.f22033l, d);
        if (q1Var.m2566q() || -1 < q1Var.f22007e) {
            int a = q1Var.mo230a(t0Var.f22041t);
            PlaybackInfo X = t0Var.m2727X(t0Var.f22020C, q1Var, t0Var.m2730U(q1Var, a, -9223372036854775807L));
            int i2 = X.f21923e;
            if (!(a == -1 || i2 == 1)) {
                i2 = (q1Var.m2566q() || a >= q1Var.f22007e) ? 4 : 2;
            }
            PlaybackInfo g = X.m2780g(i2);
            ((SystemHandlerWrapper.C6956b) ((SystemHandlerWrapper) t0Var.f22029h.f22076g).m671c(17, new C5768v0.C5769a(arrayList, t0Var.f22047z, a, C.m2788b(-9223372036854775807L), null))).m667b();
            t0Var.m2719f0(g, 0, 1, false, !t0Var.f22020C.f21920b.f26999a.equals(g.f21920b.f26999a) && !t0Var.f22020C.f21919a.m2566q(), 4, t0Var.m2732S(g), -1);
            return;
        }
        throw new IllegalSeekPositionException(q1Var, -1, -9223372036854775807L);
    }

    /* renamed from: c0 */
    public final void m2616c0(SurfaceHolder surfaceHolder) {
        this.f22163y = false;
        this.f22161w = surfaceHolder;
        surfaceHolder.addCallback(this.f22144f);
        Surface surface = this.f22161w.getSurface();
        if (surface == null || !surface.isValid()) {
            m2624W(0, 0);
            return;
        }
        Rect surfaceFrame = this.f22161w.getSurfaceFrame();
        m2624W(surfaceFrame.width(), surfaceFrame.height());
    }

    @Override // tencent.p679v4.Player
    /* renamed from: d */
    public void mo2615d(PlaybackParameters m1Var) {
        m2604i0();
        this.f22143e.mo2615d(m1Var);
    }

    /* renamed from: d0 */
    public final void m2614d0(Object obj) {
        Renderer[] s1VarArr;
        ArrayList arrayList = new ArrayList();
        for (Renderer s1Var : this.f22140b) {
            if (s1Var.getTrackType() == 2) {
                PlayerMessage R = this.f22143e.m2733R(s1Var);
                R.m2752f(1);
                C5817h0.m2426r(true ^ R.f22000i);
                R.f21997f = obj;
                R.m2754d();
                arrayList.add(R);
            }
        }
        Object obj2 = this.f22159u;
        if (!(obj2 == null || obj2 == obj)) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((PlayerMessage) it.next()).m2757a(this.f22157s);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                this.f22143e.m2721d0(false, ExoPlaybackException.m2749b(new ExoTimeoutException(3)));
            }
            Object obj3 = this.f22159u;
            Surface surface = this.f22160v;
            if (obj3 == surface) {
                surface.release();
                this.f22160v = null;
            }
        }
        this.f22159u = obj;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: e */
    public void mo2613e() {
        m2604i0();
        boolean p = mo2598p();
        int e = this.f22153o.m2825e(p, 2);
        m2606h0(p, e, m2625V(p, e));
        this.f22143e.mo2613e();
    }

    /* renamed from: e0 */
    public void m2612e0(Surface surface) {
        m2604i0();
        m2621Z();
        m2614d0(surface);
        int i = surface == null ? 0 : -1;
        m2624W(i, i);
    }

    @Override // tencent.p679v4.Player
    /* renamed from: f */
    public ExoPlaybackException mo2611f() {
        m2604i0();
        return this.f22143e.f22020C.f21924f;
    }

    /* renamed from: f0 */
    public void m2610f0(float f) {
        m2604i0();
        float h = C6958m0.m621h(f, 0.0f, 1.0f);
        if (this.f22133F != h) {
            this.f22133F = h;
            m2619a0(1, 2, Float.valueOf(this.f22153o.f21850g * h));
            this.f22151m.onVolumeChanged(h);
            Iterator<AudioListener> it = this.f22147i.iterator();
            while (it.hasNext()) {
                it.next().onVolumeChanged(h);
            }
        }
    }

    @Override // tencent.p679v4.Player
    /* renamed from: g */
    public void mo2609g(boolean z) {
        m2604i0();
        int e = this.f22153o.m2825e(z, mo2596r());
        m2606h0(z, e, m2625V(z, e));
    }

    @Deprecated
    /* renamed from: g0 */
    public void m2608g0(boolean z) {
        m2604i0();
        this.f22153o.m2825e(mo2598p(), 1);
        this.f22143e.m2721d0(z, null);
        this.f22135H = Collections.emptyList();
    }

    @Override // tencent.p679v4.Player
    public long getCurrentPosition() {
        m2604i0();
        return this.f22143e.getCurrentPosition();
    }

    @Override // tencent.p679v4.Player
    public long getDuration() {
        m2604i0();
        return this.f22143e.getDuration();
    }

    @Override // tencent.p679v4.Player
    /* renamed from: h */
    public boolean mo2607h() {
        m2604i0();
        return this.f22143e.mo2607h();
    }

    /* renamed from: h0 */
    public final void m2606h0(boolean z, int i, int i2) {
        int i3 = 0;
        boolean z2 = z && i != -1;
        if (z2 && i != 1) {
            i3 = 1;
        }
        this.f22143e.m2722c0(z2, i3, i2);
    }

    @Override // tencent.p679v4.Player
    /* renamed from: i */
    public long mo2605i() {
        m2604i0();
        return this.f22143e.mo2605i();
    }

    /* renamed from: i0 */
    public final void m2604i0() {
        ConditionVariable kVar = this.f22141c;
        synchronized (kVar) {
            boolean z = false;
            while (!kVar.f26332b) {
                try {
                    kVar.wait();
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (Thread.currentThread() != this.f22143e.f22037p.getThread()) {
            String n = C6958m0.m615n("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://exoplayer.dev/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), this.f22143e.f22037p.getThread().getName());
            if (!this.f22136I) {
                tencent.p774y6.Log.m583d("SimpleExoPlayer", n, this.f22137J ? null : new IllegalStateException());
                this.f22137J = true;
                return;
            }
            throw new IllegalStateException(n);
        }
    }

    @Override // tencent.p679v4.Player
    /* renamed from: j */
    public void mo2603j(Player.AbstractC5753e eVar) {
        Objects.requireNonNull(eVar);
        this.f22147i.add(eVar);
        this.f22146h.add(eVar);
        this.f22148j.add(eVar);
        this.f22149k.add(eVar);
        this.f22150l.add(eVar);
        mo2644C(eVar);
    }

    @Override // tencent.p679v4.Player
    /* renamed from: k */
    public long mo2602k() {
        m2604i0();
        return C.m2787c(this.f22143e.f22020C.f21936r);
    }

    @Override // tencent.p679v4.Player
    /* renamed from: l */
    public void mo2601l(int i, long j) {
        m2604i0();
        AnalyticsCollector f1Var = this.f22151m;
        if (!f1Var.f23292h) {
            final AnalyticsListener.C6072a g = f1Var.m1900g();
            f1Var.f23292h = true;
            ListenerSet.AbstractC6964a<AnalyticsListener> s0Var = new ListenerSet.AbstractC6964a() { // from class: tencent.w4.s0
                @Override // tencent.p774y6.ListenerSet.AbstractC6964a
                /* renamed from: a */
                public final void mo588a(Object obj) {
                    ((AnalyticsListener) obj).onSeekStarted(AnalyticsListener.C6072a.this);
                }
            };
            f1Var.f23289e.put(-1, g);
            ListenerSet<AnalyticsListener> tVar = f1Var.f23290f;
            tVar.m590b(-1, s0Var);
            tVar.m591a();
        }
        this.f22143e.mo2601l(i, j);
    }

    @Override // tencent.p679v4.Player
    /* renamed from: n */
    public Player.C5749b mo2600n() {
        m2604i0();
        return this.f22143e.f22018A;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: o */
    public long mo2599o() {
        m2604i0();
        return this.f22143e.mo2599o();
    }

    @Override // tencent.p679v4.Player
    /* renamed from: p */
    public boolean mo2598p() {
        m2604i0();
        return this.f22143e.f22020C.f21930l;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: q */
    public void mo2597q(boolean z) {
        m2604i0();
        this.f22143e.mo2597q(z);
    }

    @Override // tencent.p679v4.Player
    /* renamed from: r */
    public int mo2596r() {
        m2604i0();
        return this.f22143e.f22020C.f21923e;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: s */
    public List<Metadata> mo2595s() {
        m2604i0();
        return this.f22143e.f22020C.f21928j;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: t */
    public int mo2594t() {
        m2604i0();
        return this.f22143e.mo2594t();
    }

    @Override // tencent.p679v4.Player
    /* renamed from: u */
    public List<Cue> mo2593u() {
        m2604i0();
        return this.f22135H;
    }

    @Override // tencent.p679v4.Player
    /* renamed from: w */
    public void mo2592w(TextureView textureView) {
        m2604i0();
        if (textureView != null && textureView == this.f22164z) {
            m2627T();
        }
    }

    @Override // tencent.p679v4.Player
    /* renamed from: x */
    public void mo2591x(Player.AbstractC5753e eVar) {
        Objects.requireNonNull(eVar);
        this.f22147i.remove(eVar);
        this.f22146h.remove(eVar);
        this.f22148j.remove(eVar);
        this.f22149k.remove(eVar);
        this.f22150l.remove(eVar);
        this.f22143e.mo2634M(eVar);
    }

    @Override // tencent.p679v4.Player
    /* renamed from: y */
    public int mo2590y() {
        m2604i0();
        return this.f22143e.mo2590y();
    }
}
