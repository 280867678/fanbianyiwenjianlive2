package p063c.p120j.p121a.p122a;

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
import com.google.android.exoplayer2.upstream.AbstractC4598h;
import com.google.android.exoplayer2.upstream.C4657t;
import com.google.android.exoplayer2.video.AbstractC4701t;
import com.google.android.exoplayer2.video.AbstractC4702u;
import com.google.android.exoplayer2.video.AbstractC4707x;
import com.google.android.exoplayer2.video.AbstractC4709z;
import com.google.android.exoplayer2.video.C4708y;
import com.google.android.exoplayer2.video.VideoDecoderGLSurfaceView;
import com.google.android.exoplayer2.video.p329a0.AbstractC4670a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import p063c.p120j.p121a.p122a.AbstractC2225m1;
import p063c.p120j.p121a.p122a.C1779e0;
import p063c.p120j.p121a.p122a.C1798f0;
import p063c.p120j.p121a.p122a.C2215l0;
import p063c.p120j.p121a.p122a.C2557x1;
import p063c.p120j.p121a.p122a.p123b2.AbstractC1659f1;
import p063c.p120j.p121a.p122a.p123b2.C1652d1;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1742p;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1747s;
import p063c.p120j.p121a.p122a.p124c2.C1738n;
import p063c.p120j.p121a.p122a.p124c2.C1746r;
import p063c.p120j.p121a.p122a.p126e2.C1788d;
import p063c.p120j.p121a.p122a.p126e2.C1792g;
import p063c.p120j.p121a.p122a.p127f2.AbstractC1803b;
import p063c.p120j.p121a.p122a.p127f2.C1802a;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.C1919h;
import p063c.p120j.p121a.p122a.p144k2.AbstractC2142f;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2240e0;
import p063c.p120j.p121a.p122a.p153m2.AbstractC2250h0;
import p063c.p120j.p121a.p122a.p153m2.C2288s;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2350l;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2452n;
import p063c.p120j.p121a.p122a.p166o2.C2429f;
import p063c.p120j.p121a.p122a.p166o2.C2448l;
import p063c.p120j.p121a.p122a.p167p2.AbstractC2476h;
import p063c.p120j.p121a.p122a.p167p2.C2465d0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.w1 */
/* loaded from: classes.dex */
public class C2551w1 extends AbstractC1805g0 implements AbstractC2520q0, AbstractC2225m1.AbstractC2229d, AbstractC2225m1.AbstractC2228c {

    /* renamed from: A */
    private int f10751A;

    /* renamed from: B */
    private C1788d f10752B;

    /* renamed from: C */
    private C1788d f10753C;

    /* renamed from: D */
    private int f10754D;

    /* renamed from: E */
    private C1738n f10755E;

    /* renamed from: G */
    private boolean f10757G;

    /* renamed from: H */
    private List<C2338c> f10758H;

    /* renamed from: I */
    private AbstractC4702u f10759I;

    /* renamed from: J */
    private AbstractC4670a f10760J;

    /* renamed from: K */
    private boolean f10761K;

    /* renamed from: L */
    private boolean f10762L;

    /* renamed from: M */
    private C2465d0 f10763M;

    /* renamed from: N */
    private boolean f10764N;

    /* renamed from: O */
    private boolean f10765O;

    /* renamed from: P */
    private C1802a f10766P;

    /* renamed from: b */
    protected final AbstractC2521q1[] f10767b;

    /* renamed from: c */
    private final Context f10768c;

    /* renamed from: d */
    private final C2524r0 f10769d;

    /* renamed from: e */
    private final SurfaceHolder$CallbackC2554c f10770e;

    /* renamed from: k */
    private final C1652d1 f10776k;

    /* renamed from: l */
    private final C1779e0 f10777l;

    /* renamed from: m */
    private final C1798f0 f10778m;

    /* renamed from: n */
    private final C2557x1 f10779n;

    /* renamed from: o */
    private final C2569z1 f10780o;

    /* renamed from: p */
    private final C1635a2 f10781p;

    /* renamed from: q */
    private final long f10782q;

    /* renamed from: r */
    private C2545v0 f10783r;

    /* renamed from: s */
    private C2545v0 f10784s;

    /* renamed from: t */
    private AudioTrack f10785t;

    /* renamed from: u */
    private Surface f10786u;

    /* renamed from: v */
    private boolean f10787v;

    /* renamed from: w */
    private int f10788w;

    /* renamed from: x */
    private SurfaceHolder f10789x;

    /* renamed from: y */
    private TextureView f10790y;

    /* renamed from: z */
    private int f10791z;

    /* renamed from: f */
    private final CopyOnWriteArraySet<AbstractC4707x> f10771f = new CopyOnWriteArraySet<>();

    /* renamed from: g */
    private final CopyOnWriteArraySet<AbstractC1742p> f10772g = new CopyOnWriteArraySet<>();

