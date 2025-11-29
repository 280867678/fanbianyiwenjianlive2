package tencent.p679v4;

import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import tencent.p025a5.DeviceInfo;
import tencent.p025a5.DeviceListener;
import tencent.p340k6.Cue;
import tencent.p340k6.TextOutput;
import tencent.p525q5.Metadata;
import tencent.p525q5.MetadataOutput;
import tencent.p650u6.TrackSelectionArray;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p741x4.AudioListener;
import tencent.p774y6.ExoFlags;
import tencent.p804z5.TrackGroupArray;
import tencent.p805z6.VideoListener;
import tencent.p805z6.VideoSize;

/* renamed from: tencent.v4.o1 */
/* loaded from: classes.dex */
public interface Player {

    /* compiled from: Player.java */
    /* renamed from: tencent.v4.o1$b */
    /* loaded from: classes.dex */
    public static final class C5749b {

        /* renamed from: a */
        public final ExoFlags f21974a;

        /* compiled from: Player.java */
        /* renamed from: tencent.v4.o1$b$a */
        /* loaded from: classes.dex */
        public static final class C5750a {

            /* renamed from: a */
            public final ExoFlags.C6962b f21975a = new ExoFlags.C6962b();

            /* renamed from: a */
            public C5750a m2762a(C5749b bVar) {
                ExoFlags.C6962b bVar2 = this.f21975a;
                ExoFlags qVar = bVar.f21974a;
                Objects.requireNonNull(bVar2);
                for (int i = 0; i < qVar.m596b(); i++) {
                    C5817h0.m2445k(i, 0, qVar.m596b());
                    bVar2.m595a(qVar.f26372a.keyAt(i));
                }
                return this;
            }

            /* renamed from: b */
            public C5750a m2761b(int i, boolean z) {
                ExoFlags.C6962b bVar = this.f21975a;
                Objects.requireNonNull(bVar);
                if (z) {
                    C5817h0.m2426r(!bVar.f26374b);
                    bVar.f26373a.append(i, true);
                }
                return this;
            }

            /* renamed from: c */
            public C5749b m2760c() {
                return new C5749b(this.f21975a.m594b(), null);
            }
        }

        static {
            new ExoFlags.C6962b().m594b();
        }

