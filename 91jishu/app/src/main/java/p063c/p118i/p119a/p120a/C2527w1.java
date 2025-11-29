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
import com.google.android.exoplayer2.upstream.AbstractC4525h;
import com.google.android.exoplayer2.upstream.C4584t;
import com.google.android.exoplayer2.video.AbstractC4628t;
import com.google.android.exoplayer2.video.AbstractC4629u;
import com.google.android.exoplayer2.video.AbstractC4634x;
import com.google.android.exoplayer2.video.AbstractC4636z;
import com.google.android.exoplayer2.video.C4635y;
import com.google.android.exoplayer2.video.VideoDecoderGLSurfaceView;
import com.google.android.exoplayer2.video.p324a0.AbstractC4597a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import p063c.p118i.p119a.p120a.AbstractC2201m1;
import p063c.p118i.p119a.p120a.C1755e0;
import p063c.p118i.p119a.p120a.C1774f0;
import p063c.p118i.p119a.p120a.C2191l0;
import p063c.p118i.p119a.p120a.C2533x1;
import p063c.p118i.p119a.p120a.p121b2.AbstractC1635f1;
import p063c.p118i.p119a.p120a.p121b2.C1628d1;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1718p;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1723s;
import p063c.p118i.p119a.p120a.p122c2.C1714n;
import p063c.p118i.p119a.p120a.p122c2.C1722r;
import p063c.p118i.p119a.p120a.p124e2.C1764d;
import p063c.p118i.p119a.p120a.p124e2.C1768g;
import p063c.p118i.p119a.p120a.p125f2.AbstractC1779b;
import p063c.p118i.p119a.p120a.p125f2.C1778a;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p129i2.C1895h;
import p063c.p118i.p119a.p120a.p142k2.AbstractC2118f;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2216e0;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2226h0;
import p063c.p118i.p119a.p120a.p151m2.C2264s;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2326l;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2428n;
import p063c.p118i.p119a.p120a.p164o2.C2405f;
import p063c.p118i.p119a.p120a.p164o2.C2424l;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2452h;
import p063c.p118i.p119a.p120a.p165p2.C2441d0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.w1 */
/* loaded from: classes.dex */
public class C2527w1 extends AbstractC1781g0 implements AbstractC2496q0, AbstractC2201m1.AbstractC2205d, AbstractC2201m1.AbstractC2204c {

    /* renamed from: A */
    private int f10723A;

    /* renamed from: B */
    private C1764d f10724B;

    /* renamed from: C */
    private C1764d f10725C;

    /* renamed from: D */
    private int f10726D;

    /* renamed from: E */
    private C1714n f10727E;

    /* renamed from: G */
    private boolean f10729G;

    /* renamed from: H */
    private List<C2314c> f10730H;

    /* renamed from: I */
    private AbstractC4629u f10731I;

    /* renamed from: J */
    private AbstractC4597a f10732J;

    /* renamed from: K */
    private boolean f10733K;

    /* renamed from: L */
    private boolean f10734L;

    /* renamed from: M */
    private C2441d0 f10735M;

    /* renamed from: N */
    private boolean f10736N;

    /* renamed from: O */
    private boolean f10737O;

    /* renamed from: P */
    private C1778a f10738P;

    /* renamed from: b */
    protected final AbstractC2497q1[] f10739b;

    /* renamed from: c */
    private final Context f10740c;

    /* renamed from: d */
    private final C2500r0 f10741d;

    /* renamed from: e */
    private final SurfaceHolder$CallbackC2530c f10742e;

    /* renamed from: k */
    private final C1628d1 f10748k;

    /* renamed from: l */
    private final C1755e0 f10749l;

    /* renamed from: m */
    private final C1774f0 f10750m;

    /* renamed from: n */
    private final C2533x1 f10751n;

    /* renamed from: o */
    private final C2545z1 f10752o;

    /* renamed from: p */
    private final C1611a2 f10753p;

    /* renamed from: q */
    private final long f10754q;

    /* renamed from: r */
    private C2521v0 f10755r;

    /* renamed from: s */
    private C2521v0 f10756s;

    /* renamed from: t */
    private AudioTrack f10757t;

    /* renamed from: u */
    private Surface f10758u;

    /* renamed from: v */
    private boolean f10759v;

    /* renamed from: w */
    private int f10760w;

    /* renamed from: x */
    private SurfaceHolder f10761x;

    /* renamed from: y */
    private TextureView f10762y;

    /* renamed from: z */
    private int f10763z;

    /* renamed from: f */
    private final CopyOnWriteArraySet<AbstractC4634x> f10743f = new CopyOnWriteArraySet<>();

    /* renamed from: g */
    private final CopyOnWriteArraySet<AbstractC1718p> f10744g = new CopyOnWriteArraySet<>();

    /* renamed from: h */
    private final CopyOnWriteArraySet<AbstractC2326l> f10745h = new CopyOnWriteArraySet<>();

