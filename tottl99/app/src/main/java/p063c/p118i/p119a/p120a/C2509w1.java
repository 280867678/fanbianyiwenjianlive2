package p063c.p118i.p119a.p120a;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.upstream.AbstractC4503h;
import com.google.android.exoplayer2.upstream.C4562t;
import com.google.android.exoplayer2.video.AbstractC4606t;
import com.google.android.exoplayer2.video.AbstractC4607u;
import com.google.android.exoplayer2.video.AbstractC4612x;
import com.google.android.exoplayer2.video.AbstractC4614z;
import com.google.android.exoplayer2.video.C4613y;
import com.google.android.exoplayer2.video.VideoDecoderGLSurfaceView;
import com.google.android.exoplayer2.video.p325a0.AbstractC4575a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import p063c.p118i.p119a.p120a.AbstractC2183m1;
import p063c.p118i.p119a.p120a.C1737e0;
import p063c.p118i.p119a.p120a.C1756f0;
import p063c.p118i.p119a.p120a.C2173l0;
import p063c.p118i.p119a.p120a.C2515x1;
import p063c.p118i.p119a.p120a.p121b2.AbstractC1617f1;
import p063c.p118i.p119a.p120a.p121b2.C1610d1;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1700p;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1705s;
import p063c.p118i.p119a.p120a.p122c2.C1696n;
import p063c.p118i.p119a.p120a.p122c2.C1704r;
import p063c.p118i.p119a.p120a.p124e2.C1746d;
import p063c.p118i.p119a.p120a.p124e2.C1750g;
import p063c.p118i.p119a.p120a.p125f2.AbstractC1761b;
import p063c.p118i.p119a.p120a.p125f2.C1760a;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2020o;
import p063c.p118i.p119a.p120a.p129i2.C1877h;
import p063c.p118i.p119a.p120a.p142k2.AbstractC2100f;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2198e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2208h0;
import p063c.p118i.p119a.p120a.p151m2.C2246s;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2308l;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2410n;
import p063c.p118i.p119a.p120a.p164o2.C2387f;
import p063c.p118i.p119a.p120a.p164o2.C2406l;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2434h;
import p063c.p118i.p119a.p120a.p165p2.C2423d0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.w1 */
/* loaded from: classes.dex */
public class C2509w1 extends AbstractC1763g0 implements AbstractC2478q0, AbstractC2183m1.AbstractC2187d, AbstractC2183m1.AbstractC2186c {

    /* renamed from: A */
    private int f10717A;

    /* renamed from: B */
    private C1746d f10718B;

    /* renamed from: C */
    private C1746d f10719C;

    /* renamed from: D */
    private int f10720D;

    /* renamed from: E */
    private C1696n f10721E;

    /* renamed from: G */
    private boolean f10723G;

    /* renamed from: H */
    private List<C2296c> f10724H;

    /* renamed from: I */
    private AbstractC4607u f10725I;

    /* renamed from: J */
    private AbstractC4575a f10726J;

    /* renamed from: K */
    private boolean f10727K;

    /* renamed from: L */
    private boolean f10728L;

    /* renamed from: M */
    private C2423d0 f10729M;

    /* renamed from: N */
    private boolean f10730N;

    /* renamed from: O */
    private boolean f10731O;

    /* renamed from: P */
    private C1760a f10732P;

    /* renamed from: b */
    protected final AbstractC2479q1[] f10733b;

    /* renamed from: c */
    private final Context f10734c;

    /* renamed from: d */
    private final C2482r0 f10735d;

    /* renamed from: e */
    private final SurfaceHolder$CallbackC2512c f10736e;

    /* renamed from: k */
    private final C1610d1 f10742k;

    /* renamed from: l */
    private final C1737e0 f10743l;

    /* renamed from: m */
    private final C1756f0 f10744m;

    /* renamed from: n */
    private final C2515x1 f10745n;

    /* renamed from: o */
    private final C2527z1 f10746o;

    /* renamed from: p */
    private final C1593a2 f10747p;

    /* renamed from: q */
    private final long f10748q;

    /* renamed from: r */
    private C2503v0 f10749r;

    /* renamed from: s */
    private C2503v0 f10750s;

    /* renamed from: t */
    private AudioTrack f10751t;

    /* renamed from: u */
    private Surface f10752u;

    /* renamed from: v */
    private boolean f10753v;

    /* renamed from: w */
    private int f10754w;

    /* renamed from: x */
    private SurfaceHolder f10755x;

    /* renamed from: y */
    private TextureView f10756y;

    /* renamed from: z */
    private int f10757z;

    /* renamed from: f */
    private final CopyOnWriteArraySet<AbstractC4612x> f10737f = new CopyOnWriteArraySet<>();

    /* renamed from: g */
    private final CopyOnWriteArraySet<AbstractC1700p> f10738g = new CopyOnWriteArraySet<>();

