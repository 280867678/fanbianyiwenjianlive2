package p063c.p118i.p119a.p120a;

import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.video.AbstractC4607u;
import com.google.android.exoplayer2.video.AbstractC4612x;
import com.google.android.exoplayer2.video.p325a0.AbstractC4575a;
import java.util.List;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2308l;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p164o2.C2406l;
import p063c.p118i.p119a.p120a.p165p2.C2473y;

/* renamed from: c.i.a.a.m1 */
/* loaded from: classes.dex */
public interface AbstractC2183m1 {

    /* renamed from: c.i.a.a.m1$a */
    /* loaded from: classes.dex */
    public interface AbstractC2184a {
        void onEvents(AbstractC2183m1 abstractC2183m1, C2185b c2185b);

        /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
        void mo32896x285eed75(boolean z);

        /* renamed from: onExperimentalSleepingForOffloadChanged */
        void mo32895x87d9a236(boolean z);

        void onIsLoadingChanged(boolean z);

        void onIsPlayingChanged(boolean z);

        @Deprecated
        void onLoadingChanged(boolean z);

        void onMediaItemTransition(C1585a1 c1585a1, int i);

        void onPlayWhenReadyChanged(boolean z, int i);

        void onPlaybackParametersChanged(C2048j1 c2048j1);

        void onPlaybackStateChanged(int i);

        /* renamed from: onPlaybackSuppressionReasonChanged */
        void mo32894x54c8497(int i);

        void onPlayerError(C2414p0 c2414p0);

        @Deprecated
        void onPlayerStateChanged(boolean z, int i);

        void onPositionDiscontinuity(int i);

        void onRepeatModeChanged(int i);

        @Deprecated
        void onSeekProcessed();

        void onShuffleModeEnabledChanged(boolean z);

        void onStaticMetadataChanged(List<C2092a> list);

        void onTimelineChanged(AbstractC2521y1 abstractC2521y1, int i);

        @Deprecated
        void onTimelineChanged(AbstractC2521y1 abstractC2521y1, Object obj, int i);

        void onTracksChanged(C2247s0 c2247s0, C2406l c2406l);
    }

    /* renamed from: c.i.a.a.m1$b */
    /* loaded from: classes.dex */
    public static final class C2185b extends C2473y {
        @Override // p063c.p118i.p119a.p120a.p165p2.C2473y
        /* renamed from: b */
        public boolean mo7128b(int i) {
            return super.mo7128b(i);
        }

        @Override // p063c.p118i.p119a.p120a.p165p2.C2473y
        /* renamed from: c */
        public boolean mo8262c(int... iArr) {
            return super.mo8262c(iArr);
        }
    }

    /* renamed from: c.i.a.a.m1$c */
    /* loaded from: classes.dex */
    public interface AbstractC2186c {
        /* renamed from: H */
        List<C2296c> mo8263H();

        /* renamed from: N */
        void mo8264N(AbstractC2308l abstractC2308l);

        /* renamed from: w */
        void mo8265w(AbstractC2308l abstractC2308l);
    }

    /* renamed from: c.i.a.a.m1$d */
    /* loaded from: classes.dex */
    public interface AbstractC2187d {
        /* renamed from: I */
        void mo8266I(AbstractC4607u abstractC4607u);

        /* renamed from: M */
        void mo8267M(SurfaceView surfaceView);

        /* renamed from: V */
        void mo8268V(TextureView textureView);

        /* renamed from: Y */
        void mo8269Y(AbstractC4612x abstractC4612x);

        /* renamed from: a */
        void mo8270a(Surface surface);

        /* renamed from: b */
        void mo8271b(AbstractC4575a abstractC4575a);

        /* renamed from: i */
        void mo8272i(AbstractC4607u abstractC4607u);

        /* renamed from: k */
        void mo8273k(Surface surface);

        /* renamed from: p */
        void mo8274p(AbstractC4575a abstractC4575a);

        /* renamed from: s */
        void mo8275s(TextureView textureView);

        /* renamed from: v */
        void mo8276v(SurfaceView surfaceView);

        /* renamed from: z */
        void mo8277z(AbstractC4612x abstractC4612x);
    }

    /* renamed from: A */
    C2414p0 mo8227A();

    /* renamed from: B */
    void mo8228B(boolean z);

    /* renamed from: C */
    AbstractC2187d mo8229C();

    /* renamed from: D */
    long mo8230D();

    /* renamed from: E */
    int mo7428E();

    /* renamed from: F */
    long mo8231F();

    /* renamed from: G */
    int mo8232G();

    /* renamed from: J */
    int mo8233J();

    /* renamed from: K */
    void mo8234K(int i);

    /* renamed from: L */
    int mo7429L();

    /* renamed from: O */
    int mo8235O();

    /* renamed from: P */
    C2247s0 mo8236P();

    /* renamed from: Q */
    int mo8237Q();

    /* renamed from: R */
    AbstractC2521y1 mo8238R();

    /* renamed from: S */
    Looper mo8239S();

    /* renamed from: T */
    boolean mo8240T();

    /* renamed from: U */
    long mo8241U();

    /* renamed from: W */
    C2406l mo8242W();

    /* renamed from: X */
    int mo8243X(int i);

    /* renamed from: Z */
    AbstractC2186c mo8244Z();

    /* renamed from: c */
    C2048j1 mo8245c();

    /* renamed from: d */
    void mo8246d(C2048j1 c2048j1);

    /* renamed from: e */
    void mo8247e();

    /* renamed from: f */
    boolean mo8248f();

    /* renamed from: g */
    long mo8249g();

    long getCurrentPosition();

    long getDuration();

    /* renamed from: h */
    void mo8252h(int i, long j);

    boolean hasNext();

    boolean hasPrevious();

    boolean isPlaying();

    /* renamed from: j */
    boolean mo8253j();

    /* renamed from: l */
    void mo8254l(boolean z);

    @Deprecated
    /* renamed from: m */
    void mo8255m(boolean z);

    /* renamed from: o */
    List<C2092a> mo8256o();

    /* renamed from: q */
    int mo8257q();

    /* renamed from: r */
    boolean mo7437r();

    /* renamed from: t */
    void mo8258t(AbstractC2184a abstractC2184a);

    /* renamed from: u */
    int mo8259u();

    /* renamed from: x */
    void mo8260x(AbstractC2184a abstractC2184a);

    /* renamed from: y */
    int mo8261y();
}