    /* renamed from: i */
    private final CopyOnWriteArraySet<AbstractC2118f> f10746i = new CopyOnWriteArraySet<>();

    /* renamed from: j */
    private final CopyOnWriteArraySet<AbstractC1779b> f10747j = new CopyOnWriteArraySet<>();

    /* renamed from: F */
    private float f10728F = 1.0f;

    /* renamed from: c.i.a.a.w1$b */
    /* loaded from: classes.dex */
    public static final class C2529b {

        /* renamed from: a */
        private final Context f10764a;

        /* renamed from: b */
        private final AbstractC2519u1 f10765b;

        /* renamed from: c */
        private AbstractC2452h f10766c;

        /* renamed from: d */
        private AbstractC2428n f10767d;

        /* renamed from: e */
        private AbstractC2226h0 f10768e;

        /* renamed from: f */
        private AbstractC2544z0 f10769f;

        /* renamed from: g */
        private AbstractC4525h f10770g;

        /* renamed from: h */
        private C1628d1 f10771h;

        /* renamed from: i */
        private Looper f10772i;

        /* renamed from: j */
        private C2441d0 f10773j;

        /* renamed from: k */
        private C1714n f10774k;

        /* renamed from: l */
        private boolean f10775l;

        /* renamed from: m */
        private int f10776m;

        /* renamed from: n */
        private boolean f10777n;

        /* renamed from: o */
        private boolean f10778o;

        /* renamed from: p */
        private int f10779p;

        /* renamed from: q */
        private boolean f10780q;

        /* renamed from: r */
        private C2524v1 f10781r;

        /* renamed from: s */
        private AbstractC2538y0 f10782s;

        /* renamed from: t */
        private long f10783t;

        /* renamed from: u */
        private long f10784u;

        /* renamed from: v */
        private boolean f10785v;

        /* renamed from: w */
        private boolean f10786w;

        public C2529b(Context context, AbstractC2519u1 abstractC2519u1) {
            this(context, abstractC2519u1, new C1895h());
        }

        public C2529b(Context context, AbstractC2519u1 abstractC2519u1, AbstractC2038o abstractC2038o) {
            this(context, abstractC2519u1, new C2405f(context), new C2264s(context, abstractC2038o), new C2200m0(), C4584t.m10988l(context), new C1628d1(AbstractC2452h.f10432a));
        }

        public C2529b(Context context, AbstractC2519u1 abstractC2519u1, AbstractC2428n abstractC2428n, AbstractC2226h0 abstractC2226h0, AbstractC2544z0 abstractC2544z0, AbstractC4525h abstractC4525h, C1628d1 c1628d1) {
            this.f10764a = context;
            this.f10765b = abstractC2519u1;
            this.f10767d = abstractC2428n;
            this.f10768e = abstractC2226h0;
            this.f10769f = abstractC2544z0;
            this.f10770g = abstractC4525h;
            this.f10771h = c1628d1;
            this.f10772i = C2476p0.m17427O();
            this.f10774k = C1714n.f7509a;
            this.f10776m = 0;
            this.f10779p = 1;
            this.f10780q = true;
            this.f10781r = C2524v1.f10717e;
            this.f10782s = new C2191l0.C2193b().m18511a();
            this.f10766c = AbstractC2452h.f10432a;
            this.f10783t = 500L;
            this.f10784u = 2000L;
        }

        /* renamed from: w */
        public C2527w1 m16856w() {
            C2445f.m17559f(!this.f10786w);
            this.f10786w = true;
            return new C2527w1(this);
        }

        /* renamed from: x */
        public C2529b m16855x(AbstractC2544z0 abstractC2544z0) {
            C2445f.m17559f(!this.f10786w);
            this.f10769f = abstractC2544z0;
            return this;
        }

        /* renamed from: y */
        public C2529b m16854y(Looper looper) {
            C2445f.m17559f(!this.f10786w);
            this.f10772i = looper;
            return this;
        }

