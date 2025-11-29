package p063c.p118i.p119a.p120a;

import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.video.AbstractC4629u;
import com.google.android.exoplayer2.video.AbstractC4634x;
import com.google.android.exoplayer2.video.p324a0.AbstractC4597a;
import java.util.List;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p151m2.C2265s0;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2326l;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p164o2.C2424l;
import p063c.p118i.p119a.p120a.p165p2.C2491y;

/* renamed from: c.i.a.a.m1 */
/* loaded from: classes.dex */
public interface AbstractC2201m1 {

    /* renamed from: c.i.a.a.m1$a */
    /* loaded from: classes.dex */
    public interface AbstractC2202a {
        void onEvents(AbstractC2201m1 abstractC2201m1, C2203b c2203b);

        /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
        void mo12x285eed75(boolean z);

        /* renamed from: onExperimentalSleepingForOffloadChanged */
        void mo11x87d9a236(boolean z);

        void onIsLoadingChanged(boolean z);

        void onIsPlayingChanged(boolean z);

        @Deprecated
        void onLoadingChanged(boolean z);

        void onMediaItemTransition(C1603a1 c1603a1, int i);

        void onPlayWhenReadyChanged(boolean z, int i);

        void onPlaybackParametersChanged(C2066j1 c2066j1);

        void onPlaybackStateChanged(int i);

        /* renamed from: onPlaybackSuppressionReasonChanged */
        void mo10x54c8497(int i);

        void onPlayerError(C2432p0 c2432p0);

        @Deprecated
        void onPlayerStateChanged(boolean z, int i);

        void onPositionDiscontinuity(int i);

        void onRepeatModeChanged(int i);

        @Deprecated
        void onSeekProcessed();

        void onShuffleModeEnabledChanged(boolean z);

        void onStaticMetadataChanged(List<C2110a> list);

        void onTimelineChanged(AbstractC2539y1 abstractC2539y1, int i);

        @Deprecated
        void onTimelineChanged(AbstractC2539y1 abstractC2539y1, Object obj, int i);

        void onTracksChanged(C2265s0 c2265s0, C2424l c2424l);
    }

    /* renamed from: c.i.a.a.m1$b */
    /* loaded from: classes.dex */
    public static final class C2203b extends C2491y {
        @Override // p063c.p118i.p119a.p120a.p165p2.C2491y
        /* renamed from: b */
        public boolean mo17266b(int i) {
            return super.mo17266b(i);
        }

        @Override // p063c.p118i.p119a.p120a.p165p2.C2491y
        /* renamed from: c */
        public boolean mo17265c(int... iArr) {
            return super.mo17265c(iArr);
        }
    }

    /* renamed from: c.i.a.a.m1$c */
    /* loaded from: classes.dex */
    public interface AbstractC2204c {
        /* renamed from: H */
        List<C2314c> mo16964H();

        /* renamed from: N */
        void mo16953N(AbstractC2326l abstractC2326l);

        /* renamed from: w */
        void mo16886w(AbstractC2326l abstractC2326l);
    }

    /* renamed from: c.i.a.a.m1$d */
    /* loaded from: classes.dex */
    public interface AbstractC2205d {
        /* renamed from: I */
        void mo16962I(AbstractC4629u abstractC4629u);

        /* renamed from: M */
        void mo16955M(SurfaceView surfaceView);

        /* renamed from: V */
        void mo16937V(TextureView textureView);

        /* renamed from: Y */
        void mo16931Y(AbstractC4634x abstractC4634x);

        /* renamed from: a */
        void mo16927a(Surface surface);

        /* renamed from: b */
        void mo16925b(AbstractC4597a abstractC4597a);

        /* renamed from: i */
        void mo16913i(AbstractC4629u abstractC4629u);

        /* renamed from: k */
        void mo16909k(Surface surface);

        /* renamed from: p */
        void mo16899p(AbstractC4597a abstractC4597a);

        /* renamed from: s */
        void mo16894s(TextureView textureView);

        /* renamed from: v */
        void mo16888v(SurfaceView surfaceView);

        /* renamed from: z */
        void mo16880z(AbstractC4634x abstractC4634x);
    }

    /* renamed from: A */
    C2432p0 mo16977A();

    /* renamed from: B */
    void mo16975B(boolean z);

    /* renamed from: C */
    AbstractC2205d mo16973C();

    /* renamed from: D */
    long mo16971D();

    /* renamed from: E */
    int mo18481E();

    /* renamed from: F */
    long mo16968F();

    /* renamed from: G */
    int mo16966G();

    /* renamed from: J */
    int mo16960J();

    /* renamed from: K */
    void mo16958K(int i);

    /* renamed from: L */
    int mo18480L();

    /* renamed from: O */
    int mo16951O();

    /* renamed from: P */
    C2265s0 mo16949P();

    /* renamed from: Q */
    int mo16947Q();

    /* renamed from: R */
    AbstractC2539y1 mo16945R();

    /* renamed from: S */
    Looper mo16943S();

    /* renamed from: T */
    boolean mo16941T();

    /* renamed from: U */
    long mo16939U();

    /* renamed from: W */
    C2424l mo16935W();

    /* renamed from: X */
    int mo16933X(int i);

    /* renamed from: Z */
    AbstractC2204c mo16929Z();

    /* renamed from: c */
    C2066j1 mo16923c();

    /* renamed from: d */
    void mo16921d(C2066j1 c2066j1);

    /* renamed from: e */
    void mo16920e();

    /* renamed from: f */
    boolean mo16919f();

    /* renamed from: g */
    long mo16917g();

    long getCurrentPosition();

    long getDuration();

    /* renamed from: h */
    void mo16915h(int i, long j);

    boolean hasNext();

    boolean hasPrevious();

    boolean isPlaying();

    /* renamed from: j */
    boolean mo16911j();

    /* renamed from: l */
    void mo16907l(boolean z);

    @Deprecated
    /* renamed from: m */
    void mo16905m(boolean z);

    /* renamed from: o */
    List<C2110a> mo16901o();

    /* renamed from: q */
    int mo16897q();

    /* renamed from: r */
    boolean mo18479r();

    /* renamed from: t */
    void mo16892t(AbstractC2202a abstractC2202a);

    /* renamed from: u */
    int mo16890u();

    /* renamed from: x */
    void mo16884x(AbstractC2202a abstractC2202a);

    /* renamed from: y */
    int mo16882y();
}