    /* renamed from: h */
    private final CopyOnWriteArraySet<AbstractC2350l> f10773h = new CopyOnWriteArraySet<>();

    /* renamed from: i */
    private final CopyOnWriteArraySet<AbstractC2142f> f10774i = new CopyOnWriteArraySet<>();

    /* renamed from: j */
    private final CopyOnWriteArraySet<AbstractC1803b> f10775j = new CopyOnWriteArraySet<>();

    /* renamed from: F */
    private float f10756F = 1.0f;

    /* renamed from: c.j.a.a.w1$b */
    /* loaded from: classes.dex */
    public static final class C2553b {

        /* renamed from: a */
        private final Context f10792a;

        /* renamed from: b */
        private final AbstractC2543u1 f10793b;

        /* renamed from: c */
        private AbstractC2476h f10794c;

        /* renamed from: d */
        private AbstractC2452n f10795d;

        /* renamed from: e */
        private AbstractC2250h0 f10796e;

        /* renamed from: f */
        private AbstractC2568z0 f10797f;

        /* renamed from: g */
        private AbstractC4598h f10798g;

        /* renamed from: h */
        private C1652d1 f10799h;

        /* renamed from: i */
        private Looper f10800i;

        /* renamed from: j */
        private C2465d0 f10801j;

        /* renamed from: k */
        private C1738n f10802k;

        /* renamed from: l */
        private boolean f10803l;

        /* renamed from: m */
        private int f10804m;

        /* renamed from: n */
        private boolean f10805n;

        /* renamed from: o */
        private boolean f10806o;

        /* renamed from: p */
        private int f10807p;

        /* renamed from: q */
        private boolean f10808q;

        /* renamed from: r */
        private C2548v1 f10809r;

        /* renamed from: s */
        private AbstractC2562y0 f10810s;

        /* renamed from: t */
        private long f10811t;

        /* renamed from: u */
        private long f10812u;

        /* renamed from: v */
        private boolean f10813v;

        /* renamed from: w */
        private boolean f10814w;

        public C2553b(Context context, AbstractC2543u1 abstractC2543u1) {
            this(context, abstractC2543u1, new C1919h());
        }

        public C2553b(Context context, AbstractC2543u1 abstractC2543u1, AbstractC2062o abstractC2062o) {
            this(context, abstractC2543u1, new C2429f(context), new C2288s(context, abstractC2062o), new C2224m0(), C4657t.m11898l(context), new C1652d1(AbstractC2476h.f10460a));
        }

        public C2553b(Context context, AbstractC2543u1 abstractC2543u1, AbstractC2452n abstractC2452n, AbstractC2250h0 abstractC2250h0, AbstractC2568z0 abstractC2568z0, AbstractC4598h abstractC4598h, C1652d1 c1652d1) {
            this.f10792a = context;
            this.f10793b = abstractC2543u1;
            this.f10795d = abstractC2452n;
            this.f10796e = abstractC2250h0;
            this.f10797f = abstractC2568z0;
            this.f10798g = abstractC4598h;
            this.f10799h = c1652d1;
            this.f10800i = C2500p0.m18434O();
            this.f10802k = C1738n.f7537a;
            this.f10804m = 0;
            this.f10807p = 1;
            this.f10808q = true;
            this.f10809r = C2548v1.f10745e;
            this.f10810s = new C2215l0.C2217b().m19518a();
            this.f10794c = AbstractC2476h.f10460a;
            this.f10811t = 500L;
            this.f10812u = 2000L;
        }

        /* renamed from: w */
        public C2551w1 m17863w() {
            C2469f.m18566f(!this.f10814w);
            this.f10814w = true;
            return new C2551w1(this);
        }

        /* renamed from: x */
        public C2553b m17862x(AbstractC2568z0 abstractC2568z0) {
            C2469f.m18566f(!this.f10814w);
            this.f10797f = abstractC2568z0;
            return this;
        }

        /* renamed from: y */
        public C2553b m17861y(Looper looper) {
            C2469f.m18566f(!this.f10814w);
            this.f10800i = looper;
            return this;
        }