        /* renamed from: z */
        public C2529b m16853z(AbstractC2428n abstractC2428n) {
            C2445f.m17559f(!this.f10786w);
            this.f10767d = abstractC2428n;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.w1$c */
    /* loaded from: classes.dex */
    public final class SurfaceHolder$CallbackC2530c implements AbstractC4636z, AbstractC1723s, AbstractC2326l, AbstractC2118f, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, C1774f0.AbstractC1776b, C1755e0.AbstractC1757b, C2533x1.AbstractC2535b, AbstractC2201m1.AbstractC2202a {
        private SurfaceHolder$CallbackC2530c() {
        }

        @Override // p063c.p118i.p119a.p120a.C2533x1.AbstractC2535b
        /* renamed from: a */
        public void mo16840a(int i) {
            C1778a m16959J0 = C2527w1.m16959J0(C2527w1.this.f10751n);
            if (!m16959J0.equals(C2527w1.this.f10738P)) {
                C2527w1.this.f10738P = m16959J0;
                Iterator it = C2527w1.this.f10747j.iterator();
                while (it.hasNext()) {
                    ((AbstractC1779b) it.next()).m19792b(m16959J0);
                }
            }
        }

        @Override // p063c.p118i.p119a.p120a.C1755e0.AbstractC1757b
        /* renamed from: b */
        public void mo16852b() {
            C2527w1.this.m16926a1(false, -1, 3);
        }

        @Override // p063c.p118i.p119a.p120a.C1774f0.AbstractC1776b
        /* renamed from: c */
        public void mo16851c(float f) {
            C2527w1.this.m16940T0();
        }

        @Override // p063c.p118i.p119a.p120a.C1774f0.AbstractC1776b
        /* renamed from: d */
        public void mo16850d(int i) {
            boolean mo16911j = C2527w1.this.mo16911j();
            C2527w1.this.m16926a1(mo16911j, i, C2527w1.m16956L0(mo16911j, i));
        }

        @Override // p063c.p118i.p119a.p120a.C2533x1.AbstractC2535b
        /* renamed from: e */
        public void mo16839e(int i, boolean z) {
            Iterator it = C2527w1.this.f10747j.iterator();
            while (it.hasNext()) {
                ((AbstractC1779b) it.next()).m19793a(i, z);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
        public void onAudioDecoderInitialized(String str, long j, long j2) {
            C2527w1.this.f10748k.onAudioDecoderInitialized(str, j, j2);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
        public void onAudioDecoderReleased(String str) {
            C2527w1.this.f10748k.onAudioDecoderReleased(str);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
        public void onAudioDisabled(C1764d c1764d) {
            C2527w1.this.f10748k.onAudioDisabled(c1764d);
            C2527w1.this.f10756s = null;
            C2527w1.this.f10725C = null;
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
        public void onAudioEnabled(C1764d c1764d) {
            C2527w1.this.f10725C = c1764d;
            C2527w1.this.f10748k.onAudioEnabled(c1764d);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
        public /* synthetic */ void onAudioInputFormatChanged(C2521v0 c2521v0) {
            C1722r.m20079b(this, c2521v0);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
        public void onAudioInputFormatChanged(C2521v0 c2521v0, C1768g c1768g) {
            C2527w1.this.f10756s = c2521v0;
            C2527w1.this.f10748k.onAudioInputFormatChanged(c2521v0, c1768g);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
        public void onAudioPositionAdvancing(long j) {
            C2527w1.this.f10748k.onAudioPositionAdvancing(j);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
        public void onAudioSinkError(Exception exc) {
            C2527w1.this.f10748k.onAudioSinkError(exc);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
        public void onAudioUnderrun(int i, long j, long j2) {
            C2527w1.this.f10748k.onAudioUnderrun(i, j, j2);
        }

        @Override // p063c.p118i.p119a.p120a.p154n2.AbstractC2326l
        public void onCues(List<C2314c> list) {
            C2527w1.this.f10730H = list;
            Iterator it = C2527w1.this.f10745h.iterator();
            while (it.hasNext()) {
                ((AbstractC2326l) it.next()).onCues(list);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4636z
        public void onDroppedFrames(int i, long j) {
            C2527w1.this.f10748k.onDroppedFrames(i, j);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onEvents(AbstractC2201m1 abstractC2201m1, AbstractC2201m1.C2203b c2203b) {
            C2194l1.m18510a(this, abstractC2201m1, c2203b);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
        public /* synthetic */ void mo12x285eed75(boolean z) {
            C2194l1.m18509b(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        /* renamed from: onExperimentalSleepingForOffloadChanged */
        public void mo11x87d9a236(boolean z) {
            C2527w1.this.m16924b1();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public void onIsLoadingChanged(boolean z) {
            C2527w1 c2527w1;
            if (C2527w1.this.f10735M != null) {
                boolean z2 = false;
                if (z && !C2527w1.this.f10736N) {
                    C2527w1.this.f10735M.m17569a(0);
                    c2527w1 = C2527w1.this;
                    z2 = true;
                } else if (z || !C2527w1.this.f10736N) {
                    return;
                } else {
                    C2527w1.this.f10735M.m17567c(0);
                    c2527w1 = C2527w1.this;
                }
                c2527w1.f10736N = z2;
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onIsPlayingChanged(boolean z) {
            C2194l1.m18506e(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onLoadingChanged(boolean z) {
            C2194l1.m18505f(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onMediaItemTransition(C1603a1 c1603a1, int i) {
            C2194l1.m18504g(this, c1603a1, i);
        }

        @Override // p063c.p118i.p119a.p120a.p142k2.AbstractC2118f
        public void onMetadata(C2110a c2110a) {
            C2527w1.this.f10748k.m20280s0(c2110a);
            Iterator it = C2527w1.this.f10746i.iterator();
            while (it.hasNext()) {
                ((AbstractC2118f) it.next()).onMetadata(c2110a);
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public void onPlayWhenReadyChanged(boolean z, int i) {
            C2527w1.this.m16924b1();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPlaybackParametersChanged(C2066j1 c2066j1) {
            C2194l1.m18502i(this, c2066j1);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public void onPlaybackStateChanged(int i) {
            C2527w1.this.m16924b1();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        /* renamed from: onPlaybackSuppressionReasonChanged */
        public /* synthetic */ void mo10x54c8497(int i) {
            C2194l1.m18500k(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPlayerError(C2432p0 c2432p0) {
            C2194l1.m18499l(this, c2432p0);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            C2194l1.m18498m(this, z, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onPositionDiscontinuity(int i) {
            C2194l1.m18497n(this, i);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4636z
        public void onRenderedFirstFrame(Surface surface) {
            C2527w1.this.f10748k.onRenderedFirstFrame(surface);
            if (C2527w1.this.f10758u == surface) {
                Iterator it = C2527w1.this.f10743f.iterator();
                while (it.hasNext()) {
                    ((AbstractC4634x) it.next()).mo10792b();
                }
            }
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onRepeatModeChanged(int i) {
            C2194l1.m18496o(this, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onSeekProcessed() {
            C2194l1.m18495p(this);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            C2194l1.m18494q(this, z);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1723s
        public void onSkipSilenceEnabledChanged(boolean z) {
            if (C2527w1.this.f10729G == z) {
                return;
            }
            C2527w1.this.f10729G = z;
            C2527w1.this.m16948P0();
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onStaticMetadataChanged(List list) {
            C2194l1.m18493r(this, list);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            C2527w1.this.m16930Y0(new Surface(surfaceTexture), true);
            C2527w1.this.m16950O0(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C2527w1.this.m16930Y0(null, true);
            C2527w1.this.m16950O0(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            C2527w1.this.m16950O0(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onTimelineChanged(AbstractC2539y1 abstractC2539y1, int i) {
            C2194l1.m18492s(this, abstractC2539y1, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onTimelineChanged(AbstractC2539y1 abstractC2539y1, Object obj, int i) {
            C2194l1.m18491t(this, abstractC2539y1, obj, i);
        }

        @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2202a
        public /* synthetic */ void onTracksChanged(C2265s0 c2265s0, C2424l c2424l) {
            C2194l1.m18490u(this, c2265s0, c2424l);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4636z
        public void onVideoDecoderInitialized(String str, long j, long j2) {
            C2527w1.this.f10748k.onVideoDecoderInitialized(str, j, j2);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4636z
        public void onVideoDecoderReleased(String str) {
            C2527w1.this.f10748k.onVideoDecoderReleased(str);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4636z
        public void onVideoDisabled(C1764d c1764d) {
            C2527w1.this.f10748k.onVideoDisabled(c1764d);
            C2527w1.this.f10755r = null;
            C2527w1.this.f10724B = null;
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4636z
        public void onVideoEnabled(C1764d c1764d) {
            C2527w1.this.f10724B = c1764d;
            C2527w1.this.f10748k.onVideoEnabled(c1764d);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4636z
        public void onVideoFrameProcessingOffset(long j, int i) {
            C2527w1.this.f10748k.onVideoFrameProcessingOffset(j, i);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4636z
        public /* synthetic */ void onVideoInputFormatChanged(C2521v0 c2521v0) {
            C4635y.m10788c(this, c2521v0);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4636z
        public void onVideoInputFormatChanged(C2521v0 c2521v0, C1768g c1768g) {
            C2527w1.this.f10755r = c2521v0;
            C2527w1.this.f10748k.onVideoInputFormatChanged(c2521v0, c1768g);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4636z
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            C2527w1.this.f10748k.onVideoSizeChanged(i, i2, i3, f);
            Iterator it = C2527w1.this.f10743f.iterator();
            while (it.hasNext()) {
                ((AbstractC4634x) it.next()).onVideoSizeChanged(i, i2, i3, f);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            C2527w1.this.m16950O0(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            C2527w1.this.m16930Y0(surfaceHolder.getSurface(), false);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            C2527w1.this.m16930Y0(null, false);
            C2527w1.this.m16950O0(0, 0);
        }
    }

    protected C2527w1(C2529b c2529b) {
        Context applicationContext = c2529b.f10764a.getApplicationContext();
        this.f10740c = applicationContext;
        C1628d1 c1628d1 = c2529b.f10771h;
        this.f10748k = c1628d1;
        this.f10735M = c2529b.f10773j;
        this.f10727E = c2529b.f10774k;
        this.f10760w = c2529b.f10779p;
        this.f10729G = c2529b.f10778o;
        this.f10754q = c2529b.f10784u;
        SurfaceHolder$CallbackC2530c surfaceHolder$CallbackC2530c = new SurfaceHolder$CallbackC2530c();
        this.f10742e = surfaceHolder$CallbackC2530c;
        Handler handler = new Handler(c2529b.f10772i);
        AbstractC2497q1[] mo17051a = c2529b.f10765b.mo17051a(handler, surfaceHolder$CallbackC2530c, surfaceHolder$CallbackC2530c, surfaceHolder$CallbackC2530c, surfaceHolder$CallbackC2530c);
        this.f10739b = mo17051a;
        this.f10726D = C2476p0.f10472a < 21 ? m16952N0(0) : C1856i0.m19601a(applicationContext);
        this.f10730H = Collections.emptyList();
        this.f10733K = true;
        C2500r0 c2500r0 = new C2500r0(mo17051a, c2529b.f10767d, c2529b.f10768e, c2529b.f10769f, c2529b.f10770g, c1628d1, c2529b.f10780q, c2529b.f10781r, c2529b.f10782s, c2529b.f10783t, c2529b.f10785v, c2529b.f10766c, c2529b.f10772i, this);
        this.f10741d = c2500r0;
        c2500r0.mo16892t(surfaceHolder$CallbackC2530c);
        C1755e0 c1755e0 = new C1755e0(c2529b.f10764a, handler, surfaceHolder$CallbackC2530c);
        this.f10749l = c1755e0;
        c1755e0.m19882b(c2529b.f10777n);
        C1774f0 c1774f0 = new C1774f0(c2529b.f10764a, handler, surfaceHolder$CallbackC2530c);
        this.f10750m = c1774f0;
        c1774f0.m19800m(c2529b.f10775l ? this.f10727E : null);
        C2533x1 c2533x1 = new C2533x1(c2529b.f10764a, handler, surfaceHolder$CallbackC2530c);
        this.f10751n = c2533x1;
        c2533x1.m16842h(C2476p0.m17398c0(this.f10727E.f7512d));
        C2545z1 c2545z1 = new C2545z1(c2529b.f10764a);
        this.f10752o = c2545z1;
        c2545z1.m16789a(c2529b.f10776m != 0);
        C1611a2 c1611a2 = new C1611a2(c2529b.f10764a);
        this.f10753p = c1611a2;
        c1611a2.m20341a(c2529b.f10776m == 2);
        this.f10738P = m16959J0(c2533x1);
        m16942S0(1, 102, Integer.valueOf(this.f10726D));
        m16942S0(2, 102, Integer.valueOf(this.f10726D));
        m16942S0(1, 3, this.f10727E);
        m16942S0(2, 4, Integer.valueOf(this.f10760w));
        m16942S0(1, 101, Boolean.valueOf(this.f10729G));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J0 */
    public static C1778a m16959J0(C2533x1 c2533x1) {
        return new C1778a(0, c2533x1.m16846d(), c2533x1.m16847c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L0 */
    public static int m16956L0(boolean z, int i) {
        return (!z || i == 1) ? 1 : 2;
    }

    /* renamed from: N0 */
    private int m16952N0(int i) {
        AudioTrack audioTrack = this.f10757t;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i) {
            this.f10757t.release();
            this.f10757t = null;
        }
        if (this.f10757t == null) {
            this.f10757t = new AudioTrack(3, 4000, 4, 2, 2, 0, i);
        }
        return this.f10757t.getAudioSessionId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public void m16950O0(int i, int i2) {
        if (i == this.f10763z && i2 == this.f10723A) {
            return;
        }
        this.f10763z = i;
        this.f10723A = i2;
        this.f10748k.m20278t0(i, i2);
        Iterator<AbstractC4634x> it = this.f10743f.iterator();
        while (it.hasNext()) {
            it.next().mo10791c(i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P0 */
    public void m16948P0() {
        this.f10748k.onSkipSilenceEnabledChanged(this.f10729G);
        Iterator<AbstractC1718p> it = this.f10744g.iterator();
        while (it.hasNext()) {
            it.next().onSkipSilenceEnabledChanged(this.f10729G);
        }
    }

    /* renamed from: R0 */
    private void m16944R0() {
        TextureView textureView = this.f10762y;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f10742e) {
                C2485u.m17296h("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f10762y.setSurfaceTextureListener(null);
            }
            this.f10762y = null;
        }
        SurfaceHolder surfaceHolder = this.f10761x;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f10742e);
            this.f10761x = null;
        }
    }

    /* renamed from: S0 */
    private void m16942S0(int i, int i2, Object obj) {
        AbstractC2497q1[] abstractC2497q1Arr;
        for (AbstractC2497q1 abstractC2497q1 : this.f10739b) {
            if (abstractC2497q1.getTrackType() == i) {
                this.f10741d.m17210h0(abstractC2497q1).m18146n(i2).m18147m(obj).m18148l();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public void m16940T0() {
        m16942S0(1, 2, Float.valueOf(this.f10728F * this.f10750m.m19806g()));
    }

    /* renamed from: W0 */
    private void m16934W0(AbstractC4628t abstractC4628t) {
        m16942S0(2, 8, abstractC4628t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public void m16930Y0(Surface surface, boolean z) {
        AbstractC2497q1[] abstractC2497q1Arr;
        ArrayList<C2309n1> arrayList = new ArrayList();
        for (AbstractC2497q1 abstractC2497q1 : this.f10739b) {
            if (abstractC2497q1.getTrackType() == 2) {
                arrayList.add(this.f10741d.m17210h0(abstractC2497q1).m18146n(1).m18147m(surface).m18148l());
            }
        }
        Surface surface2 = this.f10758u;
        if (surface2 != null && surface2 != surface) {
            try {
                for (C2309n1 c2309n1 : arrayList) {
                    c2309n1.m18159a(this.f10754q);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                this.f10741d.m17214Y0(false, C2432p0.m17649b(new C2518u0(3)));
            }
            if (this.f10759v) {
                this.f10758u.release();
            }
        }
        this.f10758u = surface;
        this.f10759v = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public void m16926a1(boolean z, int i, int i2) {
        int i3 = 0;
        boolean z2 = z && i != -1;
        if (z2 && i != 1) {
            i3 = 1;
        }
        this.f10741d.m17216W0(z2, i3, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public void m16924b1() {
        int mo16966G = mo16966G();
        boolean z = true;
        if (mo16966G != 1) {
            if (mo16966G == 2 || mo16966G == 3) {
                boolean m16957K0 = m16957K0();
                C2545z1 c2545z1 = this.f10752o;
                if (!mo16911j() || m16957K0) {
                    z = false;
                }
                c2545z1.m16788b(z);
                this.f10753p.m20340b(mo16911j());
                return;
            } else if (mo16966G != 4) {
                throw new IllegalStateException();
            }
        }
        this.f10752o.m16788b(false);
        this.f10753p.m20340b(false);
    }

    /* renamed from: c1 */
    private void m16922c1() {
        if (Looper.myLooper() != mo16943S()) {
            if (this.f10733K) {
                throw new IllegalStateException("Player is accessed on the wrong thread. See https://exoplayer.dev/issues/player-accessed-on-wrong-thread");
            }
            C2485u.m17295i("SimpleExoPlayer", "Player is accessed on the wrong thread. See https://exoplayer.dev/issues/player-accessed-on-wrong-thread", this.f10734L ? null : new IllegalStateException());
            this.f10734L = true;
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: A */
    public C2432p0 mo16977A() {
        m16922c1();
        return this.f10741d.mo16977A();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: B */
    public void mo16975B(boolean z) {
        m16922c1();
        int m19797p = this.f10750m.m19797p(z, mo16966G());
        m16926a1(z, m19797p, m16956L0(z, m19797p));
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: C */
    public AbstractC2201m1.AbstractC2205d mo16973C() {
        return this;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: D */
    public long mo16971D() {
        m16922c1();
        return this.f10741d.mo16971D();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: F */
    public long mo16968F() {
        m16922c1();
        return this.f10741d.mo16968F();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: G */
    public int mo16966G() {
        m16922c1();
        return this.f10741d.mo16966G();
    }

    /* renamed from: G0 */
    public void m16965G0(AbstractC1635f1 abstractC1635f1) {
        C2445f.m17560e(abstractC1635f1);
        this.f10748k.m20305g(abstractC1635f1);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2204c
    /* renamed from: H */
    public List<C2314c> mo16964H() {
        m16922c1();
        return this.f10730H;
    }

    /* renamed from: H0 */
    public void m16963H0() {
        m16922c1();
        m16944R0();
        m16930Y0(null, false);
        m16950O0(0, 0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2205d
    /* renamed from: I */
    public void mo16962I(AbstractC4629u abstractC4629u) {
        m16922c1();
        if (this.f10731I != abstractC4629u) {
            return;
        }
        m16942S0(2, 6, null);
    }

    /* renamed from: I0 */
    public void m16961I0(SurfaceHolder surfaceHolder) {
        m16922c1();
        if (surfaceHolder == null || surfaceHolder != this.f10761x) {
            return;
        }
        m16932X0(null);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: J */
    public int mo16960J() {
        m16922c1();
        return this.f10741d.mo16960J();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: K */
    public void mo16958K(int i) {
        m16922c1();
        this.f10741d.mo16958K(i);
    }

    /* renamed from: K0 */
    public boolean m16957K0() {
        m16922c1();
        return this.f10741d.m17208j0();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2205d
    /* renamed from: M */
    public void mo16955M(SurfaceView surfaceView) {
        m16922c1();
        SurfaceHolder surfaceHolder = null;
        if (!(surfaceView instanceof VideoDecoderGLSurfaceView)) {
            if (surfaceView != null) {
                surfaceHolder = surfaceView.getHolder();
            }
            m16961I0(surfaceHolder);
        } else if (surfaceView.getHolder() != this.f10761x) {
        } else {
            m16934W0(null);
            this.f10761x = null;
        }
    }

    /* renamed from: M0 */
    public int m16954M0() {
        m16922c1();
        return this.f10741d.m17204n0();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2204c
    /* renamed from: N */
    public void mo16953N(AbstractC2326l abstractC2326l) {
        C2445f.m17560e(abstractC2326l);
        this.f10745h.add(abstractC2326l);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: O */
    public int mo16951O() {
        m16922c1();
        return this.f10741d.mo16951O();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: P */
    public C2265s0 mo16949P() {
        m16922c1();
        return this.f10741d.mo16949P();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: Q */
    public int mo16947Q() {
        m16922c1();
        return this.f10741d.mo16947Q();
    }

    /* renamed from: Q0 */
    public void m16946Q0() {
        AudioTrack audioTrack;
        m16922c1();
        if (C2476p0.f10472a < 21 && (audioTrack = this.f10757t) != null) {
            audioTrack.release();
            this.f10757t = null;
        }
        this.f10749l.m19882b(false);
        this.f10751n.m16843g();
        this.f10752o.m16788b(false);
        this.f10753p.m20340b(false);
        this.f10750m.m19804i();
        this.f10741d.m17223P0();
        this.f10748k.m20274v0();
        m16944R0();
        Surface surface = this.f10758u;
        if (surface != null) {
            if (this.f10759v) {
                surface.release();
            }
            this.f10758u = null;
        }
        if (this.f10736N) {
            ((C2441d0) C2445f.m17560e(this.f10735M)).m17567c(0);
            this.f10736N = false;
        }
        this.f10730H = Collections.emptyList();
        this.f10737O = true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: R */
    public AbstractC2539y1 mo16945R() {
        m16922c1();
        return this.f10741d.mo16945R();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: S */
    public Looper mo16943S() {
        return this.f10741d.mo16943S();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: T */
    public boolean mo16941T() {
        m16922c1();
        return this.f10741d.mo16941T();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: U */
    public long mo16939U() {
        m16922c1();
        return this.f10741d.mo16939U();
    }

    /* renamed from: U0 */
    public void m16938U0(AbstractC2216e0 abstractC2216e0) {
        m16922c1();
        this.f10748k.m20272w0();
        this.f10741d.m17220S0(abstractC2216e0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2205d
    /* renamed from: V */
    public void mo16937V(TextureView textureView) {
        m16922c1();
        m16944R0();
        if (textureView != null) {
            m16934W0(null);
        }
        this.f10762y = textureView;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != null) {
                C2485u.m17296h("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
            }
            textureView.setSurfaceTextureListener(this.f10742e);
            SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
            if (surfaceTexture != null) {
                m16930Y0(new Surface(surfaceTexture), true);
                m16950O0(textureView.getWidth(), textureView.getHeight());
                return;
            }
        }
        m16930Y0(null, true);
        m16950O0(0, 0);
    }

    /* renamed from: V0 */
    public void m16936V0(C2524v1 c2524v1) {
        m16922c1();
        this.f10741d.m17215X0(c2524v1);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: W */
    public C2424l mo16935W() {
        m16922c1();
        return this.f10741d.mo16935W();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: X */
    public int mo16933X(int i) {
        m16922c1();
        return this.f10741d.mo16933X(i);
    }

    /* renamed from: X0 */
    public void m16932X0(SurfaceHolder surfaceHolder) {
        m16922c1();
        m16944R0();
        if (surfaceHolder != null) {
            m16934W0(null);
        }
        this.f10761x = surfaceHolder;
        if (surfaceHolder != null) {
            surfaceHolder.addCallback(this.f10742e);
            Surface surface = surfaceHolder.getSurface();
            if (surface != null && surface.isValid()) {
                m16930Y0(surface, false);
                Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
                m16950O0(surfaceFrame.width(), surfaceFrame.height());
                return;
            }
        }
        m16930Y0(null, false);
        m16950O0(0, 0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2205d
    /* renamed from: Y */
    public void mo16931Y(AbstractC4634x abstractC4634x) {
        this.f10743f.remove(abstractC4634x);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: Z */
    public AbstractC2201m1.AbstractC2204c mo16929Z() {
        return this;
    }

    /* renamed from: Z0 */
    public void m16928Z0(float f) {
        m16922c1();
        float m17373p = C2476p0.m17373p(f, 0.0f, 1.0f);
        if (this.f10728F == m17373p) {
            return;
        }
        this.f10728F = m17373p;
        m16940T0();
        this.f10748k.m20276u0(m17373p);
        Iterator<AbstractC1718p> it = this.f10744g.iterator();
        while (it.hasNext()) {
            it.next().m20081a(m17373p);
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2205d
    /* renamed from: a */
    public void mo16927a(Surface surface) {
        m16922c1();
        m16944R0();
        if (surface != null) {
            m16934W0(null);
        }
        int i = 0;
        m16930Y0(surface, false);
        if (surface != null) {
            i = -1;
        }
        m16950O0(i, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2205d
    /* renamed from: b */
    public void mo16925b(AbstractC4597a abstractC4597a) {
        m16922c1();
        this.f10732J = abstractC4597a;
        m16942S0(6, 7, abstractC4597a);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: c */
    public C2066j1 mo16923c() {
        m16922c1();
        return this.f10741d.mo16923c();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: d */
    public void mo16921d(C2066j1 c2066j1) {
        m16922c1();
        this.f10741d.mo16921d(c2066j1);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: e */
    public void mo16920e() {
        m16922c1();
        boolean mo16911j = mo16911j();
        int m19797p = this.f10750m.m19797p(mo16911j, 2);
        m16926a1(mo16911j, m19797p, m16956L0(mo16911j, m19797p));
        this.f10741d.mo16920e();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: f */
    public boolean mo16919f() {
        m16922c1();
        return this.f10741d.mo16919f();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: g */
    public long mo16917g() {
        m16922c1();
        return this.f10741d.mo16917g();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    public long getCurrentPosition() {
        m16922c1();
        return this.f10741d.getCurrentPosition();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    public long getDuration() {
        m16922c1();
        return this.f10741d.getDuration();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: h */
    public void mo16915h(int i, long j) {
        m16922c1();
        this.f10748k.m20282r0();
        this.f10741d.mo16915h(i, j);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2205d
    /* renamed from: i */
    public void mo16913i(AbstractC4629u abstractC4629u) {
        m16922c1();
        this.f10731I = abstractC4629u;
        m16942S0(2, 6, abstractC4629u);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: j */
    public boolean mo16911j() {
        m16922c1();
        return this.f10741d.mo16911j();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2205d
    /* renamed from: k */
    public void mo16909k(Surface surface) {
        m16922c1();
        if (surface == null || surface != this.f10758u) {
            return;
        }
        m16963H0();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: l */
    public void mo16907l(boolean z) {
        m16922c1();
        this.f10741d.mo16907l(z);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: m */
    public void mo16905m(boolean z) {
        m16922c1();
        this.f10750m.m19797p(mo16911j(), 1);
        this.f10741d.mo16905m(z);
        this.f10730H = Collections.emptyList();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2496q0
    /* renamed from: n */
    public AbstractC2428n mo16903n() {
        m16922c1();
        return this.f10741d.mo16903n();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: o */
    public List<C2110a> mo16901o() {
        m16922c1();
        return this.f10741d.mo16901o();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2205d
    /* renamed from: p */
    public void mo16899p(AbstractC4597a abstractC4597a) {
        m16922c1();
        if (this.f10732J != abstractC4597a) {
            return;
        }
        m16942S0(6, 7, null);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: q */
    public int mo16897q() {
        m16922c1();
        return this.f10741d.mo16897q();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2205d
    /* renamed from: s */
    public void mo16894s(TextureView textureView) {
        m16922c1();
        if (textureView == null || textureView != this.f10762y) {
            return;
        }
        mo16937V(null);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: t */
    public void mo16892t(AbstractC2201m1.AbstractC2202a abstractC2202a) {
        C2445f.m17560e(abstractC2202a);
        this.f10741d.mo16892t(abstractC2202a);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: u */
    public int mo16890u() {
        m16922c1();
        return this.f10741d.mo16890u();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2205d
    /* renamed from: v */
    public void mo16888v(SurfaceView surfaceView) {
        m16922c1();
        if (!(surfaceView instanceof VideoDecoderGLSurfaceView)) {
            m16932X0(surfaceView == null ? null : surfaceView.getHolder());
            return;
        }
        AbstractC4628t m10945x68c138e3 = ((VideoDecoderGLSurfaceView) surfaceView).m10945x68c138e3();
        m16963H0();
        this.f10761x = surfaceView.getHolder();
        m16934W0(m10945x68c138e3);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2204c
    /* renamed from: w */
    public void mo16886w(AbstractC2326l abstractC2326l) {
        this.f10745h.remove(abstractC2326l);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: x */
    public void mo16884x(AbstractC2201m1.AbstractC2202a abstractC2202a) {
        this.f10741d.mo16884x(abstractC2202a);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1
    /* renamed from: y */
    public int mo16882y() {
        m16922c1();
        return this.f10741d.mo16882y();
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2201m1.AbstractC2205d
    /* renamed from: z */
    public void mo16880z(AbstractC4634x abstractC4634x) {
        C2445f.m17560e(abstractC4634x);
        this.f10743f.add(abstractC4634x);
    }
}