        public C5749b(ExoFlags qVar, C5748a aVar) {
            this.f21974a = qVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C5749b)) {
                return false;
            }
            return this.f21974a.equals(((C5749b) obj).f21974a);
        }

        public int hashCode() {
            return this.f21974a.hashCode();
        }
    }

    /* compiled from: Player.java */
    @Deprecated
    /* renamed from: tencent.v4.o1$c */
    /* loaded from: classes.dex */
    public interface AbstractC5751c {
        default void onAvailableCommandsChanged(C5749b bVar) {
        }

        default void onEvents(Player o1Var, C5752d dVar) {
        }

        default void onIsLoadingChanged(boolean z) {
        }

        default void onIsPlayingChanged(boolean z) {
        }

        @Deprecated
        default void onLoadingChanged(boolean z) {
        }

        default void onMediaItemTransition(MediaItem d1Var, int i) {
        }

        default void onMediaMetadataChanged(MediaMetadata e1Var) {
        }

        default void onPlayWhenReadyChanged(boolean z, int i) {
        }

        default void onPlaybackParametersChanged(PlaybackParameters m1Var) {
        }

        default void onPlaybackStateChanged(int i) {
        }

        default void onPlaybackSuppressionReasonChanged(int i) {
        }

        default void onPlayerError(ExoPlaybackException r0Var) {
        }

        @Deprecated
        default void onPlayerStateChanged(boolean z, int i) {
        }

        @Deprecated
        default void onPositionDiscontinuity(int i) {
        }

        default void onPositionDiscontinuity(C5754f fVar, C5754f fVar2, int i) {
        }

        default void onRepeatModeChanged(int i) {
        }

        @Deprecated
        default void onSeekProcessed() {
        }

        default void onShuffleModeEnabledChanged(boolean z) {
        }

        default void onStaticMetadataChanged(List<Metadata> list) {
        }

        default void onTimelineChanged(Timeline z1Var, int i) {
        }

        @Deprecated
        default void onTimelineChanged(Timeline z1Var, Object obj, int i) {
        }

        default void onTracksChanged(TrackGroupArray r0Var, TrackSelectionArray kVar) {
        }
    }

    /* compiled from: Player.java */
    /* renamed from: tencent.v4.o1$d */
    /* loaded from: classes.dex */
    public static final class C5752d {

        /* renamed from: a */
        public final ExoFlags f21976a;

        public C5752d(ExoFlags qVar) {
            this.f21976a = qVar;
        }

        /* renamed from: a */
        public boolean m2759a(int i) {
            return this.f21976a.f26372a.get(i);
        }

        /* renamed from: b */
        public boolean m2758b(int... iArr) {
            ExoFlags qVar = this.f21976a;
            Objects.requireNonNull(qVar);
            for (int i : iArr) {
                if (qVar.m597a(i)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: Player.java */
    /* renamed from: tencent.v4.o1$e */
    /* loaded from: classes.dex */
    public interface AbstractC5753e extends VideoListener, AudioListener, TextOutput, MetadataOutput, DeviceListener, AbstractC5751c {
        @Override // tencent.p679v4.Player.AbstractC5751c
        default void onAvailableCommandsChanged(C5749b bVar) {
        }

        default void onCues(List<Cue> list) {
        }

        @Override // tencent.p025a5.DeviceListener
        default void onDeviceInfoChanged(DeviceInfo aVar) {
        }

        @Override // tencent.p025a5.DeviceListener
        default void onDeviceVolumeChanged(int i, boolean z) {
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        default void onEvents(Player o1Var, C5752d dVar) {
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        default void onIsLoadingChanged(boolean z) {
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        default void onIsPlayingChanged(boolean z) {
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        default void onMediaItemTransition(MediaItem d1Var, int i) {
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        default void onMediaMetadataChanged(MediaMetadata e1Var) {
        }

        @Override // tencent.p525q5.MetadataOutput
        default void onMetadata(Metadata aVar) {
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        default void onPlaybackParametersChanged(PlaybackParameters m1Var) {
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        default void onPlaybackSuppressionReasonChanged(int i) {
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        default void onPlayerError(ExoPlaybackException r0Var) {
        }

        @Override // tencent.p805z6.VideoListener
        default void onRenderedFirstFrame() {
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        default void onRepeatModeChanged(int i) {
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        default void onShuffleModeEnabledChanged(boolean z) {
        }

        @Override // tencent.p741x4.AudioListener
        default void onSkipSilenceEnabledChanged(boolean z) {
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        default void onStaticMetadataChanged(List<Metadata> list) {
        }

        @Override // tencent.p805z6.VideoListener
        default void onSurfaceSizeChanged(int i, int i2) {
        }

        @Override // tencent.p679v4.Player.AbstractC5751c
        default void onTimelineChanged(Timeline z1Var, int i) {
        }

        @Override // tencent.p805z6.VideoListener
        default void onVideoSizeChanged(VideoSize zVar) {
        }

        @Override // tencent.p741x4.AudioListener
        default void onVolumeChanged(float f) {
        }
    }

    /* compiled from: Player.java */
    /* renamed from: tencent.v4.o1$f */
    /* loaded from: classes.dex */
    public static final class C5754f {

        /* renamed from: a */
        public final Object f21977a;

        /* renamed from: b */
        public final int f21978b;

        /* renamed from: c */
        public final Object f21979c;

        /* renamed from: d */
        public final int f21980d;

        /* renamed from: e */
        public final long f21981e;

        /* renamed from: f */
        public final long f21982f;

        /* renamed from: g */
        public final int f21983g;

        /* renamed from: h */
        public final int f21984h;

        public C5754f(Object obj, int i, Object obj2, int i2, long j, long j2, int i3, int i4) {
            this.f21977a = obj;
            this.f21978b = i;
            this.f21979c = obj2;
            this.f21980d = i2;
            this.f21981e = j;
            this.f21982f = j2;
            this.f21983g = i3;
            this.f21984h = i4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C5754f.class != obj.getClass()) {
                return false;
            }
            C5754f fVar = (C5754f) obj;
            return this.f21978b == fVar.f21978b && this.f21980d == fVar.f21980d && this.f21981e == fVar.f21981e && this.f21982f == fVar.f21982f && this.f21983g == fVar.f21983g && this.f21984h == fVar.f21984h && AnimatorSetCompat.m2379B(this.f21977a, fVar.f21977a) && AnimatorSetCompat.m2379B(this.f21979c, fVar.f21979c);
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.f21977a, Integer.valueOf(this.f21978b), this.f21979c, Integer.valueOf(this.f21980d), Integer.valueOf(this.f21978b), Long.valueOf(this.f21981e), Long.valueOf(this.f21982f), Integer.valueOf(this.f21983g), Integer.valueOf(this.f21984h)});
        }
    }

    /* renamed from: A */
    void mo2645A(int i);

    /* renamed from: B */
    int mo2766B();

    @Deprecated
    /* renamed from: C */
    void mo2644C(AbstractC5751c cVar);

    /* renamed from: D */
    int mo2643D();

    /* renamed from: E */
    void mo2642E(SurfaceView surfaceView);

    /* renamed from: F */
    void mo2641F(SurfaceView surfaceView);

    /* renamed from: G */
    int mo2640G();

    /* renamed from: H */
    TrackGroupArray mo2639H();

    /* renamed from: I */
    int mo2638I();

    /* renamed from: J */
    Timeline mo2637J();

    /* renamed from: K */
    Looper mo2636K();

    /* renamed from: L */
    boolean mo2635L();

    @Deprecated
    /* renamed from: M */
    void mo2634M(AbstractC5751c cVar);

    /* renamed from: N */
    long mo2633N();

    /* renamed from: O */
    int mo2632O();

    /* renamed from: P */
    void mo2631P(TextureView textureView);

    /* renamed from: Q */
    TrackSelectionArray mo2630Q();

    /* renamed from: b */
    PlaybackParameters mo2618b();

    /* renamed from: d */
    void mo2615d(PlaybackParameters m1Var);

    /* renamed from: e */
    void mo2613e();

    /* renamed from: f */
    ExoPlaybackException mo2611f();

    /* renamed from: g */
    void mo2609g(boolean z);

    long getCurrentPosition();

    long getDuration();

    /* renamed from: h */
    boolean mo2607h();

    /* renamed from: i */
    long mo2605i();

    boolean isPlaying();

    /* renamed from: j */
    void mo2603j(AbstractC5753e eVar);

    /* renamed from: k */
    long mo2602k();

    /* renamed from: l */
    void mo2601l(int i, long j);

    /* renamed from: m */
    int mo2765m();

    /* renamed from: n */
    C5749b mo2600n();

    /* renamed from: o */
    long mo2599o();

    /* renamed from: p */
    boolean mo2598p();

    /* renamed from: q */
    void mo2597q(boolean z);

    /* renamed from: r */
    int mo2596r();

    /* renamed from: s */
    List<Metadata> mo2595s();

    /* renamed from: t */
    int mo2594t();

    /* renamed from: u */
    List<Cue> mo2593u();

    /* renamed from: v */
    boolean mo2764v();

    /* renamed from: w */
    void mo2592w(TextureView textureView);

    /* renamed from: x */
    void mo2591x(AbstractC5753e eVar);

    /* renamed from: y */
    int mo2590y();

    /* renamed from: z */
    boolean mo2763z(int i);
}