        /* renamed from: z */
        public C2553b m17860z(AbstractC2452n abstractC2452n) {
            C2469f.m18566f(!this.f10814w);
            this.f10795d = abstractC2452n;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.w1$c */
    /* loaded from: classes.dex */
    public final class SurfaceHolder$CallbackC2554c implements AbstractC4709z, AbstractC1747s, AbstractC2350l, AbstractC2142f, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, C1798f0.AbstractC1800b, C1779e0.AbstractC1781b, C2557x1.AbstractC2559b, AbstractC2225m1.AbstractC2226a {
        private SurfaceHolder$CallbackC2554c() {
        }

        @Override // p063c.p120j.p121a.p122a.C2557x1.AbstractC2559b
        /* renamed from: a */
        public void mo17847a(int i) {
            C1802a m17966J0 = C2551w1.m17966J0(C2551w1.this.f10779n);
            if (!m17966J0.equals(C2551w1.this.f10766P)) {
                C2551w1.this.f10766P = m17966J0;
                Iterator it = C2551w1.this.f10775j.iterator();
                while (it.hasNext()) {
                    ((AbstractC1803b) it.next()).m20799b(m17966J0);
                }
            }
        }

        @Override // p063c.p120j.p121a.p122a.C1779e0.AbstractC1781b
        /* renamed from: b */
        public void mo17859b() {
            C2551w1.this.m17933a1(false, -1, 3);
        }

        @Override // p063c.p120j.p121a.p122a.C1798f0.AbstractC1800b
        /* renamed from: c */
        public void mo17858c(float f) {
            C2551w1.this.m17947T0();
        }

        @Override // p063c.p120j.p121a.p122a.C1798f0.AbstractC1800b
        /* renamed from: d */
        public void mo17857d(int i) {
            boolean mo17918j = C2551w1.this.mo17918j();
            C2551w1.this.m17933a1(mo17918j, i, C2551w1.m17963L0(mo17918j, i));
        }

        @Override // p063c.p120j.p121a.p122a.C2557x1.AbstractC2559b
        /* renamed from: e */
        public void mo17846e(int i, boolean z) {
            Iterator it = C2551w1.this.f10775j.iterator();
            while (it.hasNext()) {
                ((AbstractC1803b) it.next()).m20800a(i, z);
            }
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
        public void onAudioDecoderInitialized(String str, long j, long j2) {
            C2551w1.this.f10776k.onAudioDecoderInitialized(str, j, j2);
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
        public void onAudioDecoderReleased(String str) {
            C2551w1.this.f10776k.onAudioDecoderReleased(str);
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
        public void onAudioDisabled(C1788d c1788d) {
            C2551w1.this.f10776k.onAudioDisabled(c1788d);
            C2551w1.this.f10784s = null;
            C2551w1.this.f10753C = null;
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
        public void onAudioEnabled(C1788d c1788d) {
            C2551w1.this.f10753C = c1788d;
            C2551w1.this.f10776k.onAudioEnabled(c1788d);
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
        public /* synthetic */ void onAudioInputFormatChanged(C2545v0 c2545v0) {
            C1746r.m21086b(this, c2545v0);
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
        public void onAudioInputFormatChanged(C2545v0 c2545v0, C1792g c1792g) {
            C2551w1.this.f10784s = c2545v0;
            C2551w1.this.f10776k.onAudioInputFormatChanged(c2545v0, c1792g);
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
        public void onAudioPositionAdvancing(long j) {
            C2551w1.this.f10776k.onAudioPositionAdvancing(j);
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
        public void onAudioSinkError(Exception exc) {
            C2551w1.this.f10776k.onAudioSinkError(exc);
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
        public void onAudioUnderrun(int i, long j, long j2) {
            C2551w1.this.f10776k.onAudioUnderrun(i, j, j2);
        }

        @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2350l
        public void onCues(List<C2338c> list) {
            C2551w1.this.f10758H = list;
            Iterator it = C2551w1.this.f10773h.iterator();
            while (it.hasNext()) {
                ((AbstractC2350l) it.next()).onCues(list);
            }
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4709z
        public void onDroppedFrames(int i, long j) {
            C2551w1.this.f10776k.onDroppedFrames(i, j);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onEvents(AbstractC2225m1 abstractC2225m1, AbstractC2225m1.C2227b c2227b) {
            C2218l1.m19517a(this, abstractC2225m1, c2227b);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
        public /* synthetic */ void mo12x285eed75(boolean z) {
            C2218l1.m19516b(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        /* renamed from: onExperimentalSleepingForOffloadChanged */
        public void mo11x87d9a236(boolean z) {
            C2551w1.this.m17931b1();
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public void onIsLoadingChanged(boolean z) {
            C2551w1 c2551w1;
            if (C2551w1.this.f10763M != null) {
                boolean z2 = false;
                if (z && !C2551w1.this.f10764N) {
                    C2551w1.this.f10763M.m18576a(0);
                    c2551w1 = C2551w1.this;
                    z2 = true;
                } else if (z || !C2551w1.this.f10764N) {
                    return;
                } else {
                    C2551w1.this.f10763M.m18574c(0);
                    c2551w1 = C2551w1.this;
                }
                c2551w1.f10764N = z2;
            }
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onIsPlayingChanged(boolean z) {
            C2218l1.m19513e(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onLoadingChanged(boolean z) {
            C2218l1.m19512f(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onMediaItemTransition(C1627a1 c1627a1, int i) {
            C2218l1.m19511g(this, c1627a1, i);
        }

        @Override // p063c.p120j.p121a.p122a.p144k2.AbstractC2142f
        public void onMetadata(C2134a c2134a) {
            C2551w1.this.f10776k.m21287s0(c2134a);
            Iterator it = C2551w1.this.f10774i.iterator();
            while (it.hasNext()) {
                ((AbstractC2142f) it.next()).onMetadata(c2134a);
            }
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public void onPlayWhenReadyChanged(boolean z, int i) {
            C2551w1.this.m17931b1();
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPlaybackParametersChanged(C2090j1 c2090j1) {
            C2218l1.m19509i(this, c2090j1);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public void onPlaybackStateChanged(int i) {
            C2551w1.this.m17931b1();
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        /* renamed from: onPlaybackSuppressionReasonChanged */
        public /* synthetic */ void mo10x54c8497(int i) {
            C2218l1.m19507k(this, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPlayerError(C2456p0 c2456p0) {
            C2218l1.m19506l(this, c2456p0);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
            C2218l1.m19505m(this, z, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onPositionDiscontinuity(int i) {
            C2218l1.m19504n(this, i);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4709z
        public void onRenderedFirstFrame(Surface surface) {
            C2551w1.this.f10776k.onRenderedFirstFrame(surface);
            if (C2551w1.this.f10786u == surface) {
                Iterator it = C2551w1.this.f10771f.iterator();
                while (it.hasNext()) {
                    ((AbstractC4707x) it.next()).mo11702b();
                }
            }
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onRepeatModeChanged(int i) {
            C2218l1.m19503o(this, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onSeekProcessed() {
            C2218l1.m19502p(this);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            C2218l1.m19501q(this, z);
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1747s
        public void onSkipSilenceEnabledChanged(boolean z) {
            if (C2551w1.this.f10757G == z) {
                return;
            }
            C2551w1.this.f10757G = z;
            C2551w1.this.m17955P0();
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onStaticMetadataChanged(List list) {
            C2218l1.m19500r(this, list);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            C2551w1.this.m17937Y0(new Surface(surfaceTexture), true);
            C2551w1.this.m17957O0(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C2551w1.this.m17937Y0(null, true);
            C2551w1.this.m17957O0(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            C2551w1.this.m17957O0(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onTimelineChanged(AbstractC2563y1 abstractC2563y1, int i) {
            C2218l1.m19499s(this, abstractC2563y1, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onTimelineChanged(AbstractC2563y1 abstractC2563y1, Object obj, int i) {
            C2218l1.m19498t(this, abstractC2563y1, obj, i);
        }

        @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2226a
        public /* synthetic */ void onTracksChanged(C2289s0 c2289s0, C2448l c2448l) {
            C2218l1.m19497u(this, c2289s0, c2448l);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4709z
        public void onVideoDecoderInitialized(String str, long j, long j2) {
            C2551w1.this.f10776k.onVideoDecoderInitialized(str, j, j2);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4709z
        public void onVideoDecoderReleased(String str) {
            C2551w1.this.f10776k.onVideoDecoderReleased(str);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4709z
        public void onVideoDisabled(C1788d c1788d) {
            C2551w1.this.f10776k.onVideoDisabled(c1788d);
            C2551w1.this.f10783r = null;
            C2551w1.this.f10752B = null;
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4709z
        public void onVideoEnabled(C1788d c1788d) {
            C2551w1.this.f10752B = c1788d;
            C2551w1.this.f10776k.onVideoEnabled(c1788d);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4709z
        public void onVideoFrameProcessingOffset(long j, int i) {
            C2551w1.this.f10776k.onVideoFrameProcessingOffset(j, i);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4709z
        public /* synthetic */ void onVideoInputFormatChanged(C2545v0 c2545v0) {
            C4708y.m11698c(this, c2545v0);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4709z
        public void onVideoInputFormatChanged(C2545v0 c2545v0, C1792g c1792g) {
            C2551w1.this.f10783r = c2545v0;
            C2551w1.this.f10776k.onVideoInputFormatChanged(c2545v0, c1792g);
        }

        @Override // com.google.android.exoplayer2.video.AbstractC4709z
        public void onVideoSizeChanged(int i, int i2, int i3, float f) {
            C2551w1.this.f10776k.onVideoSizeChanged(i, i2, i3, f);
            Iterator it = C2551w1.this.f10771f.iterator();
            while (it.hasNext()) {
                ((AbstractC4707x) it.next()).onVideoSizeChanged(i, i2, i3, f);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            C2551w1.this.m17957O0(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            C2551w1.this.m17937Y0(surfaceHolder.getSurface(), false);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            C2551w1.this.m17937Y0(null, false);
            C2551w1.this.m17957O0(0, 0);
        }
    }

    protected C2551w1(C2553b c2553b) {
        Context applicationContext = c2553b.f10792a.getApplicationContext();
        this.f10768c = applicationContext;
        C1652d1 c1652d1 = c2553b.f10799h;
        this.f10776k = c1652d1;
        this.f10763M = c2553b.f10801j;
        this.f10755E = c2553b.f10802k;
        this.f10788w = c2553b.f10807p;
        this.f10757G = c2553b.f10806o;
        this.f10782q = c2553b.f10812u;
        SurfaceHolder$CallbackC2554c surfaceHolder$CallbackC2554c = new SurfaceHolder$CallbackC2554c();
        this.f10770e = surfaceHolder$CallbackC2554c;
        Handler handler = new Handler(c2553b.f10800i);
        AbstractC2521q1[] mo18058a = c2553b.f10793b.mo18058a(handler, surfaceHolder$CallbackC2554c, surfaceHolder$CallbackC2554c, surfaceHolder$CallbackC2554c, surfaceHolder$CallbackC2554c);
        this.f10767b = mo18058a;
        this.f10754D = C2500p0.f10500a < 21 ? m17959N0(0) : C1880i0.m20608a(applicationContext);
        this.f10758H = Collections.emptyList();
        this.f10761K = true;
        C2524r0 c2524r0 = new C2524r0(mo18058a, c2553b.f10795d, c2553b.f10796e, c2553b.f10797f, c2553b.f10798g, c1652d1, c2553b.f10808q, c2553b.f10809r, c2553b.f10810s, c2553b.f10811t, c2553b.f10813v, c2553b.f10794c, c2553b.f10800i, this);
        this.f10769d = c2524r0;
        c2524r0.mo17899t(surfaceHolder$CallbackC2554c);
        C1779e0 c1779e0 = new C1779e0(c2553b.f10792a, handler, surfaceHolder$CallbackC2554c);
        this.f10777l = c1779e0;
        c1779e0.m20889b(c2553b.f10805n);
        C1798f0 c1798f0 = new C1798f0(c2553b.f10792a, handler, surfaceHolder$CallbackC2554c);
        this.f10778m = c1798f0;
        c1798f0.m20807m(c2553b.f10803l ? this.f10755E : null);
        C2557x1 c2557x1 = new C2557x1(c2553b.f10792a, handler, surfaceHolder$CallbackC2554c);
        this.f10779n = c2557x1;
        c2557x1.m17849h(C2500p0.m18405c0(this.f10755E.f7540d));
        C2569z1 c2569z1 = new C2569z1(c2553b.f10792a);
        this.f10780o = c2569z1;
        c2569z1.m17796a(c2553b.f10804m != 0);
        C1635a2 c1635a2 = new C1635a2(c2553b.f10792a);
        this.f10781p = c1635a2;
        c1635a2.m21348a(c2553b.f10804m == 2);
        this.f10766P = m17966J0(c2557x1);
        m17949S0(1, 102, Integer.valueOf(this.f10754D));
        m17949S0(2, 102, Integer.valueOf(this.f10754D));
        m17949S0(1, 3, this.f10755E);
        m17949S0(2, 4, Integer.valueOf(this.f10788w));
        m17949S0(1, 101, Boolean.valueOf(this.f10757G));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J0 */
    public static C1802a m17966J0(C2557x1 c2557x1) {
        return new C1802a(0, c2557x1.m17853d(), c2557x1.m17854c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L0 */
    public static int m17963L0(boolean z, int i) {
        return (!z || i == 1) ? 1 : 2;
    }

    /* renamed from: N0 */
    private int m17959N0(int i) {
        AudioTrack audioTrack = this.f10785t;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i) {
            this.f10785t.release();
            this.f10785t = null;
        }
        if (this.f10785t == null) {
            this.f10785t = new AudioTrack(3, 4000, 4, 2, 2, 0, i);
        }
        return this.f10785t.getAudioSessionId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O0 */
    public void m17957O0(int i, int i2) {
        if (i == this.f10791z && i2 == this.f10751A) {
            return;
        }
        this.f10791z = i;
        this.f10751A = i2;
        this.f10776k.m21285t0(i, i2);
        Iterator<AbstractC4707x> it = this.f10771f.iterator();
        while (it.hasNext()) {
            it.next().mo11701c(i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P0 */
    public void m17955P0() {
        this.f10776k.onSkipSilenceEnabledChanged(this.f10757G);
        Iterator<AbstractC1742p> it = this.f10772g.iterator();
        while (it.hasNext()) {
            it.next().onSkipSilenceEnabledChanged(this.f10757G);
        }
    }

    /* renamed from: R0 */
    private void m17951R0() {
        TextureView textureView = this.f10790y;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f10770e) {
                C2509u.m18303h("SimpleExoPlayer", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f10790y.setSurfaceTextureListener(null);
            }
            this.f10790y = null;
        }
        SurfaceHolder surfaceHolder = this.f10789x;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f10770e);
            this.f10789x = null;
        }
    }

    /* renamed from: S0 */
    private void m17949S0(int i, int i2, Object obj) {
        AbstractC2521q1[] abstractC2521q1Arr;
        for (AbstractC2521q1 abstractC2521q1 : this.f10767b) {
            if (abstractC2521q1.getTrackType() == i) {
                this.f10769d.m18217h0(abstractC2521q1).m19153n(i2).m19154m(obj).m19155l();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T0 */
    public void m17947T0() {
        m17949S0(1, 2, Float.valueOf(this.f10756F * this.f10778m.m20813g()));
    }

    /* renamed from: W0 */
    private void m17941W0(AbstractC4701t abstractC4701t) {
        m17949S0(2, 8, abstractC4701t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y0 */
    public void m17937Y0(Surface surface, boolean z) {
        AbstractC2521q1[] abstractC2521q1Arr;
        ArrayList<C2333n1> arrayList = new ArrayList();
        for (AbstractC2521q1 abstractC2521q1 : this.f10767b) {
            if (abstractC2521q1.getTrackType() == 2) {
                arrayList.add(this.f10769d.m18217h0(abstractC2521q1).m19153n(1).m19154m(surface).m19155l());
            }
        }
        Surface surface2 = this.f10786u;
        if (surface2 != null && surface2 != surface) {
            try {
                for (C2333n1 c2333n1 : arrayList) {
                    c2333n1.m19166a(this.f10782q);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                this.f10769d.m18221Y0(false, C2456p0.m18656b(new C2542u0(3)));
            }
            if (this.f10787v) {
                this.f10786u.release();
            }
        }
        this.f10786u = surface;
        this.f10787v = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public void m17933a1(boolean z, int i, int i2) {
        int i3 = 0;
        boolean z2 = z && i != -1;
        if (z2 && i != 1) {
            i3 = 1;
        }
        this.f10769d.m18223W0(z2, i3, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public void m17931b1() {
        int mo17973G = mo17973G();
        boolean z = true;
        if (mo17973G != 1) {
            if (mo17973G == 2 || mo17973G == 3) {
                boolean m17964K0 = m17964K0();
                C2569z1 c2569z1 = this.f10780o;
                if (!mo17918j() || m17964K0) {
                    z = false;
                }
                c2569z1.m17795b(z);
                this.f10781p.m21347b(mo17918j());
                return;
            } else if (mo17973G != 4) {
                throw new IllegalStateException();
            }
        }
        this.f10780o.m17795b(false);
        this.f10781p.m21347b(false);
    }

    /* renamed from: c1 */
    private void m17929c1() {
        if (Looper.myLooper() != mo17950S()) {
            if (this.f10761K) {
                throw new IllegalStateException("Player is accessed on the wrong thread. See https://exoplayer.dev/issues/player-accessed-on-wrong-thread");
            }
            C2509u.m18302i("SimpleExoPlayer", "Player is accessed on the wrong thread. See https://exoplayer.dev/issues/player-accessed-on-wrong-thread", this.f10762L ? null : new IllegalStateException());
            this.f10762L = true;
        }
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: A */
    public C2456p0 mo17984A() {
        m17929c1();
        return this.f10769d.mo17984A();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: B */
    public void mo17982B(boolean z) {
        m17929c1();
        int m20804p = this.f10778m.m20804p(z, mo17973G());
        m17933a1(z, m20804p, m17963L0(z, m20804p));
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: C */
    public AbstractC2225m1.AbstractC2229d mo17980C() {
        return this;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: D */
    public long mo17978D() {
        m17929c1();
        return this.f10769d.mo17978D();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: F */
    public long mo17975F() {
        m17929c1();
        return this.f10769d.mo17975F();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: G */
    public int mo17973G() {
        m17929c1();
        return this.f10769d.mo17973G();
    }

    /* renamed from: G0 */
    public void m17972G0(AbstractC1659f1 abstractC1659f1) {
        C2469f.m18567e(abstractC1659f1);
        this.f10776k.m21312g(abstractC1659f1);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2228c
    /* renamed from: H */
    public List<C2338c> mo17971H() {
        m17929c1();
        return this.f10758H;
    }

    /* renamed from: H0 */
    public void m17970H0() {
        m17929c1();
        m17951R0();
        m17937Y0(null, false);
        m17957O0(0, 0);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2229d
    /* renamed from: I */
    public void mo17969I(AbstractC4702u abstractC4702u) {
        m17929c1();
        if (this.f10759I != abstractC4702u) {
            return;
        }
        m17949S0(2, 6, null);
    }

    /* renamed from: I0 */
    public void m17968I0(SurfaceHolder surfaceHolder) {
        m17929c1();
        if (surfaceHolder == null || surfaceHolder != this.f10789x) {
            return;
        }
        m17939X0(null);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: J */
    public int mo17967J() {
        m17929c1();
        return this.f10769d.mo17967J();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: K */
    public void mo17965K(int i) {
        m17929c1();
        this.f10769d.mo17965K(i);
    }

    /* renamed from: K0 */
    public boolean m17964K0() {
        m17929c1();
        return this.f10769d.m18215j0();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2229d
    /* renamed from: M */
    public void mo17962M(SurfaceView surfaceView) {
        m17929c1();
        SurfaceHolder surfaceHolder = null;
        if (!(surfaceView instanceof VideoDecoderGLSurfaceView)) {
            if (surfaceView != null) {
                surfaceHolder = surfaceView.getHolder();
            }
            m17968I0(surfaceHolder);
        } else if (surfaceView.getHolder() != this.f10789x) {
        } else {
            m17941W0(null);
            this.f10789x = null;
        }
    }

    /* renamed from: M0 */
    public int m17961M0() {
        m17929c1();
        return this.f10769d.m18211n0();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2228c
    /* renamed from: N */
    public void mo17960N(AbstractC2350l abstractC2350l) {
        C2469f.m18567e(abstractC2350l);
        this.f10773h.add(abstractC2350l);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: O */
    public int mo17958O() {
        m17929c1();
        return this.f10769d.mo17958O();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: P */
    public C2289s0 mo17956P() {
        m17929c1();
        return this.f10769d.mo17956P();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: Q */
    public int mo17954Q() {
        m17929c1();
        return this.f10769d.mo17954Q();
    }

    /* renamed from: Q0 */
    public void m17953Q0() {
        AudioTrack audioTrack;
        m17929c1();
        if (C2500p0.f10500a < 21 && (audioTrack = this.f10785t) != null) {
            audioTrack.release();
            this.f10785t = null;
        }
        this.f10777l.m20889b(false);
        this.f10779n.m17850g();
        this.f10780o.m17795b(false);
        this.f10781p.m21347b(false);
        this.f10778m.m20811i();
        this.f10769d.m18230P0();
        this.f10776k.m21281v0();
        m17951R0();
        Surface surface = this.f10786u;
        if (surface != null) {
            if (this.f10787v) {
                surface.release();
            }
            this.f10786u = null;
        }
        if (this.f10764N) {
            ((C2465d0) C2469f.m18567e(this.f10763M)).m18574c(0);
            this.f10764N = false;
        }
        this.f10758H = Collections.emptyList();
        this.f10765O = true;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: R */
    public AbstractC2563y1 mo17952R() {
        m17929c1();
        return this.f10769d.mo17952R();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: S */
    public Looper mo17950S() {
        return this.f10769d.mo17950S();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: T */
    public boolean mo17948T() {
        m17929c1();
        return this.f10769d.mo17948T();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: U */
    public long mo17946U() {
        m17929c1();
        return this.f10769d.mo17946U();
    }

    /* renamed from: U0 */
    public void m17945U0(AbstractC2240e0 abstractC2240e0) {
        m17929c1();
        this.f10776k.m21279w0();
        this.f10769d.m18227S0(abstractC2240e0);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2229d
    /* renamed from: V */
    public void mo17944V(TextureView textureView) {
        m17929c1();
        m17951R0();
        if (textureView != null) {
            m17941W0(null);
        }
        this.f10790y = textureView;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != null) {
                C2509u.m18303h("SimpleExoPlayer", "Replacing existing SurfaceTextureListener.");
            }
            textureView.setSurfaceTextureListener(this.f10770e);
            SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
            if (surfaceTexture != null) {
                m17937Y0(new Surface(surfaceTexture), true);
                m17957O0(textureView.getWidth(), textureView.getHeight());
                return;
            }
        }
        m17937Y0(null, true);
        m17957O0(0, 0);
    }

    /* renamed from: V0 */
    public void m17943V0(C2548v1 c2548v1) {
        m17929c1();
        this.f10769d.m18222X0(c2548v1);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: W */
    public C2448l mo17942W() {
        m17929c1();
        return this.f10769d.mo17942W();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: X */
    public int mo17940X(int i) {
        m17929c1();
        return this.f10769d.mo17940X(i);
    }

    /* renamed from: X0 */
    public void m17939X0(SurfaceHolder surfaceHolder) {
        m17929c1();
        m17951R0();
        if (surfaceHolder != null) {
            m17941W0(null);
        }
        this.f10789x = surfaceHolder;
        if (surfaceHolder != null) {
            surfaceHolder.addCallback(this.f10770e);
            Surface surface = surfaceHolder.getSurface();
            if (surface != null && surface.isValid()) {
                m17937Y0(surface, false);
                Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
                m17957O0(surfaceFrame.width(), surfaceFrame.height());
                return;
            }
        }
        m17937Y0(null, false);
        m17957O0(0, 0);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2229d
    /* renamed from: Y */
    public void mo17938Y(AbstractC4707x abstractC4707x) {
        this.f10771f.remove(abstractC4707x);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: Z */
    public AbstractC2225m1.AbstractC2228c mo17936Z() {
        return this;
    }

    /* renamed from: Z0 */
    public void m17935Z0(float f) {
        m17929c1();
        float m18380p = C2500p0.m18380p(f, 0.0f, 1.0f);
        if (this.f10756F == m18380p) {
            return;
        }
        this.f10756F = m18380p;
        m17947T0();
        this.f10776k.m21283u0(m18380p);
        Iterator<AbstractC1742p> it = this.f10772g.iterator();
        while (it.hasNext()) {
            it.next().m21088a(m18380p);
        }
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2229d
    /* renamed from: a */
    public void mo17934a(Surface surface) {
        m17929c1();
        m17951R0();
        if (surface != null) {
            m17941W0(null);
        }
        int i = 0;
        m17937Y0(surface, false);
        if (surface != null) {
            i = -1;
        }
        m17957O0(i, i);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2229d
    /* renamed from: b */
    public void mo17932b(AbstractC4670a abstractC4670a) {
        m17929c1();
        this.f10760J = abstractC4670a;
        m17949S0(6, 7, abstractC4670a);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: c */
    public C2090j1 mo17930c() {
        m17929c1();
        return this.f10769d.mo17930c();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: d */
    public void mo17928d(C2090j1 c2090j1) {
        m17929c1();
        this.f10769d.mo17928d(c2090j1);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: e */
    public void mo17927e() {
        m17929c1();
        boolean mo17918j = mo17918j();
        int m20804p = this.f10778m.m20804p(mo17918j, 2);
        m17933a1(mo17918j, m20804p, m17963L0(mo17918j, m20804p));
        this.f10769d.mo17927e();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: f */
    public boolean mo17926f() {
        m17929c1();
        return this.f10769d.mo17926f();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: g */
    public long mo17924g() {
        m17929c1();
        return this.f10769d.mo17924g();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    public long getCurrentPosition() {
        m17929c1();
        return this.f10769d.getCurrentPosition();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    public long getDuration() {
        m17929c1();
        return this.f10769d.getDuration();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: h */
    public void mo17922h(int i, long j) {
        m17929c1();
        this.f10776k.m21289r0();
        this.f10769d.mo17922h(i, j);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2229d
    /* renamed from: i */
    public void mo17920i(AbstractC4702u abstractC4702u) {
        m17929c1();
        this.f10759I = abstractC4702u;
        m17949S0(2, 6, abstractC4702u);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: j */
    public boolean mo17918j() {
        m17929c1();
        return this.f10769d.mo17918j();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2229d
    /* renamed from: k */
    public void mo17916k(Surface surface) {
        m17929c1();
        if (surface == null || surface != this.f10786u) {
            return;
        }
        m17970H0();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: l */
    public void mo17914l(boolean z) {
        m17929c1();
        this.f10769d.mo17914l(z);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: m */
    public void mo17912m(boolean z) {
        m17929c1();
        this.f10778m.m20804p(mo17918j(), 1);
        this.f10769d.mo17912m(z);
        this.f10758H = Collections.emptyList();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2520q0
    /* renamed from: n */
    public AbstractC2452n mo17910n() {
        m17929c1();
        return this.f10769d.mo17910n();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: o */
    public List<C2134a> mo17908o() {
        m17929c1();
        return this.f10769d.mo17908o();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2229d
    /* renamed from: p */
    public void mo17906p(AbstractC4670a abstractC4670a) {
        m17929c1();
        if (this.f10760J != abstractC4670a) {
            return;
        }
        m17949S0(6, 7, null);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: q */
    public int mo17904q() {
        m17929c1();
        return this.f10769d.mo17904q();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2229d
    /* renamed from: s */
    public void mo17901s(TextureView textureView) {
        m17929c1();
        if (textureView == null || textureView != this.f10790y) {
            return;
        }
        mo17944V(null);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: t */
    public void mo17899t(AbstractC2225m1.AbstractC2226a abstractC2226a) {
        C2469f.m18567e(abstractC2226a);
        this.f10769d.mo17899t(abstractC2226a);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: u */
    public int mo17897u() {
        m17929c1();
        return this.f10769d.mo17897u();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2229d
    /* renamed from: v */
    public void mo17895v(SurfaceView surfaceView) {
        m17929c1();
        if (!(surfaceView instanceof VideoDecoderGLSurfaceView)) {
            m17939X0(surfaceView == null ? null : surfaceView.getHolder());
            return;
        }
        AbstractC4701t m11855x68c138e3 = ((VideoDecoderGLSurfaceView) surfaceView).m11855x68c138e3();
        m17970H0();
        this.f10789x = surfaceView.getHolder();
        m17941W0(m11855x68c138e3);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2228c
    /* renamed from: w */
    public void mo17893w(AbstractC2350l abstractC2350l) {
        this.f10773h.remove(abstractC2350l);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: x */
    public void mo17891x(AbstractC2225m1.AbstractC2226a abstractC2226a) {
        this.f10769d.mo17891x(abstractC2226a);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1
    /* renamed from: y */
    public int mo17889y() {
        m17929c1();
        return this.f10769d.mo17889y();
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2225m1.AbstractC2229d
    /* renamed from: z */
    public void mo17887z(AbstractC4707x abstractC4707x) {
        C2469f.m18567e(abstractC4707x);
        this.f10771f.add(abstractC4707x);
    }
}
