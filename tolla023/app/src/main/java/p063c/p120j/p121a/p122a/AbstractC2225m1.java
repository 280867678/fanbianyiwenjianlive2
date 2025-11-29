package p063c.p120j.p121a.p122a;

import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.video.AbstractC4702u;
import com.google.android.exoplayer2.video.AbstractC4707x;
import com.google.android.exoplayer2.video.p329a0.AbstractC4670a;
import java.util.List;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2350l;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p166o2.C2448l;
import p063c.p120j.p121a.p122a.p167p2.C2515y;

/* renamed from: c.j.a.a.m1 */
/* loaded from: classes.dex */
public interface AbstractC2225m1 {

    /* renamed from: c.j.a.a.m1$a */
    /* loaded from: classes.dex */
    public interface AbstractC2226a {
        void onEvents(AbstractC2225m1 abstractC2225m1, C2227b c2227b);

        /* renamed from: onExperimentalOffloadSchedulingEnabledChanged */
        void mo12x285eed75(boolean z);

        /* renamed from: onExperimentalSleepingForOffloadChanged */
        void mo11x87d9a236(boolean z);

        void onIsLoadingChanged(boolean z);

        void onIsPlayingChanged(boolean z);

        @Deprecated
        void onLoadingChanged(boolean z);

        void onMediaItemTransition(C1627a1 c1627a1, int i);

        void onPlayWhenReadyChanged(boolean z, int i);

        void onPlaybackParametersChanged(C2090j1 c2090j1);

        void onPlaybackStateChanged(int i);

        /* renamed from: onPlaybackSuppressionReasonChanged */
        void mo10x54c8497(int i);

        void onPlayerError(C2456p0 c2456p0);

        @Deprecated
        void onPlayerStateChanged(boolean z, int i);

        void onPositionDiscontinuity(int i);

        void onRepeatModeChanged(int i);

        @Deprecated
        void onSeekProcessed();

        void onShuffleModeEnabledChanged(boolean z);

        void onStaticMetadataChanged(List<C2134a> list);

        void onTimelineChanged(AbstractC2563y1 abstractC2563y1, int i);

        @Deprecated
        void onTimelineChanged(AbstractC2563y1 abstractC2563y1, Object obj, int i);

        void onTracksChanged(C2289s0 c2289s0, C2448l c2448l);
    }

    /* renamed from: c.j.a.a.m1$b */
    /* loaded from: classes.dex */
    public static final class C2227b extends C2515y {
        @Override // p063c.p120j.p121a.p122a.p167p2.C2515y
        /* renamed from: b */
        public boolean mo18273b(int i) {
            return super.mo18273b(i);
        }

        @Override // p063c.p120j.p121a.p122a.p167p2.C2515y
        /* renamed from: c */
        public boolean mo18272c(int... iArr) {
            return super.mo18272c(iArr);
        }
    }

    /* renamed from: c.j.a.a.m1$c */
    /* loaded from: classes.dex */
    public interface AbstractC2228c {
        /* renamed from: H */
        List<C2338c> mo17971H();

        /* renamed from: N */
        void mo17960N(AbstractC2350l abstractC2350l);

        /* renamed from: w */
        void mo17893w(AbstractC2350l abstractC2350l);
    }

    /* renamed from: c.j.a.a.m1$d */
    /* loaded from: classes.dex */
    public interface AbstractC2229d {
        /* renamed from: I */
        void mo17969I(AbstractC4702u abstractC4702u);

        /* renamed from: M */
        void mo17962M(SurfaceView surfaceView);

        /* renamed from: V */
        void mo17944V(TextureView textureView);

        /* renamed from: Y */
        void mo17938Y(AbstractC4707x abstractC4707x);

        /* renamed from: a */
        void mo17934a(Surface surface);

        /* renamed from: b */
        void mo17932b(AbstractC4670a abstractC4670a);

        /* renamed from: i */
        void mo17920i(AbstractC4702u abstractC4702u);

        /* renamed from: k */
        void mo17916k(Surface surface);

        /* renamed from: p */
        void mo17906p(AbstractC4670a abstractC4670a);

        /* renamed from: s */
        void mo17901s(TextureView textureView);

        /* renamed from: v */
        void mo17895v(SurfaceView surfaceView);

        /* renamed from: z */
        void mo17887z(AbstractC4707x abstractC4707x);
    }

    /* renamed from: A */
    C2456p0 mo17984A();

    /* renamed from: B */
    void mo17982B(boolean z);

    /* renamed from: C */
    AbstractC2229d mo17980C();

    /* renamed from: D */
    long mo17978D();

    /* renamed from: E */
    int mo19488E();

    /* renamed from: F */
    long mo17975F();

    /* renamed from: G */
    int mo17973G();

    /* renamed from: J */
    int mo17967J();

    /* renamed from: K */
    void mo17965K(int i);

    /* renamed from: L */
    int mo19487L();

    /* renamed from: O */
    int mo17958O();

    /* renamed from: P */
    C2289s0 mo17956P();

    /* renamed from: Q */
    int mo17954Q();

    /* renamed from: R */
    AbstractC2563y1 mo17952R();

    /* renamed from: S */
    Looper mo17950S();

    /* renamed from: T */
    boolean mo17948T();

    /* renamed from: U */
    long mo17946U();

    /* renamed from: W */
    C2448l mo17942W();

    /* renamed from: X */
    int mo17940X(int i);

    /* renamed from: Z */
    AbstractC2228c mo17936Z();

    /* renamed from: c */
    C2090j1 mo17930c();

    /* renamed from: d */
    void mo17928d(C2090j1 c2090j1);

    /* renamed from: e */
    void mo17927e();

    /* renamed from: f */
    boolean mo17926f();

    /* renamed from: g */
    long mo17924g();

    long getCurrentPosition();

    long getDuration();

    /* renamed from: h */
    void mo17922h(int i, long j);

    boolean hasNext();

    boolean hasPrevious();

    boolean isPlaying();

    /* renamed from: j */
    boolean mo17918j();

    /* renamed from: l */
    void mo17914l(boolean z);

    @Deprecated
    /* renamed from: m */
    void mo17912m(boolean z);

    /* renamed from: o */
    List<C2134a> mo17908o();

    /* renamed from: q */
    int mo17904q();

    /* renamed from: r */
    boolean mo19486r();

    /* renamed from: t */
    void mo17899t(AbstractC2226a abstractC2226a);

    /* renamed from: u */
    int mo17897u();

    /* renamed from: x */
    void mo17891x(AbstractC2226a abstractC2226a);

    /* renamed from: y */
    int mo17889y();
}