    /* renamed from: h */
    private final CopyOnWriteArraySet<AbstractC2308l> f10739h = new CopyOnWriteArraySet<>();

    /* renamed from: i */
    private final CopyOnWriteArraySet<AbstractC2100f> f10740i = new CopyOnWriteArraySet<>();

    /* renamed from: j */
    private final CopyOnWriteArraySet<AbstractC1761b> f10741j = new CopyOnWriteArraySet<>();

    /* renamed from: F */
    private float f10722F = 1.0f;

    /* renamed from: c.i.a.a.w1$b */
    /* loaded from: classes.dex */
    public static final class C2511b {

        /* renamed from: a */
        private final Context f10758a;

        /* renamed from: b */
        private final AbstractC2501u1 f10759b;

        /* renamed from: c */
        private AbstractC2434h f10760c;

        /* renamed from: d */
        private AbstractC2410n f10761d;

        /* renamed from: e */
        private AbstractC2208h0 f10762e;

        /* renamed from: f */
        private AbstractC2526z0 f10763f;

        /* renamed from: g */
        private AbstractC4503h f10764g;

        /* renamed from: h */
        private C1610d1 f10765h;

        /* renamed from: i */
        private Looper f10766i;

        /* renamed from: j */
        private C2423d0 f10767j;

        /* renamed from: k */
        private C1696n f10768k;

        /* renamed from: l */
        private boolean f10769l;

        /* renamed from: m */
        private int f10770m;

        /* renamed from: n */
        private boolean f10771n;

        /* renamed from: o */
        private boolean f10772o;

        /* renamed from: p */
        private int f10773p;

        /* renamed from: q */
        private boolean f10774q;

        /* renamed from: r */
        private C2506v1 f10775r;

        /* renamed from: s */
        private AbstractC2520y0 f10776s;

        /* renamed from: t */
        private long f10777t;

        /* renamed from: u */
        private long f10778u;

        /* renamed from: v */
        private boolean f10779v;

        /* renamed from: w */
        private boolean f10780w;

        public C2511b(Context context, AbstractC2501u1 abstractC2501u1) {
            this(context, abstractC2501u1, new C1877h());
        }

        public C2511b(Context context, AbstractC2501u1 abstractC2501u1, AbstractC2020o abstractC2020o) {
            this(context, abstractC2501u1, new C2387f(context), new C2246s(context, abstractC2020o), new C2182m0(), C4562t.m19773l(context), new C1610d1(AbstractC2434h.f10426a));
        }

        public C2511b(Context context, AbstractC2501u1 abstractC2501u1, AbstractC2410n abstractC2410n, AbstractC2208h0 abstractC2208h0, AbstractC2526z0 abstractC2526z0, AbstractC4503h abstractC4503h, C1610d1 c1610d1) {
            this.f10758a = context;
            this.f10759b = abstractC2501u1;
            this.f10761d = abstractC2410n;
            this.f10762e = abstractC2208h0;
            this.f10763f = abstractC2526z0;
            this.f10764g = abstractC4503h;
            this.f10765h = c1610d1;
            this.f10766i = C2458p0.m11922O();
            this.f10768k = C1696n.f7503a;
            this.f10770m = 0;
            this.f10773p = 1;
            this.f10774q = true;
            this.f10775r = C2506v1.f10711e;
            this.f10776s = new C2173l0.C2175b().mo8202a();
            this.f10760c = AbstractC2434h.f10426a;
            this.f10777t = 500L;
            this.f10778u = 2000L;
        }

        /* renamed from: w */
        public C2509w1 mo9096w() {
            C2427f.m11767f(!this.f10780w);
            this.f10780w = true;
            return new C2509w1(this);
        }

        /* renamed from: x */
        public C2511b mo9097x(AbstractC2526z0 abstractC2526z0) {
            C2427f.m11767f(!this.f10780w);
            this.f10763f = abstractC2526z0;
            return this;
        }

        /* renamed from: y */
        public C2511b mo9098y(Looper looper) {
            C2427f.m11767f(!this.f10780w);
            this.f10766i = looper;
            return this;
        }

        /* renamed from: z */
        public C2511b mo9099z(AbstractC2410n abstractC2410n) {
            C2427f.m11767f(!this.f10780w);
            this.f10761d = abstractC2410n;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.w1$c */
    /* loaded from: classes.dex */
    public final class SurfaceHolder$CallbackC2512c implements AbstractC4614z, AbstractC1705s, AbstractC2308l, AbstractC2100f, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, C1756f0.AbstractC1758b, C1737e0.AbstractC1739b, C2515x1.AbstractC2517b, AbstractC2183m1.AbstractC2184a {
        private SurfaceHolder$CallbackC2512c() {
        }

        @Override // p063c.p118i.p119a.p120a.C2515x1.AbstractC2517b
        /* renamed from: a */
        public void mo9100a(int i) {
            C1760a m12426J0 = C2509w1.m12426J0(C2509w1.this.f10745n);
            if (!m12426J0.equals(C2509w1.this.f10732P)) {
                C2509w1.this.f10732P = m12426J0;
                Iterator it = C2509w1.this.f10741j.iterator();
                while (it.hasNext()) {
                    ((AbstractC1761b) it.next()).mo7427b(m12426J0);
                }
            }
        }

        @Override // p063c.p118i.p119a.p120a.C1737e0.AbstractC1739b
        /* renamed from: b */
        public void mo7357b() {
            C2509w1.this.m12436a1(false, -1, 3);
        }

        @Override // p063c.p118i.p119a.p120a.C1756f0.AbstractC1758b
        /* renamed from: c */
        public void mo7420c(float f) {
            C2509w1.this.m12433T0();
        }

        @Override // p063c.p118i.p119a.p120a.C1756f0.AbstractC1758b
        /* renamed from: d */
        public void mo7421d(int i) {
            boolean mo8253j = C2509w1.this.mo8253j();
            C2509w1.this.m12436a1(mo8253j, i, C2509w1.m12427L0(mo8253j, i));
        }

        @Override // p063c.p118i.p119a.p120a.C2515x1.AbstractC2517b
        /* renamed from: e */
        public void mo9101e(int i, boolean z) {
            Iterator it = C2509w1.this.f10741j.iterator();
            while (it.hasNext()) {
                ((AbstractC1761b) it.next()).mo7426a(i, z);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
        public void onAudioDecoderInitialized(String str, long j, long j2) {
            C2509w1.this.f10742k.onAudioDecoderInitialized(str, j, j2);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
        public void onAudioDecoderReleased(String str) {
            C2509w1.this.f10742k.onAudioDecoderReleased(str);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
        public void onAudioDisabled(C1746d c1746d) {
            C2509w1.this.f10742k.onAudioDisabled(c1746d);
            C2509w1.this.f10750s = null;
            C2509w1.this.f10719C = null;
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
        public void onAudioEnabled(C1746d c1746d) {
            C2509w1.this.f10719C = c1746d;
            C2509w1.this.f10742k.onAudioEnabled(c1746d);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
        public /* synthetic */ void onAudioInputFormatChanged(C2503v0 c2503v0) {
            C1704r.m8161b(this, c2503v0);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
        public void onAudioInputFormatChanged(C2503v0 c2503v0, C1750g c1750g) {
            C2509w1.this.f10750s = c2503v0;
            C2509w1.this.f10742k.onAudioInputFormatChanged(c2503v0, c1750g);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
        public void onAudioPositionAdvancing(long j) {
            C2509w1.this.f10742k.onAudioPositionAdvancing(j);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
        public void onAudioSinkError(Exception exc) {
            C2509w1.this.f10742k.onAudioSinkError(exc);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
        public void onAudioUnderrun(int i, long j, long j2) {
            C2509w1.this.f10742k.onAudioUnderrun(i, j, j2);
        }

        @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2308l
        public void onCues(List<C2296c> list) {
            C2509w1.this.f10724H = list;
            Iterator it = C2509w1.this.f10739h.iterator();
            while (it.hasNext()) {
                ((AbstractC2308l) it.next()).onCues(list);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4614z
        public void onDroppedFrames(int i, long j) {
            C2509w1.this.f10742k.onDroppedFrames(i, j);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onEvents(AbstractC2183m1 abstractC2183m1, AbstractC2183m1.C2185b c2185b) {
            C2176l1.m10372a(this, abstractC2183m1, c2185b);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
        public /* synthetic */ void mo32896x285eed75(boolean z) {
            C2176l1.m10373b(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        /* renamed from: onExperimentalSleepingForOffloadChanged */
        public void mo32895x87d9a236(boolean z) {
            C2509w1.this.m12437b1();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public void onIsLoadingChanged(boolean z) {
            C2509w1 c2509w1;
            if (C2509w1.this.f10729M != null) {
                boolean z2 = false;
                if (z && !C2509w1.this.f10730N) {
                    C2509w1.this.f10729M.mo8904a(0);
                    c2509w1 = C2509w1.this;
                    z2 = true;
                } else if (z || !C2509w1.this.f10730N) {
                    return;
                } else {
                    C2509w1.this.f10729M.mo8906c(0);
                    c2509w1 = C2509w1.this;
                }
                c2509w1.f10730N = z2;
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onIsPlayingChanged(boolean z) {
            C2176l1.m10376e(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onLoadingChanged(boolean z) {
            C2176l1.m10377f(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onMediaItemTransition(C1585a1 c1585a1, int i) {
            C2176l1.m10378g(this, c1585a1, i);
        }

        @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2100f
        public void onMetadata(C2092a c2092a) {
            C2509w1.this.f10742k.mo7050s0(c2092a);
            Iterator it = C2509w1.this.f10740i.iterator();
            while (it.hasNext()) {
                ((AbstractC2100f) it.next()).onMetadata(c2092a);
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public void onPlayWhenReadyChanged(boolean z, int i) {
            C2509w1.this.m12437b1();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPlaybackParametersChanged(C2048j1 c2048j1) {
            C2176l1.m10380i(this, c2048j1);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public void onPlaybackStateChanged(int i) {
            C2509w1.this.m12437b1();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        /* renamed from: onPlaybackSuppressionReasonChanged */
        public /* synthetic */ void mo32894x54c8497(int i) {
            C2176l1.m10382k(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPlayerError(C2414p0 c2414p0) {
            C2176l1.m10383l(this, c2414p0);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            C2176l1.m10384m(this, z, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onPositionDiscontinuity(int i) {
            C2176l1.m10385n(this, i);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4614z
        public void onRenderedFirstFrame(Surface surface) {
            C2509w1.this.f10742k.onRenderedFirstFrame(surface);
            if (C2509w1.this.f10752u == surface) {
                Iterator it = C2509w1.this.f10737f.iterator();
                while (it.hasNext()) {
                    ((AbstractC4612x) it.next()).mo15473b();
                }
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onRepeatModeChanged(int i) {
            C2176l1.m10386o(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onSeekProcessed() {
            C2176l1.m10387p(this);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            C2176l1.m10388q(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1705s
        public void onSkipSilenceEnabledChanged(boolean z) {
            if (C2509w1.this.f10723G == z) {
                return;
            }
            C2509w1.this.f10723G = z;
            C2509w1.this.m12430P0();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onStaticMetadataChanged(List list) {
            C2176l1.m10389r(this, list);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            C2509w1.this.m12435Y0(new Surface(surfaceTexture), true);
            C2509w1.this.m12429O0(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C2509w1.this.m12435Y0(null, true);
            C2509w1.this.m12429O0(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            C2509w1.this.m12429O0(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onTimelineChanged(AbstractC2521y1 abstractC2521y1, int i) {
            C2176l1.m10390s(this, abstractC2521y1, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onTimelineChanged(AbstractC2521y1 abstractC2521y1, Object obj, int i) {
            C2176l1.m10391t(this, abstractC2521y1, obj, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2184a
        public /* synthetic */ void onTracksChanged(C2247s0 c2247s0, C2406l c2406l) {
            C2176l1.m10392u(this, c2247s0, c2406l);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4614z
        public void onVideoDecoderInitialized(String str, long j, long j2) {
            C2509w1.this.f10742k.onVideoDecoderInitialized(str, j, j2);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4614z
        public void onVideoDecoderReleased(String str) {
            C2509w1.this.f10742k.onVideoDecoderReleased(str);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4614z
        public void onVideoDisabled(C1746d c1746d) {
            C2509w1.this.f10742k.onVideoDisabled(c1746d);
            C2509w1.this.f10749r = null;
            C2509w1.this.f10718B = null;
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4614z
        public void onVideoEnabled(C1746d c1746d) {
            C2509w1.this.f10718B = c1746d;
            C2509w1.this.f10742k.onVideoEnabled(c1746d);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4614z
        public void onVideoFrameProcessingOffset(long j, int i) {
            C2509w1.this.f10742k.onVideoFrameProcessingOffset(j, i);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4614z
        public /* synthetic */ void onVideoInputFormatChanged(C2503v0 c2503v0) {
            C4613y.m19994c(this, c2503v0);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4614z
        public void onVideoInputFormatChanged(C2503v0 c2503v0, C1750g c1750g) {
            C2509w1.this.f10749r = c2503v0;
            C2509w1.this.f10742k.onVideoInputFormatChanged(c2503v0, c1750g);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4614z
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            C2509w1.this.f10742k.onVideoSizeChanged(i, i2, i3, f);
            Iterator it = C2509w1.this.f10737f.iterator();
            while (it.hasNext()) {
                ((AbstractC4612x) it.next()).onVideoSizeChanged(i, i2, i3, f);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            C2509w1.this.m12429O0(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            C2509w1.this.m12435Y0(surfaceHolder.getSurface(), false);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            C2509w1.this.m12435Y0(null, false);
            C2509w1.this.m12429O0(0, 0);
        }
    }

    protected C2509w1(C2511b c2511b) {
        Context applicationContext = c2511b.f10758a.getApplicationContext();
        this.f10734c = applicationContext;
        C1610d1 c1610d1 = c2511b.f10765h;
        this.f10742k = c1610d1;
        this.f10729M = c2511b.f10767j;
        this.f10721E = c2511b.f10768k;
        this.f10754w = c2511b.f10773p;
        this.f10723G = c2511b.f10772o;
        this.f10748q = c2511b.f10778u;
        SurfaceHolder$CallbackC2512c surfaceHolder$CallbackC2512c = new SurfaceHolder$CallbackC2512c();
        this.f10736e = surfaceHolder$CallbackC2512c;
        Handler handler = new Handler(c2511b.f10766i);
        AbstractC2479q1[] mo8714a = c2511b.f10759b.mo8714a(handler, surfaceHolder$CallbackC2512c, surfaceHolder$CallbackC2512c, surfaceHolder$CallbackC2512c, surfaceHolder$CallbackC2512c);
        this.f10733b = mo8714a;
        this.f10720D = C2458p0.f10466a < 21 ? m12428N0(0) : C1838i0.m8815a(applicationContext);
        this.f10724H = Collections.emptyList();
        this.f10727K = true;
        C2482r0 c2482r0 = new C2482r0(mo8714a, c2511b.f10761d, c2511b.f10762e, c2511b.f10763f, c2511b.f10764g, c1610d1, c2511b.f10774q, c2511b.f10775r, c2511b.f10776s, c2511b.f10777t, c2511b.f10779v, c2511b.f10760c, c2511b.f10766i, this);
        this.f10735d = c2482r0;
        c2482r0.mo8258t(surfaceHolder$CallbackC2512c);
        C1737e0 c1737e0 = new C1737e0(c2511b.f10758a, handler, surfaceHolder$CallbackC2512c);
        this.f10743l = c1737e0;
        c1737e0.mo7354b(c2511b.f10771n);
        C1756f0 c1756f0 = new C1756f0(c2511b.f10758a, handler, surfaceHolder$CallbackC2512c);
        this.f10744m = c1756f0;
        c1756f0.mo7416m(c2511b.f10769l ? this.f10721E : null);
        C2515x1 c2515x1 = new C2515x1(c2511b.f10758a, handler, surfaceHolder$CallbackC2512c);
        this.f10745n = c2515x1;
        c2515x1.mo9112h(C2458p0.m11951c0(this.f10721E.f7506d));
        C2527z1 c2527z1 = new C2527z1(c2511b.f10758a);
        this.f10746o = c2527z1;
        c2527z1.mo9152a(c2511b.f10770m != 0);
        C1593a2 c1593a2 = new C1593a2(c2511b.f10758a);
        this.f10747p = c1593a2;
        c1593a2.mo6983a(c2511b.f10770m == 2);
        this.f10732P = m12426J0(c2515x1);
        m12432S0(1, 102, Integer.valueOf(this.f10720D));
        m12432S0(2, 102, Integer.valueOf(this.f10720D));
        m12432S0(1, 3, this.f10721E);
        m12432S0(2, 4, Integer.valueOf(this.f10754w));
        m12432S0(1, 101, Boolean.valueOf(this.f10723G));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J0 */
    public static C1760a m12426J0(C2515x1 c2515x1) {
        return new C1760a(0, c2515x1.mo9110d(), c2515x1.mo9109c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L0 */
    public static int m12427L0(boolean z, int i) {
        return (!z || i == 1) ? 1 : 2;
    }

    /* renamed from: N0 */
    private int m12428N0(int i) {
        AudioTrack audioTrack = this.f10751t;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i) {
            this.f10751t.release();
            this.f10751t = null;
        }
        if (this.f10751t == null) {
            this.f10751t = new AudioTrack(3, 4000, 4, 2, 2, 0, i);
        }
        return this.f10751t.getAudioSessionId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public void m12429O0(int i, int i2) {
        if (i == this.f10757z && i2 == this.f10717A) {
            return;
        }
        this.f10757z = i;
        this.f10717A = i2;
        this.f10742k.mo7051t0(i, i2);
        Iterator<AbstractC4612x> it = this.f10737f.iterator();
        while (it.hasNext()) {
            it.next().mo15474c(i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P0 */
    public void m12430P0() {
        this.f10742k.onSkipSilenceEnabledChanged(this.f10723G);
        Iterator<AbstractC1700p> it = this.f10738g.iterator();
        while (it.hasNext()) {
            it.next().onSkipSilenceEnabledChanged(this.f10723G);
        }
    }

    /* renamed from: R0 */
    private void m12431R0() {
        TextureView textureView = this.f10756y;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f10736e) {
                C2467u.m12054h("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f10756y.setSurfaceTextureListener(null);
            }
            this.f10756y = null;
        }
        SurfaceHolder surfaceHolder = this.f10755x;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f10736e);
            this.f10755x = null;
        }
    }

    /* renamed from: S0 */
    private void m12432S0(int i, int i2, Object obj) {
        AbstractC2479q1[] abstractC2479q1Arr;
        for (AbstractC2479q1 abstractC2479q1 : this.f10733b) {
            if (abstractC2479q1.getTrackType() == i) {
                this.f10735d.mo9005h0(abstractC2479q1).mo8567n(i2).mo8566m(obj).mo8565l();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public void m12433T0() {
        m12432S0(1, 2, Float.valueOf(this.f10722F * this.f10744m.mo7414g()));
    }

    /* renamed from: W0 */
    private void m12434W0(AbstractC4606t abstractC4606t) {
        m12432S0(2, 8, abstractC4606t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public void m12435Y0(Surface surface, boolean z) {
        AbstractC2479q1[] abstractC2479q1Arr;
        ArrayList<C2291n1> arrayList = new ArrayList();
        for (AbstractC2479q1 abstractC2479q1 : this.f10733b) {
            if (abstractC2479q1.getTrackType() == 2) {
                arrayList.add(this.f10735d.mo9005h0(abstractC2479q1).mo8567n(1).mo8566m(surface).mo8565l());
            }
        }
        Surface surface2 = this.f10752u;
        if (surface2 != null && surface2 != surface) {
            try {
                for (C2291n1 c2291n1 : arrayList) {
                    c2291n1.mo8554a(this.f10748q);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                this.f10735d.mo9004Y0(false, C2414p0.m11676b(new C2500u0(3)));
            }
            if (this.f10753v) {
                this.f10752u.release();
            }
        }
        this.f10752u = surface;
        this.f10753v = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public void m12436a1(boolean z, int i, int i2) {
        int i3 = 0;
        boolean z2 = z && i != -1;
        if (z2 && i != 1) {
            i3 = 1;
        }
        this.f10735d.mo9002W0(z2, i3, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public void m12437b1() {
        int mo8232G = mo8232G();
        boolean z = true;
        if (mo8232G != 1) {
            if (mo8232G == 2 || mo8232G == 3) {
                boolean mo9089K0 = mo9089K0();
                C2527z1 c2527z1 = this.f10746o;
                if (!mo8253j() || mo9089K0) {
                    z = false;
                }
                c2527z1.mo9153b(z);
                this.f10747p.mo6984b(mo8253j());
                return;
            } else if (mo8232G != 4) {
                throw new IllegalStateException();
            }
        }
        this.f10746o.mo9153b(false);
        this.f10747p.mo6984b(false);
    }

    /* renamed from: c1 */
    private void m12438c1() {
        if (Looper.myLooper() != mo8239S()) {
            if (this.f10727K) {
                throw new IllegalStateException("Player is accessed on the wrong thread. See https://exoplayer.dev/issues/player-accessed-on-wrong-thread");
            }
            C2467u.m12055i("SimpleExoPlayer", "Player is accessed on the wrong thread. See https://exoplayer.dev/issues/player-accessed-on-wrong-thread", this.f10728L ? null : new IllegalStateException());
            this.f10728L = true;
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: A */
    public C2414p0 mo8227A() {
        m12438c1();
        return this.f10735d.mo8227A();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: B */
    public void mo8228B(boolean z) {
        m12438c1();
        int mo7417p = this.f10744m.mo7417p(z, mo8232G());
        m12436a1(z, mo7417p, m12427L0(z, mo7417p));
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: C */
    public AbstractC2183m1.AbstractC2187d mo8229C() {
        return this;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: D */
    public long mo8230D() {
        m12438c1();
        return this.f10735d.mo8230D();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: F */
    public long mo8231F() {
        m12438c1();
        return this.f10735d.mo8231F();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: G */
    public int mo8232G() {
        m12438c1();
        return this.f10735d.mo8232G();
    }

    /* renamed from: G0 */
    public void mo9086G0(AbstractC1617f1 abstractC1617f1) {
        C2427f.m11766e(abstractC1617f1);
        this.f10742k.mo6997g(abstractC1617f1);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2186c
    /* renamed from: H */
    public List<C2296c> mo8263H() {
        m12438c1();
        return this.f10724H;
    }

    /* renamed from: H0 */
    public void mo9087H0() {
        m12438c1();
        m12431R0();
        m12435Y0(null, false);
        m12429O0(0, 0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2187d
    /* renamed from: I */
    public void mo8266I(AbstractC4607u abstractC4607u) {
        m12438c1();
        if (this.f10725I != abstractC4607u) {
            return;
        }
        m12432S0(2, 6, null);
    }

    /* renamed from: I0 */
    public void mo9088I0(SurfaceHolder surfaceHolder) {
        m12438c1();
        if (surfaceHolder == null || surfaceHolder != this.f10755x) {
            return;
        }
        mo9094X0(null);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: J */
    public int mo8233J() {
        m12438c1();
        return this.f10735d.mo8233J();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: K */
    public void mo8234K(int i) {
        m12438c1();
        this.f10735d.mo8234K(i);
    }

    /* renamed from: K0 */
    public boolean mo9089K0() {
        m12438c1();
        return this.f10735d.mo9006j0();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2187d
    /* renamed from: M */
    public void mo8267M(SurfaceView surfaceView) {
        m12438c1();
        SurfaceHolder surfaceHolder = null;
        if (!(surfaceView instanceof VideoDecoderGLSurfaceView)) {
            if (surfaceView != null) {
                surfaceHolder = surfaceView.getHolder();
            }
            mo9088I0(surfaceHolder);
        } else if (surfaceView.getHolder() != this.f10755x) {
        } else {
            m12434W0(null);
            this.f10755x = null;
        }
    }

    /* renamed from: M0 */
    public int mo9090M0() {
        m12438c1();
        return this.f10735d.mo9007n0();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2186c
    /* renamed from: N */
    public void mo8264N(AbstractC2308l abstractC2308l) {
        C2427f.m11766e(abstractC2308l);
        this.f10739h.add(abstractC2308l);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: O */
    public int mo8235O() {
        m12438c1();
        return this.f10735d.mo8235O();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: P */
    public C2247s0 mo8236P() {
        m12438c1();
        return this.f10735d.mo8236P();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: Q */
    public int mo8237Q() {
        m12438c1();
        return this.f10735d.mo8237Q();
    }

    /* renamed from: Q0 */
    public void mo9091Q0() {
        AudioTrack audioTrack;
        m12438c1();
        if (C2458p0.f10466a < 21 && (audioTrack = this.f10751t) != null) {
            audioTrack.release();
            this.f10751t = null;
        }
        this.f10743l.mo7354b(false);
        this.f10745n.mo9111g();
        this.f10746o.mo9153b(false);
        this.f10747p.mo6984b(false);
        this.f10744m.mo7415i();
        this.f10735d.mo8998P0();
        this.f10742k.mo7053v0();
        m12431R0();
        Surface surface = this.f10752u;
        if (surface != null) {
            if (this.f10753v) {
                surface.release();
            }
            this.f10752u = null;
        }
        if (this.f10730N) {
            ((C2423d0) C2427f.m11766e(this.f10729M)).mo8906c(0);
            this.f10730N = false;
        }
        this.f10724H = Collections.emptyList();
        this.f10731O = true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: R */
    public AbstractC2521y1 mo8238R() {
        m12438c1();
        return this.f10735d.mo8238R();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: S */
    public Looper mo8239S() {
        return this.f10735d.mo8239S();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: T */
    public boolean mo8240T() {
        m12438c1();
        return this.f10735d.mo8240T();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: U */
    public long mo8241U() {
        m12438c1();
        return this.f10735d.mo8241U();
    }

    /* renamed from: U0 */
    public void mo9092U0(AbstractC2198e0 abstractC2198e0) {
        m12438c1();
        this.f10742k.mo7054w0();
        this.f10735d.mo8999S0(abstractC2198e0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2187d
    /* renamed from: V */
    public void mo8268V(TextureView textureView) {
        m12438c1();
        m12431R0();
        if (textureView != null) {
            m12434W0(null);
        }
        this.f10756y = textureView;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != null) {
                C2467u.m12054h("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
            }
            textureView.setSurfaceTextureListener(this.f10736e);
            SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
            if (surfaceTexture != null) {
                m12435Y0(new Surface(surfaceTexture), true);
                m12429O0(textureView.getWidth(), textureView.getHeight());
                return;
            }
        }
        m12435Y0(null, true);
        m12429O0(0, 0);
    }

    /* renamed from: V0 */
    public void mo9093V0(C2506v1 c2506v1) {
        m12438c1();
        this.f10735d.mo9003X0(c2506v1);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: W */
    public C2406l mo8242W() {
        m12438c1();
        return this.f10735d.mo8242W();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: X */
    public int mo8243X(int i) {
        m12438c1();
        return this.f10735d.mo8243X(i);
    }

    /* renamed from: X0 */
    public void mo9094X0(SurfaceHolder surfaceHolder) {
        m12438c1();
        m12431R0();
        if (surfaceHolder != null) {
            m12434W0(null);
        }
        this.f10755x = surfaceHolder;
        if (surfaceHolder != null) {
            surfaceHolder.addCallback(this.f10736e);
            Surface surface = surfaceHolder.getSurface();
            if (surface != null && surface.isValid()) {
                m12435Y0(surface, false);
                Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
                m12429O0(surfaceFrame.width(), surfaceFrame.height());
                return;
            }
        }
        m12435Y0(null, false);
        m12429O0(0, 0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2187d
    /* renamed from: Y */
    public void mo8269Y(AbstractC4612x abstractC4612x) {
        this.f10737f.remove(abstractC4612x);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: Z */
    public AbstractC2183m1.AbstractC2186c mo8244Z() {
        return this;
    }

    /* renamed from: Z0 */
    public void mo9095Z0(float f) {
        m12438c1();
        float m11976p = C2458p0.m11976p(f, 0.0f, 1.0f);
        if (this.f10722F == m11976p) {
            return;
        }
        this.f10722F = m11976p;
        m12433T0();
        this.f10742k.mo7052u0(m11976p);
        Iterator<AbstractC1700p> it = this.f10738g.iterator();
        while (it.hasNext()) {
            it.next().mo7235a(m11976p);
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2187d
    /* renamed from: a */
    public void mo8270a(Surface surface) {
        m12438c1();
        m12431R0();
        if (surface != null) {
            m12434W0(null);
        }
        int i = 0;
        m12435Y0(surface, false);
        if (surface != null) {
            i = -1;
        }
        m12429O0(i, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2187d
    /* renamed from: b */
    public void mo8271b(AbstractC4575a abstractC4575a) {
        m12438c1();
        this.f10726J = abstractC4575a;
        m12432S0(6, 7, abstractC4575a);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: c */
    public C2048j1 mo8245c() {
        m12438c1();
        return this.f10735d.mo8245c();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: d */
    public void mo8246d(C2048j1 c2048j1) {
        m12438c1();
        this.f10735d.mo8246d(c2048j1);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: e */
    public void mo8247e() {
        m12438c1();
        boolean mo8253j = mo8253j();
        int mo7417p = this.f10744m.mo7417p(mo8253j, 2);
        m12436a1(mo8253j, mo7417p, m12427L0(mo8253j, mo7417p));
        this.f10735d.mo8247e();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: f */
    public boolean mo8248f() {
        m12438c1();
        return this.f10735d.mo8248f();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: g */
    public long mo8249g() {
        m12438c1();
        return this.f10735d.mo8249g();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    public long getCurrentPosition() {
        m12438c1();
        return this.f10735d.getCurrentPosition();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    public long getDuration() {
        m12438c1();
        return this.f10735d.getDuration();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: h */
    public void mo8252h(int i, long j) {
        m12438c1();
        this.f10742k.mo7049r0();
        this.f10735d.mo8252h(i, j);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2187d
    /* renamed from: i */
    public void mo8272i(AbstractC4607u abstractC4607u) {
        m12438c1();
        this.f10725I = abstractC4607u;
        m12432S0(2, 6, abstractC4607u);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: j */
    public boolean mo8253j() {
        m12438c1();
        return this.f10735d.mo8253j();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2187d
    /* renamed from: k */
    public void mo8273k(Surface surface) {
        m12438c1();
        if (surface == null || surface != this.f10752u) {
            return;
        }
        mo9087H0();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: l */
    public void mo8254l(boolean z) {
        m12438c1();
        this.f10735d.mo8254l(z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: m */
    public void mo8255m(boolean z) {
        m12438c1();
        this.f10744m.mo7417p(mo8253j(), 1);
        this.f10735d.mo8255m(z);
        this.f10724H = Collections.emptyList();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2478q0
    /* renamed from: n */
    public AbstractC2410n mo8995n() {
        m12438c1();
        return this.f10735d.mo8995n();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: o */
    public List<C2092a> mo8256o() {
        m12438c1();
        return this.f10735d.mo8256o();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2187d
    /* renamed from: p */
    public void mo8274p(AbstractC4575a abstractC4575a) {
        m12438c1();
        if (this.f10726J != abstractC4575a) {
            return;
        }
        m12432S0(6, 7, null);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: q */
    public int mo8257q() {
        m12438c1();
        return this.f10735d.mo8257q();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2187d
    /* renamed from: s */
    public void mo8275s(TextureView textureView) {
        m12438c1();
        if (textureView == null || textureView != this.f10756y) {
            return;
        }
        mo8268V(null);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: t */
    public void mo8258t(AbstractC2183m1.AbstractC2184a abstractC2184a) {
        C2427f.m11766e(abstractC2184a);
        this.f10735d.mo8258t(abstractC2184a);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: u */
    public int mo8259u() {
        m12438c1();
        return this.f10735d.mo8259u();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2187d
    /* renamed from: v */
    public void mo8276v(SurfaceView surfaceView) {
        m12438c1();
        if (!(surfaceView instanceof VideoDecoderGLSurfaceView)) {
            mo9094X0(surfaceView == null ? null : surfaceView.getHolder());
            return;
        }
        AbstractC4606t m32978x68c138e3 = ((VideoDecoderGLSurfaceView) surfaceView).m32978x68c138e3();
        mo9087H0();
        this.f10755x = surfaceView.getHolder();
        m12434W0(m32978x68c138e3);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2186c
    /* renamed from: w */
    public void mo8265w(AbstractC2308l abstractC2308l) {
        this.f10739h.remove(abstractC2308l);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: x */
    public void mo8260x(AbstractC2183m1.AbstractC2184a abstractC2184a) {
        this.f10735d.mo8260x(abstractC2184a);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1
    /* renamed from: y */
    public int mo8261y() {
        m12438c1();
        return this.f10735d.mo8261y();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2183m1.AbstractC2187d
    /* renamed from: z */
    public void mo8277z(AbstractC4612x abstractC4612x) {
        C2427f.m11766e(abstractC4612x);
        this.f10737f.add(abstractC4612x);
    }
}
